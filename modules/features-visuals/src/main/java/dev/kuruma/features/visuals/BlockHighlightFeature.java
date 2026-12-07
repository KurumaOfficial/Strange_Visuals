package dev.kuruma.features.visuals;

import dev.kuruma.api.anim.Style2ShaderTheme;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.IntSetting;
import dev.kuruma.render.BlockPatternFill.Style6Pattern;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * The reference's BlockHighLight: the looked-at block's shape outlined in the accent, two pixels
 * wide, over a faint fill of its boxes, in place of vanilla's black outline.
 *
 * <p>Or style 2's Block Outline ({@link Style2BlockOutline}): a glowing hitbox or a shader
 * theme painted into the block, gliding from block to block (ADR-0025).
 *
 * <p>Or the sixth style's overlay ({@link BreathingBlockOverlay}, ADR-0100): the outline box and its
 * fill over everything, still, breathing or sending out a wave.
 */
public final class BlockHighlightFeature extends Feature implements WorldRender.Listener {

    private static final float LINE_WIDTH = 2;
    private static final double GROW = 1e-3;

    /** The available reference styles for the vanilla block target. */
    public enum Variant { STYLE1, STYLE2, STYLE4, STYLE5, STYLE6 }

    private enum FillType { PLAIN, SHADER }

    private enum Style4Mode { BOX, CORNERS }

    private final dev.kuruma.api.setting.EnumSetting<Variant> variant =
        settings().enumValue("variant", Variant.class, Variant.STYLE1);
    private final java.util.function.BooleanSupplier style2 = () -> variant.value() == Variant.STYLE2;
    private final dev.kuruma.api.setting.GroupSetting style2Group = settings().when(style2).group("style2");
    private final dev.kuruma.api.setting.EnumSetting<Style2BlockOutline.Mode> mode = settings().in(style2Group)
        .enumValue("mode", Style2BlockOutline.Mode.class, Style2BlockOutline.Mode.HITBOX);
    private final java.util.function.BooleanSupplier shader = () -> mode.value() == Style2BlockOutline.Mode.SHADER;
    private final dev.kuruma.api.setting.FloatSetting speed = settings().in(style2Group).when(shader)
        .floating("speed", 1.0f, 0.2f, 3.0f);
    private final dev.kuruma.api.setting.FloatSetting switchTime = settings().in(style2Group)
        .floating("switchtime", 0.10f, 0.03f, 0.40f);
    private final dev.kuruma.api.setting.FloatSetting fillAlpha = settings().in(style2Group)
        .floating("fillalpha", 92, 20, 200);
    private final dev.kuruma.api.setting.FloatSetting lineAlpha = settings().in(style2Group)
        .floating("linealpha", 255, 100, 255);
    private final dev.kuruma.api.setting.ColorSetting hitboxColor = settings().in(style2Group)
        .when(() -> !shader.getAsBoolean()).color("hitboxcolor", 0xFFFFFFFF);
    private final dev.kuruma.api.setting.ColorSetting shaderColor = settings().in(style2Group).when(shader)
        .color("shadercolor", 0xFF591CC7);
    private final dev.kuruma.api.setting.FloatSetting starAmount = settings().in(style2Group).when(shader)
        .floating("staramount", 120, 30, 300);
    private final dev.kuruma.api.setting.EnumSetting<Style2ShaderTheme> shaderTheme = settings().in(style2Group)
        .when(shader).enumValue("shadertheme", Style2ShaderTheme.class, Style2ShaderTheme.COSMOS);
    private final dev.kuruma.api.setting.FloatSetting pulseAlpha = settings().in(style2Group)
        .when(() -> shader.getAsBoolean() && shaderTheme.value().pulse()).floating("pulsealpha", 0.75f, 0.05f, 1.5f);
    private final GroupSetting style4Group = settings().when(() -> variant.value() == Variant.STYLE4).group("style4");
    private final EnumSetting<Style4Mode> style4Mode = settings().in(style4Group)
        .enumValue("style4mode", Style4Mode.class, Style4Mode.BOX);
    private final ColorSetting style4LineColor = settings().in(style4Group).color("style4linecolor", 0xC864C8FF);
    private final BooleanSetting style4Fill = settings().in(style4Group).bool("style4fill", false);
    private final ColorSetting style4FillColor = settings().in(style4Group)
        .when(style4Fill::get).color("style4fillcolor", 0x3264C8FF);
    private final FloatSetting style4Width = settings().in(style4Group)
        .steppedFloat("style4width", 2.5f, 0.5f, 10.0f, 0.5f);
    private final FloatSetting style4Corner = settings().in(style4Group)
        .when(() -> style4Mode.value() == Style4Mode.CORNERS)
        .steppedFloat("style4corner", 0.3f, 0.1f, 1.0f, 0.05f);
    private final IntSetting style4Speed = settings().in(style4Group).integer("style4speed", 8, 1, 20);
    /** The reference's "Through walls", on by default: the outline and fill are drawn over blocks (ADR-0499). */
    private final BooleanSetting style4Walls = settings().in(style4Group).bool("style4walls", true);
    private final GroupSetting style5Group = settings().when(this::style5).group("style5");
    private final EnumSetting<Style5BlockOutline.Palette> style5Palette = settings().in(style5Group).when(this::style5)
        .enumValue("style5palette", Style5BlockOutline.Palette.class, Style5BlockOutline.Palette.AURORA);
    private final BooleanSetting style5Fill = settings().in(style5Group).when(this::style5).bool("style5fill", true);
    private final BooleanSetting style5Shader = settings().in(style5Group).when(this::style5Filling)
        .bool("style5shader", false);
    private final FloatSetting style5ShaderSpeed = settings().in(style5Group).when(() -> style5Filling() && style5Shader.get())
        .steppedFloat("style5shaderspeed", 1f, 0.1f, 5f, 0.1f);
    private final IntSetting style5FillAlpha = settings().in(style5Group).when(() -> style5() && style5Fill.get())
        .integer("style5fillalpha", 70, 0, 255);
    private final IntSetting style5OutlineAlpha = settings().in(style5Group).when(this::style5)
        .integer("style5outlinealpha", 255, 0, 255);
    // The sixth style's overlay, with its defaults.
    private final GroupSetting style6Group = settings().when(() -> variant.value() == Variant.STYLE6).group("style6");
    private final BooleanSetting style6Outline = settings().in(style6Group).bool("style6outline", true);
    private final FloatSetting style6LineWidth = settings().in(style6Group).when(style6Outline::get)
        .steppedFloat("style6linewidth", 1.0f, 1.0f, 5.0f, 0.5f);
    private final BooleanSetting style6Fill = settings().in(style6Group).bool("style6fill", true);
    private final EnumSetting<FillType> style6FillType = settings().in(style6Group).when(style6Fill::get)
        .enumValue("style6filltype", FillType.class, FillType.PLAIN);
    private final FloatSetting style6FillAlpha = settings().in(style6Group)
        .when(() -> style6Fill.get() && style6FillType.value() == FillType.PLAIN)
        .steppedFloat("style6fillalpha", 0.3f, 0.1f, 1.0f, 0.05f);
    private final EnumSetting<Style6Pattern> style6Shader = settings().in(style6Group).when(this::style6Shaded)
        .enumValue("style6shader", Style6Pattern.class, Style6Pattern.NEBULA);
    private final FloatSetting style6ShaderSpeed = settings().in(style6Group).when(this::style6Shaded)
        .steppedFloat("style6shaderspeed", 1.0f, 0.1f, 3.0f, 0.1f);
    private final FloatSetting style6ShaderAlpha = settings().in(style6Group).when(this::style6Shaded)
        .steppedFloat("style6shaderalpha", 1.0f, 0.1f, 1.0f, 0.05f);
    private final EnumSetting<BreathingBlockOverlay.Animation> style6Animation = settings().in(style6Group)
        .enumValue("style6animation", BreathingBlockOverlay.Animation.class, BreathingBlockOverlay.Animation.NONE);
    private final BooleanSetting style6ClientColor = settings().in(style6Group).bool("style6clientcolor", true);
    private final ColorSetting style6Color = settings().in(style6Group).when(() -> !style6ClientColor.get())
        .color("style6color", 0xFFFFFFFF);
    private final BreathingBlockOverlay pulsingOverlay = new BreathingBlockOverlay();
    private final Style2BlockOutline style2Outline = new Style2BlockOutline();
    private final Style4BlockOutline style4Outline = new Style4BlockOutline();

    private Overrides overrides;
    private WorldRender world;
    private ClientTheme theme;

    public BlockHighlightFeature() {
        super("blockhighlight", FeatureCategory.VISUALS);
        variant.addListener(value -> {
            if (value != Variant.STYLE4) {
                style4Outline.reset();
            }
        });
    }

    private boolean style5() {
        return variant.value() == Variant.STYLE5;
    }

    private boolean style6Shaded() {
        return style6Fill.get() && style6FillType.value() == FillType.SHADER;
    }

    private boolean style5Filling() {
        return style5() && style5Fill.get();
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        theme = services.require(ClientTheme.class);
        world = services.require(WorldRender.class);
        overrides.set(OverrideSlots.BLOCK_OUTLINE_HIDDEN, true);
        world.addListener(this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (world != null) {
            world.removeListener(this);
        }
        if (overrides != null) {
            overrides.clear(OverrideSlots.BLOCK_OUTLINE_HIDDEN);
        }
        world = null;
        overrides = null;
        style2Outline.reset();
        style4Outline.reset();
    }

    @Override
    public void render(WorldRender.Context context) {
        if (style2.getAsBoolean()) {
            style2Outline.render(context, new Style2BlockOutline.Look(mode.value(), speed.get(), switchTime.get(),
                fillAlpha.get(), lineAlpha.get(), hitboxColor.get(), shaderColor.get(), starAmount.get(), shaderTheme.value(),
                pulseAlpha.get()));
            return;
        }
        if (variant.value() == Variant.STYLE4) {
            float corner = style4Mode.value() == Style4Mode.CORNERS ? style4Corner.get() : 0.0f;
            int fill = style4Fill.get() ? style4FillColor.get() : 0;
            style4Outline.render(context, style4LineColor.get(), fill, style4Width.get() * 0.01, corner, style4Speed.get(),
                style4Walls.get());
            return;
        }
        if (style5()) {
            Style5BlockOutline.render(context, theme, style5Palette.value(),
                style5Fill.get() ? style5FillAlpha.get() : 0, style5OutlineAlpha.get(),
                style5Shader.get(), style5ShaderSpeed.get());
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        if (!(minecraft.hitResult instanceof BlockHitResult hit) || hit.getType() != HitResult.Type.BLOCK
            || minecraft.level == null) {
            return;
        }
        BlockPos pos = hit.getBlockPos();
        VoxelShape shape = minecraft.level.getBlockState(pos).getShape(minecraft.level, pos);
        if (shape.isEmpty()) {
            return;
        }
        Vec3 camera = context.camera();
        if (variant.value() == Variant.STYLE6) {
            int rgb = (style6ClientColor.get() ? theme.accent() : style6Color.get()) & 0xFFFFFF;
            pulsingOverlay.render(context,
                shape.bounds().move(pos.getX() - camera.x, pos.getY() - camera.y, pos.getZ() - camera.z),
                new BreathingBlockOverlay.Look(style6Animation.value(), style6Outline.get(), style6LineWidth.get(),
                    style6Fill.get(), style6FillAlpha.get(), rgb, style6Shaded() ? style6Shader.value() : null,
                    style6ShaderSpeed.get(), style6ShaderAlpha.get()), System.currentTimeMillis());
            return;
        }
        double ox = pos.getX() - camera.x;
        double oy = pos.getY() - camera.y;
        double oz = pos.getZ() - camera.z;
        int color = theme.accent() | 0xFF000000;
        int fill = WorldDraw.fade(color, 0.1f);
        PoseStack.Pose pose = context.pose().last();
        VertexConsumer quads = context.buffers().getBuffer(RenderTypes.debugQuads());
        for (AABB box : shape.toAabbs()) {
            WorldDraw.fillBox(quads, pose, box.inflate(GROW).move(ox, oy, oz), fill);
        }
        VertexConsumer lines = context.buffers().getBuffer(RenderTypes.lines());
        shape.forAllEdges((x1, y1, z1, x2, y2, z2) -> WorldDraw.line(lines, pose, x1 + ox, y1 + oy, z1 + oz,
            x2 + ox, y2 + oy, z2 + oz, color, LINE_WIDTH));
    }
}

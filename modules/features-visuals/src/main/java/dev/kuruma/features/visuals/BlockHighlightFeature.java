package dev.kuruma.features.visuals;

import dev.kuruma.api.anim.StrangeShaderTheme;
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
 * <p>Or Strange Visuals' Block Outline ({@link StrangeBlockOutline}): a glowing hitbox or a shader
 * theme painted into the block, gliding from block to block (ADR-0025).
 *
 * <p>Or the sixth style's overlay ({@link BreathingBlockOverlay}, ADR-0100): the outline box and its
 * fill over everything, still, breathing or sending out a wave.
 */
public final class BlockHighlightFeature extends Feature implements WorldRender.Listener {

    private static final float LINE_WIDTH = 2;
    private static final double GROW = 1e-3;

    /** The available reference styles for the vanilla block target. */
    public enum Variant { SOUP, STRANGE, SYSTEM, LINKEN, STYLE6 }

    private enum SystemMode { BOX, CORNERS }

    private final dev.kuruma.api.setting.EnumSetting<Variant> variant =
        settings().enumValue("variant", Variant.class, Variant.SOUP);
    private final java.util.function.BooleanSupplier strange = () -> variant.value() == Variant.STRANGE;
    private final dev.kuruma.api.setting.GroupSetting strangeGroup = settings().when(strange).group("strange");
    private final dev.kuruma.api.setting.EnumSetting<StrangeBlockOutline.Mode> mode = settings().in(strangeGroup)
        .enumValue("mode", StrangeBlockOutline.Mode.class, StrangeBlockOutline.Mode.HITBOX);
    private final java.util.function.BooleanSupplier shader = () -> mode.value() == StrangeBlockOutline.Mode.SHADER;
    private final dev.kuruma.api.setting.FloatSetting speed = settings().in(strangeGroup).when(shader)
        .floating("speed", 1.0f, 0.2f, 3.0f);
    private final dev.kuruma.api.setting.FloatSetting switchTime = settings().in(strangeGroup)
        .floating("switchtime", 0.10f, 0.03f, 0.40f);
    private final dev.kuruma.api.setting.FloatSetting fillAlpha = settings().in(strangeGroup)
        .floating("fillalpha", 92, 20, 200);
    private final dev.kuruma.api.setting.FloatSetting lineAlpha = settings().in(strangeGroup)
        .floating("linealpha", 255, 100, 255);
    private final dev.kuruma.api.setting.ColorSetting hitboxColor = settings().in(strangeGroup)
        .when(() -> !shader.getAsBoolean()).color("hitboxcolor", 0xFFFFFFFF);
    private final dev.kuruma.api.setting.ColorSetting shaderColor = settings().in(strangeGroup).when(shader)
        .color("shadercolor", 0xFF591CC7);
    private final dev.kuruma.api.setting.FloatSetting starAmount = settings().in(strangeGroup).when(shader)
        .floating("staramount", 120, 30, 300);
    private final dev.kuruma.api.setting.EnumSetting<StrangeShaderTheme> shaderTheme = settings().in(strangeGroup)
        .when(shader).enumValue("shadertheme", StrangeShaderTheme.class, StrangeShaderTheme.COSMOS);
    private final dev.kuruma.api.setting.FloatSetting pulseAlpha = settings().in(strangeGroup)
        .when(() -> shader.getAsBoolean() && shaderTheme.value().pulse()).floating("pulsealpha", 0.75f, 0.05f, 1.5f);
    private final GroupSetting systemGroup = settings().when(() -> variant.value() == Variant.SYSTEM).group("system");
    private final EnumSetting<SystemMode> systemMode = settings().in(systemGroup)
        .enumValue("systemmode", SystemMode.class, SystemMode.BOX);
    private final ColorSetting systemLineColor = settings().in(systemGroup).color("systemlinecolor", 0xC864C8FF);
    private final BooleanSetting systemFill = settings().in(systemGroup).bool("systemfill", false);
    private final ColorSetting systemFillColor = settings().in(systemGroup)
        .when(systemFill::get).color("systemfillcolor", 0x3264C8FF);
    private final FloatSetting systemWidth = settings().in(systemGroup)
        .steppedFloat("systemwidth", 2.5f, 0.5f, 10.0f, 0.5f);
    private final FloatSetting systemCorner = settings().in(systemGroup)
        .when(() -> systemMode.value() == SystemMode.CORNERS)
        .steppedFloat("systemcorner", 0.3f, 0.1f, 1.0f, 0.05f);
    private final IntSetting systemSpeed = settings().in(systemGroup).integer("systemspeed", 8, 1, 20);
    private final GroupSetting linkenGroup = settings().when(this::linken).group("linken");
    private final EnumSetting<LinkenBlockOutline.Palette> linkenPalette = settings().in(linkenGroup).when(this::linken)
        .enumValue("linkenpalette", LinkenBlockOutline.Palette.class, LinkenBlockOutline.Palette.AURORA);
    private final BooleanSetting linkenFill = settings().in(linkenGroup).when(this::linken).bool("linkenfill", true);
    private final BooleanSetting linkenShader = settings().in(linkenGroup).when(this::linkenFilling)
        .bool("linkenshader", false);
    private final FloatSetting linkenShaderSpeed = settings().in(linkenGroup).when(() -> linkenFilling() && linkenShader.get())
        .steppedFloat("linkenshaderspeed", 1f, 0.1f, 5f, 0.1f);
    private final IntSetting linkenFillAlpha = settings().in(linkenGroup).when(() -> linken() && linkenFill.get())
        .integer("linkenfillalpha", 70, 0, 255);
    private final IntSetting linkenOutlineAlpha = settings().in(linkenGroup).when(this::linken)
        .integer("linkenoutlinealpha", 255, 0, 255);
    // The sixth style's overlay, with its defaults.
    private final GroupSetting style6Group = settings().when(() -> variant.value() == Variant.STYLE6).group("style6");
    private final BooleanSetting style6Outline = settings().in(style6Group).bool("style6outline", true);
    private final FloatSetting style6LineWidth = settings().in(style6Group).when(style6Outline::get)
        .steppedFloat("style6linewidth", 1.0f, 1.0f, 5.0f, 0.5f);
    private final BooleanSetting style6Fill = settings().in(style6Group).bool("style6fill", true);
    private final FloatSetting style6FillAlpha = settings().in(style6Group).when(style6Fill::get)
        .steppedFloat("style6fillalpha", 0.3f, 0.1f, 1.0f, 0.05f);
    private final EnumSetting<BreathingBlockOverlay.Animation> style6Animation = settings().in(style6Group)
        .enumValue("style6animation", BreathingBlockOverlay.Animation.class, BreathingBlockOverlay.Animation.NONE);
    private final BooleanSetting style6ClientColor = settings().in(style6Group).bool("style6clientcolor", true);
    private final ColorSetting style6Color = settings().in(style6Group).when(() -> !style6ClientColor.get())
        .color("style6color", 0xFFFFFFFF);
    private final BreathingBlockOverlay pulsingOverlay = new BreathingBlockOverlay();
    private final StrangeBlockOutline strangeOutline = new StrangeBlockOutline();
    private final SystemBlockOutline systemOutline = new SystemBlockOutline();

    private Overrides overrides;
    private WorldRender world;
    private ClientTheme theme;

    public BlockHighlightFeature() {
        super("blockhighlight", FeatureCategory.VISUALS);
        variant.addListener(value -> {
            if (value != Variant.SYSTEM) {
                systemOutline.reset();
            }
        });
    }

    private boolean linken() {
        return variant.value() == Variant.LINKEN;
    }

    private boolean linkenFilling() {
        return linken() && linkenFill.get();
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
        strangeOutline.reset();
        systemOutline.reset();
    }

    @Override
    public void render(WorldRender.Context context) {
        if (strange.getAsBoolean()) {
            strangeOutline.render(context, new StrangeBlockOutline.Look(mode.value(), speed.get(), switchTime.get(),
                fillAlpha.get(), lineAlpha.get(), hitboxColor.get(), shaderColor.get(), starAmount.get(), shaderTheme.value(),
                pulseAlpha.get()));
            return;
        }
        if (variant.value() == Variant.SYSTEM) {
            float corner = systemMode.value() == SystemMode.CORNERS ? systemCorner.get() : 0.0f;
            int fill = systemFill.get() ? systemFillColor.get() : 0;
            systemOutline.render(context, systemLineColor.get(), fill, systemWidth.get() * 0.01, corner, systemSpeed.get());
            return;
        }
        if (linken()) {
            LinkenBlockOutline.render(context, theme, linkenPalette.value(),
                linkenFill.get() ? linkenFillAlpha.get() : 0, linkenOutlineAlpha.get(),
                linkenShader.get(), linkenShaderSpeed.get());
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
            pulsingOverlay.render(context.buffers(), context.pose().last(),
                shape.bounds().move(pos.getX() - camera.x, pos.getY() - camera.y, pos.getZ() - camera.z),
                new BreathingBlockOverlay.Look(style6Animation.value(), style6Outline.get(), style6LineWidth.get(),
                    style6Fill.get(), style6FillAlpha.get(), rgb), System.currentTimeMillis());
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

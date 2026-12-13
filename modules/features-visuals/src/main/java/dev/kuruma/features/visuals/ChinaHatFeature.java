package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import dev.kuruma.api.anim.Style2ShaderTheme;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.Cosmetics;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.MultiColorSetting;
import dev.kuruma.render.WorldPipelines;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import org.joml.Vector3f;

/**
 * The reference's ChinaHat: a translucent cone on the player's head, turning with it and spinning
 * slowly, coloured by the accent or by up to four colours spread round the brim, darker underneath,
 * with a darker rim line; on friends too if wanted.
 *
 * <p>The style 2 variant is style 2's hat ({@link Style2Hat}): an upright cone standing on
 * the head in the world, in one colour, two alternating colours (turning if wanted) or a shader
 * theme, with an outline; hidden on oneself in first person, as there.
 *
 * <p>The sixth style's hat ({@link GradientConeHat}, ADR-0100): a cone as wide as the player's box
 * whose hue swings along the brim, translucent towards the brim, with an optional outline; from 2.0 also
 * a witch's pointed hat (a flat brim round a tall narrow crown).
 */
public final class ChinaHatFeature extends Feature {

    /** Style 1's hat on the head model, or style 2's hat. */
    public enum Variant { STYLE1, STYLE2, STYLE6 }

    /** Degrees a second the two-colour style 2 hat turns at speed 1: the reference's per-frame step at 60 frames a second. */
    private static final float SPIN_PER_SECOND = 15.0f;

    /** The sixth style's hat shape: the cone, or the witch's pointed hat from 2.0 (ADR-0206). */
    public enum Shape { CHINESE, WITCH }

    public enum ColorMode { SYNC, CUSTOM }

    public enum ColorCount { SOLO, DUO, TRIPLE, QUARTET }

    private static final int STEP = 9;
    private static final float BRIM_Y = 0.3f;
    private static final float RADIUS = 0.65f;
    private static final float RIM_WIDTH = 4;
    private static final int SEGMENTS = 360 / STEP;
    private static final float[] SIN = new float[SEGMENTS + 1];
    private static final float[] COS = new float[SEGMENTS + 1];

    static {
        for (int i = 0; i <= SEGMENTS; i++) {
            double angle = Math.toRadians(i * STEP);
            SIN[i] = (float) Math.sin(angle) * RADIUS;
            COS[i] = (float) -Math.cos(angle) * RADIUS;
        }
    }

    private final EnumSetting<Variant> variant = settings().enumValue("variant", Variant.class, Variant.STYLE1);
    private final java.util.function.BooleanSupplier style1 = () -> variant.value() == Variant.STYLE1;
    private final java.util.function.BooleanSupplier style2 = () -> variant.value() == Variant.STYLE2;
    private final GroupSetting colors = settings().when(style1).group("colors");
    private final EnumSetting<ColorMode> colorMode = settings().in(colors).enumValue("colormode", ColorMode.class, ColorMode.SYNC);
    private final EnumSetting<ColorCount> colorCount = settings().in(colors).when(() -> colorMode.value() == ColorMode.CUSTOM)
        .enumValue("colorcount", ColorCount.class, ColorCount.QUARTET);
    private final MultiColorSetting customColors = settings().in(colors).when(() -> colorMode.value() == ColorMode.CUSTOM)
        .multiColor("gradientcolors", new MultiColor(0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B));
    private final GroupSetting alpha = settings().when(style1).group("alpha");
    private final FloatSetting centerAlpha = settings().in(alpha).floating("centeralpha", 1, 0, 1);
    private final FloatSetting edgeAlpha = settings().in(alpha).floating("edgealpha", 0.4f, 0, 1);
    // on by default, as in the references (ADR-0500)
    private final dev.kuruma.api.setting.BooleanSetting onFriends = settings().bool("renderonfriends", true);
    private final FloatSetting rotationSpeed = settings().when(style1).floating("rotationspeed", -0.2f, -3, 3);
    // Style 2's hat, with its defaults.
    private final GroupSetting style2Group = settings().when(style2).group("style2");
    private final EnumSetting<Style2Hat.ColorMode> style2Mode = settings().in(style2Group)
        .enumValue("style2colormode", Style2Hat.ColorMode.class, Style2Hat.ColorMode.ONE);
    private final java.util.function.BooleanSupplier shaded = () -> style2Mode.value() == Style2Hat.ColorMode.SHADER;
    private final java.util.function.BooleanSupplier twoColors = () -> style2Mode.value() == Style2Hat.ColorMode.TWO;
    private final EnumSetting<Style2ShaderTheme> shaderTheme = settings().in(style2Group).when(shaded)
        .enumValue("shadertheme", Style2ShaderTheme.class, Style2ShaderTheme.COSMOS);
    private final dev.kuruma.api.setting.ColorSetting firstColor = settings().in(style2Group).when(() -> !shaded.getAsBoolean())
        .color("color1", 0xFF83A6E8);
    private final dev.kuruma.api.setting.ColorSetting secondColor = settings().in(style2Group).when(twoColors)
        .color("color2", 0xFFE883A6);
    private final dev.kuruma.api.setting.IntSetting style2Alpha = settings().in(style2Group).integer("style2alpha", 255, 0, 255);
    private final dev.kuruma.api.setting.IntSetting segments = settings().in(style2Group).integer("segments", 120, 60, 240);
    private final FloatSetting height = settings().in(style2Group).floating("height", 0.25f, 0.1f, 0.5f);
    private final FloatSetting width = settings().in(style2Group).floating("width", 0.55f, 0.3f, 1.0f);
    private final dev.kuruma.api.setting.BooleanSetting outline = settings().in(style2Group).bool("outline", true);
    private final FloatSetting outlineWidth = settings().in(style2Group).when(outline::get).floating("outlinewidth", 2.5f, 1.0f, 5.0f);
    private final dev.kuruma.api.setting.BooleanSetting rotate = settings().in(style2Group).when(twoColors).bool("rotate", true);
    private final FloatSetting spinSpeed = settings().in(style2Group).when(() -> twoColors.getAsBoolean() && rotate.get())
        .floating("style2rotationspeed", 1.0f, 0.1f, 5.0f);
    private final Style2Hat style2Hat = new Style2Hat();
    // The sixth style's hat, with its defaults.
    private final GroupSetting style6Group = settings().when(() -> variant.value() == Variant.STYLE6).group("style6");
    private final EnumSetting<Shape> style6Shape = settings().in(style6Group).enumValue("style6shape", Shape.class, Shape.CHINESE);
    private final FloatSetting style6Height = settings().in(style6Group).steppedFloat("style6height", 0.3f, 0.1f, 0.6f, 0.05f);
    private final FloatSetting style6Alpha = settings().in(style6Group).steppedFloat("style6alpha", 0.5f, 0.1f, 1.0f, 0.05f);
    private final dev.kuruma.api.setting.BooleanSetting style6Outline = settings().in(style6Group).bool("style6outline", true);
    private final dev.kuruma.api.setting.BooleanSetting style6ClientColor = settings().in(style6Group)
        .bool("style6clientcolor", true);
    private final dev.kuruma.api.setting.ColorSetting style6Color = settings().in(style6Group).when(() -> !style6ClientColor.get())
        .color("style6color", 0xFF64B4FF);
    private final GradientConeHat coneHat = new GradientConeHat();
    private final dev.kuruma.api.client.WorldRender.Listener style2Drawer = this::drawStyle2;
    private dev.kuruma.api.client.WorldRender worldRender;
    private float spin;
    private long lastSpin;
    private final int[] segmentColors = new int[SEGMENTS + 1];
    private final Vector3f normal = new Vector3f();
    private ClientTheme theme;
    private dev.kuruma.api.client.Friends friends;

    public ChinaHatFeature() {
        super("chinahat", FeatureCategory.VISUALS);
    }

    @Override
    public boolean visibleInMenu() {
        return false;
    }

    @Override
    public boolean bindable() {
        return false;
    }

    @Override
    public void onInstalled(ServiceRegistry services) {
        var catalog = services.require(FeatureCatalog.class);
        services.require(Cosmetics.class).register(new Cosmetics.Category("hats", "cosmetics.category.hats"),
            new Cosmetics.Item(id(), nameKey(), descriptionKey(), settingList(), () -> catalog.isEnabled(id()),
                enabled -> catalog.setEnabled(id(), enabled), this::submit, this::submitDoll));
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        theme = services.require(ClientTheme.class);
        friends = services.require(dev.kuruma.api.client.Friends.class);
        worldRender = services.require(dev.kuruma.api.client.WorldRender.class);
        worldRender.addListener(style2Drawer);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (worldRender != null) {
            worldRender.removeListener(style2Drawer);
        }
        worldRender = null;
        spin = 0;
        lastSpin = 0;
    }

    private void drawStyle2(dev.kuruma.api.client.WorldRender.Context context) {
        Minecraft minecraft = Minecraft.getInstance();
        if (variant.value() != Variant.STYLE2 || minecraft.player == null || minecraft.level == null) {
            lastSpin = 0;
            return;
        }
        long now = System.nanoTime();
        if (style2Mode.value() == Style2Hat.ColorMode.TWO && rotate.get()) {
            float seconds = lastSpin == 0 ? 0 : (now - lastSpin) / 1.0e9f;
            spin = (spin + spinSpeed.get() * SPIN_PER_SECOND * seconds) % 360.0f;
        }
        lastSpin = now;
        Style2Hat.Look look = style2Look();
        if (!minecraft.options.getCameraType().isFirstPerson()) {
            style2Hat.draw(context, minecraft.player, look);
        }
        if (onFriends.get()) {
            for (net.minecraft.world.entity.player.Player other : minecraft.level.players()) {
                if (other != minecraft.player && friends.isFriend(other)) {
                    style2Hat.draw(context, other, look);
                }
            }
        }
    }

    private Style2Hat.Look style2Look() {
        return new Style2Hat.Look(style2Mode.value(), shaderTheme.value(), firstColor.value(),
            secondColor.value(), style2Alpha.get(), segments.get(), height.get(), width.get(), outline.get(),
            outlineWidth.get(), style2Mode.value() == Style2Hat.ColorMode.TWO && rotate.get() ? spin : 0);
    }

    private void submitDoll(PoseStack pose, SubmitNodeCollector collector, int light, AvatarRenderState state, PlayerModel model) {
        if (style2.getAsBoolean()) {
            style2Hat.submitDoll(pose, collector, state, style2Look());
        } else {
            submit(pose, collector, light, state, model);
        }
    }

    /** The colour at {@code degrees} round the brim: custom colours blended in turn, or the accent. */
    private int colorAt(int degrees, int accent) {
        if (colorMode.value() != ColorMode.CUSTOM) {
            return accent;
        }
        int count = colorCount.value().ordinal() + 1;
        float span = 360f / count;
        float angle = degrees % 360;
        int first = (int) (angle / span) % count;
        int second = (first + 1) % count;
        return lerp(customColors.value().get(first), customColors.value().get(second), angle % span / span);
    }

    private static int lerp(int from, int to, float t) {
        int result = 0;
        for (int shift = 0; shift < 32; shift += 8) {
            int a = from >>> shift & 0xFF;
            int b = to >>> shift & 0xFF;
            result |= Math.round(a + (b - a) * t) << shift;
        }
        return result;
    }

    /** The reference's {@code darker}: each channel loses a tenth, {@code steps} times. */
    private static int darker(int argb, int steps) {
        int r = argb >> 16 & 0xFF;
        int g = argb >> 8 & 0xFF;
        int b = argb & 0xFF;
        for (int i = 0; i < steps; i++) {
            r -= r / 10;
            g -= g / 10;
            b -= b / 10;
        }
        return argb & 0xFF000000 | r << 16 | g << 8 | b;
    }

    private static int withAlpha(int argb, float alpha) {
        return argb & 0x00FFFFFF | (int) (alpha * 255) << 24;
    }

    private void submit(PoseStack pose, SubmitNodeCollector collector, int light, AvatarRenderState state, PlayerModel model) {
        Minecraft minecraft = Minecraft.getInstance();
        if (style2.getAsBoolean() || minecraft.player == null || minecraft.level == null) {
            return;
        }
        if (state.id != minecraft.player.getId()
            && !(onFriends.get() && friends.isFriend(minecraft.level.getEntity(state.id)))) {
            return;
        }
        if (variant.value() == Variant.STYLE6) {
            if (state.isBaby) {
                return;
            }
            model.head.translateAndRotate(pose);
            int color = style6ClientColor.get() ? theme.accent() : style6Color.get();
            coneHat.submit(pose, collector, state, color, style6Height.get(), style6Alpha.get(), style6Outline.get(),
                style6Shape.value() == Shape.WITCH ? GradientConeHat.Shape.WITCH : GradientConeHat.Shape.CONE);
            return;
        }
        model.head.translateAndRotate(pose);
        pose.translate(0, state.headEquipment.isEmpty() ? -0.72f : -0.78f, 0);
        float speed = rotationSpeed.get();
        if (speed != 0) {
            pose.mulPose(Axis.YP.rotationDegrees(System.currentTimeMillis() % 360000L / 1000.0f * speed * 360.0f));
        }
        int accent = theme.accent() | 0xFF000000;
        for (int i = 0; i <= SEGMENTS; i++) {
            segmentColors[i] = colorAt(i * STEP, accent);
        }
        float center = centerAlpha.get();
        float edge = edgeAlpha.get();
        collector.submitCustomGeometry(pose, WorldPipelines.TRIANGLES, (at, consumer) -> {
            for (int i = 0; i < SEGMENTS; i++) {
                consumer.addVertex(at, 0, 0, 0).setColor(withAlpha(segmentColors[i], center));
                consumer.addVertex(at, SIN[i], BRIM_Y, COS[i]).setColor(withAlpha(segmentColors[i], edge));
                consumer.addVertex(at, SIN[i + 1], BRIM_Y, COS[i + 1]).setColor(withAlpha(segmentColors[i + 1], edge));
            }
            for (int i = 0; i < SEGMENTS; i++) {
                consumer.addVertex(at, SIN[i + 1], BRIM_Y, COS[i + 1]).setColor(withAlpha(darker(segmentColors[i + 1], 4), edge));
                consumer.addVertex(at, SIN[i], BRIM_Y, COS[i]).setColor(withAlpha(darker(segmentColors[i], 4), edge));
                consumer.addVertex(at, 0, 0, 0).setColor(withAlpha(darker(segmentColors[i], 1), center));
            }
        });
        if (minecraft.screen instanceof InventoryScreen || minecraft.screen instanceof CreativeModeInventoryScreen) {
            return;
        }
        collector.submitCustomGeometry(pose, RenderTypes.lines(), (at, consumer) -> rim(at, consumer));
    }

    private void rim(PoseStack.Pose at, VertexConsumer consumer) {
        for (int i = 0; i < SEGMENTS; i++) {
            normal.set(SIN[i + 1] - SIN[i], 0, COS[i + 1] - COS[i]).normalize();
            consumer.addVertex(at, SIN[i], BRIM_Y, COS[i]).setColor(darker(segmentColors[i], 1) | 0xFF000000)
                .setNormal(at, normal).setLineWidth(RIM_WIDTH);
            consumer.addVertex(at, SIN[i + 1], BRIM_Y, COS[i + 1]).setColor(darker(segmentColors[i + 1], 1) | 0xFF000000)
                .setNormal(at, normal).setLineWidth(RIM_WIDTH);
        }
    }
}

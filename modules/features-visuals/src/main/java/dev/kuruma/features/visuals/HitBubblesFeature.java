package dev.kuruma.features.visuals;

import dev.kuruma.api.anim.Style2ShaderTheme;
import dev.kuruma.api.anim.Easing;
import dev.kuruma.api.client.Attacks;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.OverrideSlots.EffectLimits;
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
import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.MultiColorSetting;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.BooleanSupplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;

/**
 * The reference's HitBubbles: each hit leaves a glowing ring where it struck, facing back along
 * the swing, that grows in, holds, fades out and turns meanwhile. Or style 2's Hit Bubble
 * ({@link Style2HitBubbles}). Or the sixth style's bubble ({@link ExpandingHitBubbles}, ADR-0100),
 * growing out in front of the eyes on every attack. Or the seventh style's ({@link Style7Bubbles}, ADR-0432): a
 * portal-like square that tumbles at the side of the target.
 */
public final class HitBubblesFeature extends Feature implements WorldRender.Listener, Attacks.Listener {

    public enum ColorMode { SYNC, CUSTOM }

    public enum ColorCount { SOLO, DUO, TRIPLE, QUARTET }

    public enum ColorAnimation { WAVE, VERTEXES }

    public enum AnimationType { FADE, SCALE, BOTH }

    /** Style 1's bubbles, or style 2's Hit Bubble. */
    public enum Variant { STYLE1, STYLE2, STYLE6, STYLE7 }

    /** How style 2's ring is coloured. */
    public enum Style2Render { TEXTURE, SHADER }

    private final EnumSetting<Variant> variant = settings().enumValue("variant", Variant.class, Variant.STYLE1);
    private final BooleanSupplier style1 = () -> variant.value() == Variant.STYLE1;
    private final GroupSetting style2Group = settings().when(() -> variant.value() == Variant.STYLE2).group("style2");
    private final EnumSetting<Style2HitBubbles.Texture> style2Texture = settings().in(style2Group)
        .enumValue("style2texture", Style2HitBubbles.Texture.class, Style2HitBubbles.Texture.BUBBLE_1);
    private final EnumSetting<Style2Render> style2Render = settings().in(style2Group)
        .enumValue("style2render", Style2Render.class, Style2Render.TEXTURE);
    private final EnumSetting<Style2ShaderTheme> shaderTheme = settings().in(style2Group)
        .when(() -> style2Render.value() == Style2Render.SHADER)
        .enumValue("shadertheme", Style2ShaderTheme.class, Style2ShaderTheme.COSMOS);
    private final ColorSetting style2Color = settings().in(style2Group)
        .when(() -> style2Render.value() == Style2Render.TEXTURE).color("style2color", 0xFFFFFFFF);
    private final Style2HitBubbles style2Bubbles = new Style2HitBubbles();
    // The sixth style's bubble, with its defaults.
    private final GroupSetting style6Group = settings().when(() -> variant.value() == Variant.STYLE6).group("style6");
    private final FloatSetting style6Lifetime = settings().in(style6Group).steppedFloat("style6lifetime", 40, 10, 150, 5);
    private final EnumSetting<ExpandingHitBubbles.Texture> style6Texture = settings().in(style6Group)
        .enumValue("style6texture", ExpandingHitBubbles.Texture.class, ExpandingHitBubbles.Texture.BUBBLE_1);
    private final BooleanSetting style6ClientColor = settings().in(style6Group).bool("style6clientcolor", true);
    private final ColorSetting style6Color = settings().in(style6Group).when(() -> !style6ClientColor.get())
        .color("style6color", 0xFFFFFFFF);
    private final ExpandingHitBubbles expandingBubbles = new ExpandingHitBubbles();
    // The seventh style's bubble, with its defaults (ADR-0432).
    private final GroupSetting style7Group = settings().when(() -> variant.value() == Variant.STYLE7).group("style7");
    private final BooleanSetting style7ClientColor = settings().in(style7Group).bool("style7clientcolor", false);
    private final ColorSetting style7Color = settings().in(style7Group).when(() -> !style7ClientColor.get())
        .color("style7color", 0xFFFFFFFF);
    private final Style7Bubbles style7Bubbles = new Style7Bubbles();
    private final GroupSetting colors = settings().when(style1).group("colors");
    private final EnumSetting<ColorMode> colorMode = settings().in(colors).enumValue("colormode", ColorMode.class, ColorMode.SYNC);
    private final EnumSetting<ColorCount> colorCount = settings().in(colors).when(this::custom)
        .enumValue("colorcount", ColorCount.class, ColorCount.SOLO);
    private final MultiColorSetting customColors = settings().in(colors).when(this::custom)
        .multiColor("gradientcolors", new MultiColor(0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B));
    private final EnumSetting<ColorAnimation> colorAnimation = settings().in(colors).when(this::custom)
        .enumValue("coloranimation", ColorAnimation.class, ColorAnimation.WAVE);
    private final EnumSetting<RingTexture> style = settings().when(style1).enumValue("bubblestyle", RingTexture.class, RingTexture.PORTAL);
    private final EnumSetting<AnimationType> animationType = settings().when(style1).enumValue("animationtype", AnimationType.class, AnimationType.BOTH);
    private final GroupSetting duration = settings().when(style1).group("duration");
    private final FloatSetting appearDuration = settings().in(duration).floating("appearduration", 0.3f, 0.1f, 3.0f);
    private final FloatSetting existDuration = settings().in(duration).floating("existduration", 0.5f, 0.1f, 3.0f);
    private final FloatSetting disappearDuration = settings().in(duration).floating("disappearduration", 0.5f, 0.1f, 3.0f);
    private final GroupSetting animation = settings().when(style1).group("animation");
    private final EnumSetting<Easing> appearEasing = settings().in(animation).enumValue("appearinterpolation", Easing.class, Easing.BOUNCE);
    private final EnumSetting<Easing> disappearEasing = settings().in(animation).enumValue("disappearinterpolation", Easing.class, Easing.SMOOTH);
    private final FloatSetting rotateSpeed = settings().in(animation).floating("rotatespeed", 2.0f, 0.5f, 5.0f);
    private final FloatSetting scale = settings().in(animation).floating("scale", 0.75f, 0.5f, 2.0f);
    private final BooleanSetting onlyCrits = settings().when(style1).bool("onlycrits", false);

    private final List<Bubble> bubbles = new ArrayList<>();
    private final Rings rings = new Rings();
    private final Quaternionf orientation = new Quaternionf();
    private boolean lastAttackCrit;
    private WorldRender world;
    private Attacks attacks;
    private Overrides overrides;
    private ClientTheme theme;

    public HitBubblesFeature() {
        super("hitbubbles", FeatureCategory.PARTICLES);
    }

    private boolean custom() {
        return colorMode.value() == ColorMode.CUSTOM;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        theme = services.require(ClientTheme.class);
        world = services.require(WorldRender.class);
        attacks = services.require(Attacks.class);
        overrides = services.require(Overrides.class);
        world.addListener(this);
        attacks.addListener(this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (world != null) {
            world.removeListener(this);
        }
        if (attacks != null) {
            attacks.removeListener(this);
        }
        world = null;
        attacks = null;
        bubbles.clear();
        style2Bubbles.clear();
        expandingBubbles.clear();
        style7Bubbles.clear();
    }

    private static boolean critical(LocalPlayer player) {
        return player.getAttackStrengthScale(0.5f) > 0.9f && player.fallDistance > 0 && !player.onGround()
            && !player.onClimbable() && !player.isInWater() && !player.hasEffect(MobEffects.BLINDNESS)
            && !player.isPassenger() && !player.isSprinting();
    }

    @Override
    public void beforeAttack(Entity target) {
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null && player.getAttackStrengthScale(0.5f) > 0.9f) {
            lastAttackCrit = critical(player);
        }
    }

    @Override
    public void afterAttack(Entity target) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        if (variant.value() == Variant.STYLE6) {
            // The sixth style's bubble comes on every attack of another living entity.
            if (target instanceof net.minecraft.world.entity.LivingEntity && target != player
                && !EffectLimits.of(overrides).skipModuleParticles()) {
                expandingBubbles.attacked(minecraft);
            }
            return;
        }
        if (variant.value() == Variant.STYLE7) {
            // The seventh style's bubble comes on every attack of another living entity.
            if (!EffectLimits.of(overrides).skipModuleParticles()) {
                style7Bubbles.attacked(minecraft, target);
            }
            return;
        }
        if (target == null || player == null || onlyCrits.get() && !lastAttackCrit
            || EffectLimits.of(overrides).skipModuleParticles() || variant.value() == Variant.STYLE2) {
            return;
        }
        if (!(minecraft.hitResult instanceof EntityHitResult hit) || hit.getEntity() != target) {
            return;
        }
        Vec3 point = hit.getLocation();
        Vec3 direction = point.subtract(player.getEyePosition()).normalize();
        float yaw = (float) Math.toDegrees(Math.atan2(direction.z, direction.x)) - 90f;
        float pitch = (float) -Math.toDegrees(Math.asin(direction.y));
        bubbles.add(new Bubble(point, -yaw, pitch, System.nanoTime(), (float) ThreadLocalRandom.current().nextDouble(1, 3)));
    }

    /** Style 2's bubble comes when the hit is seen to land, on any living target. */
    @Override
    public void landed(Attacks.Hit hit) {
        if (variant.value() == Variant.STYLE2 && !EffectLimits.of(overrides).skipModuleParticles()) {
            style2Bubbles.hit(hit.target());
        }
    }

    private int[] palette() {
        if (!custom()) {
            return null;
        }
        int count = colorCount.value().ordinal() + 1;
        int[] result = new int[count];
        for (int i = 0; i < count; i++) {
            result[i] = customColors.value().get(i);
        }
        return result;
    }

    @Override
    public void render(WorldRender.Context context) {
        if (EffectLimits.of(overrides).skipModuleParticles()) {
            // As the reference, bubbles already shown go when particles are turned off.
            bubbles.clear();
            style2Bubbles.clear();
            expandingBubbles.clear();
            style7Bubbles.clear();
        }
        if (!style7Bubbles.isEmpty()) {
            style7Bubbles.render(context, style7ClientColor.get() ? theme.accent() : style7Color.get());
        }
        if (!expandingBubbles.isEmpty()) {
            int rgb = (style6ClientColor.get() ? theme.accent() : style6Color.get()) & 0xFFFFFF;
            expandingBubbles.render(context, style6Texture.value(), rgb, (long) (style6Lifetime.get() * 50.0f));
        }
        if (!style2Bubbles.isEmpty()) {
            style2Bubbles.render(context, style2Texture.value(),
                style2Render.value() == Style2Render.SHADER ? shaderTheme.value() : null, style2Color.get());
        }
        if (bubbles.isEmpty()) {
            return;
        }
        double appear = appearDuration.get();
        double exist = existDuration.get();
        double disappear = disappearDuration.get();
        double total = appear + exist + disappear;
        long nanos = System.nanoTime();
        bubbles.removeIf(bubble -> (nanos - bubble.born) / 1e9 >= total);
        RenderType type = style.value().texture.glow();
        if (bubbles.isEmpty() || type == null) {
            return;
        }
        long now = System.currentTimeMillis();
        int[] palette = palette();
        boolean cornered = colorAnimation.value() == ColorAnimation.VERTEXES;
        AnimationType motion = animationType.value();
        float speed = rotateSpeed.get();
        Vec3 camera = context.camera();
        var pose = context.pose().last();
        var consumer = context.buffers().getBuffer(type);
        for (Bubble bubble : bubbles) {
            double seconds = (nanos - bubble.born) / 1e9;
            float frames = Math.min((nanos - bubble.lastFrame) / 1e9f, 0.1f) * 60;
            bubble.lastFrame = nanos;
            bubble.angle -= bubble.spin * frames * Rings.turnFactor(seconds, appear, exist, disappear) * speed;
            float value = (float) Math.clamp(Rings.strength(seconds, appear, exist, disappear,
                appearEasing.value(), disappearEasing.value()), 0, 1);
            float alpha = motion == AnimationType.SCALE ? 1 : value;
            float size = 2 * scale.get() * (motion == AnimationType.FADE ? 1 : value);
            rings.color(theme.accent(), palette, cornered, alpha, now);
            orientation.rotationY((float) Math.toRadians(bubble.yaw)).rotateX((float) Math.toRadians(bubble.pitch))
                .rotateZ((float) Math.toRadians(bubble.angle));
            rings.square(consumer, pose, orientation, (float) (bubble.at.x - camera.x), (float) (bubble.at.y - camera.y),
                (float) (bubble.at.z - camera.z), size / 2);
        }
    }

    private static final class Bubble {
        final Vec3 at;
        final float yaw;
        final float pitch;
        final long born;
        final float spin;
        long lastFrame;
        float angle;

        Bubble(Vec3 at, float yaw, float pitch, long born, float spin) {
            this.at = at;
            this.yaw = yaw;
            this.pitch = pitch;
            this.born = born;
            this.spin = spin;
            this.lastFrame = born;
        }
    }
}

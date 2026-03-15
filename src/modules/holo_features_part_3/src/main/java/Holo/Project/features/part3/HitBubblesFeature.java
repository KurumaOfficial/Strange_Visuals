п/**
 * HitBubblesFeature — 3D-пузыри при ударе (F040).
 *
 * <p>1:1 порт оригинального модуля {@code HitBubbles} (PARTICLES/OTHER).</p>
 *
 * <h2>Настройки (13 шт., 4 группы):</h2>
 *
 * <h3>Группа «Colors» (4 настройки):</h3>
 * <ul>
 *   <li>{@code color_mode}          — SelectSetting ["Sync","Custom"], default="Sync"</li>
 *   <li>{@code custom_colors_count} — SelectSetting ["Solo","Duo","Triple","Quartet"],
 *       default="Solo", visible: color_mode=Custom</li>
 *   <li>{@code custom_colors}       — MultiColorSetting 4 цвета, visible: color_mode=Custom</li>
 *   <li>{@code color_animation}     — SelectSetting ["Wave","Vertexes"], default="Wave",
 *       visible: color_mode=Custom</li>
 * </ul>
 *
 * <h3>Одиночные настройки:</h3>
 * <ul>
 *   <li>{@code bubble_texture}  — SelectSetting ["Default","Bold","Portal","Holo"],
 *       default="Portal"</li>
 *   <li>{@code animation_type} — SelectSetting ["Fade","Scale","Both"], default="Both"</li>
 *   <li>{@code only_crits}     — BooleanSetting, default=false</li>
 * </ul>
 *
 * <h3>Группа «Duration» (3 настройки):</h3>
 * <ul>
 *   <li>{@code appear_duration}    — FloatSetting, default=0.3, range[0.1, 3.0]</li>
 *   <li>{@code exist_duration}     — FloatSetting, default=0.5, range[0.1, 3.0]</li>
 *   <li>{@code disappear_duration} — FloatSetting, default=0.5, range[0.1, 3.0]</li>
 * </ul>
 *
 * <h3>Группа «Animation» (4 настройки):</h3>
 * <ul>
 *   <li>{@code appear_interpolation}    — SelectSetting 11 интерполяций, default="Bounce"</li>
 *   <li>{@code disappear_interpolation} — SelectSetting 11 интерполяций, default="Smooth"</li>
 *   <li>{@code rotate_speed}            — FloatSetting, default=2.0, range[0.5, 5.0]</li>
 *   <li>{@code scale}                   — FloatSetting, default=0.75, range[0.5, 2.0]</li>
 * </ul>
 *
 * <h2>Логика (1:1 с оригиналом):</h2>
 * <pre>
 *   // AttackEvent PRE:
 *   if (attackCooldown > 0.9F) wasLastAttackCrit = isCrit();
 *
 *   // AttackEvent POST:
 *   if (target != null && (!onlyCrits || wasLastAttackCrit)):
 *       direction = (hitPos - eyePos).normalize()
 *       yaw   = atan2(dir.z, dir.x) - 90° (→ -yaw при добавлении)
 *       pitch = -asin(dir.y)
 *       bubbles.add(Bubble(hitPos, -yaw, pitch, new StopWatch()))
 *
 *   // WorldRenderEvent:
 *   removeIf(elapsed > totalDuration)
 *   for (bubble): updateRotation → updateAnimation → renderBubble
 * </pre>
 *
 * <h2>Текстуры (holo_core namespace):</h2>
 * <ul>
 *   <li>Default → {@code holo_core:textures/gui/circles/circle.png}</li>
 *   <li>Bold    → {@code holo_core:textures/gui/circles/circle_bold.png}</li>
 *   <li>Portal  → {@code holo_core:textures/gui/circles/portal.png}</li>
 *   <li>Holo    → {@code holo_core:textures/gui/circles/holo.png}</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.features.part3;

import Holo.Project.api.event.events.AttackEvent;
import Holo.Project.api.event.events.WorldRenderEvent;
import Holo.Project.api.feature.Feature;
import Holo.Project.api.feature.FeatureCategory;
import Holo.Project.api.feature.context.FeatureContext;
import Holo.Project.api.feature.context.RenderContext;
import Holo.Project.api.feature.setting.MultiColorSetting;
import Holo.Project.api.feature.setting.FeatureSettings;
import Holo.Project.api.feature.setting.impl.AbstractFeatureSettings;
import Holo.Project.api.feature.setting.impl.BooleanSettingImpl;
import Holo.Project.api.feature.setting.impl.FloatSettingImpl;
import Holo.Project.api.feature.setting.impl.GroupSettingImpl;
import Holo.Project.api.feature.setting.impl.MultiColorSettingImpl;
import Holo.Project.api.feature.setting.impl.SelectSettingImpl;
import Holo.Project.api.theme.ThemeColorService;
import Holo.Project.api.theme.ThemeType;
import Holo.Project.api.util.HoloLogger;
import Holo.Project.rendering.animation.Interpolation;
import Holo.Project.rendering.animation.Interpolations;
import Holo.Project.rendering.animation.ThreeStageAnimation;
import Holo.Project.rendering.util.ColorUtil;
import Holo.Project.rendering.util.Render3DUtil;
import Holo.Project.rendering.util.StopWatch;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector4i;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public final class HitBubblesFeature implements Feature {

    // ═══════════════════════════════════════════════════════════════════════════════
    // STATE
    // ═══════════════════════════════════════════════════════════════════════════════

    private final HitBubblesSettings settings = new HitBubblesSettings();

    /** Активные пузыри. */
    private final List<Bubble> bubbles = new ArrayList<>();

    /** Был ли последний удар критическим. 1:1: wasLastAttackCrit */
    private boolean wasLastAttackCrit = false;

    /** ThemeColorService для Sync-режима. */
    @Nullable
    private ThemeColorService colorService;

    /** Логируем отсутствие colorService только один раз. */
    private boolean colorServiceWarned = false;

    // ═══════════════════════════════════════════════════════════════════════════════
    // FEATURE INTERFACE
    // ═══════════════════════════════════════════════════════════════════════════════

    @Override @NotNull
    public String id() { return "hit_bubbles"; }

    @Override @NotNull
    public String displayName() { return "HitBubbles"; }

    @Override @NotNull
    public String description() {
        return "Show 3D bubble circles at the point of attack";
    }

    @Override @NotNull
    public FeatureCategory category() { return FeatureCategory.OTHER; }

    @Override @NotNull
    public FeatureSettings settings() { return settings; }

    /** Проверка enabled-флага. 1:1: HitSoundsFeature.isEnabled() */
    private boolean isEnabled() {
        return settings.enabled().isEnabled();
    }

    @Override
    public void onRegister(@NotNull FeatureContext ctx) {
        colorService = ctx.services().get(ThemeColorService.class).orElse(null);
        if (colorService == null) {
            HoloLogger.warn("[HitBubblesFeature] ThemeColorService not found — Sync color will use white fallback");
        }

        ctx.eventBus().subscribe(AttackEvent.class, this::onAttack);
        ctx.eventBus().subscribe(WorldRenderEvent.class, this::onWorldRender);
    }

    @Override public void onEnable(@NotNull FeatureContext ctx) {}

    @Override
    public void onDisable(@NotNull FeatureContext ctx) {
        // 1:1: deactivate() — очищаем все пузыри
        bubbles.clear();
    }

    @Override public void onRender(@NotNull RenderContext ctx) {}

    // ═══════════════════════════════════════════════════════════════════════════════
    // EVENT HANDLERS
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * 1:1: {@code HitBubbles.onAttack(EventAttack)}
     */
    private void onAttack(AttackEvent event) {
        if (!isEnabled()) return;

        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null) return;

        if (event.isPre()) {
            // PRE: обновляем флаг крита
            if (mc.player.getAttackCooldownProgress(0.5F) > 0.9F) {
                wasLastAttackCrit = isCrit(mc.player);
            }
        } else {
            // POST: добавляем пузырь
            if (event.getTarget() == null) return;
            if (settings.onlyCrits.isEnabled() && !wasLastAttackCrit) return;

            Vec3d hitPos  = event.getHitPos();
            Vec3d fromPos = mc.player.getEyePos();
            Vec3d dir     = hitPos.subtract(fromPos).normalize();

            float yaw   = (float) Math.toDegrees(Math.atan2(dir.z, dir.x)) - 90.0F;
            float pitch = (float)(-Math.toDegrees(Math.asin(MathHelper.clamp(dir.y, -1.0, 1.0))));

            // 1:1: bubbles.add(new Bubble(point, -yaw, pitch, new StopWatch()))
            bubbles.add(new Bubble(hitPos, -yaw, pitch, new StopWatch()));
        }
    }

    /**
     * 1:1: {@code HitBubbles.onWorldRender(WorldRenderEvent)}
     */
    private void onWorldRender(WorldRenderEvent event) {
        if (!isEnabled()) return;

        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.world == null || mc.player == null) return;

        // Удаляем завершённые пузыри
        double totalDuration = getTotalAnimationDuration();
        bubbles.removeIf(b -> b.timer.elapsedTime() / 1000.0 > totalDuration);

        if (bubbles.isEmpty()) return;

        for (Bubble bubble : bubbles) {
            bubble.updateRotation(this);
            bubble.updateAnimation(this);
            renderBubble(bubble);
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // RENDERER (1:1 с HitBubblesRenderer.renderBubble)
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Рендерит один пузырь в мировом пространстве.
     *
     * <p>1:1: {@code HitBubblesRenderer.renderBubble(pos, yaw, pitch, timer, rotationAngle, module, animation)}
     * из оригинала.</p>
     */
    private void renderBubble(Bubble bubble) {
        ThreeStageAnimation animation = bubble.animation;
        if (animation == null) return;

        double elapsedSeconds = bubble.timer.elapsedTime() / 1000.0;
        if (animation.isFinished(elapsedSeconds)) return;

        double animValue = animation.getValue(elapsedSeconds);
        float  alpha     = calculateAlpha((float) animValue);
        float  scale     = calculateScale((float) animValue);

        Vector4i colors  = getBubbleColors(alpha);

        // 1:1: MatrixStack + camera transforms
        MinecraftClient mc = MinecraftClient.getInstance();
        Camera cam = mc.getEntityRenderDispatcher().camera;

        MatrixStack matrix = new MatrixStack();
        matrix.push();

        Vec3d targetPos = bubble.pos.subtract(cam.getPos());

        matrix.multiply(RotationAxis.POSITIVE_X.rotationDegrees(cam.getPitch()));
        matrix.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(cam.getYaw() + 180.0F));
        matrix.translate((float) targetPos.x, (float) targetPos.y, (float) targetPos.z);
        matrix.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(bubble.yaw));
        matrix.multiply(RotationAxis.POSITIVE_X.rotationDegrees(bubble.pitch));
        matrix.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(bubble.rotationAngle));

        MatrixStack.Entry entry = matrix.peek().copy();
        float size = 2.0F * scale;

        Render3DUtil.drawTexture(
            entry,
            getBubbleTexture(),
            -size / 2.0F, -size / 2.0F,
            size, size,
            colors,
            true  // depth = true
        );

        matrix.pop();
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // COLOR HELPERS (1:1 с HitBubblesRenderer)
    // ═══════════════════════════════════════════════════════════════════════════════

    private Vector4i getBubbleColors(float alpha) {
        if ("Custom".equals(settings.colorMode.value())) {
            int[] colors = getCustomColors();
            if (colors != null && colors.length > 0) {
                String animType = settings.colorAnimation.value();
                if ("Wave".equals(animType)) {
                    int c = getWaveColor(colors, alpha);
                    return new Vector4i(c, c, c, c);
                }
                if ("Vertexes".equals(animType)) {
                    return getVertexColors(colors, alpha);
                }
            }
        }

        // Sync — клиентский цвет темы
        int clientColor = getClientColor();
        int c = ColorUtil.multAlpha(clientColor, alpha);
        return new Vector4i(c, c, c, c);
    }

    private int getClientColor() {
        if (colorService != null) {
            return colorService.getClientColor(ThemeType.HUD, "theme1");
        }
        if (!colorServiceWarned) {
            colorServiceWarned = true;
            HoloLogger.warn("[HitBubblesFeature] ThemeColorService unavailable — using white (0xFFFFFFFF)");
        }
        return 0xFFFFFFFF; // fallback белый
    }

    private int getWaveColor(int[] colors, float alpha) {
        if (colors.length == 1) {
            return ColorUtil.multAlpha(colors[0], alpha);
        } else if (colors.length == 2) {
            int angle = (int)(System.currentTimeMillis() / 8L % 360L);
            angle = angle >= 180 ? 360 - angle : angle;
            return ColorUtil.multAlpha(ColorUtil.overCol(colors[0], colors[1], angle / 180.0F), alpha);
        } else {
            float timeProgress = (float)(System.currentTimeMillis() / 10L % ((long) colors.length * 360L)) / 360.0F;
            int index1 = (int) Math.floor(timeProgress) % colors.length;
            int index2 = (index1 + 1) % colors.length;
            float lerp = timeProgress - (int) Math.floor(timeProgress);
            return ColorUtil.multAlpha(ColorUtil.overCol(colors[index1], colors[index2], lerp), alpha);
        }
    }

    private Vector4i getVertexColors(int[] colors, float alpha) {
        if (colors.length == 1) {
            int c = ColorUtil.multAlpha(colors[0], alpha);
            return new Vector4i(c, c, c, c);
        } else {
            int c1 = getVertexGradientColor(0,   colors, alpha);
            int c2 = getVertexGradientColor(90,  colors, alpha);
            int c3 = getVertexGradientColor(180, colors, alpha);
            int c4 = getVertexGradientColor(270, colors, alpha);
            return new Vector4i(c1, c2, c3, c4);
        }
    }

    private int getVertexGradientColor(int angleOffset, int[] colors, float alpha) {
        if (colors.length == 1) {
            return ColorUtil.multAlpha(colors[0], alpha);
        }
        int angle = (int)((System.currentTimeMillis() / 8L + angleOffset) % 360L);
        if (colors.length == 2) {
            angle = angle >= 180 ? 360 - angle : angle;
            return ColorUtil.multAlpha(ColorUtil.overCol(colors[0], colors[1], angle / 180.0F), alpha);
        } else {
            float progress   = angle / 360.0F;
            float colorIndex = progress * colors.length;
            int index1 = (int) colorIndex % colors.length;
            int index2 = (index1 + 1) % colors.length;
            float lerp = colorIndex - (int) colorIndex;
            return ColorUtil.multAlpha(ColorUtil.overCol(colors[index1], colors[index2], lerp), alpha);
        }
    }

    private float calculateAlpha(float animValue) {
        String animType = settings.animationType.value();
        return "Scale".equals(animType) ? 1.0F : (float) Math.max(0.0, Math.min(1.0, animValue));
    }

    private float calculateScale(float animValue) {
        String animType = settings.animationType.value();
        float baseScale = settings.scale.value();
        if ("Fade".equals(animType)) {
            return baseScale;
        } else {
            float factor = (float) Math.max(0.0, Math.min(1.0, animValue));
            return baseScale * factor;
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // HELPERS
    // ═══════════════════════════════════════════════════════════════════════════════

    /** 1:1: HitBubbles.isCrit() */
    private boolean isCrit(ClientPlayerEntity player) {
        return player.getAttackCooldownProgress(0.5F) > 0.9F
            && player.fallDistance > 0.0F
            && !player.isOnGround()
            && !player.isClimbing()
            && !player.isTouchingWater()
            && !player.hasStatusEffect(StatusEffects.BLINDNESS)
            && !player.hasVehicle()
            && !player.isSprinting();
    }

    /** Суммарная длительность анимации. */
    double getTotalAnimationDuration() {
        return settings.appearDuration.value()
             + settings.existDuration.value()
             + settings.disappearDuration.value();
    }

    /** Создаёт ThreeStageAnimation из текущих настроек. */
    ThreeStageAnimation createAnimation() {
        Interpolation appear    = Interpolations.getByName(settings.appearInterpolation.value());
        Interpolation disappear = Interpolations.getByName(settings.disappearInterpolation.value());
        return new ThreeStageAnimation(
            settings.appearDuration.value(),
            settings.existDuration.value(),
            settings.disappearDuration.value(),
            appear, disappear
        );
    }

    /**
     * Текстура пузыря по текущей настройке.
     *
     * <p>1:1: {@code HitBubbles.getBubbleTexture()}, но с namespace holo_core.</p>
     */
    Identifier getBubbleTexture() {
        return switch (settings.bubbleTexture.value()) {
            case "Default" -> Identifier.of("holo_core", "textures/gui/circles/circle.png");
            case "Bold"    -> Identifier.of("holo_core", "textures/gui/circles/circle_bold.png");
            case "Portal"  -> Identifier.of("holo_core", "textures/gui/circles/portal.png");
            case "Holo"    -> Identifier.of("holo_core", "textures/gui/circles/holo.png");
            default        -> Identifier.of("holo_core", "textures/gui/circles/circle.png");
        };
    }

    /** Возвращает кастомные цвета в зависимости от colorCount. */
    @Nullable
    private int[] getCustomColors() {
        MultiColorSetting mc = settings.customColors;
        return switch (settings.customColorsCount.value()) {
            case "Solo"    -> new int[]{ mc.getColor(0) };
            case "Duo"     -> new int[]{ mc.getColor(0), mc.getColor(1) };
            case "Triple"  -> new int[]{ mc.getColor(0), mc.getColor(1), mc.getColor(2) };
            case "Quartet" -> new int[]{ mc.getColor(0), mc.getColor(1), mc.getColor(2), mc.getColor(3) };
            default        -> null;
        };
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // BUBBLE INNER CLASS (1:1 с оригиналом)
    // ═══════════════════════════════════════════════════════════════════════════════

    private static final class Bubble {
        final Vec3d pos;
        final float yaw;
        final float pitch;
        final StopWatch timer;

        float rotationAngle;
        final float angularVelocity;
        long lastUpdateTime;

        @Nullable
        ThreeStageAnimation animation;

        Bubble(Vec3d pos, float yaw, float pitch, StopWatch timer) {
            this.pos             = pos;
            this.yaw             = yaw;
            this.pitch           = pitch;
            this.timer           = timer;
            this.rotationAngle   = 0.0F;
            this.angularVelocity = (float) ThreadLocalRandom.current().nextDouble(1.0, 3.0);
            this.lastUpdateTime  = System.currentTimeMillis();
        }

        /** 1:1: updateAnimation(module) */
        void updateAnimation(HitBubblesFeature module) {
            if (animation == null) {
                animation = module.createAnimation();
            }
        }

        /** 1:1: updateRotation(module) */
        void updateRotation(HitBubblesFeature module) {
            long currentTime  = System.currentTimeMillis();
            float deltaTime   = (float)(currentTime - lastUpdateTime) / 1000.0F;
            lastUpdateTime    = currentTime;
            deltaTime         = Math.min(deltaTime, 0.1F);

            double elapsedSeconds = timer.elapsedTime() / 1000.0;
            if (animation == null) return;

            ThreeStageAnimation.AnimationStage stage = animation.getStage(elapsedSeconds);
            float frameTime       = 0.016666668F; // ~60fps
            float normalizedDelta = deltaTime / frameTime;
            float rotateSpeed     = module.settings.rotateSpeed.value();

            switch (stage) {
                case APPEAR, EXIST -> rotationAngle -= angularVelocity * normalizedDelta * rotateSpeed;
                case DISAPPEAR -> {
                    double disappearProgress = (elapsedSeconds
                        - animation.getAppearDuration()
                        - animation.getExistDuration())
                        / animation.getDisappearDuration();
                    float fadeFactor = (float)(1.0 - disappearProgress);
                    rotationAngle -= angularVelocity * normalizedDelta * fadeFactor * rotateSpeed;
                }
                case FINISHED -> {}
            }
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // SETTINGS CLASS
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Настройки HitBubbles.
     *
     * <p>Порядок settings() (1:1 с оригиналом):
     * enabled → [colorsGroup] → bubbleTexture → animationType → [durationGroup] → [animationGroup] → onlyCrits
     * </p>
     */
    public static final class HitBubblesSettings extends AbstractFeatureSettings {

        // ─── Поля (инициализируются в конструкторе) ───────────────────────────────

        // Colors group children
        public final SelectSettingImpl<String> colorMode;
        public final SelectSettingImpl<String> customColorsCount;
        /** 1:1: defaultColors = [-1499549, -13273872, -6596170, -409301] */
        public final MultiColorSettingImpl customColors;
        public final SelectSettingImpl<String> colorAnimation;

        // Standalone settings
        public final SelectSettingImpl<String> bubbleTexture;
        public final SelectSettingImpl<String> animationType;
        public final BooleanSettingImpl        onlyCrits;

        // Duration group children
        public final FloatSettingImpl appearDuration;
        public final FloatSettingImpl existDuration;
        public final FloatSettingImpl disappearDuration;

        // Animation group children
        public final SelectSettingImpl<String> appearInterpolation;
        public final SelectSettingImpl<String> disappearInterpolation;
        public final FloatSettingImpl          rotateSpeed;
        public final FloatSettingImpl          scale;

        // ─── Конструктор (регистрация в нужном порядке) ────────────────────────────

        public HitBubblesSettings() {
            // ── 1. Группа Colors ─────────────────────────────────────────────────
            colorMode = new SelectSettingImpl<>(
                "color_mode", "Color Mode", "Color source for bubbles",
                "Sync", List.of("Sync", "Custom")
            );
            customColorsCount = new SelectSettingImpl<>(
                "custom_colors_count", "Colors Count", "Number of custom colors",
                "Solo", List.of("Solo", "Duo", "Triple", "Quartet")
            );
            customColors = new MultiColorSettingImpl(
                "custom_colors", "Custom Colors", "Custom gradient colors",
                new int[]{ -1499549, -13273872, -6596170, -409301 },
                new String[]{ "Color 1", "Color 2", "Color 3", "Color 4" },
                true
            );
            colorAnimation = new SelectSettingImpl<>(
                "color_animation", "Color Animation", "Animation style for custom colors",
                "Wave", List.of("Wave", "Vertexes")
            );
            // visibleWhen для дочерних настроек группы
            customColorsCount.visibleWhen(() -> "Custom".equals(colorMode.value()));
            customColors.visibleWhen(()      -> "Custom".equals(colorMode.value()));
            colorAnimation.visibleWhen(()    -> "Custom".equals(colorMode.value()));

            register(new GroupSettingImpl(
                "colors_group", "Colors", null, false, true,
                List.of(colorMode, customColorsCount, customColors, colorAnimation)
            ));

            // ── 2. Standalone: bubbleTexture ─────────────────────────────────────
            bubbleTexture = register(new SelectSettingImpl<>(
                "bubble_texture", "Bubble Texture", "Texture style of the bubble",
                "Portal", List.of("Default", "Bold", "Portal", "Holo")
            ));

            // ── 3. Standalone: animationType ─────────────────────────────────────
            animationType = register(new SelectSettingImpl<>(
                "animation_type", "Animation Type", "How the bubble appears/disappears",
                "Both", List.of("Fade", "Scale", "Both")
            ));

            // ── 4. Группа Duration ───────────────────────────────────────────────
            appearDuration = new FloatSettingImpl(
                "appear_duration", "Appear Duration", "Duration of appear phase (seconds)",
                0.3F, 0.1F, 3.0F, 0.05F, "s", 2
            );
            existDuration = new FloatSettingImpl(
                "exist_duration", "Exist Duration", "Duration of exist phase (seconds)",
                0.5F, 0.1F, 3.0F, 0.05F, "s", 2
            );
            disappearDuration = new FloatSettingImpl(
                "disappear_duration", "Disappear Duration", "Duration of disappear phase (seconds)",
                0.5F, 0.1F, 3.0F, 0.05F, "s", 2
            );
            register(new GroupSettingImpl(
                "duration_group", "Duration", null, false, true,
                List.of(appearDuration, existDuration, disappearDuration)
            ));

            // ── 5. Группа Animation ──────────────────────────────────────────────
            appearInterpolation = new SelectSettingImpl<>(
                "appear_interpolation", "Appear Interpolation", "Easing for appear phase",
                "Bounce", List.of(Interpolations.getAllNames())
            );
            disappearInterpolation = new SelectSettingImpl<>(
                "disappear_interpolation", "Disappear Interpolation", "Easing for disappear phase",
                "Smooth", List.of(Interpolations.getAllNames())
            );
            rotateSpeed = new FloatSettingImpl(
                "rotate_speed", "Rotate Speed", "Rotation speed of the bubble",
                2.0F, 0.5F, 5.0F, 0.1F, "x", 1
            );
            scale = new FloatSettingImpl(
                "scale", "Scale", "Size of the bubble",
                0.75F, 0.5F, 2.0F, 0.05F, "x", 2
            );
            register(new GroupSettingImpl(
                "animation_group", "Animation", null, false, true,
                List.of(appearInterpolation, disappearInterpolation, rotateSpeed, scale)
            ));

            // ── 6. Standalone: onlyCrits ─────────────────────────────────────────
            onlyCrits = register(new BooleanSettingImpl(
                "only_crits", "Only Crits", "Only spawn bubbles on critical hits",
                false
            ));
        }
    }
}

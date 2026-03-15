/**
 * TargetHud HUD feature — targeted player information panel with particles.
 *
 * <h2>1:1 маппинг оригинала:</h2>
 * <pre>
 * modules/hud/TargetHud.java     →  TargetHudFeature (Feature, 25 настроек в 7 группах)
 * draggables/TargetHud.java      →  TargetHudFeature (HudElement) + TargetHudHudRenderer
 *
 * super("TargetHud", 10, 40, 100, 36, true)  →  defaultX=10, defaultY=40, canDrag=true
 *
 * scaleAnimation pluggable (Decelerate/Linear/EaseInOut, ms=animationSpeed)
 * healthAnimation DecelerateAnimation 150ms → manual lerp per tick
 *
 * visible(): scaleAnimation.getOutputFloat() > 0  →  isVisible(): cachedScaleAnimValue > 0
 * target tracking: crosshairTarget (EntityHitResult → PlayerEntity) + liveTime
 * particle spawning: hurtTime==9 && !sentParticles
 * </pre>
 *
 * <h2>MVP gaps:</h2>
 * <ul>
 *   <li>3D projection (ProjectionUtil) → skipped, 2D only works correctly</li>
 *   <li>Network2D links (SpatialGrid2D) → particles spawn, links not drawn</li>
 *   <li>blurShape → ShapeRenderer.drawRoundedRect (no Gaussian blur)</li>
 *   <li>VisibleUtils.canBeTargeted → simplified: entity.isAlive() check only</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.features.part3;

import Holo.Project.api.animation.Animation;
import Holo.Project.api.animation.AnimationFactory;
import Holo.Project.api.animation.Direction;
import Holo.Project.api.animation.EasingFunction;
import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.feature.Feature;
import Holo.Project.api.feature.FeatureCategory;
import Holo.Project.api.feature.context.FeatureContext;
import Holo.Project.api.feature.context.RenderContext;
import Holo.Project.api.feature.health.HealthStatus;
import Holo.Project.api.feature.setting.FeatureSettings;
import Holo.Project.api.feature.setting.impl.AbstractFeatureSettings;
import Holo.Project.api.feature.setting.impl.BooleanSettingImpl;
import Holo.Project.api.feature.setting.impl.FloatSettingImpl;
import Holo.Project.api.feature.setting.impl.GroupSettingImpl;
import Holo.Project.api.feature.setting.impl.MultiColorSettingImpl;
import Holo.Project.api.feature.setting.impl.MultiSelectSettingImpl;
import Holo.Project.api.feature.setting.impl.SelectSettingImpl;
import Holo.Project.api.feature.settings.TargetHudParticleState;
import Holo.Project.api.feature.settings.TargetHudParticleType;
import Holo.Project.api.feature.settings.TargetHudSettings;
import Holo.Project.api.hud.HudElement;
import Holo.Project.api.hud.HudManagerService;
import Holo.Project.api.util.HoloLogger;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

public final class TargetHudFeature implements Feature, HudElement, TargetHudSettings {

    // ══════════════════════════════════════════════════════════════════════════
    // DEFAULT POSITION (1:1: super("TargetHud", 10, 40, 100, 36, true))
    // ══════════════════════════════════════════════════════════════════════════

    private static final int DEFAULT_X = 10;
    private static final int DEFAULT_Y = 40;

    /** Default (Zenith) style dimensions. 1:1 original: updateDimensionsForStyle("Default"). */
    private static final int WIDTH_DEFAULT  = 100;
    private static final int HEIGHT_DEFAULT = 36;

    /** Round (Ares) style dimensions. 1:1 original: updateDimensionsForStyle("Round"). */
    private static final int WIDTH_ROUND    = 120;
    private static final int HEIGHT_ROUND   = 46;

    // ══════════════════════════════════════════════════════════════════════════
    // SERVICES
    // ══════════════════════════════════════════════════════════════════════════

    @Nullable private MinecraftClient  client;
    @Nullable private AnimationFactory animationFactory;
    private boolean hudManagerAvailable;

    // ══════════════════════════════════════════════════════════════════════════
    // ANIMATION STATE (1:1 original)
    // ══════════════════════════════════════════════════════════════════════════

    /**
     * Show/hide animation — pluggable type (Decelerate/Linear/EaseInOut).
     * 1:1: DecelerateAnimation 200ms (default), recreated on type/speed change.
     */
    @Nullable private Animation scaleAnimation;

    // ══════════════════════════════════════════════════════════════════════════
    // TARGET STATE (1:1 original)
    // ══════════════════════════════════════════════════════════════════════════

    /** Currently displayed target (may be lastTarget while liveTime is running). */
    @Nullable private volatile LivingEntity displayTarget;

    /** Last real crosshair target (for liveTime tracking). */
    @Nullable private LivingEntity lastTarget;

    /** Timestamp (ms) when crosshair target was lost. */
    private long lastTargetLostTime = 0L;

    // ══════════════════════════════════════════════════════════════════════════
    // HEALTH STATE
    // ══════════════════════════════════════════════════════════════════════════

    /**
     * Smoothly animated health bar width in pixels.
     * 1:1 original: healthAnimation (DecelerateAnimation 150ms) → manual lerp per tick.
     * Range: [0..61] for Default style; [0..68] for Round style.
     */
    private volatile float cachedAnimatedHealthVal = 0f;

    /** Scale animation output cached per tick for renderer thread. */
    private volatile float cachedScaleAnimValCached = 0f;

    /** Alpha cached per tick (1.0 when Fade/Both not active). */
    private volatile float cachedAlphaVal = 1f;

    // ══════════════════════════════════════════════════════════════════════════
    // PARTICLE STATE (1:1 original)
    // ══════════════════════════════════════════════════════════════════════════

    /** Active particle list — mutated on game thread, read via snapshot for renderer. */
    private final List<TargetHudParticle> particles = new ArrayList<>();

    /** Cached particle snapshots for current frame. */
    private volatile List<TargetHudParticleState> cachedParticlesSnapshot = List.of();

    /** Shared RNG for particle spawning. */
    private final Random rng = new Random();

    /**
     * Hurt-particle sentinel — true from hurtTime=9 until hurtTime=8.
     * 1:1 original: sentParticles / lastHurtTime logic.
     */
    private boolean sentParticles = false;
    private int lastHurtTime = 0;

    // ══════════════════════════════════════════════════════════════════════════
    // SETTINGS (25 настроек 1:1 с оригиналом)
    // ══════════════════════════════════════════════════════════════════════════

    private final TargetSettings settings = new TargetSettings();

    // ══════════════════════════════════════════════════════════════════════════
    // FEATURE — identity
    // ══════════════════════════════════════════════════════════════════════════

    @Override @NotNull public String id()           { return "target_hud"; }
    @Override @NotNull public String displayName()  { return "TargetHud"; }
    @Override @NotNull public String description()  { return "Targeted player information panel with particles"; }
    @Override @NotNull public FeatureCategory category() { return FeatureCategory.HUD; }
    @Override @NotNull public FeatureSettings settings()  { return settings; }

    // ══════════════════════════════════════════════════════════════════════════
    // HUD ELEMENT — identity & geometry
    // ══════════════════════════════════════════════════════════════════════════

    @Override @NotNull public String elementId()           { return "target_hud"; }
    @Override @NotNull public String elementDisplayName()  { return "TargetHud"; }

    /**
     * canDrag = true — 1:1 with original {@code super("TargetHud", 10, 40, 100, 36, true)}.
     */
    @Override public boolean canDrag() { return true; }

    @Override public int defaultX() { return DEFAULT_X; }
    @Override public int defaultY() { return DEFAULT_Y; }

    /**
     * Base width before scale — determined by style setting.
     * 1:1 original: updateDimensionsForStyle().
     */
    @Override
    public int getWidth(@NotNull DrawContext ctx) {
        return settings.style.value().equals("Round") ? WIDTH_ROUND : WIDTH_DEFAULT;
    }

    /**
     * Base height before scale — determined by style setting.
     * 1:1 original: updateDimensionsForStyle().
     */
    @Override
    public int getHeight(@NotNull DrawContext ctx) {
        return settings.style.value().equals("Round") ? HEIGHT_ROUND : HEIGHT_DEFAULT;
    }

    /**
     * Visible while animation output > 0.
     * 1:1 original: {@code scaleAnimation.isDirection(FORWARDS)} → element visible when
     * animating in OR fully shown. We extend to include the fade-out animation tail.
     */
    @Override
    public boolean isVisible() {
        if (client == null || client.player == null) return false;
        if (!settings.enabled().isEnabled()) return false;
        return cachedScaleAnimValCached > 0.001f;
    }

    /** Rendering delegated to active HUD theme (TargetHudHudRenderer). */
    @Override
    public void render(@NotNull DrawContext ctx, int x, int y, float delta) {}

    // ══════════════════════════════════════════════════════════════════════════
    // FEATURE — lifecycle
    // ══════════════════════════════════════════════════════════════════════════

    @Override
    public void onRegister(@NotNull FeatureContext ctx) {
        client           = ctx.client();
        animationFactory = ctx.services().require(AnimationFactory.class);

        // Register S018 service
        ctx.services().register(TargetHudSettings.class, this);

        HudManagerService hudManager = ctx.services().get(HudManagerService.class).orElse(null);
        if (hudManager == null) {
            hudManagerAvailable = false;
            HoloLogger.error("TargetHudFeature: HudManagerService not found — HUD element will not render");
            return;
        }
        hudManager.register(this);
        hudManagerAvailable = true;
        HoloLogger.info("TargetHudFeature: registered in HudManager; S018 TargetHudSettings service ready");
    }

    @Override
    public void onEnable(@NotNull FeatureContext ctx) {
        recreateScaleAnimation();
        resetState();
    }

    @Override
    public void onDisable(@NotNull FeatureContext ctx) {
        resetState();
    }

    @Override
    public void onTick(@NotNull FeatureContext ctx) {
        MinecraftClient mc = client;
        if (mc == null || mc.player == null || mc.world == null) return;
        if (scaleAnimation == null) recreateScaleAnimation();

        // ── 1. Resolve crosshair target ────────────────────────────────────
        LivingEntity crosshairEntity = resolveCrosshairTarget(mc);

        long now = System.currentTimeMillis();
        if (crosshairEntity != null) {
            // New target → start animation FORWARDS
            if (crosshairEntity != lastTarget) {
                lastTarget = crosshairEntity;
                // Reset hurt-particle state for new target
                sentParticles   = false;
                lastHurtTime    = 0;
                if (scaleAnimation != null) {
                    scaleAnimation.setDirection(Direction.FORWARDS);
                }
            }
            displayTarget  = crosshairEntity;
            lastTargetLostTime = now;
        } else {
            // No direct target — check liveTime
            long elapsedMs  = now - lastTargetLostTime;
            float liveTimeMs = settings.liveTime.value() * 1000f;
            if (lastTarget != null && elapsedMs < liveTimeMs) {
                // Keep showing lastTarget
                displayTarget = lastTarget.isAlive() ? lastTarget : null;
            } else {
                // liveTime expired → hide
                if (displayTarget != null) {
                    if (scaleAnimation != null) {
                        scaleAnimation.setDirection(Direction.BACKWARDS);
                    }
                    displayTarget = null;
                    particles.clear();
                }
            }
        }

        // ── 2. Update scale animation ──────────────────────────────────────
        float animVal = (scaleAnimation != null) ? (float) scaleAnimation.getOutputFloat() : 0f;

        String animMode = settings.animationMode.value();
        cachedScaleAnimValCached = animVal;
        // Fade alpha: if mode is "Scale" (no fade), alpha = 1.0
        cachedAlphaVal = animMode.equals("Scale") ? 1.0f : animVal;

        // ── 3. Update health animation ─────────────────────────────────────
        LivingEntity target = displayTarget;
        if (target != null && target.isAlive()) {
            float maxBarW    = settings.style.value().equals("Round") ? 68f : 61f;
            float hp         = Math.max(0f, target.getHealth());
            float maxHp      = Math.max(1f, target.getMaxHealth());
            float targetBarW = Math.max(2f, Math.min(hp / maxHp * maxBarW, maxBarW));
            // Decelerate lerp (1:1: healthAnimation DecelerateAnimation 150ms at 20 tps ≈ factor 0.15/tick)
            cachedAnimatedHealthVal += (targetBarW - cachedAnimatedHealthVal) * 0.15f;
        } else if (displayTarget == null) {
            cachedAnimatedHealthVal = 0f;
        }

        // ── 4. Hurt-triggered particle spawn ──────────────────────────────
        if (target != null && settings.particles.isEnabled() && !settings.particleMode.value().isEmpty()) {
            int hurtTime = target.hurtTime;
            // 1:1 original: hurtTime==9 && !sentParticles && hurtTime!=lastHurtTime
            if (hurtTime == 9 && !sentParticles && hurtTime != lastHurtTime) {
                sentParticles = true;
                lastHurtTime  = hurtTime;
                spawnParticlesOnHurt(target);
            }
            // 1:1 original: hurtTime==8 → sentParticles=false
            if (hurtTime == 8) {
                sentParticles = false;
            }
        }

        // ── 5. Update existing particles ──────────────────────────────────
        if (!particles.isEmpty()) {
            particles.removeIf(p -> !p.update());
        }

        // ── 6. Snapshot particles for renderer ────────────────────────────
        if (particles.isEmpty()) {
            cachedParticlesSnapshot = List.of();
        } else {
            List<TargetHudParticleState> snap = new ArrayList<>(particles.size());
            for (TargetHudParticle p : particles) {
                snap.add(p.snapshot());
            }
            cachedParticlesSnapshot = List.copyOf(snap);
        }
    }

    @Override
    public void onRender(@NotNull RenderContext ctx) {
        // Rendering delegated to active HUD theme (TargetHudHudRenderer)
    }

    @Override
    @NotNull
    public HealthStatus healthCheck() {
        if (!hudManagerAvailable) return HealthStatus.failed("HudManagerService not available");
        if (scaleAnimation == null) return HealthStatus.failed("AnimationFactory not available");
        return HealthStatus.ok();
    }

    // ══════════════════════════════════════════════════════════════════════════
    // TARGET HUD SETTINGS — all 25 setting accessors
    // ══════════════════════════════════════════════════════════════════════════

    // Appearance
    @Override @NotNull public String style()        { return settings.style.value(); }
    @Override @NotNull public String displayMode()  { return settings.displayMode.value(); }
    @Override public float liveTime()               { return settings.liveTime.value(); }

    // Display
    @Override public float scale()                  { return settings.scale.value(); }
    @Override public float backAlpha()              { return settings.backAlpha.value(); }
    @Override @NotNull public String animationType(){ return settings.animationType.value(); }
    @Override @NotNull public String animationMode(){ return settings.animationMode.value(); }
    @Override public int animationSpeedMs()         { return settings.animationSpeed.value().intValue(); }

    // Position
    @Override @NotNull public String anchor()       { return settings.anchor.value(); }
    @Override public float xOffset()                { return settings.xOffset.value(); }

    // Particles
    @Override public boolean particles()            { return settings.particles.isEnabled(); }
    @Override @NotNull public String particleSpawnLoc() { return settings.particleSpawnLoc.value(); }
    @Override @NotNull public Set<TargetHudParticleType> particleMode() { return settings.particleMode.value(); }
    @Override public int particleCount()            { return settings.particleCount.value().intValue(); }
    @Override public float particleSize()           { return settings.particleSize.value(); }
    @Override public float particleSpeed()          { return settings.particleSpeed.value(); }
    @Override public float particleLifetime()       { return settings.particleLifetime.value(); }

    // Particle colors
    @Override @NotNull public String particleColorMode()       { return settings.particleColorMode.value(); }
    @Override @NotNull public String particleColorCount()      { return settings.particleColorCount.value(); }
    @Override @NotNull public List<Integer> particleColors()   { return settings.particleColors.value(); }
    @Override @NotNull public String particleColorAnimation()  { return settings.particleColorAnimation.value(); }

    // Network
    @Override public float linkDistance()  { return settings.linkDistance.value(); }
    @Override public int maxLinks()        { return settings.maxLinks.value().intValue(); }

    // Runtime cache
    @Override @Nullable public LivingEntity cachedTarget()      { return displayTarget; }
    @Override public float cachedAnimatedHealth()               { return cachedAnimatedHealthVal; }
    @Override public float cachedScaleAnimValue()               { return cachedScaleAnimValCached; }
    @Override public float cachedAlpha()                        { return cachedAlphaVal; }
    @Override @NotNull public List<TargetHudParticleState> cachedParticles() { return cachedParticlesSnapshot; }

    // ══════════════════════════════════════════════════════════════════════════
    // HELPERS
    // ══════════════════════════════════════════════════════════════════════════

    /**
     * Resolves the crosshair target entity from MC's hit-result.
     * 1:1 original: crosshairTarget instanceof EntityHitResult && entity instanceof PlayerEntity.
     */
    @Nullable
    private LivingEntity resolveCrosshairTarget(@NotNull MinecraftClient mc) {
        if (mc.crosshairTarget == null) return null;
        if (mc.crosshairTarget.getType() != HitResult.Type.ENTITY) return null;
        if (!(mc.crosshairTarget instanceof EntityHitResult ehr)) return null;
        if (!(ehr.getEntity() instanceof PlayerEntity target)) return null;
        if (target == mc.player) return null;
        if (!target.isAlive()) return null;
        return target;
    }

    /**
     * Spawns particles on hurt event.
     * 1:1 original: spawnParticlesOnHurt() with style-dependent spawn offsets.
     */
    private void spawnParticlesOnHurt(@NotNull LivingEntity target) {
        Set<TargetHudParticleType> modes = settings.particleMode.value();
        if (modes.isEmpty()) return;

        boolean isRound = settings.style.value().equals("Round");
        boolean faceSpawn = settings.particleSpawnLoc.value().equals("Face");

        // 1:1 original spawn offsets
        float spawnX, spawnY;
        if (isRound) {
            spawnX = faceSpawn ? 23f : 48f + cachedAnimatedHealthVal;
            spawnY = faceSpawn ? 23f : 36.5f;
        } else {
            spawnX = faceSpawn ? 15f : 34f + cachedAnimatedHealthVal;
            spawnY = faceSpawn ? 18f : 28f;
        }

        int count  = settings.particleCount.value().intValue();
        float size = settings.particleSize.value();
        float spd  = settings.particleSpeed.value();
        float life = settings.particleLifetime.value();

        // Build eligible type list
        List<TargetHudParticleType> typeList = new ArrayList<>(modes);

        for (int i = 0; i < count; i++) {
            TargetHudParticleType type = typeList.get(rng.nextInt(typeList.size()));
            int color = resolveParticleColor(i, count, target);
            particles.add(new TargetHudParticle(spawnX, spawnY, type, color, spd, size, life, rng));
        }
    }

    /**
     * Resolves the ARGB color for a spawned particle.
     * "Sync" → accent color; "Custom" → cycle through configured colors.
     */
    private int resolveParticleColor(int index, int total, @NotNull LivingEntity target) {
        if (settings.particleColorMode.value().equals("Sync")) {
            // Sync: use the accent color (purple, same as other HUD renderers)
            return 0xFFCC55FF;
        }
        // Custom mode: cycle through enabled colors
        List<Integer> colors = settings.particleColors.value();
        if (colors.isEmpty()) return 0xFFFFFFFF;

        int colorCount = switch (settings.particleColorCount.value()) {
            case "Duo"     -> Math.min(2, colors.size());
            case "Triple"  -> Math.min(3, colors.size());
            case "Quartet" -> Math.min(4, colors.size());
            default        -> 1; // Solo
        };

        // Wave: cycle by index; Vertex: alternate
        String anim = settings.particleColorAnimation.value();
        int colorIndex = anim.equals("Wave")
                ? (int)((float)index / total * colorCount) % colorCount
                : index % colorCount;

        int raw = colors.get(Math.min(colorIndex, colors.size() - 1));
        // Ensure full alpha if stored without alpha component
        return (raw & 0xFF000000) == 0 ? (raw | 0xFF000000) : raw;
    }

    /**
     * Creates or recreates the scale animation based on current settings.
     * Called on onEnable() and when animation type/speed settings change.
     */
    private void recreateScaleAnimation() {
        AnimationFactory factory = animationFactory;
        if (factory == null) return;

        String type = settings.animationType.value();
        double ms   = settings.animationSpeed.value();

        scaleAnimation = switch (type) {
            case "Linear"    -> factory.linear((int) ms);
            case "EaseInOut" -> factory.create((int) ms, 1.0, EasingFunction.EASE_IN_OUT);
            default          -> factory.decelerate((int) ms); // "Decelerate"
        };
    }

    private void resetState() {
        displayTarget          = null;
        lastTarget             = null;
        lastTargetLostTime     = 0L;
        cachedAnimatedHealthVal = 0f;
        cachedScaleAnimValCached = 0f;
        cachedAlphaVal         = 1f;
        sentParticles          = false;
        lastHurtTime           = 0;
        particles.clear();
        cachedParticlesSnapshot = List.of();
        if (scaleAnimation != null) {
            scaleAnimation.reset();
        }
    }

    // ══════════════════════════════════════════════════════════════════════════
    // INNER SETTINGS CLASS — 25 settings in 7 groups (1:1 original)
    // ══════════════════════════════════════════════════════════════════════════

    private final class TargetSettings extends AbstractFeatureSettings {

        // ── Appearance ──────────────────────────────────────────────────────
        final SelectSettingImpl<String> style;
        final SelectSettingImpl<String> displayMode;

        // ── Display ─────────────────────────────────────────────────────────
        final FloatSettingImpl liveTime;
        final FloatSettingImpl scale;
        final FloatSettingImpl backAlpha;
        final SelectSettingImpl<String> animationType;
        final SelectSettingImpl<String> animationMode;
        final FloatSettingImpl animationSpeed;

        // ── Position ────────────────────────────────────────────────────────
        final SelectSettingImpl<String> anchor;
        final FloatSettingImpl xOffset;

        // ── Particles ───────────────────────────────────────────────────────
        final BooleanSettingImpl particles;
        final SelectSettingImpl<String> particleSpawnLoc;
        final MultiSelectSettingImpl<TargetHudParticleType> particleMode;
        final FloatSettingImpl particleCount;
        final FloatSettingImpl particleSize;
        final FloatSettingImpl particleSpeed;
        final FloatSettingImpl particleLifetime;

        // ── Particle Colors ─────────────────────────────────────────────────
        final SelectSettingImpl<String> particleColorMode;
        final SelectSettingImpl<String> particleColorCount;
        final MultiColorSettingImpl particleColors;
        final SelectSettingImpl<String> particleColorAnimation;

        // ── Network ─────────────────────────────────────────────────────────
        final FloatSettingImpl linkDistance;
        final FloatSettingImpl maxLinks;

        TargetSettings() {

            // ── 1. Appearance group ────────────────────────────────────────
            style = new SelectSettingImpl<>(
                "target_hud.style", "Style",
                "Visual style of the panel",
                "Default", List.of("Default", "Round")
            );
            displayMode = new SelectSettingImpl<>(
                "target_hud.display_mode", "Display Mode",
                null,
                "2D", List.of("2D", "3D")
            );
            register(new GroupSettingImpl(
                "target_hud.appearance", "Appearance",
                null, false, true,
                List.of(style, displayMode)
            ));

            // ── 2. Live time (top-level) ──────────────────────────────────
            liveTime = register(new FloatSettingImpl(
                "target_hud.live_time", "Live Time",
                "Seconds to display the last seen target",
                1.0f, 0.0f, 5.0f, 0.1f, "s", 1
            ));

            // ── 3. Display group ───────────────────────────────────────────
            scale = new FloatSettingImpl(
                "target_hud.scale", "Scale", null,
                1.0f, 0.5f, 2.0f, 0.05f, "×", 2
            );
            backAlpha = new FloatSettingImpl(
                "target_hud.back_alpha", "Background Alpha", null,
                0.5f, 0.0f, 1.0f, 0.05f, "", 2
            );
            animationType = new SelectSettingImpl<>(
                "target_hud.animation_type", "Animation Type", null,
                "Decelerate", List.of("Decelerate", "Linear", "EaseInOut")
            );
            animationMode = new SelectSettingImpl<>(
                "target_hud.animation_mode", "Animation Mode", null,
                "Both", List.of("Scale", "Fade", "Both")
            );
            animationSpeed = new FloatSettingImpl(
                "target_hud.animation_speed", "Animation Speed",
                "Duration of the show/hide animation",
                200f, 50f, 500f, 10f, "ms", 0
            );
            register(new GroupSettingImpl(
                "target_hud.display", "Display",
                null, false, true,
                List.of(scale, backAlpha, animationType, animationMode, animationSpeed)
            ));

            // ── 4. Position group (visible: 3D) ────────────────────────────
            anchor = new SelectSettingImpl<>(
                "target_hud.anchor", "Anchor",
                "Entity anchor point in 3D mode",
                "HEAD", List.of("HEAD", "BODY", "FEET")
            );
            xOffset = new FloatSettingImpl(
                "target_hud.x_offset", "X Offset",
                "Horizontal offset in 3D mode",
                0f, -100f, 100f, 1f, "px", 0
            );
            anchor.visibleWhen(() -> "3D".equals(displayMode.value()));
            xOffset.visibleWhen(() -> "3D".equals(displayMode.value()));
            GroupSettingImpl posGroup = new GroupSettingImpl(
                "target_hud.position", "Position",
                null, false, true, List.of(anchor, xOffset)
            );
            posGroup.visibleWhen(() -> "3D".equals(displayMode.value()));
            register(posGroup);

            // ── 5. Particles toggle (top-level) ────────────────────────────
            particles = register(new BooleanSettingImpl(
                "target_hud.particles", "Particles",
                "Enable particle effects on hit",
                true
            ));

            // ── 6. Particles group (visible: particles) ────────────────────
            particleSpawnLoc = new SelectSettingImpl<>(
                "target_hud.particle_spawn_loc", "Spawn Location", null,
                "Face", List.of("Face", "HP Bar")
            );
            particleMode = new MultiSelectSettingImpl<>(
                "target_hud.particle_mode", "Particle Types", null,
                TargetHudParticleType.class
            );
            particleCount = new FloatSettingImpl(
                "target_hud.particle_count", "Particle Count", null,
                7f, 1f, 20f, 1f, "", 0
            );
            particleSize = new FloatSettingImpl(
                "target_hud.particle_size", "Particle Size", null,
                6f, 4f, 10f, 0.5f, "px", 1
            );
            particleSpeed = new FloatSettingImpl(
                "target_hud.particle_speed", "Particle Speed", null,
                3f, 1f, 10f, 0.5f, "", 1
            );
            particleLifetime = new FloatSettingImpl(
                "target_hud.particle_lifetime", "Particle Lifetime", null,
                2f, 0.5f, 5f, 0.1f, "s", 1
            );
            particleSpawnLoc.visibleWhen(particles::isEnabled);
            particleMode.visibleWhen(particles::isEnabled);
            particleCount.visibleWhen(particles::isEnabled);
            particleSize.visibleWhen(particles::isEnabled);
            particleSpeed.visibleWhen(particles::isEnabled);
            particleLifetime.visibleWhen(particles::isEnabled);
            GroupSettingImpl partsGroup = new GroupSettingImpl(
                "target_hud.particles_settings", "Particle Settings",
                null, false, true,
                List.of(particleSpawnLoc, particleMode, particleCount,
                        particleSize, particleSpeed, particleLifetime)
            );
            partsGroup.visibleWhen(particles::isEnabled);
            register(partsGroup);

            // ── 7. Particle Color group (visible: particles) ───────────────
            particleColorMode = new SelectSettingImpl<>(
                "target_hud.particle_color_mode", "Color Mode", null,
                "Sync", List.of("Sync", "Custom")
            );
            particleColorCount = new SelectSettingImpl<>(
                "target_hud.particle_color_count", "Color Count", null,
                "Solo", List.of("Solo", "Duo", "Triple", "Quartet")
            );
            // Default colors: 1:1 original [-1499549, -13273872, -6596170, -409301]
            particleColors = new MultiColorSettingImpl(
                "target_hud.particle_colors", "Colors", null,
                new int[]{ -1499549, -13273872, -6596170, -409301 },
                new String[]{ "Color 1", "Color 2", "Color 3", "Color 4" },
                true
            );
            particleColorAnimation = new SelectSettingImpl<>(
                "target_hud.particle_color_animation", "Color Animation", null,
                "Wave", List.of("Wave", "Vertex")
            );
            particleColorMode.visibleWhen(particles::isEnabled);
            particleColorCount.visibleWhen(() -> particles.isEnabled() && "Custom".equals(particleColorMode.value()));
            particleColors.visibleWhen(() -> particles.isEnabled() && "Custom".equals(particleColorMode.value()));
            particleColorAnimation.visibleWhen(() -> particles.isEnabled() && "Custom".equals(particleColorMode.value()));
            GroupSettingImpl colorGroup = new GroupSettingImpl(
                "target_hud.particle_colors_settings", "Particle Colors",
                null, false, true,
                List.of(particleColorMode, particleColorCount, particleColors, particleColorAnimation)
            );
            colorGroup.visibleWhen(particles::isEnabled);
            register(colorGroup);

            // ── 8. Network group (visible: particles && Network2D selected) ─
            linkDistance = new FloatSettingImpl(
                "target_hud.link_distance", "Link Distance",
                "Maximum distance for a Network2D particle link",
                50f, 10f, 150f, 5f, "px", 0
            );
            maxLinks = new FloatSettingImpl(
                "target_hud.max_links", "Max Links",
                "Maximum connections per Network2D particle",
                3f, 1f, 10f, 1f, "", 0
            );
            linkDistance.visibleWhen(() -> particles.isEnabled()
                    && particleMode.isSelected(TargetHudParticleType.NETWORK2D));
            maxLinks.visibleWhen(() -> particles.isEnabled()
                    && particleMode.isSelected(TargetHudParticleType.NETWORK2D));
            GroupSettingImpl netGroup = new GroupSettingImpl(
                "target_hud.network", "Network",
                null, false, true, List.of(linkDistance, maxLinks)
            );
            netGroup.visibleWhen(() -> particles.isEnabled()
                    && particleMode.isSelected(TargetHudParticleType.NETWORK2D));
            register(netGroup);
        }
    }
}

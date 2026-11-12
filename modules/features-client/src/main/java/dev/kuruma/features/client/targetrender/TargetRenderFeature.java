package dev.kuruma.features.client.targetrender;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.theme.ThemeService;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.EntityHitResult;

import java.util.List;
import java.util.Objects;

/**
 * Soup-compatible TargetRender feature.
 *
 * <p>Tracks the living entity under the crosshair, keeps the last target for the configured follow
 * time, and renders the selected Legacy/Circle/Ghosts style with a 500 ms fade.</p>
 */
public final class TargetRenderFeature implements Feature {
    /** Stable feature identifier. */
    public static final String ID = "targetrender";
    private static boolean rawGhosts = true;
    private static boolean directGhostMesh = true;
    private static final float ANIMATION_MS = 500.0f;

    /**
     * Enables or disables the raw ghost billboard path for A/B profiling.
     *
     * @param enabled {@code true} to emit ghost quads directly when the world pose is identity
     */
    public static void setRawGhostsEnabled(boolean enabled) {
        rawGhosts = enabled;
    }

    /**
     * Returns whether the raw ghost billboard path is enabled.
     *
     * @return {@code true} when raw ghost quads are used
     */
    public static boolean rawGhostsEnabled() {
        return rawGhosts;
    }

    /**
     * Enables or disables the direct ghost vertex writer for A/B profiling.
     *
     * @param enabled {@code true} to write POSITION_TEX_COLOR vertices without BufferBuilder
     */
    public static void setDirectGhostMeshEnabled(boolean enabled) {
        directGhostMesh = enabled;
    }

    /**
     * Returns whether ghosts use the direct POSITION_TEX_COLOR writer.
     *
     * @return {@code true} when the direct writer is enabled
     */
    public static boolean directGhostMeshEnabled() {
        return directGhostMesh;
    }

    private final TargetRenderSettings settings;
    private final TargetRenderRenderer renderer;
    private boolean active;
    private LivingEntity target;
    private LivingEntity lastTarget;
    private long lastTargetMs;
    private float animation;
    private long lastFrameNs;
    private float espValue = 1.0f;
    private float espSpeed = 1.0f;
    private float previousEspValue;
    private float circleStep;
    private float previousCircleStep;
    private boolean flipSpeed;

    /**
     * Creates the TargetRender feature.
     *
     * @param theme active theme service
     */
    public TargetRenderFeature(ThemeService theme) {
        this.settings = new TargetRenderSettings();
        this.renderer = new TargetRenderRenderer(
            Objects.requireNonNull(theme, "theme")
        );
    }

    @Override
    public String id() {
        return ID;
    }

    @Override
    public FeatureCategory category() {
        return FeatureCategory.VISUALS;
    }

    @Override
    public boolean bindable() {
        return false;
    }

    @Override
    public List<Setting<?>> settings() {
        return settings.all();
    }

    @Override
    public void onRegister() {
        WorldRenderEvents.AFTER_ENTITIES.register(this::render);
    }

    @Override
    public void onEnable() {
        active = true;
        target = null;
        lastTarget = null;
        animation = 0.0f;
        lastFrameNs = 0L;
    }

    @Override
    public void onDisable() {
        active = false;
        target = null;
        lastTarget = null;
        animation = 0.0f;
        renderer.close();
    }

    @Override
    public void onTick() {
        if (!active) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        if (player == null || minecraft.level == null) {
            return;
        }
        LivingEntity previous = target;
        if (minecraft.hitResult instanceof EntityHitResult entityHit) {
            Entity entity = entityHit.getEntity();
            if (entity instanceof LivingEntity living
                && living.isAlive()
                && !living.isDeadOrDying()
                && player.distanceTo(living) <= settings.maxDistance()) {
                target = living;
            } else {
                target = null;
            }
        } else {
            target = null;
        }
        if (previous != null && target == null) {
            lastTargetMs = System.currentTimeMillis();
        }
        if (target != null) {
            lastTarget = target;
        }
        updateRotations();
    }

    private void updateRotations() {
        long currentTick = Minecraft.getInstance().level == null
            ? 0L
            : Minecraft.getInstance().level.getGameTime();
        if (lastTick == currentTick) {
            return;
        }
        lastTick = currentTick;
        previousEspValue = espValue;
        espValue += espSpeed * settings.speedMod();
        if (espSpeed > 25.0f) {
            flipSpeed = true;
        }
        if (espSpeed < -25.0f) {
            flipSpeed = false;
        }
        espSpeed = flipSpeed
            ? espSpeed - 0.5f * settings.speedMod()
            : espSpeed + 0.5f * settings.speedMod();
        previousCircleStep = circleStep;
        circleStep += 0.15f * settings.speedMod();
    }

    private long lastTick = -1L;

    private void render(WorldRenderContext context) {
        if (!active) {
            return;
        }
        LivingEntity renderTarget = resolveRenderTarget();
        updateAnimation(renderTarget != null);
        if (renderTarget == null || animation <= 0.001f) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        if (player == null) {
            return;
        }
        float partialTick = minecraft.getDeltaTracker().getGameTimeDeltaPartialTick(false);
        float red = Mth.clamp(
            (renderTarget.hurtTime - partialTick) / 10.0f,
            0.0f,
            1.0f
        );
        float circle = Mth.lerp(partialTick, previousCircleStep, circleStep);
        double esp = Mth.lerp(partialTick, previousEspValue, espValue);
        renderer.render(
            context,
            player,
            renderTarget,
            animation,
            red,
            partialTick,
            circle,
            esp,
            System.currentTimeMillis(),
            settings.style()
        );
    }

    private LivingEntity resolveRenderTarget() {
        if (target != null && valid(target)) {
            return target;
        }
        if (lastTarget == null || !valid(lastTarget)) {
            return null;
        }
        long followMs = (long) (settings.followTime() * 1000.0f);
        return System.currentTimeMillis() - lastTargetMs < followMs ? lastTarget : null;
    }

    LivingEntity currentTarget() {
        return target != null && valid(target) ? target : null;
    }

    private static boolean valid(LivingEntity entity) {
        return entity.isAlive() && !entity.isDeadOrDying();
    }

    private void updateAnimation(boolean visible) {
        long now = System.nanoTime();
        if (lastFrameNs == 0L) {
            lastFrameNs = now;
            return;
        }
        float deltaMs = (now - lastFrameNs) / 1_000_000.0f;
        lastFrameNs = now;
        float change = Math.min(deltaMs, 100.0f) / ANIMATION_MS;
        animation = visible
            ? Math.min(1.0f, animation + change)
            : Math.max(0.0f, animation - change);
    }
}

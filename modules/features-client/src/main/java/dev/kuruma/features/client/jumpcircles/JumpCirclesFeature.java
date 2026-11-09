package dev.kuruma.features.client.jumpcircles;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.theme.ThemeService;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Soup-compatible JumpCircles feature.
 *
 * <p>Disabled by default. Detects the local jump transition in the client tick, spawns a
 * three-stage billboard circle at the take-off position, and renders the active circles in the
 * after-entities pass.</p>
 */
public final class JumpCirclesFeature implements Feature {
    /** Stable feature identifier. */
    public static final String ID = "jumpcircles";

    private final JumpCirclesSettings settings;
    private final JumpCirclesRenderer renderer;
    private final List<JumpCircle> circles = new ArrayList<>();
    private boolean active;
    private boolean wasOnGround;
    private Object lastLevel;

    /**
     * Creates the JumpCircles feature.
     *
     * @param theme active theme service
     */
    public JumpCirclesFeature(ThemeService theme) {
        this.settings = new JumpCirclesSettings();
        this.renderer = new JumpCirclesRenderer(
            settings,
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
        lastLevel = null;
        Minecraft minecraft = Minecraft.getInstance();
        wasOnGround = minecraft.player != null && minecraft.player.onGround();
    }

    @Override
    public void onDisable() {
        active = false;
        circles.clear();
        lastLevel = null;
    }

    @Override
    public void onTick() {
        if (!active) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        if (minecraft.level == null || player == null) {
            return;
        }
        if (minecraft.level != lastLevel) {
            circles.clear();
            lastLevel = minecraft.level;
            wasOnGround = player.onGround();
        }
        boolean onGround = player.onGround();
        if (!onGround
            && wasOnGround
            && !player.isPassenger()
            && player.getDeltaMovement().y > 0.1) {
            circles.add(new JumpCircle(
                new Vec3(player.getX(), player.getY(), player.getZ()),
                System.currentTimeMillis(),
                settings.createAnimation(),
                1.0f + ThreadLocalRandom.current().nextFloat() * 2.0f
            ));
        }
        wasOnGround = onGround;
    }

    private void render(WorldRenderContext context) {
        if (!active) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level == null || minecraft.player == null) {
            return;
        }
        if (minecraft.level != lastLevel) {
            circles.clear();
            lastLevel = minecraft.level;
        }
        long now = System.currentTimeMillis();
        for (int i = 0; i < circles.size();) {
            JumpCircle circle = circles.get(i);
            if (circle.finished(now)) {
                circles.remove(i);
                continue;
            }
            circle.update(now, settings.rotateSpeed());
            i++;
        }
        renderer.render(context, circles, now);
    }
}

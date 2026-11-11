package dev.kuruma.features.client.jumpcircles;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.render.JumpService;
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
 * <p>Disabled by default. The living-entity hook publishes the local player's take-off position,
 * the feature spawns a three-stage billboard circle there, and the active circles render in the
 * after-entities pass. This matches Soup's {@code JumpEvent} hook instead of polling the
 * on-ground transition.</p>
 */
public final class JumpCirclesFeature implements Feature {
    /** Stable feature identifier. */
    public static final String ID = "jumpcircles";

    private final JumpCirclesSettings settings;
    private final JumpCirclesRenderer renderer;
    private final JumpService jumpService;
    private final List<JumpCircle> circles = new ArrayList<>();
    private boolean active;
    private Object lastLevel;

    /**
     * Creates the JumpCircles feature.
     *
     * @param theme       active theme service
     * @param jumpService local-player jump bridge
     */
    public JumpCirclesFeature(ThemeService theme, JumpService jumpService) {
        this.settings = new JumpCirclesSettings();
        this.renderer = new JumpCirclesRenderer(
            settings,
            Objects.requireNonNull(theme, "theme")
        );
        this.jumpService = Objects.requireNonNull(jumpService, "jumpService");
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
        circles.clear();
        jumpService.listen(this::onPlayerJump);
    }

    @Override
    public void onDisable() {
        active = false;
        jumpService.clear();
        circles.clear();
        lastLevel = null;
    }

    private void onPlayerJump(double x, double y, double z) {
        if (!active) {
            return;
        }
        circles.add(new JumpCircle(
            new Vec3(x, y, z),
            System.currentTimeMillis(),
            settings.createAnimation(),
            1.0f + ThreadLocalRandom.current().nextFloat() * 2.0f
        ));
    }

    int activeCircleCount() {
        return circles.size();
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

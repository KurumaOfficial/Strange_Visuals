package dev.kuruma.features.client.hitbubbles;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.features.client.combat.CriticalHit;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Soup-compatible HitBubbles feature.
 *
 * <p>Disabled by default. Spawns a billboard bubble at the hit point from the client attack
 * callback and animates it through the Soup three-stage appear/hold/disappear curve.</p>
 */
public final class HitBubblesFeature implements Feature {
    /** Stable feature identifier. */
    public static final String ID = "hitbubbles";

    private final HitBubblesSettings settings;
    private final HitBubblesRenderer renderer;
    private final List<HitBubble> bubbles = new ArrayList<>();
    private boolean active;
    private Object lastLevel;

    /**
     * Creates the HitBubbles feature.
     *
     * @param theme active theme service
     */
    public HitBubblesFeature(ThemeService theme) {
        this.settings = new HitBubblesSettings();
        this.renderer = new HitBubblesRenderer(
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
        return FeatureCategory.PARTICLES;
    }

    @Override
    public List<Setting<?>> settings() {
        return settings.all();
    }

    @Override
    public void onRegister() {
        AttackEntityCallback.EVENT.register((player, world, hand, entity, hitResult) -> {
            Minecraft minecraft = Minecraft.getInstance();
            if (!active || player != minecraft.player || minecraft.level == null) {
                return InteractionResult.PASS;
            }
            boolean crit = CriticalHit.isCritical(player);
            if (settings.onlyCrits() && !crit) {
                return InteractionResult.PASS;
            }
            Vec3 point = hitPoint(minecraft, entity);
            Vec3 from = player.getEyePosition();
            Vec3 direction = point.subtract(from);
            if (direction.lengthSqr() < 1.0e-6) {
                return InteractionResult.PASS;
            }
            direction = direction.normalize();
            float yaw = (float) Math.toDegrees(Math.atan2(direction.z, direction.x)) - 90.0f;
            float pitch = (float) -Math.toDegrees(Math.asin(direction.y));
            bubbles.add(new HitBubble(
                point,
                -yaw,
                pitch,
                System.currentTimeMillis(),
                settings.createAnimation(),
                1.0f + ThreadLocalRandom.current().nextFloat() * 2.0f
            ));
            return InteractionResult.PASS;
        });
        WorldRenderEvents.AFTER_ENTITIES.register(this::render);
    }

    @Override
    public void onEnable() {
        active = true;
    }

    @Override
    public void onDisable() {
        active = false;
        bubbles.clear();
        lastLevel = null;
    }

    private static Vec3 hitPoint(Minecraft minecraft, Entity target) {
        if (minecraft.hitResult instanceof EntityHitResult hit
            && hit.getEntity() == target) {
            return hit.getLocation();
        }
        return new Vec3(
            target.getX(),
            target.getY() + target.getBbHeight() / 2.0,
            target.getZ()
        );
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
            bubbles.clear();
            lastLevel = minecraft.level;
        }
        long now = System.currentTimeMillis();
        for (int i = 0; i < bubbles.size();) {
            HitBubble bubble = bubbles.get(i);
            if (bubble.finished(now)) {
                bubbles.remove(i);
                continue;
            }
            bubble.update(now, settings.rotateSpeed());
            i++;
        }
        renderer.render(context, bubbles, now);
    }
}

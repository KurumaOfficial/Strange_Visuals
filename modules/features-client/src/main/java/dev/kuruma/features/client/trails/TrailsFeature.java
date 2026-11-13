package dev.kuruma.features.client.trails;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.social.FriendService;
import dev.kuruma.api.theme.ThemeService;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/**
 * Soup-compatible Trails feature.
 *
 * <p>Builds per-player position history on the client tick and renders either a translucent ribbon
 * trail or additive Tail billboards in the after-entities pass.</p>
 */
public final class TrailsFeature implements Feature {
    /** Stable feature identifier. */
    public static final String ID = "trails";

    private final TrailsSettings settings;
    private final FriendService friends;
    private final ThemeService theme;
    private final Map<UUID, List<Trail>> trails = new HashMap<>();
    private final Deque<Trail> trailPool = new ArrayDeque<>();
    private final TrailsRenderer renderer;
    private boolean active;
    private ClientLevel lastLevel;

    /**
     * Creates the Trails feature.
     *
     * @param theme   active theme service
     * @param friends friend lookup
     */
    public TrailsFeature(ThemeService theme, FriendService friends) {
        this.settings = new TrailsSettings();
        this.friends = Objects.requireNonNull(friends, "friends");
        this.theme = Objects.requireNonNull(theme, "theme");
        this.renderer = new TrailsRenderer(settings, theme, friends);
    }

    @Override
    public String id() {
        return ID;
    }

    /**
     * Toggles trail frustum culling for the debug A/B switch.
     *
     * @param enabled culling state
     */
    public static void setCullingEnabled(boolean enabled) {
        TrailsRenderer.setCullingEnabled(enabled);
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
        WorldRenderEvents.END_EXTRACTION.register(context -> {
            if (active) {
                renderer.captureFrustum(context);
            } else {
                renderer.clearFrustum();
            }
        });
        WorldRenderEvents.AFTER_ENTITIES.register(this::render);
    }

    @Override
    public void onEnable() {
        active = true;
        lastLevel = null;
        renderer.clearFrustum();
        clearTrails();
    }

    @Override
    public void onDisable() {
        active = false;
        lastLevel = null;
        renderer.clearFrustum();
        clearTrails();
    }

    @Override
    public void onTick() {
        if (!active) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        ClientLevel level = minecraft.level;
        LocalPlayer self = minecraft.player;
        if (level == null || self == null) {
            return;
        }
        if (level != lastLevel) {
            clearTrails();
            lastLevel = level;
        }
        if (settings.players() == TrailPlayers.NONE) {
            return;
        }
        long now = System.currentTimeMillis();
        long lifetime = (long) (settings.trailDuration() * 1000.0f);
        int color = settings.colorMode() == TrailColorMode.CUSTOM
            ? settings.colors().color1()
            : theme.primaryClientColor();
        boolean firstPerson = minecraft.options.getCameraType().isFirstPerson();

        for (AbstractClientPlayer player : level.players()) {
            List<Trail> playerTrails = trails.computeIfAbsent(
                player.getUUID(),
                ignored -> new ArrayList<>()
            );
            if (player != self
                && (!settings.friends() || !friends.isFriend(player.getUUID()))) {
                recycle(playerTrails);
                continue;
            }
            if (!shouldRecord(player, self, firstPerson)) {
                continue;
            }
            double currentX = player.getX();
            double currentY = player.getY();
            double currentZ = player.getZ();
            double previousX = playerTrails.isEmpty()
                ? player.xo
                : playerTrails.getLast().toX();
            double previousY = playerTrails.isEmpty()
                ? player.yo
                : playerTrails.getLast().toY();
            double previousZ = playerTrails.isEmpty()
                ? player.zo
                : playerTrails.getLast().toZ();
            double dx = previousX - currentX;
            double dy = previousY - currentY;
            double dz = previousZ - currentZ;
            double distance = Math.sqrt(dx * dx + dy * dy + dz * dz);
            int subdivisions = Math.min(10, Math.max(1, (int) Math.ceil(distance * 3.0)));
            if (distance < 1.0e-4) {
                continue;
            }
            for (int index = 0; index < subdivisions; index++) {
                float from = (float) index / subdivisions;
                float to = (float) (index + 1) / subdivisions;
                Trail trail = trailPool.pollLast();
                if (trail == null) {
                    trail = new Trail();
                }
                trail.reset(
                    (float) (previousX + (currentX - previousX) * from),
                    (float) (previousY + (currentY - previousY) * from),
                    (float) (previousZ + (currentZ - previousZ) * from),
                    (float) (previousX + (currentX - previousX) * to),
                    (float) (previousY + (currentY - previousY) * to),
                    (float) (previousZ + (currentZ - previousZ) * to),
                    color,
                    player.getBbHeight(),
                    lifetime,
                    now
                );
                playerTrails.add(trail);
            }
        }
        for (List<Trail> playerTrails : trails.values()) {
            for (int index = playerTrails.size() - 1; index >= 0; index--) {
                Trail trail = playerTrails.get(index);
                if (trail.expired(now)) {
                    playerTrails.remove(index);
                    trailPool.addLast(trail);
                }
            }
        }
    }

    private void clearTrails() {
        for (List<Trail> playerTrails : trails.values()) {
            recycle(playerTrails);
        }
        trails.clear();
    }

    private void recycle(List<Trail> playerTrails) {
        for (int index = 0; index < playerTrails.size(); index++) {
            trailPool.addLast(playerTrails.get(index));
        }
        playerTrails.clear();
    }

    private boolean shouldRecord(
        AbstractClientPlayer player,
        LocalPlayer self,
        boolean firstPerson
    ) {
        if (player == self) {
            Vec3 velocity = player.getDeltaMovement();
            boolean moving = velocity.x != 0.0 || velocity.z != 0.0;
            return moving && (!settings.onlyF5() || !firstPerson);
        }
        return player.getX() != player.xo || player.getZ() != player.zo;
    }

    private void render(WorldRenderContext context) {
        if (!active) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        ClientLevel level = minecraft.level;
        LocalPlayer self = minecraft.player;
        if (level == null || self == null) {
            return;
        }
        if (level != lastLevel) {
            clearTrails();
            lastLevel = level;
        }
        if (trails.isEmpty()) {
            return;
        }
        float partialTick = minecraft.getDeltaTracker().getGameTimeDeltaPartialTick(false);
        renderer.render(context, level, self, trails, partialTick, System.currentTimeMillis());
    }
}

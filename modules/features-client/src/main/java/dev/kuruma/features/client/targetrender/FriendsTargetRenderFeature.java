package dev.kuruma.features.client.targetrender;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.social.FriendService;
import dev.kuruma.api.theme.ThemeService;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

/**
 * Soup-compatible FriendsTargetRender feature.
 *
 * <p>Every friend's crosshair is raycast each tick. When a friend looks at a living entity, the
 * selected Legacy/Circle/Ghosts style is rendered at that entity, with a 500 ms fade and the
 * configured follow time after the friend looks away.</p>
 */
public final class FriendsTargetRenderFeature implements Feature {
    /** Stable feature identifier. */
    public static final String ID = "friendstargetrender";
    private static final float ANIMATION_MS = 500.0f;
    private static final double MAX_FRIEND_TARGET_DISTANCE = 16.0;

    private final FriendService friends;
    private final TargetRenderFeature targetRender;
    private final FriendsTargetRenderSettings settings;
    private final TargetRenderRenderer renderer;
    private final Map<UUID, FriendTargetData> friendTargets = new HashMap<>();
    private final Set<UUID> seenFriends = new HashSet<>();
    private final Map<LivingEntity, RenderCandidate> uniqueTargets = new HashMap<>();
    private final List<RenderCandidate> candidatePool = new ArrayList<>();
    private int candidateCount;
    private boolean active;
    private long lastFrameNs;
    private long lastTick = -1L;
    private float espValue = 1.0f;
    private float espSpeed = 1.0f;
    private float previousEspValue;
    private float circleStep;
    private float previousCircleStep;
    private boolean flipSpeed;

    /**
     * Creates the feature.
     *
     * @param theme        active theme service
     * @param friends      friend lookup
     * @param targetRender local TargetRender feature used for priority
     */
    public FriendsTargetRenderFeature(
        ThemeService theme,
        FriendService friends,
        TargetRenderFeature targetRender
    ) {
        this.friends = Objects.requireNonNull(friends, "friends");
        this.targetRender = Objects.requireNonNull(targetRender, "targetRender");
        this.settings = new FriendsTargetRenderSettings();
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
        friendTargets.clear();
        lastFrameNs = 0L;
        lastTick = -1L;
    }

    @Override
    public void onDisable() {
        active = false;
        friendTargets.clear();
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
        long now = System.currentTimeMillis();
        seenFriends.clear();
        for (Entity entity : minecraft.level.entitiesForRendering()) {
            if (!(entity instanceof AbstractClientPlayer friend) || friend == player) {
                continue;
            }
            if (!friends.isFriendName(friend.getGameProfile().name())) {
                continue;
            }
            if (player.distanceTo(friend) > settings.maxDistance()) {
                friendTargets.remove(friend.getUUID());
                continue;
            }
            seenFriends.add(friend.getUUID());
            FriendTargetData data = friendTargets.computeIfAbsent(
                friend.getUUID(),
                ignored -> new FriendTargetData(friend)
            );
            data.friend = friend;
            LivingEntity previous = data.target;
            data.target = getFriendTarget(friend);
            if (data.target != null
                && (data.target.isDeadOrDying() || !data.target.isAlive())) {
                data.target = null;
            }
            if (data.target != null) {
                data.lastTarget = data.target;
            } else if (previous != null) {
                data.lastTargetTime = now;
            }
        }
        friendTargets.keySet().removeIf(uuid -> !seenFriends.contains(uuid));
        updateRotations(minecraft);
    }

    private void updateRotations(Minecraft minecraft) {
        long currentTick = minecraft.level == null ? 0L : minecraft.level.getGameTime();
        if (lastTick == currentTick) {
            return;
        }
        lastTick = currentTick;
        previousEspValue = espValue;
        float speedMod = settings.speedMod();
        espValue += espSpeed * speedMod;
        if (espSpeed > 25.0f) {
            flipSpeed = true;
        }
        if (espSpeed < -25.0f) {
            flipSpeed = false;
        }
        espSpeed = flipSpeed
            ? espSpeed - 0.5f * speedMod
            : espSpeed + 0.5f * speedMod;
        previousCircleStep = circleStep;
        circleStep += 0.15f * speedMod;
    }

    private void render(WorldRenderContext context) {
        if (!active || friendTargets.isEmpty()) {
            return;
        }
        long now = System.currentTimeMillis();
        long followMs = (long) (settings.followTime() * 1000.0f);
        LivingEntity playerTarget = targetRender.currentTarget();
        uniqueTargets.clear();
        for (int index = 0; index < candidatePool.size(); index++) {
            candidatePool.get(index).target = null;
        }
        candidateCount = 0;
        float frameDelta = frameDelta();

        for (FriendTargetData data : friendTargets.values()) {
            LivingEntity target = data.target != null ? data.target : data.lastTarget;
            if (target == null || !shouldShowTarget(target)) {
                data.animation = Math.max(0.0f, data.animation - frameDelta);
                continue;
            }
            boolean shouldRender = data.target != null
                && canFriendSeeTarget(data.friend, data.target);
            if (data.target == null && data.lastTarget != null) {
                shouldRender = now - data.lastTargetTime < followMs
                    && canFriendSeeTarget(data.friend, data.lastTarget)
                    && data.lastTarget.isAlive();
            }
            data.animation = shouldRender
                ? Math.min(1.0f, data.animation + frameDelta)
                : Math.max(0.0f, data.animation - frameDelta);
            if (data.lastTarget == null || data.animation <= 0.001f) {
                continue;
            }
            if (playerTarget == data.lastTarget
                && settings.priority() == FriendsTargetPriority.SELF) {
                continue;
            }
            RenderCandidate existing = uniqueTargets.get(data.lastTarget);
            if (existing == null) {
                RenderCandidate candidate;
                if (candidateCount < candidatePool.size()) {
                    candidate = candidatePool.get(candidateCount);
                } else {
                    candidate = new RenderCandidate();
                    candidatePool.add(candidate);
                }
                candidateCount++;
                candidate.target = data.lastTarget;
                candidate.animation = data.animation;
                uniqueTargets.put(data.lastTarget, candidate);
            } else if (data.animation > existing.animation) {
                existing.animation = data.animation;
            }
        }

        if (uniqueTargets.isEmpty()) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        if (player == null) {
            return;
        }
        float partialTick = minecraft.getDeltaTracker().getGameTimeDeltaPartialTick(false);
        float circle = Mth.lerp(partialTick, previousCircleStep, circleStep);
        double esp = Mth.lerp(partialTick, previousEspValue, espValue);
        TargetRenderStyle style = settings.style();
        for (RenderCandidate candidate : uniqueTargets.values()) {
            float red = Mth.clamp(
                (candidate.target.hurtTime - partialTick) / 10.0f,
                0.0f,
                1.0f
            );
            renderer.render(
                context,
                player,
                candidate.target,
                candidate.animation,
                red,
                partialTick,
                circle,
                esp,
                now,
                style
            );
        }
    }

    private float frameDelta() {
        long now = System.nanoTime();
        if (lastFrameNs == 0L) {
            lastFrameNs = now;
            return 0.0f;
        }
        float deltaMs = (now - lastFrameNs) / 1_000_000.0f;
        lastFrameNs = now;
        return Math.min(deltaMs, 100.0f) / ANIMATION_MS;
    }

    private boolean canFriendSeeTarget(AbstractClientPlayer friend, LivingEntity target) {
        if (friend == null || target == null) {
            return false;
        }
        return friend.distanceTo(target) <= MAX_FRIEND_TARGET_DISTANCE
            && friend.hasLineOfSight(target)
            && canBeTargeted(target);
    }

    private boolean shouldShowTarget(LivingEntity target) {
        if (target == Minecraft.getInstance().player) {
            return settings.showOn().selected().contains(FriendsTargetShowOn.SELF);
        }
        if (target instanceof net.minecraft.world.entity.player.Player player
            && friends.isFriendName(player.getGameProfile().name())) {
            return settings.showOn().selected().contains(FriendsTargetShowOn.FRIENDS);
        }
        return true;
    }

    private LivingEntity getFriendTarget(AbstractClientPlayer friend) {
        Minecraft minecraft = Minecraft.getInstance();
        float partialTick = minecraft.getDeltaTracker().getGameTimeDeltaPartialTick(false);
        float raycastDistance = friend.isCreative() ? 5.3f : 3.3f;
        Vec3 start = friend.getEyePosition(partialTick);
        Vec3 direction = friend.getViewVector(partialTick);
        Vec3 end = start.add(direction.scale(raycastDistance));
        AABB box = friend.getBoundingBox()
            .expandTowards(direction.scale(raycastDistance))
            .inflate(1.0);
        EntityHitResult result = ProjectileUtil.getEntityHitResult(
            friend,
            start,
            end,
            box,
            entity -> entity != friend
                && !entity.isSpectator()
                && entity.isAlive()
                && entity instanceof LivingEntity,
            raycastDistance * raycastDistance
        );
        if (result == null || !(result.getEntity() instanceof LivingEntity target)) {
            return null;
        }
        return canBeTargeted(target) ? target : null;
    }

    private static boolean canBeTargeted(LivingEntity target) {
        return target.isAlive() && !target.isDeadOrDying() && !target.isSpectator();
    }

    private static final class FriendTargetData {
        private AbstractClientPlayer friend;
        private LivingEntity target;
        private LivingEntity lastTarget;
        private long lastTargetTime;
        private float animation;

        private FriendTargetData(AbstractClientPlayer friend) {
            this.friend = friend;
        }
    }

    private static final class RenderCandidate {
        private LivingEntity target;
        private float animation;
    }
}

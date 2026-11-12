package dev.kuruma.features.client.killeffect;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.social.FriendService;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.api.world.ClientEntityIds;
import dev.kuruma.features.client.particles.ParticleColorMode;
import dev.kuruma.features.client.particles.ParticleGlyphs;
import dev.kuruma.features.client.particles.ParticleMode;
import dev.kuruma.features.client.particles.ParticlePhysics;
import dev.kuruma.features.client.particles.ParticleRenderer;
import dev.kuruma.features.client.particles.SyncCustomColorMode;
import dev.kuruma.features.client.particles.WorldParticle;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Soup-compatible KillEffect feature.
 *
 * <p>Tracks living entities, remembers attacks by the local player and friends, and spawns the
 * configured particle burst or a visual lightning bolt at the last known entity center when a
 * tracked entity dies.</p>
 */
public final class KillEffectFeature implements Feature {
    /** Stable feature identifier. */
    public static final String ID = "killeffect";

    private static final long ATTACK_TIMEOUT_MS = 5000L;

    private final KillEffectSettings settings;
    private final FriendService friends;
    private final ThemeService theme;
    private final ParticleRenderer renderer;
    private final List<WorldParticle> particles = new ArrayList<>();
    private final Map<Entity, TrackedEntity> tracked = new HashMap<>();
    private final Map<Entity, Long> recentAttacks = new HashMap<>();
    private final Map<Entity, Long> recentFriendAttacks = new HashMap<>();
    private final Set<Entity> seen = new HashSet<>();
    private final List<Entity> missingScratch = new ArrayList<>();
    private boolean active;
    private ClientLevel lastLevel;

    /**
     * Creates the KillEffect feature.
     *
     * @param theme   active theme service
     * @param friends friend lookup
     */
    public KillEffectFeature(ThemeService theme, FriendService friends) {
        this.settings = new KillEffectSettings();
        this.theme = Objects.requireNonNull(theme, "theme");
        this.friends = Objects.requireNonNull(friends, "friends");
        this.renderer = new ParticleRenderer(theme);
    }

    @Override
    public String id() {
        return ID;
    }

    @Override
    public FeatureCategory category() {
        return FeatureCategory.OTHER;
    }

    @Override
    public List<Setting<?>> settings() {
        return settings.all();
    }

    @Override
    public void onRegister() {
        KillSoundRegistry.register();
        AttackEntityCallback.EVENT.register((player, world, hand, entity, hitResult) -> {
            Minecraft minecraft = Minecraft.getInstance();
            if (!active
                || player != minecraft.player
                || minecraft.level == null
                || !(entity instanceof LivingEntity living)) {
                return InteractionResult.PASS;
            }
            recentAttacks.put(living, System.currentTimeMillis());
            return InteractionResult.PASS;
        });
        WorldRenderEvents.END_EXTRACTION.register(renderer::captureFrustum);
        WorldRenderEvents.AFTER_ENTITIES.register(this::render);
    }

    @Override
    public void onEnable() {
        active = true;
    }

    @Override
    public void onDisable() {
        active = false;
        clearState();
    }

    @Override
    public void onTick() {
        if (!active) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        ClientLevel level = minecraft.level;
        Player player = minecraft.player;
        if (level == null || player == null) {
            clearState();
            return;
        }
        if (level != lastLevel) {
            clearState();
            lastLevel = level;
        }
        long now = System.currentTimeMillis();
        for (int index = particles.size() - 1; index >= 0; index--) {
            if (particles.get(index).update()) {
                particles.remove(index);
            }
        }
        recentAttacks.entrySet().removeIf(entry -> now - entry.getValue() > ATTACK_TIMEOUT_MS);
        recentFriendAttacks
            .entrySet()
            .removeIf(entry -> now - entry.getValue() > ATTACK_TIMEOUT_MS);
        seen.clear();
        for (Entity entity : level.entitiesForRendering()) {
            if (!(entity instanceof LivingEntity living) || living == player) {
                continue;
            }
            seen.add(living);
            TrackedEntity track = tracked.computeIfAbsent(
                living,
                key -> new TrackedEntity(living)
            );
            track.capture(living, now);
            if (living.getHealth() < track.previousHealth) {
                Player attacker = living.getLastHurtByPlayer();
                if (attacker != null
                    && attacker != player
                    && friends.isFriend(attacker.getUUID())) {
                    recentFriendAttacks.put(living, now);
                }
            }
            if (track.wasAlive && (!living.isAlive() || living.isRemoved())) {
                onEntityKilled(living, track);
                continue;
            }
            track.previousHealth = living.getHealth();
            track.wasAlive = living.isAlive();
        }
        missingScratch.clear();
        for (Map.Entry<Entity, TrackedEntity> entry : tracked.entrySet()) {
            if (!seen.contains(entry.getKey())) {
                missingScratch.add(entry.getKey());
            }
        }
        for (Entity entity : missingScratch) {
            TrackedEntity track = tracked.get(entity);
            if (track == null) {
                continue;
            }
            long missingFor = now - track.lastSeen;
            if (missingFor > ATTACK_TIMEOUT_MS) {
                tracked.remove(entity);
                recentAttacks.remove(entity);
                recentFriendAttacks.remove(entity);
                continue;
            }
            if (missingFor <= 100L
                && track.wasAlive
                && track.previousHealth <= 2.0f
                && entity instanceof LivingEntity living
                && (recentAttacks.containsKey(entity)
                    || recentFriendAttacks.containsKey(entity))) {
                onEntityKilled(living, track);
            }
        }
    }

    private void onEntityKilled(LivingEntity entity, TrackedEntity track) {
        boolean local = recentAttacks.containsKey(entity);
        boolean friend = !local && recentFriendAttacks.containsKey(entity);
        boolean isPlayer = entity instanceof Player;
        if (local && settings.targetType().allows(isPlayer)) {
            applyEffect(track.center(), settings.effectType());
            playSoundIfEnabled();
        } else if (friend
            && settings.showForFriends()
            && settings.targetType().allows(isPlayer)) {
            applyEffect(track.center(), settings.friendEffectType());
            playSoundIfEnabled();
        }
        recentAttacks.remove(entity);
        recentFriendAttacks.remove(entity);
        tracked.remove(entity);
    }

    private void applyEffect(Vec3 position, KillEffectType type) {
        if (type == KillEffectType.PARTICLES) {
            spawnParticles(position);
        } else {
            spawnThunder(position);
        }
    }

    private void spawnParticles(Vec3 position) {
        ThreadLocalRandom random = ThreadLocalRandom.current();
        int color = settings.colorMode() == SyncCustomColorMode.SYNC
            ? theme.primaryClientColor()
            : settings.colors().color1();
        for (int index = 0; index < settings.amount(); index++) {
            ParticleMode mode = randomMode(random);
            ParticlePhysics physics = mode == ParticleMode.NETWORK
                ? ParticlePhysics.FLY
                : randomPhysics(random);
            String glyph = null;
            if (mode == ParticleMode.GLYPH) {
                glyph = ParticleGlyphs.randomGlyph(random);
            } else if (mode == ParticleMode.THINGS) {
                glyph = ParticleGlyphs.randomThing(random);
            }
            particles.add(new WorldParticle(
                (float) position.x,
                (float) position.y,
                (float) position.z,
                color,
                (float) (random.nextDouble() * 360.0),
                (float) (random.nextDouble() * 25.0 + 5.0),
                0.0f,
                mode,
                physics,
                glyph,
                settings.lifeTime(),
                settings.scale(),
                0.05f * settings.speed()
            ));
        }
    }

    private void spawnThunder(Vec3 position) {
        ClientLevel level = Minecraft.getInstance().level;
        if (level == null) {
            return;
        }
        LightningBolt lightning = new LightningBolt(EntityType.LIGHTNING_BOLT, level);
        lightning.setId(ClientEntityIds.allocate());
        lightning.setPos(position.x, position.y, position.z);
        lightning.setVisualOnly(true);
        level.addEntity(lightning);
    }

    private void playSoundIfEnabled() {
        if (!settings.soundEnabled()) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level == null || minecraft.player == null) {
            return;
        }
        SoundEvent sound = settings.soundType().soundEvent();
        minecraft.level.playLocalSound(
            minecraft.player.getX(),
            minecraft.player.getY(),
            minecraft.player.getZ(),
            sound,
            SoundSource.MASTER,
            settings.soundVolume(),
            settings.soundPitch(),
            false
        );
    }

    private ParticleMode randomMode(ThreadLocalRandom random) {
        List<ParticleMode> selected = settings.mode().selected();
        return selected.isEmpty()
            ? ParticleMode.STARS
            : selected.get(random.nextInt(selected.size()));
    }

    private ParticlePhysics randomPhysics(ThreadLocalRandom random) {
        List<ParticlePhysics> selected = settings.physics().selected();
        return selected.isEmpty()
            ? ParticlePhysics.EMERGE
            : selected.get(random.nextInt(selected.size()));
    }

    private void render(WorldRenderContext context) {
        if (!active || particles.isEmpty()) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level == null || minecraft.player == null) {
            return;
        }
        if (minecraft.level != lastLevel) {
            clearState();
            lastLevel = minecraft.level;
        }
        float partialTick = minecraft.getDeltaTracker()
            .getGameTimeDeltaPartialTick(false);
        renderer.render(
            context,
            particles,
            new ParticleRenderer.ParticleStyle(
                settings.colorMode() == SyncCustomColorMode.SYNC
                    ? ParticleColorMode.SYNC
                    : ParticleColorMode.CUSTOM,
                settings.colorCount(),
                settings.colors(),
                settings.colorAnimation(),
                settings.linkDistance()
            ),
            partialTick
        );
    }

    private void clearState() {
        particles.clear();
        tracked.clear();
        recentAttacks.clear();
        recentFriendAttacks.clear();
        seen.clear();
        missingScratch.clear();
        lastLevel = null;
    }

    private static final class TrackedEntity {
        private double x;
        private double y;
        private double z;
        private float height;
        private float previousHealth;
        private boolean wasAlive;
        private long lastSeen;

        private TrackedEntity(LivingEntity entity) {
            capture(entity, System.currentTimeMillis());
            this.previousHealth = entity.getHealth();
            this.wasAlive = entity.isAlive();
        }

        private void capture(LivingEntity entity, long now) {
            this.x = entity.getX();
            this.y = entity.getY();
            this.z = entity.getZ();
            this.height = entity.getBbHeight();
            this.lastSeen = now;
        }

        private Vec3 center() {
            return new Vec3(x, y + height / 2.0, z);
        }
    }
}

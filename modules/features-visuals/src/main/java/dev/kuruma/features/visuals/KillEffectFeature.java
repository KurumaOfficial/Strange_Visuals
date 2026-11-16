package dev.kuruma.features.visuals;

import dev.kuruma.api.client.Attacks;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.Sounds;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.IntSetting;
import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.MultiColorSetting;
import dev.kuruma.api.setting.MultiSelectSetting;
import dev.kuruma.features.visuals.particles.Particle;
import dev.kuruma.features.visuals.particles.ParticleColors;
import dev.kuruma.features.visuals.particles.ParticleLook;
import dev.kuruma.features.visuals.particles.ParticleSystem;
import dev.kuruma.features.visuals.particles.Physics;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

/**
 * The reference's KillEffect: when something the player hit in the last five seconds dies, a
 * burst of particles from its middle or a harmless lightning bolt, with an optional kill sound.
 * Death is read as the reference reads it from health, so a kill the server reports late (health
 * left at a sliver, then the entity gone) still counts. A friend's kill can show its own effect;
 * the client knows the attacker only when the game tells it (as in the reference).
 */
public final class KillEffectFeature extends Feature implements WorldRender.Listener, Attacks.Listener {

    public enum EffectType { PARTICLES, THUNDER }

    public enum TargetType { MOBS, PLAYER, BOTH }

    public enum ColorMode { SYNC, CUSTOM }

    public enum ColorCount { SOLO, DUO, TRIPLE, QUARTET }

    public enum ColorAnimation { WAVE, VERTEX }

    public enum KillSound {
        ABMISS("abmiss"), CRITOW("critow"), FINAL_BLINK("final_blink"), FINAL_POK("final_pok"), NEPTUNE("neptune"),
        RUST_HEADSHOT("rust_headshot"), WHII("whii");

        final String sound;

        KillSound(String file) {
            sound = "kill_sounds/" + file;
        }
    }

    private static final long ATTACK_TIMEOUT_MILLIS = 5000;
    /** Client-only lightning takes ids no server hands out, so it never stands in for a real entity. */
    private static int nextBoltId = Integer.MIN_VALUE / 2;

    private final GroupSetting effect = settings().group("effect");
    private final EnumSetting<EffectType> effectType = settings().in(effect).enumValue("effecttype", EffectType.class, EffectType.PARTICLES);
    private final EnumSetting<EffectType> friendEffectType = settings().in(effect)
        .enumValue("friendeffecttype", EffectType.class, EffectType.THUNDER);
    private final BooleanSetting showForFriends = settings().in(effect).bool("showforfriends", true);
    private final EnumSetting<TargetType> targetType = settings().in(effect).enumValue("targettype", TargetType.class, TargetType.BOTH);
    private final GroupSetting colors = settings().when(this::particles).group("colors");
    private final EnumSetting<ColorMode> colorMode = settings().in(colors).enumValue("colormode", ColorMode.class, ColorMode.SYNC);
    private final EnumSetting<ColorCount> colorCount = settings().in(colors).when(this::custom)
        .enumValue("colorcount", ColorCount.class, ColorCount.SOLO);
    private final MultiColorSetting customColors = settings().in(colors).when(this::custom)
        .multiColor("gradientcolors", new MultiColor(0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B));
    private final EnumSetting<ColorAnimation> colorAnimation = settings().in(colors).when(this::custom)
        .enumValue("coloranimation", ColorAnimation.class, ColorAnimation.WAVE);
    private final GroupSetting appearance = settings().when(this::particles).group("appearance");
    private final MultiSelectSetting<ParticleLook> looks = settings().in(appearance).multiSelect("mode", ParticleLook.class,
        List.of(ParticleLook.values()), List.of(ParticleLook.STARS, ParticleLook.HEARTS, ParticleLook.BLOOM));
    private final MultiSelectSetting<Physics> motions = settings().in(appearance).multiSelect("physics", Physics.class,
        List.of(Physics.FALL, Physics.FLY, Physics.EMERGE), List.of(Physics.EMERGE));
    private final FloatSetting scale = settings().in(appearance).floating("scale", 1.5f, 0.5f, 5);
    private final GroupSetting behavior = settings().when(this::particles).group("behavior");
    private final FloatSetting lifetime = settings().in(behavior).floating("lifetime", 3, 1, 10);
    private final FloatSetting speed = settings().in(behavior).floating("speed", 1, 0.1f, 3);
    private final IntSetting amount = settings().in(behavior).integer("amount", 30, 10, 70);
    private final FloatSetting linkDistance = settings().when(() -> particles() && looks.contains(ParticleLook.NETWORK))
        .floating("linkdistance", 1, 0.5f, 2);
    private final GroupSetting sound = settings().group("sound");
    private final BooleanSetting enableSound = settings().in(sound).bool("enablesound", false);
    private final EnumSetting<KillSound> soundType = settings().in(sound).when(enableSound::get)
        .enumValue("soundtype", KillSound.class, KillSound.NEPTUNE);
    private final FloatSetting soundVolume = settings().in(sound).when(enableSound::get).floating("soundvolume", 1, 0.1f, 2);
    private final FloatSetting soundPitch = settings().in(sound).when(enableSound::get).floating("soundpitch", 1, 0.5f, 2);

    private final ParticleSystem system = new ParticleSystem();
    private final Map<Entity, Long> attacked = new IdentityHashMap<>();
    private final Map<Entity, Long> attackedByFriends = new IdentityHashMap<>();
    private final Map<Entity, Health> tracked = new IdentityHashMap<>();
    private WorldRender world;
    private Attacks attacks;
    private Sounds sounds;
    private ClientTheme theme;
    private dev.kuruma.api.client.Friends friends;

    public KillEffectFeature() {
        super("killeffect", FeatureCategory.OTHER);
    }

    private boolean particles() {
        return effectType.value() == EffectType.PARTICLES
            || showForFriends.get() && friendEffectType.value() == EffectType.PARTICLES;
    }

    private boolean custom() {
        return colorMode.value() == ColorMode.CUSTOM;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        theme = services.require(ClientTheme.class);
        sounds = services.require(Sounds.class);
        friends = services.require(dev.kuruma.api.client.Friends.class);
        world = services.require(WorldRender.class);
        attacks = services.require(Attacks.class);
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
        system.clear();
        attacked.clear();
        attackedByFriends.clear();
        tracked.clear();
    }

    @Override
    public void afterAttack(Entity target) {
        if (target instanceof LivingEntity) {
            attacked.put(target, System.currentTimeMillis());
        }
    }

    @Override
    public void onTick(ServiceRegistry services) {
        Minecraft minecraft = Minecraft.getInstance();
        ClientLevel level = minecraft.level;
        if (minecraft.player == null || level == null) {
            return;
        }
        system.tick();
        long now = System.currentTimeMillis();
        attacked.values().removeIf(time -> now - time > ATTACK_TIMEOUT_MILLIS);
        attackedByFriends.values().removeIf(time -> now - time > ATTACK_TIMEOUT_MILLIS);
        for (Entity entity : level.entitiesForRendering()) {
            if (!(entity instanceof LivingEntity living) || entity == minecraft.player) {
                continue;
            }
            float health = living.getHealth();
            Health data = tracked.computeIfAbsent(entity, key -> new Health(health));
            if (health < data.previous && friends.isFriend(living.getLastHurtByMob())) {
                attackedByFriends.put(entity, now);
            }
            if (data.wasAlive && !living.isAlive()) {
                killedIfOurs(entity);
            } else if (data.previous > 0 && health <= 0) {
                killedIfOurs(entity);
            } else if (data.previous > 2.0f && health <= 2.0f
                && (attacked.containsKey(entity) || attackedByFriends.containsKey(entity))) {
                data.marked = true;
                data.markedAt = now;
            }
            data.previous = health;
            data.wasAlive = living.isAlive();
        }
        tracked.entrySet().removeIf(entry -> {
            Entity entity = entry.getKey();
            Health data = entry.getValue();
            if (data.marked && entity.isRemoved()) {
                killedIfOurs(entity);
                return true;
            }
            if (entity.isRemoved() || !entity.isAlive()) {
                if (data.previous <= 2.0f) {
                    killedIfOurs(entity);
                }
                return true;
            }
            if (data.marked && now - data.markedAt > 1000) {
                data.marked = false;
            }
            return false;
        });
    }

    /** Plays the effect when the player (or a friend) hit {@code entity} lately; each kill once. */
    private void killedIfOurs(Entity entity) {
        boolean ours = attacked.remove(entity) != null;
        boolean friend = attackedByFriends.remove(entity) != null && !ours;
        if (!ours && (!friend || !showForFriends.get())) {
            return;
        }
        boolean player = entity instanceof Player;
        if (targetType.value() == TargetType.PLAYER && !player || targetType.value() == TargetType.MOBS && player) {
            return;
        }
        Vec3 at = entity.position().add(0, entity.getBbHeight() / 2.0, 0);
        if ((friend ? friendEffectType.value() : effectType.value()) == EffectType.PARTICLES) {
            burst(at);
        } else {
            thunder(at);
        }
        if (enableSound.get()) {
            sounds.play(soundType.value().sound, soundVolume.get(), soundPitch.get());
        }
    }

    private void burst(Vec3 at) {
        ThreadLocalRandom random = ThreadLocalRandom.current();
        List<ParticleLook> chosen = looks.value().selected();
        List<Physics> moving = motions.value().selected();
        for (int i = 0; i < amount.get(); i++) {
            ParticleLook look = chosen.isEmpty() ? ParticleLook.STARS : chosen.get(random.nextInt(chosen.size()));
            Physics physics = look == ParticleLook.NETWORK ? Physics.FLY
                : moving.isEmpty() ? Physics.EMERGE : moving.get(random.nextInt(moving.size()));
            system.add(new Particle(look, physics, at.x, at.y, at.z, lifetime.get(), scale.get()).burst(speed.get() * 0.05f));
        }
    }

    private static void thunder(Vec3 at) {
        ClientLevel level = Minecraft.getInstance().level;
        if (level == null) {
            return;
        }
        LightningBolt bolt = new LightningBolt(EntityType.LIGHTNING_BOLT, level);
        bolt.setId(nextBoltId++);
        bolt.setPos(at);
        bolt.setVisualOnly(true);
        level.addEntity(bolt);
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
        if (system.isEmpty()) {
            return;
        }
        system.linkDistance(linkDistance.get());
        system.render(context, new ParticleColors(theme.accent(), palette(), colorAnimation.value() == ColorAnimation.VERTEX,
            System.currentTimeMillis()));
    }

    private static final class Health {
        float previous;
        boolean wasAlive = true;
        boolean marked;
        long markedAt;

        Health(float health) {
            previous = health;
        }
    }
}

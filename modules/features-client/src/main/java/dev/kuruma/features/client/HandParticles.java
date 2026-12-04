package dev.kuruma.features.client;

import java.util.IdentityHashMap;
import java.util.Map;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.particles.ColorParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.phys.Vec3;

/**
 * Gives off the particles the hand clips' table names for the item in the main hand (ADR-0443): leaves that fall from a held
 * leaf block as the player runs or swings, drops from a bucket, flakes from powder snow. Particles are the game's own and are
 * made on the client only, at the hand or at the block the player aims at; nothing is sent and nothing in the world changes.
 * The game's particles cannot take the table's size, life or gravity, so they fall as the game makes them fall.
 *
 * <p>Called once a tick. How often an emitter fires on a trigger is ours, the table gives none: running, mining and swinging
 * every {@link HandEmitter#HELD_EVERY} ticks, falling every {@link HandEmitter#FALL_EVERY}, and using the item once for each press.
 */
final class HandParticles {

    /** Where the item's centre is from the eye: forward, to the side of its hand, down; the top is {@link #TOP} above it. */
    private static final double FORWARD = 0.6;
    private static final double SIDE = 0.32;
    private static final double DOWN = 0.28;
    private static final double TOP = 0.18;

    /** The game's options for an emitter, made once (a particle the game does not have is {@link #NONE}). */
    private static final Map<HandEmitter, ParticleOptions> OPTIONS = new IdentityHashMap<>();
    private static final ParticleOptions NONE = ParticleTypes.CRIT;

    private HandParticles() {
    }

    /** Makes the particles of every emitter that fires; {@code aimed} is where the player's eye ray meets a block, or null. */
    static void emit(LocalPlayer player, HandEmitter[] emitters, int doing, int tick, Vec3 aimed) {
        ClientLevel level = (ClientLevel) player.level();
        RandomSource random = level.getRandom();
        for (HandEmitter emitter : emitters) {
            if (!emitter.fires(doing, tick, (float) player.fallDistance)) {
                continue;
            }
            ParticleOptions options = options(emitter);
            if (options == NONE) {
                continue;
            }
            Vec3 at;
            if (emitter.target() == HandEmitter.Target.BLOCK_FACE) {
                if (aimed == null) {
                    continue;
                }
                at = aimed;
            } else {
                at = hand(player, emitter.target() == HandEmitter.Target.ITEM_TOP);
            }
            boolean held = emitter.target() != HandEmitter.Target.BLOCK_FACE;
            for (int i = 0; i < emitter.count(); i++) {
                double x = at.x + (random.nextDouble() - 0.5) * 2.0 * emitter.spreadX();
                double y = at.y + (random.nextDouble() - 0.5) * 2.0 * emitter.spreadY();
                double z = at.z + (random.nextDouble() - 0.5) * 2.0 * emitter.spreadZ();
                double drift = held ? 0.02 : 0.0;
                level.addParticle(options, x, y, z, (random.nextDouble() - 0.5) * drift, 0.0,
                    (random.nextDouble() - 0.5) * drift);
            }
        }
    }

    /** The point of the item in the main hand, in the world: ahead of the eye, to the side of the hand, below it. */
    private static Vec3 hand(LocalPlayer player, boolean top) {
        Vec3 look = player.getLookAngle();
        Vec3 right = look.cross(new Vec3(0, 1, 0));
        right = right.lengthSqr() < 1.0e-6 ? new Vec3(1, 0, 0) : right.normalize();
        double side = player.getMainArm() == HumanoidArm.RIGHT ? SIDE : -SIDE;
        return player.getEyePosition().add(look.scale(FORWARD)).add(right.scale(side))
            .add(0, -DOWN + (top ? TOP : 0), 0);
    }

    private static ParticleOptions options(HandEmitter emitter) {
        ParticleOptions made = OPTIONS.get(emitter);
        if (made == null) {
            made = make(emitter);
            OPTIONS.put(emitter, made);
        }
        return made;
    }

    private static ParticleOptions make(HandEmitter emitter) {
        Identifier name = Identifier.tryParse(emitter.type());
        ParticleType<?> type = name == null ? null : BuiltInRegistries.PARTICLE_TYPE.getValue(name);
        if (type == ParticleTypes.CHERRY_LEAVES && emitter.tint() != HandEmitter.UNTINTED
            || type == ParticleTypes.TINTED_LEAVES) {
            // The game's cherry leaf has one colour; a tinted leaf is its own particle, which takes any.
            return ColorParticleOption.create(ParticleTypes.TINTED_LEAVES,
                emitter.tint() == HandEmitter.UNTINTED ? 0xFFFFFF : emitter.tint());
        }
        return type instanceof SimpleParticleType simple ? simple : NONE;
    }
}

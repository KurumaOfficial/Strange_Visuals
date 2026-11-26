package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.api.anim.Style2ShaderTheme;
import dev.kuruma.api.client.WorldRender;
import java.util.List;
import java.util.SplittableRandom;
import net.minecraft.SharedConstants;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.phys.Vec3;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 * The oracle of style 2's kill effect (ADR-0133): for every mode and look, what is played - the
 * bolt's and the shockwave's line vertices over their lives, the particles made (place, speed,
 * colour, size), the game's particles and lightning asked for - with both clocks and the
 * randomness fixed. Recorded from the earlier code and compared bit for bit. The particles' own
 * motion and drawing belong to {@link Style2Particles} and are recorded as the calls made to it.
 */
final class Style2KillEffectOracleTest {

    @BeforeAll
    static void bootstrap() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    void playsAsTheEarlierCodeDid() {
        OracleTrace trace = new OracleTrace();
        long[] nanos = {9_000_000_000L};
        long[] millis = {1_764_000_000_000L};
        SplittableRandom random = new SplittableRandom(2024);
        boolean[] available = {true};
        Style2KillEffect.World world = new Style2KillEffect.World() {
            @Override
            public void thunder(Vec3 at) {
                trace.line("thunder", at.x, at.y, at.z);
            }

            @Override
            public boolean particlesAvailable() {
                return available[0];
            }

            @Override
            public void particle(ParticleOptions particle, double x, double y, double z, double vx, double vy, double vz) {
                trace.line("game particle", BuiltInRegistries.PARTICLE_TYPE.getKey(particle.getType()), x, y, z, vx, vy, vz);
            }
        };
        Style2KillEffect.ParticleSystem particleEngine = new Style2KillEffect.ParticleSystem() {
            @Override
            public void update(List<Style2Particles.Particle> particles, long fadeIn, long fadeOut, double seconds) {
                trace.line("update", particles.size(), fadeIn, fadeOut, seconds);
            }

            final net.minecraft.client.renderer.rendertype.RenderType lines = RecordingWorld.stand("glow_lines");

            @Override
            public void render(WorldRender.Context context, List<Style2Particles.Particle> particles) {
                trace.line("particles", particles.size());
            }

            @Override
            public net.minecraft.client.renderer.rendertype.RenderType lines() {
                return lines;
            }
        };
        Style2KillEffect effect = new Style2KillEffect(() -> nanos[0], () -> millis[0], () -> random, world, particleEngine);
        SplittableRandom script = new SplittableRandom(8);
        Style2ShaderTheme[] themes = Style2ShaderTheme.values();
        int round = 0;
        for (Style2KillEffect.Mode mode : Style2KillEffect.Mode.values()) {
            for (int variant = 0; variant < 4; variant++) {
                round++;
                Style2ShaderTheme theme = variant % 2 == 0 ? themes[round % themes.length] : null;
                Style2KillEffect.Look look = new Style2KillEffect.Look(
                    variant == 1 ? Style2KillEffect.Lightning.VANILLA : Style2KillEffect.Lightning.CUSTOM,
                    variant >= 2 ? Style2KillEffect.ParticleStyle.THEME : Style2KillEffect.ParticleStyle.CUSTOM,
                    Style2Particles.Type.values()[round % Style2Particles.Type.values().length],
                    Style2KillEffect.VanillaParticle.values()[round % Style2KillEffect.VanillaParticle.values().length],
                    theme, themes[(round * 7) % themes.length], new int[] {0xFFFF4060, 0xFF40A0FF, 0xFFFFFFFF, 0x80102030}[variant],
                    new int[] {12, 3, 30, 1}[variant], new float[] {0.6f, 1.2f, 0.25f, 2f}[variant],
                    new float[] {2.5f, 1f, 4.2f, 1.04f}[variant], new float[] {2.2f, 0.5f, 5f, 3.3f}[variant],
                    new float[] {0.18f, 0.02f, 0.6f, 0.3f}[variant]);
                available[0] = variant != 3;
                Style2KillEffect.Victim victim = new Style2KillEffect.Victim(100 + round, new Vec3(script.nextDouble(-50, 50),
                    script.nextDouble(60, 80), script.nextDouble(-50, 50)), new float[] {1.8f, 0.6f, 2.9f, 1.95f}[variant],
                    script.nextDouble(-50, 50), script.nextDouble(60, 80), script.nextDouble(-50, 50));
                trace.line("play", mode, OracleTrace.record(look), OracleTrace.record(victim));
                effect.play(mode, victim, look);
                for (Style2Particles.Particle particle : effect.particles()) {
                    trace.line("made", particle.type, particle.x, particle.y, particle.z, particle.vx, particle.vy, particle.vz,
                        Integer.toHexString(particle.color), particle.size, particle.speed);
                }
                trace.line("empty", effect.isEmpty());
                for (int frame = 0; frame < 45; frame++) {
                    long step = frame % 7 == 3 ? 50 : 16;
                    millis[0] += step;
                    nanos[0] += step * 1_000_000L + frame;
                    if (frame % 3 == 0) {
                        effect.tick();
                    }
                    Vec3 camera = victim.position().add(script.nextDouble(-5, 5), script.nextDouble(0, 3), script.nextDouble(-5, 5));
                    trace.line("frame", frame, millis[0], camera.x, camera.y, camera.z);
                    boolean detail = frame % 6 == 0;
                    if (!detail) {
                        trace.beginDigest();
                    }
                    effect.render(new RecordingWorld(trace, new PoseStack(), camera, 0.25f), look);
                    if (!detail) {
                        trace.endDigest();
                    }
                }
                trace.line("empty after", effect.isEmpty());
                if (variant == 3) {
                    effect.clear();
                    trace.line("cleared", effect.isEmpty());
                }
            }
        }
        trace.verify("style2-kill-effect");
    }
}

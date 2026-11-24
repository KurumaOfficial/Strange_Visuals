package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.api.anim.Style2ShaderTheme;
import dev.kuruma.render.WorldTexture;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Random;
import java.util.SplittableRandom;
import net.minecraft.SharedConstants;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 * The oracle of style 2's trails (ADR-0133): every vertex of the pictures, their blooms and
 * flashes, and of the strip's walls and outlines, over a scripted walk - turning back over the
 * path, stopping, teleporting, swimming, first and third person - in both modes with every
 * colouring, the light switched, the lengths and lifetimes changed; the clock and both random
 * sources fixed. Recorded from the earlier code and compared bit for bit.
 */
final class Style2TrailsOracleTest {

    @BeforeAll
    static void bootstrap() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    private static final class Player implements Style2Trails.Mover {
        boolean present = true;
        double x = 3.5;
        double y = 64;
        double z = -7.25;
        double xo = x;
        double yo = y;
        double zo = z;
        float height = 1.8f;
        boolean swimming;
        double speedSq;
        boolean firstPerson;
        Quaternionf rotation = new Quaternionf();
        boolean textures = true;
        final Map<WorldTexture, RenderType> types = new IdentityHashMap<>();

        @Override
        public boolean present() {
            return present;
        }

        @Override
        public double x() {
            return x;
        }

        @Override
        public double y() {
            return y;
        }

        @Override
        public double z() {
            return z;
        }

        @Override
        public double xo() {
            return xo;
        }

        @Override
        public double yo() {
            return yo;
        }

        @Override
        public double zo() {
            return zo;
        }

        @Override
        public float height() {
            return height;
        }

        @Override
        public boolean swimming() {
            return swimming;
        }

        @Override
        public double horizontalSpeedSq() {
            return speedSq;
        }

        @Override
        public Vec3 position(float partialTick) {
            return new Vec3(xo + (x - xo) * partialTick, yo + (y - yo) * partialTick, zo + (z - zo) * partialTick);
        }

        @Override
        public boolean firstPerson() {
            return firstPerson;
        }

        @Override
        public Quaternionf cameraRotation() {
            return rotation;
        }

        @Override
        public RenderType additive(WorldTexture texture) {
            if (!textures) {
                return null;
            }
            return types.computeIfAbsent(texture, t -> RecordingWorld.stand("texture" + types.size()));
        }

        final RenderType quadsThrough = RecordingWorld.stand("glow_quads_through");
        final RenderType quads = RecordingWorld.stand("glow_quads");
        final RenderType linesThrough = RecordingWorld.stand("glow_wide_lines_through");
        final RenderType lines = RecordingWorld.stand("glow_wide_lines");

        @Override
        public RenderType quads(boolean through) {
            return through ? quadsThrough : quads;
        }

        @Override
        public RenderType wideLines(boolean through) {
            return through ? linesThrough : lines;
        }
    }

    @Test
    void trailsAsTheEarlierCodeDid() {
        OracleTrace trace = new OracleTrace();
        long[] millis = {1_764_000_000_000L};
        Player player = new Player();
        SplittableRandom scatter = new SplittableRandom(31);
        Style2Trails trails = new Style2Trails(() -> millis[0], new Random(17), () -> scatter, player);
        SplittableRandom script = new SplittableRandom(4);
        Style2ShaderTheme[] themes = Style2ShaderTheme.values();
        double heading = 0.3;
        Style2Trails.Look look = null;
        for (int frame = 0; frame < 3600; frame++) {
            if (frame % 300 == 0) {
                int phase = frame / 300;
                Style2Trails.Mode mode = phase % 2 == 0 ? Style2Trails.Mode.PARTICLES : Style2Trails.Mode.STRIP;
                look = new Style2Trails.Look(mode, new int[] {0xFF8C3CFF, 0xFFFFFFFF, 0x80FF0000, 0xFF00FFAA}[phase % 4],
                    Style2Trails.Colors.values()[phase % 3], phase % 4 == 3 ? themes[phase % themes.length] : null,
                    new float[] {1f, 0.4f, 2.5f, 1.3f}[phase % 4], new float[] {30f, 80f, 12f, 55f}[phase % 4],
                    new float[] {0.25f, 1f, 0.05f, 0.6f}[phase % 4], phase % 3 != 1, phase % 5 != 2,
                    new float[] {1f, 0.5f, 1.4f, 0.8f}[phase % 4], new float[] {6f, 1f, 18f, 10f}[phase % 4],
                    new float[] {70f, 100f, 25f, 45f}[phase % 4], new float[] {1.5f, 0.2f, 4f, 0.8f}[phase % 4], phase % 2 == 1
                    || phase == 4, phase % 4 == 2, phase % 6 == 4);
                trace.line("look", OracleTrace.record(look));
            }
            if (frame == 2000) {
                player.textures = false;
            }
            if (frame == 2100) {
                player.textures = true;
                player.present = false;
            }
            if (frame == 2130) {
                player.present = true;
            }
            if (frame == 2900) {
                trails.reset();
                trace.line("reset");
            }
            int gap = script.nextInt(10);
            millis[0] += gap < 7 ? 16 : gap < 9 ? 33 : 420;
            player.firstPerson = frame % 700 < 350;
            player.swimming = frame % 900 > 800;
            player.height = player.swimming ? 0.6f : 1.8f;
            player.rotation = new Quaternionf().rotationYXZ((float) heading, 0.2f, 0);
            if (frame % 3 == 0) {
                int kind = script.nextInt(20);
                player.xo = player.x;
                player.yo = player.y;
                player.zo = player.z;
                if (kind < 13) {
                    heading += script.nextDouble(-0.25, 0.25);
                    double speed = script.nextDouble(0.08, 0.35);
                    player.x += Math.cos(heading) * speed;
                    player.z += Math.sin(heading) * speed;
                    player.y += script.nextDouble(-0.05, 0.05);
                } else if (kind < 15) {
                    heading += Math.PI;
                } else if (kind < 17) {
                    player.x += script.nextDouble(-0.004, 0.004);
                } else if (kind < 18) {
                    player.x += script.nextDouble(-12, 12);
                    player.z += script.nextDouble(-12, 12);
                }
                double dx = player.x - player.xo;
                double dz = player.z - player.zo;
                player.speedSq = dx * dx + dz * dz;
                trails.tick(look);
                trace.line("tick", frame, millis[0], player.x, player.y, player.z);
            }
            float partial = (float) script.nextDouble();
            Vec3 camera = player.position(partial).add(-Math.cos(heading) * 3, 2, -Math.sin(heading) * 3);
            trace.line("frame", frame, millis[0], partial);
            boolean detail = frame % 100 == 0;
            if (!detail) {
                trace.beginDigest();
            }
            trails.render(new RecordingWorld(trace, new PoseStack(), camera, partial), look);
            if (!detail) {
                trace.endDigest();
            }
        }
        trace.verify("style2-trails");
    }
}

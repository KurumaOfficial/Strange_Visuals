package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.api.anim.Style2ShaderTheme;
import java.util.SplittableRandom;
import net.minecraft.SharedConstants;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.phys.Vec3;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 * The oracle of style 2's fireflies (ADR-0133): every sprite vertex of the motes, their sparks
 * and trails over about a minute of ticks and frames - turning on and off, a moving and turning
 * camera, motes straying and coming back, changed looks with themes, rainbow and plain colours -
 * with both clocks and the randomness fixed. Recorded from the earlier code, compared bit for bit.
 */
final class Style2FirefliesOracleTest {

    @BeforeAll
    static void bootstrap() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    private static final class Camera implements Style2Fireflies.View {
        boolean present = true;
        Vec3 position = new Vec3(0.5, 72, 0.5);
        Vec3 look = new Vec3(0, 0, 1);
        float yaw;
        float pitch;
        final RenderType texture = RecordingWorld.stand("firefly");
        RenderType glow = texture;

        @Override
        public boolean present() {
            return present;
        }

        @Override
        public Vec3 cameraPosition() {
            return position;
        }

        @Override
        public Vec3 lookAt(float partialTick) {
            return look;
        }

        @Override
        public float cameraYaw() {
            return yaw;
        }

        @Override
        public float cameraPitch() {
            return pitch;
        }

        @Override
        public RenderType glow() {
            return glow;
        }
    }

    @Test
    void drawsTheMotesTheEarlierCodeDrew() {
        OracleTrace trace = new OracleTrace();
        long[] nanos = {5_000_000_000L};
        long[] millis = {1_764_000_000_000L};
        SplittableRandom random = new SplittableRandom(77);
        Camera camera = new Camera();
        Style2Fireflies fireflies = new Style2Fireflies(() -> nanos[0], () -> millis[0], () -> random, camera);
        SplittableRandom script = new SplittableRandom(1);
        Style2Fireflies.Look look = null;
        for (int frame = 0; frame < 2400; frame++) {
            if (frame % 300 == 0) {
                int phase = frame / 300;
                Style2ShaderTheme theme = phase % 3 == 0 ? Style2ShaderTheme.values()[phase % Style2ShaderTheme.values().length]
                    : null;
                look = new Style2Fireflies.Look(new int[] {24, 6, 60, 0, 12, 40, 24, 3}[phase],
                    new float[] {16f, 4f, 40f, 9.5f, 2f, 22f, 16f, 30f}[phase], new float[] {0.12f, 0.4f, 0.05f, 0.2f, 0.3f,
                        0.09f, 0.12f, 1f}[phase], new float[] {1f, 3f, 0.25f, 1.6f, 0.7f, 2.2f, 1f, 5f}[phase],
                    new float[] {200f, 255f, 90f, 140f, 255f, 60f, 200f, 10f}[phase], new int[] {10, 2, 30, 0, 6, 18, 10, 1}[phase],
                    new float[] {420f, 100f, 1500f, 0.5f, 800f, 260f, 420f, 60f}[phase], phase % 3 == 1, theme,
                    new int[] {0xFFFFE070, 0xFF00FFAA, 0xFFFFFFFF, 0xFF0000FF, 0xFFFF8800, 0xFF112233, 0xFFFFE070, 0xFF808080}[phase]);
                trace.line("look", OracleTrace.record(look));
            }
            if (frame == 0 || frame == 1100 || frame == 1700) {
                fireflies.switchTo(true);
                trace.line("on");
            }
            if (frame == 900 || frame == 1500 || frame == 2000) {
                fireflies.switchTo(false);
                trace.line("off");
            }
            if (frame == 1300) {
                camera.glow = null;
            }
            if (frame == 1400) {
                camera.glow = camera.texture;
                camera.present = false;
            }
            if (frame == 1420) {
                camera.present = true;
            }
            if (frame == 2300) {
                fireflies.clear();
                trace.line("clear");
            }
            int gap = script.nextInt(10);
            long step = gap < 7 ? 16 : gap < 9 ? 33 : 300;
            millis[0] += step;
            nanos[0] += step * 1_000_000L + script.nextInt(1000);
            camera.position = camera.position.add(script.nextDouble(-0.3, 0.3), script.nextDouble(-0.05, 0.05),
                script.nextDouble(-0.3, 0.3));
            camera.yaw = (float) (camera.yaw + script.nextDouble(-5, 5));
            camera.pitch = (float) Math.max(-90, Math.min(90, camera.pitch + script.nextDouble(-3, 3)));
            double yaw = Math.toRadians(camera.yaw);
            double pitch = Math.toRadians(camera.pitch);
            camera.look = new Vec3(-Math.sin(yaw) * Math.cos(pitch), -Math.sin(pitch), Math.cos(yaw) * Math.cos(pitch));
            if (frame % 3 == 0) {
                fireflies.tick(look);
                trace.line("tick", frame, "showing", fireflies.showing());
            }
            float partial = (float) script.nextDouble();
            trace.line("frame", frame, millis[0], nanos[0], partial);
            boolean detail = frame % 100 == 0;
            if (!detail) {
                trace.beginDigest();
            }
            fireflies.render(new RecordingWorld(trace, new PoseStack(), camera.position, partial), look);
            if (!detail) {
                trace.endDigest();
            }
            trace.line("showing", fireflies.showing());
        }
        trace.verify("style2-fireflies");
    }
}

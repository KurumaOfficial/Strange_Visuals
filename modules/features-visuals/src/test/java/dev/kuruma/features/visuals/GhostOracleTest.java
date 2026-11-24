package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.api.anim.Style2ShaderTheme;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.IntSetting;
import java.util.SplittableRandom;
import net.minecraft.SharedConstants;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 * The oracle of the ghost (ADR-0133): every vertex of the copies - glowing boxes or the skin card -
 * over a scripted walk with stops, jumps and turns of the camera, in both looks, with the shader
 * fill, the rainbow and the plain colour, the clock fixed; recorded from the earlier code and
 * compared bit for bit.
 */
final class GhostOracleTest {

    @BeforeAll
    static void bootstrap() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    private static final class Walker implements GhostFeature.Viewer {
        Vec3 position = new Vec3(10.25, 64, -3.5);
        Vec3 motion = Vec3.ZERO;
        int ticks = 1000;
        float yaw;
        float pitch;
        final RenderType skin = RecordingWorld.stand("skin");

        @Override
        public boolean present() {
            return true;
        }

        @Override
        public Vec3 motion() {
            return motion;
        }

        @Override
        public Vec3 position() {
            return position;
        }

        @Override
        public AABB box() {
            return new AABB(position.x - 0.3, position.y, position.z - 0.3, position.x + 0.3, position.y + 1.8, position.z + 0.3);
        }

        @Override
        public int ticks() {
            return ticks;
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
        public RenderType skin() {
            return skin;
        }
    }

    @Test
    @SuppressWarnings("unchecked")
    void leavesTheCopiesTheEarlierCodeLeft() {
        OracleTrace trace = new OracleTrace();
        GhostFeature feature = new GhostFeature();
        trace.settings(feature.settingList());
        long[] now = {1_764_000_000_000L};
        feature.clock = () -> now[0];
        Walker walker = new Walker();
        feature.viewer = walker;
        RenderType quads = RecordingWorld.stand("glow_quads");
        RenderType lines = RecordingWorld.stand("glow_lines");
        feature.layers = new GhostFeature.Layers() {
            @Override
            public RenderType quads() {
                return quads;
            }

            @Override
            public RenderType lines() {
                return lines;
            }
        };
        IntSetting trail = (IntSetting) feature.setting("trail").orElseThrow();
        IntSetting time = (IntSetting) feature.setting("time").orElseThrow();
        var mode = (EnumSetting<GhostFeature.Mode>) feature.setting("mode").orElseThrow();
        BooleanSetting shaderFill = (BooleanSetting) feature.setting("shaderfill").orElseThrow();
        var theme = (EnumSetting<Style2ShaderTheme>) feature.setting("shadertheme").orElseThrow();
        ColorSetting color = (ColorSetting) feature.setting("color").orElseThrow();
        BooleanSetting rainbow = (BooleanSetting) feature.setting("rainbow").orElseThrow();
        BooleanSetting onlyMoving = (BooleanSetting) feature.setting("onlymoving").orElseThrow();

        SplittableRandom script = new SplittableRandom(3);
        double heading = 0.4;
        for (int frame = 0; frame < 900; frame++) {
            if (frame % 150 == 0) {
                int phase = frame / 150;
                trail.set(new int[] {1, 10, 5, 3, 8, 1}[phase]);
                time.set(new int[] {950, 300, 3000, 1400, 620, 2100}[phase]);
                mode.set(phase % 2 == 0 ? GhostFeature.Mode.BOXES : GhostFeature.Mode.PLAYER);
                shaderFill.set(phase == 2 || phase == 4);
                theme.set(Style2ShaderTheme.values()[phase * 3 % Style2ShaderTheme.values().length]);
                rainbow.set(phase == 3 || phase == 4);
                onlyMoving.set(phase != 5);
                color.set(new int[] {0xFF50FF78, 0xFF3070FF, 0x80FFFFFF, 0xFFFF0000, 0xFF102030, 0xFFABCDEF}[phase]);
                trace.shown(feature.settingList());
            }
            int kind = script.nextInt(10);
            if (kind < 7) {
                heading += script.nextDouble(-0.2, 0.2);
                double speed = script.nextDouble(0.05, 0.4);
                walker.motion = new Vec3(Math.cos(heading) * speed, script.nextDouble(-0.1, 0.1), Math.sin(heading) * speed);
            } else if (kind < 9) {
                walker.motion = new Vec3(script.nextDouble(-0.04, 0.04), 0, script.nextDouble(-0.04, 0.04));
            } else {
                walker.motion = new Vec3(script.nextDouble(-3, 3), script.nextDouble(-1, 1), script.nextDouble(-3, 3));
            }
            walker.position = walker.position.add(walker.motion);
            walker.ticks += script.nextInt(3);
            walker.yaw = (float) script.nextDouble(-180, 180);
            walker.pitch = (float) script.nextDouble(-90, 90);
            now[0] += 16 + script.nextInt(40);
            float partial = (float) script.nextDouble();
            Vec3 camera = script.nextInt(5) == 0 ? walker.position.add(0, 1.6, 0)
                : walker.position.add(-Math.cos(heading) * 4, 2.5, -Math.sin(heading) * 4);
            PoseStack pose = new PoseStack();
            pose.mulPose(new org.joml.Quaternionf().rotationXYZ(0.2f, (float) heading, 0));
            trace.line("frame", frame, now[0], walker.position.x, walker.position.y, walker.position.z, camera.x, camera.y, camera.z,
                partial);
            boolean detail = frame % 10 == 0;
            if (!detail) {
                trace.beginDigest();
            }
            feature.render(new RecordingWorld(trace, pose, camera, partial));
            if (!detail) {
                trace.endDigest();
            }
            trace.line("pose after", HandPose.matrix(pose));
        }
        trace.verify("ghost");
    }

    /** The pose's matrices, to see that drawing leaves the stack as it was. */
    static final class HandPose {
        static String matrix(PoseStack pose) {
            float[] position = new float[16];
            pose.last().pose().get(position);
            return OracleTrace.word(position);
        }
    }
}

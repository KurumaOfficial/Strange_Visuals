package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.api.anim.Style2ShaderTheme;
import java.util.List;
import java.util.SplittableRandom;
import net.minecraft.SharedConstants;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 * The oracle of style 2's block outline (ADR-0133): every vertex of the boxes and edges and every
 * cosmos paint asked for, while the looked-at block changes between full blocks, slabs, shapes of
 * several boxes, empty shapes and nothing, gliding over different switch times, in both looks with
 * every theme; the clock fixed. Recorded from the earlier code and compared bit for bit.
 */
final class Style2BlockOutlineOracleTest {

    @BeforeAll
    static void bootstrap() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    void outlinesAsTheEarlierCodeDid() {
        OracleTrace trace = new OracleTrace();
        long[] now = {987_654_321_000L};
        Style2BlockOutline.Target[] aimed = {null};
        Style2BlockOutline outline = new Style2BlockOutline(() -> now[0], () -> aimed[0], new Style2BlockOutline.Paint() {
            @Override
            public void begin() {
                trace.line("paint begin");
            }

            final RenderType quads = RecordingWorld.stand("glow_quads");
            final RenderType lines = RecordingWorld.stand("glow_lines");
            final RenderType mask = RecordingWorld.stand("mask_fill");

            @Override
            public void end(dev.kuruma.render.Cosmos.Look look) {
                trace.line("paint end", OracleTrace.record(look));
            }

            @Override
            public RenderType quads() {
                return quads;
            }

            @Override
            public RenderType lines() {
                return lines;
            }

            @Override
            public RenderType mask() {
                return mask;
            }
        });
        VoxelShape stairs = Shapes.or(Shapes.box(0, 0, 0, 1, 0.5, 1), Shapes.box(0, 0.5, 0.5, 1, 1, 1));
        VoxelShape otherStairs = Shapes.or(Shapes.box(0, 0, 0, 1, 0.5, 1), Shapes.box(0.5, 0.5, 0, 1, 1, 1));
        VoxelShape fence = Shapes.or(Shapes.box(0.375, 0, 0.375, 0.625, 1.5, 0.625), Shapes.box(0.4375, 0.375, 0, 0.5625, 0.9375, 1),
            Shapes.box(0.0, 0.75, 0.4375, 1, 0.9375, 0.5625));
        List<VoxelShape> shapes = List.of(Shapes.block(), Shapes.box(0, 0, 0, 1, 0.5, 1), stairs, otherStairs, fence,
            Shapes.box(0.1875, 0, 0.1875, 0.8125, 0.875, 0.8125), Shapes.empty());
        Style2ShaderTheme[] themes = Style2ShaderTheme.values();
        SplittableRandom script = new SplittableRandom(9);
        BlockPos pos = new BlockPos(12, 70, -40);
        VoxelShape shape = Shapes.block();
        for (int frame = 0; frame < 1200; frame++) {
            int phase = frame / 100;
            Style2BlockOutline.Mode mode = phase % 2 == 0 ? Style2BlockOutline.Mode.HITBOX : Style2BlockOutline.Mode.SHADER;
            Style2ShaderTheme theme = themes[(phase * 5 + frame / 23) % themes.length];
            Style2BlockOutline.Look look = new Style2BlockOutline.Look(mode, new float[] {1f, 0.3f, 2.5f, 1.7f}[phase % 4],
                new float[] {0.25f, 0.0f, 1.2f, 0.6f, 0.0005f}[phase % 5], new float[] {120f, 255f, 0f, 77.7f}[phase % 4],
                new float[] {255f, 180.4f, 0f, 33f}[(phase + 1) % 4], new int[] {0xFF8C3CFF, 0xFFFFFFFF, 0xFF00FF00}[phase % 3],
                new int[] {0x00FF8800, 0xFF123456, 0x80FFFFFF}[phase % 3], new float[] {4f, 1f, 8f}[phase % 3], theme,
                new float[] {1f, 0.45f, 0.8f}[phase % 3]);
            int kind = script.nextInt(12);
            if (kind == 0) {
                aimed[0] = null;
            } else {
                if (kind < 4) {
                    pos = pos.offset(script.nextInt(-2, 3), script.nextInt(-1, 2), script.nextInt(-2, 3));
                    shape = shapes.get(script.nextInt(shapes.size()));
                }
                aimed[0] = new Style2BlockOutline.Target(pos, shape);
            }
            if (frame == 600) {
                outline.reset();
                trace.line("reset");
            }
            int gap = script.nextInt(10);
            now[0] += gap < 7 ? 16_666_667L : gap < 8 ? 120_000_000L : gap < 9 ? 1_000L : 0L;
            Vec3 camera = new Vec3(pos.getX() + script.nextDouble(-4, 4), pos.getY() + script.nextDouble(-1, 3),
                pos.getZ() + script.nextDouble(-4, 4));
            trace.line("frame", frame, now[0], OracleTrace.record(look), aimed[0] == null ? "nothing" : pos.toShortString());
            PoseStack pose = new PoseStack();
            pose.mulPose(new org.joml.Quaternionf().rotationXYZ(0.3f, frame * 0.01f, 0));
            boolean detail = frame % 10 == 0;
            if (!detail) {
                trace.beginDigest();
            }
            outline.render(new RecordingWorld(trace, pose, camera, 0.5f), look);
            if (!detail) {
                trace.endDigest();
            }
        }
        trace.verify("style2-block-outline");
    }
}

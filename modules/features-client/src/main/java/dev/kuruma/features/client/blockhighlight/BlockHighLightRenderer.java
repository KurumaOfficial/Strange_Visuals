package dev.kuruma.features.client.blockhighlight;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.theme.ThemeService;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.ShapeRenderer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Soup-compatible block highlight renderer.
 *
 * <p>Called from the vanilla block-outline pass with the same pose stack and buffer source. The
 * vanilla outline is suppressed by the feature, so this renderer draws both the {@code 0.1}
 * alpha fill and the {@code 2.0} wide outline with depth testing.</p>
 */
final class BlockHighLightRenderer {
    static final float FILL_ALPHA = 0.1f;
    static final float LINE_WIDTH = 2.0f;
    static final double BOX_INFLATE = 0.001;

    private final ThemeService theme;
    private final Map<VoxelShape, List<AABB>> shapeBoxes = new IdentityHashMap<>();
    private boolean active;

    BlockHighLightRenderer(ThemeService theme) {
        this.theme = Objects.requireNonNull(theme, "theme");
    }

    boolean active() {
        return active;
    }

    void setActive(boolean active) {
        this.active = active;
    }

    /**
     * Draws the highlight for the current crosshair block.
     *
     * <p>Returns silently when the crosshair does not point at a block, mirroring Soup's
     * {@code BlockHitResult} type check. The caller still suppresses the vanilla outline while the
     * feature is active.</p>
     *
     * @param context world render context of the outline pass
     */
    void render(WorldRenderContext context) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level == null
            || !(minecraft.hitResult instanceof BlockHitResult hit)
            || hit.getType() != HitResult.Type.BLOCK) {
            return;
        }
        BlockPos pos = hit.getBlockPos();
        VoxelShape shape = minecraft.level.getBlockState(pos).getShape(minecraft.level, pos);
        if (shape.isEmpty()) {
            return;
        }
        Vec3 camera = context.gameRenderer().getMainCamera().position();
        double x = pos.getX() - camera.x;
        double y = pos.getY() - camera.y;
        double z = pos.getZ() - camera.z;
        int color = theme.primaryClientColor();

        PoseStack pose = context.matrices();
        MultiBufferSource consumers = context.consumers();
        VertexConsumer fill = consumers.getBuffer(RenderTypes.debugQuads());
        int fillColor = multiplyAlpha(color, FILL_ALPHA);
        List<AABB> boxes = boxes(shape);
        for (int i = 0; i < boxes.size(); i++) {
            emitBox(pose, fill, boxes.get(i), x, y, z, fillColor);
        }
        VertexConsumer lines = consumers.getBuffer(RenderTypes.lines());
        ShapeRenderer.renderShape(pose, lines, shape, x, y, z, color, LINE_WIDTH);
        if (consumers instanceof MultiBufferSource.BufferSource bufferSource) {
            bufferSource.endBatch(RenderTypes.debugQuads());
            bufferSource.endBatch(RenderTypes.lines());
        }
    }

    /**
     * Returns the cached boxes of a shape.
     *
     * @param shape block outline shape
     * @return immutable axis-aligned boxes in block-local coordinates
     */
    List<AABB> boxes(VoxelShape shape) {
        return shapeBoxes.computeIfAbsent(shape, key -> List.copyOf(key.toAabbs()));
    }

    /**
     * Multiplies the existing alpha channel by a factor.
     *
     * @param color     ARGB color
     * @param factor    alpha factor
     * @return color with the scaled alpha
     */
    static int multiplyAlpha(int color, float factor) {
        int alpha = Math.round(((color >>> 24) & 0xFF) * Math.max(0.0f, Math.min(1.0f, factor)));
        return (alpha << 24) | (color & 0x00FFFFFF);
    }

    private static void emitBox(
        PoseStack pose,
        VertexConsumer consumer,
        AABB box,
        double x,
        double y,
        double z,
        int color
    ) {
        double x1 = x + box.minX - BOX_INFLATE;
        double y1 = y + box.minY - BOX_INFLATE;
        double z1 = z + box.minZ - BOX_INFLATE;
        double x2 = x + box.maxX + BOX_INFLATE;
        double y2 = y + box.maxY + BOX_INFLATE;
        double z2 = z + box.maxZ + BOX_INFLATE;
        quad(pose, consumer, color, x1, y1, z1, x2, y1, z1, x2, y1, z2, x1, y1, z2);
        quad(pose, consumer, color, x1, y1, z1, x1, y2, z1, x2, y2, z1, x2, y1, z1);
        quad(pose, consumer, color, x2, y1, z1, x2, y2, z1, x2, y2, z2, x2, y1, z2);
        quad(pose, consumer, color, x1, y1, z2, x2, y1, z2, x2, y2, z2, x1, y2, z2);
        quad(pose, consumer, color, x1, y1, z1, x1, y1, z2, x1, y2, z2, x1, y2, z1);
        quad(pose, consumer, color, x1, y2, z1, x1, y2, z2, x2, y2, z2, x2, y2, z1);
    }

    private static void quad(
        PoseStack pose,
        VertexConsumer consumer,
        int color,
        double x1,
        double y1,
        double z1,
        double x2,
        double y2,
        double z2,
        double x3,
        double y3,
        double z3,
        double x4,
        double y4,
        double z4
    ) {
        PoseStack.Pose entry = pose.last();
        consumer.addVertex(entry, (float) x1, (float) y1, (float) z1).setColor(color);
        consumer.addVertex(entry, (float) x2, (float) y2, (float) z2).setColor(color);
        consumer.addVertex(entry, (float) x3, (float) y3, (float) z3).setColor(color);
        consumer.addVertex(entry, (float) x4, (float) y4, (float) z4).setColor(color);
    }
}

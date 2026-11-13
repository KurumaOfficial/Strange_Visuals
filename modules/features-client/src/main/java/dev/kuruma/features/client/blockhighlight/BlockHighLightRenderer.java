package dev.kuruma.features.client.blockhighlight;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.features.client.render.WorldGeometry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.ShapeRenderer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.BlockOutlineRenderState;
import net.minecraft.client.renderer.state.LevelRenderState;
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
 * <p>Called by the 1.21.11 block-outline hook with the exact local {@code BufferSource} used by
 * {@code LevelRenderer.renderBlockOutline}. The themed fill and outline are appended before the
 * vanilla outline is cancelled, so they participate in the same depth/order pass as the vanilla
 * shape.</p>
 */
final class BlockHighLightRenderer {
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
     * Draws the highlight for the current block outline.
     *
     * @param matrices  outline pose
     * @param consumers exact outline buffer source
     * @param state     current level render state
     * @return {@code true} when the vanilla outline should be cancelled
     */
    boolean render(
        PoseStack matrices,
        MultiBufferSource.BufferSource consumers,
        LevelRenderState state
    ) {
        if (!active) {
            return false;
        }
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level == null) {
            return false;
        }

        // The extraction pipeline can pass a null outline state for a frame even while the crosshair
        // is on a block. Fall back to the current hit result so the feature remains independent of
        // the vanilla extraction cache.
        BlockPos pos;
        VoxelShape shape;
        BlockOutlineRenderState outline = state.blockOutlineRenderState;
        if (outline != null) {
            pos = outline.pos();
            shape = outline.shape();
        } else if (minecraft.hitResult instanceof BlockHitResult hit
            && hit.getType() == HitResult.Type.BLOCK) {
            pos = hit.getBlockPos();
            shape = minecraft.level.getBlockState(pos).getShape(minecraft.level, pos);
        } else {
            return false;
        }
        if (shape.isEmpty()) {
            return false;
        }
        Vec3 camera = minecraft.gameRenderer.getMainCamera().position();
        double x = pos.getX() - camera.x;
        double y = pos.getY() - camera.y;
        double z = pos.getZ() - camera.z;
        int color = theme.primaryClientColor();

        List<AABB> boxes = boxes(shape);
        VertexConsumer fill = consumers.getBuffer(RenderTypes.debugQuads());
        for (int i = 0; i < boxes.size(); i++) {
            WorldGeometry.drawBox(matrices, fill, null, boxes.get(i), x, y, z, color, true, false);
        }
        VertexConsumer lines = consumers.getBuffer(RenderTypes.lines());
        ShapeRenderer.renderShape(matrices, lines, shape, x, y, z, color, WorldGeometry.LINE_WIDTH);
        WorldGeometry.flush(consumers);
        return true;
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
}

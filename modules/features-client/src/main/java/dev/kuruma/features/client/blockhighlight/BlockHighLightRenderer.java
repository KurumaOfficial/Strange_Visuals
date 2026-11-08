package dev.kuruma.features.client.blockhighlight;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.features.client.render.WorldGeometry;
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
        List<AABB> boxes = boxes(shape);
        for (int i = 0; i < boxes.size(); i++) {
            WorldGeometry.drawBox(pose, fill, null, boxes.get(i), x, y, z, color, true, false);
        }
        VertexConsumer lines = consumers.getBuffer(RenderTypes.lines());
        ShapeRenderer.renderShape(pose, lines, shape, x, y, z, color, WorldGeometry.LINE_WIDTH);
        WorldGeometry.flush(consumers);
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

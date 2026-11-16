package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * The reference's BlockHighLight: the looked-at block's shape outlined in the accent, two pixels
 * wide, over a faint fill of its boxes, in place of vanilla's black outline.
 */
public final class BlockHighlightFeature extends Feature implements WorldRender.Listener {

    private static final float LINE_WIDTH = 2;
    private static final double GROW = 1e-3;

    private Overrides overrides;
    private WorldRender world;
    private ClientTheme theme;

    public BlockHighlightFeature() {
        super("blockhighlight", FeatureCategory.VISUALS);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        theme = services.require(ClientTheme.class);
        world = services.require(WorldRender.class);
        overrides.set(OverrideSlots.BLOCK_OUTLINE_HIDDEN, true);
        world.addListener(this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (world != null) {
            world.removeListener(this);
        }
        if (overrides != null) {
            overrides.clear(OverrideSlots.BLOCK_OUTLINE_HIDDEN);
        }
        world = null;
        overrides = null;
    }

    @Override
    public void render(WorldRender.Context context) {
        Minecraft minecraft = Minecraft.getInstance();
        if (!(minecraft.hitResult instanceof BlockHitResult hit) || hit.getType() != HitResult.Type.BLOCK
            || minecraft.level == null) {
            return;
        }
        BlockPos pos = hit.getBlockPos();
        VoxelShape shape = minecraft.level.getBlockState(pos).getShape(minecraft.level, pos);
        if (shape.isEmpty()) {
            return;
        }
        Vec3 camera = context.camera();
        double ox = pos.getX() - camera.x;
        double oy = pos.getY() - camera.y;
        double oz = pos.getZ() - camera.z;
        int color = theme.accent() | 0xFF000000;
        int fill = WorldDraw.fade(color, 0.1f);
        PoseStack.Pose pose = context.pose().last();
        VertexConsumer quads = context.buffers().getBuffer(RenderTypes.debugQuads());
        for (AABB box : shape.toAabbs()) {
            WorldDraw.fillBox(quads, pose, box.inflate(GROW).move(ox, oy, oz), fill);
        }
        VertexConsumer lines = context.buffers().getBuffer(RenderTypes.lines());
        shape.forAllEdges((x1, y1, z1, x2, y2, z2) -> WorldDraw.line(lines, pose, x1 + ox, y1 + oy, z1 + oz,
            x2 + ox, y2 + oy, z2 + oz, color, LINE_WIDTH));
    }
}

package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.BlockCracks;
import dev.kuruma.api.client.MarkRange;
import dev.kuruma.api.client.OverrideSlots.EffectLimits;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.IntSetting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * Marks the block being broken with a frame that fills the block's faces as the breaking
 * progresses: a centred rectangle on every face that grows from nothing to the whole face.
 * The player's own block has its own colour; other players' blocks can be shown too, but only
 * within twenty blocks and only when the line from the camera reaches the block. The
 * cracks are the ones vanilla draws, no more is revealed (ADR-0312).
 */
public final class BreakHighlightFeature extends Feature implements WorldRender.Listener {

    static final int MAX_RANGE = MarkRange.BLOCKS;
    private static final double GROW = 1e-3;

    private final ColorSetting ownColor = settings().color("owncolor", 0xFF66FFB3);
    private final BooleanSetting others = settings().bool("others", true);
    private final ColorSetting othersColor = settings().when(others::get).color("otherscolor", 0xFFFFB066);
    private final IntSetting range = settings().when(others::get).integer("range", 12, 4, MAX_RANGE);
    private final IntSetting fillAlpha = settings().integer("fillalpha", 70, 0, 255);
    private final FloatSetting width = settings().steppedFloat("width", 2.0f, 1.0f, 5.0f, 0.5f);

    private Overrides overrides;

    public BreakHighlightFeature() {
        super("breakhighlight", FeatureCategory.VISUALS);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        services.require(WorldRender.class).addListener(this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(WorldRender.class).removeListener(this);
        overrides = null;
    }

    /** How much of a face the frame covers at {@code stage} (0 to 9): a tenth more with each stage, all at the last. */
    static double coverage(int stage) {
        return Math.min(1.0, Math.max(1, stage + 1) / 10.0);
    }

    /** The interval of {@code covered} of {@code [min, max]}, centred. */
    static double[] centred(double min, double max, double covered) {
        double middle = (min + max) / 2.0;
        double half = (max - min) / 2.0 * covered;
        return new double[] {middle - half, middle + half};
    }

    /** Whether a block {@code distanceSquared} away is near enough to be marked. */
    static boolean near(double distanceSquared, int reach) {
        int limit = Math.min(reach, MAX_RANGE);
        return distanceSquared <= (double) limit * limit;
    }

    /** A block to mark this frame, relative to the camera. */
    private record Mark(AABB box, double covered, int color) {
    }

    private final java.util.List<Mark> marks = new java.util.ArrayList<>();

    @Override
    public void render(WorldRender.Context context) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null || minecraft.level == null || EffectLimits.of(overrides).limitWorldEffects()
            || !((Object) minecraft.levelRenderer instanceof BlockCracks cracks)) {
            return;
        }
        Vec3 camera = context.camera();
        ClientLevel level = minecraft.level;
        int self = minecraft.player.getId();
        marks.clear();
        cracks.forEachCrack((breaker, pos, stage) -> {
            boolean own = breaker == self;
            if (!own && !others.get()) {
                return;
            }
            Vec3 center = Vec3.atCenterOf(pos);
            if (!near(center.distanceToSqr(camera), own ? MAX_RANGE : range.get())
                || (!own && !visible(level, camera, center, pos))) {
                return;
            }
            VoxelShape shape = level.getBlockState(pos).getShape(level, pos);
            if (!shape.isEmpty()) {
                marks.add(new Mark(shape.bounds().move(pos.getX() - camera.x, pos.getY() - camera.y, pos.getZ() - camera.z),
                    coverage(stage), (own ? ownColor.get() : othersColor.get()) | 0xFF000000));
            }
        });
        if (marks.isEmpty()) {
            return;
        }
        PoseStack.Pose pose = context.pose().last();
        VertexConsumer quads = context.buffers().getBuffer(RenderTypes.debugQuads());
        float alpha = fillAlpha.get() / 255.0f;
        for (Mark mark : marks) {
            forFaces(mark, face -> WorldDraw.fillBox(quads, pose, face, WorldDraw.fade(mark.color(), alpha)));
        }
        VertexConsumer lines = context.buffers().getBuffer(RenderTypes.lines());
        for (Mark mark : marks) {
            forFaces(mark, face -> WorldDraw.boxLines(lines, pose, face, mark.color(), width.get()));
        }
    }

    private static void forFaces(Mark mark, java.util.function.Consumer<AABB> draw) {
        for (int axis = 0; axis < 3; axis++) {
            draw.accept(face(mark.box(), axis, false, mark.covered()));
            draw.accept(face(mark.box(), axis, true, mark.covered()));
        }
    }

    /** Whether the camera sees the block: the line to its centre ends at the block or nowhere. */
    private static boolean visible(ClientLevel level, Vec3 camera, Vec3 center, BlockPos pos) {
        var entity = Minecraft.getInstance().getCameraEntity();
        if (entity == null) {
            return false;
        }
        var hit = level.clip(new ClipContext(camera, center, ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity));
        return hit.getType() == HitResult.Type.MISS || hit.getBlockPos().equals(pos);
    }

    /** The flat rectangle on one face of {@code box}, {@code covered} of it, just outside the block. */
    static AABB face(AABB box, int axis, boolean high, double covered) {
        double[] x = axis == 0 ? new double[] {high ? box.maxX + GROW : box.minX - GROW, 0}
            : centred(box.minX, box.maxX, covered);
        double[] y = axis == 1 ? new double[] {high ? box.maxY + GROW : box.minY - GROW, 0}
            : centred(box.minY, box.maxY, covered);
        double[] z = axis == 2 ? new double[] {high ? box.maxZ + GROW : box.minZ - GROW, 0}
            : centred(box.minZ, box.maxZ, covered);
        return new AABB(x[0], y[0], z[0], axis == 0 ? x[0] : x[1], axis == 1 ? y[0] : y[1], axis == 2 ? z[0] : z[1]);
    }
}

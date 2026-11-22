package dev.kuruma.render;

import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import org.joml.Vector3f;

/** Depth-tested bone strokes on the exterior of the animated player model. */
public final class PlayerBoneEffect {

    private static final Vector3f DIRECTION = new Vector3f();
    private static ByteBufferBuilder geometry;
    private static MultiBufferSource.BufferSource buffers;
    private static boolean worldFrame;

    private PlayerBoneEffect() {
    }

    /** Only the level render can submit bone strokes. */
    public static void worldFrame(boolean active) {
        worldFrame = active;
    }

    /** Draws strokes in the same pose and projection as the body. */
    public static void draw(PoseStack stack, PlayerModel model, int color, float width) {
        if (!worldFrame) {
            return;
        }
        if (buffers == null) {
            geometry = new ByteBufferBuilder(4096);
            buffers = MultiBufferSource.immediate(geometry);
        }
        var lines = buffers.getBuffer(RenderTypes.linesTranslucent());
        bone(stack, lines, model.head, -7, -1, 5.35f, 5.35f, color, width, false);
        bone(stack, lines, model.body, 0, 11, 5.35f, 3.35f, color, width, true);
        bone(stack, lines, model.leftArm, -1, 9, 4.0f, 3.35f, color, width, false);
        bone(stack, lines, model.rightArm, -1, 9, 4.0f, 3.35f, color, width, false);
        bone(stack, lines, model.leftLeg, 1, 11, 3.35f, 3.35f, color, width, false);
        bone(stack, lines, model.rightLeg, 1, 11, 3.35f, 3.35f, color, width, false);
    }

    /** Tests the strokes against the depth of the completed world and player models. */
    public static void flush() {
        if (buffers != null) {
            buffers.endBatch(RenderTypes.linesTranslucent());
        }
        worldFrame = false;
    }

    private static void bone(PoseStack stack, VertexConsumer lines, ModelPart part, float from, float to,
                             float x, float z, int color, float width, boolean torso) {
        if (!part.visible || part.skipDraw) {
            return;
        }
        stack.pushPose();
        part.translateAndRotate(stack);
        var pose = stack.last();
        for (int sign = -1; sign <= 1; sign += 2) {
            line(lines, pose, 0, from, sign * z, 0, to, sign * z, color, width);
            line(lines, pose, sign * x, from, 0, sign * x, to, 0, color, width);
            if (torso) {
                line(lines, pose, -4, 1.3f, sign * z, 4, 1.3f, sign * z, color, width);
                line(lines, pose, -3, 10.5f, sign * z, 3, 10.5f, sign * z, color, width);
            }
        }
        stack.popPose();
    }

    private static void line(VertexConsumer lines, PoseStack.Pose pose, float ax, float ay, float az,
                             float bx, float by, float bz, int color, float width) {
        DIRECTION.set(bx - ax, by - ay, bz - az).normalize();
        lines.addVertex(pose, ax / 16, ay / 16, az / 16).setColor(color).setNormal(pose, DIRECTION).setLineWidth(width);
        lines.addVertex(pose, bx / 16, by / 16, bz / 16).setColor(color).setNormal(pose, DIRECTION).setLineWidth(width);
    }

    /** Closes the optional buffer when the feature is disabled. */
    public static void release() {
        if (geometry != null) {
            geometry.close();
            geometry = null;
            buffers = null;
        }
    }
}

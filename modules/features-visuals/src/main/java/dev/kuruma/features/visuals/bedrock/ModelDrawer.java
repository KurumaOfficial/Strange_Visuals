package dev.kuruma.features.visuals.bedrock;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.texture.OverlayTexture;
import org.joml.Quaternionf;

/**
 * Draws a {@link BedrockGeometry} in the pose of a {@link ModelPose}, as textured, lit entity
 * geometry. Each bone moves by its animated position, then turns about its pivot (z, then y, then x)
 * and scales there; a hidden bone hides its children too.
 *
 * <p>The collector calls {@link #render} later in the frame, so the light and the texture frame are
 * kept from {@link #prepare} until then: one drawer serves one submission at a time. Allocation-free
 * once its pose stack has grown to the model's depth.
 */
public final class ModelDrawer implements SubmitNodeCollector.CustomGeometryRenderer {

    private final BedrockGeometry geometry;
    private final ModelPose pose;
    private final int[] roots;
    private final PoseStack stack = new PoseStack();
    private final Quaternionf turn = new Quaternionf();
    private int light;
    private float frameV;

    public ModelDrawer(BedrockGeometry geometry, ModelPose pose) {
        this.geometry = geometry;
        this.pose = pose;
        this.roots = geometry.roots();
    }

    /** Sets the packed light and the texture-frame offset (a fraction of the texture height) of the next draw. */
    public void prepare(int light, float frameV) {
        this.light = light;
        this.frameV = frameV;
    }

    @Override
    public void render(PoseStack.Pose at, VertexConsumer out) {
        stack.last().set(at);
        for (int root : roots) {
            bone(root, out);
        }
    }

    private void bone(int index, VertexConsumer out) {
        BedrockGeometry.Bone bone = geometry.bones().get(index);
        if (bone.hidden()) {
            return;
        }
        stack.pushPose();
        try {
            stack.translate(-pose.value(index, 3) / 16.0f, pose.value(index, 4) / 16.0f, pose.value(index, 5) / 16.0f);
            stack.translate(bone.pivotX() / 16.0f, bone.pivotY() / 16.0f, bone.pivotZ() / 16.0f);
            float x = pose.value(index, 0);
            float y = pose.value(index, 1);
            float z = pose.value(index, 2);
            if (x != 0.0f || y != 0.0f || z != 0.0f) {
                stack.mulPose(turn.rotationZYX(z, y, x));
            }
            stack.scale(pose.value(index, 6), pose.value(index, 7), pose.value(index, 8));
            stack.translate(-bone.pivotX() / 16.0f, -bone.pivotY() / 16.0f, -bone.pivotZ() / 16.0f);
            quads(bone.quads(), out);
            for (int child : bone.children()) {
                bone(child, out);
            }
        } finally {
            stack.popPose();
        }
    }

    private void quads(float[] quads, VertexConsumer out) {
        PoseStack.Pose last = stack.last();
        for (int at = 0; at < quads.length; at += BedrockGeometry.VERTEX) {
            out.addVertex(last, quads[at], quads[at + 1], quads[at + 2])
                .setColor(-1)
                .setUv(quads[at + 3], quads[at + 4] + frameV)
                .setOverlay(OverlayTexture.NO_OVERLAY)
                .setLight(light)
                .setNormal(last, quads[at + 5], quads[at + 6], quads[at + 7]);
        }
    }
}

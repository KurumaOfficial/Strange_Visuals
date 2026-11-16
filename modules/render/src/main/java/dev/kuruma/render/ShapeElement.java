package dev.kuruma.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.gui.render.state.GuiElementRenderState;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;

/**
 * One rounded box in the GUI render state: a single quad of a shape pipeline, plain or frosted.
 *
 * <p>Instances are pooled per frame (see {@link ElementPool}); {@link #set} fills every field, so a
 * reused element carries nothing over from its previous use.
 */
final class ShapeElement implements GuiElementRenderState {

    private final Matrix3x2f pose = new Matrix3x2f();
    private RenderPipeline pipeline;
    private TextureSetup texture;
    private float left;
    private float top;
    private float right;
    private float bottom;
    private float centerX;
    private float centerY;
    private int halfWidth;
    private int halfHeight;
    private int topRadii;
    private int bottomRadii;
    private float softness;
    private float stroke;
    private float profile;
    private float mode;
    private int topLeft;
    private int topRight;
    private int bottomRight;
    private int bottomLeft;
    private ScreenRectangle scissor;
    private ScreenRectangle bounds;

    /**
     * Describes the box; the quad grows by {@code margin} on every side so soft edges fit.
     *
     * @return {@code false} when the scissor hides the box and it must not be submitted
     */
    boolean set(
        RenderPipeline pipeline, TextureSetup texture, Matrix3x2fc pose, ScreenRectangle scissor,
        float x, float y, float width, float height,
        float radiusTopLeft, float radiusTopRight, float radiusBottomRight, float radiusBottomLeft,
        float softness, float stroke, float margin,
        int topLeft, int topRight, int bottomRight, int bottomLeft
    ) {
        return set(pipeline, texture, pose, scissor, x, y, width, height,
            radiusTopLeft, radiusTopRight, radiusBottomRight, radiusBottomLeft,
            softness, stroke, margin, ShapeFormat.PROFILE_PLAIN, topLeft, topRight, bottomRight, bottomLeft);
    }

    /**
     * As above, with an edge profile: {@link ShapeFormat#PROFILE_PLAIN}, or one of the two
     * bordered profiles, in which softness and stroke are in screen pixels.
     */
    boolean set(
        RenderPipeline pipeline, TextureSetup texture, Matrix3x2fc pose, ScreenRectangle scissor,
        float x, float y, float width, float height,
        float radiusTopLeft, float radiusTopRight, float radiusBottomRight, float radiusBottomLeft,
        float softness, float stroke, float margin, int profile,
        int topLeft, int topRight, int bottomRight, int bottomLeft
    ) {
        this.profile = ShapeFormat.profileComponent(profile);
        this.mode = 0;
        this.pipeline = pipeline;
        this.texture = texture;
        this.pose.set(pose);
        this.scissor = scissor;
        this.left = x - margin;
        this.top = y - margin;
        this.right = x + width + margin;
        this.bottom = y + height + margin;
        this.centerX = x + width * 0.5f;
        this.centerY = y + height * 0.5f;
        this.halfWidth = ShapeFormat.extentSteps(width * 0.5f);
        this.halfHeight = ShapeFormat.extentSteps(height * 0.5f);
        this.topRadii = ShapeFormat.packRadii(radiusTopLeft, radiusTopRight);
        this.bottomRadii = ShapeFormat.packRadii(radiusBottomRight, radiusBottomLeft);
        this.softness = ShapeFormat.softnessComponent(softness);
        this.stroke = stroke;
        this.topLeft = topLeft;
        this.topRight = topRight;
        this.bottomRight = bottomRight;
        this.bottomLeft = bottomLeft;
        this.bounds = ElementBounds.of(this.pose, left, top, right, bottom, scissor, bounds);
        return bounds != null;
    }

    /** Switches the box just set to one of the Strange Legacy edge modes of {@link ShapeFormat}. */
    void mode(int strangeMode) {
        this.mode = ShapeFormat.modeComponent(strangeMode);
    }

    @Override
    public void buildVertices(VertexConsumer consumer) {
        vertex(consumer, left, top, topLeft);
        vertex(consumer, left, bottom, bottomLeft);
        vertex(consumer, right, bottom, bottomRight);
        vertex(consumer, right, top, topRight);
    }

    private void vertex(VertexConsumer consumer, float x, float y, int color) {
        consumer.addVertexWith2DPose(pose, x, y)
            .setColor(color)
            .setUv(x - centerX, y - centerY)
            .setUv1(halfWidth, halfHeight)
            .setUv2(topRadii, bottomRadii)
            .setNormal(softness, profile, mode)
            .setLineWidth(stroke);
    }

    @Override
    public RenderPipeline pipeline() {
        return pipeline;
    }

    @Override
    public TextureSetup textureSetup() {
        return texture;
    }

    @Override
    public ScreenRectangle scissorArea() {
        return scissor;
    }

    @Override
    public ScreenRectangle bounds() {
        return bounds;
    }
}

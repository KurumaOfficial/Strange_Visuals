package dev.kuruma.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.gui.render.state.GuiElementRenderState;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;

/**
 * One panel of the System style in the GUI render state: a single quad of
 * {@link GuiPipelines#SYSTEM_RECT}, or of {@link GuiPipelines#SYSTEM_GLASS} in the liquid glass theme.
 *
 * <p>The panel's size, radius and opacity reach the shader unrounded: each float travels as its
 * bits (see {@code system_rect.vsh}), so a panel is shaded exactly at the size it is laid out.
 * Instances are pooled per frame; {@link #set} fills every field.
 */
final class SystemRectElement implements GuiElementRenderState {

    private final Matrix3x2f pose = new Matrix3x2f();
    private RenderPipeline pipeline;
    private TextureSetup texture;
    private float x;
    private float y;
    private float margin;
    private float width;
    private float height;
    private int radiusBits;
    private int widthBits;
    private int heightBits;
    private float control;
    private float bracket;
    private float swatch;
    private int swatchColor;
    private float alpha;
    private ScreenRectangle scissor;
    private ScreenRectangle bounds;

    /**
     * @param kind 0 a panel, 1 a light control, 2 a corner bracket, 3 a colour swatch of {@code color},
     *     4 a flat quad of {@code color}, 5 a white outline 0.3 wide softened over 1 (the target HUD's bar)
     * @return {@code false} when the scissor hides the panel and it must not be submitted
     */
    boolean set(TextureSetup texture, Matrix3x2fc pose, ScreenRectangle scissor, float x, float y,
        float width, float height, float radius, int kind, float margin, float alpha, int color) {
        return set(GuiPipelines.SYSTEM_RECT, texture, pose, scissor, x, y, width, height, radius, kind, margin, alpha,
            color);
    }

    /** {@link #set}, drawn by {@code pipeline}: the liquid glass reads the same vertices. */
    boolean set(RenderPipeline pipeline, TextureSetup texture, Matrix3x2fc pose, ScreenRectangle scissor, float x,
        float y, float width, float height, float radius, int kind, float margin, float alpha, int color) {
        this.pipeline = pipeline;
        this.texture = texture;
        this.pose.set(pose);
        this.scissor = scissor;
        this.x = x;
        this.y = y;
        this.margin = margin;
        this.width = width;
        this.height = height;
        this.radiusBits = Float.floatToRawIntBits(radius);
        this.widthBits = Float.floatToRawIntBits(width);
        this.heightBits = Float.floatToRawIntBits(height);
        this.control = kind == 1 ? 1.0f : kind == 5 ? -1.0f : 0.0f;
        this.bracket = kind == 2 ? 1.0f : 0.0f;
        this.swatch = kind == 3 ? 1.0f : kind == 4 ? -1.0f : 0.0f;
        this.swatchColor = color;
        this.alpha = alpha;
        this.bounds = ElementBounds.of(this.pose, x - margin, y - margin, x + width + margin, y + height + margin,
            scissor, bounds);
        return bounds != null;
    }

    /**
     * The quad, its corners computed as the reference computes them (the far side is the near side
     * plus the size with the margin twice, and the far local coordinate that span less the margin),
     * so each corner lands on the very same float and so does every pixel's position in the panel.
     */
    @Override
    public void buildVertices(VertexConsumer consumer) {
        float spanX = width + margin * 2.0f;
        float spanY = height + margin * 2.0f;
        float left = x - margin;
        float top = y - margin;
        float right = left + spanX;
        float bottom = top + spanY;
        float near = -margin;
        float farX = spanX - margin;
        float farY = spanY - margin;
        vertex(consumer, left, top, near, near);
        vertex(consumer, left, bottom, near, farY);
        vertex(consumer, right, bottom, farX, farY);
        vertex(consumer, right, top, farX, near);
    }

    private void vertex(VertexConsumer consumer, float positionX, float positionY, float localX, float localY) {
        // The radius's bits as the four colour bytes: red holds the lowest.
        int argb = swatch != 0 ? swatchColor : radiusBits >>> 24 << 24 | (radiusBits & 0xFF) << 16
            | (radiusBits >>> 8 & 0xFF) << 8 | radiusBits >>> 16 & 0xFF;
        consumer.addVertexWith2DPose(pose, positionX, positionY)
            .setColor(argb)
            .setUv(localX, localY)
            .setUv1((short) widthBits, (short) (widthBits >>> 16))
            .setUv2((short) heightBits, (short) (heightBits >>> 16))
            .setNormal(control, bracket, swatch)
            .setLineWidth(alpha);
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

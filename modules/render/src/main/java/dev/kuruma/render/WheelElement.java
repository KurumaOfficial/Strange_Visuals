package dev.kuruma.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.gui.render.state.GuiElementRenderState;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;

/**
 * One piece of a selection wheel: a quad round its centre whose corners carry the position in
 * outer radii, turned so the piece's middle points along +x, the inner radius as a fraction of
 * the outer one, the kind of piece and the half angle left open between gaps.
 */
final class WheelElement implements GuiElementRenderState {

    /** Position, colour, local position in outer radii, inner fraction and kind, half opening. */
    static final VertexFormat FORMAT = VertexFormat.builder()
        .add("Position", VertexFormatElement.POSITION)
        .add("Color", VertexFormatElement.COLOR)
        .add("UV0", VertexFormatElement.UV0)
        .add("UV1", VertexFormatElement.UV1)
        .add("LineWidth", VertexFormatElement.LINE_WIDTH)
        .build();

    static final int SECTOR = 0;
    static final int RING = 1;
    static final int DISC = 2;

    private final Matrix3x2f pose = new Matrix3x2f();
    private final float[] cornerX = new float[4];
    private final float[] cornerY = new float[4];
    private final float[] localX = new float[4];
    private final float[] localY = new float[4];
    private int color;
    private int inner;
    private int kind;
    private float halfOpen;
    private ScreenRectangle scissor;
    private ScreenRectangle bounds;

    /**
     * @param direction the angle of the piece's middle, radians, y down
     * @return {@code false} when the scissor hides the piece and it must not be submitted
     */
    boolean set(Matrix3x2fc pose, ScreenRectangle scissor, float centerX, float centerY, float innerRadius,
                float outerRadius, int kind, float direction, float halfOpen, int color) {
        this.pose.set(pose);
        this.scissor = scissor;
        this.color = color;
        this.kind = kind;
        this.halfOpen = halfOpen;
        this.inner = Math.round(Math.clamp(innerRadius / outerRadius, 0.0f, 1.0f) * Short.MAX_VALUE);
        // One extra GUI unit leaves room for the anti-aliased pixel at any scale.
        float reach = outerRadius + 1.0f;
        float cos = (float) Math.cos(direction);
        float sin = (float) Math.sin(direction);
        for (int i = 0; i < 4; i++) {
            float dx = i == 0 || i == 1 ? -reach : reach;
            float dy = i == 0 || i == 3 ? -reach : reach;
            cornerX[i] = centerX + dx;
            cornerY[i] = centerY + dy;
            localX[i] = (dx * cos + dy * sin) / outerRadius;
            localY[i] = (-dx * sin + dy * cos) / outerRadius;
        }
        this.bounds = ElementBounds.of(this.pose, centerX - reach, centerY - reach, centerX + reach, centerY + reach,
            scissor, bounds);
        return bounds != null;
    }

    @Override
    public void buildVertices(VertexConsumer consumer) {
        for (int i = 0; i < 4; i++) {
            consumer.addVertexWith2DPose(pose, cornerX[i], cornerY[i])
                .setColor(color)
                .setUv(localX[i], localY[i])
                .setUv1(inner, kind)
                .setLineWidth(halfOpen);
        }
    }

    @Override
    public RenderPipeline pipeline() {
        return GuiPipelines.WHEEL;
    }

    @Override
    public TextureSetup textureSetup() {
        return TextureSetup.noTexture();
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

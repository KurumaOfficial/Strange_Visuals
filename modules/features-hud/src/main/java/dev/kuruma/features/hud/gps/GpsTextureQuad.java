package dev.kuruma.features.hud.gps;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.render.GuiVertex;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.gui.render.state.GuiElementRenderState;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;

/**
 * One textured GUI quad with Soup's vertical two-color gradient.
 *
 * <p>Vanilla {@code GuiGraphics.blit} only accepts a single tint color; this state emits the four
 * vertices with independent top/bottom colors so the GPS arrow and marker keep Soup's dark,
 * half-transparent bottom edge.</p>
 */
record GpsTextureQuad(
    RenderPipeline pipeline,
    TextureSetup textureSetup,
    Matrix3x2fc pose,
    float x0,
    float y0,
    float x1,
    float y1,
    float u0,
    float v0,
    float u1,
    float v1,
    int topColor,
    int bottomColor,
    ScreenRectangle scissorArea
) implements GuiElementRenderState {
    @Override
    public void buildVertices(VertexConsumer consumer) {
        GuiVertex.add(consumer, pose, x0, y1)
            .setColor(bottomColor)
            .setUv(u0, v1);
        GuiVertex.add(consumer, pose, x1, y1)
            .setColor(bottomColor)
            .setUv(u1, v1);
        GuiVertex.add(consumer, pose, x1, y0)
            .setColor(topColor)
            .setUv(u1, v0);
        GuiVertex.add(consumer, pose, x0, y0)
            .setColor(topColor)
            .setUv(u0, v0);
    }

    @Override
    public ScreenRectangle bounds() {
        int left = Math.round(Math.min(x0, x1));
        int top = Math.round(Math.min(y0, y1));
        int right = Math.round(Math.max(x0, x1));
        int bottom = Math.round(Math.max(y0, y1));
        return new ScreenRectangle(left, top, Math.max(1, right - left), Math.max(1, bottom - top))
            .transformMaxBounds(new Matrix3x2f(pose));
    }
}

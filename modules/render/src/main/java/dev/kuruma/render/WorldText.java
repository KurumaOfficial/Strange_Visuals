package dev.kuruma.render;

import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.ArrayList;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.font.TextRenderable;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderType;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;

/** Draws prepared, centred vanilla font glyphs with ordinary world depth testing. */
public final class WorldText {

    private static final float OUTLINE_RADIUS = 0.28f;
    private final Matrix4f shifted = new Matrix4f();
    private final TintVertices vertices = new TintVertices();

    /** Prepares a short label around the centre of its line box. */
    public static Label prepare(Font font, String text) {
        var glyphs = new ArrayList<Glyph>(text.length());
        font.prepareText(text, -font.width(text) * 0.5f, -font.lineHeight * 0.5f, -1, false, 0)
            .visit(new Font.GlyphVisitor() {
                @Override
                public void acceptGlyph(TextRenderable.Styled glyph) {
                    glyphs.add(new Glyph(glyph, glyph.renderType(Font.DisplayMode.NORMAL)));
                }
            });
        return new Label(glyphs.toArray(Glyph[]::new));
    }

    /** Draws the glyphs with a thin black outline at the current billboard transform. */
    public void draw(Label text, Matrix4fc pose, MultiBufferSource buffers, int color) {
        if (color >>> 24 == 0) {
            return;
        }
        int outline = Math.round((color >>> 24) * 0.65f) << 24;
        try {
            for (int x = -1; x <= 1; x++) {
                for (int y = -1; y <= 1; y++) {
                    if (x != 0 || y != 0) {
                        shifted.set(pose).translate(x * OUTLINE_RADIUS, y * OUTLINE_RADIUS, 0);
                        drawGlyphs(text, shifted, buffers, outline);
                    }
                }
            }
            drawGlyphs(text, shifted.set(pose), buffers, color);
        } finally {
            vertices.target = null;
        }
    }

    private void drawGlyphs(Label text, Matrix4f pose, MultiBufferSource buffers, int color) {
        RenderType current = null;
        vertices.color = color;
        for (Glyph glyph : text.glyphs) {
            if (current != glyph.type) {
                current = glyph.type;
                vertices.target = buffers.getBuffer(current);
            }
            glyph.geometry.render(pose, vertices, LightTexture.FULL_BRIGHT, false);
        }
    }

    /** Glyph shapes and texture references prepared on a client event. */
    public static final class Label {
        private final Glyph[] glyphs;

        private Label(Glyph[] glyphs) {
            this.glyphs = glyphs;
        }
    }

    private record Glyph(TextRenderable.Styled geometry, RenderType type) {
    }

    private static final class TintVertices implements VertexConsumer {
        VertexConsumer target;
        int color;
        private final Vector3f transformed = new Vector3f();

        @Override
        public VertexConsumer addVertex(Matrix4fc pose, float x, float y, float z) {
            pose.transformPosition(x, y, z, transformed);
            return addVertex(transformed.x, transformed.y, transformed.z);
        }

        @Override
        public VertexConsumer addVertex(float x, float y, float z) {
            target.addVertex(x, y, z);
            return this;
        }

        @Override
        public VertexConsumer setColor(int ignored) {
            target.setColor(color);
            return this;
        }

        @Override
        public VertexConsumer setColor(int r, int g, int b, int a) {
            return setColor(color);
        }

        @Override
        public VertexConsumer setUv(float u, float v) {
            target.setUv(u, v);
            return this;
        }

        @Override
        public VertexConsumer setUv1(int u, int v) {
            target.setUv1(u, v);
            return this;
        }

        @Override
        public VertexConsumer setUv2(int u, int v) {
            target.setUv2(u, v);
            return this;
        }

        @Override
        public VertexConsumer setNormal(float x, float y, float z) {
            target.setNormal(x, y, z);
            return this;
        }

        @Override
        public VertexConsumer setLineWidth(float width) {
            target.setLineWidth(width);
            return this;
        }
    }
}

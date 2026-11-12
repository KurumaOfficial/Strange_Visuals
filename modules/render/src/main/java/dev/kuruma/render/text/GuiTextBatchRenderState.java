package dev.kuruma.render.text;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.gui.render.state.GuiElementRenderState;
import net.minecraft.util.Mth;
import org.joml.Matrix3x2fc;

import java.util.Arrays;
import java.util.Objects;

/**
 * GUI render state that batches several text strings of one font into one draw.
 *
 * <p>Strings keep their submission order and each string emits the same glyph quads as
 * {@link GuiTextRenderState}. The union of the per-string screen bounds is computed once.</p>
 */
public final class GuiTextBatchRenderState implements GuiElementRenderState {
    private final RenderPipeline pipeline;
    private final TextureSetup textureSetup;
    private final Matrix3x2fc pose;
    private final ScreenRectangle scissorArea;
    private final ScreenRectangle bounds;
    private final KurumaFont font;
    private final String[] texts;
    private final int[] xs;
    private final int[] ys;
    private final int[] colors;
    private final int count;

    private GuiTextBatchRenderState(
        RenderPipeline pipeline,
        TextureSetup textureSetup,
        Matrix3x2fc pose,
        ScreenRectangle scissorArea,
        ScreenRectangle bounds,
        KurumaFont font,
        String[] texts,
        int[] xs,
        int[] ys,
        int[] colors,
        int count
    ) {
        this.pipeline = pipeline;
        this.textureSetup = textureSetup;
        this.pose = pose;
        this.scissorArea = scissorArea;
        this.bounds = bounds;
        this.font = font;
        this.texts = texts;
        this.xs = xs;
        this.ys = ys;
        this.colors = colors;
        this.count = count;
    }

    @Override
    public void buildVertices(VertexConsumer consumer) {
        for (int index = 0; index < count; index++) {
            font.buildVertices(consumer, pose, xs[index], ys[index], colors[index], texts[index]);
        }
    }

    @Override
    public ScreenRectangle bounds() {
        return bounds;
    }

    @Override
    public RenderPipeline pipeline() {
        return pipeline;
    }

    @Override
    public TextureSetup textureSetup() {
        return textureSetup;
    }

    @Override
    public ScreenRectangle scissorArea() {
        return scissorArea;
    }

    /**
     * Accumulates strings and computes their union bounds.
     */
    public static final class Builder {
        private final RenderPipeline pipeline;
        private final TextureSetup textureSetup;
        private final Matrix3x2fc pose;
        private final ScreenRectangle scissorArea;
        private final KurumaFont font;

        private String[] texts;
        private int[] xs;
        private int[] ys;
        private int[] colors;
        private int count;
        private int minX = Integer.MAX_VALUE;
        private int minY = Integer.MAX_VALUE;
        private int maxX = Integer.MIN_VALUE;
        private int maxY = Integer.MIN_VALUE;

        /**
         * Creates a batch for one font, pose and scissor.
         *
         * @param pipeline     text pipeline
         * @param textureSetup font atlas texture
         * @param pose         GUI pose shared by every string
         * @param scissorArea  active scissor rectangle, or {@code null}
         * @param font         font atlas
         */
        public Builder(
            RenderPipeline pipeline,
            TextureSetup textureSetup,
            Matrix3x2fc pose,
            ScreenRectangle scissorArea,
            KurumaFont font
        ) {
            this(pipeline, textureSetup, pose, scissorArea, font, 4);
        }

        /**
         * Creates a batch with room for an expected number of strings.
         *
         * <p>Callers that already know the upper bound avoid repeated array growth and the
         * associated garbage on every frame.</p>
         *
         * @param pipeline        text pipeline
         * @param textureSetup    font atlas texture
         * @param pose            GUI pose shared by every string
         * @param scissorArea     active scissor rectangle, or {@code null}
         * @param font            font atlas
         * @param expectedStrings expected upper bound, clamped to at least one
         */
        public Builder(
            RenderPipeline pipeline,
            TextureSetup textureSetup,
            Matrix3x2fc pose,
            ScreenRectangle scissorArea,
            KurumaFont font,
            int expectedStrings
        ) {
            this.pipeline = Objects.requireNonNull(pipeline, "pipeline");
            this.textureSetup = Objects.requireNonNull(textureSetup, "textureSetup");
            this.pose = Objects.requireNonNull(pose, "pose");
            this.font = Objects.requireNonNull(font, "font");
            this.scissorArea = scissorArea;
            int capacity = Math.max(1, expectedStrings);
            this.texts = new String[capacity];
            this.xs = new int[capacity];
            this.ys = new int[capacity];
            this.colors = new int[capacity];
        }

        /**
         * Appends one string, measuring its width for the bounds.
         *
         * @param text  text to draw
         * @param x     left edge
         * @param y     top edge
         * @param color ARGB color
         */
        public void add(String text, int x, int y, int color) {
            add(text, x, y, color, font.width(text));
        }

        /**
         * Appends one string with a caller-cached width.
         *
         * <p>The width must be the same value {@link KurumaFont#width(String)} would return for this
         * font. Callers that already measured the string during layout avoid re-scanning it every
         * frame while producing identical bounds.</p>
         *
         * @param text  text to draw
         * @param x     left edge
         * @param y     top edge
         * @param color ARGB color
         * @param width cached GUI-space advance width
         */
        public void add(String text, int x, int y, int color, float width) {
            if (text == null || text.isEmpty()) {
                return;
            }
            int index = count;
            if (index >= texts.length) {
                int next = Math.max(8, index * 2);
                texts = Arrays.copyOf(texts, next);
                xs = Arrays.copyOf(xs, next);
                ys = Arrays.copyOf(ys, next);
                colors = Arrays.copyOf(colors, next);
            }
            texts[index] = text;
            xs[index] = x;
            ys[index] = y;
            colors[index] = color;
            count++;

            float x1 = x + Math.max(1, (int) Math.ceil(width));
            float y1 = y + Math.max(1, (int) Math.ceil(font.height(text)));
            int left = Mth.floor(x);
            int top = Mth.floor(y);
            int right = Mth.ceil(x1);
            int bottom = Mth.ceil(y1);
            float x00 = pose.m00() * left + pose.m10() * top + pose.m20();
            float y00 = pose.m01() * left + pose.m11() * top + pose.m21();
            float x10 = pose.m00() * right + pose.m10() * top + pose.m20();
            float y10 = pose.m01() * right + pose.m11() * top + pose.m21();
            float x01 = pose.m00() * left + pose.m10() * bottom + pose.m20();
            float y01 = pose.m01() * left + pose.m11() * bottom + pose.m21();
            float x11 = pose.m00() * right + pose.m10() * bottom + pose.m20();
            float y11 = pose.m01() * right + pose.m11() * bottom + pose.m21();
            float minXf = Math.min(Math.min(x00, x10), Math.min(x01, x11));
            float maxXf = Math.max(Math.max(x00, x10), Math.max(x01, x11));
            float minYf = Math.min(Math.min(y00, y10), Math.min(y01, y11));
            float maxYf = Math.max(Math.max(y00, y10), Math.max(y01, y11));
            int quadLeft = Mth.floor(minXf);
            int quadTop = Mth.floor(minYf);
            int quadRight = quadLeft + Mth.ceil(maxXf - minXf);
            int quadBottom = quadTop + Mth.ceil(maxYf - minYf);
            minX = Math.min(minX, quadLeft);
            minY = Math.min(minY, quadTop);
            maxX = Math.max(maxX, quadRight);
            maxY = Math.max(maxY, quadBottom);
        }

        /**
         * Returns whether any string was added.
         *
         * @return {@code true} when the batch is non-empty
         */
        public boolean isEmpty() {
            return count == 0;
        }

        /**
         * Creates the immutable render state.
         *
         * @return batch state, or {@code null} when no string was added
         */
        public GuiTextBatchRenderState build() {
            if (count == 0) {
                return null;
            }
            return new GuiTextBatchRenderState(
                pipeline,
                textureSetup,
                pose,
                scissorArea,
                new ScreenRectangle(minX, minY, maxX - minX, maxY - minY),
                font,
                texts,
                xs,
                ys,
                colors,
                count
            );
        }
    }
}

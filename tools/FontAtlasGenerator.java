import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.font.FontRenderContext;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;

import javax.imageio.ImageIO;

/**
 * Offline generator for the Kuruma font atlases.
 *
 * <p>This tool is not part of the runtime. It rasterizes Inter with AWT and writes PNG + JSON
 * assets consumed by {@code KurumaFont}. The generator mirrors Soup's {@code GlyphMap}: fractional
 * metrics are disabled, each glyph uses its string-bounds cell, the baseline is the cell top plus
 * the font ascent, and the cell width is the advance. Run it from the repository root:</p>
 *
 * <pre>
 * java tools/FontAtlasGenerator.java tools/fonts \
 *     modules/render/src/main/resources/assets/kuruma/fonts 8 10 11 12 13 14 15 16 18 20 24
 * </pre>
 */
public final class FontAtlasGenerator {
    private static final int ATLAS_SIZE = 512;
    private static final int PADDING = 1;
    private static final int RASTER_SCALE = 2;
    private static final FontRenderContext RENDER_CONTEXT =
        new FontRenderContext(new AffineTransform(), true, false);

    private FontAtlasGenerator() {
    }

    public static void main(String[] args) throws Exception {
        if (args.length < 3) {
            throw new IllegalArgumentException(
                "usage: FontAtlasGenerator <fontDir> <assetDir> <size> [size...]"
            );
        }
        Path fontDir = Path.of(args[0]);
        Path assetDir = Path.of(args[1]);
        Files.createDirectories(assetDir);
        for (String family : new String[]{"inter", "inter_bold"}) {
            Path fontPath = fontDir.resolve(family + ".otf");
            Font base = Font.createFont(Font.TRUETYPE_FONT, fontPath.toFile());
            for (int i = 2; i < args.length; i++) {
                int guiSize = Integer.parseInt(args[i]);
                generate(assetDir, family, base, guiSize);
            }
        }
    }

    private static void generate(Path assetDir, String family, Font base, int guiSize) throws IOException {
        float pixelSize = guiSize / 2.0f;
        Font font = base.deriveFont(Font.PLAIN, pixelSize * RASTER_SCALE);
        BufferedImage atlas = new BufferedImage(ATLAS_SIZE, ATLAS_SIZE, BufferedImage.TYPE_INT_ARGB);
        Graphics2D graphics = atlas.createGraphics();
        StringBuilder glyphJson = new StringBuilder(8192);
        float ascent;
        float lineHeight;
        try {
            graphics.setRenderingHint(
                RenderingHints.KEY_FRACTIONALMETRICS,
                RenderingHints.VALUE_FRACTIONALMETRICS_OFF
            );
            graphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);
            graphics.setRenderingHint(
                RenderingHints.KEY_TEXT_ANTIALIASING,
                RenderingHints.VALUE_TEXT_ANTIALIAS_ON
            );
            graphics.setFont(font);
            graphics.setColor(Color.WHITE);
            FontMetrics metrics = graphics.getFontMetrics();
            ascent = metrics.getAscent() / (float) RASTER_SCALE;
            lineHeight = Math.max(1.0f, metrics.getHeight() / (float) RASTER_SCALE);

            AtlasWriter writer = new AtlasWriter(atlas, graphics, metrics.getAscent());
            for (int code = 32; code < 128; code++) {
                appendGlyph(glyphJson, code, writer.write((char) code));
            }
            for (int code = 0x0400; code <= 0x04FF; code++) {
                appendGlyph(glyphJson, code, writer.write((char) code));
            }
        } finally {
            graphics.dispose();
        }

        String baseName = family + "_" + guiSize;
        ImageIO.write(atlas, "png", assetDir.resolve(baseName + ".png").toFile());
        String json = String.format(
            Locale.ROOT,
            "{\n  \"family\": \"%s\",\n  \"size\": %d,\n  \"pixelSize\": %.4f,\n"
                + "  \"ascent\": %.4f,\n  \"lineHeight\": %.4f,\n"
                + "  \"atlasWidth\": %d,\n  \"atlasHeight\": %d,\n  \"glyphs\": {%s\n  }\n}\n",
            family,
            guiSize,
            pixelSize,
            ascent,
            lineHeight,
            ATLAS_SIZE,
            ATLAS_SIZE,
            glyphJson
        );
        Files.writeString(assetDir.resolve(baseName + ".json"), json, StandardCharsets.UTF_8);
        System.out.println("Generated " + baseName);
    }

    private static void appendGlyph(StringBuilder json, int code, Glyph glyph) {
        if (json.length() > 0) {
            json.append(',');
        }
        json.append("\n    \"")
            .append(code)
            .append("\": [")
            .append(fmt(glyph.u0)).append(',')
            .append(fmt(glyph.v0)).append(',')
            .append(fmt(glyph.u1)).append(',')
            .append(fmt(glyph.v1)).append(',')
            .append(fmt(glyph.advance)).append(',')
            .append(fmt(glyph.width)).append(',')
            .append(fmt(glyph.height)).append(',')
            .append(fmt(glyph.offsetX)).append(',')
            .append(fmt(glyph.offsetY)).append(']');
    }

    private static String fmt(float value) {
        return String.format(Locale.ROOT, "%.5f", value);
    }

    private record Glyph(
        float u0,
        float v0,
        float u1,
        float v1,
        float advance,
        float width,
        float height,
        float offsetX,
        float offsetY
    ) {
    }

    private static final class AtlasWriter {
        private final BufferedImage image;
        private final Graphics2D graphics;
        private final float ascent;
        private int cursorX = PADDING;
        private int cursorY = PADDING;
        private int rowHeight;

        private AtlasWriter(BufferedImage image, Graphics2D graphics, float ascent) {
            this.image = image;
            this.graphics = graphics;
            this.ascent = ascent;
        }

        private Glyph write(char character) {
            String text = String.valueOf(character);
            Rectangle2D bounds = graphics.getFont().getStringBounds(text, RENDER_CONTEXT);
            int glyphWidth = (int) Math.ceil(bounds.getWidth());
            int glyphHeight = (int) Math.ceil(bounds.getHeight());
            float advance = glyphWidth / (float) RASTER_SCALE;
            if (glyphWidth <= 0 || glyphHeight <= 0) {
                return new Glyph(0.0f, 0.0f, 0.0f, 0.0f, advance, 0.0f, 0.0f, 0.0f, 0.0f);
            }

            int cellWidth = glyphWidth + PADDING * 2;
            int cellHeight = glyphHeight + PADDING * 2;
            if (cellWidth > ATLAS_SIZE - PADDING * 2 || cellHeight > ATLAS_SIZE - PADDING * 2) {
                throw new IllegalStateException("Glyph does not fit: " + character);
            }
            if (cursorX + cellWidth > ATLAS_SIZE - PADDING) {
                cursorX = PADDING;
                cursorY += rowHeight + PADDING;
                rowHeight = 0;
            }
            if (cursorY + cellHeight > ATLAS_SIZE - PADDING) {
                throw new IllegalStateException("Atlas overflow at glyph " + character);
            }

            // Soup's FontRenderer draws every glyph with its baseline at the cell top plus the
            // font ascent, and uses the whole string-bounds cell as the quad. There is no
            // visual-bounds crop or per-glyph offset; the cell width is also the advance.
            graphics.drawString(text, cursorX + PADDING, cursorY + PADDING + ascent);

            Glyph glyph = new Glyph(
                (cursorX + PADDING) / (float) ATLAS_SIZE,
                (cursorY + PADDING) / (float) ATLAS_SIZE,
                (cursorX + PADDING + glyphWidth) / (float) ATLAS_SIZE,
                (cursorY + PADDING + glyphHeight) / (float) ATLAS_SIZE,
                advance,
                glyphWidth / (float) RASTER_SCALE,
                glyphHeight / (float) RASTER_SCALE,
                0.0f,
                0.0f
            );
            cursorX += cellWidth + PADDING;
            rowHeight = Math.max(rowHeight, cellHeight);
            return glyph;
        }
    }
}

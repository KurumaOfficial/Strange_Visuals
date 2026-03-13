package Holo.Project.api.system.font;

import com.mojang.blaze3d.systems.RenderSystem;
import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;

import Holo.Project.api.system.font.entry.DrawEntry;
import Holo.Project.api.system.font.glyph.Glyph;
import Holo.Project.api.system.font.glyph.GlyphMap;

import java.awt.Color;
import java.awt.Font;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ThreadLocalRandom;

public final class FontRenderer {

    private static final int STRING_BUILDER_POOL_SIZE = 16;
    private static final Queue<StringBuilder> STRING_BUILDER_POOL = new ArrayDeque<>(STRING_BUILDER_POOL_SIZE);
    private static final int COLOR_INTERP_CACHE_MAX = 2048;
    /** LRU-кэш интерполяции цветов. Ограничен {@value #COLOR_INTERP_CACHE_MAX} записями через removeEldestEntry. */
    private static final Map<Long, Integer> COLOR_INTERP_CACHE = new LinkedHashMap<>(COLOR_INTERP_CACHE_MAX, 0.75f, true) {
        @Override
        protected boolean removeEldestEntry(Map.Entry<Long, Integer> eldest) {
            return size() > COLOR_INTERP_CACHE_MAX;
        }
    };
    private static final Map<Character, Integer> COLOR_CODES = new HashMap<>();
    /** Время анимации (секунды). Volatile — читается из render-треда, пишется тоже в нём, но
     * volatile гарантирует видимость при будущих рефакторингах с параллельным доступом. */
    private static volatile double animationTime;

    private static final int GLYPH_CACHE_MAX = 4096;

    private final Object2ObjectMap<Identifier, ObjectList<DrawEntry>> glyphPageCache = new Object2ObjectOpenHashMap<>();
    private final ObjectList<GlyphMap> maps = new ObjectArrayList<>();
    /** LRU-кэш глифов. Ограничен {@value #GLYPH_CACHE_MAX} записями для предотвращения утечки памяти. */
    private final Map<Character, Glyph> glyphCache = new LinkedHashMap<>(GLYPH_CACHE_MAX, 0.75f, true) {
        @Override
        protected boolean removeEldestEntry(Map.Entry<Character, Glyph> eldest) {
            return size() > GLYPH_CACHE_MAX;
        }
    };

    private Font font;

    /**
     * Возвращает текущее время анимации (секунды с момента последнего обновления).
     *
     * @return время анимации в секундах
     */
    public static double getAnimationTime() {
        return animationTime;
    }

    public FontRenderer(Font font, float sizePx) {
        init(font, sizePx);
    }

    private void init(Font font, float sizePx) {
        this.font = font.deriveFont(sizePx * 2.0F);
    }

    private GlyphMap generateMap(char from, char to) {
        GlyphMap glyphMap = new GlyphMap(from, to, font, randomIdentifier(), 5);
        maps.add(glyphMap);
        return glyphMap;
    }

    private Glyph locateGlyph(char glyph) {
        Glyph cached = glyphCache.get(glyph);
        if (cached != null) {
            return cached;
        }

        ObjectListIterator<GlyphMap> base = maps.iterator();
        while (base.hasNext()) {
            GlyphMap map = base.next();
            if (map.contains(glyph)) {
                Glyph found = map.getGlyph(glyph);
                glyphCache.put(glyph, found);
                return found;
            }
        }

        char basex = (char) floorNearestMulN(glyph, 128);
        Glyph result = generateMap(basex, (char) (basex + 128)).getGlyph(glyph);
        glyphCache.put(glyph, result);
        return result;
    }

    private static StringBuilder acquireStringBuilder() {
        StringBuilder sb = STRING_BUILDER_POOL.poll();
        if (sb == null) {
            sb = new StringBuilder(256);
        } else {
            sb.setLength(0);
        }
        return sb;
    }

    private static void releaseStringBuilder(StringBuilder sb) {
        if (STRING_BUILDER_POOL.size() < STRING_BUILDER_POOL_SIZE) {
            sb.setLength(0);
            STRING_BUILDER_POOL.offer(sb);
        }
    }

    public void drawText(MatrixStack matrix, Text text, double x, double y) {
        StringBuilder sb = acquireStringBuilder();
        try {
            findStyle(sb, text);
            drawString(matrix, sb.toString(), x, y, 0xFFFFFFFF);
        } finally {
            releaseStringBuilder(sb);
        }
    }

    public void findStyle(StringBuilder sb, Text component) {
        Style style = component.getStyle();
        if (component.getSiblings().isEmpty()) {
            TextColor color = style.getColor();
            if (color != null) {
                sb.append(formatting(color.getRgb()));
            }
            sb.append(component.getString()).append(Formatting.RESET);
        } else {
            component.getWithStyle(style).forEach(text -> findStyle(sb, text));
        }
    }

    public void drawStringWithScroll(MatrixStack matrix, String text, double x, double y, float width, int color) {
        String separation = "  |  ";
        float textWidth = getStringWidth(text + separation);
        if (textWidth - width < 10.0F) {
            drawString(matrix, text, x, y, color);
        } else {
            drawString(matrix, text + separation + text, x - textScrolling(textWidth), y, color);
        }
    }

    public void drawString(MatrixStack matrix, String text, double x, double y, int color) {
        char[] chars = text.toCharArray();
        float xOffset = 0.0F;
        float yOffset = 0.0F;
        int lineStart = 0;
        StringBuilder stringColor = new StringBuilder();
        boolean colorFormat = false;
        boolean textColor = false;
        int clr = color;

        for (int i = 0; i < chars.length; i++) {
            char c = chars[i];
            if (c == 167) {
                colorFormat = true;
            } else if (colorFormat) {
                colorFormat = false;
                char c1 = Character.toUpperCase(c);
                Integer code = COLOR_CODES.get(c1);
                if (code != null) {
                    clr = new Color(code).getRGB();
                } else if (c1 == 'R') {
                    clr = color;
                }
            } else if (c == 9167) {
                if (textColor) {
                    try {
                        String colorString = stringColor.toString();
                        if (colorString.matches("\\d+")) {
                            clr = new Color(Integer.parseInt(colorString)).getRGB();
                        }
                    } catch (IllegalArgumentException ignored) {
                        // ignore invalid color
                    }
                    stringColor.setLength(0);
                }
                textColor = !textColor;
            } else if (textColor) {
                stringColor.append(c);
            } else if (c == '\n') {
                yOffset += getStringHeight(text.substring(lineStart, i)) - 2.0F;
                xOffset = 0.0F;
                lineStart = i + 1;
            } else {
                Glyph glyph = locateGlyph(c);
                if (glyph != null) {
                    if (glyph.value() != ' ') {
                        Identifier i1 = glyph.owner().bindToTexture;
                        DrawEntry entry = new DrawEntry(xOffset, yOffset, clr, glyph);
                        glyphPageCache.computeIfAbsent(i1, integer -> new ObjectArrayList<>()).add(entry);
                    }
                    xOffset += glyph.width();
                }
            }
        }

        if (!glyphPageCache.isEmpty()) {
            drawGlyphs(matrix, x, y);
        }

        clearGlyphCache();
    }

    public void drawGradientString(MatrixStack matrix, String text, double x, double y, int colorStart, int colorEnd) {
        char[] chars = text.toCharArray();
        float xOffset = 0.0F;
        float yOffset = 0.0F;
        int lineStart = 0;
        int textLength = text.length();
        int gradientDenominator = Math.max(1, textLength - 1);

        for (int i = 0; i < chars.length; i++) {
            char c = chars[i];
            if (c == '\n') {
                yOffset += getStringHeight(text.substring(lineStart, i)) - 2.0F;
                xOffset = 0.0F;
                lineStart = i + 1;
            } else {
                Glyph glyph = locateGlyph(c);
                if (glyph != null) {
                    if (glyph.value() != ' ') {
                        float t = (float) i / gradientDenominator;
                        int color = interpolateColor(colorStart, colorEnd, t);
                        Identifier i1 = glyph.owner().bindToTexture;
                        DrawEntry entry = new DrawEntry(xOffset, yOffset, color, glyph);
                        glyphPageCache.computeIfAbsent(i1, integer -> new ObjectArrayList<>()).add(entry);
                    }
                    xOffset += glyph.width();
                }
            }
        }

        if (!glyphPageCache.isEmpty()) {
            drawGlyphs(matrix, x, y);
        }

        clearGlyphCache();
    }

    public void drawAnimatedGradientString(MatrixStack matrix, String text, double x, double y,
                                           int colorStart, int colorEnd, double waveLength, double speed) {
        animationTime = System.currentTimeMillis() / 1000.0;
        char[] chars = text.toCharArray();
        float xOffset = 0.0F;
        float yOffset = 0.0F;
        int lineStart = 0;
        int textLength = text.length();

        for (int i = 0; i < chars.length; i++) {
            char c = chars[i];
            if (c == '\n') {
                yOffset += getStringHeight(text.substring(lineStart, i)) - 2.0F;
                xOffset = 0.0F;
                lineStart = i + 1;
            } else {
                Glyph glyph = locateGlyph(c);
                if (glyph != null) {
                    if (glyph.value() != ' ') {
                        float t = (float) i / Math.max(1, textLength - 1);
                        double wave = Math.sin(t * waveLength - animationTime * speed);
                        float normalizedWave = (float) ((wave + 1.0) / 2.0);
                        int color = interpolateColor(colorStart, colorEnd, normalizedWave);
                        Identifier i1 = glyph.owner().bindToTexture;
                        DrawEntry entry = new DrawEntry(xOffset, yOffset, color, glyph);
                        glyphPageCache.computeIfAbsent(i1, integer -> new ObjectArrayList<>()).add(entry);
                    }
                    xOffset += glyph.width();
                }
            }
        }

        if (!glyphPageCache.isEmpty()) {
            drawGlyphs(matrix, x, y);
        }

        clearGlyphCache();
    }

    public void drawAnimatedGradientString(MatrixStack matrix, String text, double x, double y, int colorStart, int colorEnd) {
        drawAnimatedGradientString(matrix, text, x, y, colorStart, colorEnd, Math.PI, 5.0);
    }

    private void clearGlyphCache() {
        ObjectIterator<ObjectList<DrawEntry>> it = glyphPageCache.values().iterator();
        while (it.hasNext()) {
            ObjectList<DrawEntry> list = it.next();
            list.clear();
        }
        glyphPageCache.clear();
    }

    private void drawGlyphs(MatrixStack matrix, double x, double y) {
        matrix.push();
        matrix.translate(x, y - 3.0, 0.0);
        matrix.scale(0.5F, 0.5F, 1.0F);
        Matrix4f matrix4f = matrix.peek().getPositionMatrix();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);

        ObjectIterator<Identifier> keyIterator = glyphPageCache.keySet().iterator();
        while (keyIterator.hasNext()) {
            Identifier identifier = keyIterator.next();
            RenderSystem.setShaderTexture(0, identifier);
            BufferBuilder buffer = Tessellator.getInstance().begin(VertexFormat.DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
            ObjectListIterator<DrawEntry> entryIterator = glyphPageCache.get(identifier).iterator();
            while (entryIterator.hasNext()) {
                DrawEntry drawEntry = entryIterator.next();
                float x1 = drawEntry.atX();
                float y1 = drawEntry.atY();
                Glyph glyph = drawEntry.toDraw();
                GlyphMap glyphMap = glyph.owner();
                float width = glyph.width();
                float height = glyph.height();
                float u1 = (float) glyph.u() / glyphMap.getWidth();
                float v1 = (float) glyph.v() / glyphMap.getHeight();
                float u2 = (float) (glyph.u() + glyph.width()) / glyphMap.getWidth();
                float v2 = (float) (glyph.v() + glyph.height()) / glyphMap.getHeight();
                int color = drawEntry.color();
                buffer.vertex(matrix4f, x1, y1 + height, 0.0F).texture(u1, v2).color(color);
                buffer.vertex(matrix4f, x1 + width, y1 + height, 0.0F).texture(u2, v2).color(color);
                buffer.vertex(matrix4f, x1 + width, y1, 0.0F).texture(u2, v1).color(color);
                buffer.vertex(matrix4f, x1, y1, 0.0F).texture(u1, v1).color(color);
            }
            BufferRenderer.drawWithGlobalProgram(buffer.end());
        }

        RenderSystem.disableBlend();
        matrix.pop();
    }

    public void drawCenteredString(MatrixStack stack, String s, double x, double y, int color) {
        drawString(stack, s, x - getStringWidth(s) / 2.0F, y, color);
    }

    public float getStringWidth(Text text) {
        return text != null ? getStringWidth(text.getString()) : 0.0F;
    }

    public float getStringWidth(String text) {
        float currentLine = 0.0F;
        float maxPreviousLines = 0.0F;
        boolean ignore = false;

        for (char c : text.toCharArray()) {
            if (ignore) {
                ignore = false;
            } else if (c == 167) {
                ignore = true;
            } else if (c == '\n') {
                maxPreviousLines = Math.max(currentLine, maxPreviousLines);
                currentLine = 0.0F;
            } else {
                Glyph glyph = locateGlyph(c);
                currentLine += glyph == null ? 0.0F : glyph.width();
            }
        }

        return Math.max(currentLine, maxPreviousLines) / 2.0F;
    }

    public float getStringHeight(Text text) {
        return getStringHeight(text.getString());
    }

    public float getStringHeight(String text) {
        float currentLine = 0.0F;
        float previous = 0.0F;

        for (char c : (text.isEmpty() ? " " : text).toCharArray()) {
            if (c == '\n') {
                currentLine = currentLine == 0.0F ? locateGlyph(' ').height() : currentLine;
                previous += currentLine;
                currentLine = 0.0F;
            } else {
                Glyph glyph = locateGlyph(c);
                currentLine = Math.max(glyph == null ? 0.0F : glyph.height(), currentLine);
            }
        }

        return currentLine + previous;
    }

    private int interpolateColor(int colorStart, int colorEnd, float t) {
        int quantizedT = (int) (t * 100.0F);
        long key = ((long) colorStart << 32) | (colorEnd & 0xFFFFFFFFL) | ((long) quantizedT << 48);
        Integer cached = COLOR_INTERP_CACHE.get(key);
        if (cached != null) {
            return cached;
        }

        float startAlpha = (colorStart >> 24 & 0xFF) / 255.0F;
        float startRed = (colorStart >> 16 & 0xFF) / 255.0F;
        float startGreen = (colorStart >> 8 & 0xFF) / 255.0F;
        float startBlue = (colorStart & 0xFF) / 255.0F;
        float endAlpha = (colorEnd >> 24 & 0xFF) / 255.0F;
        float endRed = (colorEnd >> 16 & 0xFF) / 255.0F;
        float endGreen = (colorEnd >> 8 & 0xFF) / 255.0F;
        float endBlue = (colorEnd & 0xFF) / 255.0F;
        float alpha = startAlpha + t * (endAlpha - startAlpha);
        float red = startRed + t * (endRed - startRed);
        float green = startGreen + t * (endGreen - startGreen);
        float blue = startBlue + t * (endBlue - startBlue);
        int result = (int) (alpha * 255.0F) << 24 | (int) (red * 255.0F) << 16 | (int) (green * 255.0F) << 8 | (int) (blue * 255.0F);
        COLOR_INTERP_CACHE.put(key, result);
        return result;
    }

    @Contract(value = "-> new", pure = true)
    @NotNull
    public static Identifier randomIdentifier() {
        return Identifier.of("holo", "temp/" + randomString(32));
    }

    public FontRenderer setFont(Font font) {
        this.font = font;
        return this;
    }

    public Font getFont() {
        return font;
    }

    public static String formatting(int color) {
        return "⏏" + color + "⏏";
    }

    private static float textScrolling(float textWidth) {
        int speed = (int) (textWidth * 75.0F);
        return (float) Math.min(Math.max(System.currentTimeMillis() % speed * Math.PI / speed, 0.0), 1.0) * textWidth;
    }

    private static int floorNearestMulN(int x, int n) {
        return n * (int) Math.floor((double) x / n);
    }

    private static String randomString(int length) {
        char[] alphabet = "abcdefghijklmnopqrstuvwxyz".toCharArray();
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            sb.append(alphabet[ThreadLocalRandom.current().nextInt(alphabet.length)]);
        }
        return sb.toString();
    }

    static {
        for (int i = 0; i < STRING_BUILDER_POOL_SIZE; i++) {
            STRING_BUILDER_POOL.offer(new StringBuilder(256));
        }

        COLOR_CODES.put('0', 0);
        COLOR_CODES.put('1', 170);
        COLOR_CODES.put('2', 43520);
        COLOR_CODES.put('3', 43690);
        COLOR_CODES.put('4', 11141120);
        COLOR_CODES.put('5', 11141290);
        COLOR_CODES.put('6', 16755200);
        COLOR_CODES.put('7', 11184810);
        COLOR_CODES.put('8', 5592405);
        COLOR_CODES.put('9', 5592575);
        COLOR_CODES.put('A', 5635925);
        COLOR_CODES.put('B', 5636095);
        COLOR_CODES.put('C', 16733525);
        COLOR_CODES.put('D', 16733695);
        COLOR_CODES.put('E', 16777045);
        COLOR_CODES.put('F', 16777215);

        animationTime = 0.0;
    }
}

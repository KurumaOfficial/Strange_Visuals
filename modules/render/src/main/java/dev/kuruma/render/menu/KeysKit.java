package dev.kuruma.render.menu;

import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.Fonts;
import dev.kuruma.render.GuiTexture;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.lwjgl.glfw.GLFW;

/**
 * The drawing pieces of the key manager (style 6's {@code KeybindManagerScreen}): its colours, the
 * key badge, the cross, the arrow of its windows, the light running round the quick-bind button, the
 * names of keys and wrapped text. Sizes are style 6's units.
 */
final class KeysKit {

    static final String CROSS = "";
    static final GuiTexture ARROW = GuiTexture.classpath("/assets/kuruma/textures/style6/arrow.png");

    /** Text sizes: style 6's 12- and 16-pixel faces. */
    static final float SMALL = 6;
    static final float NORMAL = 8;

    private KeysKit() {
    }

    /**
     * Style 6's key manager colours ({@code KbColors}): in its own design those, in any other the
     * same roles taken from the design's palette.
     */
    static final class Tones {
        /** Panels (a), keys (b) and hovered keys (c). */
        int panel;
        int key;
        int keyHover;
        /** The accent of bound keys (d), dim text (e), white text (f). */
        int accent;
        int dim;
        int white;
        /** Badges and fields (g), cards (h), red (i), dark red (j), the scroll thumb (k), light text (l). */
        int badge;
        int card;
        int red;
        int redDark;
        int thumb;
        int light;

        void update(MenuPaint paint, DockTones tones) {
            if (paint.look() == dev.kuruma.render.SurfaceLook.STYLE6) {
                panel = 0xFF111117;
                key = 0xFF191921;
                keyHover = 0xFF22222C;
                accent = 0xFF6448E3;
                dim = 0xFF565666;
                white = 0xFFFFFFFF;
                badge = 0xFF262631;
                card = 0xFF1E1E27;
                red = 0xFFF35242;
                redDark = 0xFF993831;
                thumb = 0xFF5940C9;
                light = 0xFFDFDFF3;
                return;
            }
            panel = tones.surfaceTop;
            key = DockTones.lift(panel, 8);
            keyHover = DockTones.lift(panel, 17);
            accent = tones.accentTop;
            dim = DockTones.mix(tones.text, panel, 0.6f);
            white = tones.white;
            badge = DockTones.lift(panel, 21);
            card = DockTones.lift(panel, 13);
            red = 0xFFF35242;
            redDark = 0xFF993831;
            thumb = DockTones.mix(tones.accentTop, 0xFF000000, 0.12f);
            light = tones.text;
        }
    }

    /** {@code color} at {@code alpha} of full: style 6's {@code KbUtil.a(Color, float)} sets, not scales. */
    static int at(int color, float alpha) {
        int a = Math.max(0, Math.min(255, Math.round(alpha * 255)));
        return a << 24 | color & 0xFFFFFF;
    }

    /** A rectangle rounded by {@code radius} with the corners named square. */
    static void corners(MenuPaint paint, float x, float y, float w, float h, float radius, int color,
                        boolean topLeft, boolean topRight, boolean bottomLeft, boolean bottomRight) {
        paint.shape(x, y, w, h, topLeft ? 0 : radius, topRight ? 0 : radius, bottomRight ? 0 : radius,
            bottomLeft ? 0 : radius, color, color, color, color);
    }

    /** An icon glyph of style 6's face with the top of its line at {@code top}, faded with the screen. */
    static void glyph(FadingPaint paint, String glyph, float size, float x, float top, int color) {
        FontFamily face = face(glyph);
        // Callers centre on the older face's line; the 2.0 face's line is another height, so keep its middle.
        float shift = face == FontFamily.STYLE6_ICONS ? 0
            : (Fonts.lineHeight(FontFamily.STYLE6_ICONS, size) - Fonts.lineHeight(face, size)) / 2;
        Draw.text(paint.graphics(), face, size, glyph, x, top + shift, DockTones.fade(color, paint.fade));
    }

    /** The icon face a glyph is in: the 2.0 face has U+E000 to U+E0B7, the older one U+E900 on (ADR-0256). */
    static FontFamily face(String glyph) {
        return glyph.codePointAt(0) < 0xE900 ? FontFamily.STYLE6_GUI_ICONS : FontFamily.STYLE6_ICONS;
    }

    static float glyphWidth(String glyph, float size) {
        return Fonts.width(face(glyph), size, glyph);
    }

    static float glyphHeight(float size) {
        return Fonts.lineHeight(FontFamily.STYLE6_ICONS, size);
    }

    /** Style 6's cross: its plus glyph turned by 45 degrees, {@code size} high, centred on the point. */
    static void cross(FadingPaint paint, float cx, float cy, float size, int color) {
        float faceSize = size * 32 / glyphHeight(32);
        float w = glyphWidth(CROSS, faceSize);
        float h = glyphHeight(faceSize);
        var pose = paint.graphics().pose();
        pose.pushMatrix();
        pose.translate(cx, cy).rotate((float) Math.toRadians(45)).translate(-cx, -cy);
        glyph(paint, CROSS, faceSize, cx - w / 2, cy - h / 2, color);
        pose.popMatrix();
    }

    /** The width of a key badge: its name and 12. */
    static float badgeWidth(MenuPaint paint, String name) {
        return paint.measure(SMALL, name) + 12;
    }

    /** A key badge 12 high, radius 4: the name centred in white on the accent. */
    static float badge(MenuPaint paint, float x, float y, String name, int fill, int ink, float alpha) {
        float width = badgeWidth(paint, name);
        paint.rect(x, y, width, 12, 4, at(fill, alpha));
        centred(paint, SMALL, name, x + width / 2, y + 6, at(ink, alpha), true);
        return width;
    }

    /** {@code value} centred on {@code cx}, its line centred on {@code middle}. */
    static void centred(MenuPaint paint, float size, String value, float cx, float middle, int color, boolean medium) {
        float width = medium ? paint.measure(size, value) : paint.regularMeasure(size, value);
        if (medium) {
            DockRows.middleMedium(paint, size, value, cx - width / 2, middle, color);
        } else {
            DockRows.middle(paint, size, value, cx - width / 2, middle, color);
        }
    }

    /**
     * The arrow of a window: under an up-pointing window it stands on the top edge in the middle,
     * otherwise on the left edge in the middle, pointing out.
     */
    static void arrow(FadingPaint paint, float x, float y, float w, float h, boolean up, int color) {
        float cx = up ? x + w / 2 : x - 2.5f + 0.5f;
        float cy = up ? y - 2.5f + 0.5f : y + h / 2;
        var pose = paint.graphics().pose();
        pose.pushMatrix();
        pose.translate(cx, cy).rotate((float) Math.toRadians(up ? -90 : 180)).translate(-cx, -cy);
        Draw.sprite(paint.graphics(), ARROW, cx - 2.5f, cy - 4.5f, 5, 9, DockTones.fade(color, paint.fade));
        pose.popMatrix();
    }

    /**
     * Style 6's running light: dots 1.5 across every 2 units along the rounded edge, the brightest at
     * {@code progress} of the way round and fading over the 85 % of the edge behind it.
     */
    static void runningLight(MenuPaint paint, float x, float y, float w, float h, float radius, float progress,
                             int color, float alpha) {
        float r = Math.min(radius, Math.min(w, h) / 2);
        float straightX = Math.max(0, w - 2 * r);
        float straightY = Math.max(0, h - 2 * r);
        float quarter = (float) (Math.PI / 2 * r);
        float length = 2 * straightX + 2 * straightY + 4 * quarter;
        if (length <= 0) {
            return;
        }
        float head = progress * length;
        float tail = length * 0.85f;
        for (float back = 0; back <= tail; back += 2) {
            float fade = (1 - back / tail) * alpha;
            float at = ((head - back) % length + length) % length;
            float px;
            float py;
            if (at <= straightX) {
                px = x + r + at;
                py = y;
            } else if ((at -= straightX) <= quarter) {
                double angle = Math.toRadians(-90 + at / quarter * 90);
                px = x + w - r + r * (float) Math.cos(angle);
                py = y + r + r * (float) Math.sin(angle);
            } else if ((at -= quarter) <= straightY) {
                px = x + w;
                py = y + r + at;
            } else if ((at -= straightY) <= quarter) {
                double angle = Math.toRadians(at / quarter * 90);
                px = x + w - r + r * (float) Math.cos(angle);
                py = y + h - r + r * (float) Math.sin(angle);
            } else if ((at -= quarter) <= straightX) {
                px = x + w - r - at;
                py = y + h;
            } else if ((at -= straightX) <= quarter) {
                double angle = Math.toRadians(90 + at / quarter * 90);
                px = x + r + r * (float) Math.cos(angle);
                py = y + h - r + r * (float) Math.sin(angle);
            } else if ((at -= quarter) <= straightY) {
                px = x;
                py = y + h - r - at;
            } else {
                at -= straightY;
                double angle = Math.toRadians(180 + at / quarter * 90);
                px = x + r + r * (float) Math.cos(angle);
                py = y + r + r * (float) Math.sin(angle);
            }
            paint.rect(px - 0.75f, py - 0.75f, 1.5f, 1.5f, 0, at(color, fade));
        }
    }

    /** {@code value} broken at spaces into lines no wider than {@code width}. */
    static List<String> wrap(MenuPaint paint, float size, String value, float width, boolean medium) {
        List<String> lines = new ArrayList<>();
        StringBuilder line = new StringBuilder();
        for (String word : value.split(" ")) {
            String joined = line.isEmpty() ? word : line + " " + word;
            float measured = medium ? paint.measure(size, joined) : paint.regularMeasure(size, joined);
            if (measured > width && !line.isEmpty()) {
                lines.add(line.toString());
                line.setLength(0);
                line.append(word);
            } else {
                line.setLength(0);
                line.append(joined);
            }
        }
        if (!line.isEmpty()) {
            lines.add(line.toString());
        }
        return lines;
    }

    /** The height of {@code lines} of text {@code size} high, {@code gap} apart. */
    static float linesHeight(MenuPaint paint, float size, int lines, float gap) {
        return lines == 0 ? 0 : lines * paint.lineHeight(size) + (lines - 1) * gap;
    }

    /** Draws wrapped lines from {@code top}; returns their height. */
    static float lines(MenuPaint paint, float size, List<String> lines, float x, float top, float gap, int color,
                       boolean medium) {
        float y = top;
        for (String line : lines) {
            if (medium) {
                DockRows.labelMedium(paint, size, line, x, y, color);
            } else {
                DockRows.label(paint, size, line, x, y, color);
            }
            y += paint.lineHeight(size) + gap;
        }
        return linesHeight(paint, size, lines.size(), gap);
    }

    /** {@code value} cut with "..." to {@code room}. */
    static String fit(MenuPaint paint, float size, String value, float room, boolean medium) {
        return DockRows.fit(paint, size, value, room, medium);
    }

    /**
     * Style 6's names of keys: letters, digits and marks as they are, mouse buttons {@code M1} to
     * {@code M8}, the printable keys of the layout by their character, the rest by short names.
     */
    static String keyName(int code) {
        if (code >= GLFW.GLFW_MOUSE_BUTTON_1 && code <= GLFW.GLFW_MOUSE_BUTTON_LAST) {
            return "M" + (code + 1);
        }
        if (code >= GLFW.GLFW_KEY_A && code <= GLFW.GLFW_KEY_Z || code >= GLFW.GLFW_KEY_0 && code <= GLFW.GLFW_KEY_9) {
            return String.valueOf((char) code);
        }
        String mark = switch (code) {
            case GLFW.GLFW_KEY_APOSTROPHE -> "'";
            case GLFW.GLFW_KEY_COMMA -> ",";
            case GLFW.GLFW_KEY_MINUS -> "-";
            case GLFW.GLFW_KEY_PERIOD -> ".";
            case GLFW.GLFW_KEY_SLASH -> "/";
            case GLFW.GLFW_KEY_SEMICOLON -> ";";
            case GLFW.GLFW_KEY_EQUAL -> "=";
            case GLFW.GLFW_KEY_LEFT_BRACKET -> "[";
            case GLFW.GLFW_KEY_BACKSLASH -> "\\";
            case GLFW.GLFW_KEY_RIGHT_BRACKET -> "]";
            case GLFW.GLFW_KEY_GRAVE_ACCENT -> "`";
            case GLFW.GLFW_KEY_WORLD_1 -> "<";
            case GLFW.GLFW_KEY_WORLD_2 -> ">";
            default -> null;
        };
        if (mark != null) {
            return mark;
        }
        String printed = GLFW.glfwGetKeyName(code, 0);
        if (printed != null) {
            return printed.toUpperCase(Locale.ROOT);
        }
        return shortName(code);
    }

    /** The short names of keys that print nothing. */
    static String shortName(int code) {
        return switch (code) {
            case GLFW.GLFW_KEY_SPACE -> "SPACE";
            case GLFW.GLFW_KEY_ESCAPE -> "ESC";
            case GLFW.GLFW_KEY_ENTER -> "ENTER";
            case GLFW.GLFW_KEY_TAB -> "TAB";
            case GLFW.GLFW_KEY_BACKSPACE -> "BACK";
            case GLFW.GLFW_KEY_INSERT -> "INS";
            case GLFW.GLFW_KEY_DELETE -> "DEL";
            case GLFW.GLFW_KEY_RIGHT -> "RIGHT";
            case GLFW.GLFW_KEY_LEFT -> "LEFT";
            case GLFW.GLFW_KEY_DOWN -> "DOWN";
            case GLFW.GLFW_KEY_UP -> "UP";
            case GLFW.GLFW_KEY_PAGE_UP -> "PGUP";
            case GLFW.GLFW_KEY_PAGE_DOWN -> "PGDN";
            case GLFW.GLFW_KEY_HOME -> "HOME";
            case GLFW.GLFW_KEY_END -> "END";
            case GLFW.GLFW_KEY_CAPS_LOCK -> "CAPS";
            case GLFW.GLFW_KEY_LEFT_SHIFT -> "LSHIFT";
            case GLFW.GLFW_KEY_LEFT_CONTROL -> "LCTRL";
            case GLFW.GLFW_KEY_LEFT_ALT -> "LALT";
            case GLFW.GLFW_KEY_RIGHT_SHIFT -> "RSHIFT";
            case GLFW.GLFW_KEY_RIGHT_CONTROL -> "RCTRL";
            case GLFW.GLFW_KEY_RIGHT_ALT -> "RALT";
            default -> code >= GLFW.GLFW_KEY_F1 && code <= GLFW.GLFW_KEY_F12 ? "F" + (code - GLFW.GLFW_KEY_F1 + 1)
                : "KEY_" + code;
        };
    }
}

package dev.kuruma.hud.style2;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.DesignPreset;
import dev.kuruma.api.client.OverrideSlots.EffectLimits;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.client.Palette;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.ItemHighlightView;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.Fonts;
import dev.kuruma.render.GuiTexture;
import dev.kuruma.render.HsvColor;
import dev.kuruma.render.Style5HudPanel;
import dev.kuruma.render.SurfaceLook;
import dev.kuruma.render.hud.SlotHighlight;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;

/**
 * Colours and drawing calls shared by the renderers, as style 2 draws its HUD.
 *
 * <p>Three theme colours ease over about a fifth of a second when the palette changes, as the
 * reference eases them: the text colour, the main colour (the reference's bar and accent colour)
 * and the background colour. Every element sits on the reference's "client rect": a box of radius
 * 3 in a fixed colour per theme, over the blurred scene in the see-through themes. Text is Rubik
 * Medium, placed by its baseline and measured by its ink, as the reference's text renderer does.
 *
 * <p>Every renderer multiplies its colours by the element's appear opacity. Client thread only.
 */
final class Kit {

    /** The reference eases a theme change by 0.08 a frame at 60 frames a second. */
    private static final float CHANGE_MILLIS = 1000f / 60f / 0.08f;
    private static final String TEXTURES = "/assets/kuruma/textures/hud/style2/";
    /** The share of the accent's saturation the eighth style's glass keeps. */
    static final float GLASS_SATURATION = 0.62f;

    static final GuiTexture COORD = texture("coord");
    static final GuiTexture INVENTORY = texture("invent");
    static final GuiTexture KEYBOARD = texture("keyboard");
    static final GuiTexture POTION = texture("potion");
    private static final GuiTexture PLAYER = texture("player");
    private static final GuiTexture WORLD = texture("world");
    private static final GuiTexture UTILITIES = texture("utilities");
    private static final GuiTexture OTHER = texture("other");
    private static final GuiTexture INTERFACE = texture("interface");

    private final ClientTheme theme;
    private final Style2HudLayout layout;
    private final LocalizationService lang;
    private final Overrides overrides;
    private Palette current;
    private Palette previous;
    private SurfaceLook look;
    private FontFamily font = FontFamily.RUBIK_MEDIUM;
    private long changedAt;
    private long frame = Long.MIN_VALUE;
    private int text;
    private int main;
    private int background;
    private int clientRect;
    private boolean blurBehind;
    /** This frame's glass tint, from the accent ({@link #glassTint}). */
    private int glass = 0xFFFFFF;
    private boolean neon;

    Kit(Style2HudLayout layout, ClientTheme theme, LocalizationService lang, Overrides overrides) {
        this.layout = layout;
        this.theme = theme;
        this.lang = lang;
        this.overrides = overrides;
    }

    Style2HudLayout layout() {
        return layout;
    }

    /** The style's text for {@code key} ({@code hud.style2.<key>}). */
    String tr(String key) {
        return lang.get("hud.style2." + key);
    }

    /** Takes this frame's palette; cheap to call from every renderer. */
    void update() {
        long now = System.currentTimeMillis();
        if (now == frame) {
            return;
        }
        frame = now;
        DesignPreset design = theme.hudDesign();
        look = SurfaceLook.resolve(design, layout == Style2HudLayout.MODERN ? SurfaceLook.STYLE2 : null);
        font = look == null && layout == Style2HudLayout.LEGACY ? FontFamily.RUBIK_MEDIUM
            : look == SurfaceLook.STYLE1 ? FontFamily.INTER_BOLD : FontFamily.INTER_MEDIUM;
        Palette palette = look == null ? theme.palette() : look.paletteFor(theme);
        if (current == null) {
            current = palette;
            previous = palette;
            changedAt = now - (long) CHANGE_MILLIS;
        } else if (!palette.equals(current)) {
            previous = current;
            current = palette;
            changedAt = now;
        }
        float t = Math.min(1, (now - changedAt) / CHANGE_MILLIS);
        text = mix(previous.text(), current.text(), t);
        main = mix(previous.guiRect() | 0xFF000000, current.guiRect() | 0xFF000000, t);
        background = mix(previous.mainGui(), current.mainGui(), t);
        glass = glassTint(accent());
        if (look != null || layout == Style2HudLayout.CLASSIC) {
            neon = false;
            int fill = look == null ? current.rect() | 0xFF000000 : current.rect();
            rect(fill, look == SurfaceLook.STYLE2);
            return;
        }
        String chosen = theme.chosen();
        neon = "neon".equals(chosen);
        // The reference's client rect has its own colour per theme, switched at once.
        switch (chosen == null ? "" : chosen) {
            case "white" -> rect(0xCCFFFFFF, false);
            case "black" -> rect(0xCC000000, false);
            case "transparent_white" -> rect(0x99FFFFFF, true);
            case "transparent_black" -> rect(0x99000000, true);
            case "pink" -> rect(0xB3FFCCE2, true);
            case "purple" -> rect(0xB3B2A4FF, true);
            case "neon" -> rect(0xCC1A0033, true);
            // Themes the reference does not have take its white or black, by how dark they are.
            default -> rect(current.dark() ? 0xCC000000 : 0xCCFFFFFF, false);
        }
    }

    private void rect(int color, boolean blur) {
        clientRect = color;
        blurBehind = blur;
    }

    /**
     * Whether elements go without their backing, as the reference draws them when its Optimization
     * turns the HUD blur off: the client rect and the inventory's box are left out, in every theme.
     */
    boolean noBacking() {
        return EffectLimits.of(overrides).skipHudBlur();
    }

    /** The client's theme, for colours the reference took from it (particles). */
    ClientTheme theme() {
        return theme;
    }

    int accent() {
        return look == null ? theme.accent() : look.accent(theme);
    }

    /**
     * An icon's colour under the HUD's icon choice: {@code plain} as the reference draws it, or the
     * accent - still or pulsing - when icons are to be coloured (ADR-0026).
     */
    int iconTint(dev.kuruma.api.hud.HudIconStyle icons, int plain, float opacity, long nowMillis) {
        if (icons == null || !icons.colored()) {
            return plain;
        }
        int accent = accent();
        int color = icons.gradient() ? dev.kuruma.api.anim.ColorCycles.accentFade(accent, 8, nowMillis) : accent;
        return plain & 0xFF000000 | color & 0xFFFFFF;
    }

    /**
     * The reference's panel header - title, icon at the right, a thin line under them - as the
     * element's header choice draws it: none at all, or over a darker band. Returns the header's
     * height; {@code icon} may be {@code null}.
     */
    float header(net.minecraft.client.gui.GuiGraphics graphics, float x, float y, float width, float height, String title,
                 GuiTexture icon, int iconPlain, boolean show, boolean darken, dev.kuruma.api.hud.HudIconStyle icons,
                 float opacity) {
        if (!show) {
            return 0;
        }
        if (darken) {
            darkBand(graphics, x, y, width, height + 1, opacity);
        }
        float baseline = layout == Style2HudLayout.LEGACY ? 15.8f : height * 0.5f + 2.3f;
        text(graphics, 6, title, x + 8, y + baseline, text(215, opacity));
        if (icon != null && (icons == null || icons.visible())) {
            float iconY = layout == Style2HudLayout.LEGACY ? y + 7 : y + (height - 10) * 0.5f;
            image(graphics, icon, x + width - 8 - 10, iconY, 10, 10, iconTint(icons, iconPlain, opacity,
                System.currentTimeMillis()));
        }
        round(graphics, x + 8, y + height, width - 16, 0.9f, 0.4f, text(78, opacity));
        return height;
    }

    /** The darker band a header sits on when headers are darkened: black at 18%, the style's corner. */
    void darkBand(net.minecraft.client.gui.GuiGraphics graphics, float x, float y, float width, float height, float opacity) {
        Draw.insetRect(graphics, x, y, width, height, 3, 1, with(0x000000, 46, opacity));
    }

    /** Whether the reference's neon theme is chosen; some elements draw it their own way. */
    boolean neon() {
        return neon;
    }

    /** The text colour with alpha {@code alpha} (0-255) and faded by {@code opacity}. */
    int text(int alpha, float opacity) {
        return with(text, alpha, opacity);
    }

    /** The main colour with alpha {@code alpha} (0-255) and faded by {@code opacity}. */
    int main(int alpha, float opacity) {
        return with(main, alpha, opacity);
    }

    /** The background colour with alpha {@code alpha} (0-255) and faded by {@code opacity}. */
    int background(int alpha, float opacity) {
        return with(background, alpha, opacity);
    }

    /** The background colour at its own alpha, faded by {@code opacity}. */
    int background(float opacity) {
        return fade(background, opacity);
    }

    /** {@code color} with alpha {@code alpha}, as the reference's replAlpha, faded by {@code opacity}. */
    static int with(int color, int alpha, float opacity) {
        return Math.round(Math.max(0, Math.min(255, alpha)) * opacity) << 24 | color & 0xFFFFFF;
    }

    /** {@code color} with its alpha multiplied by {@code opacity}. */
    static int fade(int color, float opacity) {
        return Math.round((color >>> 24) * opacity) << 24 | color & 0xFFFFFF;
    }

    static int mix(int from, int to, float t) {
        int a = channel(from >>> 24, to >>> 24, t);
        int r = channel(from >> 16 & 0xFF, to >> 16 & 0xFF, t);
        int g = channel(from >> 8 & 0xFF, to >> 8 & 0xFF, t);
        int b = channel(from & 0xFF, to & 0xFF, t);
        return a << 24 | r << 16 | g << 8 | b;
    }

    private static int channel(int from, int to, float t) {
        return Math.round(from + (to - from) * t);
    }

    // --- drawing ---------------------------------------------------------------------------------

    /** The reference's client rect: the backing of every element. */
    void clientRect(GuiGraphics graphics, float x, float y, float width, float height, float opacity) {
        clientRect(graphics, null, x, y, width, height, opacity);
    }

    /**
     * The client rect of an element whose glass tint the player can switch off ({@code panel}; null
     * for an element whose glass is always tinted). Only the eighth style's own glass is tinted.
     */
    void clientRect(GuiGraphics graphics, ClientTheme.TintedPanel panel, float x, float y, float width, float height,
                    float opacity) {
        if (width <= 0 || height <= 0 || opacity <= 0.01f || noBacking()) {
            return;
        }
        float radius = cornerRadius(layout, theme.cornerLevel());
        if (blurBehind) {
            boolean tinted = layout == Style2HudLayout.MODERN && look == SurfaceLook.STYLE2
                && (panel == null || theme.tintsPanel(panel));
            Draw.blurred(graphics, x, y, width, height, radius, opacity, tinted ? glass : 0xFFFFFF);
        }
        int fill = fade(clientRect, opacity);
        if (look == null) {
            Draw.insetRect(graphics, x, y, width, height, radius, 1, fill);
            if (layout == Style2HudLayout.CLASSIC) {
                border(graphics, x, y, width, height, radius, 0.6f, fade(current.outline(), opacity));
            }
        } else if (look == SurfaceLook.STYLE5) {
            float shaped = Style5HudPanel.radius(theme.style5HudShape(), width, height);
            Style5HudPanel.panel(graphics, theme.style5HudVariant(), x, y, width, height, shaped, shaped, shaped, shaped,
                clientRect, look.accent(theme), opacity);
        } else {
            int edge = layout == Style2HudLayout.MODERN && look == SurfaceLook.STYLE2
                ? with(accent(), 112, opacity) : fade(current.outline(), opacity);
            look.panel(graphics, x, y, width, height, radius, fill, edge);
        }
    }

    /**
     * The radius of a layout's client rect: style 2's own 3, and for the eighth style's layouts
     * their radius at the default corner level (5 and 2) in proportion to {@code cornerLevel}.
     */
    static float cornerRadius(Style2HudLayout layout, int cornerLevel) {
        float scale = cornerLevel / (float) ClientTheme.CORNER_LEVEL_DEFAULT;
        return switch (layout) {
            case MODERN -> 5 * scale;
            case CLASSIC -> 2 * scale;
            case LEGACY -> 3;
        };
    }

    /** The eighth style's glass tint of an accent ({@code 0xRRGGBB}): its hue at 62 % of its saturation, full value. */
    static int glassTint(int accent) {
        return HsvColor.glassTint(accent & 0xFFFFFF, GLASS_SATURATION);
    }

    /** A filled box, as the reference's rounded rectangle. */
    static void round(GuiGraphics graphics, float x, float y, float width, float height, float radius, int color) {
        Draw.insetRect(graphics, x, y, width, height, radius, 1, color);
    }

    /** An outline, as the reference's border. */
    static void border(GuiGraphics graphics, float x, float y, float width, float height, float radius,
                       float thickness, int color) {
        Draw.insetBorder(graphics, x, y, width, height, radius, thickness, color);
    }

    static void image(GuiGraphics graphics, GuiTexture texture, float x, float y, float width, float height, int color) {
        Draw.sprite(graphics, texture, x, y, width, height, color);
    }

    /** Text standing on {@code y}, in the selected design font. */
    void text(GuiGraphics graphics, int size, CharSequence value, float x, float y, int color) {
        if (look == null) {
            Draw.baselineText(graphics, font, size, value, x, y, color);
        } else {
            look.baselineText(graphics, font, size, value, x, y, color);
        }
    }

    /** The ink width of {@code value}, as the reference measures text. */
    float width(int size, CharSequence value) {
        return look == null ? Fonts.inkWidth(font, size, value) : look.width(font, size, value);
    }

    /** {@code value} cut with "..." to fit {@code maxWidth}, as the reference's trimToWidth. */
    String trim(String value, float maxWidth, int size) {
        return trim(value, maxWidth, text -> width(size, text));
    }

    /** {@link #trim(String, float, int)} with the width of a text given by {@code width}. */
    static String trim(String value, float maxWidth, java.util.function.ToDoubleFunction<String> width) {
        if (value == null) {
            return "";
        }
        if (width.applyAsDouble(value) <= maxWidth) {
            return value;
        }
        String result = value;
        while (!result.isEmpty() && width.applyAsDouble(result + "...") > maxWidth) {
            result = result.substring(0, result.length() - 1);
        }
        return result + "...";
    }

    /**
     * The reference's ring of dots: round dots 0.92 of the ring's width across, along its middle line,
     * from the top clockwise to {@code end} of the way round, at least six and 72 for a full turn.
     */
    static void dotArc(GuiGraphics graphics, float cx, float cy, float outer, float inner, float end, int color) {
        int steps = Math.max(6, (int) (72 * end));
        float dot = (outer - inner) * 0.92f;
        float middle = (outer + inner) / 2;
        for (int i = 0; i <= steps; i++) {
            double angle = -Math.PI / 2 + end * (i / (float) steps) * Math.PI * 2;
            float dotX = cx + (float) Math.cos(angle) * middle - dot / 2;
            float dotY = cy + (float) Math.sin(angle) * middle - dot / 2;
            round(graphics, dotX, dotY, dot, dot, dot / 2, color);
        }
    }

    /** An item drawn at {@code scale} with its top left corner at the given point. */
    static void item(GuiGraphics graphics, ItemStack stack, float x, float y, float scale) {
        if (stack == null || stack.isEmpty()) {
            return;
        }
        graphics.pose().pushMatrix();
        graphics.pose().translate(x, y);
        graphics.pose().scale(scale, scale);
        graphics.renderItem(stack, 0, 0);
        graphics.pose().popMatrix();
    }

    /**
     * An item at whole units with its count and durability, as the reference's drawItem and overlay,
     * and the item highlights in their layers: the tint under the item, the hot bar's pulse over it
     * when {@code pulse}, then the count, durability and cooldown.
     */
    static void highlightedItem(GuiGraphics graphics, ItemHighlightView highlights, ItemStack stack, int x, int y,
                                boolean pulse, float opacity, long millis) {
        if (stack == null || stack.isEmpty()) {
            return;
        }
        SlotHighlight.under(graphics, highlights, stack, x, y, opacity, millis);
        graphics.renderItem(stack, x, y);
        if (pulse) {
            SlotHighlight.over(graphics, highlights, stack, x, y, millis);
        }
        graphics.renderItemDecorations(net.minecraft.client.Minecraft.getInstance().font, stack, x, y);
    }

    /**
     * The reference's icon of a category. Its categories were player, world, utilities, interface
     * and other; ours map onto them as the menu style maps them.
     */
    static GuiTexture icon(FeatureCategory category) {
        if (category == null) {
            return OTHER;
        }
        return switch (category) {
            case VISUALS -> PLAYER;
            case WORLD, PARTICLES -> WORLD;
            case CLIENT -> UTILITIES;
            case HUD -> INTERFACE;
            case OTHER, MCTIERS -> OTHER;
        };
    }

    /** Time-based easing of a value the reference moved by {@code perFrame} of the gap each frame at 60 fps. */
    static float lerp(float from, float to, float perFrame, float frames) {
        float keep = (float) Math.pow(1 - Math.min(1, perFrame), frames);
        return to + (from - to) * keep;
    }

    /** The reference's linear approach by {@code perFrame} a frame at 60 fps. */
    static float approach(float value, float target, float perFrame, float frames) {
        float step = perFrame * frames;
        return value < target ? Math.min(value + step, target) : Math.max(value - step, target);
    }

    private static GuiTexture texture(String name) {
        return GuiTexture.classpath(TEXTURES + name + ".png");
    }

    /** Frames at 60 fps since the last call with the same clock, at most a second. */
    static final class Clock {
        private long last;

        float frames() {
            long now = System.nanoTime();
            float frames = last == 0 ? 1 : Math.min(60, (now - last) / (1_000_000_000f / 60f));
            last = now;
            return frames;
        }
    }
}

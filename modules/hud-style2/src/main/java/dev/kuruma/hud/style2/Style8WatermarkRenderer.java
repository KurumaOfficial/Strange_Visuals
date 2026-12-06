package dev.kuruma.hud.style2;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.WatermarkView;
import dev.kuruma.api.hud.WatermarkView.Part;
import dev.kuruma.render.BrandMark;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.Fonts;
import net.minecraft.client.gui.GuiGraphics;

/**
 * Style 8's watermark, as its reference's (ADR-0488): one glass bar 17 high - the client's mark in a soft light, the
 * player's name in a light accent, then the frame rate as a number and a quiet "fps", the ping and the server, each
 * after a thin rule. The parts follow the watermark's own choices; the name is the player's when the user part is
 * chosen, else the client's. The bar's width eases to its content, as the name's does in the reference.
 */
final class Style8WatermarkRenderer implements HudRenderer<WatermarkView> {

    private static final float HEIGHT = 17;
    private static final float PADDING = 7;
    private static final float LOGO = 10;
    private static final float NAME = 8.4f;
    private static final float QUIET = 5.8f;
    private static final float GAP = 8;
    private static final FontFamily BOLD = FontFamily.SF_PRO_MEDIUM;
    private static final FontFamily REGULAR = FontFamily.SF_PRO_REGULAR;
    private static final Part[] QUIET_PARTS = {Part.PING, Part.SERVER_IP, Part.ROLE, Part.MEMORY, Part.CPU, Part.TIME};

    private final Kit kit;
    private final Kit.Clock clock = new Kit.Clock();
    private final StringBuilder digits = new StringBuilder(8);
    private float width = Float.NaN;

    Style8WatermarkRenderer(Kit kit) {
        this.kit = kit;
    }

    private CharSequence name(WatermarkView view) {
        if (view.shows(Part.USER)) {
            return view.text(Part.USER);
        }
        return view.shows(Part.CLIENT_NAME) ? view.text(Part.CLIENT_NAME) : "";
    }

    /** The frame rate's digits, without the unit the shared text carries. */
    private CharSequence fps(WatermarkView view) {
        digits.setLength(0);
        CharSequence text = view.text(Part.FPS);
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (Character.isDigit(c)) {
                digits.append(c);
            }
        }
        return digits;
    }

    private float content(WatermarkView view) {
        float total = PADDING;
        boolean any = false;
        if (view.shows(Part.ICON)) {
            total += LOGO;
            any = true;
        }
        CharSequence name = name(view);
        if (!name.isEmpty()) {
            total += (any ? GAP : 0) + Fonts.width(BOLD, NAME, name);
            any = true;
        }
        if (view.shows(Part.FPS)) {
            total += (any ? GAP : 0) + Fonts.width(BOLD, QUIET, "999") + 1.5f + Fonts.width(REGULAR, QUIET, "fps");
            any = true;
        }
        for (Part part : QUIET_PARTS) {
            if (view.shows(part)) {
                total += (any ? GAP : 0) + Fonts.width(REGULAR, QUIET, view.text(part));
                any = true;
            }
        }
        return total + PADDING;
    }

    @Override
    public void measure(WatermarkView view, HudBox box) {
        float target = content(view);
        width = Float.isNaN(width) ? target : Kit.lerp(width, target, 0.35f, clock.frames());
        box.size(width, HEIGHT);
    }

    @Override
    public void draw(GuiGraphics graphics, WatermarkView view, HudBox box) {
        kit.update();
        float opacity = box.opacity();
        float x = box.x();
        float y = box.y();
        float mid = y + HEIGHT / 2;
        if (view.background()) {
            kit.clientRect(graphics, ClientTheme.TintedPanel.WATERMARK, x, y, box.width(), HEIGHT, opacity);
        }
        float cursor = x + PADDING;
        boolean any = false;
        int accent = colourful(kit.accent());
        if (view.shows(Part.ICON)) {
            Draw.radialGlow(graphics, cursor + LOGO / 2, mid, LOGO * 1.2f, Kit.with(accent, 75, opacity));
            Draw.sprite(graphics, BrandMark.GUI, cursor, mid - LOGO / 2, LOGO, LOGO, Kit.with(0xFFFFFFFF, 255, opacity));
            cursor += LOGO;
            any = true;
        }
        CharSequence name = name(view);
        if (!name.isEmpty()) {
            cursor += any ? GAP : 0;
            text(graphics, BOLD, NAME, name, cursor, mid, Kit.with(lighten(accent), 255, opacity));
            cursor += Fonts.width(BOLD, NAME, name);
            any = true;
        }
        if (view.shows(Part.FPS)) {
            cursor += any ? GAP : 0;
            if (any) {
                rule(graphics, cursor - GAP / 2, mid, opacity);
            }
            CharSequence fps = fps(view);
            float slot = Fonts.width(BOLD, QUIET, "999");
            text(graphics, BOLD, QUIET, fps, cursor + slot - Fonts.width(BOLD, QUIET, fps), mid, Kit.with(0xFFFFFFFF, 205, opacity));
            cursor += slot + 1.5f;
            text(graphics, REGULAR, QUIET, "fps", cursor, mid, Kit.with(0xFFFFFFFF, 90, opacity));
            cursor += Fonts.width(REGULAR, QUIET, "fps");
            any = true;
        }
        for (Part part : QUIET_PARTS) {
            if (!view.shows(part)) {
                continue;
            }
            cursor += any ? GAP : 0;
            if (any) {
                rule(graphics, cursor - GAP / 2, mid, opacity);
            }
            CharSequence value = view.text(part);
            text(graphics, REGULAR, QUIET, value, cursor, mid, Kit.with(0xFFFFFFFF, 150, opacity));
            cursor += Fonts.width(REGULAR, QUIET, value);
            any = true;
        }
    }

    private static void rule(GuiGraphics graphics, float x, float mid, float opacity) {
        Draw.rect(graphics, x, mid - 4, 0.6f, 8, Kit.with(0xFFFFFFFF, 30, opacity));
    }

    private static void text(GuiGraphics graphics, FontFamily family, float size, CharSequence value, float x, float mid, int color) {
        Draw.text(graphics, family, size, value, x, mid + 0.35f * size - Fonts.ascent(family, size), color);
    }

    /** The theme's accent when it has colour, else the reference's pale blue {@code #AFC6FF}. */
    static int colourful(int accent) {
        int r = (accent >> 16) & 0xFF;
        int g = (accent >> 8) & 0xFF;
        int b = accent & 0xFF;
        int spread = Math.max(r, Math.max(g, b)) - Math.min(r, Math.min(g, b));
        return spread < 24 ? 0xFFAFC6FF : accent | 0xFF000000;
    }

    /** The accent lifted a little towards white, as the reference writes the name. */
    private static int lighten(int accent) {
        int r = (accent >> 16) & 0xFF;
        int g = (accent >> 8) & 0xFF;
        int b = accent & 0xFF;
        r += Math.round((255 - r) * 0.18f);
        g += Math.round((255 - g) * 0.18f);
        b += Math.round((255 - b) * 0.18f);
        return 0xFF000000 | r << 16 | g << 8 | b;
    }
}

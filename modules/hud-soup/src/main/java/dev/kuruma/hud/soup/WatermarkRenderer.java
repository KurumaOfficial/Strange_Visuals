package dev.kuruma.hud.soup;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.WatermarkView;
import dev.kuruma.api.hud.WatermarkView.Part;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.Fonts;
import dev.kuruma.render.GuiTexture;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The reference's watermark in its Mono layout: one frosted panel, the parts separated by thin
 * lines, each system part with its icon in the accent colour.
 *
 * <p>All sizes are the reference's: 16-unit line, 5-unit padding, 10-unit part spacing, 8-unit
 * icons offset by (-1, 4) with a 2-unit gap, Inter Regular at its size 15. The panel is sized by
 * each part's widest text, so it does not jitter while numbers change. Parts are drawn in a single
 * line; the reference wraps past 300 units, which the parts drawn here do not reach.
 *
 * <p>Not drawn yet (BACKLOG B-HUD-1): the client icon and role parts and the Split layout. Asking for
 * the Split layout is reported once and the Mono layout is drawn; the icon and role parts are left
 * out of the panel.
 */
final class WatermarkRenderer implements HudRenderer<WatermarkView> {

    private static final float LINE_HEIGHT = 16;
    private static final float PADDING = 5;
    private static final float SPACING = 10;
    private static final float ICON_SIZE = 8;
    private static final float ICON_GAP = 2;
    private static final float FONT_SIZE = 7.5f;
    /** The reference draws its glyph cells three units above the requested y. */
    private static final float TEXT_RISE = 3;
    private static final float TEXT_Y = 6.5f;
    /** Parts the Mono layout draws, in order. */
    private static final Part[] PARTS = {Part.CLIENT_NAME, Part.USER, Part.FPS, Part.SERVER_IP, Part.PING, Part.MEMORY, Part.CPU};

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/hud-soup");

    private final ClientTheme theme;
    private boolean splitReported;
    private final GuiTexture[] icons = new GuiTexture[Part.values().length];

    WatermarkRenderer(ClientTheme theme) {
        this.theme = theme;
        icons[Part.USER.ordinal()] = icon("user");
        icons[Part.FPS.ordinal()] = icon("frame");
        icons[Part.SERVER_IP.ordinal()] = icon("server");
        icons[Part.PING.ordinal()] = icon("ping");
        icons[Part.MEMORY.ordinal()] = icon("ram");
        icons[Part.CPU.ordinal()] = icon("cpu");
    }

    private static GuiTexture icon(String name) {
        return GuiTexture.classpath("/assets/kuruma/textures/hud/" + name + ".png");
    }

    @Override
    public void measure(WatermarkView view, HudBox box) {
        float content = contentWidth(view);
        box.size(content > 0 ? content + PADDING * 2 : 0, LINE_HEIGHT);
    }

    @Override
    public void draw(GuiGraphics graphics, WatermarkView view, HudBox box) {
        if (box.width() <= 0) {
            return;
        }
        SoupPalette.use(theme.palette());
        if (view.layout() == WatermarkView.Layout.SPLIT && !splitReported) {
            splitReported = true;
            LOGGER.warn("The Split watermark layout is not drawn by the Soup style yet; Mono is used");
        }
        float opacity = box.opacity();
        float x = box.x();
        float y = box.y();
        if (view.background()) {
            float pixel = (float) (1.0 / Minecraft.getInstance().getWindow().getGuiScale());
            Draw.frosted(graphics, x, y, box.width(), LINE_HEIGHT, 3, Argb.fade(SoupPalette.rect(0.7f), opacity));
            Draw.outline(graphics, x, y, box.width(), LINE_HEIGHT, 3, 2 * pixel,
                Argb.fade(SoupPalette.outline(1, 1), opacity));
        }
        int textColor = Argb.fade(SoupPalette.text(1), opacity);
        int accent = Argb.fade(theme.accent(), opacity);
        int separator = Argb.fade(separatorColor(view), opacity);
        float cursor = x + PADDING;
        boolean first = true;
        for (Part part : PARTS) {
            if (!view.shows(part)) {
                continue;
            }
            if (!first) {
                Draw.rect(graphics, cursor + SPACING / 2 - SPACING, y + 4, 0.5f, LINE_HEIGHT - 8, separator);
            }
            first = false;
            float iconOffset = 0;
            GuiTexture icon = icons[part.ordinal()];
            if (icon != null) {
                Draw.sprite(graphics, icon, cursor - 1, y + 4, ICON_SIZE, ICON_SIZE, accent);
                iconOffset = ICON_SIZE + ICON_GAP;
            }
            Draw.text(graphics, FontFamily.INTER, FONT_SIZE, view.text(part), cursor + iconOffset,
                y + TEXT_Y - TEXT_RISE, part == Part.CLIENT_NAME ? accent : textColor);
            cursor += partWidth(view, part) + SPACING;
        }
    }

    private float contentWidth(WatermarkView view) {
        float width = 0;
        int count = 0;
        for (Part part : PARTS) {
            if (view.shows(part)) {
                width += partWidth(view, part);
                count++;
            }
        }
        return count == 0 ? 0 : width + SPACING * (count - 1);
    }

    /** The reference's {@code getWidth} of each part. */
    private float partWidth(WatermarkView view, Part part) {
        float iconOffset = icons[part.ordinal()] != null ? ICON_SIZE + ICON_GAP : 0;
        float text = Fonts.width(FontFamily.INTER, FONT_SIZE, view.widestText(part));
        return part == Part.FPS ? iconOffset + text - 1 : iconOffset + text;
    }

    /** The reference: outline colour at 75 % and half brightness, or the accent when coloured. */
    private int separatorColor(WatermarkView view) {
        return view.coloredSeparators() ? theme.accent() : SoupPalette.outline(0.75f, 0.5f);
    }
}

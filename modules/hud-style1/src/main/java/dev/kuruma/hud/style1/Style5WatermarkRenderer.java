package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.WatermarkView;
import dev.kuruma.api.hud.WatermarkView.Part;
import dev.kuruma.render.Argb;
import dev.kuruma.render.BrandMark;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.Fonts;
import dev.kuruma.render.GuiTexture;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

/** A centered status strip with a vertically editable anchor and bounded rows. */
final class Style5WatermarkRenderer implements HudRenderer<WatermarkView> {

    private static final Part[] PARTS = Part.values();
    private static final float HEIGHT = 19;
    private static final float ROW_GAP = 4;
    private static final float PADDING = 6;
    private static final float TEXT_SIZE = 8;
    private static final float ICON = 9;
    private static final float ICON_SPACE = 12;

    private final ClientTheme theme;
    private final GuiTexture[] icons = WatermarkRenderer.partIcons();
    private final Part[] shown = new Part[PARTS.length];
    private final float[] widths = new float[PARTS.length];
    private final float[] fontSizes = new float[PARTS.length];
    private final int[] ends = new int[PARTS.length];
    private final float[] lineWidths = new float[PARTS.length];
    private int rows;

    Style5WatermarkRenderer(ClientTheme theme) {
        this.theme = theme;
    }

    @Override
    public void measure(WatermarkView view, HudBox box) {
        float screen = Minecraft.getInstance().getWindow().getGuiScaledWidth();
        float limit = Math.min(294, Math.max(25, screen - 16));
        float gap = view.layout() == WatermarkView.Layout.SPLIT ? ROW_GAP : 0;
        int count = 0;
        int row = 0;
        float width = 0;
        float widest = 0;
        for (Part part : PARTS) {
            if (!view.shows(part)) {
                continue;
            }
            float advance;
            float size = TEXT_SIZE;
            if (part == Part.ICON) {
                advance = HEIGHT + 3;
            } else {
                float padding = 2 * PADDING + iconSpace(view, part);
                float textWidth = Style1Palette.look().width(font(part), size, view.widestText(part));
                size = Fonts.fitSize(size, textWidth, limit - padding);
                advance = Math.min(limit, textWidth + padding);
            }
            if (width > 0 && width + gap + advance > limit) {
                lineWidths[row] = width;
                ends[row++] = count;
                widest = Math.max(widest, width);
                width = 0;
            }
            shown[count] = part;
            widths[count] = advance;
            fontSizes[count++] = size;
            width += (width == 0 ? 0 : gap) + advance;
        }
        rows = count == 0 ? 0 : row + 1;
        lineWidths[row] = width;
        ends[row] = count;
        widest = Math.max(widest, width);
        box.size(widest, rows == 0 ? 0 : rows * HEIGHT + (rows - 1) * ROW_GAP);
        box.pinX((screen - widest) * 0.5f);
    }

    @Override
    public void draw(GuiGraphics graphics, WatermarkView view, HudBox box) {
        Style1Palette.use(theme);
        float opacity = box.opacity();
        long now = System.currentTimeMillis();
        boolean split = view.layout() == WatermarkView.Layout.SPLIT;
        int index = 0;
        for (int row = 0; row < rows; row++) {
            float y = box.y() + row * (HEIGHT + ROW_GAP);
            float x = box.x() + (box.width() - lineWidths[row]) * 0.5f;
            if (!split && view.background()) {
                panel(graphics, x, y, lineWidths[row], opacity);
            }
            int start = index;
            while (index < ends[row]) {
                Part part = shown[index];
                float width = widths[index];
                if (split && view.background()) {
                    panel(graphics, x, y, width, opacity);
                } else if (!split && index > start) {
                    int edge = view.coloredSeparators() ? Style1Palette.accent(theme, index * 17) : Style1Palette.outline(1, 1);
                    if (view.coloredSeparators() && view.separatorGradient()) {
                        edge = HudKit.fade(edge, now, index * 15);
                    }
                    Draw.rect(graphics, x, y + 5, 0.65f, HEIGHT - 10, Argb.fade(edge, opacity));
                }
                if (part == Part.ICON) {
                    Draw.sprite(graphics, BrandMark.GUI, x + 5, y + 3.5f, 12, 12,
                        Argb.fade(Style1Palette.accent(theme, 0), opacity));
                } else {
                    float textX = x + PADDING;
                    if (iconSpace(view, part) > 0) {
                        Draw.sprite(graphics, icons[part.ordinal()], textX, y + 5, ICON, ICON,
                            Argb.fade(HudKit.iconColor(view.icons(), theme, now), opacity));
                        textX += ICON_SPACE;
                    }
                    int color = part == Part.CLIENT_NAME ? Style1Palette.text(1) : Style1Palette.text(0.87f);
                    float size = fontSizes[index];
                    Style1Palette.look().text(graphics, font(part), size, view.text(part), textX,
                        y + (HEIGHT - size) * 0.5f, Argb.fade(color, opacity));
                }
                x += width + (split ? ROW_GAP : 0);
                index++;
            }
        }
    }

    private static FontFamily font(Part part) {
        return part == Part.CLIENT_NAME ? FontFamily.INTER_BOLD : FontFamily.INTER;
    }

    private float iconSpace(WatermarkView view, Part part) {
        return icons[part.ordinal()] != null && view.icons().visible() ? ICON_SPACE : 0;
    }

    private static void panel(GuiGraphics graphics, float x, float y, float width, float opacity) {
        HudKit.panel(graphics, x, y, width, HEIGHT, 8, 8, 8, 8, Style1Palette.rect(0.91f), opacity);
    }
}

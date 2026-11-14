package dev.kuruma.themes.gui;

import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.render.KurumaRender;
import dev.kuruma.render.text.KurumaFonts;
import net.minecraft.client.gui.GuiGraphics;

import java.util.ArrayList;
import java.util.List;

/**
 * Soup-compatible module/setting description tooltip.
 *
 * <p>The box is centred over the menu, or below it when there is not enough room. Text wraps at
 * {@value #MAX_TEXT_WIDTH} GUI pixels; the description is only rebuilt when the hovered target
 * changes, so ordinary frames pay for one string comparison and no layout work.</p>
 */
final class DescriptionTooltip {
    private static final int MAX_TEXT_WIDTH = 300;
    private static final int FONT_SIZE = 14;
    private static final int LINE_HEIGHT = 11;
    private static final int PADDING = 5;
    private static final int SCREEN_MARGIN = 10;
    private static final int MENU_BOTTOM_OFFSET = 5;

    private String text = "";
    private List<String> lines = List.of();
    private float textWidth;

    /**
     * Updates the visible description.
     *
     * @param description localized description, or an empty string
     */
    void update(String description) {
        String value = description == null ? "" : description;
        if (value.equals(text)) {
            return;
        }
        text = value;
        if (value.isEmpty()) {
            lines = List.of();
            textWidth = 0.0f;
            return;
        }
        lines = wrap();
        float widest = 0.0f;
        for (int index = 0; index < lines.size(); index++) {
            widest = Math.max(widest, KurumaFonts.width(lines.get(index), FONT_SIZE));
        }
        textWidth = widest;
    }

    /**
     * Renders the tooltip when a description is present.
     *
     * @param graphics    target graphics
     * @param palette     theme palette
     * @param screenWidth scaled screen width
     * @param screenHeight scaled screen height
     * @param menuX       menu left edge
     * @param menuY       menu top edge
     * @param menuWidth   menu width
     */
    void render(
        GuiGraphics graphics,
        ThemePalette palette,
        int screenWidth,
        int screenHeight,
        int menuX,
        int menuY,
        int menuWidth
    ) {
        if (text.isEmpty()) {
            return;
        }
        int boxWidth = Math.min(screenWidth - SCREEN_MARGIN * 2, Math.round(textWidth) + PADDING * 2);
        int boxHeight = lines.size() * LINE_HEIGHT + PADDING * 2 - 2;
        int boxX = Math.round(menuX + menuWidth / 2.0f - boxWidth / 2.0f);
        int aboveY = menuY - boxHeight - SCREEN_MARGIN;
        int boxY = aboveY >= SCREEN_MARGIN
            ? aboveY
            : menuY + Theme1Screen.MENU_HEIGHT + MENU_BOTTOM_OFFSET;
        boxX = Math.max(SCREEN_MARGIN, Math.min(boxX, screenWidth - boxWidth - SCREEN_MARGIN));
        boxY = Math.max(SCREEN_MARGIN, Math.min(boxY, screenHeight - boxHeight - SCREEN_MARGIN));

        GuiPaint.outlinedRoundedRect(
            graphics,
            boxX,
            boxY,
            boxWidth,
            boxHeight,
            4,
            GuiPaint.SOFTNESS,
            GuiPaint.opaqueMix(palette.mainGuiColor(), palette.guiRectColor(), 0.5f),
            palette.outlineColor()
        );
        int textX = boxX + PADDING;
        int textY = boxY + PADDING - 1;
        for (int index = 0; index < lines.size(); index++) {
            GuiPaint.text(graphics, lines.get(index), textX, textY, palette.textColor(), FONT_SIZE);
            textY += LINE_HEIGHT;
        }
    }

    private List<String> wrap() {
        List<String> lines = new ArrayList<>();
        String[] words = text.split(" ");
        StringBuilder line = new StringBuilder();
        for (int index = 0; index < words.length; index++) {
            String word = words[index];
            if (word.isEmpty()) {
                continue;
            }
            String candidate = line.isEmpty() ? word : line + " " + word;
            if (KurumaFonts.width(candidate, FONT_SIZE) <= MAX_TEXT_WIDTH) {
                line.setLength(0);
                line.append(candidate);
                continue;
            }
            if (!line.isEmpty()) {
                lines.add(line.toString());
                line.setLength(0);
            }
            while (KurumaFonts.width(word, FONT_SIZE) > MAX_TEXT_WIDTH) {
                int split = splitIndex(word);
                lines.add(word.substring(0, split));
                word = word.substring(split);
            }
            line.append(word);
        }
        if (!line.isEmpty()) {
            lines.add(line.toString());
        }
        return lines;
    }

    private int splitIndex(String word) {
        for (int index = 1; index < word.length(); index++) {
            if (KurumaFonts.width(word.substring(0, index + 1), FONT_SIZE) > MAX_TEXT_WIDTH) {
                return index;
            }
        }
        return word.length();
    }
}

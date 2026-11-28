package dev.kuruma.render.menu;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.gui.GuiThemeContext;
import dev.kuruma.api.gui.MenuStateCarrier;
import dev.kuruma.api.setting.SelectOption;
import java.util.List;

/**
 * The themes page of the shared menus: the GUI layouts, the HUD layouts, then the palettes, a card
 * 211 by 22 each, 26 apart. Choosing a GUI layout reopens the menu with the state it carries.
 */
public final class ThemesPage {

    public static final int CARD_WIDTH = 211;
    private static final int STEP = 26;
    private static final int CARD_HEIGHT = 22;

    private final MenuWidgetHost host;
    private final GuiThemeContext context;
    private final MenuStateCarrier carrier;
    private final List<SelectOption> guiStyles;
    private final List<SelectOption> hudStyles;

    public ThemesPage(MenuWidgetHost host, GuiThemeContext context, MenuStateCarrier carrier) {
        this.host = host;
        this.context = context;
        this.carrier = carrier;
        this.guiStyles = context.styles().guiThemeOptions();
        this.hudStyles = context.styles().hudThemeOptions();
    }

    /**
     * Draws the page at {@code x} with its top at {@code top}, skipping the cards outside
     * {@code clipTop}..{@code clipBottom}; returns the page height.
     */
    public float draw(MenuPaint paint, int x, float top, float clipTop, float clipBottom, double mouseX, double mouseY) {
        ClientTheme theme = context.theme();
        List<ClientTheme.Choice> choices = theme.choices();
        drawStyles(paint, x, top + 12, "menu_style", guiStyles, context.styles().activeGuiTheme(), clipTop,
            clipBottom, mouseX, mouseY);
        if (!hudStyles.isEmpty()) {
            drawStyles(paint, x, top + hudStyleOffset(), "hud_style", hudStyles, context.styles().activeHudTheme(),
                clipTop, clipBottom, mouseX, mouseY);
        }
        top += paletteOffset();
        paint.text(7, host.widgetText("palette"), x + 2, top - 4, paint.text());
        for (int i = 0; i < choices.size(); i++) {
            ClientTheme.Choice choice = choices.get(i);
            float y = top + i * STEP;
            if (y + CARD_HEIGHT <= clipTop || y >= clipBottom) {
                continue;
            }
            drawChoice(paint, x, y, host.lang(choice.nameKey()), choice.id().equals(theme.chosen()), mouseX, mouseY);
            paint.rect(x + 6, y + 6, 10, 10, 2.5f, choice.palette().mainGui());
        }
        return paletteOffset() + choices.size() * STEP;
    }

    private void drawStyles(MenuPaint paint, int x, float top, String label, List<SelectOption> options, String active,
                            float clipTop, float clipBottom, double mouseX, double mouseY) {
        paint.text(7, host.widgetText(label), x + 2, top - 4, paint.text());
        for (int i = 0; i < options.size(); i++) {
            float y = top + i * STEP;
            if (y + CARD_HEIGHT > clipTop && y < clipBottom) {
                SelectOption option = options.get(i);
                drawChoice(paint, x, y, host.lang(option.labelKey()), option.id().equals(active), mouseX, mouseY);
            }
        }
    }

    private static void drawChoice(MenuPaint paint, int x, float y, String label, boolean active, double mouseX,
                                   double mouseY) {
        boolean over = Row.inside(mouseX, mouseY, x, y, CARD_WIDTH, CARD_HEIGHT);
        paint.panel(x, y, CARD_WIDTH, CARD_HEIGHT, 5, MenuPaint.alpha(paint.main(), active || over ? 215 : 120));
        paint.text(8, label, x + 22, y + 14, active ? paint.accent() : paint.text());
    }

    /** A left press {@code y} units below the page top, inside the cards' column. */
    public void choose(double y) {
        if (y < hudStyleOffset()) {
            int index = choiceIndex(y - 12, guiStyles.size());
            if (index >= 0) {
                MenuStylePicker.select(guiStyles.get(index).id(), context, carrier);
            }
            return;
        }
        if (y < paletteOffset()) {
            int index = choiceIndex(y - hudStyleOffset(), hudStyles.size());
            if (index >= 0) {
                context.styles().setActiveHudTheme(hudStyles.get(index).id());
            }
            return;
        }
        ClientTheme theme = context.theme();
        List<ClientTheme.Choice> choices = theme.choices();
        int index = choiceIndex(y - paletteOffset(), choices.size());
        if (index >= 0) {
            theme.choose(choices.get(index).id());
        }
    }

    private static int choiceIndex(double y, int size) {
        int index = (int) (y / STEP);
        return y >= 0 && index < size && y - index * STEP < CARD_HEIGHT ? index : -1;
    }

    private int hudStyleOffset() {
        return 26 + guiStyles.size() * STEP;
    }

    private int paletteOffset() {
        return hudStyleOffset() + (hudStyles.isEmpty() ? 0 : 14 + hudStyles.size() * STEP);
    }
}

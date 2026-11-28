package dev.kuruma.menu.screens.style6;

import dev.kuruma.api.client.ClientBranding;
import dev.kuruma.api.client.MenuService;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.start.PausePanelHost;
import dev.kuruma.api.start.StartScreenContext;
import dev.kuruma.menu.screens.PauseModButtons;
import dev.kuruma.menu.screens.UnitScreen;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import net.minecraft.SharedConstants;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.achievement.StatsScreen;
import net.minecraft.client.gui.screens.advancements.AdvancementsScreen;
import net.minecraft.client.gui.screens.options.LanguageSelectScreen;
import net.minecraft.client.gui.screens.options.OptionsScreen;
import net.minecraft.network.chat.Component;

/**
 * Style 6's pause menu (ADR-0172) over the scene dimmed to 160 of 255:
 * "Menu" over a column 306 wide of buttons 24 high, 6 apart, radius 8 - back to the game; advancements
 * and statistics; options and the key manager; the buttons other mods add, two to a row; leave, red
 * when hovered - and a language button under it, the version in the bottom left and the client mark
 * in the bottom right. The client's cosmetic panel stands on the right as on vanilla's pause menu,
 * and the column moves to the middle of what is left.
 *
 * <p>Departures: the key manager is the active GUI style's, and when that style has none, options
 * take the whole row; leaving offers an unsent chat report first, as vanilla does.
 */
final class Style6PauseScreen extends UnitScreen implements PausePanelHost {

    private static final float COLUMN = 306;
    private static final float HALF = 150;

    private final LocalizationService lang;
    private final ClientBranding branding;
    private final MenuService menu;
    private final List<PauseModButtons.Entry> mods = new ArrayList<>();
    private final List<Style6Kit.Hover> modHovers = new ArrayList<>();
    private final Style6Kit.Hover[] hovers = new Style6Kit.Hover[6];
    private final Style6Kit.Hover language = new Style6Kit.Hover();
    private final Runnable[] actions;
    private final Runnable chooseLanguage;
    private final String[] labels = new String[6];
    private final String version = SharedConstants.getCurrentVersion().name();
    private AbstractWidget panel;
    private float centreGui = -1;
    private String title = "";
    private String versionName = "";
    private String versionLine = "";

    Style6PauseScreen(StartScreenContext context) {
        super(Component.translatable("menu.game"), context, 2);
        lang = context.services().require(LocalizationService.class);
        branding = context.services().require(ClientBranding.class);
        menu = context.services().get(MenuService.class).orElse(null);
        for (int i = 0; i < hovers.length; i++) {
            hovers[i] = new Style6Kit.Hover();
        }
        actions = new Runnable[] {
            this::onClose,
            () -> minecraft.setScreen(new AdvancementsScreen(minecraft.player.connection.getAdvancements(), this)),
            () -> minecraft.setScreen(new StatsScreen(this, minecraft.player.getStats())),
            () -> minecraft.setScreen(new OptionsScreen(this, minecraft.options)),
            this::openKeys,
            () -> context.leave(this)};
        chooseLanguage = () -> minecraft.setScreen(new LanguageSelectScreen(this, minecraft.options,
            minecraft.getLanguageManager()));
    }

    private void openKeys() {
        Screen keys = menu == null ? null : menu.keysScreen(this);
        if (keys != null) {
            minecraft.setScreen(keys);
        }
    }

    private boolean hasKeys() {
        return menu != null && menu.hasKeysScreen();
    }

    @Override
    protected void init() {
        panel = null;
        centreGui = -1;
        title = text("pause.title");
        labels[0] = text("pause.back");
        labels[1] = Component.translatable("gui.advancements").getString();
        labels[2] = Component.translatable("gui.stats").getString();
        labels[3] = Component.translatable("menu.options").getString();
        labels[4] = text("pause.keys");
        labels[5] = text("pause.leave");
        mods.clear();
        mods.addAll(PauseModButtons.collect(width, height, Set.of(lang.get("pause.keys"))));
        while (modHovers.size() < mods.size()) {
            modHovers.add(new Style6Kit.Hover());
        }
    }

    private String text(String key) {
        return lang.get("startscreen.style6." + key);
    }

    @Override
    public void showPanel(AbstractWidget widget, int centreX) {
        if (panel != null) {
            removeWidget(panel);
        }
        panel = addRenderableWidget(widget);
        centreGui = centreX;
    }

    @Override
    public void onClose() {
        minecraft.setScreen(null);
        minecraft.mouseHandler.grabMouse();
    }

    @Override
    public void renderBackground(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        Draw.rect(graphics, 0, 0, width, height, Style6Kit.DIM_SCENE);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        long now = System.currentTimeMillis();
        beginUnits(graphics, mouseX, mouseY);
        float centre = centreGui < 0 ? wide / 2 : centreGui / unit;
        float titleHeight = Style6Kit.height(FontFamily.SF_PRO_MEDIUM, 16);
        int modRows = (mods.size() + 1) / 2;
        int rows = 4 + modRows;
        float column = rows * 24 + (rows - 1) * 6;
        float top = high / 2 - (titleHeight + 32 + column + 32 + 24) / 2;
        Style6Kit.text(graphics, FontFamily.SF_PRO_MEDIUM, 16, title,
            centre - Style6Kit.width(FontFamily.SF_PRO_MEDIUM, 16, title) / 2, top, Style6Kit.WHITE);
        float left = centre - COLUMN / 2;
        float y = top + titleHeight + 32;
        button(graphics, left, y, COLUMN, 0, now);
        y += 30;
        button(graphics, left, y, HALF, 1, now);
        button(graphics, left + HALF + 6, y, HALF, 2, now);
        y += 30;
        if (hasKeys()) {
            button(graphics, left, y, HALF, 3, now);
            button(graphics, left + HALF + 6, y, HALF, 4, now);
        } else {
            button(graphics, left, y, COLUMN, 3, now);
        }
        y += 30;
        for (int row = 0; row < modRows; row++) {
            int first = row * 2;
            if (first + 1 < mods.size()) {
                modButton(graphics, left, y, HALF, first, now);
                modButton(graphics, left + HALF + 6, y, HALF, first + 1, now);
            } else {
                modButton(graphics, left, y, COLUMN, first, now);
            }
            y += 30;
        }
        button(graphics, left, y, COLUMN, 5, now);
        drawLanguage(graphics, centre - 12, top + titleHeight + 32 + column + 32, now);
        Style6Kit.version(graphics, versionLine(), high);
        float markWidth = Style6Kit.width(FontFamily.STYLE6_ICONS, 12, Style6Kit.LOGO);
        Style6Kit.mark(graphics, 12, wide - 16 - markWidth, high - 16 - Style6Kit.height(FontFamily.STYLE6_ICONS, 12), Style6Kit.MARK);
        endUnits(graphics);
        super.render(graphics, mouseX, mouseY, partialTick);
    }

    private void button(GuiGraphics graphics, float x, float y, float w, int index, long now) {
        boolean hovered = over(x, y, w, 24);
        float hover = hovers[index].update(hovered, now);
        if (hovered) {
            point();
        }
        region(x, y, w, 24, actions[index]);
        boolean leave = index == 5;
        Style6Kit.wideButton(graphics, x, y, w, labels[index], leave ? Style6Kit.QUIT : null, leave, hover);
    }

    private void modButton(GuiGraphics graphics, float x, float y, float w, int index, long now) {
        boolean hovered = over(x, y, w, 24);
        float hover = modHovers.get(index).update(hovered, now);
        if (hovered) {
            point();
        }
        PauseModButtons.Entry entry = mods.get(index);
        region(x, y, w, 24, entry.press());
        Style6Kit.wideButton(graphics, x, y, w, entry.label(), null, false, hover);
    }

    private void drawLanguage(GuiGraphics graphics, float x, float y, long now) {
        boolean hovered = over(x, y, 24, 24);
        float hover = language.update(hovered, now);
        if (hovered) {
            point();
        }
        region(x, y, 24, 24, chooseLanguage);
        Style6Kit.squareButton(graphics, x, y, Style6Kit.LANGUAGE, Style6Kit.HOVER, Style6Kit.WHITE, hover);
    }

    private String versionLine() {
        String name = branding.name();
        if (!name.equals(versionName)) {
            versionName = name;
            versionLine = name + " " + version;
        }
        return versionLine;
    }
}

package dev.kuruma.gui.soup;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.gui.GuiThemeContext;
import dev.kuruma.api.gui.MenuState;
import dev.kuruma.api.gui.MenuStateCarrier;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.render.KurumaRender;
import dev.kuruma.render.KurumaTexture;
import dev.kuruma.render.text.KurumaFonts;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

/**
 * The first screen of the Soup-style menu: search, category rail, feature cards and scrolling.
 *
 * <p>All geometry comes from {@link Theme1Layout}, so the layout can be tested without a client.
 * The visible feature list is rebuilt only when the category or query changes; a frame walks the
 * prepared list and does not allocate.
 */
public final class Theme1Screen extends Screen implements MenuStateCarrier {

    private static final int PANEL_COLOR = 0xFF1A1A20;
    private static final int CARD_COLOR = 0xFF1E1E24;
    private static final int HOVER_COLOR = 0xFF22222A;
    private static final int OUTLINE_COLOR = 0xFF3A3A42;
    private static final int TEXT_COLOR = 0xFFD4D4D8;
    private static final int DESCRIPTION_COLOR = 0xFF878894;
    private static final int HOVER_TEXT_COLOR = 0xFFAEAEB8;
    private static final int ACCENT_COLOR = 0xFF3574F0;
    private static final int SEARCH_X = 35;
    private static final int SEARCH_Y = 5;
    private static final int SEARCH_COLLAPSED = 17;
    private static final int SEARCH_EXPANDED = 78;
    private static final int SEARCH_TEXT = 12;
    private static final int SEARCH_TEXT_BUDGET = 58;
    private static final int SEARCH_MAX_CHARS = 48;
    private static final FeatureCategory[] CATEGORIES = FeatureCategory.values();
    private static final KurumaTexture SEARCH_ICON = loadIcon("search");
    private static final KurumaTexture[] RAIL_ICONS = {
        loadIcon("visuals"),
        loadIcon("world"),
        loadIcon("particles"),
        loadIcon("client"),
        loadIcon("other"),
        loadIcon("hud"),
        loadIcon("mctiers")
    };

    private final GuiThemeContext context;
    private final List<SearchEntry> index = new ArrayList<>();
    private FeatureCategory category = FeatureCategory.CLIENT;
    private List<Feature> visible = List.of();
    private boolean dirty = true;
    private int scroll;
    private boolean searchOpen;
    private boolean searchFocused;
    private String query = "";
    private String displayQuery = "";
    private int caretOffset;
    private float searchProgress;
    private long lastFrameNanos;

    Theme1Screen(GuiThemeContext context) {
        super(Component.literal("Kuruma"));
        this.context = context;
        buildIndex();
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        updateSearchAnimation();
        int x = Theme1Layout.menuX(width);
        int y = Theme1Layout.menuY(height);
        KurumaRender.roundedRect(graphics, x, y, Theme1Layout.MENU_WIDTH, Theme1Layout.MENU_HEIGHT, 5, 0.5f,
            PANEL_COLOR);
        KurumaRender.outlineRoundedRect(graphics, x, y, Theme1Layout.MENU_WIDTH, Theme1Layout.MENU_HEIGHT, 5,
            1.0f, OUTLINE_COLOR);
        KurumaRender.fill(graphics, x + 1, y + 27, Theme1Layout.MENU_WIDTH - 2, 1, 0x603A3A42);
        drawSearch(graphics, mouseX, mouseY, x, y);
        int titleX = x + 60 + Math.round(61.0f * searchProgress);
        KurumaRender.text(graphics, "Kuruma", titleX, y + 8, TEXT_COLOR, 16);

        drawRail(graphics, mouseX, mouseY, x, y);
        drawCards(graphics, mouseX, mouseY, x, y);
        if (isSearching() && visible.isEmpty()) {
            drawEmptySearch(graphics, x, y);
        }
    }

    private void drawSearch(GuiGraphics graphics, int mouseX, int mouseY, int x, int y) {
        int fieldWidth = Math.round(SEARCH_COLLAPSED + (SEARCH_EXPANDED - SEARCH_COLLAPSED) * searchProgress);
        int searchX = x + SEARCH_X;
        int searchY = y + SEARCH_Y;
        boolean hovered = mouseX >= searchX && mouseX < searchX + fieldWidth
            && mouseY >= searchY && mouseY < searchY + 17;
        int outline = searchFocused ? ACCENT_COLOR : (hovered ? 0xFF4A4A55 : OUTLINE_COLOR);
        KurumaRender.roundedRect(graphics, searchX, searchY, fieldWidth, 17, 3, 0.5f, 0xFF1F1F27);
        KurumaRender.outlineRoundedRect(graphics, searchX, searchY, fieldWidth, 17, 3, 1.0f, outline);
        if (SEARCH_ICON != null) {
            int tint = searchFocused ? ACCENT_COLOR : (hovered ? HOVER_TEXT_COLOR : DESCRIPTION_COLOR);
            KurumaRender.sprite(graphics, SEARCH_ICON, searchX + 5, searchY + 5, 7, 7, tint);
        }
        if (searchProgress > 0.05f) {
            int textX = searchX + 18;
            KurumaRender.text(graphics, displayQuery, textX, searchY + 5, TEXT_COLOR, SEARCH_TEXT);
            if (searchFocused && (System.currentTimeMillis() / 500L) % 2L == 0L) {
                KurumaRender.fill(graphics, textX + caretOffset + 1, searchY + 4, 1, 9, TEXT_COLOR);
            }
        }
    }

    private void drawRail(GuiGraphics graphics, int mouseX, int mouseY, int x, int y) {
        int hovered = Theme1Layout.railAt(mouseX, mouseY, x, y);
        boolean searching = isSearching();
        for (int index = 0; index < CATEGORIES.length; index++) {
            int railY = Theme1Layout.railY(y, index);
            boolean selected = !searching && CATEGORIES[index] == category;
            if (selected) {
                KurumaRender.roundedRect(graphics, x + Theme1Layout.RAIL_X, railY, Theme1Layout.RAIL_WIDTH,
                    Theme1Layout.RAIL_HEIGHT, 4, 0.5f, CARD_COLOR);
                KurumaRender.outlineRoundedRect(graphics, x + Theme1Layout.RAIL_X, railY,
                    Theme1Layout.RAIL_WIDTH, Theme1Layout.RAIL_HEIGHT, 4, 1.0f, ACCENT_COLOR);
            } else if (index == hovered) {
                KurumaRender.outlineRoundedRect(graphics, x + Theme1Layout.RAIL_X, railY,
                    Theme1Layout.RAIL_WIDTH, Theme1Layout.RAIL_HEIGHT, 4, 1.0f, OUTLINE_COLOR);
            }
            int color = selected ? ACCENT_COLOR : (index == hovered ? HOVER_TEXT_COLOR : DESCRIPTION_COLOR);
            KurumaTexture icon = RAIL_ICONS[index];
            if (icon != null) {
                KurumaRender.sprite(graphics, icon, x + Theme1Layout.RAIL_X + 6, railY + 4, 11, 11, color);
            } else {
                KurumaRender.text(graphics, context.localization().get(railKey(CATEGORIES[index])),
                    x + Theme1Layout.RAIL_X + 4, railY + 7, color, 12);
            }
        }
    }

    private void drawCards(GuiGraphics graphics, int mouseX, int mouseY, int x, int y) {
        List<Feature> features = visible();
        if (features.isEmpty()) {
            return;
        }
        int hovered = Theme1Layout.cardAt(mouseX, mouseY, x, y, features.size(), scroll);
        graphics.enableScissor(x + Theme1Layout.CONTENT_X - 4, y + Theme1Layout.CONTENT_TOP - 4,
            x + Theme1Layout.MENU_WIDTH, y + Theme1Layout.MENU_HEIGHT);
        for (int index = 0; index < features.size(); index++) {
            int cardX = Theme1Layout.cardX(x, index % 2);
            int cardY = Theme1Layout.cardY(y, index / 2, scroll);
            if (cardY + Theme1Layout.CARD_HEIGHT < y + Theme1Layout.CONTENT_TOP || cardY > y + Theme1Layout.MENU_HEIGHT) {
                continue;
            }
            Feature feature = features.get(index);
            boolean enabled = context.features().isEnabled(feature.id()) || feature.alwaysEnabled();
            KurumaRender.roundedRect(graphics, cardX, cardY, Theme1Layout.CARD_WIDTH, Theme1Layout.CARD_HEIGHT,
                4, 0.5f, index == hovered ? HOVER_COLOR : CARD_COLOR);
            KurumaRender.outlineRoundedRect(graphics, cardX, cardY, Theme1Layout.CARD_WIDTH,
                Theme1Layout.CARD_HEIGHT, 4, 1.0f, enabled ? ACCENT_COLOR : OUTLINE_COLOR);
            KurumaRender.text(graphics, context.localization().get(feature.nameKey()), cardX + 8, cardY + 7,
                TEXT_COLOR, 14);
            int stateColor = enabled ? ACCENT_COLOR : DESCRIPTION_COLOR;
            KurumaRender.roundedRect(graphics, cardX + Theme1Layout.CARD_WIDTH - 14, cardY + 9, 6, 6, 3, 0.5f,
                stateColor);
        }
        graphics.disableScissor();
    }

    private void drawEmptySearch(GuiGraphics graphics, int x, int y) {
        String title = context.localization().get("gui.search.empty");
        String hint = context.localization().get("gui.search.empty.hint");
        int centerX = x + 177;
        KurumaRender.text(graphics, title, centerX - Math.round(KurumaFonts.width(title, 12) / 2.0f),
            y + 104, TEXT_COLOR, 12);
        KurumaRender.text(graphics, hint, centerX - Math.round(KurumaFonts.width(hint, 10) / 2.0f),
            y + 118, DESCRIPTION_COLOR, 10);
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (event.button() != 0) {
            return false;
        }
        double mouseX = event.x();
        double mouseY = event.y();
        int x = Theme1Layout.menuX(width);
        int y = Theme1Layout.menuY(height);
        if (mouseX < x || mouseX >= x + Theme1Layout.MENU_WIDTH || mouseY < y || mouseY >= y + Theme1Layout.MENU_HEIGHT) {
            return false;
        }
        int fieldWidth = Math.round(SEARCH_COLLAPSED + (SEARCH_EXPANDED - SEARCH_COLLAPSED) * searchProgress);
        int searchX = x + SEARCH_X;
        int searchY = y + SEARCH_Y;
        if (mouseX >= searchX && mouseX < searchX + fieldWidth && mouseY >= searchY && mouseY < searchY + 17) {
            if (searchOpen && searchFocused && mouseX < searchX + SEARCH_COLLAPSED) {
                closeSearch();
                return true;
            }
            searchOpen = true;
            searchFocused = true;
            return true;
        }
        searchFocused = false;
        int rail = Theme1Layout.railAt((int) mouseX, (int) mouseY, x, y);
        if (rail >= 0) {
            closeSearch();
            category = CATEGORIES[rail];
            scroll = 0;
            dirty = true;
            return true;
        }
        int card = Theme1Layout.cardAt((int) mouseX, (int) mouseY, x, y, visible().size(), scroll);
        if (card >= 0) {
            Feature feature = visible().get(card);
            if (!feature.alwaysEnabled()) {
                context.features().setEnabled(feature.id(), !context.features().isEnabled(feature.id()));
            }
            return true;
        }
        return true;
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        int x = Theme1Layout.menuX(width);
        int y = Theme1Layout.menuY(height);
        if (mouseX < x || mouseX >= x + Theme1Layout.MENU_WIDTH || mouseY < y || mouseY >= y + Theme1Layout.MENU_HEIGHT) {
            return false;
        }
        scroll = Theme1Layout.clampScroll((int) Math.round(scroll - scrollY * 20.0), visible().size());
        return true;
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        if (event.hasControlDown() && event.key() == GLFW.GLFW_KEY_F) {
            searchOpen = true;
            searchFocused = true;
            return true;
        }
        if (searchFocused) {
            if (event.key() == GLFW.GLFW_KEY_ESCAPE) {
                if (!query.isEmpty()) {
                    clearQuery();
                } else {
                    closeSearch();
                }
                return true;
            }
            if (event.key() == GLFW.GLFW_KEY_BACKSPACE) {
                if (!query.isEmpty()) {
                    query = query.substring(0, query.offsetByCodePoints(query.length(), -1));
                    onQueryChanged();
                }
                return true;
            }
            return true;
        }
        return super.keyPressed(event);
    }

    @Override
    public boolean charTyped(CharacterEvent event) {
        if (!searchFocused) {
            return false;
        }
        int codepoint = event.codepoint();
        if (codepoint >= 32 && codepoint != 127
            && query.codePointCount(0, query.length()) < SEARCH_MAX_CHARS) {
            query += Character.toString(codepoint);
            onQueryChanged();
        }
        return true;
    }

    private void updateSearchAnimation() {
        long now = System.nanoTime();
        if (lastFrameNanos != 0L) {
            float delta = Math.min(0.1f, (now - lastFrameNanos) / 1_000_000_000.0f);
            float target = searchOpen ? 1.0f : 0.0f;
            searchProgress += (target - searchProgress) * Math.min(1.0f, delta * 22.0f);
            if (Math.abs(target - searchProgress) < 0.002f) {
                searchProgress = target;
            }
        }
        lastFrameNanos = now;
    }

    private boolean isSearching() {
        return searchOpen && !query.isBlank();
    }

    private void onQueryChanged() {
        dirty = true;
        scroll = 0;
        String text = query;
        while (!text.isEmpty() && KurumaFonts.width(text, SEARCH_TEXT) > SEARCH_TEXT_BUDGET) {
            text = text.substring(text.offsetByCodePoints(0, 1));
        }
        displayQuery = text;
        caretOffset = Math.round(KurumaFonts.width(text, SEARCH_TEXT));
    }

    private void clearQuery() {
        query = "";
        displayQuery = "";
        caretOffset = 0;
        dirty = true;
        scroll = 0;
    }

    private void closeSearch() {
        searchOpen = false;
        searchFocused = false;
        clearQuery();
    }

    private List<Feature> visible() {
        if (dirty) {
            rebuild();
        }
        return visible;
    }

    private void rebuild() {
        dirty = false;
        if (isSearching()) {
            String needle = MenuSearch.normalise(query);
            List<Feature> found = new ArrayList<>();
            for (SearchEntry entry : index) {
                if (MenuSearch.matches(entry.text(), needle)) {
                    found.add(entry.feature());
                }
            }
            visible = List.copyOf(found);
        } else {
            List<Feature> list = new ArrayList<>();
            for (Feature feature : context.features().all()) {
                if (feature.category() == category) {
                    list.add(feature);
                }
            }
            list.sort(Comparator.comparingInt((Feature feature) -> feature.settingList().size()).reversed());
            visible = List.copyOf(list);
        }
        scroll = Theme1Layout.clampScroll(scroll, visible.size());
    }

    private void buildIndex() {
        LocalizationService localization = context.localization();
        List<Feature> all = new ArrayList<>(context.features().all());
        all.sort(Comparator.comparingInt((Feature feature) -> feature.settingList().size()).reversed());
        for (Feature feature : all) {
            StringBuilder text = new StringBuilder(96);
            text.append(localization.get(feature.nameKey())).append(' ')
                .append(localization.get(feature.descriptionKey()));
            for (Setting<?> setting : feature.settingList()) {
                text.append(' ').append(localization.get(setting.nameKey())).append(' ')
                    .append(localization.get(setting.descriptionKey()));
            }
            index.add(new SearchEntry(feature, MenuSearch.normalise(text.toString())));
        }
    }

    private static String railKey(FeatureCategory category) {
        return switch (category) {
            case VISUALS -> "gui.rail.visuals";
            case WORLD -> "gui.rail.world";
            case PARTICLES -> "gui.rail.particles";
            case CLIENT -> "gui.rail.client";
            case OTHER -> "gui.rail.other";
            case HUD -> "gui.rail.hud";
            case MCTIERS -> "gui.rail.mctiers";
        };
    }

    private static KurumaTexture loadIcon(String name) {
        return KurumaTexture.load("/assets/kuruma/textures/gui/icons/" + name + ".png");
    }

    @Override
    public MenuState captureState() {
        return new MenuState(category, isSearching() ? "search" : "features", query, scroll);
    }

    @Override
    public void restoreState(MenuState state) {
        if (state.category() != null) {
            category = state.category();
        }
        scroll = (int) Math.max(0, Math.round(state.scroll()));
        if ("search".equals(state.tab())) {
            searchOpen = true;
            searchFocused = true;
            query = state.searchQuery() == null ? "" : state.searchQuery();
            onQueryChanged();
        }
        dirty = true;
    }

    private record SearchEntry(Feature feature, String text) {
    }
}

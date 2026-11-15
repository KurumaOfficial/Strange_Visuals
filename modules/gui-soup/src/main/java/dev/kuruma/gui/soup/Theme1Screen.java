package dev.kuruma.gui.soup;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.gui.GuiThemeContext;
import dev.kuruma.api.gui.MenuState;
import dev.kuruma.api.gui.MenuStateCarrier;
import dev.kuruma.render.KurumaRender;
import dev.kuruma.render.KurumaTexture;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

/**
 * The first screen of the Soup-style menu: category rail, feature cards and scrolling.
 *
 * <p>All geometry comes from {@link Theme1Layout}, so the layout can be tested without a client.
 * The visible feature list is rebuilt only when the category changes; a frame walks the prepared
 * list and does not allocate.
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
    private static final FeatureCategory[] CATEGORIES = FeatureCategory.values();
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
    private FeatureCategory category = FeatureCategory.CLIENT;
    private List<Feature> visible = List.of();
    private boolean dirty = true;
    private int scroll;

    Theme1Screen(GuiThemeContext context) {
        super(Component.literal("Kuruma"));
        this.context = context;
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        int x = Theme1Layout.menuX(width);
        int y = Theme1Layout.menuY(height);
        KurumaRender.roundedRect(graphics, x, y, Theme1Layout.MENU_WIDTH, Theme1Layout.MENU_HEIGHT, 5, 0.5f,
            PANEL_COLOR);
        KurumaRender.outlineRoundedRect(graphics, x, y, Theme1Layout.MENU_WIDTH, Theme1Layout.MENU_HEIGHT, 5,
            1.0f, OUTLINE_COLOR);
        KurumaRender.fill(graphics, x + 1, y + 27, Theme1Layout.MENU_WIDTH - 2, 1, 0x603A3A42);
        KurumaRender.text(graphics, "Kuruma", x + 12, y + 8, TEXT_COLOR, 16);

        drawRail(graphics, mouseX, mouseY, x, y);
        drawCards(graphics, mouseX, mouseY, x, y);
    }

    private void drawRail(GuiGraphics graphics, int mouseX, int mouseY, int x, int y) {
        int hovered = Theme1Layout.railAt(mouseX, mouseY, x, y);
        for (int index = 0; index < CATEGORIES.length; index++) {
            int railY = Theme1Layout.railY(y, index);
            boolean selected = CATEGORIES[index] == category;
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

    private static KurumaTexture loadIcon(String name) {
        return KurumaTexture.load("/assets/kuruma/textures/gui/icons/" + name + ".png");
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
        int rail = Theme1Layout.railAt((int) mouseX, (int) mouseY, x, y);
        if (rail >= 0) {
            category = CATEGORIES[rail];
            scroll = 0;
            dirty = true;
            return true;
        }
        List<Feature> features = visible();
        int card = Theme1Layout.cardAt((int) mouseX, (int) mouseY, x, y, features.size(), scroll);
        if (card >= 0) {
            Feature feature = features.get(card);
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

    private List<Feature> visible() {
        if (dirty) {
            rebuild();
        }
        return visible;
    }

    private void rebuild() {
        dirty = false;
        List<Feature> list = new ArrayList<>();
        for (Feature feature : context.features().all()) {
            if (feature.category() == category) {
                list.add(feature);
            }
        }
        list.sort(Comparator.comparingInt((Feature feature) -> feature.settingList().size()).reversed());
        visible = List.copyOf(list);
        scroll = Theme1Layout.clampScroll(scroll, visible.size());
    }

    @Override
    public MenuState captureState() {
        return new MenuState(category, "features", "", scroll);
    }

    @Override
    public void restoreState(MenuState state) {
        if (state.category() != null) {
            category = state.category();
        }
        scroll = (int) Math.max(0, Math.round(state.scroll()));
        dirty = true;
    }
}

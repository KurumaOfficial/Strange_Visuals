package dev.kuruma.gui.strange.legacy;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.gui.GuiThemeContext;
import dev.kuruma.api.gui.MenuState;
import dev.kuruma.api.gui.MenuStateCarrier;
import dev.kuruma.render.Draw;
import dev.kuruma.render.GuiTexture;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

/**
 * The Strange Legacy menu: a 225 by 217 window in the middle of the screen with the client's mark,
 * a bar of tabs (the feature categories and the themes) and one column of feature cards. A left
 * click turns a feature on or off, a right click opens its settings in two columns, a middle click
 * waits for its key. The themes tab picks the palette. Everything is laid out in the reference's
 * GUI units; moving parts ease per frame as there, scaled to 60 frames a second.
 */
final class StrangeLegacyScreen extends Screen implements MenuStateCarrier {

    static final float WIDTH = 225;
    static final float HEIGHT = 217;
    private static final float LIST_TOP = 64;
    private static final float CARD_WIDTH = 211;
    private static final GuiTexture LOGO = Paint.texture("logo");
    private static final Map<FeatureCategory, GuiTexture> ICONS = new EnumMap<>(FeatureCategory.class);
    private static final String[] STRANGE_THEMES = {
        "white", "black", "transparent_white", "transparent_black", "pink", "purple"};

    static {
        // The reference has five categories with icons; ours map onto the nearest.
        ICONS.put(FeatureCategory.VISUALS, Paint.texture("player"));
        ICONS.put(FeatureCategory.WORLD, Paint.texture("world"));
        ICONS.put(FeatureCategory.PARTICLES, Paint.texture("world"));
        ICONS.put(FeatureCategory.CLIENT, Paint.texture("utilities"));
        ICONS.put(FeatureCategory.OTHER, Paint.texture("other"));
        ICONS.put(FeatureCategory.HUD, Paint.texture("interface"));
        ICONS.put(FeatureCategory.MCTIERS, Paint.texture("other"));
    }

    private final GuiThemeContext context;
    private final FeatureCatalog catalog;
    private final Paint paint = new Paint();
    private final List<FeatureCategory> categories = new ArrayList<>();
    private final Map<String, List<Row>> rows = new HashMap<>();
    private final Map<String, Boolean> open = new HashMap<>();
    private final Map<String, GuiTexture> themePreviews = new HashMap<>();
    /** The selected tab: a category, or {@code null} for the themes. */
    private FeatureCategory tab;
    private String binding;
    private float x;
    private float y;
    private float scroll;
    private float scrollTarget;
    private float scrollMax;
    private long lastFrame;
    private float frameScale = 1;

    StrangeLegacyScreen(GuiThemeContext context) {
        super(Component.literal("Kuruma"));
        this.context = context;
        this.catalog = context.features();
        for (FeatureCategory category : FeatureCategory.values()) {
            if (catalog.all().stream().anyMatch(feature -> feature.category() == category)) {
                categories.add(category);
            }
        }
        this.tab = categories.isEmpty() ? null : categories.contains(FeatureCategory.WORLD)
            ? FeatureCategory.WORLD : categories.getFirst();
        for (String theme : STRANGE_THEMES) {
            themePreviews.put(theme, Paint.texture("theme/" + theme));
        }
    }

    String lang(String key) {
        return context.localization().get(key);
    }

    /** One step of the reference's per-frame easing {@code factor}, scaled to this frame's length. */
    float ease(float from, float to, float factor) {
        float scaled = 1 - (float) Math.pow(1 - factor, frameScale);
        return from + (to - from) * scaled;
    }

    private List<Feature> shownFeatures() {
        List<Feature> shown = new ArrayList<>();
        for (Feature feature : catalog.all()) {
            if (feature.category() == tab) {
                shown.add(feature);
            }
        }
        return shown;
    }

    private List<Row> rowsOf(Feature feature) {
        return rows.computeIfAbsent(feature.id(), id -> Rows.of(feature.settingList(), this));
    }

    private boolean opened(Feature feature) {
        return open.getOrDefault(feature.id(), false);
    }

    /** Settings alternate between the two columns, as the reference, counting the hidden ones too. */
    private static List<List<Row>> columns(List<Row> all) {
        List<Row> left = new ArrayList<>();
        List<Row> right = new ArrayList<>();
        for (int i = 0; i < all.size(); i++) {
            (i % 2 == 0 ? left : right).add(all.get(i));
        }
        return List.of(left, right);
    }

    private static float columnHeight(List<Row> column) {
        float height = 0;
        for (Row row : column) {
            if (row.shown()) {
                height += row.step();
            }
        }
        return height;
    }

    /** How far a feature's open settings push the card down. */
    private float settingsHeight(Feature feature) {
        List<Row> all = rowsOf(feature);
        if (all.isEmpty() || !opened(feature)) {
            return 0;
        }
        List<List<Row>> columns = columns(all);
        return Math.max(columnHeight(columns.get(0)), columnHeight(columns.get(1)));
    }

    // --- drawing ---------------------------------------------------------------------------------

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        long now = System.nanoTime();
        frameScale = lastFrame == 0 ? 1 : Math.min(10, (now - lastFrame) / 16_666_667f);
        lastFrame = now;
        ClientTheme theme = context.theme();
        paint.graphics = graphics;
        paint.update(theme.palette(), System.currentTimeMillis());
        x = width / 2f - WIDTH / 2f;
        y = height / 2f - HEIGHT / 2f;
        drawWindow();
        drawTabs();
        if (tab == null) {
            drawThemes(theme);
        } else {
            drawFeatures(mouseX, mouseY);
        }
    }

    @Override
    public void renderBackground(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        // The reference draws no darkening behind the menu.
    }

    private void drawWindow() {
        Draw.outerShadow(paint.graphics, x - 2, y - 2, WIDTH, HEIGHT, 8, 12, 0x40000000);
        if (paint.seeThrough()) {
            Draw.blurred(paint.graphics, x, y, WIDTH, HEIGHT, 8);
        }
        paint.rect(x, y, WIDTH, HEIGHT, 8, paint.seeThrough() ? Paint.alpha(paint.bg(), 127) : paint.bg());
        int mark = Paint.alpha(paint.text(), 204);
        paint.image(LOGO, x + 8, y + 8, 16, 16, mark);
        paint.text(8, "Kuruma", x + 28, y + 15, mark);
        paint.text(5, lang("gui.strange_legacy.edition"), x + 28, y + 22, Paint.alpha(paint.text(), 127));
    }

    private String tabName(FeatureCategory category) {
        return category == null ? lang("gui.strange_legacy.themes") : lang(category.nameKey());
    }

    private List<FeatureCategory> tabs() {
        List<FeatureCategory> tabs = new ArrayList<>(categories);
        tabs.add(null);
        return tabs;
    }

    private void drawTabs() {
        int barColor = paint.glass() ? Paint.alpha(paint.main(), 127)
            : paint.tinted() ? Paint.alpha(paint.main(), 160) : paint.main();
        paint.rect(x + 7, y + 30, 211, 12, 4, barColor);
        int selectedColor = paint.glass() ? Paint.alpha(paint.main(), 127)
            : paint.tinted() ? Paint.alpha(paint.bg(), 127) : paint.bg();
        float offset = 0;
        for (FeatureCategory category : tabs()) {
            String name = tabName(category);
            float nameWidth = Paint.width(5, name);
            if (category == tab) {
                paint.border(x + 10 + offset, y + 31, nameWidth + 6, 10, 3, 0.05f, selectedColor);
                paint.rect(x + 10 + offset, y + 31, nameWidth + 6, 10, 3, selectedColor);
            }
            paint.text(5, name, x + 13.5f + offset, y + 38, paint.text());
            offset += 9 + nameWidth;
        }
        paint.text(7, tabName(tab), x + 10, y + 55, paint.text());
    }

    private void drawFeatures(int mouseX, int mouseY) {
        float listX = x + 7;
        float listY = y + LIST_TOP;
        float listHeight = HEIGHT - LIST_TOP - 7;
        paint.graphics.enableScissor((int) listX, (int) listY, (int) (listX + CARD_WIDTH), (int) (listY + listHeight));
        scroll = ease(scroll, scrollTarget, 0.08f);
        float down = 0;
        float content = 0;
        for (Feature feature : shownFeatures()) {
            float up = settingsHeight(feature);
            float cardY = listY + down + scroll;
            drawCard(feature, listX, cardY, up, mouseX, mouseY);
            down += 30 + up;
            content += 30 + up;
        }
        scrollMax = -content + listHeight;
        paint.graphics.disableScissor();
    }

    private void drawCard(Feature feature, float cardX, float cardY, float up, int mouseX, int mouseY) {
        paint.border(cardX, cardY, CARD_WIDTH, 26 + up, 5, 0.1f, paint.cardBorder());
        paint.rect(cardX, cardY, CARD_WIDTH, 26 + up, 5, paint.seeThrough() ? Paint.alpha(paint.bg(), 64) : paint.bg());
        paint.image(ICONS.get(feature.category()), cardX + 7, cardY + 7, 12, 12, paint.text());

        String title = feature.id().equals(binding) ? lang("gui.strange_legacy.press_key") : lang(feature.nameKey());
        if (!feature.id().equals(binding) && feature.bindable()) {
            int code = catalog.bind(feature.id());
            if (code >= 0) {
                title += " [" + Rows.keyName(code) + "]";
            }
        }
        paint.text(6, title, cardX + 25, cardY + 12, paint.text());

        boolean on = feature.alwaysEnabled() || catalog.isEnabled(feature.id());
        String state = lang(on ? "gui.strange_legacy.enabled" : "gui.strange_legacy.disabled");
        float stateWidth = Paint.width(4, state);
        paint.rect(cardX + 23, cardY + 14.5f, stateWidth + 5.5f, 7, 3, on ? 0x3300FF3A : 0x33FF0010);
        paint.text(4, state, cardX + 26, cardY + 19.5f, on ? 0xFF66E2CE : 0xFF920009);

        List<Row> all = rowsOf(feature);
        if (!all.isEmpty()) {
            float dotsX = cardX + 201;
            paint.rect(dotsX, cardY + 8, 3, 3, 1.5f, paint.text());
            paint.rect(dotsX, cardY + 11.5f, 3, 3, 1.5f, paint.text());
            paint.rect(dotsX, cardY + 15, 3, 3, 1.5f, paint.text());
        }
        if (!all.isEmpty() && opened(feature)) {
            List<List<Row>> columns = columns(all);
            drawColumn(columns.get(0), x + 7, cardY + 26, mouseX, mouseY);
            drawColumn(columns.get(1), x + 109, cardY + 26, mouseX, mouseY);
        }
    }

    private void drawColumn(List<Row> column, float columnX, float columnY, int mouseX, int mouseY) {
        float down = 0;
        for (Row row : column) {
            if (!row.shown()) {
                continue;
            }
            row.draw(paint, columnX, columnY + down, mouseX, mouseY);
            down += row.step();
        }
    }

    /** The themes page: a card per palette in two columns, the reference's six first with their previews. */
    private void drawThemes(ClientTheme theme) {
        List<ClientTheme.Choice> choices = orderedChoices(theme);
        float down = 0;
        for (int i = 0; i < choices.size(); i++) {
            ClientTheme.Choice choice = choices.get(i);
            boolean left = i % 2 == 0;
            float cardX = left ? x + 7 : x + 7 + 110;
            float cardY = y + LIST_TOP + down;
            paint.border(cardX, cardY, 102, 26, 2.5f, 0.1f, paint.cardBorder());
            paint.rect(cardX, cardY, 102, 26, 2.5f, paint.seeThrough() ? Paint.alpha(paint.bg(), 57) : paint.bg());
            GuiTexture preview = themePreviews.get(choice.id());
            if (preview != null) {
                paint.image(preview, cardX - 0.5f, cardY, 102 + 1, 14, 0xFFFFFFFF);
            } else {
                // Our own palettes have no picture: their window and bar colours side by side.
                Draw.roundRect(paint.graphics, cardX, cardY, 51, 14, 2.5f, 0, 0, 0, choice.palette().mainGui());
                Draw.roundRect(paint.graphics, cardX + 51, cardY, 51, 14, 0, 2.5f, 0, 0, choice.palette().guiRect());
            }
            String name = lang(choice.nameKey());
            paint.text(6, name, cardX + 5, cardY + 20, paint.text());
            if (!left) {
                down += 26 + 4;
            }
        }
    }

    private List<ClientTheme.Choice> orderedChoices(ClientTheme theme) {
        List<ClientTheme.Choice> ordered = new ArrayList<>();
        for (String id : STRANGE_THEMES) {
            theme.choices().stream().filter(choice -> choice.id().equals(id)).findFirst().ifPresent(ordered::add);
        }
        for (ClientTheme.Choice choice : theme.choices()) {
            if (!ordered.contains(choice)) {
                ordered.add(choice);
            }
        }
        return ordered;
    }

    // --- input -----------------------------------------------------------------------------------

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        double mouseX = event.x();
        double mouseY = event.y();
        int button = event.button();
        if (binding != null) {
            catalog.setBind(binding, button);
            binding = null;
            return true;
        }
        if (clickTab(mouseX, mouseY)) {
            return true;
        }
        if (tab == null) {
            clickTheme(mouseX, mouseY);
            return true;
        }
        float listY = y + LIST_TOP;
        float down = 0;
        for (Feature feature : shownFeatures()) {
            float up = settingsHeight(feature);
            float cardY = listY + down + scroll;
            if (Row.inside(mouseX, mouseY, x + 7, cardY, CARD_WIDTH, 26)) {
                if (button == 0 && !feature.alwaysEnabled()) {
                    catalog.toggle(feature.id());
                } else if (button == 1) {
                    open.put(feature.id(), !opened(feature));
                } else if (button == 2 && feature.bindable()) {
                    binding = feature.id();
                }
                return true;
            }
            if (opened(feature)) {
                List<List<Row>> columns = columns(rowsOf(feature));
                clickColumn(columns.get(0), x + 7, cardY + 26, mouseX, mouseY, button);
                clickColumn(columns.get(1), x + 109, cardY + 26, mouseX, mouseY, button);
            }
            down += 30 + up;
        }
        return super.mouseClicked(event, doubleClick);
    }

    private void clickColumn(List<Row> column, float columnX, float columnY, double mouseX, double mouseY, int button) {
        float down = 0;
        for (Row row : column) {
            if (!row.shown()) {
                continue;
            }
            row.click(mouseX, mouseY, columnX, columnY + down, button);
            down += row.step();
        }
    }

    private boolean clickTab(double mouseX, double mouseY) {
        float offset = 0;
        for (FeatureCategory category : tabs()) {
            float nameWidth = Paint.width(5, tabName(category));
            if (Row.inside(mouseX, mouseY, x + 10 + offset, y + 31, nameWidth + 6, 10)) {
                if (category != tab) {
                    tab = category;
                    scroll = 0;
                    scrollTarget = 0;
                }
                return true;
            }
            offset += 9 + nameWidth;
        }
        return false;
    }

    private void clickTheme(double mouseX, double mouseY) {
        ClientTheme theme = context.theme();
        List<ClientTheme.Choice> choices = orderedChoices(theme);
        float down = 0;
        for (int i = 0; i < choices.size(); i++) {
            boolean left = i % 2 == 0;
            float cardX = left ? x + 7 : x + 7 + 110;
            if (Row.inside(mouseX, mouseY, cardX, y + LIST_TOP + down, 102, 26)) {
                theme.choose(choices.get(i).id());
                return;
            }
            if (!left) {
                down += 26 + 4;
            }
        }
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent event) {
        for (List<Row> list : rows.values()) {
            for (Row row : list) {
                row.release();
            }
        }
        return super.mouseReleased(event);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        if (Row.inside(mouseX, mouseY, x + 7, y + LIST_TOP, CARD_WIDTH, HEIGHT - LIST_TOP - 7)) {
            // As the reference: 40 units a notch, kept between the top and the end of the list.
            scrollTarget = Math.min(Math.max(scrollTarget + (float) scrollY * 40, Math.min(scrollMax, 0)), 0);
            return true;
        }
        return false;
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        int key = event.key();
        if (binding != null) {
            catalog.setBind(binding, key == GLFW.GLFW_KEY_DELETE ? -1 : key);
            binding = null;
            return true;
        }
        for (List<Row> list : rows.values()) {
            for (Row row : list) {
                if (row.listening() && row.key(key)) {
                    return true;
                }
            }
        }
        if (event.hasControlDown() && (key == GLFW.GLFW_KEY_LEFT || key == GLFW.GLFW_KEY_RIGHT)) {
            switchStyle(key == GLFW.GLFW_KEY_RIGHT ? 1 : -1);
            return true;
        }
        return super.keyPressed(event);
    }

    /** Ctrl+Left and Ctrl+Right switch to the previous or next menu style, as the reference's click GUI. */
    private void switchStyle(int direction) {
        List<String> styles = context.styles().availableGuiThemes();
        if (styles.size() < 2) {
            return;
        }
        int index = styles.indexOf(context.styles().activeGuiTheme());
        context.styles().setActiveGuiTheme(styles.get(Math.floorMod(index + direction, styles.size())));
    }

    @Override
    public boolean charTyped(CharacterEvent event) {
        for (List<Row> list : rows.values()) {
            for (Row row : list) {
                if (row.listening() && row.type(event.codepoint())) {
                    return true;
                }
            }
        }
        return super.charTyped(event);
    }

    @Override
    public void removed() {
        for (List<Row> list : rows.values()) {
            for (Row row : list) {
                row.release();
            }
        }
        super.removed();
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    // --- state -----------------------------------------------------------------------------------

    @Override
    public MenuState captureState() {
        return new MenuState(tab == null ? FeatureCategory.VISUALS : tab, tab == null ? "themes" : "", "", -scroll);
    }

    @Override
    public void restoreState(MenuState state) {
        tab = "themes".equals(state.tab()) || !categories.contains(state.category()) ? tab : state.category();
        if ("themes".equals(state.tab())) {
            tab = null;
        }
        scroll = 0;
        scrollTarget = 0;
    }

    static String lower(String value) {
        return value.toLowerCase(Locale.ROOT);
    }
}

package dev.kuruma.themes.gui;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.gui.GuiThemeContext;
import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.SettingType;
import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.render.text.KurumaFonts;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * Default Soup-compatible menu screen.
 *
 * <p>Geometry follows the Theme 1 constants: a {@code 322x233} panel with a {@code 32}-pixel
 * category rail, a {@code 25}-pixel drag header and two {@code 130}-pixel feature columns. The
 * screen is client-thread confined.</p>
 */
public final class Theme1Screen extends Screen {
    /** Menu width from Soup Theme 1. */
    public static final int MENU_WIDTH = 322;
    /** Menu height from Soup Theme 1. */
    public static final int MENU_HEIGHT = 233;
    /** Drag header height. */
    public static final int HEADER_HEIGHT = 25;
    /** Feature column width. */
    public static final int COLUMN_WIDTH = 130;
    /** Horizontal gap between feature columns. */
    public static final int COLUMN_GAP_X = 10;
    /** Vertical gap between feature cards. */
    public static final int COLUMN_GAP_Y = 10;
    /** Open/close animation duration in milliseconds. */
    public static final long OPEN_ANIMATION_MS = 200L;

    private static final FeatureCategory[] RAIL = {        FeatureCategory.VISUALS,
        FeatureCategory.WORLD,
        FeatureCategory.PARTICLES,
        FeatureCategory.CLIENT,
        FeatureCategory.OTHER,
        FeatureCategory.HUD,
        FeatureCategory.MCTIERS
    };
    private static final Identifier[] RAIL_ICONS = new Identifier[RAIL.length];
    private static final List<FeatureCard> EMPTY_CARDS = List.of();
    private static final float RAIL_X = 11.0f;
    private static final float RAIL_Y = 49.0f;
    private static final float RAIL_STEP = 25.0f;

    static {
        for (int i = 0; i < RAIL.length; i++) {
            RAIL_ICONS[i] = Identifier.fromNamespaceAndPath(
                "kuruma_themes_gui",
                "textures/modules/" + RAIL[i].id() + ".png"
            );
        }
    }

    private final GuiThemeContext context;
    private final Map<FeatureCategory, List<FeatureCard>> cardsByCategory = new EnumMap<>(FeatureCategory.class);

    private FeatureCategory category = FeatureCategory.CLIENT;
    private int menuX;
    private int menuY;
    private int customX = -1;
    private int customY = -1;
    private boolean dragging;
    private int dragOffsetX;
    private int dragOffsetY;
    private double scroll;
    private double smoothScroll;
    private long openedAt;
    private long closingAt;
    private long lastFrameNanos;
    private boolean closing;
    private float selectionX;
    private float selectionY;
    private boolean selectionInitialized;
    private ColorPickerWindow colorPicker;

    /**
     * Creates the menu screen.
     *
     * @param context live GUI services
     */
    public Theme1Screen(GuiThemeContext context) {
        super(Component.literal("Kuruma"));
        this.context = context;
        this.openedAt = System.nanoTime();

        List<Feature> features = context.features().features();
        for (int i = 0; i < features.size(); i++) {
            Feature feature = features.get(i);
            FeatureCard card = new FeatureCard(
                feature,
                context.features(),
                context.bindings(),
                context.localization(),
                this::openColorPicker
            );
            cardsByCategory.computeIfAbsent(feature.category(), ignored -> new ArrayList<>()).add(card);
        }
        for (List<FeatureCard> cards : cardsByCategory.values()) {
            cards.sort(Comparator.comparingInt((FeatureCard card) -> card.feature().settings().size()).reversed());
        }
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        long now = System.nanoTime();
        float frameSeconds = lastFrameNanos == 0L
            ? 0.016f
            : Math.min(0.1f, (now - lastFrameNanos) / 1_000_000_000.0f);
        lastFrameNanos = now;

        float progress;
        if (closing) {
            progress = 1.0f - clamp01((now - closingAt) / (OPEN_ANIMATION_MS * 1_000_000.0f));
            if (progress <= 0.0f) {
                if (minecraft != null) {
                    minecraft.setScreen(null);
                }
                return;
            }
        } else {
            progress = clamp01((now - openedAt) / (OPEN_ANIMATION_MS * 1_000_000.0f));
        }

        menuX = customX >= 0 ? customX : (width - MENU_WIDTH) / 2;
        menuY = customY >= 0 ? customY : (height - MENU_HEIGHT) / 2;
        menuX = Math.max(0, Math.min(menuX, width - MENU_WIDTH));
        menuY = Math.max(0, Math.min(menuY, height - MENU_HEIGHT));

        float scale = progress >= 0.999f ? 1.0f : 0.85f + 0.15f * easeOut(progress);
        ThemePalette palette = context.theme().palette();
        int accent = context.theme().primaryClientColor();

        boolean scaled = scale != 1.0f;
        if (scaled) {
            graphics.pose().pushMatrix();
            graphics.pose().translate(width / 2.0f, height / 2.0f);
            graphics.pose().scale(scale, scale);
            graphics.pose().translate(-width / 2.0f, -height / 2.0f);
        }

        drawBackground(graphics, palette);
        drawRail(graphics, mouseX, mouseY, palette, accent, frameSeconds);
        drawTitle(graphics, palette);

        List<FeatureCard> cards = cardsByCategory.getOrDefault(category, EMPTY_CARDS);
        drawCards(graphics, cards, mouseX, mouseY, palette, accent, frameSeconds, scale);

        if (scaled) {
            graphics.pose().popMatrix();
        }

        if (colorPicker != null) {
            colorPicker.render(graphics, palette);
        }
    }

    private void drawBackground(GuiGraphics graphics, ThemePalette palette) {
        GuiPaint.outlinedRoundedRect(
            graphics,
            menuX,
            menuY,
            MENU_WIDTH,
            MENU_HEIGHT,
            4,
            GuiPaint.SOFTNESS,
            palette.mainGuiColor(),
            palette.outlineColor()
        );
        int divider = GuiPaint.withAlpha(palette.outlineColor(), 0.5f);
        dev.kuruma.render.KurumaRender.fill(graphics, menuX + 32, menuY + 28, 1, 207, divider);
        dev.kuruma.render.KurumaRender.fill(graphics, menuX + 1, menuY + 27, 321, 1, divider);
    }

    private void drawTitle(GuiGraphics graphics, ThemePalette palette) {
        String title = context.localization().get(category.translationKey());
        int titleWidth = Math.round(KurumaFonts.width(title, 14));
        int pillWidth = titleWidth + 8;
        int pillX = menuX + 60;
        int pillY = menuY + 5;
        GuiPaint.outlinedRoundedRect(
            graphics,
            pillX,
            pillY,
            pillWidth,
            17,
            3,
            GuiPaint.SOFTNESS,
            GuiPaint.withAlpha(palette.guiRectColor(), 0.5f),
            palette.outlineColor()
        );
        GuiPaint.text(
            graphics,
            title,
            pillX + 4,
            pillY + 5,
            palette.descriptionColor(),
            14
        );
    }

    private void drawRail(
        GuiGraphics graphics,
        int mouseX,
        int mouseY,
        ThemePalette palette,
        int accent,
        float frameSeconds
    ) {
        int selectedIndex = railIndex(category);
        float targetX = menuX + RAIL_X - 3.0f;
        float targetY = menuY + RAIL_Y + selectedIndex * RAIL_STEP - 3.0f;
        if (!selectionInitialized) {
            selectionX = targetX;
            selectionY = targetY;
            selectionInitialized = true;
        } else {
            float factor = Math.min(1.0f, frameSeconds * 18.0f);
            selectionX += (targetX - selectionX) * factor;
            selectionY += (targetY - selectionY) * factor;
        }

        GuiPaint.outlinedRoundedRect(
            graphics,
            Math.round(selectionX),
            Math.round(selectionY),
            17,
            17,
            3,
            GuiPaint.SOFTNESS,
            GuiPaint.withAlpha(palette.guiRectColor(), 0.5f),
            accent
        );

        for (int i = 0; i < RAIL.length; i++) {
            int iconX = menuX + (int) RAIL_X;
            int iconY = menuY + (int) (RAIL_Y + i * RAIL_STEP);
            boolean selected = RAIL[i] == category;
            boolean hovered = GuiPaint.hovered(mouseX, mouseY, iconX - 3, iconY - 3, 17, 17);
            int color = selected ? accent : palette.descriptionColor();
            if (hovered && !selected) {
                color = GuiPaint.mix(color, palette.textColor(), 0.5f);
            }
            GuiPaint.icon(graphics, RAIL_ICONS[i], iconX, iconY, 11, color);
        }
    }

    private void drawCards(
        GuiGraphics graphics,
        List<FeatureCard> cards,
        int mouseX,
        int mouseY,
        ThemePalette palette,
        int accent,
        float frameSeconds,
        float scale
    ) {
        if (cards.isEmpty()) {
            return;
        }

        int[] columnHeights = new int[2];
        for (int i = 0; i < cards.size(); i++) {
            FeatureCard card = cards.get(i);
            card.layout(0, 0, COLUMN_WIDTH);
            int column = columnFor(i, cards.size());
            columnHeights[column] += card.height() + COLUMN_GAP_Y;
        }

        int visibleHeight = MENU_HEIGHT - 38;
        int maxColumnHeight = Math.max(columnHeights[0], columnHeights[1]);
        double maxScroll = Math.max(0, maxColumnHeight - visibleHeight);
        scroll = Math.max(-maxScroll, Math.min(0.0, scroll));
        smoothScroll += (scroll - smoothScroll) * Math.min(1.0f, frameSeconds * 18.0f);

        int scissorX0 = screenX(menuX + 33, scale);
        int scissorY0 = screenY(menuY + 28, scale);
        int scissorX1 = screenX(menuX + MENU_WIDTH, scale);
        int scissorY1 = screenY(menuY + MENU_HEIGHT, scale);
        graphics.enableScissor(scissorX0, scissorY0, scissorX1, scissorY1);

        int[] columnOffsets = new int[2];
        int startY = menuY + 42 + (int) Math.round(smoothScroll);
        for (int i = 0; i < cards.size(); i++) {
            FeatureCard card = cards.get(i);
            int column = columnFor(i, cards.size());
            int cardX = menuX + 42 + column * (COLUMN_WIDTH + COLUMN_GAP_X);
            int cardY = startY + columnOffsets[column];
            card.layout(cardX, cardY, COLUMN_WIDTH);
            card.render(graphics, mouseX, mouseY, palette, accent);
            columnOffsets[column] += card.height() + COLUMN_GAP_Y;
        }

        graphics.disableScissor();
    }

    private static int columnFor(int index, int size) {
        return (size - 1 - index) % 2;
    }

    private static int railIndex(FeatureCategory category) {
        for (int i = 0; i < RAIL.length; i++) {
            if (RAIL[i] == category) {
                return i;
            }
        }
        return 0;
    }

    private int screenX(float localX, float scale) {
        return Math.round(width / 2.0f + (localX - width / 2.0f) * scale);
    }

    private int screenY(float localY, float scale) {
        return Math.round(height / 2.0f + (localY - height / 2.0f) * scale);
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (closing) {
            return true;
        }
        double mouseX = event.x();
        double mouseY = event.y();
        int button = event.button();

        if (colorPicker != null) {
            boolean pickerHandled = colorPicker.mouseClicked(mouseX, mouseY, button);
            if (colorPicker.isClosed()) {
                colorPicker = null;
            }
            if (pickerHandled) {
                return true;
            }
        }

        if (button == 0 && GuiPaint.hovered(mouseX, mouseY, menuX, menuY, MENU_WIDTH, HEADER_HEIGHT)) {
            dragging = true;
            dragOffsetX = (int) (menuX - mouseX);
            dragOffsetY = (int) (menuY - mouseY);
            return true;
        }

        for (int i = 0; i < RAIL.length; i++) {
            int iconX = menuX + (int) RAIL_X;
            int iconY = menuY + (int) (RAIL_Y + i * RAIL_STEP);
            if (GuiPaint.hovered(mouseX, mouseY, iconX - 3, iconY - 3, 17, 17)) {
                if (category != RAIL[i]) {
                    category = RAIL[i];
                    scroll = 0;
                    smoothScroll = 0;
                    cancelBindings(null);
                    closeDropdowns();
                }
                return true;
            }
        }

        if (GuiPaint.hovered(mouseX, mouseY, menuX + 33, menuY + 28, MENU_WIDTH - 33, MENU_HEIGHT - 28)) {
            List<FeatureCard> cards = cardsByCategory.getOrDefault(category, EMPTY_CARDS);
            for (int i = 0; i < cards.size(); i++) {
                FeatureCard card = cards.get(i);
                if (card.isHover(mouseX, mouseY)) {
                    cancelBindings(card);
                    if (card.mouseClicked(mouseX, mouseY, button)) {
                        return true;
                    }
                }
            }
            cancelBindings(null);
            closeDropdowns();
        }
        return super.mouseClicked(event, doubleClick);
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent event) {
        if (colorPicker != null && colorPicker.mouseReleased(event.x(), event.y(), event.button())) {
            return true;
        }
        if (dragging && event.button() == 0) {
            dragging = false;
            return true;
        }
        List<FeatureCard> cards = cardsByCategory.getOrDefault(category, EMPTY_CARDS);
        for (int i = 0; i < cards.size(); i++) {
            cards.get(i).mouseReleased();
        }
        return super.mouseReleased(event);
    }

    @Override
    public boolean mouseDragged(MouseButtonEvent event, double deltaX, double deltaY) {
        if (colorPicker != null && colorPicker.mouseDragged(event.x(), event.y())) {
            return true;
        }
        if (dragging && event.button() == 0) {
            double mouseX = event.x();
            double mouseY = event.y();
            customX = (int) Math.max(0, Math.min(mouseX + dragOffsetX, width - MENU_WIDTH));
            customY = (int) Math.max(0, Math.min(mouseY + dragOffsetY, height - MENU_HEIGHT));

            int centerX = (width - MENU_WIDTH) / 2;
            int centerY = (height - MENU_HEIGHT) / 2;
            if (Math.abs(customX - centerX) <= 3) {
                customX = centerX;
            }
            if (Math.abs(customY - centerY) <= 3) {
                customY = centerY;
            }
            return true;
        }

        List<FeatureCard> cards = cardsByCategory.getOrDefault(category, EMPTY_CARDS);
        for (int i = 0; i < cards.size(); i++) {
            if (cards.get(i).mouseDragged(event.x(), event.y())) {
                return true;
            }
        }
        return super.mouseDragged(event, deltaX, deltaY);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontal, double vertical) {
        if (colorPicker != null && colorPicker.mouseScrolled(mouseX, mouseY, vertical)) {
            return true;
        }
        if (GuiPaint.hovered(mouseX, mouseY, menuX + 33, menuY + 28, MENU_WIDTH - 33, MENU_HEIGHT - 28)) {
            scroll += vertical * 20.0;
            return true;
        }
        return super.mouseScrolled(mouseX, mouseY, horizontal, vertical);
    }

    @Override
    public boolean charTyped(CharacterEvent event) {
        if (colorPicker != null && colorPicker.charTyped(event.codepoint())) {
            return true;
        }
        return super.charTyped(event);
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        if (colorPicker != null && colorPicker.keyPressed(event)) {
            return true;
        }
        List<FeatureCard> cards = cardsByCategory.getOrDefault(category, EMPTY_CARDS);
        for (int i = 0; i < cards.size(); i++) {
            if (cards.get(i).keyPressed(event.key())) {
                return true;
            }
        }
        if (event.key() == GLFW.GLFW_KEY_ESCAPE) {
            if (colorPicker != null) {
                colorPicker = null;
                return true;
            }
            onClose();
            return true;
        }
        return super.keyPressed(event);
    }

    @Override
    public void onClose() {
        if (!closing) {
            closing = true;
            closingAt = System.nanoTime();
        }
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    private void closeDropdowns() {
        for (List<FeatureCard> cards : cardsByCategory.values()) {
            for (int i = 0; i < cards.size(); i++) {
                cards.get(i).closeDropdowns();
            }
        }
    }

    private void cancelBindings(FeatureCard except) {
        for (List<FeatureCard> cards : cardsByCategory.values()) {
            for (int i = 0; i < cards.size(); i++) {
                FeatureCard card = cards.get(i);
                if (card != except) {
                    card.cancelBinding();
                }
            }
        }
    }

    private void openColorPicker(Setting<?> setting, int index, double mouseX, double mouseY) {
        ColorTarget target;
        if (setting.type() == SettingType.COLOR) {
            @SuppressWarnings("unchecked")
            Setting<Integer> colorSetting = (Setting<Integer>) setting;
            target = new ColorTarget() {
                @Override
                public int color() {
                    return colorSetting.value();
                }

                @Override
                public void color(int argb) {
                    colorSetting.set(argb);
                }
            };
        } else if (setting.type() == SettingType.MULTI_COLOR) {
            @SuppressWarnings("unchecked")
            Setting<MultiColor> multiSetting = (Setting<MultiColor>) setting;
            target = new ColorTarget() {
                @Override
                public int color() {
                    int[] values = multiSetting.value().toArray();
                    return values[Math.max(0, Math.min(index, values.length - 1))];
                }

                @Override
                public void color(int argb) {
                    int[] values = multiSetting.value().toArray();
                    values[Math.max(0, Math.min(index, values.length - 1))] = argb;
                    multiSetting.set(MultiColor.of(values));
                }
            };
        } else {
            return;
        }

        int pickerX = (int) Math.max(0, Math.min(mouseX + 10, width - ColorPickerGeometry.WIDTH));
        int pickerY = (int) Math.max(0, Math.min(mouseY + 10, height - ColorPickerGeometry.INITIAL_HEIGHT));
        colorPicker = new ColorPickerWindow(target, pickerX, pickerY, context.localization());
    }

    private static float clamp01(float value) {
        return Math.max(0.0f, Math.min(1.0f, value));
    }

    private static float easeOut(float value) {
        float inverse = 1.0f - value;
        return 1.0f - inverse * inverse;
    }
}

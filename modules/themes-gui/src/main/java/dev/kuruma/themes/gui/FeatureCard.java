package dev.kuruma.themes.gui;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureBindings;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.input.KeyNames;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.render.KurumaRender;
import dev.kuruma.render.text.KurumaFonts;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Feature card rendered by the default GUI theme.
 */
final class FeatureCard {
    private static final Identifier ARROW_ICON = Identifier.fromNamespaceAndPath(
        "kuruma_themes_gui",
        "textures/gui/arrow.png"
    );
    private static final Identifier CHECK_ICON = Identifier.fromNamespaceAndPath(
        "kuruma_themes_gui",
        "textures/gui/check.png"
    );
    private static final float IDLE_SCALE = 0.95f;
    private static final float HOVER_SCALE = 1.0f;
    private static final float HOVER_RATE = 14.0f;
    private static final float OUTLINE_ALPHA = 0.56f;

    private final Feature feature;
    private final FeatureCatalog catalog;
    private final FeatureBindings bindings;
    private final LocalizationService localization;
    private final List<SettingRow> rows = new ArrayList<>();
    private final boolean showEnable;
    private final int baseHeight;
    private final String name;
    private final String enableLabel;
    private final String descriptionKey;

    private int x;
    private int y;
    private int width;
    private int height;
    private boolean collapsed;
    private boolean binding;
    private float hoverProgress;
    private int bindKeyCache = Integer.MIN_VALUE;
    private boolean bindBindingCache;
    private String bindLabelCache = "";
    private float bindLabelWidth;

    FeatureCard(
        Feature feature,
        FeatureCatalog catalog,
        FeatureBindings bindings,
        LocalizationService localization,
        ColorClickHandler colorClickHandler
    ) {
        this.feature = Objects.requireNonNull(feature, "feature");
        this.catalog = Objects.requireNonNull(catalog, "catalog");
        this.bindings = Objects.requireNonNull(bindings, "bindings");
        this.localization = Objects.requireNonNull(localization, "localization");
        this.showEnable = feature.showEnable();
        this.baseHeight = showEnable ? 46 : 28;
        this.collapsed = showEnable && !feature.settings().isEmpty();
        this.name = localization.get(feature.nameKey());
        this.enableLabel = localization.get("module.setting.enable");
        this.descriptionKey = feature.descriptionKey();

        List<Setting<?>> settings = feature.settings();
        for (int i = 0; i < settings.size(); i++) {
            Setting<?> setting = settings.get(i);
            String base = "setting." + feature.id() + "." + setting.id();
            rows.add(new SettingRow(
                setting,
                localization.get(base + ".name"),
                base + ".desc",
                localization,
                colorClickHandler
            ));
        }
    }

    Feature feature() {
        return feature;
    }

    int height() {
        return height;
    }

    int width() {
        return width;
    }

    int x() {
        return x;
    }

    int y() {
        return y;
    }

    void layout(int x, int y, int width) {
        this.x = x;
        this.y = y;
        this.width = width;

        int settingsHeight = 0;
        int offset = y + baseHeight - 4;
        for (int i = 0; i < rows.size(); i++) {
            SettingRow row = rows.get(i);
            if (!row.setting().isVisible()) {
                continue;
            }
            row.position(x, offset, width);
            offset += row.height();
            settingsHeight += row.height();
        }
        this.height = baseHeight + (collapsed ? 0 : settingsHeight);
    }

    void render(
        GuiGraphics graphics,
        int mouseX,
        int mouseY,
        ThemePalette palette,
        int accent,
        float frameSeconds
    ) {
        boolean enabled = catalog.isEnabled(feature.id());
        updateHover(mouseX, mouseY, frameSeconds);
        float scale = IDLE_SCALE + (HOVER_SCALE - IDLE_SCALE) * hoverProgress;
        boolean scaled = scale != 1.0f;
        if (scaled) {
            float centerX = x + width / 2.0f;
            float centerY = y + height / 2.0f;
            graphics.pose().pushMatrix();
            graphics.pose().translate(centerX, centerY);
            graphics.pose().scale(scale, scale);
            graphics.pose().translate(-centerX, -centerY);
        }
        int outline = enabled ? accent : GuiPaint.withAlpha(palette.outlineColor(), OUTLINE_ALPHA);
        GuiPaint.outlinedRoundedRect(
            graphics,
            x,
            y,
            width,
            height,
            5,
            GuiPaint.SOFTNESS,
            palette.mainGuiColor(),
            outline
        );
        KurumaRender.roundedRect(graphics, x, y, width, 18, 5, GuiPaint.SOFTNESS, palette.guiRectColor2());

        if (showEnable && !rows.isEmpty()) {
            float rotation = collapsed ? 90.0f : 0.0f;
            graphics.pose().pushMatrix();
            graphics.pose().translate(x + 9.0f, y + 9.0f);
            graphics.pose().rotate((float) Math.toRadians(rotation));
            graphics.pose().translate(-(x + 9.0f), -(y + 9.0f));
            GuiPaint.icon(graphics, ARROW_ICON, x + 4, y + 4, 10, palette.descriptionColor());
            graphics.pose().popMatrix();
        }

        int nameX = showEnable && !rows.isEmpty() ? x + 18 : x + 9;
        GuiPaint.text(graphics, name, nameX, y + 5, palette.textColor(), 14);

        if (showEnable && feature.bindable()) {
            refreshBindLabel();
            String label = bindLabelCache;
            float labelWidth = bindLabelWidth;
            float boxX = x + width - labelWidth - 15.0f;
            float boxY = y + 4.5f;
            GuiPaint.outlinedRoundedRect(
                graphics,
                boxX,
                boxY,
                labelWidth + 6.0f,
                9.0f,
                2,
                GuiPaint.SOFTNESS,
                palette.guiRectColor(),
                palette.outlineColor()
            );
            GuiPaint.text(
                graphics,
                label,
                Math.round(x + width - 12.0f - labelWidth),
                y + 5,
                binding ? accent : palette.descriptionColor(),
                12
            );
        }

        if (showEnable) {
            GuiPaint.text(
                graphics,
                enableLabel,
                x + 9,
                y + 30,
                palette.textColor(),
                14
            );
            int boxX = x + width - 16;
            int boxY = y + 27;
            GuiPaint.outlinedRoundedRect(
                graphics,
                boxX,
                boxY,
                8,
                8,
                2,
                0.5f,
                enabled ? accent : palette.guiRectColor(),
                enabled ? accent : palette.outlineColor()
            );
            if (enabled) {
                GuiPaint.icon(graphics, CHECK_ICON, boxX + 2, boxY + 2, 4, 0xFFFFFFFF);
            }
        }

        if (collapsed) {
            if (scaled) {
                graphics.pose().popMatrix();
            }
            return;
        }
        for (int i = 0; i < rows.size(); i++) {
            SettingRow row = rows.get(i);
            if (row.setting().isVisible()) {
                row.render(graphics, mouseX, mouseY, palette, accent);
            }
        }
        if (scaled) {
            graphics.pose().popMatrix();
        }
    }

    /**
     * Eases the card towards Soup's idle {@code 0.95} or hovered {@code 1.0} scale.
     */
    private void updateHover(int mouseX, int mouseY, float frameSeconds) {
        float target = isHover(mouseX, mouseY) ? 1.0f : 0.0f;
        if (hoverProgress == target) {
            return;
        }
        float step = Math.min(1.0f, Math.max(0.0f, frameSeconds) * HOVER_RATE);
        hoverProgress += (target - hoverProgress) * step;
        if (Math.abs(target - hoverProgress) <= 0.002f) {
            hoverProgress = target;
        }
    }

    boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (showEnable && feature.bindable() && bindButtonHovered(mouseX, mouseY)) {
            binding = !binding;
            return true;
        }
        if (binding) {
            bindings.setBind(feature.id(), button);
            binding = false;
            return true;
        }
        if (button != 0) {
            return false;
        }
        if (showEnable && !rows.isEmpty() && GuiPaint.hovered(mouseX, mouseY, x + 4, y + 4, 10, 10)) {
            collapsed = !collapsed;
            return true;
        }
        if (showEnable && GuiPaint.hovered(mouseX, mouseY, x + width - 18, y + 25, 20, 12)) {
            catalog.setEnabled(feature.id(), !catalog.isEnabled(feature.id()));
            return true;
        }
        if (collapsed) {
            return false;
        }
        for (int i = 0; i < rows.size(); i++) {
            SettingRow row = rows.get(i);
            if (row.setting().isVisible() && row.mouseClicked(mouseX, mouseY, button)) {
                return true;
            }
        }
        return false;
    }

    boolean mouseDragged(double mouseX, double mouseY) {
        if (collapsed) {
            return false;
        }
        for (int i = 0; i < rows.size(); i++) {
            SettingRow row = rows.get(i);
            if (row.setting().isVisible() && row.mouseDragged(mouseX, mouseY)) {
                return true;
            }
        }
        return false;
    }

    void mouseReleased() {
        for (int i = 0; i < rows.size(); i++) {
            rows.get(i).mouseReleased();
        }
    }

    void closeDropdowns() {
        for (int i = 0; i < rows.size(); i++) {
            rows.get(i).closeDropdown();
        }
    }

    void cancelBinding() {
        binding = false;
    }

    boolean keyPressed(KeyEvent event) {
        if (binding) {
            if (event.key() == GLFW.GLFW_KEY_ESCAPE) {
                bindings.clearBind(feature.id());
            } else {
                bindings.setBind(feature.id(), event.key());
            }
            binding = false;
            return true;
        }
        for (int i = 0; i < rows.size(); i++) {
            SettingRow row = rows.get(i);
            if (row.setting().isVisible() && row.keyPressed(event)) {
                return true;
            }
        }
        return false;
    }

    boolean charTyped(int codepoint) {
        if (collapsed) {
            return false;
        }
        for (int i = 0; i < rows.size(); i++) {
            SettingRow row = rows.get(i);
            if (row.setting().isVisible() && row.charTyped(codepoint)) {
                return true;
            }
        }
        return false;
    }

    boolean hasFocusedText() {
        for (int i = 0; i < rows.size(); i++) {
            if (rows.get(i).isEditing()) {
                return true;
            }
        }
        return false;
    }

    boolean textFieldHovered(double mouseX, double mouseY) {
        for (int i = 0; i < rows.size(); i++) {
            if (rows.get(i).isTextFieldHovered(mouseX, mouseY)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Commits every focused string row in this card.
     */
    void commitTextEdits() {
        for (int i = 0; i < rows.size(); i++) {
            rows.get(i).commitText();
        }
    }

    private void refreshBindLabel() {
        int key = bindings.bind(feature.id());
        if (key == bindKeyCache && binding == bindBindingCache) {
            return;
        }
        bindKeyCache = key;
        bindBindingCache = binding;
        String name = KeyNames.name(key);
        bindLabelCache = binding ? "(" + name + ") ..." : name;
        bindLabelWidth = KurumaFonts.width(bindLabelCache, 12);
    }

    private boolean bindButtonHovered(double mouseX, double mouseY) {
        refreshBindLabel();
        int boxX = Math.round(x + width - bindLabelWidth - 15.0f);
        int boxY = Math.round(y + 4.5f);
        int boxWidth = Math.round(bindLabelWidth + 6.0f);
        return GuiPaint.hovered(mouseX, mouseY, boxX, boxY, boxWidth, 9);
    }

    boolean isHover(double mouseX, double mouseY) {
        return GuiPaint.hovered(mouseX, mouseY, x, y, width, height);
    }

    String descriptionAt(double mouseX, double mouseY) {
        if (!isHover(mouseX, mouseY)) {
            return "";
        }
        if (!collapsed) {
            for (int i = 0; i < rows.size(); i++) {
                SettingRow row = rows.get(i);
                if (row.setting().isVisible() && row.isHover(mouseX, mouseY)) {
                    String description = translated(row.descriptionKey());
                    if (!description.isEmpty()) {
                        return description;
                    }
                }
            }
        }
        return translated(descriptionKey);
    }

    private String translated(String key) {
        String value = localization.get(key);
        return value == null || value.equals(key) ? "" : value;
    }

    boolean hasOpenDropdown() {
        for (int i = 0; i < rows.size(); i++) {
            if (rows.get(i).isDropdownOpen()) {
                return true;
            }
        }
        return false;
    }
}

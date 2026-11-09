package dev.kuruma.themes.gui;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.render.KurumaRender;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.Identifier;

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

    private final Feature feature;
    private final FeatureCatalog catalog;
    private final List<SettingRow> rows = new ArrayList<>();
    private final boolean showEnable;
    private final int baseHeight;
    private final String name;
    private final String enableLabel;

    private int x;
    private int y;
    private int width;
    private int height;
    private boolean collapsed;

    FeatureCard(
        Feature feature,
        FeatureCatalog catalog,
        LocalizationService localization,
        ColorClickHandler colorClickHandler
    ) {
        this.feature = Objects.requireNonNull(feature, "feature");
        this.catalog = Objects.requireNonNull(catalog, "catalog");
        this.showEnable = feature.showEnable();
        this.baseHeight = showEnable ? 46 : 28;
        this.collapsed = showEnable && !feature.settings().isEmpty();
        this.name = localization.get(feature.nameKey());
        this.enableLabel = localization.get("module.setting.enable");

        List<Setting<?>> settings = feature.settings();
        for (int i = 0; i < settings.size(); i++) {
            Setting<?> setting = settings.get(i);
            String key = "setting." + feature.id() + "." + setting.id() + ".name";
            rows.add(new SettingRow(setting, localization.get(key), localization, colorClickHandler));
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
        int accent
    ) {
        boolean enabled = catalog.isEnabled(feature.id());
        int outline = enabled ? accent : palette.outlineColor();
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
            return;
        }
        for (int i = 0; i < rows.size(); i++) {
            SettingRow row = rows.get(i);
            if (row.setting().isVisible()) {
                row.render(graphics, mouseX, mouseY, palette, accent);
            }
        }
    }

    boolean mouseClicked(double mouseX, double mouseY, int button) {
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

    boolean keyPressed(int key) {
        for (int i = 0; i < rows.size(); i++) {
            SettingRow row = rows.get(i);
            if (row.setting().isVisible() && row.keyPressed(key)) {
                return true;
            }
        }
        return false;
    }

    boolean isHover(double mouseX, double mouseY) {
        return GuiPaint.hovered(mouseX, mouseY, x, y, width, height);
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

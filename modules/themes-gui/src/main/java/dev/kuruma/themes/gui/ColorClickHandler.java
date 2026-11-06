package dev.kuruma.themes.gui;

import dev.kuruma.api.setting.Setting;

/**
 * Callback invoked when a color or multi-color swatch is clicked.
 */
@FunctionalInterface
interface ColorClickHandler {
    /**
     * Opens the color editor for a setting.
     *
     * @param setting  color or multi-color setting
     * @param index    color index for multi-color settings, or {@code -1}
     * @param mouseX   click X in GUI coordinates
     * @param mouseY   click Y in GUI coordinates
     */
    void open(Setting<?> setting, int index, double mouseX, double mouseY);
}

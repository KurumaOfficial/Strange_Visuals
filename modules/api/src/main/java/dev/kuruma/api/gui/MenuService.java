package dev.kuruma.api.gui;

/**
 * Opens the Kuruma feature menu without depending on the core module.
 */
public interface MenuService {
    /**
     * Opens the first registered GUI theme.
     *
     * @return {@code true} when a menu screen was opened
     */
    boolean openMenu();
}

package dev.kuruma.api.gui;

/** A screen that can restore the menu state after a theme switch. */
public interface MenuStateCarrier {

    MenuState captureState();

    void restoreState(MenuState state);
}

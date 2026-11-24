package dev.kuruma.gui.style1;

import dev.kuruma.api.client.Sounds.InterfaceEvent;

/** What a row may ask of the menu around it. */
interface MenuHost {

    /** Makes {@code dropdown} the one open dropdown, closing any other. */
    void openDropdown(Dropdown dropdown);

    void closeDropdown(Dropdown dropdown);

    /** Opens the colour picker for {@code target} near the pointer, or closes it if it is open. */
    void toggleColorPicker(ColorTarget target, double mouseX, double mouseY);

    /** Opens the window of {@code group} near the pointer, or closes it if it is open. */
    void toggleGroupWindow(dev.kuruma.api.setting.GroupSetting group, double mouseX, double mouseY);

    /** Whether the window of {@code group} is open. */
    boolean groupOpen(dev.kuruma.api.setting.GroupSetting group);

    /** Opens the window of a theme-per-item setting near the pointer, or closes it if it is open. */
    void toggleItemThemes(dev.kuruma.api.setting.ItemThemesSetting setting, double mouseX, double mouseY);

    /** Whether the window of {@code setting} is open. */
    boolean itemThemesOpen(dev.kuruma.api.setting.ItemThemesSetting setting);

    boolean interfaceSound(InterfaceEvent event);

    boolean interfaceProfileActive();

    /** Plays one of the client's sounds, as the reference's menu does on clicks. */
    void sound(String name, float volume, float pitch);

    default void sound(String name) {
        sound(name, 1, 1);
    }

    /** What the menu keeps between launches: which cards are open. */
    dev.kuruma.api.gui.MenuMemory memory();

    /** Whether the menu is being dragged; moving parts then follow without easing. */
    boolean dragging();
}

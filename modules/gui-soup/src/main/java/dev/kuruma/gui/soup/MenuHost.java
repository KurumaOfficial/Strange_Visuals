package dev.kuruma.gui.soup;

import dev.kuruma.api.setting.ColorSetting;

/** What a row may ask of the menu around it. */
interface MenuHost {

    /** Makes {@code dropdown} the one open dropdown, closing any other. */
    void openDropdown(Dropdown dropdown);

    void closeDropdown(Dropdown dropdown);

    /** Opens the colour picker for {@code setting} near the pointer, or closes it if it is open. */
    void toggleColorPicker(ColorSetting setting, double mouseX, double mouseY);

    /** Opens the window of {@code group} near the pointer, or closes it if it is open. */
    void toggleGroupWindow(dev.kuruma.api.setting.GroupSetting group, double mouseX, double mouseY);

    /** Whether the window of {@code group} is open. */
    boolean groupOpen(dev.kuruma.api.setting.GroupSetting group);

    /** Whether the menu is being dragged; moving parts then follow without easing. */
    boolean dragging();
}

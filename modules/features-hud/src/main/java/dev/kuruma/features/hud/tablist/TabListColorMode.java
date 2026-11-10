package dev.kuruma.features.hud.tablist;

import dev.kuruma.api.localization.Translatable;

/**
 * Friend background color selection for the tab list.
 */
enum TabListColorMode implements Translatable {
    SYNC("sync"),
    CUSTOM("custom");

    private final String id;

    TabListColorMode(String id) {
        this.id = id;
    }

    @Override
    public String translationKey() {
        return "setting.tablist.friendcolormode." + id + ".name";
    }
}

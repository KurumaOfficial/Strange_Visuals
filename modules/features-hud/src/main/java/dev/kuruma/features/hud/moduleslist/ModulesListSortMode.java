package dev.kuruma.features.hud.moduleslist;

import dev.kuruma.api.localization.Translatable;

/**
 * ModulesList sort modes in Soup order.
 */
enum ModulesListSortMode implements Translatable {
    LENGTH("length"),
    SETTINGS_COUNT("settings_count");

    private final String key;

    ModulesListSortMode(String name) {
        this.key = "setting.moduleslist.sortmode." + name;
    }

    @Override
    public String translationKey() {
        return key;
    }
}

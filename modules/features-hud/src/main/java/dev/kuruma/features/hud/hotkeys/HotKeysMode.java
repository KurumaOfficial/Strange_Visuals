package dev.kuruma.features.hud.hotkeys;

import dev.kuruma.api.localization.Translatable;

/**
 * Soup HotKeys display filter.
 */
enum HotKeysMode implements Translatable {
    ACTIVE("active"),
    ALL("all");

    private final String id;

    HotKeysMode(String id) {
        this.id = id;
    }

    @Override
    public String translationKey() {
        return "setting.hotkeys.mode." + id + ".name";
    }
}

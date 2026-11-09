package dev.kuruma.features.client.nameprotect;

import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.Settings;

import java.util.List;

/**
 * Typed settings owned by the NameProtect feature.
 *
 * <p>Mirrors Soup's {@code NameProtect} module: a 16-character replacement name and friend-name
 * replacement enabled by default.</p>
 */
final class NameProtectSettings {
    private final Setting<String> name;
    private final Setting<Boolean> friends;
    private final List<Setting<?>> all;

    NameProtectSettings() {
        this.name = Settings.string("name", "Protect", 16);
        this.friends = Settings.bool("friends", true);
        this.all = List.of(name, friends);
    }

    List<Setting<?>> all() {
        return all;
    }

    String name() {
        return name.value();
    }

    boolean friends() {
        return friends.value();
    }
}

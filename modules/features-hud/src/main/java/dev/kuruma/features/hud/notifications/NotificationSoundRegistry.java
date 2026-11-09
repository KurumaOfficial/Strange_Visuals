package dev.kuruma.features.hud.notifications;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;

/**
 * Registers the Soup module-toggle notification sounds.
 */
final class NotificationSoundRegistry {
    private static boolean registered;

    private NotificationSoundRegistry() {
    }

    static void register() {
        if (registered) {
            return;
        }
        for (NotificationSound sound : NotificationSound.values()) {
            Registry.register(
                BuiltInRegistries.SOUND_EVENT,
                sound.soundEvent().location(),
                sound.soundEvent()
            );
        }
        registered = true;
    }
}

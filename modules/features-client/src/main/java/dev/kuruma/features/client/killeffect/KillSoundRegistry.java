package dev.kuruma.features.client.killeffect;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;

/**
 * Registers the ported Soup kill-sound events.
 */
final class KillSoundRegistry {
    private static boolean registered;

    private KillSoundRegistry() {
    }

    static void register() {
        if (registered) {
            return;
        }
        for (KillSoundType type : KillSoundType.values()) {
            Registry.register(
                BuiltInRegistries.SOUND_EVENT,
                type.soundEvent().location(),
                type.soundEvent()
            );
        }
        registered = true;
    }
}

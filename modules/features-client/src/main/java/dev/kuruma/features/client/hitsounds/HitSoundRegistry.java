package dev.kuruma.features.client.hitsounds;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;

/**
 * Registers the Soup hit-sound events.
 */
final class HitSoundRegistry {
    private static boolean registered;

    private HitSoundRegistry() {
    }

    static void register() {
        if (registered) {
            return;
        }
        for (HitSoundType type : HitSoundType.values()) {
            Registry.register(
                BuiltInRegistries.SOUND_EVENT,
                type.soundEvent().location(),
                type.soundEvent()
            );
        }
        registered = true;
    }
}

package dev.kuruma.features.hud.notifications;

import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

/**
 * Soup module-toggle notification sounds.
 */
enum NotificationSound {
    ENABLE("module_enable"),
    DISABLE("module_disable");

    private final String path;
    private final SoundEvent soundEvent;

    NotificationSound(String path) {
        this.path = path;
        this.soundEvent = SoundEvent.createVariableRangeEvent(
            Identifier.fromNamespaceAndPath("minecraft", path)
        );
    }

    String path() {
        return path;
    }

    SoundEvent soundEvent() {
        return soundEvent;
    }
}

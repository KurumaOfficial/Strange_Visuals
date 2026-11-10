package dev.kuruma.features.hud.trinket;

import dev.kuruma.api.localization.Translatable;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

/**
 * Soup trinket bounce sounds.
 *
 * <p>The sound assets and {@code minecraft:} entries are already shipped by the HitSounds port;
 * this enum recreates the same sound events for local playback.</p>
 */
enum TrinketSoundType implements Translatable {
    DEFAULT("default", "trinket_hit"),
    EIGHT_BIT("8bit", "8bit"),
    GLASS("glass", "glass"),
    DRUM_BASS("drumbass", "drum_bass"),
    AIM_BOOSTER("aimbooster", "aimbooster_hit"),
    PLASTIC("plastic", "plastic_ball"),
    BLIP("blip", "blip"),
    POP("pop", "pop");

    private final String id;
    private final SoundEvent soundEvent;

    TrinketSoundType(String id, String soundId) {
        this.id = id;
        this.soundEvent = SoundEvent.createVariableRangeEvent(
            Identifier.fromNamespaceAndPath("minecraft", soundId)
        );
    }

    SoundEvent soundEvent() {
        return soundEvent;
    }

    @Override
    public String translationKey() {
        return "setting.trinket.soundtype." + id + ".name";
    }
}

package dev.kuruma.features.client.hitsounds;

import dev.kuruma.api.localization.Translatable;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

/**
 * Soup hit-sound palette.
 *
 * <p>Sound events are created with the same {@code minecraft:} identifiers as Soup; registration
 * happens once from the feature's {@code onRegister}.</p>
 */
enum HitSoundType implements Translatable {
    HIT("hit", "trinket_hit"),
    EIGHT_BIT("8bit", "8bit"),
    GLASS("glass", "glass"),
    DRUM_BASS("drum_bass", "drum_bass"),
    AIMBOOSTER("aimbooster", "aimbooster_hit"),
    PLASTIC("plastic", "plastic_ball"),
    BLIP("blip", "blip"),
    POP("pop", "pop"),
    BELL("bell", "bell"),
    BONK("bonk", "bonk"),
    BUBBLE("bubble", "bubble"),
    GET("get", "get"),
    MAGIC_POK("magic_pok", "magic_pok"),
    OFF("off", "off"),
    ON("on", "on"),
    SQUISH("squish", "squish");

    private final String translationKey;
    private final SoundEvent soundEvent;

    HitSoundType(String id, String soundId) {
        this.translationKey = "setting.hitsounds.soundtype." + id + ".name";
        this.soundEvent = SoundEvent.createVariableRangeEvent(
            Identifier.fromNamespaceAndPath("minecraft", soundId)
        );
    }

    @Override
    public String translationKey() {
        return translationKey;
    }

    SoundEvent soundEvent() {
        return soundEvent;
    }
}

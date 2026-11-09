package dev.kuruma.features.client.killeffect;

import dev.kuruma.api.localization.Translatable;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

/**
 * Ported Soup kill sounds.
 *
 * <p>The identifiers keep Soup's {@code minecraft:kill_sounds/*} namespace so the existing
 * {@code assets/minecraft/sounds.json} and sound assets are reused.</p>
 */
public enum KillSoundType implements Translatable {
    ABMISS("abmiss"),
    CRITOW("critow"),
    FINAL_BLINK("final_blink"),
    FINAL_POK("final_pok"),
    NEPTUNE("neptune"),
    RUST_HEADSHOT("rust_headshot"),
    WHII("whii");

    private final String id;
    private final SoundEvent soundEvent;

    KillSoundType(String id) {
        this.id = id;
        this.soundEvent = SoundEvent.createVariableRangeEvent(
            Identifier.fromNamespaceAndPath("minecraft", path(id))
        );
    }

    /**
     * Returns the sound path inside the {@code minecraft} namespace.
     *
     * @return sound path without the namespace
     */
    public String path() {
        return path(id);
    }

    private static String path(String id) {
        return "kill_sounds/" + id;
    }

    /**
     * Returns the registered sound event.
     *
     * @return sound event
     */
    public SoundEvent soundEvent() {
        return soundEvent;
    }

    /**
     * Returns the namespaced sound identifier.
     *
     * @return sound identifier
     */
    public Identifier location() {
        return soundEvent.location();
    }

    @Override
    public String translationKey() {
        return "setting.killeffect.soundtype." + id + ".name";
    }
}

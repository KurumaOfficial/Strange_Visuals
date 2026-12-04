package dev.kuruma.core.client;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.OverrideSlots.InterfaceSounds;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.client.Sounds;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Plays the client's sounds through the world, at the player; those that are not placed in the world (a recording of a scene,
 * the weather) as {@link #flat} and {@link FadingLoop}, the one place that sets their properties; its WAV sounds straight to the
 * system.
 */
public final class ClientSounds implements Sounds {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/sounds");
    /** {@code -Dkuruma.logsounds=true}: every world sound the client asks for is written to the log (a check without an audio device). */
    private static final boolean LOG_PLAYS = Boolean.getBoolean("kuruma.logsounds");

    private final Overrides overrides;
    private final Map<String, SoundEvent> events = new HashMap<>();
    private final WavPlayer wav = new WavPlayer();

    public ClientSounds(Overrides overrides) {
        this.overrides = overrides;
    }

    @Override
    public boolean interfaceProfileActive() {
        return overrides.get(OverrideSlots.INTERFACE_SOUNDS) != null;
    }

    @Override
    public boolean playInterface(InterfaceEvent cue) {
        InterfaceSounds profile = overrides.get(OverrideSlots.INTERFACE_SOUNDS);
        if (profile == null) {
            return false;
        }
        if (profile.volume() > 0 && profile.events().contains(cue)) {
            Minecraft.getInstance().getSoundManager().play(SimpleSoundInstance.forUI(event(sample(cue)), 1.0f,
                profile.volume()));
        }
        return true;
    }

    static String sample(InterfaceEvent cue) {
        return switch (cue) {
            case MENU_OPEN -> "gui_open";
            case MENU_CLOSE -> "gui_close";
            case MODULE_ENABLE, FRIEND_ADD -> "module_enable";
            case MODULE_DISABLE, FRIEND_REMOVE -> "module_disable";
            case GROUP_OPEN -> "click";
            case FAVOURITE_ADD -> "get";
            case CATEGORY_SWITCH -> "change_category";
            case TOGGLE_ON -> "turn_on_click";
            case TOGGLE_OFF -> "turn_off_click";
        };
    }

    @Override
    public void playWav(String name, float volumePercent) {
        wav.playResource(name, volumePercent);
    }

    @Override
    public void playWavFile(java.nio.file.Path file, float volumePercent) {
        wav.playFile(file, volumePercent);
    }

    @Override
    public void play(String name, float volume, float pitch) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level == null || minecraft.player == null) {
            return;
        }
        if (LOG_PLAYS) {
            LOGGER.info("playing sound '{}' volume {} pitch {}", name, volume, pitch);
        }
        minecraft.level.playSound(minecraft.player, minecraft.player.blockPosition(), event(name), SoundSource.BLOCKS,
            volume, pitch);
    }

    @Override
    public void playFlat(String event, SoundSource category, float volume, float pitch) {
        Minecraft.getInstance().getSoundManager().play(flat(event, category, volume, pitch));
    }

    /** The sound {@link #playFlat} plays: relative, without attenuation, from no point, once. */
    static SimpleSoundInstance flat(String event, SoundSource category, float volume, float pitch) {
        return new SimpleSoundInstance(Identifier.fromNamespaceAndPath("kuruma", event), category, volume, pitch,
            RandomSource.create(), false, 0, SoundInstance.Attenuation.NONE, 0.0, 0.0, 0.0, true);
    }

    @Override
    public Loop loop(String event, SoundSource category, float volume) {
        FadingLoop loop = new FadingLoop(event, category, volume);
        Minecraft.getInstance().getSoundManager().play(loop);
        return loop;
    }

    private SoundEvent event(String name) {
        return events.computeIfAbsent(name,
            key -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("kuruma", key)));
    }
}

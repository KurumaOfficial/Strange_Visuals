package dev.kuruma.menu.screens.style8;

import dev.kuruma.api.client.Sounds;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The sounds of style 8's start screens, played through the client's one sound service ({@link Sounds}, ADR-0352).
 * Only the server list's opening sound so far (ADR-0391).
 */
final class Style8Sounds {

    /** The server list's opening sound: an event of the client's namespace, {@code sounds.json} in the hooks module. */
    static final String OPEN = "style8/open";
    /** Its pitch; the volume is the game's master slider at full. */
    static final float OPEN_PITCH = 0.9f;
    static final float OPEN_VOLUME = 1.0f;

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/sounds");

    private Style8Sounds() {
    }

    /**
     * The server list has been opened: plays its sound once, not placed in the world, in the master category, as a
     * sound of the game's interface. The journal records the request (the game's sound engine is silent when it has no
     * device, so it is the only trace there then).
     */
    static void serverListOpened(Sounds sounds) {
        sounds.playFlat(OPEN, SoundSource.MASTER, OPEN_VOLUME, OPEN_PITCH);
        LOGGER.info("Style 8 server list opened: playing sound '{}' (master, volume {}, pitch {})", OPEN, OPEN_VOLUME,
            OPEN_PITCH);
    }

    /** Whether the game's sound manager has the event (its {@code sounds.json} was read), written to the journal. */
    static boolean logKnown(SoundManager manager) {
        boolean known = manager.getSoundEvent(Identifier.fromNamespaceAndPath("kuruma", OPEN)) != null;
        LOGGER.info("Style 8 server list: the sound manager knows '{}': {}", OPEN, known);
        return known;
    }
}

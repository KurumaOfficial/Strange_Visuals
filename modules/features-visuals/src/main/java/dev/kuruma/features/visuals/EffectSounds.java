package dev.kuruma.features.visuals;

import dev.kuruma.api.client.Sounds;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;

/**
 * The sounds of the sixth style's kill effects: whether they play at all, how loud, and the client's own files
 * ({@code sounds.json} events of the client's namespace) beside the game's. One object for every effect of the variant,
 * so the two settings (ADR-0315) reach every sound the same way. Main thread only: the settings are written from the
 * feature's tick and from the kill event it handles (the attack dispatcher checks each tick), and read by the effects'
 * tick and render, all on the game's thread, so the fields are plain ones (a {@code volatile} would suggest a thread
 * that is not there; code that plays from another thread must hop to the game's thread first).
 */
final class EffectSounds {

    /** Where a scene's sounds come from. */
    enum Source { FILES, VANILLA }

    /** Farther than this a file's sound is at its quietest; the effects stand no farther than 20 blocks anyway. */
    static final double FAR = 20.0;
    static final float FAR_GAIN = 0.45f;
    static final double NEAR = 6.0;

    /** The client's sound service, for the effects' own files ({@link #bind}); until then they are silent. */
    private Sounds files;
    private boolean enabled = true;
    private float volume = 1.0f;
    private Source source = Source.FILES;

    /** Gives the effects the client's sound service, which builds the sounds of their files (ADR-0352). */
    void bind(Sounds sounds) {
        this.files = sounds;
    }

    void configure(boolean enabled, float volume, Source source) {
        this.enabled = enabled;
        this.volume = volume;
        this.source = source;
    }

    boolean files() {
        return source == Source.FILES;
    }

    /** A game sound at a point, if sounds are on, at the setting's volume. */
    void play(ClientLevel level, double x, double y, double z, SoundEvent event, SoundSource category, float gain,
              float pitch) {
        if (enabled && level != null) {
            level.playLocalSound(x, y, z, event, category, gain * volume, pitch, false);
        }
    }

    /**
     * One of the client's own files by its event name. The files are stereo and carry their own panning, so the sound is
     * not placed in the world: it is quieter the farther the point is from the player instead ({@link #distanceGain}).
     */
    void playFile(String event, double x, double y, double z, float gain, float pitch) {
        if (!enabled) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null) {
            return;
        }
        playFile(event, gain, pitch, minecraft.player.distanceToSqr(x, y, z));
    }

    /** {@link #playFile} for a point {@code distanceSquared} from the player: the part that does not look at the game. */
    void playFile(String event, float gain, float pitch, double distanceSquared) {
        if (!enabled || files == null) {
            return;
        }
        float scaled = gain * volume * distanceGain(distanceSquared);
        if (scaled <= 0.0f) {
            return;
        }
        files.playFlat(event, SoundSource.PLAYERS, scaled, pitch);
    }

    /** 1 up to {@value #NEAR} blocks, falling in a line to {@value #FAR_GAIN} at {@value #FAR} blocks and beyond. */
    static float distanceGain(double distanceSquared) {
        double distance = Math.sqrt(distanceSquared);
        if (distance <= NEAR) {
            return 1.0f;
        }
        double k = Math.min(1.0, (distance - NEAR) / (FAR - NEAR));
        return (float) (1.0 - k * (1.0 - FAR_GAIN));
    }
}

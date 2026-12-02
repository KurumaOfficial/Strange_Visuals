package dev.kuruma.features.world;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;

/**
 * The ambient loop of the weather the client shows (ADR-0317): a downpour, the storm and snow, each with its recording,
 * and the quieter downpour recording while the player stands under a roof. One loop at a time; it fades in and out over about
 * a second when the weather or the roof changes, and goes in the game's weather sound category, so that category's slider
 * moves it too. Client thread only.
 */
final class WeatherSounds {

    /** The weather this plays for. */
    enum Kind { DOWNPOUR, THUNDER, SNOW, HALLOWEEN }

    private static final float FADE_PER_TICK = 0.05f;
    /** The one-shot recordings that now and then come over the Halloween loop, and the quiet between them in ticks. */
    private static final String[] ACCENTS = {"weather/bell", "weather/moan", "weather/gust", "weather/leaves"};
    private static final int ACCENT_MIN = 160;
    private static final int ACCENT_SPAN = 400;
    private static final float ACCENT_GAIN = 0.7f;

    private Loop loop;
    private int accentIn;

    /** The event of the recording for a weather and a place, or {@code null} for silence (snow under a roof). */
    static String event(Kind kind, boolean outside) {
        return switch (kind) {
            case DOWNPOUR -> outside ? "weather/downpour" : "weather/downpour_inside";
            case THUNDER -> outside ? "weather/storm" : "weather/downpour_inside";
            case SNOW -> outside ? "weather/snow" : null;
            case HALLOWEEN -> outside ? "weather/halloween" : null;
        };
    }

    /** Once a tick: the loop for {@code kind} at {@code volume}, or none when {@code kind} is {@code null}. */
    void tick(Minecraft minecraft, Kind kind, float volume) {
        String wanted = null;
        if (kind != null && minecraft.level != null && minecraft.player != null && volume > 0.0f) {
            BlockPos head = BlockPos.containing(minecraft.player.getEyePosition());
            wanted = event(kind, minecraft.level.canSeeSky(head));
        }
        if (loop != null && (loop.isStopped() || !loop.event.equals(wanted))) {
            // A loop that is no longer wanted fades out by its own ticks and stops itself.
            loop.fadeOut();
            loop = null;
        }
        if (wanted == null) {
            return;
        }
        if (loop == null) {
            loop = new Loop(wanted, volume);
            minecraft.getSoundManager().play(loop);
        } else {
            loop.target = volume;
        }
        if (kind == Kind.HALLOWEEN) {
            if (--accentIn <= 0) {
                accentIn = ACCENT_MIN + minecraft.level.random.nextInt(ACCENT_SPAN);
                String accent = ACCENTS[minecraft.level.random.nextInt(ACCENTS.length)];
                minecraft.getSoundManager().play(new SimpleSoundInstance(Identifier.fromNamespaceAndPath("kuruma", accent),
                    SoundSource.WEATHER, volume * ACCENT_GAIN, 1.0f, RandomSource.create(), false, 0,
                    SoundInstance.Attenuation.NONE, 0.0, 0.0, 0.0, true));
            }
        }
    }

    /** Stops what plays, at once. */
    void stop(Minecraft minecraft) {
        if (loop != null) {
            minecraft.getSoundManager().stop(loop);
            loop = null;
        }
    }

    /** One looping recording, not placed in the world. */
    private static final class Loop extends AbstractTickableSoundInstance {
        final String event;
        float target;
        private boolean fading;
        private boolean stopped;

        Loop(String event, float volume) {
            super(SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("kuruma", event)), SoundSource.WEATHER,
                RandomSource.create());
            this.event = event;
            this.target = volume;
            this.volume = 0.0f;
            this.looping = true;
            this.delay = 0;
            this.attenuation = SoundInstance.Attenuation.NONE;
            this.relative = true;
        }

        void fadeOut() {
            fading = true;
            target = 0.0f;
        }

        @Override
        public void tick() {
            float goal = fading ? 0.0f : target;
            if (volume < goal) {
                volume = Math.min(goal, volume + FADE_PER_TICK);
            } else if (volume > goal) {
                volume = Math.max(goal, volume - FADE_PER_TICK);
            }
            if (fading && volume <= 0.0f) {
                stopped = true;
                stop();
            }
        }

        @Override
        public boolean isStopped() {
            return stopped || super.isStopped();
        }
    }
}

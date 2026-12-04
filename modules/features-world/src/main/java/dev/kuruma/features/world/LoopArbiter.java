package dev.kuruma.features.world;

import dev.kuruma.api.client.Sounds;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.sounds.SoundSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Lets only one background loop of the weather sound at a time (ADR-0357). The weather of the time feature (downpour, storm, snow)
 * and the Halloween sky each have a {@link Slot} and offer it, every tick, the recording they want and how loud; the arbiter
 * plays one of them. When two want to sound, they take turns by whole cycles: the one that sounds plays its recording to the
 * end of a cycle, falls to silence over the last second of it, and once it has stopped the other begins, rising from silence;
 * then the first comes back. A lone source is never cut. A change of the recording of the source that sounds (a roof over the
 * player) goes the same way: the old one falls, and the new one begins after it. Sources that want the same recording (the
 * shader weather's Halloween and the Halloween sky) are one source to the listener: one loop, as loud as the loudest of them, kept
 * when one of them goes, and no turn between them (ADR-0407). Client thread only; nothing here allocates in a tick.
 */
final class LoopArbiter {

    /** The length of every looping recording of the weather in ticks (24 s); {@code WeatherSoundsTest} checks the files. */
    static final int CYCLE_TICKS = 480;
    /** How fast a loop falls and rises, by tick; the sound service's loops move by this much (ADR-0352). */
    private static final float FADE_PER_TICK = 0.05f;
    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/weather-sounds");
    private static final LoopArbiter SHARED = new LoopArbiter();

    private final List<Slot> slots = new ArrayList<>(2);
    private Sounds sounds;
    private Sounds.Loop loop;
    private Slot owner;
    private String loopEvent;
    private boolean leaving;
    private int lastOwner = -1;

    /** The arbiter of the game: the weather features share it. */
    static LoopArbiter shared() {
        return SHARED;
    }

    /** One source of a background loop. */
    final class Slot {
        private final int index;
        private String event;
        private float volume;

        private Slot(int index) {
            this.index = index;
        }

        /** What this source wants now, every tick: the recording ({@code null} for none) and its volume. */
        void offer(String wanted, float volume) {
            this.event = wanted;
            this.volume = volume;
            update();
        }

        /** Whether this source's loop is the one that sounds now, risen and not on its way out: accents may play over it. */
        boolean sounding() {
            return owner == this && loop != null && !leaving && !loop.isStopped();
        }

        /** Takes this source away at once: its loop, if it sounds, stops without a fade. */
        void release() {
            event = null;
            volume = 0.0f;
            if (owner == this && loop != null) {
                Slot heir = wanting(loopEvent, this);
                if (heir != null) {
                    // Another source asks for the same recording: it keeps the loop.
                    owner = heir;
                } else {
                    loop.stopNow();
                    clear();
                }
            }
            update();
        }
    }

    /** Gives the arbiter the client's sound service; until then it is silent. */
    void bind(Sounds sounds) {
        this.sounds = sounds;
    }

    /** A new source. */
    Slot slot() {
        Slot slot = new Slot(slots.size());
        slots.add(slot);
        return slot;
    }

    private void clear() {
        loop = null;
        owner = null;
        loopEvent = null;
        leaving = false;
    }

    /** Whether a source other than {@code slot} wants a different recording than the one that sounds. */
    private boolean otherWants(Slot slot) {
        for (int i = 0; i < slots.size(); i++) {
            Slot other = slots.get(i);
            if (other != slot && other.event != null && !other.event.equals(loopEvent)) {
                return true;
            }
        }
        return false;
    }

    /** A source other than {@code except} that wants {@code event}, or null. */
    private Slot wanting(String event, Slot except) {
        if (event == null) {
            return null;
        }
        for (int i = 0; i < slots.size(); i++) {
            Slot other = slots.get(i);
            if (other != except && event.equals(other.event)) {
                return other;
            }
        }
        return null;
    }

    /** The volume the loop plays at: the loudest of the sources that want its recording. */
    private float loudest() {
        float loudest = 0.0f;
        for (int i = 0; i < slots.size(); i++) {
            Slot slot = slots.get(i);
            if (loopEvent.equals(slot.event) && slot.volume > loudest) {
                loudest = slot.volume;
            }
        }
        return loudest;
    }

    /** The age from which the sounding loop falls, so that it is silent when its cycle ends. */
    static int leaveAt(float volume) {
        int fall = (int) Math.ceil(Math.max(volume, 0.0f) / FADE_PER_TICK);
        return Math.max(1, CYCLE_TICKS - fall);
    }

    private void update() {
        if (sounds == null) {
            return;
        }
        if (loop != null && loop.isStopped()) {
            clear();
        }
        if (loop != null && !leaving && (owner.event == null || !owner.event.equals(loopEvent))) {
            Slot heir = wanting(loopEvent, owner);
            if (heir != null) {
                owner = heir;
            }
        }
        if (loop != null && !leaving) {
            boolean changed = owner.event == null || !owner.event.equals(loopEvent);
            if (changed || otherWants(owner) && loop.ageTicks() >= leaveAt(loudest())) {
                // Not wanted any more, or the other's turn at the end of the cycle: fall by the loop's own ticks.
                loop.fadeOut();
                leaving = true;
                // A turn changes at most once in a cycle, so the line costs nothing in a tick.
                LOGGER.info("weather loop {} leaves after {} ticks ({}, owner now offers {})", loopEvent,
                    loop.ageTicks(), changed ? "changed" : "other source's turn", owner.event);
            } else {
                loop.fadeTo(loudest());
            }
        }
        if (loop == null) {
            for (int step = 1; step <= slots.size(); step++) {
                Slot next = slots.get((lastOwner + step) % slots.size());
                if (next.event != null) {
                    loop = sounds.loop(next.event, SoundSource.WEATHER, next.volume);
                    owner = next;
                    loopEvent = next.event;
                    leaving = false;
                    lastOwner = next.index;
                    LOGGER.info("weather loop {} starts at volume {}", loopEvent, next.volume);
                    break;
                }
            }
        }
    }
}

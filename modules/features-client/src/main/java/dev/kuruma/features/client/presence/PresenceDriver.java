package dev.kuruma.features.client.presence;

import java.time.LocalDate;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.LongSupplier;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

/**
 * Decides when the presence changes and hands the new one to the sink. It is called once per client tick
 * with what the player is doing; while nothing has changed a call only compares a few values and
 * allocates nothing. A new {@link Presence} is made when the state, the server address, the frame or the
 * season changes, or when {@link #markDirty()} says a setting did.
 */
public final class PresenceDriver {

    /** The player's settings, read live. */
    public interface Options {
        SeasonChoice season();

        boolean animated();

        int intervalSeconds();

        boolean showAddress();

        boolean showTime();
    }

    /** The date is looked at this often to notice a new season; a season lasts months. */
    static final long SEASON_CHECK_MILLIS = 10 * 60 * 1000L;

    private final Options options;
    private final UnaryOperator<String> texts;
    private final Consumer<Presence> sink;
    private final LongSupplier clock;
    private final Supplier<LocalDate> date;
    private final long origin;

    private volatile boolean dirty = true;
    private PresenceState state;
    private long stateSinceSeconds;
    private String address;
    private int frame = -1;
    private Season season;
    private long nextSeasonCheck;

    public PresenceDriver(Options options, UnaryOperator<String> texts, Consumer<Presence> sink,
                          LongSupplier clock, Supplier<LocalDate> date) {
        this.options = Objects.requireNonNull(options, "options");
        this.texts = texts;
        this.sink = sink;
        this.clock = clock;
        this.date = date;
        this.origin = clock.getAsLong();
    }

    /** A setting or the language changed: compose the presence again on the next tick. */
    public void markDirty() {
        dirty = true;
    }

    /**
     * @param current what the player is doing
     * @param currentAddress the address of the server, {@code null} when there is none
     */
    public void tick(PresenceState current, String currentAddress) {
        long now = clock.getAsLong();
        boolean changed = dirty;
        boolean settingsChanged = changed;
        if (current != state) {
            state = current;
            stateSinceSeconds = now / 1000;
            changed = true;
        }
        if (!Objects.equals(currentAddress, address)) {
            address = currentAddress;
            changed = true;
        }
        int currentFrame = PresenceArt.frameAt(now - origin, options.intervalSeconds(), options.animated());
        if (currentFrame != frame) {
            frame = currentFrame;
            changed = true;
        }
        if (season == null || settingsChanged || now >= nextSeasonCheck) {
            nextSeasonCheck = now + SEASON_CHECK_MILLIS;
            changed |= refreshSeason();
        }
        if (changed) {
            dirty = false;
            sink.accept(PresenceComposer.compose(state, address, options.showAddress(), season, frame,
                options.showTime() ? stateSinceSeconds : 0, texts));
        }
    }

    private boolean refreshSeason() {
        Season now = options.season().resolve(Season.of(date.get()));
        boolean differs = now != season;
        season = now;
        return differs;
    }
}

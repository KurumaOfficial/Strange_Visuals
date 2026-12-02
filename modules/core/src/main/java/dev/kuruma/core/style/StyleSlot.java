package dev.kuruma.core.style;

import dev.kuruma.api.setting.SelectOption;
import dev.kuruma.api.style.Style;
import dev.kuruma.api.style.StyleSelection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;
import java.util.regex.Pattern;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The styles of one surface. Style modules register while the client starts; {@link #freeze()} ends
 * that. Until a style is selected explicitly the active one is the preferred default if it is
 * installed, otherwise the first one registered. Client-thread only.
 *
 * @param <S> the style contract of the surface
 */
public final class StyleSlot<S extends Style> implements StyleSelection<S> {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/styles");
    private static final Pattern ID = Pattern.compile("[a-z][a-z0-9_]*");

    private final String surface;
    private final String preferredDefaultId;
    private final StyleFilter filter;
    private final List<S> styles = new ArrayList<>();
    private final List<S> stylesView = Collections.unmodifiableList(styles);
    private final CopyOnWriteArrayList<Consumer<? super S>> listeners = new CopyOnWriteArrayList<>();
    private List<SelectOption> options = List.of();
    private S selected;
    private boolean frozen;

    /**
     * @param surface name of the surface for log messages, for example {@code gui}
     * @param preferredDefaultId id of the style to use when the user has not chosen one
     */
    public StyleSlot(String surface, String preferredDefaultId) {
        this(surface, preferredDefaultId, StyleFilter.all());
    }

    /**
     * @param filter the styles the build offers (ADR-0366): any other style is refused at registration, and the
     *     default is the first installed style of the filter's list instead of {@code preferredDefaultId}
     */
    public StyleSlot(String surface, String preferredDefaultId, StyleFilter filter) {
        this.surface = Objects.requireNonNull(surface, "surface");
        this.preferredDefaultId = Objects.requireNonNull(preferredDefaultId, "preferredDefaultId");
        this.filter = Objects.requireNonNull(filter, "filter");
    }

    /**
     * A style the build does not offer is left out with a note in the log; this is not an error, the module
     * that carries it may simply be on the class path.
     *
     * @throws IllegalArgumentException if the id is malformed or already registered
     * @throws IllegalStateException if registration is over
     */
    public void register(S style) {
        Objects.requireNonNull(style, "style");
        String id = Objects.requireNonNull(style.id(), "style id");
        if (!filter.allows(id)) {
            LOGGER.info("The {} style '{}' is not part of this build and is not registered", surface, id);
            return;
        }
        if (frozen) {
            throw new IllegalStateException("Registration of " + surface + " styles is over, cannot register '" + id + "'");
        }
        if (!ID.matcher(id).matches()) {
            throw new IllegalArgumentException("Style id '" + id + "' must match " + ID.pattern());
        }
        if (find(id) != null) {
            throw new IllegalArgumentException("Duplicate " + surface + " style id: " + id);
        }
        // Fabric hands the modules over in the order it found them, which differs from run to run; the styles
        // stand in the order of their ids, so the menu list and the Ctrl+Left/Right walk do not shuffle (ADR-0303).
        int at = styles.size();
        while (at > 0 && StyleOrder.compare(styles.get(at - 1).id(), id) > 0) {
            at--;
        }
        styles.add(at, style);
        List<SelectOption> rebuilt = new ArrayList<>(styles.size());
        for (S registered : styles) {
            rebuilt.add(new SelectOption(registered.id(), registered.nameKey()));
        }
        options = List.copyOf(rebuilt);
    }

    /** Ends registration. From now on a successful {@link #select} notifies the listeners. */
    public void freeze() {
        frozen = true;
    }

    public boolean isFrozen() {
        return frozen;
    }

    @Override
    public List<S> available() {
        return stylesView;
    }

    @Override
    public List<SelectOption> options() {
        return options;
    }

    @Override
    public Optional<S> active() {
        return Optional.ofNullable(current());
    }

    @Override
    public boolean select(String id) {
        S style = find(Objects.requireNonNull(id, "id"));
        if (style == null) {
            if (!filter.allows(id)) {
                LOGGER.warn("The {} style '{}' is not part of this build; keeping '{}'", surface, id, idOf(current()));
            } else {
                LOGGER.warn("No {} style '{}' is installed; keeping '{}'", surface, id, idOf(current()));
            }
            return false;
        }
        S previous = current();
        selected = style;
        if (frozen && style != previous) {
            for (Consumer<? super S> listener : listeners) {
                try {
                    listener.accept(style);
                } catch (RuntimeException e) {
                    LOGGER.error("Listener failed on {} style change to '{}'", surface, id, e);
                }
            }
        }
        return true;
    }

    @Override
    public void addListener(Consumer<? super S> listener) {
        listeners.addIfAbsent(Objects.requireNonNull(listener, "listener"));
    }

    @Override
    public void removeListener(Consumer<? super S> listener) {
        listeners.remove(Objects.requireNonNull(listener, "listener"));
    }

    /**
     * The id the style falls back to when none is chosen: the first installed style of the build's list when it
     * restricts the surface, else the preferred default if installed, else the first registered; the preferred
     * id when nothing is installed.
     */
    public String defaultId() {
        S style = fallback();
        return style == null ? preferredDefaultId : style.id();
    }

    private S current() {
        return selected != null ? selected : fallback();
    }

    private S fallback() {
        if (filter.restricted()) {
            S best = null;
            int bestRank = Integer.MAX_VALUE;
            for (S candidate : styles) {
                int rank = filter.rank(candidate.id());
                if (rank < bestRank) {
                    best = candidate;
                    bestRank = rank;
                }
            }
            return best;
        }
        S preferred = find(preferredDefaultId);
        if (preferred != null) {
            return preferred;
        }
        return styles.isEmpty() ? null : styles.get(0);
    }

    private S find(String id) {
        for (int index = 0; index < styles.size(); index++) {
            S style = styles.get(index);
            if (style.id().equals(id)) {
                return style;
            }
        }
        return null;
    }

    private static String idOf(Style style) {
        return style == null ? "none" : style.id();
    }
}

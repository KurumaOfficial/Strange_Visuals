package dev.kuruma.api.setting;

import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Identity, visibility and listener plumbing shared by every setting type. */
abstract class AbstractSetting<T> {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/settings");

    private final String id;
    private final String nameKey;
    private final String descriptionKey;
    private final BooleanSupplier visibility;
    private final boolean persistent;
    private final GroupSetting group;
    private final CopyOnWriteArrayList<Consumer<? super T>> listeners = new CopyOnWriteArrayList<>();

    AbstractSetting(SettingSpec spec) {
        this.id = spec.id();
        this.nameKey = spec.nameKey();
        this.descriptionKey = spec.descriptionKey();
        this.visibility = spec.visibility();
        this.persistent = spec.persistent();
        this.group = spec.group();
    }

    public final String id() {
        return id;
    }

    public final String nameKey() {
        return nameKey;
    }

    public final String descriptionKey() {
        return descriptionKey;
    }

    /**
     * Localisation key of one option of this setting:
     * {@code setting.<owner>.<id>.option.<option in lower case>}.
     */
    final String optionKey(String option) {
        return nameKey.substring(0, nameKey.length() - ".name".length()) + ".option." + option.toLowerCase(java.util.Locale.ROOT);
    }

    public final boolean isVisible() {
        return visibility.getAsBoolean();
    }

    public boolean isPersistent() {
        return persistent;
    }

    /** The persistence trait the setting was declared with. */
    final boolean isPersistentFlag() {
        return persistent;
    }

    /** The group the setting was declared in, if any. */
    public final java.util.Optional<GroupSetting> group() {
        return java.util.Optional.ofNullable(group);
    }

    public final void addListener(Consumer<? super T> listener) {
        listeners.addIfAbsent(Objects.requireNonNull(listener, "listener"));
    }

    public final void removeListener(Consumer<? super T> listener) {
        listeners.remove(Objects.requireNonNull(listener, "listener"));
    }

    /** Tells every listener about the value that was just stored. */
    final void notifyListeners(T value) {
        for (Consumer<? super T> listener : listeners) {
            try {
                listener.accept(value);
            } catch (RuntimeException e) {
                LOGGER.error("Listener of setting '{}' failed", nameKey, e);
            }
        }
    }

    @Override
    public final String toString() {
        return getClass().getSimpleName() + "[" + nameKey + "]";
    }
}

package dev.kuruma.api.setting;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * One choice from a list that is only known at runtime, such as the installed GUI styles. The value
 * is the option id, never its label.
 *
 * <p>The option source is not consulted while the setting is constructed, so a feature can declare
 * the setting before the service that supplies the options exists.
 */
public final class DynamicSelectSetting extends AbstractSetting<String> implements Setting<String> {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/settings");

    private final Supplier<List<SelectOption>> source;
    private final String defaultValue;
    private String value;
    private List<SelectOption> options = List.of();

    DynamicSelectSetting(SettingSpec spec, String defaultOptionId, Supplier<List<SelectOption>> source) {
        super(spec);
        if (defaultOptionId == null || defaultOptionId.isBlank()) {
            throw new IllegalArgumentException("Setting '" + spec.id() + "': default option id must not be blank");
        }
        this.source = Objects.requireNonNull(source, "source");
        this.defaultValue = defaultOptionId;
        this.value = defaultOptionId;
    }

    /** The options as of the last {@link #refresh()}; empty until the first one. */
    public List<SelectOption> options() {
        return options;
    }

    /**
     * Reads the option source again. Call it when the menu opens or the underlying registry changed.
     *
     * @throws IllegalStateException if the source reports the same option id twice
     */
    public void refresh() {
        List<SelectOption> current = List.copyOf(source.get());
        Set<String> ids = new HashSet<>();
        for (SelectOption option : current) {
            if (!ids.add(option.id())) {
                throw new IllegalStateException("Setting '" + id() + "': option id '" + option.id() + "' is not unique");
            }
        }
        options = current;
    }

    /** Whether {@code optionId} is among the options of the last {@link #refresh()}. */
    public boolean hasOption(String optionId) {
        for (int index = 0; index < options.size(); index++) {
            if (options.get(index).id().equals(optionId)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String value() {
        return value;
    }

    @Override
    public String defaultValue() {
        return defaultValue;
    }

    /**
     * Selects an option by id. The option list is refreshed first; an id that is not offered is
     * reported once per call at WARN and the current value is kept.
     */
    @Override
    public void set(String optionId) {
        Objects.requireNonNull(optionId, "optionId");
        refresh();
        if (!hasOption(optionId)) {
            LOGGER.warn("Setting '{}' has no option '{}'; keeping '{}'", nameKey(), optionId, value);
            return;
        }
        if (!optionId.equals(value)) {
            value = optionId;
            notifyListeners(optionId);
        }
    }
}

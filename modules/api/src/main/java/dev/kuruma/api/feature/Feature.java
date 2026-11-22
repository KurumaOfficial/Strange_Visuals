package dev.kuruma.api.feature;

import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.Settings;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * Base class of every feature.
 *
 * <pre>{@code
 * public final class FogFeature extends Feature {
 *     private final FloatSetting distance = settings().floating("fogdistance", 100.0f, 20.0f, 200.0f);
 *
 *     public FogFeature() {
 *         super("fog", FeatureCategory.WORLD);
 *     }
 * }
 * }</pre>
 *
 * <p>The lifecycle methods are called by the feature manager only: {@link #onEnable} and
 * {@link #onDisable} on state transitions, {@link #onTick} once per client tick while enabled. A
 * feature that throws is contained by the manager; it never takes the client down.
 */
public abstract class Feature {

    private final String id;
    private final String nameKey;
    private final String descriptionKey;
    private final FeatureCategory category;
    private final Settings settings;

    /**
     * @param id stable machine id, lowercase {@code [a-z][a-z0-9_]*}; it is the config key
     * @throws IllegalArgumentException if the id is malformed
     */
    protected Feature(String id, FeatureCategory category) {
        this.settings = Settings.of(id);
        this.id = id;
        this.category = Objects.requireNonNull(category, "category");
        this.nameKey = "feature." + id + ".name";
        this.descriptionKey = "feature." + id + ".desc";
    }

    public final String id() {
        return id;
    }

    public final FeatureCategory category() {
        return category;
    }

    /** Localisation key of the display name: {@code feature.<id>.name}. */
    public final String nameKey() {
        return nameKey;
    }

    /** Localisation key of the description: {@code feature.<id>.desc}. */
    public final String descriptionKey() {
        return descriptionKey;
    }

    /** The scope in which the subclass declares its settings. */
    protected final Settings settings() {
        return settings;
    }

    /** Every declared setting, in declaration order. Read-only. */
    public final List<Setting<?>> settingList() {
        return settings.list();
    }

    /**
     * The setting with this id, or empty when the feature declares none with it. Used by the parts
     * of the client that read a single well-known setting, such as the menu key.
     */
    public final Optional<Setting<?>> setting(String id) {
        Objects.requireNonNull(id, "id");
        for (Setting<?> setting : settings.list()) {
            if (setting.id().equals(id)) {
                return Optional.of(setting);
            }
        }
        return Optional.empty();
    }

    /** Whether the feature is on in a fresh config. Ignored when {@link #alwaysEnabled()}. */
    public boolean enabledByDefault() {
        return false;
    }

    /** Whether the feature is permanently on and offers no enable switch. */
    public boolean alwaysEnabled() {
        return false;
    }

    /** Whether the user may assign a toggle key to the feature. */
    public boolean bindable() {
        return true;
    }

    /** Whether the feature has a card in the click GUI. */
    public boolean visibleInMenu() {
        return true;
    }

    /**
     * Called once when the runtime is ready, whether the feature is on or off: for a feature that
     * must hear something while it is off, such as a message that turns it on. Keep it to cheap
     * listeners; a failure here is logged and leaves the feature as it is.
     */
    public void onInstalled(ServiceRegistry services) {
    }

    /** Called when the feature turns on. Acquire services and register hooks here. */
    public void onEnable(ServiceRegistry services) {
    }

    /** Called when the feature turns off, including after a failed {@link #onEnable}. Undo everything it did. */
    public void onDisable(ServiceRegistry services) {
    }

    /** Called once per client tick while the feature is on. */
    public void onTick(ServiceRegistry services) {
    }

    @Override
    public final String toString() {
        return "Feature[" + id + "]";
    }
}

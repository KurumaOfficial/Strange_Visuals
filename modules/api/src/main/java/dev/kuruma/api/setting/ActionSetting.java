package dev.kuruma.api.setting;

import java.util.Objects;

/** A button in the settings pool. Its action runs only on explicit user activation. */
public final class ActionSetting extends AbstractSetting<Void> implements Setting<Void> {

    private final Runnable action;

    ActionSetting(SettingSpec spec, Runnable action) {
        super(spec);
        this.action = Objects.requireNonNull(action, "action");
    }

    public void invoke() {
        if (isVisible()) {
            action.run();
        }
    }

    @Override
    public Void value() {
        return null;
    }

    @Override
    public Void defaultValue() {
        return null;
    }

    @Override
    public void set(Void value) {
    }

    @Override
    public boolean isDefault() {
        return true;
    }
}

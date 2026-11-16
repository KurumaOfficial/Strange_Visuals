package dev.kuruma.api.setting;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * A named group of settings that a style shows together, apart from the feature's other settings.
 *
 * <p>Settings join a group by being declared through {@link Settings#in(GroupSetting)}. A group
 * may carry its own on/off toggle; without one its value is always {@code false} and it is not
 * stored. A group counts as changed when its toggle or any setting in it differs from its
 * default, and resetting it resets them all.
 */
public final class GroupSetting extends AbstractSetting<Boolean> implements Setting<Boolean> {

    private final boolean toggle;
    private final boolean defaultValue;
    private final List<Setting<?>> children = new ArrayList<>();
    private final List<Setting<?>> childrenView = Collections.unmodifiableList(children);
    private boolean value;

    GroupSetting(SettingSpec spec, boolean toggle, boolean defaultValue) {
        super(spec);
        this.toggle = toggle;
        this.defaultValue = toggle && defaultValue;
        this.value = this.defaultValue;
    }

    /** Whether the group has its own on/off toggle. */
    public boolean hasToggle() {
        return toggle;
    }

    /** The settings in the group, in declaration order. Read-only. */
    public List<Setting<?>> children() {
        return childrenView;
    }

    void add(Setting<?> child) {
        children.add(child);
    }

    public boolean get() {
        return value;
    }

    @Override
    public Boolean value() {
        return value;
    }

    @Override
    public Boolean defaultValue() {
        return defaultValue;
    }

    /** @throws IllegalStateException if the group has no toggle */
    @Override
    public void set(Boolean value) {
        if (!toggle) {
            throw new IllegalStateException("Group '" + id() + "' has no toggle");
        }
        if (value != this.value) {
            this.value = value;
            notifyListeners(value);
        }
    }

    @Override
    public boolean isDefault() {
        if (value != defaultValue) {
            return false;
        }
        for (Setting<?> child : children) {
            if (!child.isDefault()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public void reset() {
        if (toggle) {
            set(defaultValue);
        }
        for (Setting<?> child : children) {
            child.reset();
        }
    }

    /** Only a group with a toggle has a value worth storing. */
    @Override
    public boolean isPersistent() {
        return toggle && super.isPersistentFlag();
    }
}

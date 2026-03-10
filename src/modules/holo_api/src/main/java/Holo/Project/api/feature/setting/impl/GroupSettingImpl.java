/**
 * Implementation of GroupSetting.
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.setting.impl;

import Holo.Project.api.feature.setting.GroupSetting;
import Holo.Project.api.feature.setting.Setting;
import Holo.Project.api.feature.setting.SettingType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class GroupSettingImpl extends AbstractSetting<Boolean> implements GroupSetting {

    private final List<Setting<?>> children = new ArrayList<>();
    private final boolean hasCheckbox;

    public GroupSettingImpl(
        @NotNull String id,
        @NotNull String displayName,
        @Nullable String description,
        boolean hasCheckbox,
        boolean defaultEnabled,
        @NotNull List<Setting<?>> children
    ) {
        super(id, displayName, description, defaultEnabled, SettingType.GROUP);
        this.hasCheckbox = hasCheckbox;
        this.children.addAll(Objects.requireNonNull(children, "children cannot be null"));
    }

    public GroupSettingImpl(
        @NotNull String id,
        @NotNull String displayName,
        boolean hasCheckbox,
        boolean defaultEnabled,
        @NotNull List<Setting<?>> children
    ) {
        this(id, displayName, null, hasCheckbox, defaultEnabled, children);
    }

    public GroupSettingImpl(
        @NotNull String id,
        @NotNull String displayName,
        @Nullable String description,
        boolean hasCheckbox
    ) {
        this(id, displayName, description, hasCheckbox, true, List.of());
    }

    public GroupSettingImpl(
        @NotNull String id,
        @NotNull String displayName,
        boolean hasCheckbox
    ) {
        this(id, displayName, null, hasCheckbox, true, List.of());
    }

    @Override
    @NotNull
    public List<Setting<?>> children() {
        return Collections.unmodifiableList(children);
    }

    @Override
    public boolean hasCheckbox() {
        return hasCheckbox;
    }

    @Override
    public boolean isModified() {
        if (hasCheckbox && !Objects.equals(value(), defaultValue())) {
            return true;
        }
        for (Setting<?> child : children) {
            if (child.isModified()) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void reset() {
        if (hasCheckbox) {
            super.reset();
        }
        for (Setting<?> child : children) {
            child.reset();
        }
    }

    /**
     * Adds a child setting to the group.
     */
    @NotNull
    public GroupSettingImpl addChild(@NotNull Setting<?> setting) {
        children.add(Objects.requireNonNull(setting, "setting cannot be null"));
        return this;
    }

    /**
     * Adds child settings to the group.
     */
    @NotNull
    public GroupSettingImpl addChildren(@NotNull List<? extends Setting<?>> settings) {
        Objects.requireNonNull(settings, "settings cannot be null");
        for (Setting<?> setting : settings) {
            addChild(setting);
        }
        return this;
    }
}

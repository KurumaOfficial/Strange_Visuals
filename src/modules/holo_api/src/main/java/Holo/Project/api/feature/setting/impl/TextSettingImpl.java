/**
 * Реализация TextSetting.
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.setting.impl;

import Holo.Project.api.feature.setting.SettingType;
import Holo.Project.api.feature.setting.TextSetting;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;

public class TextSettingImpl extends AbstractSetting<String> implements TextSetting {

    private final int maxLength;
    private final int minLength;
    private final String placeholder;

    public TextSettingImpl(
        @NotNull String id,
        @NotNull String displayName,
        @NotNull String defaultValue,
        int maxLength,
        @NotNull String placeholder
    ) {
        this(id, displayName, null, defaultValue, maxLength, 0, placeholder);
    }

    public TextSettingImpl(
        @NotNull String id,
        @NotNull String displayName,
        @Nullable String description,
        @NotNull String defaultValue,
        int maxLength,
        int minLength,
        @NotNull String placeholder
    ) {
        super(id, displayName, description, defaultValue, SettingType.TEXT);
        if (maxLength == 0 || maxLength < -1) {
            throw new IllegalArgumentException("maxLength must be positive or -1");
        }
        if (minLength < 0) {
            throw new IllegalArgumentException("minLength cannot be negative");
        }
        this.maxLength = maxLength;
        this.minLength = minLength;
        this.placeholder = Objects.requireNonNull(placeholder, "placeholder cannot be null");
    }

    @Override
    public int maxLength() {
        return maxLength;
    }

    @Override
    public int minLength() {
        return minLength;
    }

    @Override
    @NotNull
    public String placeholder() {
        return placeholder;
    }

    @Override
    @NotNull
    protected String validate(@NotNull String value) {
        if (maxLength > 0 && value.length() > maxLength) {
            return value.substring(0, maxLength);
        }
        return value;
    }
}

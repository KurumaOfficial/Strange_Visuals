package dev.kuruma.api.setting;

import java.util.Objects;

/**
 * Enum setting serialized by {@link Enum#name()}.
 *
 * @param <E> enum type
 */
final class EnumSetting<E extends Enum<E>> extends AbstractSetting<E> {
    private final Class<E> enumType;

    EnumSetting(String id, Class<E> enumType, E defaultValue) {
        super(id, SettingType.ENUM, Objects.requireNonNull(enumType, "enumType"), defaultValue);
        this.enumType = enumType;
    }

    @Override
    protected E validate(E candidate) {
        if (!enumType.isInstance(candidate)) {
            throw new IllegalArgumentException("value is not a constant of " + enumType.getName());
        }
        return candidate;
    }
}

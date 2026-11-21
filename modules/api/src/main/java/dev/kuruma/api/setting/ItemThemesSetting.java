package dev.kuruma.api.setting;

import java.util.Objects;

/**
 * A shader theme per item (Strange Visuals' item shader profiles). Menus edit it on a page of its
 * own: the items, searchable, and the themes to give the chosen one.
 */
public final class ItemThemesSetting extends AbstractSetting<ItemThemes> implements Setting<ItemThemes> {

    private final ItemThemes defaultValue;
    private ItemThemes value;

    ItemThemesSetting(SettingSpec spec, ItemThemes defaultValue) {
        super(spec);
        this.defaultValue = Objects.requireNonNull(defaultValue, "defaultValue");
        this.value = defaultValue;
    }

    @Override
    public ItemThemes value() {
        return value;
    }

    @Override
    public ItemThemes defaultValue() {
        return defaultValue;
    }

    /** The localisation key of a theme's name: {@code setting.<owner>.<id>.option.<theme>}. */
    public String themeKey(dev.kuruma.api.anim.StrangeShaderTheme theme) {
        return optionKey(theme.name());
    }

    @Override
    public void set(ItemThemes value) {
        Objects.requireNonNull(value, "value");
        if (!value.equals(this.value)) {
            this.value = value;
            notifyListeners(value);
        }
    }
}

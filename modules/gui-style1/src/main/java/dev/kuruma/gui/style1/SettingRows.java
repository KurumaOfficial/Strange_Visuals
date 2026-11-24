package dev.kuruma.gui.style1;

import dev.kuruma.api.setting.ActionSetting;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.DynamicSelectSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.IntSetting;
import dev.kuruma.api.setting.KeyBindSetting;
import dev.kuruma.api.setting.MultiColorSetting;
import dev.kuruma.api.setting.MultiSelectSetting;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.StringSetting;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Picks the row that edits a setting. */
final class SettingRows {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/gui-style1");

    private SettingRows() {
    }

    /** @return the row, or {@code null} for a kind of setting this menu cannot edit yet */
    static SettingRow create(Setting<?> setting, MenuHost host) {
        return switch (setting) {
            case ActionSetting action -> new ActionRow(action, host);
            case BooleanSetting toggle -> new ToggleRow(toggle, host);
            case FloatSetting floating -> SliderRow.of(floating, host);
            case IntSetting integer -> SliderRow.of(integer, host);
            case EnumSetting<?> choice -> ChoiceRow.of(choice, host);
            case DynamicSelectSetting choice -> ChoiceRow.of(choice, host);
            case MultiSelectSetting<?> multi -> new MultiChoiceRow<>(multi, host);
            case KeyBindSetting bind -> new BindRow(bind, host);
            case ColorSetting color -> new ColorRow(color, host);
            case GroupSetting group -> new GroupRow(group, host);
            case StringSetting text -> new TextRow(text, host);
            case MultiColorSetting colors -> new MultiColorRow(colors, host);
            case dev.kuruma.api.setting.ItemThemesSetting items -> new ItemThemesRow(items, host);
        };
    }

}

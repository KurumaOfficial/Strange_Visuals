package dev.kuruma.api.setting;

import java.util.function.BooleanSupplier;

/** Identity and declaration-time traits handed from a {@link Settings} scope to a new setting. */
record SettingSpec(String id, String nameKey, String descriptionKey, BooleanSupplier visibility, boolean persistent, GroupSetting group) {
}

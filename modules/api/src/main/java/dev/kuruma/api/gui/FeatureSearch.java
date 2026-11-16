package dev.kuruma.api.gui;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.MultiSelectSetting;
import dev.kuruma.api.setting.Setting;
import java.util.Locale;

/**
 * The menu search every GUI style offers (ADR-0026): a feature matches when the query is in its
 * name, in the name or description of one of its settings, or in the name of one of their options,
 * whatever the case.
 */
public final class FeatureSearch {

    private FeatureSearch() {
    }

    /** Normalises a query once, so a scan does not lowercase every entry. */
    public static String normalise(String value) {
        return value == null ? "" : value.toLowerCase(Locale.ROOT);
    }

    /** @param query already normalised; an empty query matches nothing */
    public static boolean matches(Feature feature, LocalizationService lang, String query) {
        if (query.isEmpty()) {
            return false;
        }
        if (normalise(lang.get(feature.nameKey())).contains(query)) {
            return true;
        }
        for (Setting<?> setting : feature.settingList()) {
            if (normalise(lang.get(setting.nameKey())).contains(query)
                || normalise(lang.get(setting.descriptionKey())).contains(query)
                || optionMatches(lang, setting, query)) {
                return true;
            }
        }
        return false;
    }

    private static boolean optionMatches(LocalizationService lang, Setting<?> setting, String query) {
        if (setting instanceof EnumSetting<?> choice) {
            return anyOption(lang, choice, query);
        }
        if (setting instanceof MultiSelectSetting<?> multi) {
            return anyOption(lang, multi, query);
        }
        return false;
    }

    private static <E extends Enum<E>> boolean anyOption(LocalizationService lang, EnumSetting<E> choice, String query) {
        for (E option : choice.options()) {
            if (normalise(lang.get(choice.optionKey(option))).contains(query)) {
                return true;
            }
        }
        return false;
    }

    private static <E extends Enum<E>> boolean anyOption(LocalizationService lang, MultiSelectSetting<E> multi, String query) {
        for (E option : multi.value().allowedOptions()) {
            if (normalise(lang.get(multi.optionKey(option))).contains(query)) {
                return true;
            }
        }
        return false;
    }
}

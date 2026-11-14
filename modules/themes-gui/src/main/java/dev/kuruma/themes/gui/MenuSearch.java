package dev.kuruma.themes.gui;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.localization.KurumaLocale;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.localization.Translatable;
import dev.kuruma.api.setting.MultiSelectSetting;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.SettingType;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/**
 * Incremental search index for the Theme 1 header field.
 *
 * <p>Matching runs only when the input text changes, never per frame. It covers feature names,
 * setting names and descriptions, and enum/multi-select option labels, mirroring Soup's search
 * scope while keeping the per-keystroke work proportional to the registered settings.</p>
 */
final class MenuSearch {
    private final LocalizationService localization;
    private final List<FeatureCard> allCards = new ArrayList<>();
    private final List<FeatureCard> results = new ArrayList<>();
    private final List<FeatureCard> resultsView = Collections.unmodifiableList(results);
    private int version = -1;
    private String query = "";
    private String suggestion = "";

    MenuSearch(LocalizationService localization) {
        this.localization = Objects.requireNonNull(localization, "localization");
    }

    /**
     * Adds a card to the searchable set.
     *
     * @param card feature card
     */
    void add(FeatureCard card) {
        allCards.add(Objects.requireNonNull(card, "card"));
    }

    /**
     * Rebuilds results when the input text changed.
     *
     * @param text          current input text
     * @param inputVersion  model version that changes on text mutations
     */
    void update(String text, int inputVersion) {
        if (inputVersion == version) {
            return;
        }
        version = inputVersion;
        String normalized = text == null ? "" : text.trim().toLowerCase(Locale.ROOT);
        if (normalized.equals(query)) {
            return;
        }
        query = normalized;
        results.clear();
        suggestion = "";
        if (query.isEmpty()) {
            return;
        }
        for (int index = 0; index < allCards.size(); index++) {
            FeatureCard card = allCards.get(index);
            Feature feature = card.feature();
            if (matches(feature, query)) {
                results.add(card);
            }
            if (suggestion.isEmpty()) {
                suggestion = prefixMatch(feature, query);
            }
        }
    }

    /**
     * Returns the current result cards in registration order.
     *
     * @return read-only live result view
     */
    List<FeatureCard> results() {
        return resultsView;
    }

    /**
     * Returns the first matching module or setting name for inline autocomplete.
     *
     * @return full display name, or an empty string
     */
    String suggestion() {
        return suggestion;
    }

    /**
     * Returns the normalized query.
     *
     * @return lowercase trimmed query
     */
    String query() {
        return query;
    }

    private boolean matches(Feature feature, String needle) {
        if (contains(localizedName(feature.nameKey()), needle)
            || feature.id().toLowerCase(Locale.ROOT).contains(needle)) {
            return true;
        }
        List<Setting<?>> settings = feature.settings();
        for (int index = 0; index < settings.size(); index++) {
            Setting<?> setting = settings.get(index);
            String base = "setting." + feature.id() + "." + setting.id();
            if (containsTranslated(base + ".name", needle)
                || containsTranslated(base + ".desc", needle)) {
                return true;
            }
            if (setting.type() == SettingType.ENUM && setting.valueType().isEnum()) {
                Object[] constants = setting.valueType().getEnumConstants();
                for (int option = 0; option < constants.length; option++) {
                    if (contains(displayName(constants[option]), needle)) {
                        return true;
                    }
                }
            } else if (setting instanceof MultiSelectSetting<?> multiSelect) {
                List<? extends Enum<?>> options = multiSelect.options();
                for (int option = 0; option < options.size(); option++) {
                    if (contains(displayName(options.get(option)), needle)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private String prefixMatch(Feature feature, String needle) {
        String name = localizedName(feature.nameKey());
        if (startsWith(name, needle)) {
            return name;
        }
        List<Setting<?>> settings = feature.settings();
        for (int index = 0; index < settings.size(); index++) {
            Setting<?> setting = settings.get(index);
            String key = "setting." + feature.id() + "." + setting.id() + ".name";
            name = localizedName(key);
            if (startsWith(name, needle)) {
                return name;
            }
        }
        return "";
    }

    private String localizedName(String key) {
        String value = localization.get(key);
        return value == null ? "" : value;
    }

    private boolean containsTranslated(String key, String needle) {
        String value = localization.get(key);
        return value != null && !value.equals(key) && contains(value, needle);
    }

    private static boolean contains(String value, String needle) {
        return value != null && value.toLowerCase(Locale.ROOT).contains(needle);
    }

    private static boolean startsWith(String value, String needle) {
        return value.length() > needle.length()
            && value.toLowerCase(Locale.ROOT).startsWith(needle);
    }

    private String displayName(Object value) {
        if (value instanceof Translatable translatable) {
            String translated = localization.get(translatable.translationKey());
            if (translated != null && !translated.equals(translatable.translationKey())) {
                return translated;
            }
        }
        if (value instanceof KurumaLocale locale) {
            return localization.get(locale.translationKey());
        }
        if (value instanceof Enum<?> enumValue) {
            String name = enumValue.name();
            return name.charAt(0) + name.substring(1).toLowerCase(Locale.ROOT);
        }
        return String.valueOf(value);
    }
}

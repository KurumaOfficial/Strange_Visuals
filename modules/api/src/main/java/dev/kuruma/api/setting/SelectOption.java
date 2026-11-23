package dev.kuruma.api.setting;

import java.util.function.Function;

/**
 * One choice of a {@link DynamicSelectSetting}.
 *
 * @param id stable machine id; this is what the config stores
 * @param labelKey localisation key when the label is translated
 * @param literalLabel verbatim label for user-provided options
 */
public record SelectOption(String id, String labelKey, String literalLabel) {

    public SelectOption(String id, String labelKey) {
        this(id, labelKey, null);
    }

    public static SelectOption literal(String id, String label) {
        return new SelectOption(id, null, label);
    }

    public SelectOption {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Option id must not be blank");
        }
        if ((labelKey == null) == (literalLabel == null) || (labelKey != null && labelKey.isBlank())
            || (literalLabel != null && literalLabel.isBlank())) {
            throw new IllegalArgumentException("Option '" + id + "' needs exactly one non-blank label");
        }
    }

    public String displayName(Function<String, String> translate) {
        return literalLabel != null ? literalLabel : translate.apply(labelKey);
    }
}

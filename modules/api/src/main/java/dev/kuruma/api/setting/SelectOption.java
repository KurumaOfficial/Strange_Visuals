package dev.kuruma.api.setting;

/**
 * One choice of a {@link DynamicSelectSetting}.
 *
 * @param id stable machine id; this is what the config stores
 * @param labelKey localisation key of the label shown to the user
 */
public record SelectOption(String id, String labelKey) {

    public SelectOption {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Option id must not be blank");
        }
        if (labelKey == null || labelKey.isBlank()) {
            throw new IllegalArgumentException("Option '" + id + "' needs a label key");
        }
    }
}

package dev.kuruma.api.localization;

/**
 * Names shown to the user.
 *
 * <p>Every user-visible string is looked up by a stable key such as {@code feature.watermark.name};
 * the key itself is never displayed. A missing translation returns the key, so a forgotten entry is
 * visible in the interface and in a screenshot instead of turning into an empty line.
 */
public interface LocalizationService {

    /** @return the text for the key, or the key itself when it has no translation */
    String get(String key);

    boolean has(String key);
}

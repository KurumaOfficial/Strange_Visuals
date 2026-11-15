package dev.kuruma.api.localization;

/**
 * Names shown to the user.
 *
 * <p>Every user-visible string is looked up by a stable key such as {@code feature.watermark.name};
 * the key itself is never displayed. A missing translation returns the key, so a forgotten entry is
 * visible in the interface and in a screenshot instead of turning into an empty line.
 *
 * <p>The active language can be switched at runtime; listeners are told after the switch so that
 * cached strings, such as the modules list, can be rebuilt.
 */
public interface LocalizationService {

    /** @return the text for the key, or the key itself when it has no translation */
    String get(String key);

    boolean has(String key);

    /** Code of the active language, for example {@code en_us}. */
    String language();

    /**
     * Switches the active language.
     *
     * @return {@code false} and keeps the current language when the language has no usable file
     */
    boolean setLanguage(String language);

    void addListener(Runnable listener);

    void removeListener(Runnable listener);
}

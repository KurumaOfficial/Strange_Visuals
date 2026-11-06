package dev.kuruma.api.localization;

/**
 * Client localization service.
 *
 * <p>Translations fall back to {@link KurumaLocale#EN_US}, then to the key itself. Implementations
 * are client-thread confined for locale changes.</p>
 */
public interface LocalizationService {
    /**
     * Returns the active locale.
     *
     * @return active locale
     */
    KurumaLocale locale();

    /**
     * Changes the active locale.
     *
     * @param locale new locale
     */
    void setLocale(KurumaLocale locale);

    /**
     * Translates a key in the active locale.
     *
     * @param key  translation key
     * @param args optional format arguments
     * @return translated text, fallback text or the key itself
     */
    String get(String key, Object... args);

    /**
     * Translates a key in a specific locale.
     *
     * @param locale locale to use
     * @param key    translation key
     * @param args   optional format arguments
     * @return translated text, fallback text or the key itself
     */
    String get(KurumaLocale locale, String key, Object... args);

    /**
     * Returns whether the active locale contains a translation.
     *
     * @param key translation key
     * @return {@code true} when the active locale has the key
     */
    boolean hasTranslation(String key);
}

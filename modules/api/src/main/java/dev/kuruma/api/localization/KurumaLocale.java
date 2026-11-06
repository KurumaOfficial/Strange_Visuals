package dev.kuruma.api.localization;

/**
 * Client language supported by Kuruma.
 */
public enum KurumaLocale {
    /** English (United States). */
    EN_US("en_us"),
    /** Russian. */
    RU_RU("ru_ru");

    private final String code;

    KurumaLocale(String code) {
        this.code = code;
    }

    /**
     * Returns the Minecraft-style language code.
     *
     * @return language code such as {@code en_us}
     */
    public String code() {
        return code;
    }

    /**
     * Returns the translation key for the locale display name.
     *
     * @return translation key
     */
    public String translationKey() {
        return "locale." + code;
    }

    /**
     * Resolves a language code.
     *
     * @param code language code
     * @return matching locale
     * @throws IllegalArgumentException when the code is unknown
     */
    public static KurumaLocale fromCode(String code) {
        for (KurumaLocale locale : values()) {
            if (locale.code.equalsIgnoreCase(code)) {
                return locale;
            }
        }
        throw new IllegalArgumentException("Unknown locale: " + code);
    }
}

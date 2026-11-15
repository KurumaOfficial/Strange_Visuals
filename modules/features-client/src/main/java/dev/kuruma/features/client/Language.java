package dev.kuruma.features.client;

/** Languages the client's own interface is translated into. */
public enum Language {

    EN_US("en_us"),
    RU_RU("ru_ru");

    private final String code;

    Language(String code) {
        this.code = code;
    }

    /** Class-path code of the language file, for example {@code en_us}. */
    public String code() {
        return code;
    }
}

package dev.kuruma.api.localization;

/**
 * A value that exposes a translation key for GUI display.
 *
 * <p>Enum constants implementing this interface are rendered through
 * {@link LocalizationService} instead of a derived enum name. The key must be stable because it is
 * also part of the persisted display contract.</p>
 */
public interface Translatable {
    /**
     * Returns the translation key of the display label.
     *
     * @return non-blank translation key
     */
    String translationKey();
}

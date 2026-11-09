package dev.kuruma.api.text;

/**
 * Text replacement bridge for the Soup-style name protection.
 *
 * <p>The hook layer calls {@link #protect(String)} for every string visited during text rendering;
 * the feature returns the input unchanged while it is disabled.</p>
 */
public interface NameProtectionService {
    /**
     * Replaces every protected name in the given text.
     *
     * @param text rendered string, never {@code null}
     * @return original or protected text, never {@code null}
     */
    String protect(String text);
}

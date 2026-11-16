package dev.kuruma.api.client;

/**
 * Where a theme feature puts the user's theme into effect. Until one does, and after it
 * withdraws, the client's default theme applies.
 */
public interface Themes {

    /** Makes {@code theme} the client's theme. */
    void use(ClientTheme theme);

    /** Withdraws {@code theme} if it is the one in effect. */
    void release(ClientTheme theme);
}

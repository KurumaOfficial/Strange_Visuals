package dev.kuruma.features.client.presence;

/**
 * The chat application the presence belongs to. Its id is public (it is in the address of the application's
 * page); with no valid id the presence does nothing. Only the id is needed: the application's secret and keys stay
 * in its settings and never belong here.
 */
public final class PresenceApplication {

    /** The id of the owner's application, given on 2026-12-05 (ADR-0478). */
    public static final String BUILT_IN_ID = "1481201879961567264";

    private static final int MIN_DIGITS = 17;
    private static final int MAX_DIGITS = 20;

    private PresenceApplication() {
    }

    /**
     * The id to connect with: the player's own when it is a valid id, otherwise the built-in one when
     * it is, otherwise the empty string, which means "do not connect".
     */
    public static String resolve(String override, String builtIn) {
        String own = override == null ? "" : override.strip();
        if (isValid(own)) {
            return own;
        }
        String fixed = builtIn == null ? "" : builtIn.strip();
        return isValid(fixed) ? fixed : "";
    }

    /** An id is a number of 17 to 20 digits. */
    public static boolean isValid(String id) {
        if (id.length() < MIN_DIGITS || id.length() > MAX_DIGITS) {
            return false;
        }
        for (int index = 0; index < id.length(); index++) {
            char digit = id.charAt(index);
            if (digit < '0' || digit > '9') {
                return false;
            }
        }
        return true;
    }
}

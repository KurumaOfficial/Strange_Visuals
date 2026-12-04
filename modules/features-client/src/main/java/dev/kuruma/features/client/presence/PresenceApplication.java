package dev.kuruma.features.client.presence;

/**
 * The chat application the presence belongs to. Its id is public (it is in the address of the application's
 * page); it is empty until the owner adds the application, and with no id the presence does nothing.
 */
public final class PresenceApplication {

    /** The id of the application, built in. Empty until the application is created (ADR-0420). */
    public static final String BUILT_IN_ID = "";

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

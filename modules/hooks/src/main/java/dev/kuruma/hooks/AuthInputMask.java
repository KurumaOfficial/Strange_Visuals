package dev.kuruma.hooks;

import java.util.List;

/** The chat commands whose arguments are displayed as password characters. */
final class AuthInputMask {

    private static final List<String> COMMANDS = List.of(
        "/login", "/l", "/register", "/reg", "/auth", "/changepassword", "/changepass", "/cp", "/2fa"
    );

    private AuthInputMask() {
    }

    static boolean protects(String value) {
        return argumentStart(value) >= 0;
    }

    static String mask(String value) {
        int start = argumentStart(value);
        if (start < 0 || start == value.length()) {
            return value;
        }
        // Keep UTF-16 offsets for the cursor, selection and editing methods of EditBox.
        StringBuilder masked = new StringBuilder(value);
        for (int i = start; i < value.length(); i++) {
            if (!Character.isWhitespace(value.charAt(i))) {
                masked.setCharAt(i, '*');
            }
        }
        return masked.toString();
    }

    private static int argumentStart(String value) {
        if (!value.startsWith("/")) {
            return -1;
        }
        int separator = value.indexOf(' ');
        if (separator < 0) {
            return -1;
        }
        for (String command : COMMANDS) {
            if (separator == command.length() && value.regionMatches(true, 0, command, 0, separator)) {
                return separator + 1;
            }
        }
        return -1;
    }
}

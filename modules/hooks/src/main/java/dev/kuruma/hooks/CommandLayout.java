package dev.kuruma.hooks;

/**
 * The sixth style's command layout fix (ADR-0100): a command typed with the Russian keyboard layout
 * by mistake, its word all Cyrillic letters (digits allowed), is sent as the keys it was typed on.
 */
public final class CommandLayout {

    private static final String RUSSIAN = "йцукенгшщзхъфывапролджэячсмитьбю.ЙЦУКЕНГШЩЗХЪФЫВАПРОЛДЖЭЯЧСМИТЬБЮ,";
    private static final String LATIN = "qwertyuiop[]asdfghjkl;'zxcvbnm,./QWERTYUIOP{}ASDFGHJKL:\"ZXCVBNM<>?";

    private CommandLayout() {
    }

    /**
     * {@code message} as a "/" command with its word moved to the Latin layout, or {@code message}
     * itself when it is no "/" or "." command or its word is not all Russian-layout letters.
     */
    public static String fix(String message) {
        if (message == null || !message.startsWith("/") && !message.startsWith(".")) {
            return message;
        }
        String payload = message.substring(1);
        int space = payload.indexOf(' ');
        String command = space == -1 ? payload : payload.substring(0, space);
        if (command.isEmpty()) {
            return message;
        }
        boolean mapped = false;
        for (int i = 0; i < command.length(); i++) {
            char character = command.charAt(i);
            if (RUSSIAN.indexOf(character) != -1) {
                mapped = true;
            } else if (!Character.isDigit(character)) {
                return message;
            }
        }
        if (!mapped) {
            return message;
        }
        StringBuilder corrected = new StringBuilder("/");
        for (int i = 0; i < command.length(); i++) {
            int index = RUSSIAN.indexOf(command.charAt(i));
            corrected.append(index == -1 ? command.charAt(i) : LATIN.charAt(index));
        }
        if (space != -1) {
            corrected.append(payload, space, payload.length());
        }
        return corrected.toString();
    }
}

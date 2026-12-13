package dev.kuruma.api.client;

import java.util.Map;

/** Local chat drafts, opened on a fresh key press and sent only by the player. Client thread. */
public interface CommandBinds {
    int MAX_LENGTH = 256;

    /** A slash followed by a command name, within the vanilla chat limit. */
    static boolean valid(String text) {
        return text != null && text.length() > 1 && text.length() <= MAX_LENGTH && text.startsWith("/")
            && !Character.isWhitespace(text.charAt(1)) && text.codePoints().allMatch(CommandBinds::printable);
    }

    /** Whether vanilla chat accepts this character in a draft. */
    static boolean printable(int cp) {
        return !Character.isISOControl(cp) && cp != 0xA7 && cp != 0x2028 && cp != 0x2029;
    }

    /** Read-only view of the current drafts by GLFW key or mouse button. */
    Map<Integer, String> entries();

    /** Assign a draft, or remove it with a null value. */
    void set(int code, String draft);

    /** Remove all drafts. */
    void clear();
}

package dev.kuruma.render.menu;

import java.util.List;
import java.util.Locale;

/** The dock's search rules that do not need a screen: which shown name the search goes to. */
final class DockLogic {
    private DockLogic() {
    }

    /**
     * The index of the shown name that starts with the query (case ignored, surrounding blanks cut), else
     * of the first shown name; -1 when nothing shows or the query is blank.
     */
    static int bestMatch(List<String> shown, String query) {
        if (shown.isEmpty() || query.isBlank()) {
            return -1;
        }
        String wanted = query.strip().toLowerCase(Locale.ROOT);
        for (int i = 0; i < shown.size(); i++) {
            if (shown.get(i).toLowerCase(Locale.ROOT).startsWith(wanted)) {
                return i;
            }
        }
        return 0;
    }
}

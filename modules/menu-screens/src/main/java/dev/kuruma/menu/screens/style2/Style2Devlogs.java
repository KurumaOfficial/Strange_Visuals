package dev.kuruma.menu.screens.style2;

import dev.kuruma.api.localization.LocalizationService;
import java.util.ArrayList;
import java.util.List;

/**
 * The entries of style 2's devlog (ADR-0235), newest first, read from the language files:
 * {@code startscreen.style2.devlog.N.date} and {@code .lineM} for M from 1, N from 1 while an entry
 * has a date. The reference's entries are its own release notes; these are this client's.
 */
record Style2Devlogs(String date, List<String> lines) {

    static final String KEY = "startscreen.style2.devlog.";

    static List<Style2Devlogs> read(LocalizationService lang) {
        List<Style2Devlogs> entries = new ArrayList<>();
        for (int n = 1; lang.has(KEY + n + ".date"); n++) {
            List<String> lines = new ArrayList<>();
            for (int m = 1; lang.has(KEY + n + ".line" + m); m++) {
                lines.add(lang.get(KEY + n + ".line" + m));
            }
            entries.add(new Style2Devlogs(lang.get(KEY + n + ".date"), List.copyOf(lines)));
        }
        return List.copyOf(entries);
    }

    /** The height of this entry's block in the list: a heading, then 11 a line. */
    float height() {
        return 20.0f + lines.size() * 11.0f;
    }

    /** The scrollable height of {@code entries}: their blocks and 18 between them. */
    static float total(List<Style2Devlogs> entries) {
        float total = 0;
        for (int i = 0; i < entries.size(); i++) {
            total += entries.get(i).height();
            if (i < entries.size() - 1) {
                total += 18.0f;
            }
        }
        return total;
    }
}

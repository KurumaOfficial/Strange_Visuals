package dev.kuruma.menu.screens.style7;

import dev.kuruma.render.GuiTexture;

/** Style 7's eleven main menu pictures, 1920 by 1080, chosen in turn; stored by their number, "1" to "11". */
final class Style7Backgrounds {

    static final int COUNT = 11;

    private Style7Backgrounds() {
    }

    /** The stored id of picture {@code index} (from 0). */
    static String id(int index) {
        return Integer.toString(index + 1);
    }

    /** The picture of a stored id; an id that is no picture's gives the first. */
    static int index(String id) {
        try {
            int number = Integer.parseInt(id);
            return number >= 1 && number <= COUNT ? number - 1 : 0;
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    /** Picture {@code index}, drawn smooth (linear) as the reference draws it; decoded on its first draw. */
    static GuiTexture texture(int index) {
        return GuiTexture.classpath(String.format(java.util.Locale.ROOT,
            "/assets/kuruma/textures/start/style7/backgrounds/%02d.png", index + 1));
    }
}

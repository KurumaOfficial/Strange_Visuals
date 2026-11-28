package dev.kuruma.menu.screens.style6;

import dev.kuruma.render.GuiTexture;

/** Style 6's six backgrounds, in the order of its theme picker; the first is the default. */
enum Style6Background {
    CHERRY("cherry", "Cherry"),
    CALMA("calma", "Calma"),
    BLUEBERRY("blueberry", "Blueberry"),
    CHRISTMAS("christmas", "Christmas"),
    FIRE("fire", "Fire"),
    SUMMER("summer", "Summer");

    static final Style6Background DEFAULT = CHERRY;
    private static final String ROOT = "/assets/kuruma/textures/start/style6/";

    private final String id;
    private final String label;
    private final GuiTexture preview;

    Style6Background(String id, String label) {
        this.id = id;
        this.label = label;
        this.preview = GuiTexture.classpath(ROOT + "previews/" + id + ".png");
    }

    String id() {
        return id;
    }

    /** The name the picker shows: the reference's, the same in every language. */
    String label() {
        return label;
    }

    GuiTexture preview() {
        return preview;
    }

    String gif() {
        return ROOT + "backgrounds/" + id + ".gif";
    }

    /** The background with {@code id}, or the default. */
    static Style6Background byId(String id) {
        for (Style6Background background : values()) {
            if (background.id.equals(id)) {
                return background;
            }
        }
        return DEFAULT;
    }
}

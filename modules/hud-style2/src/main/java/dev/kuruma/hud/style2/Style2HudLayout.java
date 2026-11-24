package dev.kuruma.hud.style2;

/** The shared style 2 HUD elements in three layouts. */
enum Style2HudLayout {
    LEGACY("style2"),
    MODERN("style8"),
    CLASSIC("style8_classic");

    private final String id;

    Style2HudLayout(String id) {
        this.id = id;
    }

    String id() {
        return id;
    }
}

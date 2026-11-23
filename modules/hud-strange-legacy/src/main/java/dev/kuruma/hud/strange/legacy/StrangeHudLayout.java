package dev.kuruma.hud.strange.legacy;

/** The shared Strange HUD elements in three layouts. */
enum StrangeHudLayout {
    LEGACY("strange_legacy"),
    MODERN("strange_2"),
    CLASSIC("strange_classic");

    private final String id;

    StrangeHudLayout(String id) {
        this.id = id;
    }

    String id() {
        return id;
    }
}

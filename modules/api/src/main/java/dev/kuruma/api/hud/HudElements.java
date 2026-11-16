package dev.kuruma.api.hud;

/**
 * The HUD element types the client knows, with SOUP's default positions.
 *
 * <p>Features and styles refer to these constants; a new element type is added here together with
 * its view interface.
 */
public final class HudElements {

    /** The client watermark; SOUP places it at (10, 10). */
    public static final HudElementType<WatermarkView> WATERMARK =
        new HudElementType<>("watermark", WatermarkView.class, 10, 10);
    public static final HudElementType<PotionsView> POTIONS =
        new HudElementType<>("potions", PotionsView.class, 210, 10);

    private HudElements() {
    }
}

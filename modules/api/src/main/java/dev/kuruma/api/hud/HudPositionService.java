package dev.kuruma.api.hud;

/**
 * Persistent HUD positions backed by {@code config/kuruma/client.json}.
 *
 * <p>Positions are read once by an element when it is enabled and written by the HUD editor when a
 * drag ends. The underlying config service performs the atomic, debounced IO off the render
 * thread.</p>
 *
 * <p>Reads are valid from {@code Feature.onEnable} onward. Feature registration
 * ({@code onRegister}) happens before the core config service is attached and must not read
 * positions yet.</p>
 */
public interface HudPositionService {
    /**
     * Returns the stored position for an element, or the supplied defaults when none exists.
     *
     * @param elementId stable HUD element identifier
     * @param defaultX  default horizontal GUI coordinate
     * @param defaultY  default vertical GUI coordinate
     * @return stored or default position
     */
    HudPosition position(String elementId, int defaultX, int defaultY);

    /**
     * Stores a new position for an element.
     *
     * @param elementId stable HUD element identifier
     * @param x         horizontal GUI coordinate
     * @param y         vertical GUI coordinate
     */
    void setPosition(String elementId, int x, int y);
}

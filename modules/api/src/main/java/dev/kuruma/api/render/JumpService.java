package dev.kuruma.api.render;

/**
 * Local-player jump bridge shared between the living-entity hook and the JumpCircles feature.
 *
 * <p>The hook publishes the player's take-off position on the client thread; the feature installs
 * a single listener while enabled. The listener contract deliberately carries plain coordinates so
 * the feature does not need an entity reference or a Minecraft type in its tests.</p>
 */
public interface JumpService {
    /**
     * Installs the active listener, replacing any previous listener.
     *
     * @param listener jump listener
     */
    void listen(JumpListener listener);

    /**
     * Removes the active listener.
     */
    void clear();

    /**
     * Publishes a local-player jump.
     *
     * @param x take-off x
     * @param y take-off y
     * @param z take-off z
     */
    void onJump(double x, double y, double z);

    /**
     * Receives local-player jump positions.
     */
    @FunctionalInterface
    interface JumpListener {
        /**
         * Called once per local-player jump.
         *
         * @param x take-off x
         * @param y take-off y
         * @param z take-off z
         */
        void onJump(double x, double y, double z);
    }
}

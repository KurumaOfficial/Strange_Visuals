package Holo.Project.api.feature.settings;

/**
 * Render-state contract for the PlayerInfo HUD element.
 *
 * <p>Implemented by {@code PlayerInfoFeature}. HUD theme renderers consume this interface
 * instead of accessing game/feature state directly, keeping layout/animation logic decoupled.</p>
 *
 * <p>Registered in {@link Holo.Project.api.service.ServiceRegistry} during
 * {@code PlayerInfoFeature.onRegister(...)}. Also consumed by
 * {@code MixinClientPlayNetworkHandler} to forward TPS packets.</p>
 *
 * <h2>1:1 маппинг оригинала (modules/hud/PlayerInfo.java):</h2>
 * <pre>
 * position            SelectSetting   "Horizontal"|"Vertical"  default="Horizontal"
 * style               SelectSetting   "Mono"|"Split"           default="Split"
 * showBackground      BooleanSetting                           default=true
 * coloredSeparators   BooleanSetting   visible: Horizontal+Mono default=false
 * separatorGradient   BooleanSetting   visible: coloredSep+H+M  default=false
 * playerInfoComponents MultiSelectSetting "BPS"|"TPS"|"XYZ"   default=all
 * </pre>
 *
 * @author Kuruma
 * @since 4.0.0
 */
public interface PlayerInfoHudSettings {

    // ─── Settings (read) ─────────────────────────────────────────────────────

    /**
     * Whether the position mode is "Vertical" (components stacked in a column)
     * vs "Horizontal" (components laid out in a row).
     * Maps 1:1 to original {@code position} SelectSetting.
     */
    boolean isVertical();

    /**
     * Whether the style is "Split" (each component in its own box)
     * vs "Mono" (all components in one shared box).
     * Maps 1:1 to original {@code style} SelectSetting.
     */
    boolean isSplitStyle();

    /**
     * Whether to draw a background box behind the panel.
     * Maps 1:1 to original {@code showBackground} BooleanSetting.
     */
    boolean showBackground();

    /**
     * Whether to draw coloured separator lines between components.
     * Only meaningful when {@code !isVertical() && !isSplitStyle()}.
     * Maps 1:1 to original {@code coloredSeparators} BooleanSetting.
     */
    boolean coloredSeparators();

    /**
     * Whether separator lines should animate as a gradient.
     * Only meaningful when {@link #coloredSeparators()}, {@code !isVertical()},
     * and {@code !isSplitStyle()}.
     * Maps 1:1 to original {@code separatorGradient} BooleanSetting.
     */
    boolean separatorGradient();

    /**
     * Whether the BPS component is enabled.
     * Maps 1:1 to "BPS" selection in original {@code playerInfoComponents} MultiSelectSetting.
     */
    boolean isBpsEnabled();

    /**
     * Whether the TPS component is enabled.
     * Maps 1:1 to "TPS" selection in original {@code playerInfoComponents} MultiSelectSetting.
     */
    boolean isTpsEnabled();

    /**
     * Whether the XYZ component is enabled.
     * Maps 1:1 to "XYZ" selection in original {@code playerInfoComponents} MultiSelectSetting.
     */
    boolean isXyzEnabled();

    // ─── Live data from feature state (read) ─────────────────────────────────

    /**
     * Smoothed BPS value (blocks per second), updated each game tick.
     * Raw BPS = sqrt(dx² + dy² + dz²) * 20, smoothed via linear interpolation.
     * 1:1 with original {@code BPSComponent}: getSpeedSqrt(player) * 20.0.
     */
    float smoothedBps();

    /**
     * Smoothed TPS value, updated each game tick via lerp towards raw TPS.
     * Raw TPS is captured from {@code WorldTimeUpdateS2CPacket}.
     * 1:1 with original {@code TPSComponent.tick()}: tpsValue = interpolate(tpsValue, ServerUtil.TPS).
     */
    float smoothedTps();

    /**
     * Last known player X coordinate (integer block position).
     * Updated each tick via {@code player.getBlockPos().getX()}.
     * 1:1 with original {@code XYZComponent.tick()}: lastPos = mc.player.getBlockPos().
     */
    int lastX();

    /**
     * Last known player Y coordinate (integer block position).
     */
    int lastY();

    /**
     * Last known player Z coordinate (integer block position).
     */
    int lastZ();

    /**
     * Chat-hide animation alpha for Vertical mode (0.0 → 1.0).
     * 1.0 = fully visible. Fades to 0.0 when the chat screen is open.
     * Always returns 1.0 in Horizontal mode.
     * 1:1 with original {@code chatHideAnimation}: DecelerateAnimation(250ms, 1.0).
     */
    float chatHideAlpha();

    // ─── Events (write) ──────────────────────────────────────────────────────

    /**
     * Called by {@code MixinClientPlayNetworkHandler} when a
     * {@code WorldTimeUpdateS2CPacket} is received.
     *
     * <p>Used for raw TPS calculation:
     * {@code rawTps = clamp(20 * 1e9 / deltaNanos, 0, 20)}.</p>
     *
     * <p>1:1 with original {@code ServerUtil.packet(PacketEvent e)} which intercepts
     * the same packet to update {@code ServerUtil.TPS}.</p>
     */
    void onWorldTimeUpdate();
}

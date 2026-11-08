package dev.kuruma.api.world;

/**
 * Server tick-rate estimate shared by world/HUD features.
 *
 * <p>Kuruma measures the interval between vanilla {@code ClientboundSetTimePacket} updates, which
 * the server sends every 20 ticks. A slower packet cadence therefore reports a TPS below 20.</p>
 */
public interface ServerTpsService {
    /**
     * Returns the latest clamped server TPS estimate.
     *
     * @return TPS in {@code [0, 20]}
     */
    float tps();
}

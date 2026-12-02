package dev.kuruma.features.visuals;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LightLayer;
import org.joml.Vector3f;

/**
 * The light the kill scenes are painted with: where the sun (or at night the moon) stands for the time of day,
 * and how bright the sky and lamps are at the place (ADR-0270, ADR-0271).
 */
final class SceneLight {

    /** Towards the light, unit length. */
    final Vector3f direction = new Vector3f(0.0f, 1.0f, 0.0f);
    /** 1 in full day outside, down to about a third at night or underground. */
    float ambient = 1.0f;

    /** The sun's direction for a day time in ticks: east at dawn, overhead at noon, west at dusk. */
    static Vector3f sun(long dayTime) {
        double d = ((dayTime % 24000L) + 24000L) % 24000L / 24000.0 - 0.25;
        d -= Math.floor(d);
        double e = 0.5 - Math.cos(d * Math.PI) / 2.0;
        double angle = (d * 2.0 + e) / 3.0 * Math.PI * 2.0;
        return new Vector3f((float) -Math.sin(angle), (float) Math.cos(angle), 0.18f).normalize();
    }

    /** How bright the day is for a sun direction: 0 with the sun well below the horizon, 1 above it. */
    static float daylight(Vector3f sun) {
        float t = Math.clamp((sun.y + 0.12f) / 0.37f, 0.0f, 1.0f);
        return t * t * (3.0f - 2.0f * t);
    }

    void update(ClientLevel level, BlockPos at, float wet) {
        Vector3f sun = sun(level.getDayTime());
        float day = daylight(sun);
        direction.set(sun);
        if (sun.y < 0.0f) {
            direction.negate();
        }
        direction.y = Math.max(direction.y, 0.12f);
        direction.normalize();
        float sky = level.getBrightness(LightLayer.SKY, at) / 15.0f;
        float block = level.getBrightness(LightLayer.BLOCK, at) / 15.0f;
        float light = Math.max(sky * (0.18f + 0.82f * day), block * 0.85f);
        ambient = (0.32f + 0.68f * light) * (1.0f - 0.18f * wet);
    }
}

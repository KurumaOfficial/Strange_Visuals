package dev.kuruma.devtools.debug;

import com.google.gson.JsonObject;
import dev.kuruma.features.client.render.WorldCullFrustum;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldExtractionContext;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3fc;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Debug-only probe for the extraction frustum handed to world render callbacks.
 *
 * <p>The probe answers two questions on a live frame: whether {@link
 * WorldExtractionContext#frustum()} is present, and whether the frustum actually classifies a box
 * in front of the camera as visible while classifying a box behind it as culled. Debug builds only;
 * the release bundle does not contain {@code kuruma-devtools}.</p>
 */
public final class FrustumProbe {
    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/devtools");
    private static final double TEST_DISTANCE = 4.0;
    private static final double TEST_HALF_SIZE = 0.5;
    private static final WorldCullFrustum RECREATED = new WorldCullFrustum();

    private static long frames;
    private static long nullFrames;
    private static long presentFrames;
    private static long frontVisible;
    private static long backVisible;
    private static long frontPointVisible;
    private static long backPointVisible;
    private static long recreatedMismatch;
    private static boolean firstFrameLogged;

    private FrustumProbe() {
    }

    /**
     * Records one extraction pass.
     *
     * @param context extraction context
     */
    public static void onExtraction(WorldExtractionContext context) {
        frames++;
        Frustum frustum = context.frustum();
        if (frustum == null) {
            nullFrames++;
            if (!firstFrameLogged) {
                firstFrameLogged = true;
                LOGGER.info("Frustum probe first frame: present=false");
            }
            return;
        }
        presentFrames++;
        Vec3 position = context.camera().position();
        Vector3fc forward = context.camera().forwardVector();
        AABB frontBox = box(position, forward, 1.0f);
        AABB backBox = box(position, forward, -1.0f);
        boolean front = frustum.isVisible(frontBox);
        boolean back = frustum.isVisible(backBox);
        boolean frontPoint = frustum.pointInFrustum(
            position.x + forward.x() * TEST_DISTANCE,
            position.y + forward.y() * TEST_DISTANCE,
            position.z + forward.z() * TEST_DISTANCE
        );
        boolean backPoint = frustum.pointInFrustum(
            position.x - forward.x() * TEST_DISTANCE,
            position.y - forward.y() * TEST_DISTANCE,
            position.z - forward.z() * TEST_DISTANCE
        );
        RECREATED.capture(context);
        boolean recreatedFront = RECREATED.isVisible(
            frontBox.minX,
            frontBox.minY,
            frontBox.minZ,
            frontBox.maxX,
            frontBox.maxY,
            frontBox.maxZ
        );
        boolean recreatedBack = RECREATED.isVisible(
            backBox.minX,
            backBox.minY,
            backBox.minZ,
            backBox.maxX,
            backBox.maxY,
            backBox.maxZ
        );
        if (front != recreatedFront || back != recreatedBack) {
            recreatedMismatch++;
        }
        if (front) {
            frontVisible++;
        }
        if (back) {
            backVisible++;
        }
        if (frontPoint) {
            frontPointVisible++;
        }
        if (backPoint) {
            backPointVisible++;
        }
        if (!firstFrameLogged) {
            firstFrameLogged = true;
            LOGGER.info(
                "Frustum probe first frame: present=true frontBox={} backBox={} frontPoint={} backPoint={} recreatedFront={} recreatedBack={}",
                front,
                back,
                frontPoint,
                backPoint,
                recreatedFront,
                recreatedBack
            );
        }
    }

    private static AABB box(Vec3 position, Vector3fc forward, float sign) {
        double centerX = position.x + forward.x() * TEST_DISTANCE * sign;
        double centerY = position.y + forward.y() * TEST_DISTANCE * sign;
        double centerZ = position.z + forward.z() * TEST_DISTANCE * sign;
        return new AABB(
            centerX - TEST_HALF_SIZE,
            centerY - TEST_HALF_SIZE,
            centerZ - TEST_HALF_SIZE,
            centerX + TEST_HALF_SIZE,
            centerY + TEST_HALF_SIZE,
            centerZ + TEST_HALF_SIZE
        );
    }

    /**
     * Returns the probe counters for the debug API.
     *
     * @return JSON snapshot
     */
    public static JsonObject snapshot() {
        JsonObject root = new JsonObject();
        root.addProperty("frames", frames);
        root.addProperty("null", nullFrames);
        root.addProperty("present", presentFrames);
        root.addProperty("frontBoxVisible", frontVisible);
        root.addProperty("backBoxVisible", backVisible);
        root.addProperty("frontPointVisible", frontPointVisible);
        root.addProperty("backPointVisible", backPointVisible);
        root.addProperty("recreatedMismatch", recreatedMismatch);
        return root;
    }

    /** Clears all counters. */
    public static void reset() {
        frames = 0L;
        nullFrames = 0L;
        presentFrames = 0L;
        frontVisible = 0L;
        backVisible = 0L;
        frontPointVisible = 0L;
        backPointVisible = 0L;
        recreatedMismatch = 0L;
        firstFrameLogged = false;
    }
}

package dev.kuruma.api.client;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;

/**
 * Rings running out from a marked target's visible silhouette on screen (Target Render, ADR-0120).
 * The hooks put the marked entity's depth-writing models into a mask; the render module draws the
 * rings round the part of the mask nothing in the world hides.
 */
public interface TargetRings {

    /** Fixes the target of the mask before the world extracts entity render states. */
    default void beginFrame() {
    }

    /** Whether {@code entity}'s models go into this frame's mask. */
    boolean marks(Entity entity);

    /** The rings to draw this frame, or {@code null} for none. */
    Look look();

    /**
     * How the rings look, in pixels of the main frame: {@code step} between rings, {@code width}
     * of a ring, {@code range} from the silhouette at which they are gone, {@code speed} the rings
     * travel per second; {@code rgb} their colour; {@code box} the target's bounding box, which
     * bounds the part of the screen the rings can reach.
     */
    record Look(float step, float width, float range, float speed, int rgb, AABB box) {
    }
}

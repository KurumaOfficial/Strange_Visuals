package dev.kuruma.features.visuals.lightwear;

import org.joml.Vector3f;

/**
 * A tube swept along a path one ring at a time (ADR-0191). Each ring is an ellipse of {@code sides}
 * points around its centre; consecutive rings are joined by solid quads, and by rim quads whenever
 * either ring asks for a rim.
 *
 * <p>Two ways to orient a ring. {@link #follow} carries the previous ring's frame along the path
 * (the "right" axis is the old one with its component along the new heading removed), aims the ring
 * along the bisector of the old and new headings and widens it at a bend by
 * 1 / max(0.55, cos(bend / 2)), so a sharp turn does not pinch. {@link #flat} sets the ring's
 * "right" axis from a given direction instead (blades and feathers that must stay flat), without
 * bisecting or widening; if that direction lies along the heading it falls back to {@link #follow}.
 */
public final class WearTube {

    private static final int MOST_SIDES = 24;
    private static final float THINNEST = 1.0e-4f;

    private final WearMesh mesh;
    private final Vector3f[] lastPoint = points();
    private final Vector3f[] lastNormal = points();
    private final Vector3f[] point = points();
    private final Vector3f[] normal = points();
    private final Vector3f right = new Vector3f();
    private final Vector3f up = new Vector3f();
    private final Vector3f aim = new Vector3f();
    private final Vector3f previousAim = new Vector3f();
    private final Vector3f work = new Vector3f();
    private int sides;
    private boolean open;
    private int lastColor;
    private float lastRim;

    public WearTube(WearMesh mesh) {
        this.mesh = mesh;
    }

    private static Vector3f[] points() {
        Vector3f[] array = new Vector3f[MOST_SIDES];
        for (int i = 0; i < MOST_SIDES; i++) {
            array[i] = new Vector3f();
        }
        return array;
    }

    /** Starts a new tube whose rings have {@code count} sides (3…24). */
    public void start(int count) {
        sides = Math.clamp(count, 3, MOST_SIDES);
        open = false;
    }

    /**
     * Adds a ring at {@code centre} facing {@code heading}, half-widths {@code wide} along its right
     * axis and {@code tall} along its up axis, in {@code argb}; a rim of {@code rimRgb} at
     * {@code rimStrength} (averaged with the previous ring's) where {@code rimStrength} or the
     * previous one is above zero.
     */
    public void follow(Vector3f centre, Vector3f heading, float wide, float tall, int argb, float rimStrength, int rimRgb) {
        direction(heading);
        float widen = 1.0f;
        if (open) {
            float bend = previousAim.dot(aim);
            work.set(previousAim).add(aim);
            previousAim.set(aim);
            if (work.lengthSquared() > 1.0e-8f) {
                aim.set(work).normalize();
                widen = 1.0f / Math.max(0.55f, (float) Math.sqrt(Math.max(0.0, (1.0 + bend) * 0.5)));
            }
        } else {
            previousAim.set(aim);
        }
        if (open) {
            work.set(right).fma(-right.dot(aim), aim);
            if (work.lengthSquared() < 1.0e-9f) {
                work.set(up).fma(-up.dot(aim), aim);
            }
            right.set(work).normalize();
        } else {
            if (Math.abs(aim.y) > 0.97f) {
                up.set(0.0f, 0.0f, 1.0f);
            } else {
                up.set(0.0f, 1.0f, 0.0f);
            }
            aim.cross(up, right).normalize();
        }
        right.cross(aim, up).normalize();
        ring(centre, wide * widen, tall * widen, argb, rimStrength, rimRgb);
    }

    /** As {@link #follow}, but the ring's right axis is {@code flatAlong} made square to the heading. */
    public void flat(Vector3f centre, Vector3f heading, Vector3f flatAlong, float wide, float tall, int argb,
                     float rimStrength, int rimRgb) {
        direction(heading);
        work.set(flatAlong).fma(-flatAlong.dot(aim), aim);
        if (work.lengthSquared() < 1.0e-9f) {
            follow(centre, heading, wide, tall, argb, rimStrength, rimRgb);
            return;
        }
        right.set(work).normalize();
        right.cross(aim, up).normalize();
        ring(centre, wide, tall, argb, rimStrength, rimRgb);
    }

    private void direction(Vector3f heading) {
        if (heading.lengthSquared() < 1.0e-9f) {
            aim.set(0.0f, 0.0f, -1.0f);
        } else {
            aim.set(heading).normalize();
        }
    }

    private void ring(Vector3f centre, float wide, float tall, int argb, float rimStrength, int rimRgb) {
        float normalWide = Math.max(tall, THINNEST);
        float normalTall = Math.max(wide, THINNEST);
        for (int i = 0; i < sides; i++) {
            double angle = Math.PI * 2.0 * i / sides;
            float c = (float) Math.cos(angle);
            float s = (float) Math.sin(angle);
            point[i].set(centre).fma(c * wide, right).fma(s * tall, up);
            normal[i].zero().fma(c * normalWide, right).fma(s * normalTall, up).normalize();
        }
        if (open) {
            boolean rim = rimStrength > 0.0f || lastRim > 0.0f;
            float rimMean = (lastRim + rimStrength) * 0.5f;
            for (int i = 0; i < sides; i++) {
                int j = i + 1 == sides ? 0 : i + 1;
                mesh.solid(lastPoint[i], lastPoint[j], point[j], point[i], lastNormal[i], lastNormal[j], normal[j],
                    normal[i], lastColor, lastColor, argb, argb);
                if (rim) {
                    mesh.rim(lastPoint[i], lastPoint[j], point[j], point[i], lastNormal[i], lastNormal[j], normal[j],
                        normal[i], rimRgb, rimMean);
                }
            }
        }
        for (int i = 0; i < sides; i++) {
            lastPoint[i].set(point[i]);
            lastNormal[i].set(normal[i]);
        }
        lastColor = argb;
        lastRim = rimStrength;
        open = true;
    }
}

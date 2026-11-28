package dev.kuruma.render.hud;

import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import net.minecraft.client.gui.GuiGraphics;

/**
 * A turning neon edge round a rounded box (ADR-0187): the outline walked in short segments, each
 * as strong as {@code (1 - s)^3} of the accent, where {@code s} runs from 0 to 1 over each half
 * turn of the angle from the box's centre, measured from {@code rotation}. Two bright heads chase
 * each other round the box. No points are kept: the walk is computed while it is drawn.
 */
final class ConicBorder {

    private static final int ARC_STEPS = 8;
    private static final int EDGE_STEPS = 10;

    private ConicBorder() {
    }

    static void draw(GuiGraphics graphics, float x, float y, float width, float height, float radius, float thickness,
                     int accent, float rotation, float alpha) {
        float r = Math.min(radius, Math.min(width, height) / 2);
        float centerX = x + width / 2;
        float centerY = y + height / 2;
        int points = 4 * (ARC_STEPS + 1) + 4 * (EDGE_STEPS - 1);
        float firstX = 0;
        float firstY = 0;
        float lastX = 0;
        float lastY = 0;
        for (int i = 0; i <= points; i++) {
            int index = i % points;
            float px = pointX(index, x, width, r);
            float py = pointY(index, y, height, r);
            if (i == 0) {
                firstX = px;
                firstY = py;
            } else {
                float midX = (lastX + px) / 2;
                float midY = (lastY + py) / 2;
                int color = Argb.fade(accent, strength(midX - centerX, midY - centerY, rotation) * alpha);
                Draw.line(graphics, lastX, lastY, i == points ? firstX : px, i == points ? firstY : py, thickness, color);
            }
            lastX = px;
            lastY = py;
        }
    }

    /** How strong the edge is at an offset from the centre: {@code (1 - s)^3} over each half turn. */
    static float strength(float dx, float dy, float rotation) {
        double turn = Math.PI * 2;
        double t = ((Math.atan2(dy, dx) - rotation) % turn + turn) % turn;
        double s = (t / Math.PI) % 1.0;
        return (float) Math.pow(1 - s, 3);
    }

    private static float pointX(int index, float x, float width, float r) {
        return walk(index, true, x, width, r);
    }

    private static float pointY(int index, float y, float height, float r) {
        return walk(index, false, y, height, r);
    }

    /**
     * The walk's point {@code index}: the top right corner's arc from -90 to 0 degrees, the right
     * edge, the bottom right arc, the bottom edge, and so on clockwise; arcs in nine points, edges
     * in nine inner points.
     */
    private static float walk(int index, boolean horizontal, float start, float size, float r) {
        int arc = ARC_STEPS + 1;
        int edge = EDGE_STEPS - 1;
        int side = index / (arc + edge);
        int within = index % (arc + edge);
        float end = start + size;
        if (within < arc) {
            double angle = Math.toRadians(-90 + side * 90 + 90.0 * within / ARC_STEPS);
            float cornerX = side == 0 || side == 1 ? end - r : start + r;
            float cornerY = side == 1 || side == 2 ? end - r : start + r;
            // The corner's centre depends on the axis being walked.
            if (horizontal) {
                return cornerX + (float) Math.cos(angle) * r;
            }
            return cornerY + (float) Math.sin(angle) * r;
        }
        float t = (within - arc + 1) / (float) EDGE_STEPS;
        return switch (side) {
            // Right edge, downwards.
            case 0 -> horizontal ? end : start + r + (size - 2 * r) * t;
            // Bottom edge, leftwards.
            case 1 -> horizontal ? end - r - (size - 2 * r) * t : end;
            // Left edge, upwards.
            case 2 -> horizontal ? start : end - r - (size - 2 * r) * t;
            // Top edge, rightwards.
            default -> horizontal ? start + r + (size - 2 * r) * t : start;
        };
    }
}

package dev.kuruma.hud.soup;

import dev.kuruma.api.hud.CrossHairView;
import dev.kuruma.api.hud.CrossHairView.Shape;
import dev.kuruma.api.hud.CrossHairView.Style;
import dev.kuruma.render.Draw;
import net.minecraft.client.gui.GuiGraphics;

/**
 * Strange Visuals' custom crosshair: lines, a dot, a circle or brackets, with a black rim. While the
 * attack recharges the shape spreads up to 4 units; over a living target it turns to the target
 * colour, before a critical hit to the crit colour, and on a hit to the hit colour, with four
 * dotted strokes flying out diagonally. Each of these eases at its own rate per second, as the
 * reference eases them. Shapes are the reference's: boxes and rings with a one-unit soft edge.
 */
final class StrangeCrossHair {

    private static final float DIAGONAL = 0.70710677f;
    private static final float[] MARKER_DX = {DIAGONAL, -DIAGONAL, -DIAGONAL, DIAGONAL};
    private static final float[] MARKER_DY = {DIAGONAL, DIAGONAL, -DIAGONAL, -DIAGONAL};
    private static final long HIT_PULSE_MILLIS = 220;

    private float gap;
    private float target;
    private float crit;
    private float hit;
    private long lastMs = System.currentTimeMillis();

    void draw(GuiGraphics graphics, CrossHairView view, float cx, float cy) {
        Shape shape = view.shape();
        long now = System.currentTimeMillis();
        float dt = Math.min((now - lastMs) / 1000.0f, 0.05f);
        lastMs = now;

        float cooldown = view.attackCharge();
        long sinceHit = now - view.lastHit();
        float pulse = view.lastHit() <= 0 || sinceHit >= HIT_PULSE_MILLIS ? 0 : 1.0f - sinceHit / (float) HIT_PULSE_MILLIS;
        boolean dynamic = view.style() != Style.DOT && shape.dynamic();
        gap = smooth(gap, dynamic ? (1.0f - cooldown) * 4.0f : 0, dt, 14.0f);
        target = smooth(target, shape.targetHighlight() && view.onLivingTarget() ? 1.0f : 0.0f, dt, 10.0f);
        crit = smooth(crit, shape.targetHighlight() && view.critReady() ? 1.0f : 0.0f, dt, 11.0f);
        hit = smooth(hit, shape.hitMarker() && pulse > 0.01f ? pulse : 0.0f, dt, 16.0f);

        int alpha = clamp(shape.opacity());
        int color = withAlpha(shape.color(), alpha);
        if (target > 0.005f) {
            color = lerp(color, withAlpha(shape.targetColor(), alpha), target * 0.85f);
        }
        if (crit > 0.005f) {
            color = lerp(color, withAlpha(shape.critColor(), alpha), crit * 0.9f);
        }
        if (hit > 0.005f) {
            color = lerp(color, withAlpha(shape.hitColor(), alpha), hit * 0.8f);
        }
        int rim = clamp((int) (alpha * 0.55f)) << 24;
        boolean outline = shape.outline();

        switch (view.style()) {
            case DOT -> circle(graphics, cx, cy, shape.size() / 2.0f, color, rim, outline);
            case CIRCLE -> {
                ring(graphics, cx, cy, shape.size() + gap, shape.thickness(), color, rim, outline);
                if (shape.dot()) {
                    circle(graphics, cx, cy, Math.max(1.5f, shape.thickness() * 0.5f), color, rim, outline);
                }
            }
            case BRACKETS -> {
                brackets(graphics, cx, cy, shape.size(), shape.thickness(), shape.gap() + gap, color, rim, outline);
                if (shape.dot()) {
                    circle(graphics, cx, cy, Math.max(1.5f, shape.thickness() * 0.45f), color, rim, outline);
                }
            }
            default -> {
                lines(graphics, cx, cy, shape.size(), shape.thickness(), shape.gap() + gap, color, rim, outline);
                if (shape.dot()) {
                    circle(graphics, cx, cy, Math.max(1.5f, shape.thickness() * 0.45f), color, rim, outline);
                }
            }
        }
        if (shape.hitMarker() && hit > 0.01f) {
            float thickness = view.style() == Style.DOT ? 2.0f : shape.thickness();
            marker(graphics, cx, cy, hit, alpha, thickness, shape.hitColor(), outline);
        }
    }

    private static void lines(GuiGraphics g, float cx, float cy, float length, float th, float gap, int color, int rim,
                              boolean outline) {
        float h = th / 2.0f;
        segment(g, cx - h, cy - gap - length, th, length, color, rim, outline);
        segment(g, cx - h, cy + gap, th, length, color, rim, outline);
        segment(g, cx - gap - length, cy - h, length, th, color, rim, outline);
        segment(g, cx + gap, cy - h, length, th, color, rim, outline);
    }

    private static void brackets(GuiGraphics g, float cx, float cy, float length, float th, float gap, int color, int rim,
                                 boolean outline) {
        float arm = Math.max(3.0f, length * 0.6f);
        float off = gap + arm;
        segment(g, cx - off, cy - off, arm, th, color, rim, outline);
        segment(g, cx - off, cy - off, th, arm, color, rim, outline);
        segment(g, cx + off - arm, cy - off, arm, th, color, rim, outline);
        segment(g, cx + off - th, cy - off, th, arm, color, rim, outline);
        segment(g, cx - off, cy + off - th, arm, th, color, rim, outline);
        segment(g, cx - off, cy + off - arm, th, arm, color, rim, outline);
        segment(g, cx + off - arm, cy + off - th, arm, th, color, rim, outline);
        segment(g, cx + off - th, cy + off - arm, th, arm, color, rim, outline);
    }

    private static void ring(GuiGraphics g, float cx, float cy, float radius, float thickness, int color, int rim,
                             boolean outline) {
        float r = Math.max(4.0f, radius);
        float th = Math.max(0.5f, Math.min(thickness, r * 0.35f));
        if (outline) {
            float outer = r + 1.0f;
            Draw.insetBorder(g, cx - outer, cy - outer, outer * 2.0f, outer * 2.0f, outer, th + 2.0f, rim);
        }
        Draw.insetBorder(g, cx - r, cy - r, r * 2.0f, r * 2.0f, r, th, color);
    }

    private static void circle(GuiGraphics g, float cx, float cy, float radius, int color, int rim, boolean outline) {
        float r = Math.max(1.5f, radius);
        if (outline) {
            float outer = r + 1.0f;
            Draw.insetRect(g, cx - outer, cy - outer, outer * 2.0f, outer * 2.0f, outer,
                Math.max(0.2f, Math.min(1.0f, outer / 8.0f)), rim);
        }
        Draw.insetRect(g, cx - r, cy - r, r * 2.0f, r * 2.0f, r, Math.max(0.2f, Math.min(1.0f, r / 8.0f)), color);
    }

    private static void segment(GuiGraphics g, float x, float y, float w, float h, int color, int rim, boolean outline) {
        if (outline) {
            Draw.insetRect(g, x - 1.0f, y - 1.0f, w + 2.0f, h + 2.0f, 0, 1, rim);
        }
        Draw.insetRect(g, x, y, w, h, 0, 1, color);
    }

    /** Four diagonal strokes of overlapping dots, longer while the hit is fresh. */
    private static void marker(GuiGraphics g, float cx, float cy, float factor, int baseAlpha, float baseThickness,
                               int hitColor, boolean outline) {
        float length = 5.0f * factor;
        float innerGap = 3.0f;
        float dotR = Math.max(1.0f, baseThickness * 0.4f);
        int alpha = clamp((int) (baseAlpha * factor * 0.9f));
        int color = withAlpha(hitColor, alpha);
        int rim = clamp((int) (alpha * 0.4f)) << 24;
        for (int i = 0; i < 4; i++) {
            float x1 = cx + MARKER_DX[i] * innerGap;
            float y1 = cy + MARKER_DY[i] * innerGap;
            float x2 = cx + MARKER_DX[i] * (innerGap + length);
            float y2 = cy + MARKER_DY[i] * (innerGap + length);
            int steps = Math.max(6, (int) (length / 0.4f));
            if (outline) {
                float outer = dotR + 1.0f;
                for (int s = 0; s <= steps; s++) {
                    float t = s / (float) steps;
                    round(g, x1 + (x2 - x1) * t - outer, y1 + (y2 - y1) * t - outer, outer * 2.0f, outer, rim);
                }
            }
            for (int s = 0; s <= steps; s++) {
                float t = s / (float) steps;
                round(g, x1 + (x2 - x1) * t - dotR, y1 + (y2 - y1) * t - dotR, dotR * 2.0f, dotR, color);
            }
        }
    }

    private static void round(GuiGraphics g, float x, float y, float size, float radius, int color) {
        Draw.insetRect(g, x, y, size, size, radius, Math.max(0.2f, Math.min(1.0f, radius / 6.0f)), color);
    }

    private static float smooth(float current, float target, float dt, float speed) {
        float diff = target - current;
        if (Math.abs(diff) < 0.001f) {
            return target;
        }
        return current + diff * Math.min(dt * speed, 1.0f);
    }

    private static int withAlpha(int rgb, int alpha) {
        return alpha << 24 | rgb & 0xFFFFFF;
    }

    /** The reference's colour blend: each channel, alpha too, rounded. */
    private static int lerp(int from, int to, float t) {
        if (t <= 0.0f) {
            return from;
        }
        if (t >= 1.0f) {
            return to;
        }
        int a = clamp(Math.round((from >>> 24) + ((to >>> 24) - (from >>> 24)) * t));
        int r = clamp(Math.round((from >> 16 & 0xFF) + ((to >> 16 & 0xFF) - (from >> 16 & 0xFF)) * t));
        int g = clamp(Math.round((from >> 8 & 0xFF) + ((to >> 8 & 0xFF) - (from >> 8 & 0xFF)) * t));
        int b = clamp(Math.round((from & 0xFF) + ((to & 0xFF) - (from & 0xFF)) * t));
        return a << 24 | r << 16 | g << 8 | b;
    }

    private static int clamp(int value) {
        return Math.max(0, Math.min(255, value));
    }
}

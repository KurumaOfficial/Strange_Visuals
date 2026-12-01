package dev.kuruma.render;

import dev.kuruma.api.hud.CrossHairView;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The ninth style's hit marker (ADR-0259): after a landed attack four diagonal ticks leave the
 * centre of the screen, drift outward and fade, over any crosshair look. It draws from what the
 * player just did, nothing about the target.
 */
final class HitMarkerOverlay {

    /** How far the ticks drift outward over their life, as a share of their length. */
    static final float DRIFT = 0.6f;

    private HitMarkerOverlay() {
    }

    /** How opaque the marker is {@code ageSeconds} after the hit: 1 at once, 0 after {@code seconds}, eased out. */
    static float opacity(float ageSeconds, float seconds) {
        if (seconds <= 0 || ageSeconds < 0 || ageSeconds >= seconds) {
            return 0;
        }
        float left = 1 - ageSeconds / seconds;
        return left * left;
    }

    /** Draws the marker around ({@code centreX}, {@code centreY}) if the view has one on and a hit is fresh. */
    static void draw(GuiGraphics graphics, CrossHairView view, float centreX, float centreY, long nowMillis) {
        CrossHairView.HitMarker marker = view.hitMarker9();
        long hit = view.lastHit();
        if (!marker.enabled() || hit <= 0) {
            return;
        }
        float age = (nowMillis - hit) / 1000f;
        float opacity = opacity(age, marker.seconds());
        if (opacity <= 0) {
            return;
        }
        int color = Argb.fade(marker.color(), opacity);
        float drift = marker.size() * DRIFT * (age / marker.seconds());
        int length = Math.max(2, Math.round(marker.size()));
        int thickness = marker.thickness();
        for (int quadrant = 0; quadrant < 4; quadrant++) {
            int dx = (quadrant & 1) == 0 ? 1 : -1;
            int dy = (quadrant & 2) == 0 ? 1 : -1;
            for (int step = 0; step < length; step++) {
                float distance = marker.gap() + drift + step;
                int x = Math.round(centreX + dx * distance) - (dx < 0 ? thickness : 0);
                int y = Math.round(centreY + dy * distance) - (dy < 0 ? thickness : 0);
                graphics.fill(x, y, x + thickness, y + thickness, color);
            }
        }
    }
}

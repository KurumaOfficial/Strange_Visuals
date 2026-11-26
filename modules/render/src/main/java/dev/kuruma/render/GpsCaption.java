package dev.kuruma.render;

import dev.kuruma.api.hud.GpsView;

/** Positions a GPS pin and its caption inside a HUD viewport. */
public record GpsCaption(float pinX, float pinY, float cardX, float cardY, float cardWidth) {
    private static final float MARGIN = 4f;
    private static final float GAP = 4f;
    private static final float HEIGHT = 18f;

    public static GpsCaption around(GpsView.Style2Marker marker, float viewportWidth, float viewportHeight,
                                    float labelWidth) {
        float side = marker.size();
        float x = fit(marker.x(), side, viewportWidth);
        float y = fit(marker.y(), side, viewportHeight);
        float width = Math.max(28f, labelWidth + 8f);
        float below = y + side + GAP;
        float captionY = below > viewportHeight - HEIGHT - MARGIN ? y - GAP - HEIGHT : below;
        return new GpsCaption(x, y, fit(x + side / 2f, width, viewportWidth), captionY, width);
    }

    private static float fit(float center, float extent, float viewport) {
        return Math.clamp(center - extent / 2f, MARGIN, viewport - extent - MARGIN);
    }
}

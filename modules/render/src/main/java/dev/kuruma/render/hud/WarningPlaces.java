package dev.kuruma.render.hud;

import dev.kuruma.api.hud.HitCounterView;
import dev.kuruma.api.hud.LowHpView;

/**
 * Where the low health warning and the hit counter sit, the same in every HUD style: the places
 * of style 6's reference. Lengths are in the style's unit; {@code factor} is GUI units per unit
 * (1 for a style drawn in GUI units), as the game's hotbar is measured in GUI units.
 */
public final class WarningPlaces {

    /** The hotbar and the first row of hearts, in GUI units. */
    private static final float HOTBAR = 55;
    /** One more row of hearts. */
    private static final float HEART_ROW = 10;
    /** How far under the crosshair the warning and the counter sit. */
    private static final float UNDER_CROSSHAIR = 34;

    private WarningPlaces() {
    }

    /** The vertical middle of the low health heart. */
    public static float lowHpMiddle(LowHpView view, float screenHeight, float factor) {
        return switch (view.placement()) {
            case UNDER_CROSSHAIR -> screenHeight / 2 + UNDER_CROSSHAIR;
            case BOTTOM_RIGHT -> screenHeight - 14 - 7;
            case ABOVE_HOTBAR -> screenHeight - (HOTBAR + view.extraHeartRows() * HEART_ROW) / factor - 7;
        };
    }

    /** The left edge of a low health warning {@code width} wide. */
    public static float lowHpLeft(LowHpView view, float screenWidth, float width) {
        return view.placement() == LowHpView.Placement.BOTTOM_RIGHT ? screenWidth - width - 14 : (screenWidth - width) / 2;
    }

    /** The top of a hit counter {@code height} high. */
    public static float hitCounterTop(HitCounterView view, float screenHeight, float height, float factor) {
        return view.placement() == HitCounterView.Placement.ABOVE_HOTBAR
            ? screenHeight - HOTBAR / factor - height
            : screenHeight / 2 + UNDER_CROSSHAIR;
    }
}

package dev.kuruma.features.hud.gps;

import dev.kuruma.api.setting.Setting;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GpsSettingsTest {
    @Test
    void mirrorsSoupDefaults() {
        GpsSettings settings = new GpsSettings();

        assertEquals(12, settings.all().size());
        assertEquals(GpsAnchor.POINT, settings.anchor());
        assertEquals(GpsArrowType.FILL, settings.arrowType());
        assertEquals(16.0f, settings.arrowSize());
        assertEquals(50.0f, settings.arrowRadius());
        assertTrue(settings.showBeam());
        assertEquals(16.0f, settings.markerSize());
        assertFalse(settings.showDistance());
        assertEquals(GpsDistancePosition.ARROW, settings.distancePosition());
        assertEquals(GpsDistanceTextPosition.BOTTOM, settings.distanceTextPosition());
        assertEquals(0xFFFFFFFF, settings.distanceColor());
        assertFalse(settings.autoDelete());
        assertEquals(5.0f, settings.autoDeleteDistance());
    }

    @Test
    void settingIdsMatchSoupOrder() {
        List<String> ids = new GpsSettings().all().stream().map(Setting::id).toList();

        assertEquals(
            List.of(
                "anchor",
                "arrowtype",
                "arrowsize",
                "arrowradius",
                "showbeam",
                "markersize",
                "showdistance",
                "distanceposition",
                "distancetextposition",
                "distancecolor",
                "autodelete",
                "autodeletedistance"
            ),
            ids
        );
    }

    @Test
    void numericRangesMatchSoup() {
        GpsSettings settings = new GpsSettings();

        assertEquals(8.0, setting(settings, "arrowsize").minimum());
        assertEquals(32.0, setting(settings, "arrowsize").maximum());
        assertEquals(30.0, setting(settings, "arrowradius").minimum());
        assertEquals(100.0, setting(settings, "arrowradius").maximum());
        assertEquals(8.0, setting(settings, "markersize").minimum());
        assertEquals(32.0, setting(settings, "markersize").maximum());
        assertEquals(1.0, setting(settings, "autodeletedistance").minimum());
        assertEquals(10.0, setting(settings, "autodeletedistance").maximum());
    }

    @Test
    void distanceTextIsVisibleOnlyForPointArrow() {
        GpsSettings settings = new GpsSettings();
        Setting<?> showDistance = setting(settings, "showdistance");
        Setting<?> distancePosition = setting(settings, "distanceposition");
        Setting<?> textPosition = setting(settings, "distancetextposition");
        Setting<?> anchor = setting(settings, "anchor");

        assertFalse(textPosition.isVisible());

        set(showDistance, true);
        assertTrue(textPosition.isVisible());

        set(anchor, GpsAnchor.CROSSHAIR);
        assertFalse(textPosition.isVisible());

        set(anchor, GpsAnchor.POINT);
        set(distancePosition, GpsDistancePosition.LOCATION_ICON);
        assertFalse(textPosition.isVisible());

        set(distancePosition, GpsDistancePosition.ARROW);
        assertTrue(textPosition.isVisible());
    }

    @Test
    void autoDeleteDistanceFollowsToggle() {
        GpsSettings settings = new GpsSettings();
        Setting<?> autoDelete = setting(settings, "autodelete");
        Setting<?> distance = setting(settings, "autodeletedistance");

        assertFalse(distance.isVisible());
        set(autoDelete, true);
        assertTrue(distance.isVisible());
        set(autoDelete, false);
        assertFalse(distance.isVisible());
    }

    private static Setting<?> setting(GpsSettings settings, String id) {
        return settings.all().stream()
            .filter(candidate -> candidate.id().equals(id))
            .findFirst()
            .orElseThrow();
    }

    @SuppressWarnings("unchecked")
    private static void set(Setting<?> setting, Object value) {
        ((Setting<Object>) setting).set(value);
    }
}

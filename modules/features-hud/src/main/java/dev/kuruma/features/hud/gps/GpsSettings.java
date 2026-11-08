package dev.kuruma.features.hud.gps;

import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.Settings;

import java.util.List;

/**
 * Typed settings owned by the GPS feature.
 *
 * <p>Mirrors Soup's {@code Gps} module: point anchor, filled arrow, 16 px arrow/marker, radius
 * {@code 50} in {@code [30, 100]}, distance hidden, marker shown, auto-delete off with a
 * {@code 5} block threshold.</p>
 */
final class GpsSettings {
    private final Setting<GpsAnchor> anchor;
    private final Setting<GpsArrowType> arrowType;
    private final Setting<Float> arrowSize;
    private final Setting<Float> arrowRadius;
    private final Setting<Boolean> showBeam;
    private final Setting<Float> markerSize;
    private final Setting<Boolean> showDistance;
    private final Setting<GpsDistancePosition> distancePosition;
    private final Setting<GpsDistanceTextPosition> distanceTextPosition;
    private final Setting<Integer> distanceColor;
    private final Setting<Boolean> autoDelete;
    private final Setting<Float> autoDeleteDistance;
    private final List<Setting<?>> all;

    GpsSettings() {
        this.anchor = Settings.enumValue("anchor", GpsAnchor.class, GpsAnchor.POINT);
        this.arrowType = Settings.enumValue("arrowtype", GpsArrowType.class, GpsArrowType.FILL);
        this.arrowSize = Settings.floating("arrowsize", 16.0f, 8.0f, 32.0f);
        this.arrowRadius = Settings.floating("arrowradius", 50.0f, 30.0f, 100.0f);
        this.showBeam = Settings.bool("showbeam", true);
        this.markerSize = Settings.floating("markersize", 16.0f, 8.0f, 32.0f);
        this.showDistance = Settings.bool("showdistance", false);
        this.distancePosition = Settings.enumValue(
            "distanceposition",
            GpsDistancePosition.class,
            GpsDistancePosition.ARROW
        );
        this.distanceTextPosition = Settings.enumValue(
            "distancetextposition",
            GpsDistanceTextPosition.class,
            GpsDistanceTextPosition.BOTTOM
        ).visibleWhen(this::distanceTextVisible);
        this.distanceColor = Settings.color("distancecolor", 0xFFFFFFFF);
        this.autoDelete = Settings.bool("autodelete", false);
        this.autoDeleteDistance = Settings.floating("autodeletedistance", 5.0f, 1.0f, 10.0f)
            .visibleWhen(autoDelete::value);
        this.all = List.of(
            anchor,
            arrowType,
            arrowSize,
            arrowRadius,
            showBeam,
            markerSize,
            showDistance,
            distancePosition,
            distanceTextPosition,
            distanceColor,
            autoDelete,
            autoDeleteDistance
        );
    }

    private boolean distanceTextVisible() {
        return showDistance.value()
            && distancePosition.value() == GpsDistancePosition.ARROW
            && anchor.value() == GpsAnchor.POINT;
    }

    List<Setting<?>> all() {
        return all;
    }

    GpsAnchor anchor() {
        return anchor.value();
    }

    GpsArrowType arrowType() {
        return arrowType.value();
    }

    float arrowSize() {
        return arrowSize.value();
    }

    float arrowRadius() {
        return arrowRadius.value();
    }

    boolean showBeam() {
        return showBeam.value();
    }

    float markerSize() {
        return markerSize.value();
    }

    boolean showDistance() {
        return showDistance.value();
    }

    GpsDistancePosition distancePosition() {
        return distancePosition.value();
    }

    GpsDistanceTextPosition distanceTextPosition() {
        return distanceTextPosition.value();
    }

    int distanceColor() {
        return distanceColor.value();
    }

    boolean autoDelete() {
        return autoDelete.value();
    }

    float autoDeleteDistance() {
        return autoDeleteDistance.value();
    }
}

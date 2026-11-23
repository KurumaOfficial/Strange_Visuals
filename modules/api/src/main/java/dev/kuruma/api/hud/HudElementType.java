package dev.kuruma.api.hud;

import java.util.Objects;
import java.util.regex.Pattern;

/**
 * The identity of a HUD element and the view type its data comes in.
 *
 * <p>The id is a stable machine name: placement is saved under it and styles look renderers up by
 * it. Two types are equal when their ids are.
 *
 * @param <V> the view the feature provides and the renderer reads
 */
public final class HudElementType<V extends HudView> {

    private static final Pattern ID = Pattern.compile("[a-z][a-z0-9_]*");

    private final String id;
    private final Class<V> viewType;
    private final int defaultX;
    private final int defaultY;
    private final boolean overlay;
    private final HudElementType<V> rendererType;

    /**
     * @param defaultX left edge, in GUI units, where the element appears before the user moves it;
     *     a negative value counts from the right edge of the screen
     * @param defaultY top edge, in GUI units, where the element appears before the user moves it
     */
    public HudElementType(String id, Class<V> viewType, int defaultX, int defaultY) {
        this(id, viewType, defaultX, defaultY, false);
    }

    /**
     * @param overlay whether the element is drawn over every other element, as a marker pointing
     *     somewhere on screen must be to stay readable; the rest are drawn in the order they appeared
     */
    public HudElementType(String id, Class<V> viewType, int defaultX, int defaultY, boolean overlay) {
        this(id, viewType, defaultX, defaultY, overlay, null);
    }

    private HudElementType(String id, Class<V> viewType, int defaultX, int defaultY,
                           boolean overlay, HudElementType<V> rendererType) {
        if (!ID.matcher(Objects.requireNonNull(id, "id")).matches()) {
            throw new IllegalArgumentException("Malformed HUD element id: " + id);
        }
        this.id = id;
        this.viewType = Objects.requireNonNull(viewType, "viewType");
        this.defaultX = defaultX;
        this.defaultY = defaultY;
        this.overlay = overlay;
        this.rendererType = rendererType;
    }

    /** Gives this view a separately saved placement while keeping its renderer. */
    public HudElementType<V> placedAs(String id, int defaultX, int defaultY) {
        return new HudElementType<>(id, viewType, defaultX, defaultY, overlay, rendererType());
    }

    /** The type the style uses to pick a renderer. */
    public HudElementType<V> rendererType() {
        return rendererType == null ? this : rendererType;
    }

    /** Whether the element is drawn over every element that is not. */
    public boolean overlay() {
        return overlay;
    }

    public String id() {
        return id;
    }

    public Class<V> viewType() {
        return viewType;
    }

    public int defaultX() {
        return defaultX;
    }

    public int defaultY() {
        return defaultY;
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof HudElementType<?> type && type.id.equals(id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    @Override
    public String toString() {
        return "HudElementType[" + id + ']';
    }
}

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

    /**
     * @param defaultX left edge, in GUI units, where the element appears before the user moves it;
     *     a negative value counts from the right edge of the screen
     * @param defaultY top edge, in GUI units, where the element appears before the user moves it
     */
    public HudElementType(String id, Class<V> viewType, int defaultX, int defaultY) {
        if (!ID.matcher(Objects.requireNonNull(id, "id")).matches()) {
            throw new IllegalArgumentException("Malformed HUD element id: " + id);
        }
        this.id = id;
        this.viewType = Objects.requireNonNull(viewType, "viewType");
        this.defaultX = defaultX;
        this.defaultY = defaultY;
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

package dev.kuruma.api.style;

/** Identity shared by every style, whatever surface it skins. */
public interface Style {

    /** Stable machine id, lowercase {@code [a-z][a-z0-9_]*}, unique per surface. It is what the config stores. */
    String id();

    /** Localisation key of the name shown in the style picker. */
    String nameKey();

    /** Whether this layout can draw the independently selected design. */
    default boolean supportsDesign() {
        return false;
    }
}

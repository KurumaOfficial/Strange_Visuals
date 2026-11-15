package dev.kuruma.api.client;

/** Colour of the sky light, as the client should mix it. Inactive means vanilla. */
public interface LightColor {

    boolean isActive();

    /** ARGB colour. */
    int color();

    void set(boolean active, int color);
}

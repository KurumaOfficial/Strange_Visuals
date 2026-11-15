package dev.kuruma.api.client;

/** Horizontal field of view scale: 1.0 is vanilla, higher is wider. */
public interface AspectOverride {

    boolean isActive();

    float scale();

    void set(boolean active, float scale);
}

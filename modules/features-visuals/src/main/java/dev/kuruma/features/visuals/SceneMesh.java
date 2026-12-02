package dev.kuruma.features.visuals;

import java.util.Arrays;

/** A growing list of vertices of one layout, as floats; triangles are three in a row (ADR-0270). */
final class SceneMesh {

    final int floats;
    private float[] data;
    private int size;

    SceneMesh(int floats, int vertices) {
        this.floats = floats;
        this.data = new float[Math.max(1, vertices) * floats];
    }

    int count() {
        return size / floats;
    }

    void clear() {
        size = 0;
    }

    /** Appends one vertex from the first {@link #floats} values of {@code vertex}. */
    void add(float[] vertex) {
        if (size + floats > data.length) {
            data = Arrays.copyOf(data, data.length * 2);
        }
        System.arraycopy(vertex, 0, data, size, floats);
        size += floats;
    }

    /**
     * The array the vertices are kept in, longer than {@link #count()} vertices as a rule: for a draw that copies them at
     * once ({@code ModelForms.packScratch}) instead of taking a copy of its own every frame. Valid until the next add.
     */
    float[] data() {
        return data;
    }

    /** The vertices so far, in an array of exactly their length. */
    float[] toArray() {
        return Arrays.copyOf(data, size);
    }

    /** The vertex at {@code index}, copied. */
    float[] vertex(int index) {
        return Arrays.copyOfRange(data, index * floats, (index + 1) * floats);
    }
}

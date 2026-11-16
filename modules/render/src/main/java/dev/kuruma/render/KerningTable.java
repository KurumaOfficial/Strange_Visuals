package dev.kuruma.render;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;

/**
 * The pair kerning of a face, read from the table {@code tools/fonts/make_kerning.py} writes:
 * a count, then sorted entries of {@code first << 16 | second} and a value in font units.
 */
record KerningTable(int[] pairs, float[] values) {

    static KerningTable load(String resource, float unitsToEm) {
        try (InputStream raw = KerningTable.class.getResourceAsStream(resource)) {
            if (raw == null) {
                throw new IllegalStateException("Kerning table " + resource + " is missing");
            }
            DataInputStream in = new DataInputStream(new java.io.BufferedInputStream(raw));
            int count = in.readInt();
            int[] pairs = new int[count];
            float[] values = new float[count];
            for (int index = 0; index < count; index++) {
                pairs[index] = in.readInt();
                values[index] = in.readShort() * unitsToEm;
            }
            return new KerningTable(pairs, values);
        } catch (IOException e) {
            throw new UncheckedIOException("Cannot read kerning table " + resource, e);
        }
    }
}

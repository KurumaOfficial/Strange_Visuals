package dev.kuruma.features.visuals.character;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/**
 * A character made of rigid pieces (ADR-0482), each a triangle list that moves with one part of the player model.
 *
 * <p>The file is big-endian: the tag {@code RUDY}, the number of pieces, then per piece its part (0 head, 1 body,
 * 2 right arm, 3 left arm, 4 right leg, 5 left leg), its texture and its vertex count, followed by eight floats a
 * vertex - position in blocks from the part's joint, in model space (y down), normal, texture u and v. Three vertices
 * make a triangle.
 */
public record CharacterMesh(List<Piece> pieces) {

    public static final int PARTS = 6;
    public static final int FLOATS = 8;
    private static final int TAG = 0x52554459;
    private static final int MAX_PIECES = 64;
    private static final int MAX_VERTICES = 100_000;

    public CharacterMesh {
        pieces = List.copyOf(pieces);
    }

    /** One rigid piece: the model part it follows, which texture it uses and its vertices, eight floats each. */
    public record Piece(int part, int texture, float[] vertices) {

        public int triangles() {
            return vertices.length / FLOATS / 3;
        }
    }

    public int triangles() {
        return pieces.stream().mapToInt(Piece::triangles).sum();
    }

    /** Reads a mesh; {@code textures} is how many textures the character has. Fails on anything out of shape. */
    public static CharacterMesh read(InputStream stream, int textures) throws IOException {
        var in = new DataInputStream(stream);
        if (in.readInt() != TAG) {
            throw new IOException("not a character mesh");
        }
        int count = in.readInt();
        if (count <= 0 || count > MAX_PIECES) {
            throw new IOException("character mesh with " + count + " pieces");
        }
        List<Piece> pieces = new ArrayList<>(count);
        for (int i = 0; i < count; i++) {
            int part = in.readInt();
            int texture = in.readInt();
            int vertices = in.readInt();
            if (part < 0 || part >= PARTS || texture < 0 || texture >= textures) {
                throw new IOException("piece " + i + " names part " + part + " and texture " + texture);
            }
            if (vertices < 3 || vertices > MAX_VERTICES || vertices % 3 != 0) {
                throw new IOException("piece " + i + " has " + vertices + " vertices");
            }
            float[] data = new float[vertices * FLOATS];
            for (int at = 0; at < data.length; at++) {
                float value = in.readFloat();
                if (!Float.isFinite(value)) {
                    throw new IOException("piece " + i + " has a vertex that is not a number");
                }
                data[at] = value;
            }
            pieces.add(new Piece(part, texture, data));
        }
        if (in.read() != -1) {
            throw new IOException("character mesh goes on after its last piece");
        }
        return new CharacterMesh(pieces);
    }
}

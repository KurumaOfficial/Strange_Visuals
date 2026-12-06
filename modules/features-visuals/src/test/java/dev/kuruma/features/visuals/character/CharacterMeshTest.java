package dev.kuruma.features.visuals.character;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.stream.Collectors;
import org.junit.jupiter.api.Test;

/** Reading the Rudy character (ADR-0482). */
final class CharacterMeshTest {

    @Test
    void theRudyMeshIsReadWholeWithAPieceOnEveryPart() throws IOException {
        try (var stream = CharacterMeshTest.class.getResourceAsStream("/assets/kuruma/models/character/rudy.mesh")) {
            assertNotNull(stream, "the mesh is in the resources");
            CharacterMesh mesh = CharacterMesh.read(stream, 2);
            assertEquals(17, mesh.pieces().size());
            assertEquals(1848, mesh.triangles(), "as the asset's own record says");
            var parts = mesh.pieces().stream().map(CharacterMesh.Piece::part).collect(Collectors.toSet());
            assertEquals(CharacterMesh.PARTS, parts.size(), "head, body, both arms and both legs");
        }
        for (String texture : new String[] {"rudy_0.png", "rudy_1.png"}) {
            assertNotNull(CharacterMeshTest.class.getResource("/assets/kuruma/models/character/" + texture), texture);
        }
    }

    @Test
    void aMeshOutOfShapeIsRefused() throws IOException {
        assertThrows(IOException.class, () -> CharacterMesh.read(stream(0x12345678, 1, 0, 0, 3), 2), "wrong tag");
        assertThrows(IOException.class, () -> CharacterMesh.read(stream(0x52554459, 1, 6, 0, 3), 2), "no seventh part");
        assertThrows(IOException.class, () -> CharacterMesh.read(stream(0x52554459, 1, 0, 2, 3), 2), "no third texture");
        assertThrows(IOException.class, () -> CharacterMesh.read(stream(0x52554459, 1, 0, 0, 4), 2), "not triangles");
        assertThrows(IOException.class, () -> CharacterMesh.read(stream(0x52554459, 1, 0, 0, 3), 2), "vertices missing");
        CharacterMesh one = CharacterMesh.read(withVertices(3), 2);
        assertEquals(1, one.triangles());
        assertTrue(one.pieces().get(0).vertices().length == 3 * CharacterMesh.FLOATS);
    }

    private static ByteArrayInputStream stream(int... ints) throws IOException {
        var bytes = new ByteArrayOutputStream();
        var out = new DataOutputStream(bytes);
        for (int value : ints) {
            out.writeInt(value);
        }
        return new ByteArrayInputStream(bytes.toByteArray());
    }

    private static ByteArrayInputStream withVertices(int vertices) throws IOException {
        var bytes = new ByteArrayOutputStream();
        var out = new DataOutputStream(bytes);
        out.writeInt(0x52554459);
        out.writeInt(1);
        out.writeInt(0);
        out.writeInt(1);
        out.writeInt(vertices);
        for (int i = 0; i < vertices * CharacterMesh.FLOATS; i++) {
            out.writeFloat(0.5f);
        }
        return new ByteArrayInputStream(bytes.toByteArray());
    }
}

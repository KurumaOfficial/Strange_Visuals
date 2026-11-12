package dev.kuruma.features.client.targetrender;

import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.VertexFormat;
import org.junit.jupiter.api.Test;

import java.nio.ByteBuffer;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GhostMeshWriterTest {
    @Test
    void writesSamePositionTexColorBytesAsBufferBuilder() {
        VertexFormat format = DefaultVertexFormat.POSITION_TEX_COLOR;
        VertexFormat.Mode mode = VertexFormat.Mode.QUADS;
        int vertexCount = 8;
        ByteBufferBuilder expectedBuffer = new ByteBufferBuilder(vertexCount * format.getVertexSize());
        BufferBuilder builder = new BufferBuilder(expectedBuffer, mode, format);
        GhostMeshWriter writer = new GhostMeshWriter();
        try {
            assertTrue(writer.begin(format, mode, vertexCount));
            for (int index = 0; index < vertexCount; index++) {
                float x = index * 0.25f - 1.0f;
                float y = index * -0.5f + 2.0f;
                float z = index * 0.125f;
                int color = 0x80112233 + index * 0x01010101;
                float u = index / (float) vertexCount;
                float v = 1.0f - u;
                builder.addVertex(x, y, z).setColor(color).setUv(u, v);
                writer.vertex(x, y, z, color, u, v);
            }

            MeshData expected = builder.build();
            MeshData actual = writer.buildMesh();
            assertNotNull(expected);
            assertNotNull(actual);
            try {
                assertArrayEquals(bytes(expected.vertexBuffer()), bytes(actual.vertexBuffer()));
                assertEquals(expected.drawState(), actual.drawState());
            } finally {
                expected.close();
                actual.close();
            }
        } finally {
            writer.close();
            expectedBuffer.close();
        }
    }

    @Test
    void rejectsUnsupportedFormat() {
        GhostMeshWriter writer = new GhostMeshWriter();
        try {
            assertFalse(writer.begin(
                DefaultVertexFormat.POSITION_COLOR,
                VertexFormat.Mode.QUADS,
                4
            ));
        } finally {
            writer.close();
        }
    }

    private static byte[] bytes(ByteBuffer buffer) {
        ByteBuffer copy = buffer.duplicate();
        byte[] out = new byte[copy.remaining()];
        copy.get(out);
        return out;
    }
}

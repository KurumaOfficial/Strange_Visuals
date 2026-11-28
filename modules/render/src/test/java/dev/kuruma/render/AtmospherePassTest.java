package dev.kuruma.render;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.mojang.blaze3d.buffers.Std140Builder;
import dev.kuruma.api.client.OverrideSlots.AtmosphereValue;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.joml.Matrix4f;
import org.joml.Vector3d;
import org.junit.jupiter.api.Test;

final class AtmospherePassTest {

    private static final float EPSILON = 1.0e-6f;

    @Test
    void theBlockIsWrittenAtTheShadersStd140Offsets() {
        var look = new AtmosphereValue(9, 0.25f, 0.5f, 0.75f, 0.125f, 0.375f, 24f, 0.625f, 2.5f, 160f, 0xFF8000, 0x0080FF);
        Matrix4f viewProjection = new Matrix4f().perspective(1.2f, 16f / 9f, 0.05f, 512f).rotateY(0.4f);
        Matrix4f inverse = viewProjection.invert(new Matrix4f());
        ByteBuffer buffer = ByteBuffer.allocateDirect(AtmospherePass.UNIFORM_SIZE).order(ByteOrder.nativeOrder());
        ByteBuffer data = AtmospherePass.write(Std140Builder.intoBuffer(buffer), look, inverse, viewProjection,
            new Vector3d(12.5, 70, -340.25), 0f, 42.5f);
        assertTrue(data.remaining() <= AtmospherePass.UNIFORM_SIZE);
        assertEquals(inverse.m00(), buffer.getFloat(0), EPSILON);
        assertEquals(inverse.m32(), buffer.getFloat(14 * 4), EPSILON);
        assertEquals(viewProjection.m00(), buffer.getFloat(64), EPSILON);
        assertEquals(viewProjection.m23(), buffer.getFloat(64 + 11 * 4), EPSILON);
        assertEquals(12.5f, buffer.getFloat(128));
        assertEquals(70f, buffer.getFloat(132));
        assertEquals(-340.25f, buffer.getFloat(136));
        assertEquals(42.5f, buffer.getFloat(140));
        assertEquals(0f, buffer.getFloat(144), EPSILON);
        assertEquals(1f, buffer.getFloat(148), EPSILON);
        assertEquals(0f, buffer.getFloat(152));
        assertEquals(0.25f, buffer.getFloat(156));
        assertEquals(1f, buffer.getFloat(160));
        assertEquals(128 / 255f, buffer.getFloat(164));
        assertEquals(0f, buffer.getFloat(168));
        assertEquals(0.5f, buffer.getFloat(172));
        assertEquals(0f, buffer.getFloat(176));
        assertEquals(128 / 255f, buffer.getFloat(180));
        assertEquals(1f, buffer.getFloat(184));
        assertEquals(0.75f, buffer.getFloat(188));
        assertEquals(0.125f, buffer.getFloat(192));
        assertEquals(0.375f, buffer.getFloat(196));
        assertEquals(9, buffer.getInt(200));
        assertEquals(24f, buffer.getFloat(204));
        assertEquals(0.625f, buffer.getFloat(208));
        assertEquals(2.5f, buffer.getFloat(212));
        assertEquals(160f, buffer.getFloat(216));
    }

    @Test
    void theShaderBlockListsTheMembersInTheOrderTheyAreWritten() throws IOException {
        String shader;
        try (InputStream in = AtmospherePassTest.class.getResourceAsStream("/assets/kuruma/shaders/core/atmosphere.fsh")) {
            assertTrue(in != null);
            shader = new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
        int start = shader.indexOf("uniform Atmosphere {");
        String body = shader.substring(shader.indexOf('{', start) + 1, shader.indexOf("};", start));
        List<String> members = new ArrayList<>();
        for (String line : body.split("\n")) {
            if (!line.isBlank()) {
                members.add(line.strip());
            }
        }
        assertEquals(List.of("mat4 invVP;", "mat4 VP;", "vec3 cam;", "float time;", "vec3 sunDir;", "float skyAmt;",
            "vec3 customHor;", "float wetAmt;", "vec3 customZen;", "float auroraAmt;", "float cloudAmt;", "float fogAmt;",
            "int skyMode;", "float fogHeight;", "float fogTexture;", "float fogRays;", "float fogDist;"), members);
        assertTrue(shader.contains("uniform sampler2D scene;") && shader.contains("uniform sampler2D depthTex;"));
    }

    @Test
    void theSunFollowsVanillasPlacement() {
        float[] sun = new float[3];
        AtmospherePass.sunDirection(0f, sun);
        assertEquals(0f, sun[0], EPSILON);
        assertEquals(1f, sun[1], EPSILON);
        AtmospherePass.sunDirection((float) (-Math.PI / 2), sun);
        assertEquals(1f, sun[0], EPSILON);
        assertEquals(0f, sun[1], EPSILON);
        AtmospherePass.sunDirection((float) Math.PI, sun);
        assertEquals(-1f, sun[1], EPSILON);
        assertEquals(0f, sun[2]);
    }

    @Test
    void theAnimationTimeIsInSecondsAndWraps() {
        assertEquals(0f, AtmospherePass.seconds(0L));
        assertEquals(0f, AtmospherePass.seconds(-5L));
        assertEquals(1.5f, AtmospherePass.seconds(1_500_000_000L), EPSILON);
        assertEquals(1f, AtmospherePass.seconds((long) ((AtmospherePass.TIME_WRAP + 1) * 1.0e9)), 1.0e-3f);
    }
}

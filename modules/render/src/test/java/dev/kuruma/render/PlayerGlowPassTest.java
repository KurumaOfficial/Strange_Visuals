package dev.kuruma.render;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.mojang.blaze3d.buffers.Std140Builder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

final class PlayerGlowPassTest {

    private static String shader(String name) throws IOException {
        try (InputStream in = PlayerGlowPassTest.class.getResourceAsStream("/assets/kuruma/shaders/core/" + name)) {
            assertTrue(in != null, name);
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    @Test
    void theBlockHoldsTheTintAndTheStrengthInOneSlot() {
        ByteBuffer buffer = ByteBuffer.allocateDirect(PlayerGlowPass.UNIFORM_SIZE).order(ByteOrder.nativeOrder());
        ByteBuffer data = PlayerGlowPass.write(Std140Builder.intoBuffer(buffer), 0.25f, 0.5f, 0.75f, 1.5f);
        assertEquals(PlayerGlowPass.UNIFORM_SIZE, data.remaining());
        assertEquals(0.25f, buffer.getFloat(0));
        assertEquals(0.5f, buffer.getFloat(4));
        assertEquals(0.75f, buffer.getFloat(8));
        assertEquals(1.5f, buffer.getFloat(12));
    }

    @Test
    void theShaderBlockListsTheMembersInTheOrderTheyAreWritten() throws IOException {
        String program = shader("player_glow.fsh");
        int start = program.indexOf("uniform PlayerGlow {");
        String body = program.substring(program.indexOf('{', start) + 1, program.indexOf("};", start));
        List<String> members = new ArrayList<>();
        for (String line : body.split("\n")) {
            if (!line.isBlank()) {
                members.add(line.strip());
            }
        }
        assertEquals(List.of("vec3 tint;", "float strength;"), members);
        assertTrue(program.contains("uniform sampler2D mask;"));
    }

    @Test
    void theProgramBodyIsTheRestoredReferenceBody() throws IOException {
        // tools/verify/player_glow_port_check.py compares the drawn output; this guards the text.
        String program = shader("player_glow.fsh");
        assertTrue(program.contains(
            "float m(float lod) { vec4 c = textureLod(mask, uv, lod); return max(c.a * max(c.r, max(c.g, c.b)), 0.0); }"));
        assertTrue(program.contains("    float rim = m(0.0);\n"));
        assertTrue(program.contains("    float glow = m(1.0) * 0.30 + m(2.0) * 0.28 + m(3.0) * 0.24 + m(4.0) * 0.22"
            + " + m(5.0) * 0.20 + m(6.0) * 0.16;\n"));
        assertTrue(program.contains(
            "    vec3 col = tint * glow * 2.2 + mix(tint, vec3(1.0), 0.55) * rim * 0.9;\n"));
        assertTrue(program.contains("    outColor = vec4(col * strength, 1.0);\n}\n"));
    }

    @Test
    void theMaskPassKeepsOnlyPlayerPixelsThatPassTheWorldDepth() throws IOException {
        String mask = shader("player_glow_mask.fsh");
        assertTrue(mask.contains("uniform sampler2D PlayerDepth;") && mask.contains("uniform sampler2D WorldDepth;"));
        assertTrue(mask.contains("player < 1.0 && player <= world + DEPTH_EPSILON ? 1.0 : 0.0"));
        // the glow program samples the mask and nothing else: no depth, no entity data
        String program = shader("player_glow.fsh");
        assertEquals(1, program.split("uniform sampler2D", -1).length - 1);
    }

    @Test
    void theMaskHoldsAsManyLevelsAsTheProgramReadsAndTheTargetAllows() {
        assertEquals(7, PlayerGlowPass.levelCount(1920, 1080));
        assertEquals(7, PlayerGlowPass.levelCount(64, 64));
        assertEquals(6, PlayerGlowPass.levelCount(63, 40));
        assertEquals(3, PlayerGlowPass.levelCount(4, 4));
        assertEquals(1, PlayerGlowPass.levelCount(1, 1));
        assertEquals(1, PlayerGlowPass.levelCount(0, 0));
    }
}

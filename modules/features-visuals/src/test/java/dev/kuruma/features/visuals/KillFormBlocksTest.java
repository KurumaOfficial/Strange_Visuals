package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.junit.jupiter.api.Test;

/**
 * Every member of a body effect's block is read back at the offset its shader file gives it, by GLSL's std140 rules
 * (ADR-0338); and a colour reaches the shader as red, green, blue, alpha in that order.
 */
class KillFormBlocksTest {

    private static final Path SHADERS = Path.of("..", "render", "src", "main", "resources", "assets", "kuruma", "shaders", "core");
    private static final Pattern MEMBER = Pattern.compile("^\\s*(float|int|vec2|vec3|vec4|mat4)\\s+(\\w+)\\s*;", Pattern.MULTILINE);

    /** The members of the {@code KillFormParams} block of {@code file} with their byte offsets in std140. */
    private static Map<String, Integer> offsets(String file) throws IOException {
        String source = Files.readString(SHADERS.resolve(file));
        int start = source.indexOf("uniform KillFormParams");
        String body = source.substring(source.indexOf('{', start) + 1, source.indexOf("};", start));
        Map<String, Integer> result = new LinkedHashMap<>();
        int at = 0;
        Matcher matcher = MEMBER.matcher(body);
        while (matcher.find()) {
            int align;
            int size;
            switch (matcher.group(1)) {
                case "float", "int" -> { align = 4; size = 4; }
                case "vec2" -> { align = 8; size = 8; }
                case "vec3" -> { align = 16; size = 12; }
                case "vec4" -> { align = 16; size = 16; }
                default -> { align = 16; size = 64; }
            }
            at = (at + align - 1) / align * align;
            result.put(matcher.group(2), at);
            at += size;
        }
        return result;
    }

    private static ByteBuffer scratch() {
        return ByteBuffer.allocateDirect(512).order(ByteOrder.nativeOrder());
    }

    private static float at(ByteBuffer block, Map<String, Integer> offsets, String member, int index) {
        return block.getFloat(offsets.get(member) + index * 4);
    }

    private static void assertVector(ByteBuffer block, Map<String, Integer> offsets, String member, float... expected) {
        for (int i = 0; i < expected.length; i++) {
            assertEquals(expected[i], at(block, offsets, member, i), 0.0f, member + "[" + i + "]");
        }
    }

    @Test
    void theSingularityBlockMatchesItsShader() throws IOException {
        Map<String, Integer> offsets = offsets("style6_kill_singularity.fsh");
        assertEquals(offsets, offsets("style6_kill_singularity.vsh"));
        ByteBuffer block = KillFormBlocks.hole(scratch(), new Matrix4f(), 3, 0.25f, 1.8f, new Vector3f(1, 2, 3),
            new Vector3f(4, 5, 6), 7.0f, 8.0f, 0x80FF7A1E, 9.0f, new Vector3f(10, 11, 12), 13.0f, 14.0f, 15.0f);
        assertEquals(3, block.getInt(offsets.get("part")));
        assertVector(block, offsets, "progress", 0.25f);
        assertVector(block, offsets, "height", 1.8f);
        assertVector(block, offsets, "holeCenter", 1, 2, 3);
        assertVector(block, offsets, "diskNormal", 4, 5, 6);
        assertVector(block, offsets, "time", 7.0f);
        assertVector(block, offsets, "seed", 8.0f);
        assertVector(block, offsets, "color", 1.0f, 0x7A / 255.0f, 0x1E / 255.0f, 0x80 / 255.0f);
        assertVector(block, offsets, "holeRadius", 9.0f);
        assertVector(block, offsets, "cameraLocal", 10, 11, 12);
        assertVector(block, offsets, "diskAxis", 13, 14);
        assertVector(block, offsets, "flash", 15);
    }

    @Test
    void theFreezeBlockMatchesItsShader() throws IOException {
        Map<String, Integer> offsets = offsets("style6_kill_freeze.fsh");
        assertEquals(offsets, offsets("style6_kill_freeze.vsh"));
        ByteBuffer block = KillFormBlocks.freeze(scratch(), new Matrix4f(), 0.5f, 4.0f, 1.8f, 0xFFA0DCFF);
        assertVector(block, offsets, "progress", 0.5f);
        assertVector(block, offsets, "duration", 4.0f);
        assertVector(block, offsets, "height", 1.8f);
        assertVector(block, offsets, "color", 0xA0 / 255.0f, 0xDC / 255.0f, 1.0f, 1.0f);
    }

    @Test
    void theBurnBlockMatchesItsShader() throws IOException {
        Map<String, Integer> offsets = offsets("style6_kill_burn.fsh");
        assertEquals(offsets, offsets("style6_kill_burn.vsh"));
        ByteBuffer block = KillFormBlocks.burn(scratch(), new Matrix4f(), 0.5f, 4.0f, 0.75f, 1.8f, new Vector3f(1, 2, 3),
            new Vector3f(4, 5, 6), 7.0f, 8.0f, 0.075f, new Vector3f(9, 10, 11), 0xFFFF7A1E);
        assertVector(block, offsets, "progress", 0.5f);
        assertVector(block, offsets, "duration", 4.0f);
        assertVector(block, offsets, "seed", 0.75f);
        assertVector(block, offsets, "height", 1.8f);
        assertVector(block, offsets, "wind", 1, 2, 3);
        assertVector(block, offsets, "sweep", 4, 5, 6);
        assertVector(block, offsets, "keyRange", 7, 8);
        assertVector(block, offsets, "voxelSize", 0.075f);
        assertVector(block, offsets, "cameraLocal", 9, 10, 11);
        assertVector(block, offsets, "color", 1.0f, 0x7A / 255.0f, 0x1E / 255.0f, 1.0f);
    }

    @Test
    void aColourIsPackedRedGreenBlueAlpha() {
        int orange = 0xFFFF7A1E;
        assertEquals(1.0f, KillFormBlocks.red(orange), 0.0f);
        assertEquals(122 / 255.0f, KillFormBlocks.green(orange), 0.0f);
        assertEquals(30 / 255.0f, KillFormBlocks.blue(orange), 0.0f);
        assertEquals(1.0f, KillFormBlocks.alpha(orange), 0.0f);
        assertTrue(KillFormBlocks.red(orange) > KillFormBlocks.blue(orange), "the default burn colour is orange, not blue");
        assertEquals(0.0f, KillFormBlocks.alpha(0x00FFFFFF), 0.0f);
    }
}

package dev.kuruma.render.weather;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryUtil;

/**
 * The memory of one {@code layout(std140) uniform Name { ... };} block, laid out from the shader's own text, so the Java
 * side cannot disagree with the declaration it feeds (ADR-0369): the members' offsets come from the std140 rules (a scalar
 * 4, a two-vector 8, a three- or four-vector and a matrix 16 bytes aligned; a vec3 takes 12 bytes, so a float may follow it in
 * the same 16; an array of vec4 has a 16 byte stride) and the size is padded to 16. Fields are written by offset, found
 * once with {@link #offset}; the buffer is direct and made once. Render thread only.
 */
final class Std140Block implements AutoCloseable {

    private static final Pattern MEMBER = Pattern.compile("^\\s*(float|int|vec2|vec3|vec4|ivec2|ivec3|ivec4|mat4)\\s+(\\w+)(?:\\[(\\d+)\\])?\\s*;");

    private final Map<String, Integer> offsets = new HashMap<>();
    private final int size;
    private final ByteBuffer buffer;

    private Std140Block(Map<String, Integer> offsets, int size) {
        this.offsets.putAll(offsets);
        this.size = size;
        this.buffer = MemoryUtil.memCalloc(size).order(ByteOrder.nativeOrder());
    }

    /** Lays out the block {@code name} declared in {@code source}. */
    static Std140Block parse(String source, String name) {
        Matcher open = Pattern.compile("uniform\\s+" + Pattern.quote(name) + "\\s*\\{").matcher(source);
        if (!open.find()) {
            throw new IllegalArgumentException("no uniform block " + name);
        }
        int end = source.indexOf('}', open.end());
        Map<String, Integer> offsets = new HashMap<>();
        int at = 0;
        for (String line : source.substring(open.end(), end).split("\n")) {
            int comment = line.indexOf("//");
            Matcher member = MEMBER.matcher(comment >= 0 ? line.substring(0, comment) : line);
            if (!member.find()) {
                continue;
            }
            String type = member.group(1);
            int count = member.group(3) == null ? 1 : Integer.parseInt(member.group(3));
            int align = alignment(type);
            int bytes = size(type);
            if (count > 1) {
                align = 16;
                bytes = (bytes + 15) / 16 * 16;
            }
            at = (at + align - 1) / align * align;
            offsets.put(member.group(2), at);
            at += bytes * count;
        }
        return new Std140Block(offsets, (at + 15) / 16 * 16);
    }

    private static int alignment(String type) {
        return switch (type) {
            case "float", "int" -> 4;
            case "vec2", "ivec2" -> 8;
            default -> 16;
        };
    }

    private static int size(String type) {
        return switch (type) {
            case "float", "int" -> 4;
            case "vec2", "ivec2" -> 8;
            case "vec3", "ivec3" -> 12;
            case "vec4", "ivec4" -> 16;
            default -> 64;
        };
    }

    int size() {
        return size;
    }

    int offset(String member) {
        Integer at = offsets.get(member);
        if (at == null) {
            throw new IllegalArgumentException("no member " + member);
        }
        return at;
    }

    boolean has(String member) {
        return offsets.containsKey(member);
    }

    /** The bytes to upload: position 0, limit the block's size. */
    ByteBuffer bytes() {
        buffer.clear();
        buffer.limit(size);
        return buffer;
    }

    void putFloat(int at, float value) {
        buffer.putFloat(at, value);
    }

    void putInt(int at, int value) {
        buffer.putInt(at, value);
    }

    void putVec2(int at, float x, float y) {
        buffer.putFloat(at, x).putFloat(at + 4, y);
    }

    void putIVec2(int at, int x, int y) {
        buffer.putInt(at, x).putInt(at + 4, y);
    }

    void putVec3(int at, float x, float y, float z) {
        buffer.putFloat(at, x).putFloat(at + 4, y).putFloat(at + 8, z);
    }

    void putIVec3(int at, int x, int y, int z) {
        buffer.putInt(at, x).putInt(at + 4, y).putInt(at + 8, z);
    }

    void putVec4(int at, float x, float y, float z, float w) {
        buffer.putFloat(at, x).putFloat(at + 4, y).putFloat(at + 8, z).putFloat(at + 12, w);
    }

    void putMat4(int at, Matrix4f matrix) {
        matrix.get(at, buffer);
    }

    /** By member name; the lookup allocates nothing. */
    void f(String member, float value) {
        putFloat(offset(member), value);
    }

    void i(String member, int value) {
        putInt(offset(member), value);
    }

    void v2(String member, float x, float y) {
        putVec2(offset(member), x, y);
    }

    void v3(String member, float x, float y, float z) {
        putVec3(offset(member), x, y, z);
    }

    void v4(int index, String member, float x, float y, float z, float w) {
        putVec4(offset(member) + index * 16, x, y, z, w);
    }

    @Override
    public void close() {
        MemoryUtil.memFree(buffer);
    }
}

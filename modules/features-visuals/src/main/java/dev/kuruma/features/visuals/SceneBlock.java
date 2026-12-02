package dev.kuruma.features.visuals;

import dev.kuruma.render.ModelForms;
import java.nio.ByteBuffer;
import org.joml.Matrix4f;
import org.joml.Vector3f;

/**
 * A std140 uniform block written at explicit byte offsets, which is how the scene shaders' blocks are laid
 * out (a float after a three-component vector shares its sixteen bytes, which the game's own builder does not do).
 * The memory is {@link ModelForms#scratchUniforms}: the same cleared buffer every time (ADR-0319, ADR-0323), so a block is
 * handed to its draw at once and the next one is made only after that. Render thread only.
 */
final class SceneBlock {

    private final ByteBuffer buffer;
    private final int bytes;

    SceneBlock(int bytes) {
        this.bytes = bytes;
        this.buffer = ModelForms.scratchUniforms(bytes);
    }

    SceneBlock floatAt(int offset, float value) {
        buffer.putFloat(offset, value);
        return this;
    }

    SceneBlock intAt(int offset, int value) {
        buffer.putInt(offset, value);
        return this;
    }

    SceneBlock vec3At(int offset, Vector3f value) {
        return vec3At(offset, value.x, value.y, value.z);
    }

    SceneBlock vec3At(int offset, float x, float y, float z) {
        buffer.putFloat(offset, x).putFloat(offset + 4, y).putFloat(offset + 8, z);
        return this;
    }

    SceneBlock vec4At(int offset, float x, float y, float z, float w) {
        vec3At(offset, x, y, z);
        buffer.putFloat(offset + 12, w);
        return this;
    }

    SceneBlock matAt(int offset, Matrix4f value) {
        value.get(offset, buffer);
        return this;
    }

    /** The whole block, ready to be handed to the draw. */
    ByteBuffer get() {
        return buffer.clear().limit(bytes);
    }
}

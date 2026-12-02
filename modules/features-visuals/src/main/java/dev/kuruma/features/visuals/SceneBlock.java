package dev.kuruma.features.visuals;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import org.joml.Matrix4f;
import org.joml.Vector3f;

/**
 * A std140 uniform block written at explicit byte offsets, which is how the scene shaders' blocks are laid
 * out (a float after a three-component vector shares its sixteen bytes, which the game's own builder does not do).
 */
final class SceneBlock {

    private final ByteBuffer buffer;

    SceneBlock(int bytes) {
        buffer = ByteBuffer.allocateDirect(bytes).order(ByteOrder.nativeOrder());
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
        buffer.clear();
        return buffer;
    }
}

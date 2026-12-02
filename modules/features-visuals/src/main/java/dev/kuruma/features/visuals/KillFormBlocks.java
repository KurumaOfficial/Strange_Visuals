package dev.kuruma.features.visuals;

import com.mojang.blaze3d.buffers.Std140Builder;
import java.nio.ByteBuffer;
import org.joml.Matrix4f;
import org.joml.Vector3f;

/**
 * The {@code KillFormParams} blocks of the three body effects, written as the shaders declare them (ADR-0338).
 * The game's {@link Std140Builder} gives a {@code vec3} sixteen bytes; GLSL's std140 gives it twelve and lets a
 * following scalar sit in the rest. Where a scalar follows a vector it is written with the vector as one
 * {@code vec4}, so every member lies where the shader reads it. {@code KillFormBlocksTest} reads each member back
 * at the offset the shader file gives it.
 */
final class KillFormBlocks {

    private KillFormBlocks() {
    }

    /** The singularity: {@code time} follows {@code diskNormal} in its sixteen bytes. */
    static ByteBuffer hole(ByteBuffer into, Matrix4f world, int part, float progress, float height, Vector3f centre,
                           Vector3f normal, float seconds, float seed, int argb, float radius, Vector3f camera, float axisX,
                           float axisY, float flash) {
        Std140Builder block = Std140Builder.intoBuffer(into);
        block.putMat4f(world).putInt(part).putFloat(progress).putFloat(height)
            .putVec3(centre).putVec4(normal.x, normal.y, normal.z, seconds).putFloat(seed)
            .putVec4(red(argb), green(argb), blue(argb), alpha(argb))
            .putFloat(radius).putVec3(camera).putVec2(axisX, axisY).putFloat(flash);
        return block.get();
    }

    static ByteBuffer freeze(ByteBuffer into, Matrix4f world, float progress, float seconds, float height, int argb) {
        Std140Builder block = Std140Builder.intoBuffer(into);
        block.putMat4f(world).putFloat(progress).putFloat(seconds).putFloat(height)
            .putVec4(red(argb), green(argb), blue(argb), alpha(argb));
        return block.get();
    }

    static ByteBuffer burn(ByteBuffer into, Matrix4f world, float progress, float seconds, float seed, float height,
                           Vector3f wind, Vector3f sweep, float keyFrom, float keyTo, float voxel, Vector3f camera, int argb) {
        Std140Builder block = Std140Builder.intoBuffer(into);
        block.putMat4f(world).putFloat(progress).putFloat(seconds).putFloat(seed).putFloat(height)
            .putVec3(wind).putVec3(sweep).putVec2(keyFrom, keyTo).putFloat(voxel)
            .putVec3(camera).putVec4(red(argb), green(argb), blue(argb), alpha(argb));
        return block.get();
    }

    static float red(int argb) {
        return (argb >> 16 & 0xFF) / 255.0f;
    }

    static float green(int argb) {
        return (argb >> 8 & 0xFF) / 255.0f;
    }

    static float blue(int argb) {
        return (argb & 0xFF) / 255.0f;
    }

    static float alpha(int argb) {
        return (argb >>> 24) / 255.0f;
    }
}

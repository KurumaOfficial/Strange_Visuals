package dev.kuruma.features.visuals;

import com.mojang.blaze3d.buffers.Std140Builder;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.render.ModelForms;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

/**
 * The trail's echoes (ADR-0242): frozen copies of the player's model in the pose it walked past each
 * spot in, glowing along the edges of its cuboids, then crumbling away from the feet up. A copy is taken
 * every interval while the player moves, drawn by the 2.0 reference's own fragment shader. Render thread.
 */
final class TrailEchoes {

    static final int LIMIT = 28;
    /** How much of the skin shows through the colour. */
    private static final float SKIN_MIX = 0.6f;
    private static final int UNIFORM_BYTES = 96;

    private final Echo[] echoes = new Echo[LIMIT];
    private final Matrix4f world = new Matrix4f();
    private long lastTaken;
    private double lastX;
    private double lastY;
    private double lastZ;
    private boolean placed;
    private int next;

    /** Takes a copy now if the interval has passed and the player has moved. */
    void capture(LocalPlayer player, float intervalSeconds, long now) {
        if (placed && (now - lastTaken) / 1.0e9 < intervalSeconds) {
            return;
        }
        double dx = player.getX() - lastX;
        double dy = player.getY() - lastY;
        double dz = player.getZ() - lastZ;
        if (placed && dx * dx + dy * dy + dz * dz < 0.04) {
            return;
        }
        FormBody body = FormBody.of(player, true);
        if (body == null) {
            return;
        }
        ByteBuffer buffer = ModelForms.allocate(ModelForms.Shader.ECHO, body.quads * 6);
        int[][] corners = {{0, 1, 2}, {0, 2, 3}};
        float[][] face = {{0.0f, 0.0f}, {1.0f, 0.0f}, {1.0f, 1.0f}, {0.0f, 1.0f}};
        for (int q = 0; q < body.quads; q++) {
            for (int[] triangle : corners) {
                for (int c : triangle) {
                    buffer.putFloat(body.x(q, c)).putFloat(body.y(q, c)).putFloat(body.z(q, c))
                        .putFloat(body.u(q, c)).putFloat(body.v(q, c)).putFloat(face[c][0]).putFloat(face[c][1]);
                }
            }
        }
        if (echoes[next] != null) {
            echoes[next].mesh.close();
        }
        echoes[next] = new Echo(ModelForms.upload(buffer, body.quads * 6), body, player.getX(), player.getY(), player.getZ(),
            now);
        next = (next + 1) % LIMIT;
        lastTaken = now;
        lastX = player.getX();
        lastY = player.getY();
        lastZ = player.getZ();
        placed = true;
    }

    void render(WorldRender.Context context, float lifeSeconds, int argb) {
        long now = System.nanoTime();
        Vec3 camera = context.camera();
        Matrix4f pose = context.pose().last().pose();
        for (int i = 0; i < echoes.length; i++) {
            Echo echo = echoes[i];
            if (echo == null) {
                continue;
            }
            float age = (now - echo.born) / 1.0e9f;
            float progress = age / lifeSeconds;
            if (progress >= 1.0f) {
                echo.mesh.close();
                echoes[i] = null;
                continue;
            }
            world.set(pose).translate((float) (echo.x - camera.x), (float) (echo.y - camera.y), (float) (echo.z - camera.z));
            ByteBuffer uniforms = ByteBuffer.allocateDirect(UNIFORM_BYTES).order(ByteOrder.nativeOrder());
            Std140Builder.intoBuffer(uniforms).putMat4f(world)
                .putVec4((argb >> 16 & 0xFF) / 255.0f, (argb >> 8 & 0xFF) / 255.0f, (argb & 0xFF) / 255.0f,
                    (argb >>> 24) / 255.0f)
                .putFloat(progress).putFloat(age).putFloat(SKIN_MIX).putFloat(echo.body.height);
            ModelForms.draw(ModelForms.Shader.ECHO, ModelForms.Pass.GLOW, echo.mesh, 0, echo.mesh.count(), echo.body.skin,
                uniforms);
        }
    }

    void clear() {
        for (int i = 0; i < echoes.length; i++) {
            if (echoes[i] != null) {
                echoes[i].mesh.close();
                echoes[i] = null;
            }
        }
        placed = false;
        next = 0;
    }

    private record Echo(ModelForms.Mesh mesh, FormBody body, double x, double y, double z, long born) {
    }
}

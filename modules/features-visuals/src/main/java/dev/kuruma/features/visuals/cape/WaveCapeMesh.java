package dev.kuruma.features.visuals.cape;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;

/**
 * Draws a cape of the game's own size (10 × 16 × 1 texels, the texture's usual layout) as {@link CapeRope#LINKS} strips,
 * one per texel row, each turned by the chain of a {@link CapeRope} (ADR-0473). A strip's top edge is placed with the
 * strip above's pose, so neighbouring strips share their edge and the cloth has no seams. The texture coordinates are
 * fractions of the texture, so a larger picture cape maps the same way.
 *
 * <p>Render thread only: the strip poses are fixed scratch matrices, filled and drawn within one call.
 */
public final class WaveCapeMesh {

    private static final int LINKS = CapeRope.LINKS;
    private static final float HALF_WIDTH = 5.0f / 16.0f;
    private static final float ROW = 1.0f / 16.0f;
    private static final float DEPTH = 1.0f / 16.0f;
    /** The turn of a strip is about its middle row. */
    private static final float PIVOT = ROW / 2.0f;
    /** The cape hangs two texels behind the body, as the game's cape part does. */
    private static final float BEHIND = 2.0f / 16.0f;
    /** The game's resting tilt of the cape, degrees. */
    private static final float REST_TILT = 6.0f;
    private static final float CROUCH_TILT = 25.0f;
    private static final float CROUCH_RAISE = 0.15f;
    /** Wind: a small wave running down the cape, this many degrees either way, once round in this many milliseconds. */
    public static final float WIND_DEGREES = 3.0f;
    public static final long WIND_PERIOD_MILLIS = 1080L;

    // Texture fractions of a 64 × 32 cape layout.
    private static final float BACK_U0 = 1f / 64f;
    private static final float BACK_U1 = 11f / 64f;
    private static final float FRONT_U0 = 12f / 64f;
    private static final float FRONT_U1 = 22f / 64f;
    private static final float LEFT_U0 = 0f;
    private static final float LEFT_U1 = 1f / 64f;
    private static final float RIGHT_U0 = 11f / 64f;
    private static final float RIGHT_U1 = 12f / 64f;
    private static final float FACE_V0 = 1f / 32f;
    private static final float FACE_V1 = 17f / 32f;

    private final Matrix4f[] strips = new Matrix4f[LINKS];
    private final Vector3f normal = new Vector3f();

    public WaveCapeMesh() {
        for (int i = 0; i < LINKS; i++) {
            strips[i] = new Matrix4f();
        }
    }

    /**
     * The wind's tilt of strip {@code strip} in degrees, at {@code phase} (0 to 1) of the wind's round: a sine wave that
     * runs from the top of the cape to its hem.
     */
    public static float wind(int strip, float phase) {
        float along = (strip + 1) / (float) LINKS;
        return (float) Math.sin((along - phase) * Math.PI * 2.0) * WIND_DEGREES;
    }

    /**
     * How far strip {@code strip} turns from the body's plane, degrees, given how far its point is in front of the pin
     * ({@code ahead}, zero or less) and how far it is lifted: twice the angle of the line from the pin, so the swing
     * reads; a point that hangs straight or falls in front turns not at all.
     */
    public static float stripTurn(float ahead, float lifted) {
        float angle = -(float) Math.atan2(-lifted, ahead);
        if (angle <= 0.0f) {
            return 0.0f;
        }
        return (float) Math.toDegrees(Math.PI - angle) * 2.0f;
    }

    /** Draws the cape of {@code rope} under {@code base} (the cape layer's pose, at the player's back). */
    public void draw(Matrix4fc base, VertexConsumer out, int light, CapeRope rope, float partial, boolean crouching,
                     float windPhase) {
        for (int i = 0; i < LINKS; i++) {
            Matrix4f m = strips[i].set(base);
            m.translate(0.0f, 0.0f, BEHIND);
            float ahead = rope.ahead(i, partial);
            float lowered = -rope.lifted(i, partial);
            float tilt = REST_TILT;
            if (crouching) {
                tilt += CROUCH_TILT;
                m.translate(0.0f, CROUCH_RAISE, 0.0f);
            }
            if (windPhase >= 0.0f) {
                tilt += wind(i, windPhase);
            }
            m.rotateX((float) Math.toRadians(tilt));
            m.rotateY((float) Math.PI);
            m.translate(0.0f, lowered / LINKS, ahead / LINKS);
            float pivotY = PIVOT + i * ROW;
            m.translate(0.0f, pivotY, -PIVOT);
            m.rotateX((float) Math.toRadians(-stripTurn(ahead, -lowered)));
            m.translate(0.0f, -pivotY, PIVOT);
        }
        for (int i = 0; i < LINKS; i++) {
            Matrix4f now = strips[i];
            Matrix4f above = strips[i == 0 ? 0 : i - 1];
            float top = i * ROW;
            float bottom = top + ROW;
            float v0 = FACE_V0 + (FACE_V1 - FACE_V0) * i / LINKS;
            float v1 = FACE_V0 + (FACE_V1 - FACE_V0) * (i + 1) / LINKS;
            face(now, 0, 0, -1);
            corner(out, light, above, HALF_WIDTH, top, -DEPTH, BACK_U1, v0);
            corner(out, light, above, -HALF_WIDTH, top, -DEPTH, BACK_U0, v0);
            corner(out, light, now, -HALF_WIDTH, bottom, -DEPTH, BACK_U0, v1);
            corner(out, light, now, HALF_WIDTH, bottom, -DEPTH, BACK_U1, v1);
            face(now, 0, 0, 1);
            corner(out, light, now, HALF_WIDTH, bottom, 0.0f, FRONT_U1, v1);
            corner(out, light, now, -HALF_WIDTH, bottom, 0.0f, FRONT_U0, v1);
            corner(out, light, above, -HALF_WIDTH, top, 0.0f, FRONT_U0, v0);
            corner(out, light, above, HALF_WIDTH, top, 0.0f, FRONT_U1, v0);
            face(now, -1, 0, 0);
            corner(out, light, now, -HALF_WIDTH, bottom, 0.0f, LEFT_U1, v1);
            corner(out, light, now, -HALF_WIDTH, bottom, -DEPTH, LEFT_U0, v1);
            corner(out, light, above, -HALF_WIDTH, top, -DEPTH, LEFT_U0, v0);
            corner(out, light, above, -HALF_WIDTH, top, 0.0f, LEFT_U1, v0);
            face(now, 1, 0, 0);
            corner(out, light, now, HALF_WIDTH, bottom, -DEPTH, RIGHT_U0, v1);
            corner(out, light, now, HALF_WIDTH, bottom, 0.0f, RIGHT_U1, v1);
            corner(out, light, above, HALF_WIDTH, top, 0.0f, RIGHT_U1, v0);
            corner(out, light, above, HALF_WIDTH, top, -DEPTH, RIGHT_U0, v0);
            if (i == 0) {
                // The top edge takes the face's first row, so a picture cape shows no stray strip there.
                face(now, 0, -1, 0);
                corner(out, light, now, HALF_WIDTH, 0.0f, 0.0f, BACK_U1, FACE_V0);
                corner(out, light, now, -HALF_WIDTH, 0.0f, 0.0f, BACK_U0, FACE_V0);
                corner(out, light, now, -HALF_WIDTH, 0.0f, -DEPTH, BACK_U0, FACE_V0);
                corner(out, light, now, HALF_WIDTH, 0.0f, -DEPTH, BACK_U1, FACE_V0);
            }
            if (i == LINKS - 1) {
                face(now, 0, 1, 0);
                corner(out, light, now, HALF_WIDTH, bottom, -DEPTH, BACK_U1, FACE_V1);
                corner(out, light, now, -HALF_WIDTH, bottom, -DEPTH, BACK_U0, FACE_V1);
                corner(out, light, now, -HALF_WIDTH, bottom, 0.0f, BACK_U0, FACE_V1);
                corner(out, light, now, HALF_WIDTH, bottom, 0.0f, BACK_U1, FACE_V1);
            }
        }
    }

    /** Sets the normal of the next face: the strip's own direction, turned by its pose. */
    private void face(Matrix4f pose, float x, float y, float z) {
        pose.transformDirection(normal.set(x, y, z)).normalize();
    }

    private void corner(VertexConsumer out, int light, Matrix4f pose, float x, float y, float z, float u, float v) {
        out.addVertex(pose, x, y, z)
            .setColor(0xFFFFFFFF)
            .setUv(u, v)
            .setOverlay(OverlayTexture.NO_OVERLAY)
            .setLight(light)
            .setNormal(normal.x, normal.y, normal.z);
    }
}

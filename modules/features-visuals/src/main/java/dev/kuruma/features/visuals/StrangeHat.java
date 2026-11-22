package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import dev.kuruma.api.anim.StrangeShaderTheme;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.render.Cosmos;
import dev.kuruma.render.WorldPipelines;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import org.joml.Matrix4f;
import org.joml.Vector3f;

/**
 * Strange Visuals' "Китайская шляпа": a cone standing on the player's head in the world - not on
 * the head model, so it keeps upright and still as the head turns - its brim a ring of
 * {@code segments}, its point {@code height} above. One colour; two colours in alternating tenths of
 * the brim with their mix at the point, turning if wanted; or a shader theme painted into the cone
 * through {@link Cosmos}, its rim in the theme's moving second colour. An outline runs round the
 * brim. Seen from inside, the cone shows its inner side too.
 */
final class StrangeHat {

    enum ColorMode { ONE, TWO, SHADER }

    /**
     * One frame's settings.
     *
     * @param alpha 0-255, of the fill; the outline is never below 40
     * @param spin degrees the two-colour hat has turned
     */
    record Look(ColorMode mode, StrangeShaderTheme theme, int first, int second, int alpha, int segments, float height,
                float radius, boolean outline, float outlineWidth, float spin) {
    }

    private final Vector3f normal = new Vector3f();
    private float[] cos = new float[0];
    private float[] sin = new float[0];

    /** Draws the hat on {@code player}. */
    void draw(WorldRender.Context context, Player player, Look look) {
        float partial = context.partialTick();
        double x = Mth.lerp(partial, player.xo, player.getX());
        double y = Mth.lerp(partial, player.yo, player.getY());
        double z = Mth.lerp(partial, player.zo, player.getZ());
        float lift = !player.getItemBySlot(EquipmentSlot.HEAD).isEmpty() ? -0.08f : player.isShiftKeyDown() ? 0.1f : 0.03f;
        double hatY = y + player.getBbHeight() - lift;
        var camera = context.camera();
        PoseStack pose = context.pose();
        pose.pushPose();
        pose.translate(x - camera.x, hatY - camera.y, z - camera.z);
        if (look.mode() == ColorMode.TWO && look.spin() != 0) {
            pose.mulPose(Axis.YP.rotationDegrees(look.spin()));
        }
        circle(Math.max(3, look.segments()));
        PoseStack.Pose at = pose.last();
        if (look.mode() == ColorMode.SHADER) {
            shaded(context, at, look);
        } else {
            if (look.alpha() > 0) {
                fill(context.buffers().getBuffer(WorldPipelines.TRIANGLES), at.pose(), look);
            }
            outline(context, at, look, false);
        }
        pose.popPose();
    }

    void submitDoll(PoseStack pose, SubmitNodeCollector collector, AvatarRenderState state, Look appearance) {
        pose.translate(0, state.headEquipment.isEmpty() ? -0.49f : -0.57f, 0);
        pose.mulPose(Axis.XP.rotationDegrees(180));
        if (appearance.spin() != 0) {
            pose.mulPose(Axis.YP.rotationDegrees(appearance.spin()));
        }
        Look look = appearance.mode() == ColorMode.SHADER ? presetDollLook(appearance) : appearance;
        if (look.alpha() > 0) {
            collector.submitCustomGeometry(pose, WorldPipelines.TRIANGLES, (at, buffer) -> {
                circle(Math.max(3, look.segments()));
                fill(buffer, at.pose(), look);
            });
        }
        if (look.outline()) {
            collector.submitCustomGeometry(pose, RenderTypes.linesTranslucent(), (at, buffer) -> {
                circle(Math.max(3, look.segments()));
                outline(buffer, at, look, false);
            });
        }
    }

    private static Look presetDollLook(Look look) {
        var preset = look.theme();
        return new Look(ColorMode.TWO, preset, preset.primary(), preset.accent(), look.alpha(), look.segments(),
            look.height(), look.radius(), look.outline(), look.outlineWidth(), look.spin());
    }

    private void circle(int segments) {
        if (cos.length == segments + 1) {
            return;
        }
        cos = new float[segments + 1];
        sin = new float[segments + 1];
        for (int i = 0; i <= segments; i++) {
            float angle = (float) Math.toRadians(i * (360.0 / segments));
            cos[i] = (float) Math.cos(angle);
            sin[i] = (float) Math.sin(angle);
        }
    }

    /** The cone's two sides: each slice from the point down to two neighbouring brim points. */
    private void fill(VertexConsumer buffer, Matrix4f m, Look look) {
        int segments = cos.length - 1;
        int point = withAlpha(look.mode() == ColorMode.ONE ? look.first() : half(look.first(), look.second()), look.alpha());
        float r = look.radius();
        float h = look.height();
        for (int i = 0; i < segments; i++) {
            int from = segmentColor(i, segments, look, look.alpha());
            int to = segmentColor(i + 1, segments, look, look.alpha());
            buffer.addVertex(m, 0, h, 0).setColor(point);
            buffer.addVertex(m, cos[i + 1] * r, 0, sin[i + 1] * r).setColor(to);
            buffer.addVertex(m, cos[i] * r, 0, sin[i] * r).setColor(from);
            buffer.addVertex(m, 0, h, 0).setColor(point);
            buffer.addVertex(m, cos[i] * r, 0, sin[i] * r).setColor(from);
            buffer.addVertex(m, cos[i + 1] * r, 0, sin[i + 1] * r).setColor(to);
        }
    }

    private void shaded(WorldRender.Context context, PoseStack.Pose at, Look look) {
        if (look.alpha() <= 0 && !look.outline()) {
            return;
        }
        if (look.alpha() > 0) {
            StrangeShaderTheme theme = look.theme();
            Matrix4f m = at.pose();
            float r = look.radius();
            float h = look.height();
            int segments = cos.length - 1;
            Cosmos.begin();
            VertexConsumer white = context.buffers().getBuffer(Cosmos.MASK_FILL);
            for (int i = 0; i < segments; i++) {
                white.addVertex(m, 0, h, 0).setColor(0xFFFFFFFF);
                white.addVertex(m, cos[i] * r, 0, sin[i] * r).setColor(0xFFFFFFFF);
                white.addVertex(m, cos[i + 1] * r, 0, sin[i + 1] * r).setColor(0xFFFFFFFF);
                white.addVertex(m, 0, h, 0).setColor(0xFFFFFFFF);
            }
            context.flush(Cosmos.MASK_FILL);
            boolean pulse = theme.pulse();
            Cosmos.end(new Cosmos.Look(theme.index(), theme.primary(), theme.accent(), 42.0f * theme.density(),
                0.28f * theme.speed(), 0.96f * theme.intensity(), 0.36f * theme.edge(), theme.pattern(), theme.sparkle(),
                theme.starMix(), pulse ? 0.86f : 1.0f, pulse, look.alpha() / 255.0f));
        }
        outline(context, at, look, true);
    }

    private void outline(WorldRender.Context context, PoseStack.Pose at, Look look, boolean shader) {
        if (!look.outline()) {
            return;
        }
        outline(context.buffers().getBuffer(RenderTypes.linesTranslucent()), at, look, shader);
    }

    private void outline(VertexConsumer lines, PoseStack.Pose at, Look look, boolean shader) {
        int segments = cos.length - 1;
        int alpha = Math.max(look.alpha(), 40);
        float r = look.radius();
        long now = System.currentTimeMillis();
        for (int i = 0; i < segments; i++) {
            int from = shader ? shaderRim(look.theme(), i, segments, alpha, now) : segmentColor(i, segments, look, alpha);
            int to = shader ? shaderRim(look.theme(), i + 1, segments, alpha, now) : segmentColor(i + 1, segments, look, alpha);
            normal.set(cos[i + 1] - cos[i], 0, sin[i + 1] - sin[i]).normalize();
            lines.addVertex(at, cos[i] * r, 0, sin[i] * r).setColor(from).setNormal(at, normal)
                .setLineWidth(look.outlineWidth());
            lines.addVertex(at, cos[i + 1] * r, 0, sin[i + 1] * r).setColor(to).setNormal(at, normal)
                .setLineWidth(look.outlineWidth());
        }
    }

    /** One colour, or the two in turn by tenths of the brim. */
    private static int segmentColor(int index, int segments, Look look, int alpha) {
        if (look.mode() == ColorMode.ONE) {
            return withAlpha(look.first(), alpha);
        }
        float percent = index / (float) segments * 100.0f;
        return withAlpha((int) (percent / 10.0f) % 2 == 0 ? look.first() : look.second(), alpha);
    }

    /** The theme's second colour, moving round the brim, as the reference's animated secondary. */
    private static int shaderRim(StrangeShaderTheme theme, int index, int segments, int alpha, long now) {
        double phase = index / (double) Math.max(1, segments) * Math.PI * 2.0;
        int color = theme.color(now, phase + Math.PI * 0.5);
        int a = Math.max(0, Math.min(255, (int) (Math.max(0f, Math.min(1f, alpha / 255.0f)) * 255.0f)));
        return a << 24 | color & 0xFFFFFF;
    }

    /** The reference's half-way mix: channels as fractions, truncated back to bytes. */
    private static int half(int first, int second) {
        int result = 0;
        for (int shift = 0; shift < 32; shift += 8) {
            float a = (first >>> shift & 0xFF) / 255.0f;
            float b = (second >>> shift & 0xFF) / 255.0f;
            double mixed = a + (b - a) * 0.5;
            result |= (int) (mixed * 255.0f) << shift;
        }
        return result;
    }

    private static int withAlpha(int color, int alpha) {
        return Math.max(0, Math.min(255, alpha)) << 24 | color & 0xFFFFFF;
    }
}

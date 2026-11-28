package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.render.WorldPipelines;
import dev.kuruma.render.WorldTexture;
import java.util.List;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

/** Draws the seventh style's hit sprites: flat quads turned to the camera and spun, in ordinary transparency. */
final class Style7Particles {

    private static final String[] FILES = {"dollar", "glow", "heart", "lightning", "point", "snowflake", "star", "starnew"};
    private static final WorldTexture[] TEXTURES = new WorldTexture[FILES.length];

    static {
        for (int i = 0; i < FILES.length; i++) {
            TEXTURES[i] = WorldTexture.classpath("/assets/kuruma/textures/particles/style7/" + FILES[i] + ".png");
        }
    }

    private static final float CUBE_LINE = 1.35f;

    private Style7Particles() {
    }

    static void draw(WorldRender.Context context, Camera camera, List<Style7Burst.Particle> particles, int color) {
        Vec3 origin = context.camera();
        int red = color >> 16 & 0xFF;
        int green = color >> 8 & 0xFF;
        int blue = color & 0xFF;
        for (int texture = 0; texture < TEXTURES.length; texture++) {
            VertexConsumer buffer = null;
            for (Style7Burst.Particle p : particles) {
                if (p.texture != texture || p.alpha <= 0f || p.size <= 0f) {
                    continue;
                }
                if (buffer == null) {
                    RenderType type = TEXTURES[texture].type(WorldPipelines.Blend.TRANSLUCENT, true);
                    if (type == null) {
                        break;
                    }
                    buffer = context.buffers().getBuffer(type);
                }
                int alpha = Math.min(Math.max((int) (255.0f * p.alpha), 0), 255);
                quad(context.pose(), camera, buffer, p.x - origin.x, p.y - origin.y, p.z - origin.z, p.size, p.rotation,
                    red, green, blue, alpha);
            }
        }
    }

    /** The picture of a texture number, for the ambient specks. */
    static void drawSpecks(WorldRender.Context context, Camera camera, List<Style7Drift.Speck> specks, int color,
                           int texture) {
        RenderType type = TEXTURES[texture].type(WorldPipelines.Blend.TRANSLUCENT, true);
        if (type == null) {
            return;
        }
        VertexConsumer buffer = context.buffers().getBuffer(type);
        Vec3 origin = context.camera();
        for (Style7Drift.Speck speck : specks) {
            if (speck.alpha <= 0f || speck.size <= 0f) {
                continue;
            }
            quad(context.pose(), camera, buffer, speck.x - origin.x, speck.y - origin.y, speck.z - origin.z, speck.size,
                speck.rotation, color >> 16 & 0xFF, color >> 8 & 0xFF, color & 0xFF,
                Math.min(Math.max((int) (255.0f * speck.alpha), 0), 255));
        }
    }

    /** Turning wireframe cubes, each with a faint glow behind it. */
    static void drawCubes(WorldRender.Context context, Camera camera, List<Style7Drift.Speck> specks, int color) {
        Vec3 origin = context.camera();
        int red = color >> 16 & 0xFF;
        int green = color >> 8 & 0xFF;
        int blue = color & 0xFF;
        RenderType glow = TEXTURES[1].type(WorldPipelines.Blend.TRANSLUCENT, true);
        if (glow != null) {
            VertexConsumer buffer = context.buffers().getBuffer(glow);
            for (Style7Drift.Speck speck : specks) {
                int alpha = Math.min(Math.max((int) (speck.alpha * 0.19f * 255.0f), 0), 255);
                if (speck.alpha <= 0f || speck.size <= 0f || alpha <= 0) {
                    continue;
                }
                quad(context.pose(), camera, buffer, speck.x - origin.x, speck.y - origin.y, speck.z - origin.z,
                    speck.size * 3.1f, 0f, red, green, blue, alpha);
            }
        }
        VertexConsumer lines = context.buffers().getBuffer(net.minecraft.client.renderer.rendertype.RenderTypes.lines());
        PoseStack pose = context.pose();
        for (Style7Drift.Speck speck : specks) {
            int alpha = Math.min(Math.max((int) (speck.alpha * 255.0f), 0), 255);
            if (speck.alpha <= 0f || speck.size <= 0f || alpha <= 0) {
                continue;
            }
            float drift = (float) speck.drift;
            pose.pushPose();
            pose.translate(speck.x - origin.x, speck.y - origin.y, speck.z - origin.z);
            pose.mulPose(com.mojang.math.Axis.YP.rotation(speck.rotation + drift));
            pose.mulPose(com.mojang.math.Axis.XP.rotation(speck.rotation * 0.68f + drift * 0.57f));
            pose.mulPose(com.mojang.math.Axis.ZP.rotation(speck.rotation * 0.43f - drift * 0.31f));
            cube(lines, pose.last(), speck.size * 0.78f, red, green, blue, alpha);
            pose.popPose();
        }
    }

    /** The twelve edges of a cube of half-width {@code h}; each runs along one axis and is lit along it. */
    private static void cube(VertexConsumer lines, PoseStack.Pose pose, float h, int red, int green, int blue, int alpha) {
        for (int axis = 0; axis < 3; axis++) {
            int a = (axis + 1) % 3;
            int b = (axis + 2) % 3;
            for (int corner = 0; corner < 4; corner++) {
                float[] from = new float[3];
                float[] to = new float[3];
                from[axis] = -h;
                to[axis] = h;
                from[a] = to[a] = (corner & 1) == 0 ? -h : h;
                from[b] = to[b] = (corner & 2) == 0 ? -h : h;
                float nx = axis == 0 ? 1f : 0f;
                float ny = axis == 1 ? 1f : 0f;
                float nz = axis == 2 ? 1f : 0f;
                lines.addVertex(pose, from[0], from[1], from[2]).setColor(red, green, blue, alpha)
                    .setNormal(pose, nx, ny, nz).setLineWidth(CUBE_LINE);
                lines.addVertex(pose, to[0], to[1], to[2]).setColor(red, green, blue, alpha)
                    .setNormal(pose, nx, ny, nz).setLineWidth(CUBE_LINE);
            }
        }
    }

    private static void quad(PoseStack pose, Camera camera, VertexConsumer buffer, double x, double y, double z,
                             float half, float rotation, int red, int green, int blue, int alpha) {
        pose.pushPose();
        pose.translate(x, y, z);
        pose.mulPose(camera.rotation());
        pose.mulPose(com.mojang.math.Axis.ZP.rotation(rotation));
        Matrix4f matrix = pose.last().pose();
        buffer.addVertex(matrix, -half, half, 0f).setUv(0f, 0f).setColor(red, green, blue, alpha);
        buffer.addVertex(matrix, half, half, 0f).setUv(1f, 0f).setColor(red, green, blue, alpha);
        buffer.addVertex(matrix, half, -half, 0f).setUv(1f, 1f).setColor(red, green, blue, alpha);
        buffer.addVertex(matrix, -half, -half, 0f).setUv(0f, 1f).setColor(red, green, blue, alpha);
        pose.popPose();
    }
}

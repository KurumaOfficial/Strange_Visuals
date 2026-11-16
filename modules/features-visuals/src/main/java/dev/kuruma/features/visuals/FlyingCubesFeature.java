package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.IntSetting;
import dev.kuruma.render.WorldPipelines;
import dev.kuruma.render.WorldTexture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

/**
 * Strange Visuals' Cubes ("Кубики"): small glowing cubes hang in the air around the player, a new
 * one every 0.2 s up to the chosen number, 2-5 blocks away and above the head. Each turns slowly,
 * its faces and edges added onto the scene in the chosen colour inside two soft glows, fades in
 * over 1.2 s, and after 10 s fades out and is gone.
 */
public final class FlyingCubesFeature extends Feature implements WorldRender.Listener {

    private static final WorldTexture GLOW = WorldTexture.classpath("/assets/kuruma/textures/cubes/dashbloom.png");
    private static final WorldTexture GLOW_SMALL = WorldTexture.classpath("/assets/kuruma/textures/cubes/dashbloomsample.png");
    private static final float SIZE = 0.26f;
    private static final long FADE = 1200;
    private static final long LIFE = 10_000;

    private final IntSetting count = settings().integer("cubes", 100, 50, 300);
    private final ColorSetting color = settings().color("color", 0xFF83A6E8);
    private final List<Cube> cubes = new ArrayList<>();
    private WorldRender world;
    private long lastSpawn;

    /** One cube: where it floats, how it drifts, and its fade. */
    private static final class Cube {
        double x;
        double y;
        double z;
        final double driftX;
        final double driftY;
        final double driftZ;
        final float phase;
        final long born;
        long fadeOutAt = -1;
        long lastUpdate;
        float alpha;

        Cube(Vec3 around, float height, long now) {
            ThreadLocalRandom random = ThreadLocalRandom.current();
            phase = (float) random.nextDouble(0, 100);
            double radius = random.nextDouble(2, 5);
            double angle = random.nextDouble(0, Math.PI * 2);
            x = around.x + Math.cos(angle) * radius;
            z = around.z + Math.sin(angle) * radius;
            y = around.y + 2 + random.nextDouble(0, height + 2);
            // The reference's drift is a few ten-thousandths of a block per 16 ms: a slow creep.
            driftX = random.nextDouble(-0.5, 0.5) * 0.001;
            driftY = random.nextDouble(-0.5, 0.5) * 0.001;
            driftZ = random.nextDouble(-0.5, 0.5) * 0.001;
            born = now;
            lastUpdate = now;
        }

        void update(long now) {
            long elapsed = Math.max(1, now - lastUpdate);
            lastUpdate = now;
            float steps = elapsed / 16f;
            x += driftX * steps;
            y += driftY * steps;
            z += driftZ * steps;
            if (fadeOutAt < 0 && now - born > LIFE) {
                fadeOutAt = now;
            }
            alpha = fadeOutAt < 0 ? ease(now - born) : 1 - ease(now - fadeOutAt);
            if (fadeOutAt >= 0 && now - fadeOutAt >= FADE) {
                alpha = 0;
            }
        }

        boolean gone() {
            return fadeOutAt >= 0 && alpha <= 0;
        }

        /** The reference's ease in-out quad over the fade time. */
        private static float ease(long millis) {
            double t = Math.min(1, millis / (double) FADE);
            return (float) (t < 0.5 ? 2 * t * t : 1 - Math.pow(-2 * t + 2, 2) / 2);
        }
    }

    public FlyingCubesFeature() {
        super("cubes", FeatureCategory.WORLD);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        world = services.require(WorldRender.class);
        world.addListener(this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (world != null) {
            world.removeListener(this);
        }
        world = null;
        cubes.clear();
    }

    @Override
    public void onTick(ServiceRegistry services) {
        LocalPlayer player = Minecraft.getInstance().player;
        long now = System.currentTimeMillis();
        if (player != null && cubes.size() < count.get() && now - lastSpawn >= 200) {
            cubes.add(new Cube(player.position(), player.getBbHeight(), now));
            lastSpawn = now;
        }
    }

    @Override
    public void render(WorldRender.Context context) {
        if (cubes.isEmpty()) {
            return;
        }
        long now = System.currentTimeMillis();
        for (Iterator<Cube> it = cubes.iterator(); it.hasNext(); ) {
            Cube cube = it.next();
            cube.update(now);
            if (cube.gone()) {
                it.remove();
            }
        }
        Camera camera = Minecraft.getInstance().gameRenderer.getMainCamera();
        Vec3 view = context.camera();
        float spin = (now % 9000L) / 9000f * 360f;
        int base = color.get();
        PoseStack pose = context.pose();
        VertexConsumer faces = context.buffers().getBuffer(WorldPipelines.GLOW_QUADS);
        for (Cube cube : cubes) {
            if (cube.alpha <= 0) {
                continue;
            }
            pose.pushPose();
            pose.translate(cube.x - view.x, cube.y - view.y, cube.z - view.z);
            pose.mulPose(Axis.YP.rotationDegrees(spin + cube.phase));
            pose.mulPose(Axis.XP.rotationDegrees(spin * 0.5f));
            cubeFaces(faces, pose.last().pose(), withAlpha(base, cube.alpha * 0.2f));
            pose.popPose();
        }
        VertexConsumer edges = context.buffers().getBuffer(WorldPipelines.GLOW_LINES);
        for (Cube cube : cubes) {
            if (cube.alpha <= 0) {
                continue;
            }
            pose.pushPose();
            pose.translate(cube.x - view.x, cube.y - view.y, cube.z - view.z);
            pose.mulPose(Axis.YP.rotationDegrees(spin + cube.phase));
            pose.mulPose(Axis.XP.rotationDegrees(spin * 0.5f));
            cubeEdges(edges, pose.last().pose(), withAlpha(base, cube.alpha * 0.4f));
            pose.popPose();
        }
        glows(context, GLOW.type(WorldPipelines.Blend.ADD, true), camera, view, base, 80, SIZE * 6);
        glows(context, GLOW_SMALL.type(WorldPipelines.Blend.ADD, true), camera, view, base, 140, SIZE * 2);
    }

    private void glows(WorldRender.Context context, RenderType type, Camera camera, Vec3 view, int base, int strength, float size) {
        if (type == null) {
            return;
        }
        VertexConsumer consumer = context.buffers().getBuffer(type);
        PoseStack pose = context.pose();
        float half = size / 2;
        for (Cube cube : cubes) {
            if (cube.alpha <= 0) {
                continue;
            }
            pose.pushPose();
            pose.translate(cube.x - view.x, cube.y - view.y, cube.z - view.z);
            pose.mulPose(Axis.YP.rotationDegrees(-camera.yRot()));
            pose.mulPose(Axis.XP.rotationDegrees(camera.xRot()));
            Matrix4f matrix = pose.last().pose();
            int color = (int) (strength * cube.alpha) << 24 | base & 0xFFFFFF;
            consumer.addVertex(matrix, -half, -half, 0).setUv(0, 1).setColor(color);
            consumer.addVertex(matrix, half, -half, 0).setUv(1, 1).setColor(color);
            consumer.addVertex(matrix, half, half, 0).setUv(1, 0).setColor(color);
            consumer.addVertex(matrix, -half, half, 0).setUv(0, 0).setColor(color);
            pose.popPose();
        }
    }

    private static int withAlpha(int color, float alpha) {
        return Math.round((color >>> 24) * alpha) << 24 | color & 0xFFFFFF;
    }

    private static void cubeFaces(VertexConsumer consumer, Matrix4f m, int color) {
        float h = SIZE / 2;
        quad(consumer, m, color, -h, h, -h, -h, h, h, h, h, h, h, h, -h);
        quad(consumer, m, color, -h, -h, -h, h, -h, -h, h, -h, h, -h, -h, h);
        quad(consumer, m, color, -h, h, h, -h, -h, h, h, -h, h, h, h, h);
        quad(consumer, m, color, -h, h, -h, h, h, -h, h, -h, -h, -h, -h, -h);
        quad(consumer, m, color, -h, h, -h, -h, -h, -h, -h, -h, h, -h, h, h);
        quad(consumer, m, color, h, h, -h, h, h, h, h, -h, h, h, -h, -h);
    }

    private static void quad(VertexConsumer consumer, Matrix4f m, int color, float... corners) {
        for (int i = 0; i < 12; i += 3) {
            consumer.addVertex(m, corners[i], corners[i + 1], corners[i + 2]).setColor(color);
        }
    }

    private static void cubeEdges(VertexConsumer consumer, Matrix4f m, int color) {
        float h = SIZE / 2;
        float[][] edges = {
            {-h, -h, -h, h, -h, -h}, {h, -h, -h, h, -h, h}, {h, -h, h, -h, -h, h}, {-h, -h, h, -h, -h, -h},
            {-h, h, -h, h, h, -h}, {h, h, -h, h, h, h}, {h, h, h, -h, h, h}, {-h, h, h, -h, h, -h},
            {-h, -h, -h, -h, h, -h}, {h, -h, -h, h, h, -h}, {h, -h, h, h, h, h}, {-h, -h, h, -h, h, h}};
        for (float[] e : edges) {
            consumer.addVertex(m, e[0], e[1], e[2]).setColor(color);
            consumer.addVertex(m, e[3], e[4], e[5]).setColor(color);
        }
    }
}

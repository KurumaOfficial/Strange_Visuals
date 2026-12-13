package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.Cosmetics;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.IntSetting;
import dev.kuruma.render.WorldPipelines;
import java.util.ArrayDeque;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.util.Mth;
import org.joml.Matrix4f;
import org.joml.Vector3f;

/**
 * Three glowing spheres round the player's own body (ADR-0300): standing round, circling, winding up and down
 * a column or riding a wave, each with a shaded ball, a soft glow and, if wanted, a trail or a fiery
 * trail. Worn from the cosmetics menu with the auras; drawn only on oneself, as the rest of the cosmetics.
 * Where each sphere is lives in {@link OrbitSpheres}.
 *
 * <p>Departures from the reference: the trail takes a point every 1/60 s instead of every frame, so it is
 * as long in time at any frame rate; each sphere's own offset editor is one side and one forward offset.
 */
public final class OrbitSpheresFeature extends Feature implements WorldRender.Listener {

    private static final int STACKS = 18;
    private static final int SLICES = 28;
    private static final long TRAIL_STEP_MILLIS = 17;
    private static final float[] UNIT_X;
    private static final float[] UNIT_Y;
    private static final float[] UNIT_Z;

    static {
        int nodes = (STACKS + 1) * SLICES;
        UNIT_X = new float[nodes];
        UNIT_Y = new float[nodes];
        UNIT_Z = new float[nodes];
        int at = 0;
        for (int row = 0; row <= STACKS; row++) {
            double phi = (double) row / STACKS * Math.PI - Math.PI / 2.0;
            float y = (float) Math.sin(phi);
            float ring = (float) Math.cos(phi);
            for (int column = 0; column < SLICES; column++, at++) {
                double theta = (double) column / SLICES * Math.PI * 2.0;
                UNIT_X[at] = (float) (Math.cos(theta) * ring);
                UNIT_Y[at] = y;
                UNIT_Z[at] = (float) (Math.sin(theta) * ring);
            }
        }
    }

    private final EnumSetting<OrbitSpheres.Mode> mode = settings().enumValue("mode", OrbitSpheres.Mode.class,
        OrbitSpheres.Mode.STATIC);
    private final EnumSetting<OrbitSpheres.Effect> effect = settings().enumValue("effect", OrbitSpheres.Effect.class,
        OrbitSpheres.Effect.TRAIL);
    private final ColorSetting first = settings().color("color1", 0xC8FFC864);
    private final ColorSetting second = settings().color("color2", 0xC8FF96FF);
    private final ColorSetting third = settings().color("color3", 0xC89696FF);
    private final FloatSetting size = settings().steppedFloat("size", 0.12f, 0.05f, 0.22f, 0.01f);
    private final FloatSetting radius = settings().steppedFloat("radius", 0.42f, 0.18f, 1.25f, 0.01f);
    private final FloatSetting height = settings().steppedFloat("height", 0.05f, -1.20f, 3.50f, 0.01f);
    private final FloatSetting speed = settings().when(() -> mode.value() != OrbitSpheres.Mode.STATIC)
        .steppedFloat("speed", 1.85f, 0.2f, 4.0f, 0.01f);
    private final FloatSetting breathe = settings().steppedFloat("breathe", 0.08f, 0.0f, 0.30f, 0.01f);
    private final FloatSetting spiralHeight = settings().when(() -> mode.value() == OrbitSpheres.Mode.SPIRAL
        || mode.value() == OrbitSpheres.Mode.SPIRAL_V2).steppedFloat("spiralheight", 1.25f, 0.2f, 6.0f, 0.01f);
    private final FloatSetting waveAmplitude = settings().when(() -> mode.value() == OrbitSpheres.Mode.WAVES)
        .steppedFloat("waveamplitude", 0.22f, 0.0f, 1.2f, 0.01f);
    private final FloatSetting waveFrequency = settings().when(() -> mode.value() == OrbitSpheres.Mode.WAVES)
        .steppedFloat("wavefrequency", 2.4f, 0.6f, 8.0f, 0.01f);
    private final FloatSetting side = settings().steppedFloat("side", 0.0f, -1.5f, 1.5f, 0.01f);
    private final FloatSetting forward = settings().steppedFloat("forward", 0.0f, -1.5f, 1.5f, 0.01f);
    private final IntSetting trailLength = settings().when(() -> effect.value() != OrbitSpheres.Effect.NONE)
        .integer("traillength", 18, 6, 48);
    private final FloatSetting trailPower = settings().when(() -> effect.value() != OrbitSpheres.Effect.NONE)
        .steppedFloat("trailpower", 1.10f, 0.2f, 2.2f, 0.01f);
    private final BooleanSetting firstPerson = settings().bool("firstperson", true);

    private final java.util.List<ArrayDeque<double[]>> trails = new java.util.ArrayList<>();
    private final long[] lastTrailPoint = new long[6];
    private final double[][] spots = new double[6][4];
    private final float[] trailColor = new float[4];
    private final int[] nodeColor = new int[(STACKS + 1) * SLICES];
    private final Vector3f cameraRight = new Vector3f();
    private final Vector3f cameraUp = new Vector3f();
    private WorldRender worldRender;

    public OrbitSpheresFeature() {
        super("orbitspheres", FeatureCategory.VISUALS);
        for (int i = 0; i < 6; i++) {
            trails.add(new ArrayDeque<>());
        }
    }

    @Override
    public boolean visibleInMenu() {
        return false;
    }

    @Override
    public boolean bindable() {
        return false;
    }

    @Override
    public void onInstalled(ServiceRegistry services) {
        var catalog = services.require(FeatureCatalog.class);
        services.require(Cosmetics.class).register(new Cosmetics.Category("auras", "cosmetics.category.auras"),
            new Cosmetics.Item(id(), nameKey(), descriptionKey(), settingList(), () -> catalog.isEnabled(id()),
                enabled -> catalog.setEnabled(id(), enabled), (Cosmetics.AvatarAppearance) state -> { }));
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        worldRender = services.require(WorldRender.class);
        worldRender.addListener(this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (worldRender != null) {
            worldRender.removeListener(this);
        }
        worldRender = null;
        clearTrails();
    }

    private void clearTrails() {
        for (ArrayDeque<double[]> trail : trails) {
            trail.clear();
        }
    }

    @Override
    public void render(WorldRender.Context context) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        if (player == null || minecraft.level == null || player.isInvisible() || player.isSpectator()
            || minecraft.options.getCameraType().isFirstPerson() && !firstPerson.get()) {
            clearTrails();
            return;
        }
        float partial = context.partialTick();
        double px = Mth.lerp(partial, player.xo, player.getX());
        double py = Mth.lerp(partial, player.yo, player.getY());
        double pz = Mth.lerp(partial, player.zo, player.getZ());
        float bodyYaw = Mth.rotLerp(partial, player.yBodyRotO, player.yBodyRot);
        long now = System.currentTimeMillis();
        float seconds = (now % 1_000_000L) / 1000.0f;
        OrbitSpheres.Mode shown = mode.value();
        OrbitSpheres.Params params = new OrbitSpheres.Params(radius.get(), height.get(), speed.get(), breathe.get(),
            spiralHeight.get(), waveAmplitude.get(), waveFrequency.get(), size.get(), side.get(), forward.get());
        Camera camera = minecraft.gameRenderer.getMainCamera();
        cameraRight.set(1, 0, 0).rotate(camera.rotation());
        cameraUp.set(0, 1, 0).rotate(camera.rotation());
        var eye = context.camera();
        Matrix4f pose = context.pose().last().pose();
        RenderType glowType = Style5TargetEsp.GLOW.type(WorldPipelines.Blend.ADD, true);
        boolean trailing = effect.value() != OrbitSpheres.Effect.NONE;
        boolean fiery = effect.value() == OrbitSpheres.Effect.FIRE_TRAIL;
        int limit = trailLength.get();
        int count = OrbitSpheres.count(shown);
        int[] colors = {first.get(), second.get(), third.get()};
        // A trail left from before the effect was switched off, or from a sphere no longer shown, would come back as
        // stray dots where the sphere once was (ADR-0500).
        for (int i = trailing ? count : 0; i < trails.size(); i++) {
            trails.get(i).clear();
        }
        VertexConsumer balls = context.buffers().getBuffer(WorldPipelines.TRIANGLES);
        for (int i = 0; i < count; i++) {
            double[] where = spots[i];
            OrbitSpheres.place(shown, i, seconds, px, py, pz, bodyYaw, player.getBbHeight(), params, where);
            int color = OrbitSpheres.fade(colors[i % 3], (float) where[3]);
            if (trailing) {
                push(i, where[0], where[1], where[2], now, limit);
            }
            if (where[3] > 0.0025f) {
                ball(balls, pose, eye, where[0], where[1], where[2], size.get(), color);
            }
        }
        if (glowType == null) {
            return;
        }
        // Asked for after the balls: the balls' buffer is flushed on its own.
        VertexConsumer glow = context.buffers().getBuffer(glowType);
        for (int i = 0; i < count; i++) {
            double[] where = spots[i];
            int color = OrbitSpheres.fade(colors[i % 3], (float) where[3]);
            if (trailing) {
                trail(glow, pose, eye, i, color, fiery);
            }
            if (where[3] > 0.0025f) {
                int bloom = OrbitSpheres.fade(color, 0.62f);
                sprite(glow, pose, eye, where[0], where[1], where[2], size.get() * 6.0f, (bloom >>> 24) << 24 | (bloom & 0xFFFFFF));
            }
        }
    }

    private void push(int index, double x, double y, double z, long now, int limit) {
        ArrayDeque<double[]> trail = trails.get(index);
        if (now - lastTrailPoint[index] >= TRAIL_STEP_MILLIS || trail.isEmpty()) {
            lastTrailPoint[index] = now;
            trail.addFirst(new double[] {x, y, z});
        } else {
            double[] newest = trail.peekFirst();
            newest[0] = x;
            newest[1] = y;
            newest[2] = z;
        }
        while (trail.size() > limit) {
            trail.removeLast();
        }
    }

    private void trail(VertexConsumer out, Matrix4f pose, net.minecraft.world.phys.Vec3 eye, int index, int color, boolean fiery) {
        ArrayDeque<double[]> trail = trails.get(index);
        int n = trail.size();
        int k = 0;
        for (double[] point : trail) {
            OrbitSpheres.trailColor(color, k, n, trailPower.get(), fiery, trailColor);
            if (trailColor[3] > 0.002f) {
                float half = OrbitSpheres.trailSize(size.get(), k, n) * 0.5f;
                quad(out, pose, (float) (point[0] - eye.x), (float) (point[1] - eye.y), (float) (point[2] - eye.z), half,
                    (int) (trailColor[3] * 255.0f) << 24 | (int) (trailColor[0] * 255.0f) << 16 | (int) (trailColor[1] * 255.0f) << 8
                        | (int) (trailColor[2] * 255.0f));
            }
            k++;
        }
    }

    private void sprite(VertexConsumer out, Matrix4f pose, net.minecraft.world.phys.Vec3 eye, double x, double y, double z,
                        float diameter, int color) {
        quad(out, pose, (float) (x - eye.x), (float) (y - eye.y), (float) (z - eye.z), diameter * 0.5f, color);
    }

    /** A square turned to the camera, centred on the point (camera-relative), with the glow's uv. */
    private void quad(VertexConsumer out, Matrix4f pose, float x, float y, float z, float half, int color) {
        float rx = cameraRight.x * half;
        float ry = cameraRight.y * half;
        float rz = cameraRight.z * half;
        float ux = cameraUp.x * half;
        float uy = cameraUp.y * half;
        float uz = cameraUp.z * half;
        out.addVertex(pose, x - rx + ux, y - ry + uy, z - rz + uz).setUv(0.0f, 0.0f).setColor(color);
        out.addVertex(pose, x - rx - ux, y - ry - uy, z - rz - uz).setUv(0.0f, 1.0f).setColor(color);
        out.addVertex(pose, x + rx - ux, y + ry - uy, z + rz - uz).setUv(1.0f, 1.0f).setColor(color);
        out.addVertex(pose, x + rx + ux, y + ry + uy, z + rz + uz).setUv(1.0f, 0.0f).setColor(color);
    }

    /** A shaded ball: node colours depend on the angle to the camera; faces wind outward. */
    private void ball(VertexConsumer out, Matrix4f pose, net.minecraft.world.phys.Vec3 eye, double x, double y, double z,
                      float radius, int argb) {
        double viewX = eye.x - x;
        double viewY = eye.y - y;
        double viewZ = eye.z - z;
        double length = Math.sqrt(viewX * viewX + viewY * viewY + viewZ * viewZ);
        if (length > 1.0E-6) {
            viewX /= length;
            viewY /= length;
            viewZ /= length;
        } else {
            viewX = 0;
            viewY = 0;
            viewZ = 1;
        }
        for (int n = 0; n < nodeColor.length; n++) {
            nodeColor[n] = OrbitSpheres.shade(UNIT_X[n], UNIT_Y[n], UNIT_Z[n], viewX, viewY, viewZ, argb);
        }
        float cx = (float) (x - eye.x);
        float cy = (float) (y - eye.y);
        float cz = (float) (z - eye.z);
        for (int row = 0; row < STACKS; row++) {
            int upper = row * SLICES;
            int lower = (row + 1) * SLICES;
            for (int column = 0; column < SLICES; column++) {
                int next = (column + 1) % SLICES;
                int a = upper + column;
                int b = upper + next;
                int c = lower + column;
                int d = lower + next;
                triangle(out, pose, cx, cy, cz, radius, a, d, b);
                triangle(out, pose, cx, cy, cz, radius, a, c, d);
            }
        }
    }

    private void triangle(VertexConsumer out, Matrix4f pose, float cx, float cy, float cz, float radius, int a, int b, int c) {
        // The wanted winding is the one whose normal points away from the centre: the unit nodes are their own normals.
        float abx = UNIT_X[b] - UNIT_X[a];
        float aby = UNIT_Y[b] - UNIT_Y[a];
        float abz = UNIT_Z[b] - UNIT_Z[a];
        float acx = UNIT_X[c] - UNIT_X[a];
        float acy = UNIT_Y[c] - UNIT_Y[a];
        float acz = UNIT_Z[c] - UNIT_Z[a];
        float nx = aby * acz - abz * acy;
        float ny = abz * acx - abx * acz;
        float nz = abx * acy - aby * acx;
        float mx = UNIT_X[a] + UNIT_X[b] + UNIT_X[c];
        float my = UNIT_Y[a] + UNIT_Y[b] + UNIT_Y[c];
        float mz = UNIT_Z[a] + UNIT_Z[b] + UNIT_Z[c];
        if (nx * nx + ny * ny + nz * nz < 1e-12f) {
            return;
        }
        if (nx * mx + ny * my + nz * mz >= 0) {
            vertex(out, pose, cx, cy, cz, radius, a);
            vertex(out, pose, cx, cy, cz, radius, b);
            vertex(out, pose, cx, cy, cz, radius, c);
        } else {
            vertex(out, pose, cx, cy, cz, radius, a);
            vertex(out, pose, cx, cy, cz, radius, c);
            vertex(out, pose, cx, cy, cz, radius, b);
        }
    }

    private void vertex(VertexConsumer out, Matrix4f pose, float cx, float cy, float cz, float radius, int node) {
        out.addVertex(pose, cx + UNIT_X[node] * radius, cy + UNIT_Y[node] * radius, cz + UNIT_Z[node] * radius)
            .setColor(nodeColor[node]);
    }
}

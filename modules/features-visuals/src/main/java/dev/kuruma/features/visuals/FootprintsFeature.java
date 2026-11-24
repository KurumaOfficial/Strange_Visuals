package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.render.WorldTexture;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;

/**
 * Footprints the player leaves on the ground: each step of the chosen length walked on the ground
 * leaves a print, turned the way the player moved, that fades in over the first fifth of its life
 * and out over the last fifth. Prints are added onto the scene, depth tested.
 */
public final class FootprintsFeature extends Feature implements WorldRender.Listener {

    /** A step longer than this (a teleport, a fast ride) leaves no print. */
    static final double MAX_STEP = 3.0;
    private static final double LIFT = 0.05;
    private static final float HALF = 0.55f;
    private static final float SCALE = 1.1f;
    private static final double MIN_MOVE = 0.01;
    /** Enough for five seconds of a print every tick. */
    private static final int CAPACITY = 128;
    private static final WorldTexture PRINT = WorldTexture.classpath("/assets/kuruma/textures/footprints/print.png");

    private final FloatSetting lifetime = settings().steppedFloat("lifetime", 1.5f, 0.5f, 5.0f, 0.1f);
    private final FloatSetting stepDistance = settings().steppedFloat("stepdistance", 1.5f, 1.0f, 2.5f, 0.1f);
    private final BooleanSetting clientColor = settings().bool("clientcolor", false);
    private final ColorSetting color = settings().when(() -> !clientColor.get()).color("color", 0xFFFFFFFF);

    private final double[] printX = new double[CAPACITY];
    private final double[] printY = new double[CAPACITY];
    private final double[] printZ = new double[CAPACITY];
    private final float[] printYaw = new float[CAPACITY];
    private final long[] printTime = new long[CAPACITY];
    private final Quaternionf turn = new Quaternionf();
    private int first;
    private int count;
    private boolean hasLast;
    private double lastX;
    private double lastY;
    private double lastZ;
    private ClientLevel level;
    private WorldRender world;
    private ClientTheme theme;

    public FootprintsFeature() {
        super("footprints", FeatureCategory.VISUALS);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        theme = services.require(ClientTheme.class);
        world = services.require(WorldRender.class);
        world.addListener(this);
        clear();
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (world != null) {
            world.removeListener(this);
        }
        world = null;
        clear();
    }

    private void clear() {
        first = 0;
        count = 0;
        hasLast = false;
        level = null;
    }

    @Override
    public void onTick(ServiceRegistry services) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level == null) {
            clear();
            return;
        }
        if (minecraft.level != level) {
            clear();
            level = minecraft.level;
        }
        long now = System.currentTimeMillis();
        long life = lifetimeMillis();
        while (count > 0 && now - printTime[first] > life) {
            first = (first + 1) % CAPACITY;
            count--;
        }
        LocalPlayer player = minecraft.player;
        if (player == null) {
            hasLast = false;
            return;
        }
        Vec3 position = player.position();
        if (!hasLast) {
            remember(position);
            return;
        }
        double distance = Math.sqrt(position.distanceToSqr(lastX, lastY, lastZ));
        boolean step = player.onGround() && distance >= stepDistance.get() && distance <= MAX_STEP;
        if (step) {
            Vec3 motion = player.getDeltaMovement();
            add(position, yaw(motion.x, motion.z, position.x - lastX, position.z - lastZ), now);
        }
        if (step || !player.onGround()) {
            remember(position);
        }
    }

    private void remember(Vec3 position) {
        hasLast = true;
        lastX = position.x;
        lastY = position.y;
        lastZ = position.z;
    }

    private void add(Vec3 position, float yaw, long now) {
        int index;
        if (count == CAPACITY) {
            index = first;
            first = (first + 1) % CAPACITY;
        } else {
            index = (first + count) % CAPACITY;
            count++;
        }
        printX[index] = position.x;
        printY[index] = position.y;
        printZ[index] = position.z;
        printYaw[index] = yaw;
        printTime[index] = now;
    }

    private long lifetimeMillis() {
        return Math.max((long) (lifetime.get() * 1000.0f), 1L);
    }

    /** The way the player moved, in degrees: by its motion, or by where it went, or 0. */
    static float yaw(double motionX, double motionZ, double movedX, double movedZ) {
        if (Math.sqrt(motionX * motionX + motionZ * motionZ) > MIN_MOVE) {
            return (float) Math.toDegrees(Math.atan2(-motionX, motionZ));
        }
        if (Math.sqrt(movedX * movedX + movedZ * movedZ) > MIN_MOVE) {
            return (float) Math.toDegrees(Math.atan2(-movedX, movedZ));
        }
        return 0.0f;
    }

    /** A print's opacity at {@code progress} through its life: in over the first fifth, out over the last. */
    static float opacity(float progress) {
        if (progress < 0.2f) {
            return Mth.clamp(progress / 0.2f, 0.0f, 1.0f);
        }
        return progress > 0.8f ? Mth.clamp(1.0f - (progress - 0.8f) / 0.2f, 0.0f, 1.0f) : 1.0f;
    }

    @Override
    public void render(WorldRender.Context context) {
        if (count == 0 || Minecraft.getInstance().level != level) {
            return;
        }
        RenderType type = PRINT.glow();
        if (type == null) {
            return;
        }
        long now = System.currentTimeMillis();
        float life = Math.max((float) lifetimeMillis(), 1.0f);
        int argb = clientColor.get() ? theme.accent() : color.get();
        int rgb = argb & 0xFFFFFF;
        int colorAlpha = argb >>> 24;
        Vec3 camera = context.camera();
        PoseStack pose = context.pose();
        VertexConsumer consumer = context.buffers().getBuffer(type);
        for (int n = 0; n < count; n++) {
            int i = (first + n) % CAPACITY;
            float progress = Math.max((float) (now - printTime[i]) / life, 0.0f);
            float alpha = opacity(progress);
            if (alpha <= 0.0f) {
                continue;
            }
            int a = Mth.clamp((int) (colorAlpha * alpha), 0, 255);
            if (a <= 0) {
                continue;
            }
            int vertexColor = a << 24 | rgb;
            pose.pushPose();
            pose.translate(printX[i] - camera.x, printY[i] - camera.y + LIFT, printZ[i] - camera.z);
            pose.mulPose(turn.rotationY((float) Math.toRadians(-printYaw[i] + 180.0f)));
            pose.scale(SCALE, SCALE, SCALE);
            PoseStack.Pose last = pose.last();
            consumer.addVertex(last, -HALF, 0.0f, -HALF).setUv(0.0f, 0.0f).setColor(vertexColor);
            consumer.addVertex(last, HALF, 0.0f, -HALF).setUv(1.0f, 0.0f).setColor(vertexColor);
            consumer.addVertex(last, HALF, 0.0f, HALF).setUv(1.0f, 1.0f).setColor(vertexColor);
            consumer.addVertex(last, -HALF, 0.0f, HALF).setUv(0.0f, 1.0f).setColor(vertexColor);
            pose.popPose();
        }
    }
}

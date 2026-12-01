package dev.kuruma.features.visuals;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import dev.kuruma.api.client.ArmPose;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.KeyBindSetting;
import dev.kuruma.render.WorldPipelines;
import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.lwjgl.glfw.GLFW;

/**
 * Style 2's Animations ("Анимации"), an easter egg: while the key is held and the camera is
 * behind or in front of the player, the player's own arms play an animation for the camera.
 *
 * <ul>
 *   <li>XB: both arms raised, waving in turn, with a white X at the right hand and a B at the
 *       left, like a gamepad's buttons; a 3 s cycle at speed 1.
 *   <li>Low: both arms hang forward between the legs and swing together; a 0.7 s cycle at speed 1.
 *       (The reference names this mode with a crude word.)
 *   <li>Hi: the left arm goes up and waves, a keyframed clip of 4.2 s played once on each press (ADR-0279).
 * </ul>
 *
 * <p>Turning it on can switch to the view from behind, and turning it off switches back.
 */
public final class PlayerAnimationsFeature extends Feature implements ArmPose, WorldRender.Listener {

    /** The animation played. {@code HI} is last so that saved choices keep their meaning. */
    public enum Mode { XB, LOW, HI }

    // The player model's arm pivots and the living renderer's offset, in blocks.
    private static final float PIVOT_X_RIGHT = -5f / 16f;
    private static final float PIVOT_X_LEFT = 5f / 16f;
    private static final float PIVOT_Y = 2f / 16f;
    private static final float ARM_LENGTH = 12f / 16f;
    private static final float MODEL_Y_OFFSET = -1.501f;
    private static final float LETTER_DEPTH = 0.06f;
    private static final float LETTER_OUTWARD = 0.075f;
    private static final float LETTER_FORWARD = 0.018f;
    private static final float BASE_PITCH = -1.45f;
    private static final float BASE_YAW = 0.06f;
    private static final int FACE = 0xFFFFFFFF;
    private static final int SIDE = 0xFFBFC7C7;

    private final KeyBindSetting key = settings().keyBind("key", GLFW.GLFW_KEY_X);
    private final EnumSetting<Mode> mode = settings().enumValue("mode", Mode.class, Mode.XB);
    private final FloatSetting speed = settings().floating("speed", 0.7f, 0.2f, 2.0f);
    private final FloatSetting amplitude = settings().floating("amplitude", 0.30f, 0.05f, 0.6f);
    private final FloatSetting letterScale = settings().floating("letterscale", 1.0f, 0.5f, 2.0f);
    private final BooleanSetting autoThirdPerson = settings().bool("autothirdperson", true);

    /** The wave clip's name and file, and the blend in and out of the clip. */
    private static final String HI_FILE = "/assets/kuruma/animations/arm_wave.animation.json";
    private static final String HI_NAME = "say_hi";
    private static final float HI_BLEND = 0.15f;
    /** The speed at which the clip runs as authored. */
    private static final float HI_SPEED = 0.7f;

    private ArmClip hi;
    private long hiStart = Long.MIN_VALUE;
    private boolean hiHeld;
    private final float[] hiSample = new float[6];

    private Overrides overrides;
    private WorldRender world;
    private CameraType previous = CameraType.FIRST_PERSON;
    private boolean forced;

    public PlayerAnimationsFeature() {
        super("playeranimations", FeatureCategory.VISUALS);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        overrides.set(OverrideSlots.ARM_POSE, this);
        world = services.require(WorldRender.class);
        world.addListener(this);
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player != null && autoThirdPerson.get()) {
            previous = minecraft.options.getCameraType();
            if (previous == CameraType.FIRST_PERSON) {
                minecraft.options.setCameraType(CameraType.THIRD_PERSON_BACK);
                forced = true;
            }
        }
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (overrides != null) {
            overrides.clear(OverrideSlots.ARM_POSE);
        }
        if (world != null) {
            world.removeListener(this);
        }
        overrides = null;
        world = null;
        Minecraft minecraft = Minecraft.getInstance();
        if (forced && !minecraft.options.getCameraType().isFirstPerson()) {
            minecraft.options.setCameraType(previous);
        }
        forced = false;
    }

    private boolean held() {
        int code = key.get();
        if (code == KeyBindSetting.UNBOUND) {
            return false;
        }
        Minecraft minecraft = Minecraft.getInstance();
        long window = minecraft.getWindow().handle();
        return code <= GLFW.GLFW_MOUSE_BUTTON_LAST
            ? GLFW.glfwGetMouseButton(window, code) == GLFW.GLFW_PRESS
            : InputConstants.isKeyDown(minecraft.getWindow(), code);
    }

    private boolean playing(Mode wanted) {
        return held() && mode.value() == wanted;
    }

    @Override
    public void pose(HumanoidRenderState state, ModelPart rightArm, ModelPart leftArm) {
        Minecraft minecraft = Minecraft.getInstance();
        if (!(state instanceof AvatarRenderState avatar) || minecraft.player == null || avatar.id != minecraft.player.getId()
            || minecraft.options.getCameraType().isFirstPerson()) {
            return;
        }
        if (playing(Mode.XB)) {
            poseXb(rightArm, true);
            poseXb(leftArm, false);
        } else if (mode.value() == Mode.HI) {
            poseHi(leftArm, rightArm);
        } else if (playing(Mode.LOW)) {
            float t = phase(700f);
            float swing = (float) (Math.sin(t) * 0.26f);
            float roll = (float) (Math.sin(t) * 0.05f);
            rightArm.xRot = 1.34f + swing;
            rightArm.yRot = -0.12f;
            rightArm.zRot = 0.08f + roll;
            leftArm.xRot = 1.34f + swing;
            leftArm.yRot = 0.12f;
            leftArm.zRot = -0.08f - roll;
        }
    }

    /**
     * Plays the wave on the press of the key: the clip's rotation (degrees) and position (pixels) are added
     * to the arm the clip names, with the angles turned into the model's axes - x and y mirrored, z as it
     * is, because the left arm's outward is negative z in both - and the lift going up as a smaller y.
     */
    private void poseHi(ModelPart leftArm, ModelPart rightArm) {
        long now = System.currentTimeMillis();
        boolean held = held();
        if (held && !hiHeld) {
            hiStart = now;
        }
        hiHeld = held;
        if (hiStart == Long.MIN_VALUE) {
            return;
        }
        if (hi == null) {
            hi = ArmClip.load(HI_FILE, HI_NAME);
        }
        float seconds = (now - hiStart) / 1000f * speed.get() / HI_SPEED;
        float weight = hiWeight(seconds, hi.length());
        if (weight <= 0) {
            if (seconds > hi.length()) {
                hiStart = Long.MIN_VALUE;
            }
            return;
        }
        applyHi("left_arm", leftArm, seconds, weight);
        applyHi("right_arm", rightArm, seconds, weight);
    }

    private void applyHi(String bone, ModelPart arm, float seconds, float weight) {
        if (!hi.moves(bone)) {
            return;
        }
        hi.sample(bone, seconds, hiSample);
        arm.xRot += -(float) Math.toRadians(hiSample[0]) * weight;
        arm.yRot += -(float) Math.toRadians(hiSample[1]) * weight;
        arm.zRot += (float) Math.toRadians(hiSample[2]) * weight;
        arm.x += hiSample[3] * weight;
        arm.y += -hiSample[4] * weight;
        arm.z += -hiSample[5] * weight;
    }

    /** How much of the clip shows at {@code seconds}: it eases in over the first 0.15 s and out over the last. */
    static float hiWeight(float seconds, float length) {
        if (seconds < 0 || seconds >= length + HI_BLEND) {
            return 0;
        }
        float in = Math.min(1, seconds / HI_BLEND);
        float out = seconds <= length ? 1 : 1 - (seconds - length) / HI_BLEND;
        float share = Math.min(in, out);
        return share * share * (3 - 2 * share);
    }

    private void poseXb(ModelPart arm, boolean right) {
        float wave = wave(right);
        arm.xRot = BASE_PITCH + wave * 0.95f;
        arm.yRot = right ? -BASE_YAW : BASE_YAW;
        arm.zRot = (right ? -1f : 1f) * wave * 0.16f;
        arm.y += -(wave * 0.9f) * 2.4f;
    }

    /** The reference's cycle position, 0..2π, from the wall clock. */
    private float phase(float baseMillis) {
        float cycle = baseMillis / speed.get();
        return (System.currentTimeMillis() % (long) cycle) / cycle * 2f * (float) Math.PI;
    }

    private float wave(boolean right) {
        float time = phase(3000f);
        return (float) Math.sin(right ? time : time + (float) Math.PI) * amplitude.get();
    }

    @Override
    public void render(WorldRender.Context context) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        if (player == null || minecraft.level == null || !held() || minecraft.options.getCameraType().isFirstPerson()
            || mode.value() != Mode.XB) {
            return;
        }
        Vec3 position = player.getPosition(context.partialTick());
        float s = 0.055f * letterScale.get();
        VertexConsumer buffer = context.buffers().getBuffer(WorldPipelines.GLOW_QUADS_DEPTH);
        letter(context, buffer, position, player.yBodyRot, s, true);
        letter(context, buffer, position, player.yBodyRot, s, false);
    }

    /** A letter at the hand, turned to the camera so it stays readable. */
    private void letter(WorldRender.Context context, VertexConsumer buffer, Vec3 position, float bodyYaw, float s, boolean right) {
        Vec3 wrist = wrist(position, bodyYaw, right);
        Vec3 view = context.camera();
        PoseStack pose = context.pose();
        pose.pushPose();
        pose.translate(wrist.x - view.x, wrist.y - view.y, wrist.z - view.z);
        pose.mulPose(Minecraft.getInstance().gameRenderer.getMainCamera().rotation());
        pose.scale(-s, -s, s);
        Matrix4f m = pose.last().pose();
        if (right) {
            float t = 0.15f;
            extruded(buffer, m, -1f, -1f + t, -1f + t, -1f, 1f, 1f - t, 1f - t, 1f);
            extruded(buffer, m, -1f, 1f - t, -1f + t, 1f, 1f, -1f + t, 1f - t, -1f);
        } else {
            rect(buffer, m, -0.82f, -1.0f, -0.58f, 1.0f);
            rect(buffer, m, -0.82f, 0.76f, 0.34f, 1.0f);
            rect(buffer, m, -0.82f, -0.12f, 0.28f, 0.12f);
            rect(buffer, m, -0.82f, -1.0f, 0.34f, -0.76f);
            rect(buffer, m, 0.18f, 0.12f, 0.42f, 0.76f);
            rect(buffer, m, 0.18f, -0.76f, 0.42f, -0.12f);
            rect(buffer, m, 0.30f, 0.44f, 0.54f, 0.76f);
            rect(buffer, m, 0.30f, -0.76f, 0.54f, -0.44f);
        }
        pose.popPose();
    }

    /**
     * Where the hand is, by the same arm angles as the pose but without its lift, through the
     * player model's transforms as the living renderer applies them.
     */
    private Vec3 wrist(Vec3 position, float bodyYaw, boolean right) {
        float wave = playing(Mode.XB) ? wave(right) : 0;
        float pitch = playing(Mode.XB) ? BASE_PITCH + wave * 0.95f : BASE_PITCH;
        float yaw = right ? -BASE_YAW : BASE_YAW;
        float roll = playing(Mode.XB) ? (right ? -1f : 1f) * wave * 0.16f : 0f;
        PoseStack arm = new PoseStack();
        arm.translate(position.x, position.y, position.z);
        arm.mulPose(Axis.YP.rotationDegrees(180.0f - bodyYaw));
        arm.scale(-1f, -1f, 1f);
        arm.translate(0f, MODEL_Y_OFFSET, 0f);
        arm.translate(right ? PIVOT_X_RIGHT : PIVOT_X_LEFT, PIVOT_Y, 0f);
        arm.mulPose(Axis.ZP.rotation(roll));
        arm.mulPose(Axis.YP.rotation(yaw));
        arm.mulPose(Axis.XP.rotation(pitch));
        arm.translate(0f, ARM_LENGTH, 0f);
        arm.translate(right ? -LETTER_OUTWARD : LETTER_OUTWARD, 0f, LETTER_FORWARD);
        Vector3f at = arm.last().pose().transformPosition(new Vector3f());
        return new Vec3(at.x, at.y, at.z);
    }

    private static void rect(VertexConsumer b, Matrix4f m, float x1, float y1, float x2, float y2) {
        extruded(b, m, x1, y1, x2, y1, x2, y2, x1, y2);
    }

    /** A flat quad given depth: front, back and four sides. */
    private static void extruded(VertexConsumer b, Matrix4f m, float ax, float ay, float bx, float by, float cx, float cy,
                                 float dx, float dy) {
        float d = LETTER_DEPTH;
        quad(b, m, ax, ay, bx, by, cx, cy, dx, dy, d);
        quad(b, m, dx, dy, cx, cy, bx, by, ax, ay, -d);
        side(b, m, ax, ay, bx, by, d);
        side(b, m, bx, by, cx, cy, d);
        side(b, m, cx, cy, dx, dy, d);
        side(b, m, dx, dy, ax, ay, d);
    }

    private static void quad(VertexConsumer b, Matrix4f m, float ax, float ay, float bx, float by, float cx, float cy,
                             float dx, float dy, float z) {
        vertex(b, m, ax, ay, z, FACE);
        vertex(b, m, bx, by, z, FACE);
        vertex(b, m, cx, cy, z, FACE);
        vertex(b, m, dx, dy, z, FACE);
    }

    private static void side(VertexConsumer b, Matrix4f m, float x1, float y1, float x2, float y2, float d) {
        vertex(b, m, x1, y1, -d, SIDE);
        vertex(b, m, x2, y2, -d, SIDE);
        vertex(b, m, x2, y2, d, SIDE);
        vertex(b, m, x1, y1, d, SIDE);
    }

    private static void vertex(VertexConsumer b, Matrix4f m, float x, float y, float z, int c) {
        b.addVertex(m, x, y, z).setColor(c >> 16 & 0xFF, c >> 8 & 0xFF, c & 0xFF, c >>> 24);
    }
}

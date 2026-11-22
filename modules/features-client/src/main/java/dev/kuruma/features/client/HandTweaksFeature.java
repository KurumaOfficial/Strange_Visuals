package dev.kuruma.features.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import dev.kuruma.api.client.Attacks;
import dev.kuruma.api.client.HandTransform;
import dev.kuruma.api.client.KeyPresses;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.KeyBindSetting;
import dev.kuruma.api.setting.Settings;
import java.util.function.IntPredicate;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;

/**
 * The reference's HandTweaks: where each first-person hand sits, how it is turned and how big its
 * item is, and six swings in place of vanilla's (or one built from the settings), with a longer or
 * shorter swing.
 */
public final class HandTweaksFeature extends Feature implements HandTransform, Attacks.Listener {

    /** First-person swing choices from the original client, Strange and System. */
    public enum SwingType {
        VANILLA, SWIPE, DOWN, SMOOTH, POWER, FEAST, CUSTOM,
        STRANGE_SMOOTH, STRANGE_SWIPE, SWIPE_BACK, SWIPE_D, STRANGE_DOWN, SPIN,
        SYSTEM_SMOOTH, SYSTEM_PUNCH, SYSTEM_SLIDE, SYSTEM_SWAG, SYSTEM_SELF_BACK;

        boolean strange() {
            return ordinal() >= STRANGE_SMOOTH.ordinal() && !system();
        }

        boolean system() {
            return ordinal() >= SYSTEM_SMOOTH.ordinal();
        }
    }

    private final GroupSetting swingGroup = settings().group("swing");
    private final BooleanSetting enableSwing = settings().in(swingGroup).bool("enableswing", false);
    private final EnumSetting<SwingType> swingType = settings().in(swingGroup).when(enableSwing::get)
        .enumValue("swingtype", SwingType.class, SwingType.VANILLA);
    private final FloatSetting swingSpeed = settings().in(swingGroup)
        .when(() -> enableSwing.get() && !swingType.value().strange() && !swingType.value().system()).floating("swingspeed", 1, 0.5f, 2);
    private final FloatSetting strangeSpeed = settings().in(swingGroup)
        .when(() -> enableSwing.get() && swingType.value().strange()).floating("strangespeed", 1, 0.5f, 2);
    private final FloatSetting strangeSize = settings().in(swingGroup)
        .when(() -> enableSwing.get() && swingType.value().strange() && swingType.value() != SwingType.SPIN)
        .floating("strangesize", 1, 0.1f, 3);
    private final FloatSetting systemStrength = settings().in(swingGroup).when(this::systemSwing)
        .floating("systemstrength", 1, 0, 15, 1);
    private final FloatSetting systemSmoothing = settings().in(swingGroup).when(this::systemSwing)
        .floating("systemsmoothing", 2, 1, 2.5f, 1);
    private final BooleanSetting systemMainOnly = settings().in(swingGroup).when(this::systemSwing)
        .bool("systemmainonly", true);
    private final SystemHandSwing systemMotion = new SystemHandSwing();
    private final GroupSetting translateGroup = settings().when(this::custom).group("customtranslate");
    private final FloatSetting translateX = settings().in(translateGroup).floating("customtranslatex", 0.56f, -2, 2);
    private final FloatSetting translateY = settings().in(translateGroup).floating("customtranslatey", -0.32f, -2, 2);
    private final FloatSetting translateZ = settings().in(translateGroup).floating("customtranslatez", -0.72f, -2, 2);
    private final GroupSetting rotateGroup = settings().when(this::custom).group("customrotate");
    private final FloatSetting rotateX = settings().in(rotateGroup).floating("customrotatex", 0, -180, 180);
    private final FloatSetting rotateY = settings().in(rotateGroup).floating("customrotatey", 0, -180, 180);
    private final FloatSetting rotateZ = settings().in(rotateGroup).floating("customrotatez", 0, -180, 180);
    private final GroupSetting swingRotateGroup = settings().when(this::custom).group("customswingrotat");
    private final FloatSetting swingRotateX = settings().in(swingRotateGroup).floating("customswingrotatex", -60, -180, 180);
    private final FloatSetting swingRotateY = settings().in(swingRotateGroup).floating("customswingrotatey", 0, -180, 180);
    private final FloatSetting swingRotateZ = settings().in(swingRotateGroup).floating("customswingrotatez", 0, -180, 180);
    private final BooleanSetting systemViewModel = settings().bool("systemviewmodel", false);
    private final GroupSetting viewModelSettings = settings().when(systemViewModel::get).group("systemmodel");
    private final BooleanSetting reflectViewModel = settings().in(viewModelSettings).when(systemViewModel::get)
        .bool("systemmirror", true);
    private final HandModel rightModel = HandModel.create(settings().in(viewModelSettings).when(systemViewModel::get), "systemright");
    private final HandModel leftModel = HandModel.create(
        settings().in(viewModelSettings).when(() -> systemViewModel.get() && !reflectViewModel.get()), "systemleft");
    private final GroupSetting mainPosition = settings().when(() -> !systemViewModel.get()).group("mainposition");
    private final FloatSetting mainX = settings().in(mainPosition).floating("mainhandx", 0, -1, 1);
    private final FloatSetting mainY = settings().in(mainPosition).floating("mainhandy", 0, -1, 1);
    private final FloatSetting mainZ = settings().in(mainPosition).floating("mainhandz", 0, -2.5f, 2.5f);
    private final GroupSetting mainRotation = settings().when(() -> !systemViewModel.get()).group("mainrotation");
    private final FloatSetting mainPitch = settings().in(mainRotation).floating("mainhandpitch", 0, -180, 180);
    private final FloatSetting mainYaw = settings().in(mainRotation).floating("mainhandyaw", 0, -180, 180);
    private final FloatSetting mainRoll = settings().in(mainRotation).floating("mainhandroll", 0, -180, 180);
    private final FloatSetting mainScale = settings().when(() -> !systemViewModel.get()).floating("mainhandscale", 1, 0.1f, 2);
    private final GroupSetting offPosition = settings().when(() -> !systemViewModel.get()).group("offposition");
    private final FloatSetting offX = settings().in(offPosition).floating("offhandx", 0, -1, 1);
    private final FloatSetting offY = settings().in(offPosition).floating("offhandy", 0, -1, 1);
    private final FloatSetting offZ = settings().in(offPosition).floating("offhandz", 0, -2.5f, 2.5f);
    private final GroupSetting offRotation = settings().when(() -> !systemViewModel.get()).group("offrotation");
    private final FloatSetting offPitch = settings().in(offRotation).floating("offhandpitch", 0, -180, 180);
    private final FloatSetting offYaw = settings().in(offRotation).floating("offhandyaw", 0, -180, 180);
    private final FloatSetting offRoll = settings().in(offRotation).floating("offhandroll", 0, -180, 180);
    private final FloatSetting offScale = settings().when(() -> !systemViewModel.get()).floating("offhandscale", 1, 0.1f, 2);
    private final GroupSetting swapGroup = settings().group("swap");
    private final KeyBindSetting swapKey = settings().in(swapGroup).keyBind("swaphandkey", KeyBindSetting.UNBOUND);
    private final BooleanSetting swapAfterAttack = settings().in(swapGroup).bool("swapafterattack", false);
    private final IntPredicate swapOnPress = this::keyPressed;
    private boolean mirroredArm;
    private int lastManualSwapTick;
    private Overrides overrides;
    private KeyPresses keys;
    private Attacks attacks;

    public HandTweaksFeature() {
        super("handtweaks", FeatureCategory.OTHER);
        enableSwing.addListener(ignored -> systemMotion.reset());
        swingType.addListener(ignored -> systemMotion.reset());
        systemMainOnly.addListener(ignored -> systemMotion.reset());
        settings().in(viewModelSettings).when(systemViewModel::get).action("systemmodelreset", () -> {
            rightModel.reset();
            leftModel.reset();
        });
    }

    private boolean systemSwing() {
        return enableSwing.get() && swingType.value().system();
    }

    private boolean custom() {
        return enableSwing.get() && swingType.value() == SwingType.CUSTOM;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        keys = services.require(KeyPresses.class);
        attacks = services.require(Attacks.class);
        lastManualSwapTick = -1;
        keys.addListener(swapOnPress);
        attacks.addListener(this);
        overrides.set(OverrideSlots.HAND_TRANSFORM, this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (overrides != null) {
            overrides.clear(OverrideSlots.HAND_TRANSFORM);
        }
        if (keys != null) {
            keys.removeListener(swapOnPress);
        }
        if (attacks != null) {
            attacks.removeListener(this);
        }
        mirroredArm = false;
        systemMotion.reset();
        overrides = null;
        keys = null;
        attacks = null;
    }

    private boolean keyPressed(int code) {
        if (swapKey.isBound() && code == swapKey.get()) {
            Minecraft minecraft = Minecraft.getInstance();
            if (firstPerson(minecraft)) {
                toggleRenderedArm();
                lastManualSwapTick = minecraft.gui.getGuiTicks();
            }
        }
        return false;
    }

    @Override
    public void afterAttack(Entity target) {
        if (swapAfterAttack.get()) {
            Minecraft minecraft = Minecraft.getInstance();
            if (firstPerson(minecraft) && lastManualSwapTick != minecraft.gui.getGuiTicks()) {
                toggleRenderedArm();
            }
        }
    }

    private record HandModel(FloatSetting x, FloatSetting y, FloatSetting z, FloatSetting size, FloatSetting pitch,
                             FloatSetting yaw, FloatSetting roll) {

        static HandModel create(Settings settings, String side) {
            return new HandModel(
                settings.floating(side + "x", 0f, -2f, 2f, 2),
                settings.floating(side + "y", 0f, -2f, 2f, 2),
                settings.floating(side + "z", 0f, -2f, 2f, 2),
                settings.floating(side + "size", 1f, 0.1f, 3f, 2),
                settings.floating(side + "pitch", 0f, -180f, 180f, 1),
                settings.floating(side + "yaw", 0f, -180f, 180f, 1),
                settings.floating(side + "roll", 0f, -180f, 180f, 1));
        }

        void apply(PoseStack pose, boolean reflected) {
            float flip = reflected ? -1f : 1f;
            pose.translate(x.get() * flip, y.get(), z.get());
            turn(pose, Axis.XP, pitch.get());
            turn(pose, Axis.YP, yaw.get() * flip);
            turn(pose, Axis.ZP, roll.get() * flip);
            float scale = size.get();
            if (scale != 1f) {
                pose.scale(scale, scale, scale);
            }
        }

        void reset() {
            x.reset();
            y.reset();
            z.reset();
            size.reset();
            pitch.reset();
            yaw.reset();
            roll.reset();
        }
    }

    private static boolean firstPerson(Minecraft minecraft) {
        return minecraft.player != null && minecraft.options.getCameraType().isFirstPerson();
    }

    void toggleRenderedArm() {
        mirroredArm = !mirroredArm;
    }

    @Override
    public HumanoidArm renderedMainArm(HumanoidArm original) {
        return mirroredArm ? original.getOpposite() : original;
    }

    private static void turn(PoseStack pose, Axis axis, float degrees) {
        if (degrees != 0) {
            pose.mulPose(axis.rotationDegrees(degrees));
        }
    }

    @Override
    public void offset(PoseStack pose, InteractionHand hand, ItemStack stack) {
        boolean main = hand == InteractionHand.MAIN_HAND;
        if (main && stack.getItem() instanceof CrossbowItem) {
            return;
        }
        pose.translate(main ? mainX.get() : offX.get(), main ? mainY.get() : offY.get(), main ? mainZ.get() : offZ.get());
        turn(pose, Axis.XP, main ? mainPitch.get() : offPitch.get());
        turn(pose, Axis.YP, main ? mainYaw.get() : offYaw.get());
        turn(pose, Axis.ZP, main ? mainRoll.get() : offRoll.get());
    }

    @Override
    public void offset(PoseStack pose, InteractionHand hand, ItemStack stack, HumanoidArm renderedArm) {
        if (!systemViewModel.get()) {
            offset(pose, hand, stack);
            return;
        }
        boolean reflected = renderedArm == HumanoidArm.LEFT && reflectViewModel.get();
        HandModel model = renderedArm == HumanoidArm.RIGHT || reflected ? rightModel : leftModel;
        model.apply(pose, reflected);
    }

    @Override
    public float scale(InteractionHand hand) {
        if (systemViewModel.get()) {
            return 1f;
        }
        return hand == InteractionHand.MAIN_HAND ? mainScale.get() : offScale.get();
    }

    @Override
    public float swingDuration() {
        return enableSwing.get() && !swingType.value().strange() && !swingType.value().system() ? swingSpeed.get() : 1;
    }

    @Override
    public boolean swing(PoseStack pose, InteractionHand hand, float progress, int side, HumanoidArm arm) {
        if (!enableSwing.get() || swingType.value() == SwingType.VANILLA) {
            return false;
        }
        if (swingType.value().system()) {
            if (systemMainOnly.get() && hand != InteractionHand.MAIN_HAND) {
                return false;
            }
            systemMotion.render(pose, swingType.value(), hand, side, progress, systemStrength.get(),
                systemSmoothing.get(), System.nanoTime());
            return true;
        }
        if (swingType.value().strange()) {
            strangeSwing(pose, progress, side);
            return true;
        }
        if (hand != InteractionHand.MAIN_HAND) {
            return false;
        }
        float i = side;
        float sin1 = Mth.sin(progress * progress * (float) Math.PI);
        float sin2 = Mth.sin(Mth.sqrt(progress) * (float) Math.PI);
        float smooth = (float) (Math.sin(progress * Math.PI) * 0.5f);
        switch (swingType.value()) {
            case SWIPE -> {
                pose.translate(0.56f * i, -0.32f, -0.72f);
                pose.mulPose(Axis.YP.rotationDegrees(60 * i));
                pose.mulPose(Axis.ZP.rotationDegrees(-60 * i));
                pose.mulPose(Axis.YP.rotationDegrees(sin2 * sin1 * -5));
                pose.mulPose(Axis.XP.rotationDegrees(sin2 * sin1 * -120));
                pose.mulPose(Axis.XP.rotationDegrees(-60));
            }
            case DOWN -> {
                pose.translate(i * 0.56f, -0.32f, -0.72f);
                pose.mulPose(Axis.YP.rotationDegrees(76 * i));
                pose.mulPose(Axis.YP.rotationDegrees(sin2 * -5));
                pose.mulPose(Axis.XN.rotationDegrees(sin2 * -100));
                pose.mulPose(Axis.XP.rotationDegrees(sin2 * -155));
                pose.mulPose(Axis.XP.rotationDegrees(-100));
            }
            case SMOOTH -> {
                pose.translate(i * 0.56f, -0.42f, -0.72f);
                pose.mulPose(Axis.YP.rotationDegrees(i * (45.0f + sin1 * -20.0f)));
                pose.mulPose(Axis.ZP.rotationDegrees(i * sin2 * -20.0f));
                pose.mulPose(Axis.XP.rotationDegrees(sin2 * -80.0f));
                pose.mulPose(Axis.YP.rotationDegrees(i * -45.0f));
                pose.translate(0, -0.1, 0);
            }
            case POWER -> {
                pose.translate(i * 0.56f, -0.32f, -0.72f);
                pose.translate(-smooth * smooth * sin1 * i, 0, 0);
                pose.mulPose(Axis.YP.rotationDegrees(61 * i));
                pose.mulPose(Axis.ZP.rotationDegrees(sin2));
                pose.mulPose(Axis.YP.rotationDegrees(sin2 * sin1 * -5));
                pose.mulPose(Axis.XP.rotationDegrees(sin2 * sin1 * -30));
                pose.mulPose(Axis.XP.rotationDegrees(-60));
                pose.mulPose(Axis.XP.rotationDegrees(smooth * -60));
            }
            case FEAST -> {
                pose.translate(i * 0.56f, -0.32f, -0.72f);
                pose.mulPose(Axis.YP.rotationDegrees(30 * i));
                pose.mulPose(Axis.YP.rotationDegrees(sin2 * 75 * i));
                pose.mulPose(Axis.XP.rotationDegrees(sin2 * -45));
                pose.mulPose(Axis.YP.rotationDegrees(30 * i));
                pose.mulPose(Axis.XP.rotationDegrees(-80));
                pose.mulPose(Axis.YP.rotationDegrees(35 * i));
            }
            case CUSTOM -> {
                pose.translate(i * translateX.get(), translateY.get(), translateZ.get());
                turn(pose, Axis.XP, rotateX.get());
                turn(pose, Axis.YP, rotateY.get() * i);
                turn(pose, Axis.ZP, rotateZ.get() * i);
                turn(pose, Axis.XP, sin2 * swingRotateX.get());
                turn(pose, Axis.YP, sin2 * swingRotateY.get() * i);
                turn(pose, Axis.ZP, sin2 * swingRotateZ.get() * i);
            }
            default -> {
                return false;
            }
        }
        return true;
    }

    /**
     * Strange Visuals' swings, for either hand: the speed reshapes the progress (a power of it), the
     * size scales the movement; the equip raise is left out, as the reference's.
     */
    private void strangeSwing(PoseStack pose, float raw, int side) {
        float speed = strangeSpeed.get();
        float progress = raw <= 0.0f || raw >= 1.0f || Math.abs(speed - 1.0f) < 0.01f ? raw
            : (float) Math.pow(raw, 1.0 / speed);
        float i = side;
        float sz = strangeSize.get();
        float sin1 = (float) Math.sin(progress * Math.PI);
        float sinSqrt = Mth.sin(Mth.sqrt(progress) * (float) Math.PI);
        switch (swingType.value()) {
            case STRANGE_SWIPE, SWIPE_BACK -> {
                pose.translate(i * 0.67f, -0.32f, -1f);
                pose.mulPose(Axis.YP.rotationDegrees(90 * i));
                pose.mulPose(Axis.ZP.rotationDegrees(-60 * i));
                pose.mulPose(Axis.XP.rotationDegrees(sin1 * (swingType.value() == SwingType.SWIPE_BACK ? sz : -sz) * 30));
                pose.mulPose(Axis.XP.rotationDegrees(-90));
            }
            case SWIPE_D -> {
                pose.translate(i * 0.67f, -0.32f, -1f);
                pose.translate(sinSqrt * -sz * 0.1f, 0, sinSqrt * -sz * 0.1f);
                pose.mulPose(Axis.YP.rotationDegrees(25 * i));
                pose.mulPose(Axis.XP.rotationDegrees(sinSqrt * -sz * 15));
                pose.mulPose(Axis.YP.rotationDegrees(30.0f * i));
                pose.mulPose(Axis.XP.rotationDegrees(-90.0f));
                pose.mulPose(Axis.YP.rotationDegrees(50.0f * i));
            }
            case STRANGE_DOWN -> {
                pose.translate(i * 0.67f, -0.32f, -1f);
                pose.mulPose(Axis.YP.rotationDegrees(80 * i));
                pose.mulPose(Axis.ZP.rotationDegrees(-30 * i));
                pose.mulPose(Axis.XP.rotationDegrees(sin1 * -sz * 30));
                pose.mulPose(Axis.XP.rotationDegrees(-100));
            }
            case SPIN -> {
                pose.translate(i * 0.56f, -0.42f, -0.72f);
                pose.mulPose(Axis.XP.rotationDegrees(progress * 360.0f));
                pose.translate(0, -0.1, 0);
            }
            default -> {
                pose.translate(i * 0.56f, -0.42f, -0.72f);
                pose.mulPose(Axis.YP.rotationDegrees(i * (45.0f + sin1 * -sz * 10)));
                pose.mulPose(Axis.ZP.rotationDegrees(i * sin1 * -sz * 7));
                pose.mulPose(Axis.XP.rotationDegrees(sin1 * -sz * 30));
                pose.mulPose(Axis.YP.rotationDegrees(i * -45.0f));
                pose.translate(0, -0.1, 0);
            }
        }
    }
}

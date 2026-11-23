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
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.PotionItem;

/**
 * The reference's HandTweaks: where each first-person hand sits, how it is turned and how big its
 * item is, and six swings in place of vanilla's (or one built from the settings), with a longer or
 * shorter swing.
 */
public final class HandTweaksFeature extends Feature implements HandTransform, Attacks.Listener {
    enum ViewModelMode { DEFAULT, LINKEN, PUNCHY }

    /** First-person swing choices. */
    public enum SwingType {
        VANILLA, SWIPE, DOWN, SMOOTH, POWER, FEAST, CUSTOM,
        STRANGE_SMOOTH, STRANGE_SWIPE, SWIPE_BACK, SWIPE_D, STRANGE_DOWN, SPIN,
        SYSTEM_SMOOTH, SYSTEM_PUNCH, SYSTEM_SLIDE, SYSTEM_SWAG, SYSTEM_SELF_BACK,
        LINKEN_CLASSIC, LINKEN_RIPOSTE, LINKEN_LUNGE, LINKEN_CLEAVE, LINKEN_WHIRL, LINKEN_CASCADE, LINKEN_ORBIT;

        boolean strange() {
            return ordinal() >= STRANGE_SMOOTH.ordinal() && ordinal() < SYSTEM_SMOOTH.ordinal();
        }

        boolean system() {
            return ordinal() >= SYSTEM_SMOOTH.ordinal() && ordinal() < LINKEN_CLASSIC.ordinal();
        }

        boolean linken() {
            return ordinal() >= LINKEN_CLASSIC.ordinal();
        }

        boolean usesSwingSpeed() {
            return ordinal() < STRANGE_SMOOTH.ordinal();
        }
    }

    private final GroupSetting swingGroup = settings().group("swing");
    private final BooleanSetting enableSwing = settings().in(swingGroup).bool("enableswing", false);
    private final EnumSetting<SwingType> swingType = settings().in(swingGroup).when(enableSwing::get)
        .enumValue("swingtype", SwingType.class, SwingType.VANILLA);
    private final FloatSetting swingSpeed = settings().in(swingGroup)
        .when(() -> enableSwing.get() && swingType.value().usesSwingSpeed()).floating("swingspeed", 1, 0.5f, 2);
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
    private final FloatSetting linkenPower = settings().in(swingGroup)
        .when(() -> enableSwing.get() && swingType.value().linken())
        .steppedFloat("linkenpower", 5f, 1f, 10f, 0.05f);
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
    private final EnumSetting<ViewModelMode> viewModelMode = settings()
        .enumValue("viewmodelmode", ViewModelMode.class, ViewModelMode.DEFAULT);
    private final BooleanSetting punchyLanding = settings().when(this::punchyViewModel).bool("punchylanding", false);
    private final BooleanSetting systemViewModel = settings().when(this::defaultViewModel).bool("systemviewmodel", false);
    private final GroupSetting viewModelSettings = settings().when(this::systemModel).group("systemmodel");
    private final BooleanSetting reflectViewModel = settings().in(viewModelSettings).when(this::systemModel)
        .bool("systemmirror", true);
    private final Settings layoutPose = settings().when(() -> false);
    private final HandModel rightModel = HandModel.create(layoutPose.in(viewModelSettings), "systemright");
    private final HandModel leftModel = HandModel.create(
        layoutPose.in(viewModelSettings), "systemleft");
    private final GroupSetting linkenMainGroup = layoutPose.group("linkenmainmodel");
    private final GroupSetting linkenOffGroup = layoutPose.group("linkenoffmodel");
    private final LinkenItemPose linkenMain = LinkenItemPose.create(
        layoutPose.in(linkenMainGroup), "linkenmain");
    private final LinkenItemPose linkenOff = LinkenItemPose.create(
        layoutPose.in(linkenOffGroup), "linkenoff");
    private final GroupSetting mainPosition = layoutPose.group("mainposition");
    private final FloatSetting mainX = layoutPose.in(mainPosition).floating("mainhandx", 0, -1, 1);
    private final FloatSetting mainY = layoutPose.in(mainPosition).floating("mainhandy", 0, -1, 1);
    private final FloatSetting mainZ = layoutPose.in(mainPosition).floating("mainhandz", 0, -2.5f, 2.5f);
    private final GroupSetting mainRotation = layoutPose.group("mainrotation");
    private final FloatSetting mainPitch = layoutPose.in(mainRotation).floating("mainhandpitch", 0, -180, 180);
    private final FloatSetting mainYaw = layoutPose.in(mainRotation).floating("mainhandyaw", 0, -180, 180);
    private final FloatSetting mainRoll = layoutPose.in(mainRotation).floating("mainhandroll", 0, -180, 180);
    private final FloatSetting mainScale = layoutPose.floating("mainhandscale", 1, 0.1f, 2);
    private final GroupSetting offPosition = layoutPose.group("offposition");
    private final FloatSetting offX = layoutPose.in(offPosition).floating("offhandx", 0, -1, 1);
    private final FloatSetting offY = layoutPose.in(offPosition).floating("offhandy", 0, -1, 1);
    private final FloatSetting offZ = layoutPose.in(offPosition).floating("offhandz", 0, -2.5f, 2.5f);
    private final GroupSetting offRotation = layoutPose.group("offrotation");
    private final FloatSetting offPitch = layoutPose.in(offRotation).floating("offhandpitch", 0, -180, 180);
    private final FloatSetting offYaw = layoutPose.in(offRotation).floating("offhandyaw", 0, -180, 180);
    private final FloatSetting offRoll = layoutPose.in(offRotation).floating("offhandroll", 0, -180, 180);
    private final FloatSetting offScale = layoutPose.floating("offhandscale", 1, 0.1f, 2);
    private final HandModel punchyMain = HandModel.create(layoutPose, "punchymain");
    private final HandModel punchyOff = HandModel.create(layoutPose, "punchyoff");
    private final EditablePose mainEditor = edit(mainX, mainY, mainZ, mainScale, mainPitch, mainYaw, mainRoll, false);
    private final EditablePose offEditor = edit(offX, offY, offZ, offScale, offPitch, offYaw, offRoll, false);
    private final EditablePose rightEditor = rightModel.editor(false);
    private final EditablePose reflectedEditor = rightModel.editor(true);
    private final EditablePose leftEditor = leftModel.editor(false);
    private final EditablePose punchyMainEditor = punchyMain.editor(false);
    private final EditablePose punchyOffEditor = punchyOff.editor(false);
    private final EditablePose linkenMainRight = linkenMain.editor(-1);
    private final EditablePose linkenMainLeft = linkenMain.editor(1);
    private final EditablePose linkenOffRight = linkenOff.editor(-1);
    private final EditablePose linkenOffLeft = linkenOff.editor(1);
    private final GroupSetting swapGroup = settings().group("swap");
    private final KeyBindSetting swapKey = settings().in(swapGroup).keyBind("swaphandkey", KeyBindSetting.UNBOUND);
    private final BooleanSetting swapAfterAttack = settings().in(swapGroup).bool("swapafterattack", false);
    private final IntPredicate swapOnPress = this::keyPressed;
    private final PunchyMovement punchyMovement = new PunchyMovement();
    private final HandLandingMotion landingMotion = new HandLandingMotion();
    private LocalPlayer movementPlayer;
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
        viewModelMode.addListener(ignored -> resetMovement());
        punchyLanding.addListener(ignored -> landingMotion.reset());
        settings().in(viewModelSettings).when(this::systemModel).action("systemmodelreset", () -> {
            rightModel.reset();
            leftModel.reset();
        });
    }

    private boolean systemSwing() {
        return enableSwing.get() && swingType.value().system();
    }

    private boolean linkenViewModel() {
        return viewModelMode.value() == ViewModelMode.LINKEN;
    }

    private boolean punchyViewModel() {
        return viewModelMode.value() == ViewModelMode.PUNCHY;
    }

    private boolean defaultViewModel() {
        return viewModelMode.value() == ViewModelMode.DEFAULT;
    }

    private boolean systemModel() {
        return defaultViewModel() && systemViewModel.get();
    }

    private boolean standardModel() {
        return defaultViewModel() && !systemViewModel.get();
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
        resetMovement();
        overrides = null;
        keys = null;
        attacks = null;
    }

    @Override
    public void onTick(ServiceRegistry services) {
        if (!punchyViewModel()) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        syncMovementPlayer(player);
        if (!punchyLanding.get()) {
            return;
        }
        if (landingAvailable(minecraft, player)) {
            landingMotion.observeTick(System.nanoTime(), player.onGround(), player.getDeltaMovement().y);
        } else {
            landingMotion.reset();
        }
    }

    @Override
    public void beginFrame(LocalPlayer player) {
        if (!punchyViewModel()) {
            return;
        }
        syncMovementPlayer(player);
        long now = System.nanoTime();
        punchyMovement.sample(now, player.xxa, player.zza, player.walkAnimation.speed(), player.isSprinting(),
            movementAvailable(player));
        if (!punchyLanding.get()) {
            return;
        }
        if (landingAvailable(Minecraft.getInstance(), player)) {
            landingMotion.sampleFrame(now);
        } else {
            landingMotion.reset();
        }
    }

    @Override
    public boolean replacesViewBob(LocalPlayer player) {
        return punchyViewModel() && player != null && movementAvailable(player);
    }

    private static boolean movementAvailable(LocalPlayer player) {
        return player.onGround() && !player.isCrouching() && !player.isSwimming() && !player.isInWater()
            && !player.isFallFlying() && !player.isPassenger() && !player.isUsingItem()
            && !player.getMainHandItem().is(Items.FILLED_MAP) && !player.getOffhandItem().is(Items.FILLED_MAP);
    }

    private static boolean landingAvailable(Minecraft minecraft, LocalPlayer player) {
        return player != null && minecraft.getCameraEntity() == player && firstPerson(minecraft) && !minecraft.isPaused()
            && player.isAlive() && !player.isSpectator() && !player.isSleeping() && !player.getAbilities().flying
            && !player.isFallFlying() && !player.isPassenger() && !player.onClimbable()
            && !player.isSwimming() && !player.isInWater() && !player.isInLava() && !player.isUsingItem()
            && !player.getMainHandItem().has(DataComponents.MAP_ID) && !player.getOffhandItem().has(DataComponents.MAP_ID);
    }

    private void syncMovementPlayer(LocalPlayer player) {
        if (movementPlayer != player) {
            resetMovement();
            movementPlayer = player;
        }
    }

    private void resetMovement() {
        punchyMovement.reset();
        landingMotion.reset();
        movementPlayer = null;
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

        EditablePose editor(boolean reflected) {
            return edit(x, y, z, size, pitch, yaw, roll, reflected);
        }
    }

    private record LinkenItemPose(FloatSetting x, FloatSetting y, FloatSetting z, FloatSetting scaleX,
                                  FloatSetting scaleY, FloatSetting scaleZ) {
        static LinkenItemPose create(Settings settings, String hand) {
            return new LinkenItemPose(
                settings.steppedFloat(hand + "x", 0f, -2f, 2f, 0.05f),
                settings.steppedFloat(hand + "y", 0f, -2f, 2f, 0.05f),
                settings.steppedFloat(hand + "z", 0f, -2f, 2f, 0.05f),
                settings.steppedFloat(hand + "scalex", 1f, 0f, 3f, 0.05f),
                settings.steppedFloat(hand + "scaley", 1f, 0f, 3f, 0.05f),
                settings.steppedFloat(hand + "scalez", 1f, 0f, 3f, 0.05f));
        }

        void apply(PoseStack pose, HumanoidArm arm, boolean consuming) {
            float side = arm == HumanoidArm.RIGHT ? -1f : 1f;
            float moveX = consuming ? 0f : x.get() * side;
            float moveY = y.get();
            float moveZ = consuming ? 0f : z.get();
            if (moveX != 0f || moveY != 0f || moveZ != 0f) {
                pose.translate(moveX, moveY, moveZ);
            }
            float sizeX = scaleX.get();
            float sizeY = scaleY.get();
            float sizeZ = scaleZ.get();
            if (sizeX == 0f || sizeY == 0f || sizeZ == 0f) {
                // The position collapses exactly; retain finite normals for the singular scale.
                pose.last().pose().scale(sizeX, sizeY, sizeZ);
            } else if (sizeX != 1f || sizeY != 1f || sizeZ != 1f) {
                pose.scale(sizeX, sizeY, sizeZ);
            }
        }

        EditablePose editor(int sign) {
            return new HandEditorPose(x, y, z, new FloatSetting[] {scaleX, scaleY, scaleZ},
                new FloatSetting[0], sign, 0.05f);
        }
    }

    private static EditablePose edit(FloatSetting x, FloatSetting y, FloatSetting z, FloatSetting size,
                                     FloatSetting pitch, FloatSetting yaw, FloatSetting roll, boolean reflected) {
        return new HandEditorPose(x, y, z, new FloatSetting[] {size}, new FloatSetting[] {pitch, yaw, roll},
            reflected ? -1 : 1, 0);
    }

    @Override
    public EditablePose editablePose(InteractionHand hand, HumanoidArm renderedArm) {
        boolean main = hand == InteractionHand.MAIN_HAND;
        boolean right = renderedArm == HumanoidArm.RIGHT;
        if (linkenViewModel()) {
            return main ? (right ? linkenMainRight : linkenMainLeft) : (right ? linkenOffRight : linkenOffLeft);
        }
        if (punchyViewModel()) {
            return main ? punchyMainEditor : punchyOffEditor;
        }
        if (systemModel()) {
            return right ? rightEditor : reflectViewModel.get() ? reflectedEditor : leftEditor;
        }
        return main ? mainEditor : offEditor;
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
        if (!defaultViewModel()) {
            return;
        }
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
        if (!defaultViewModel()) {
            return;
        }
        if (!systemViewModel.get()) {
            offset(pose, hand, stack);
            return;
        }
        boolean reflected = renderedArm == HumanoidArm.LEFT && reflectViewModel.get();
        HandModel model = renderedArm == HumanoidArm.RIGHT || reflected ? rightModel : leftModel;
        model.apply(pose, reflected);
    }

    @Override
    public void offset(PoseStack pose, InteractionHand hand, ItemStack stack, HumanoidArm renderedArm, float equipProgress) {
        if (punchyViewModel() && !stack.is(Items.FILLED_MAP)) {
            HandModel model = hand == InteractionHand.MAIN_HAND ? punchyMain : punchyOff;
            model.apply(pose, false);
            if (punchyLanding.get() && !stack.has(DataComponents.MAP_ID)) {
                landingMotion.apply(pose, equipProgress);
            }
            punchyMovement.apply(pose, renderedArm, equipProgress);
        } else {
            offset(pose, hand, stack, renderedArm);
        }
    }

    @Override
    public float scale(InteractionHand hand) {
        if (!standardModel()) {
            return 1f;
        }
        return hand == InteractionHand.MAIN_HAND ? mainScale.get() : offScale.get();
    }

    @Override
    public void itemPose(PoseStack pose, InteractionHand hand, ItemStack stack, HumanoidArm renderedArm,
                         ItemStack activeItem) {
        if (!linkenViewModel()) {
            HandTransform.super.itemPose(pose, hand, stack, renderedArm, activeItem);
            return;
        }
        LinkenItemPose model = hand == InteractionHand.MAIN_HAND ? linkenMain : linkenOff;
        var heldItem = stack.getItem();
        boolean consuming = heldItem == activeItem.getItem()
            && (stack.has(DataComponents.FOOD) || heldItem instanceof PotionItem);
        model.apply(pose, renderedArm, consuming);
    }

    @Override
    public float swingDuration() {
        return enableSwing.get() && swingType.value().usesSwingSpeed() ? swingSpeed.get() : 1;
    }

    @Override
    public boolean swing(PoseStack pose, InteractionHand hand, float progress, int side, HumanoidArm arm) {
        return swing(pose, hand, progress, 0f, side, arm);
    }

    @Override
    public boolean swing(PoseStack pose, InteractionHand hand, float progress, float equipProgress,
                         int side, HumanoidArm arm) {
        SwingType type = swingType.value();
        if (!enableSwing.get() || type == SwingType.VANILLA) {
            return false;
        }
        if (type.system()) {
            if (systemMainOnly.get() && hand != InteractionHand.MAIN_HAND) {
                return false;
            }
            systemMotion.render(pose, type, hand, side, progress, systemStrength.get(),
                systemSmoothing.get(), System.nanoTime());
            return true;
        }
        if (type.strange()) {
            strangeSwing(pose, progress, side);
            return true;
        }
        if (hand != InteractionHand.MAIN_HAND) {
            return false;
        }
        if (type.linken()) {
            LinkenHandSwing.apply(pose, type, side, progress, equipProgress, linkenPower.get());
            return true;
        }
        float i = side;
        float sin1 = Mth.sin(progress * progress * (float) Math.PI);
        float sin2 = Mth.sin(Mth.sqrt(progress) * (float) Math.PI);
        float smooth = (float) (Math.sin(progress * Math.PI) * 0.5f);
        switch (type) {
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

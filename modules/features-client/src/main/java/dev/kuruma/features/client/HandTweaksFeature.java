package dev.kuruma.features.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import dev.kuruma.api.anim.bedrock.ClipFile;
import dev.kuruma.api.client.Attacks;
import dev.kuruma.api.client.HandTransform;
import dev.kuruma.api.client.KeyPresses;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Sounds;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.IntSetting;
import dev.kuruma.api.setting.KeyBindSetting;
import dev.kuruma.api.setting.Settings;
import java.util.function.IntPredicate;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundSource;
import org.lwjgl.glfw.GLFW;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.player.PlayerModelPart;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.phys.HitResult;
import net.minecraft.core.component.DataComponents;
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
 * shorter swing. The sixth style's seven swings ({@link Style6HandSwing}) have a strength and a
 * length in ticks of their own.
 */
public final class HandTweaksFeature extends Feature implements HandTransform, Attacks.Listener {
    enum ViewModelMode { DEFAULT, STYLE5, PUNCHY, CLIPS }

    /** First-person swing choices. */
    public enum SwingType {
        VANILLA, SWIPE, DOWN, SMOOTH, POWER, FEAST, CUSTOM,
        STYLE2_SMOOTH, STYLE2_SWIPE, SWIPE_BACK, SWIPE_D, STYLE2_DOWN, SPIN,
        STYLE4_SMOOTH, STYLE4_PUNCH, STYLE4_SLIDE, STYLE4_SWAG, STYLE4_SELF_BACK,
        STYLE5_CLASSIC, STYLE5_RIPOSTE, STYLE5_LUNGE, STYLE5_CLEAVE, STYLE5_WHIRL, STYLE5_CASCADE, STYLE5_ORBIT,
        STYLE6_NORMAL, STYLE6_TILT, STYLE6_WAVE, STYLE6_SPIN, STYLE6_GROW, STYLE6_SHRINK, STYLE6_STRETCH,
        STYLE7_1, STYLE7_2, STYLE7_3, STYLE7_4, STYLE7_5;

        boolean style2() {
            return ordinal() >= STYLE2_SMOOTH.ordinal() && ordinal() < STYLE4_SMOOTH.ordinal();
        }

        boolean style4() {
            return ordinal() >= STYLE4_SMOOTH.ordinal() && ordinal() < STYLE5_CLASSIC.ordinal();
        }

        boolean style5() {
            return ordinal() >= STYLE5_CLASSIC.ordinal() && ordinal() < STYLE6_NORMAL.ordinal();
        }

        boolean style6() {
            return ordinal() >= STYLE6_NORMAL.ordinal() && ordinal() < STYLE7_1.ordinal();
        }

        boolean style7() {
            return ordinal() >= STYLE7_1.ordinal();
        }

        boolean usesSwingSpeed() {
            return ordinal() < STYLE2_SMOOTH.ordinal();
        }
    }

    private final GroupSetting swingGroup = settings().group("swing");
    private final BooleanSetting enableSwing = settings().in(swingGroup).bool("enableswing", false);
    private final EnumSetting<SwingType> swingType = settings().in(swingGroup).when(enableSwing::get)
        .enumValue("swingtype", SwingType.class, SwingType.VANILLA);
    private final FloatSetting swingSpeed = settings().in(swingGroup)
        .when(() -> enableSwing.get() && swingType.value().usesSwingSpeed()).floating("swingspeed", 1, 0.5f, 2);
    private final FloatSetting style2Speed = settings().in(swingGroup)
        .when(() -> enableSwing.get() && swingType.value().style2()).floating("style2speed", 1, 0.5f, 2);
    private final FloatSetting style2Size = settings().in(swingGroup)
        .when(() -> enableSwing.get() && swingType.value().style2() && swingType.value() != SwingType.SPIN)
        .floating("style2size", 1, 0.1f, 3);
    private final FloatSetting style4Strength = settings().in(swingGroup).when(this::style4Swing)
        .floating("style4strength", 1, 0, 15, 1);
    private final FloatSetting style4Smoothing = settings().in(swingGroup).when(this::style4Swing)
        .floating("style4smoothing", 2, 1, 2.5f, 1);
    private final BooleanSetting style4MainOnly = settings().in(swingGroup).when(this::style4Swing)
        .bool("style4mainonly", true);
    private final FloatSetting style5Power = settings().in(swingGroup)
        .when(() -> enableSwing.get() && swingType.value().style5())
        .steppedFloat("style5power", 5f, 1f, 10f, 0.05f);
    private final FloatSetting style6Strength = settings().in(swingGroup).when(this::style6Swing)
        .steppedFloat("style6strength", 5f, 1f, 10f, 0.5f);
    private final IntSetting style6Duration = settings().in(swingGroup).when(this::style6Swing)
        .integer("style6duration", 6, 1, 20);
    private final FloatSetting style7Strength = settings().in(swingGroup)
        .when(() -> enableSwing.get() && Style7HandSwing.usesStrength(swingType.value()))
        .steppedFloat("style7strength", 20f, 20f, 75f, 0.1f);
    private final Style4HandSwing style4Motion = new Style4HandSwing();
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
    private final EnumSetting<HandClipSet.Choice> clipSet = settings().when(this::clipsViewModel)
        .enumValue("handclipset", HandClipSet.Choice.class, HandClipSet.Choice.SET1);
    private final FloatSetting clipSpeed = settings().when(this::clipsViewModel)
        .steppedFloat("handclipspeed", 1f, 0.25f, 2.5f, 0.05f);
    private final FloatSetting clipStrength = settings().when(this::clipsViewModel)
        .steppedFloat("handclipstrength", 1f, 0f, 2f, 0.05f);
    private final BooleanSetting clipMirror = settings().when(this::clipsViewModel).bool("handclipmirror", true);
    private final BooleanSetting clipMoves = settings().when(this::clipsViewModel).bool("handclipmoves", true);
    private final BooleanSetting clipWalk = settings().when(() -> clipsViewModel() && clipMoves.get())
        .bool("handclipwalk", false);
    private final KeyBindSetting clipInspectKey = settings().when(this::clipsViewModel)
        .keyBind("handclipinspect", KeyBindSetting.UNBOUND);
    private final KeyBindSetting clipCycleKey = settings().when(this::clipsViewModel)
        .keyBind("handclipcycle", KeyBindSetting.UNBOUND);
    private final BooleanSetting clipTuning = settings().when(this::clipsViewModel).bool("handcliptuning", true);
    private final BooleanSetting clipItems = settings().when(this::clipsViewModel).bool("handclipitems", true);
    private final BooleanSetting clipPendulum = settings().when(() -> clipsViewModel() && clipTuning.get())
        .bool("handclippendulum", true);
    private final BooleanSetting clipParticles = settings().when(() -> clipsViewModel() && clipTuning.get())
        .bool("handclipparticles", true);
    private final BooleanSetting clipSounds = settings().when(this::clipsViewModel).bool("handclipsounds", true);
    private final FloatSetting clipSoundVolume = settings().when(() -> clipsViewModel() && clipSounds.get())
        .steppedFloat("handclipsoundvolume", 1f, 0.1f, 2f, 0.05f);
    /** G in the reference, which is the graffiti function's key here, so it starts unbound (ADR-0388). */
    private final KeyBindSetting clipSwordReworkKey = settings().when(this::clipsViewModel)
        .keyBind("handclipswordrework", KeyBindSetting.UNBOUND);
    private final KeyBindSetting clipSwordOldKey = settings().when(this::clipsViewModel)
        .keyBind("handclipswordold", GLFW.GLFW_KEY_J);
    private final BooleanSetting style4ViewModel = settings().when(this::defaultViewModel).bool("style4viewmodel", false);
    private final GroupSetting viewModelSettings = settings().when(this::style4Model).group("style4model");
    private final BooleanSetting reflectViewModel = settings().in(viewModelSettings).when(this::style4Model)
        .bool("style4mirror", true);
    private final Settings layoutPose = settings().when(() -> false);
    private final HandModel rightModel = HandModel.create(layoutPose.in(viewModelSettings), "style4right");
    private final HandModel leftModel = HandModel.create(
        layoutPose.in(viewModelSettings), "style4left");
    private final GroupSetting style5MainGroup = layoutPose.group("style5mainmodel");
    private final GroupSetting style5OffGroup = layoutPose.group("style5offmodel");
    private final Style5ItemPose style5Main = Style5ItemPose.create(
        layoutPose.in(style5MainGroup), "style5main");
    private final Style5ItemPose style5Off = Style5ItemPose.create(
        layoutPose.in(style5OffGroup), "style5off");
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
    private final EditablePose style5MainRight = style5Main.editor(-1);
    private final EditablePose style5MainLeft = style5Main.editor(1);
    private final EditablePose style5OffRight = style5Off.editor(-1);
    private final EditablePose style5OffLeft = style5Off.editor(1);
    private final GroupSetting swapGroup = settings().group("swap");
    private final KeyBindSetting swapKey = settings().in(swapGroup).keyBind("swaphandkey", KeyBindSetting.UNBOUND);
    private final BooleanSetting swapAfterAttack = settings().in(swapGroup).bool("swapafterattack", false);
    private final IntPredicate swapOnPress = this::keyPressed;
    private final PunchyMovement punchyMovement = new PunchyMovement();
    private final HandClipPlayer clipPlayer = new HandClipPlayer();
    private final HandEquip clipEquip = new HandEquip();
    private boolean clipInspecting;
    private int clipSword;
    private Sounds sounds;
    private final float[] armTune = new float[HandTuning.ARM_OUT];
    private boolean clipWasOnGround = true;
    private double clipAirSince;
    private boolean clipWasFishing;
    private boolean clipWasRiding;
    private int clipLastSlot = -1;
    /** The swing of an item hanging from the main hand and from the off hand (ADR-0443). */
    private final HandPendulum[] pendulums = {new HandPendulum(), new HandPendulum()};
    private long pendulumTime;
    private boolean particleSwinging;
    private boolean particleUsing;
    private int particleTick;
    private final float[] clipBones = new float[HandClipRig.ARM_VALUES];
    private final float[] equipBones = new float[HandClipRig.ARM_VALUES * 2];
    private final HandLandingMotion landingMotion = new HandLandingMotion();
    private LocalPlayer movementPlayer;
    private boolean swingPending;
    private boolean lastSwinging;
    private int lastSwingTime;
    private boolean mirroredArm;
    private int lastManualSwapTick;
    private Overrides overrides;
    private KeyPresses keys;
    private Attacks attacks;

    public HandTweaksFeature() {
        super("handtweaks", FeatureCategory.OTHER);
        enableSwing.addListener(ignored -> style4Motion.reset());
        swingType.addListener(ignored -> style4Motion.reset());
        style4MainOnly.addListener(ignored -> style4Motion.reset());
        viewModelMode.addListener(ignored -> resetMovement());
        clipSet.addListener(ignored -> {
            clipPlayer.reset();
            clipEquip.reset();
        });
        punchyLanding.addListener(ignored -> landingMotion.reset());
        settings().in(viewModelSettings).when(this::style4Model).action("style4modelreset", () -> {
            rightModel.reset();
            leftModel.reset();
        });
    }

    private boolean style4Swing() {
        return enableSwing.get() && swingType.value().style4();
    }

    private boolean style6Swing() {
        return enableSwing.get() && swingType.value().style6();
    }

    private boolean style5ViewModel() {
        return viewModelMode.value() == ViewModelMode.STYLE5;
    }

    private boolean punchyViewModel() {
        return viewModelMode.value() == ViewModelMode.PUNCHY;
    }

    private boolean clipsViewModel() {
        return viewModelMode.value() == ViewModelMode.CLIPS;
    }

    private boolean defaultViewModel() {
        return viewModelMode.value() == ViewModelMode.DEFAULT;
    }

    private boolean style4Model() {
        return defaultViewModel() && style4ViewModel.get();
    }

    private boolean standardModel() {
        return defaultViewModel() && !style4ViewModel.get();
    }

    private boolean custom() {
        return enableSwing.get() && swingType.value() == SwingType.CUSTOM;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        keys = services.require(KeyPresses.class);
        attacks = services.require(Attacks.class);
        sounds = services.require(Sounds.class);
        clipPlayer.setCues(this::playCue);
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
        clipPlayer.setCues(null);
        sounds = null;
        mirroredArm = false;
        style4Motion.reset();
        resetMovement();
        overrides = null;
        keys = null;
        attacks = null;
    }

    @Override
    public void onTick(ServiceRegistry services) {
        if (clipsViewModel()) {
            watchSwings(Minecraft.getInstance());
            giveOffParticles(Minecraft.getInstance());
            return;
        }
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
        if (clipsViewModel()) {
            updateClips(player);
            return;
        }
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
        clipPlayer.reset();
        pendulums[0].reset();
        pendulums[1].reset();
        clipEquip.reset();
        clipInspecting = false;
        clipSword = HandClipPlayer.SWORD_NONE;
        clipWasFishing = false;
        clipWasRiding = false;
        clipWasOnGround = true;
        punchyMovement.reset();
        landingMotion.reset();
        movementPlayer = null;
    }

    // ---- hand clips (ADR-0307) ----

    @Override
    public boolean drawsHands() {
        return clipsViewModel();
    }

    /** Notes each swing the main hand begins, however few frames there are between the ticks. */
    private void watchSwings(Minecraft minecraft) {
        LocalPlayer player = minecraft.player;
        if (player == null) {
            lastSwinging = false;
            return;
        }
        boolean started = player.swinging && player.swingingArm == InteractionHand.MAIN_HAND
            && (!lastSwinging || player.swingTime < lastSwingTime);
        boolean placing = minecraft.options.keyUse.isDown() && !minecraft.options.keyAttack.isDown()
            && !swingsOnUse(kindOf(player.getMainHandItem()));
        if (started && !placing) {
            swingPending = true;
        }
        lastSwinging = player.swinging;
        lastSwingTime = player.swingTime;
    }

    private void updateClips(LocalPlayer player) {
        Minecraft minecraft = Minecraft.getInstance();
        syncMovementPlayer(player);
        HumanoidArm mainArm = renderedMainArm(player.getMainArm());
        boolean swung = swingPending;
        swingPending = false;
        HitResult hit = minecraft.hitResult;
        boolean mining = !player.isUsingItem() && minecraft.options.keyAttack.isDown() && hit != null
            && hit.getType() == HitResult.Type.BLOCK && minecraft.gameMode != null && minecraft.gameMode.isDestroying();
        HandClipPlayer.Use use = HandClipPlayer.Use.NONE;
        boolean useLeft = false;
        ItemStack acting = player.getMainHandItem();
        if (player.isUsingItem() && HandClipPlayer.playsClip(useOf(player.getUseItem()))) {
            ItemStack used = player.getUseItem();
            use = useOf(used);
            boolean mainUsed = player.getUsedItemHand() == InteractionHand.MAIN_HAND;
            useLeft = (mainArm == HumanoidArm.LEFT) == mainUsed;
            acting = used;
        }
        boolean critical = player.fallDistance > 0 && !player.onGround() && !player.onClimbable()
            && !player.isInWater() && !player.isPassenger();
        double now = System.nanoTime() / 1.0e9;
        HandClipPlayer.Kind kind = kindOf(acting);
        int ticks = player.isUsingItem() ? player.getTicksUsingItem() : 0;
        HandClipPlayer.Moment moment = momentOf(player, now);
        HandClipPlayer.Move move = clipMoves.get() ? moveOf(player) : HandClipPlayer.Move.NONE;
        if ((clipInspecting || clipSword != HandClipPlayer.SWORD_NONE) && (swung || mining || player.isUsingItem()
            || player.getInventory().getSelectedSlot() != clipLastSlot || move == HandClipPlayer.Move.SPRINT
            || moment != HandClipPlayer.Moment.NONE)) {
            clipInspecting = false;
            clipSword = HandClipPlayer.SWORD_NONE;
        }
        clipLastSlot = player.getInventory().getSelectedSlot();
        clipPlayer.update(now, clipSet.value().get(), clipSpeed.get(), clipMirror.get(),
            new HandClipPlayer.Input(swung, mining, use, useLeft, kind, critical, mainArm == HumanoidArm.LEFT,
                move, moment, ticks, clipInspecting, clipSword));
        stepPendulums(minecraft, player);
    }

    /** Once a tick: the particles the table names for the item in the main hand, for what the player is doing (ADR-0443). */
    private void giveOffParticles(Minecraft minecraft) {
        LocalPlayer player = minecraft.player;
        if (player == null || !clipParticles.get() || !clipTuning.get() || !firstPerson(minecraft)) {
            particleSwinging = false;
            particleUsing = false;
            return;
        }
        boolean swungNow = player.swinging && !particleSwinging;
        particleSwinging = player.swinging;
        boolean using = minecraft.options.keyUse.isDown();
        boolean pressed = using && !particleUsing;
        particleUsing = using;
        HandEmitter[] emitters = clipSet.value().tuning().of(player.getMainHandItem()).emitters;
        if (emitters.length == 0) {
            return;
        }
        HitResult hit = minecraft.hitResult;
        boolean onBlock = hit != null && hit.getType() == HitResult.Type.BLOCK;
        int doing = 0;
        if (player.isSprinting()) {
            doing |= HandEmitter.SPRINTING;
        }
        if (!player.isUsingItem() && minecraft.options.keyAttack.isDown() && onBlock && minecraft.gameMode != null
            && minecraft.gameMode.isDestroying()) {
            doing |= HandEmitter.MINING;
        }
        if (swungNow) {
            doing |= HandEmitter.ATTACKING;
        }
        if (!player.onGround() && !player.getAbilities().flying && !player.isInWater()) {
            doing |= HandEmitter.FALLING;
        }
        if (pressed && onBlock) {
            doing |= HandEmitter.USE_ITEM;
        }
        if (doing != 0) {
            HandParticles.emit(player, emitters, doing, particleTick++, onBlock ? hit.getLocation() : null);
        }
    }

    /** Moves the swing of what hangs from each hand; a hand with nothing that swings keeps none (ADR-0443). */
    private void stepPendulums(Minecraft minecraft, LocalPlayer player) {
        long now = System.nanoTime();
        float dt = pendulumTime == 0 ? 0 : (now - pendulumTime) / 1.0e9f;
        pendulumTime = now;
        boolean on = clipPendulum.get() && clipTuning.get();
        float partial = minecraft.getDeltaTracker().getGameTimeDeltaPartialTick(false);
        for (int hand = 0; hand < 2; hand++) {
            HandPendulum.Spec spec = on ? clipSet.value().tuning().of(hand == 0 ? player.getMainHandItem()
                : player.getOffhandItem()).swing : null;
            if (spec == null) {
                pendulums[hand].reset();
            } else {
                pendulums[hand].step(dt, player.getViewYRot(partial), player.getViewXRot(partial),
                    (float) player.getDeltaMovement().y, player.onGround(), spec);
            }
        }
    }

    /** A cue of a playing clip: its recording, if it has one, flat at the game's master volume (ADR-0389). */
    private void playCue(String cue) {
        String event = HandClipSounds.event(cue);
        if (event != null && clipSounds.get() && sounds != null) {
            sounds.playFlat(event, SoundSource.MASTER, clipSoundVolume.get(), 1.0f);
        }
    }

    /** Uses of the item that swing the hand and have a clip of their own. */
    private static boolean swingsOnUse(HandClipPlayer.Kind kind) {
        return kind == HandClipPlayer.Kind.SHEARS || kind == HandClipPlayer.Kind.FLINT
            || kind == HandClipPlayer.Kind.THROWN;
    }

    /** How the player moves, as far as the arms follow it. */
    private HandClipPlayer.Move moveOf(LocalPlayer player) {
        var vehicle = player.getVehicle();
        if (vehicle instanceof net.minecraft.world.entity.vehicle.boat.AbstractBoat) {
            return player.zza != 0 ? HandClipPlayer.Move.ROW : HandClipPlayer.Move.NONE;
        }
        if (vehicle instanceof net.minecraft.world.entity.animal.equine.AbstractHorse) {
            return vehicle.getDeltaMovement().horizontalDistanceSqr() > 0.0025
                ? HandClipPlayer.Move.RIDE : HandClipPlayer.Move.RIDE_STILL;
        }
        if (vehicle != null || player.isFallFlying() || player.isSleeping()) {
            return HandClipPlayer.Move.NONE;
        }
        if (player.isSwimming()) {
            return player.isUnderWater() ? HandClipPlayer.Move.SWIM : HandClipPlayer.Move.SWIM_SURFACE;
        }
        if (player.isVisuallyCrawling()) {
            return player.getDeltaMovement().horizontalDistanceSqr() > 1.0e-4 ? HandClipPlayer.Move.CRAWL
                : HandClipPlayer.Move.NONE;
        }
        if (player.onClimbable() && !player.onGround() && Math.abs(player.getDeltaMovement().y) > 0.01) {
            return HandClipPlayer.Move.CLIMB;
        }
        boolean walking = clipWalk.get();
        if (!player.onGround() && !player.getAbilities().flying && !player.isInWater()) {
            return walking && player.getDeltaMovement().y < -0.5 ? HandClipPlayer.Move.FALL : HandClipPlayer.Move.NONE;
        }
        boolean strafe = Math.abs(player.xxa) > Math.abs(player.zza) * 1.5f;
        if (player.isSprinting()) {
            return sprintStrafes(player.xxa, player.zza) ? (player.xxa > 0 ? HandClipPlayer.Move.SPRINT_LEFT : HandClipPlayer.Move.SPRINT_RIGHT)
                : HandClipPlayer.Move.SPRINT;
        }
        if (!walking) {
            return HandClipPlayer.Move.NONE;
        }
        if (player.xxa == 0 && player.zza == 0) {
            return HandClipPlayer.Move.STAND;
        }
        if (strafe) {
            return player.xxa > 0 ? HandClipPlayer.Move.WALK_LEFT : HandClipPlayer.Move.WALK_RIGHT;
        }
        return player.zza < 0 ? HandClipPlayer.Move.WALK_BACK : HandClipPlayer.Move.WALK;
    }

    /**
     * Whether a sprint leans to a side: the sideways push is at least half the forward one. Sprinting needs a forward push,
     * and the game normalises a diagonal to equal parts, so a test that asks for far more sideways than forward (the first
     * one, ADR-0325) never held while sprinting (ADR-0387).
     */
    static boolean sprintStrafes(float sideways, float forward) {
        return sideways != 0 && Math.abs(sideways) * 2.0f >= Math.abs(forward);
    }

    /** The single events of this frame: a jump, a landing, casting and reeling the rod, mounting. */
    private HandClipPlayer.Moment momentOf(LocalPlayer player, double now) {
        HandClipPlayer.Moment moment = HandClipPlayer.Moment.NONE;
        boolean onGround = player.onGround();
        boolean fishing = player.fishing != null;
        boolean riding = player.getVehicle() instanceof net.minecraft.world.entity.animal.equine.AbstractHorse;
        if (clipWasOnGround && !onGround && player.getDeltaMovement().y > -0.01 && !player.isInWater()
            && !player.onClimbable()) {
            moment = HandClipPlayer.Moment.JUMP;
            clipAirSince = now;
        } else if (!clipWasOnGround && onGround && now - clipAirSince > 0.3 && !player.isInWater()) {
            moment = HandClipPlayer.Moment.LAND;
        }
        if (clipWasOnGround && !onGround && moment == HandClipPlayer.Moment.NONE) {
            clipAirSince = now;
        }
        if (!clipMoves.get()) {
            moment = HandClipPlayer.Moment.NONE;
        }
        if (fishing != clipWasFishing) {
            moment = fishing ? HandClipPlayer.Moment.CAST : HandClipPlayer.Moment.REEL;
        } else if (riding && !clipWasRiding && clipMoves.get()) {
            moment = HandClipPlayer.Moment.MOUNT;
        }
        clipWasOnGround = onGround;
        clipWasFishing = fishing;
        clipWasRiding = riding;
        return moment;
    }

    private static HandClipPlayer.Use useOf(ItemStack stack) {
        ItemUseAnimation animation = stack.getUseAnimation();
        return switch (animation) {
            case EAT -> HandClipPlayer.Use.EAT;
            case DRINK -> HandClipPlayer.Use.DRINK;
            case BOW -> HandClipPlayer.Use.BOW;
            case BLOCK -> HandClipPlayer.Use.SHIELD;
            case CROSSBOW -> HandClipPlayer.Use.CROSSBOW;
            case TOOT_HORN -> HandClipPlayer.Use.HORN;
            case TRIDENT -> HandClipPlayer.Use.TRIDENT;
            case SPEAR -> HandClipPlayer.Use.SPEAR;
            default -> HandClipPlayer.Use.OTHER;
        };
    }

    static HandClipPlayer.Kind kindOf(ItemStack stack) {
        if (stack.isEmpty()) {
            return HandClipPlayer.Kind.EMPTY;
        }
        if (stack.is(ItemTags.SWORDS)) {
            return HandClipPlayer.Kind.SWORD;
        }
        if (stack.is(ItemTags.AXES)) {
            return HandClipPlayer.Kind.AXE;
        }
        if (stack.is(ItemTags.PICKAXES)) {
            return HandClipPlayer.Kind.PICKAXE;
        }
        if (stack.is(ItemTags.SHOVELS)) {
            return HandClipPlayer.Kind.SHOVEL;
        }
        if (stack.is(ItemTags.HOES)) {
            return HandClipPlayer.Kind.HOE;
        }
        if (stack.is(ItemTags.SPEARS)) {
            return HandClipPlayer.Kind.SPEAR;
        }
        if (stack.is(Items.TRIDENT)) {
            return HandClipPlayer.Kind.TRIDENT;
        }
        if (stack.is(Items.MACE)) {
            return HandClipPlayer.Kind.MACE;
        }
        if (stack.is(Items.SHEARS)) {
            return HandClipPlayer.Kind.SHEARS;
        }
        if (stack.is(Items.FLINT_AND_STEEL)) {
            return HandClipPlayer.Kind.FLINT;
        }
        if (stack.is(Items.FISHING_ROD)) {
            return HandClipPlayer.Kind.ROD;
        }
        if (stack.is(Items.EGG) || stack.is(Items.SNOWBALL) || stack.is(Items.ENDER_PEARL)
            || stack.is(Items.ENDER_EYE) || stack.is(Items.EXPERIENCE_BOTTLE) || stack.is(Items.SPLASH_POTION)
            || stack.is(Items.LINGERING_POTION) || stack.is(Items.WIND_CHARGE)) {
            return HandClipPlayer.Kind.THROWN;
        }
        return HandClipPlayer.Kind.OTHER;
    }

    /**
     * Draws a hand through the clips: the arm is laid by the rig at the pose of the playing clip, with the
     * equip clip over it, and the item sits in the grip.
     */
    @Override
    public boolean drawHand(HandDraw draw) {
        AbstractClientPlayer player = draw.player();
        boolean offHand = draw.hand() == InteractionHand.OFF_HAND;
        if (player.getMainHandItem().has(DataComponents.MAP_ID) && player.getOffhandItem().isEmpty()) {
            // A map in the main hand and nothing in the other: the game holds it in both hands, and so do we (ADR-0442).
            return offHand;
        }
        ItemStack real = draw.stack();
        if (real.is(Items.SHIELD)) {
            // The game draws a shield and raises it (ADR-0480): through the rig it hung edge-on or out of sight.
            return false;
        }
        boolean right = draw.arm() == HumanoidArm.RIGHT;
        int side = right ? 0 : 1;
        boolean marks = clipItems.get();
        ItemStack held = marks ? HandClipItems.shown(player, draw.hand(), real, clipPlayer.markedItem(side),
            clipPlayer.markedHidden(side), clipPlayer.baseItemHidden(side)) : real;
        if (marks && offHand && real.isEmpty() && clipPlayer.offhandArmHidden()) {
            return true;
        }
        int at = HandClipRig.offset(right);
        float[] shown = clipPlayer.shown();
        float strength = clipStrength.get();
        for (int i = 0; i < HandClipRig.ARM_VALUES; i++) {
            clipBones[i] = shown[at + i] * strength;
        }
        java.util.Arrays.fill(equipBones, 0);
        HandClipSet clips = clipSet.value().get();
        String rise = kindOf(draw.stack()) == HandClipPlayer.Kind.SPEAR && clips.clip("hand_in_spear") != null
            ? "hand_in_spear" : "hand_in";
        if (clipEquip.pose(System.nanoTime() / 1.0e9, side, draw.equipProgress(), clips, rise,
            clipSpeed.get(), equipBones)) {
            for (int i = 0; i < HandClipRig.ARM_VALUES; i++) {
                clipBones[i] += equipBones[at + i];
            }
        }
        HandTuning.Profile tuning = clipTuning.get() ? clipSet.value().tuning().of(held) : null;
        float[] tune = null;
        if (tuning != null) {
            HandTuning.armValues(tuning.arm(right), clipPlayer.tuningShown(side), armTune);
            tune = armTune;
        }
        PoseStack pose = draw.pose();
        pose.pushPose();
        HandClipRig.placeArm(pose, right, clipBones, 0, tune);
        if (!player.isInvisible()) {
            drawArm(draw, right, tune == null ? 1.0f : tune[6]);
        }
        if (!held.isEmpty() && !clipPlayer.itemHidden(side)) {
            pose.pushPose();
            HandClipRig.placeItem(pose, right, clipBones, 0);
            if (tuning != null && tuning.swing != null) {
                HandPendulum pendulum = pendulums[offHand ? 1 : 0];
                HandPendulum.swing(pose, pendulum.pitch(), pendulum.roll());
            }
            if (tuning != null) {
                HandTuning.layItem(pose, tuning.item(right), right);
            }
            ItemDisplayContext context = right ? ItemDisplayContext.THIRD_PERSON_RIGHT_HAND
                : ItemDisplayContext.THIRD_PERSON_LEFT_HAND;
            if (held.has(DataComponents.MAP_ID)) {
                draw.map();
            } else {
                draw.item(held, context);
            }
            pose.popPose();
        }
        pose.popPose();
        return true;
    }

    @Override
    public boolean drawsMaps() {
        return clipsViewModel();
    }

    /** A bow or crossbow in use takes the game's off hand away; a clip that moves both arms brings it back (ADR-0441). */
    @Override
    public boolean drawsBothHands(LocalPlayer player) {
        return player != null && clipsViewModel() && player.isUsingItem() && clipPlayer.bothArmsShown();
    }

    /** Draws the arm model with its shoulder at the pose's origin, taking out the offset and tilt the model part has. */
    private static void drawArm(HandDraw draw, boolean right, float size) {
        AbstractClientPlayer player = draw.player();
        AvatarRenderer<AbstractClientPlayer> renderer = Minecraft.getInstance().getEntityRenderDispatcher()
            .getPlayerRenderer(player);
        ModelPart part = right ? renderer.getModel().rightArm : renderer.getModel().leftArm;
        var initial = part.getInitialPose();
        PoseStack pose = draw.pose();
        pose.pushPose();
        if (size != 1.0f) {
            pose.scale(size, size, size);
        }
        pose.mulPose(Axis.ZP.rotation(right ? -0.1f : 0.1f));
        pose.translate(-initial.x() / 16.0f, -initial.y() / 16.0f, -initial.z() / 16.0f);
        Identifier skin = player.getSkin().body().texturePath();
        if (right) {
            renderer.renderRightHand(pose, draw.collector(), draw.light(), skin,
                player.isModelPartShown(PlayerModelPart.RIGHT_SLEEVE));
        } else {
            renderer.renderLeftHand(pose, draw.collector(), draw.light(), skin,
                player.isModelPartShown(PlayerModelPart.LEFT_SLEEVE));
        }
        pose.popPose();
    }

    private boolean keyPressed(int code) {
        if (clipsViewModel() && firstPerson(Minecraft.getInstance())) {
            if (clipInspectKey.isBound() && code == clipInspectKey.get()) {
                clipInspecting = !clipInspecting;
                clipSword = HandClipPlayer.SWORD_NONE;
            }
            boolean sword = kindOf(Minecraft.getInstance().player == null ? ItemStack.EMPTY
                : Minecraft.getInstance().player.getMainHandItem()) == HandClipPlayer.Kind.SWORD;
            if (sword && clipSwordReworkKey.isBound() && code == clipSwordReworkKey.get()) {
                clipSword = clipSword == HandClipPlayer.SWORD_REWORK ? HandClipPlayer.SWORD_NONE
                    : HandClipPlayer.SWORD_REWORK;
                clipInspecting = false;
            }
            if (sword && clipSwordOldKey.isBound() && code == clipSwordOldKey.get()) {
                clipSword = clipSword == HandClipPlayer.SWORD_OLD ? HandClipPlayer.SWORD_NONE
                    : HandClipPlayer.SWORD_OLD;
                clipInspecting = false;
            }
            if (clipCycleKey.isBound() && code == clipCycleKey.get()) {
                HandClipSet.Choice[] sets = HandClipSet.Choice.values();
                clipSet.set(sets[(clipSet.value().ordinal() + 1) % sets.length]);
            }
        }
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

    private record Style5ItemPose(FloatSetting x, FloatSetting y, FloatSetting z, FloatSetting scaleX,
                                  FloatSetting scaleY, FloatSetting scaleZ) {
        static Style5ItemPose create(Settings settings, String hand) {
            return new Style5ItemPose(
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
        if (style5ViewModel()) {
            return main ? (right ? style5MainRight : style5MainLeft) : (right ? style5OffRight : style5OffLeft);
        }
        if (clipsViewModel()) {
            return null;
        }
        if (punchyViewModel()) {
            return main ? punchyMainEditor : punchyOffEditor;
        }
        if (style4Model()) {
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
        if (!style4ViewModel.get()) {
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
        if (!style5ViewModel()) {
            HandTransform.super.itemPose(pose, hand, stack, renderedArm, activeItem);
            return;
        }
        Style5ItemPose model = hand == InteractionHand.MAIN_HAND ? style5Main : style5Off;
        var heldItem = stack.getItem();
        boolean consuming = heldItem == activeItem.getItem()
            && (stack.has(DataComponents.FOOD) || heldItem instanceof PotionItem);
        model.apply(pose, renderedArm, consuming);
    }

    @Override
    public float swingDuration() {
        return enableSwing.get() && swingType.value().usesSwingSpeed() ? swingSpeed.get() : 1;
    }

    /** The sixth style's swings last their set ticks in place of the item's own, effects kept. */
    @Override
    public int swingDuration(int vanilla, int itemTicks) {
        if (style6Swing()) {
            return Math.max(1, vanilla - itemTicks + style6Duration.get());
        }
        return HandTransform.super.swingDuration(vanilla, itemTicks);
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

        boolean main = hand == InteractionHand.MAIN_HAND;
        if (type.style6()) {
            Style6HandSwing.apply(pose, type, main, side, progress, style6Strength.get());
        } else if (type.style4()) {
            if (style4MainOnly.get() && !main) {
                return false;
            }
            style4Motion.render(pose, type, hand, side, progress, style4Strength.get(), style4Smoothing.get(),
                System.nanoTime());
        } else if (type.style2()) {
            HandSwings.style2(pose, type, progress, side, style2Speed.get(), style2Size.get());
        } else if (!main) {
            return false;
        } else if (type.style7()) {
            Style7HandSwing.apply(pose, type, side, progress, style7Strength.get());
        } else if (type.style5()) {
            Style5HandSwing.apply(pose, type, side, progress, equipProgress, style5Power.get());
        } else if (type == SwingType.CUSTOM) {
            customSwing(pose, side, HandSwings.arc(progress));
        } else {
            return HandSwings.fixed(pose, type, progress, side);
        }
        return true;
    }

    private void customSwing(PoseStack pose, float side, float curve) {
        pose.translate(translateX.get() * side, translateY.get(), translateZ.get());
        turn(pose, Axis.XP, rotateX.get());
        turn(pose, Axis.YP, side * rotateY.get());
        turn(pose, Axis.ZP, side * rotateZ.get());
        turn(pose, Axis.XP, curve * swingRotateX.get());
        turn(pose, Axis.YP, curve * swingRotateY.get() * side);
        turn(pose, Axis.ZP, curve * swingRotateZ.get() * side);
    }
}

package dev.kuruma.features.client;

import dev.kuruma.api.client.InterfaceMotion;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.IntSetting;
import java.util.function.DoubleUnaryOperator;
import net.minecraft.client.CameraType;
import net.minecraft.client.GuiMessage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.world.entity.player.Player;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;

/**
 * Style 2's Smooth Interface ("Плавный интерфейс"): the player list unfolds from the top and
 * folds away, the chat screen rises from the bottom left, new chat lines slide in from the left, and
 * switching to third person backs the camera off instead of jumping. Timings and curves are the
 * reference's.
 *
 * <p>The reference's "camera smoothing" and "smooth screens" settings did nothing (the first fed a
 * value nothing read, the second was switched off in code), so they are not offered.
 *
 * <p>The sixth style's variant ({@link Style6InterfaceMotion}, ADR-0166) times the player list and
 * the chat its own way: 50-500 ms (200) each, one quadratic ease-out, the list scaled from the top
 * centre, the chat screen risen 14 units and the newest line slid in by the chat's width; and the
 * camera backs off from 1 to 4 blocks over 1.5 times 50-1000 ms (300). The hotbar and inventory
 * motions are shared by both variants.
 */
public final class SmoothInterfaceFeature extends Feature implements InterfaceMotion {

    private static final DoubleUnaryOperator QUAD_OUT = t -> 1 - (1 - t) * (1 - t);
    private static final DoubleUnaryOperator CUBIC_OUT = t -> 1 - Math.pow(1 - t, 3);
    private static final DoubleUnaryOperator QUART_OUT = t -> 1 - Math.pow(1 - t, 4);
    private static final DoubleUnaryOperator EXPO_OUT = t -> t != 1 ? 1 - Math.pow(2, -10 * t) : t;
    private static final DoubleUnaryOperator CIRC_OUT = t -> Math.sqrt(1 - Math.pow(t - 1, 2));

    /** A value moving to a target over a time along a curve, as the reference's animation. */
    private static final class Motion {
        private double from;
        private double to;
        private double value;
        private long start;
        private double durationNanos = 1;
        private DoubleUnaryOperator curve = CUBIC_OUT;
        private boolean moving;

        double value() {
            return value(System.nanoTime());
        }

        double value(long now) {
            if (moving) {
                double t = (now - start) / durationNanos;
                if (t >= 1) {
                    value = to;
                    moving = false;
                } else {
                    value = from + (to - from) * curve.applyAsDouble(Math.max(0, t));
                }
            }
            return value;
        }

        void set(double target) {
            value = target;
            from = target;
            to = target;
            moving = false;
        }

        /** Heads for {@code target}, unless already heading there or resting there. */
        void towards(double target, double millis, DoubleUnaryOperator easing, long now) {
            if (to == target) {
                return;
            }
            from = value(now);
            to = target;
            durationNanos = millis * 1_000_000;
            curve = easing;
            start = now;
            moving = true;
        }
    }

    /** Whose timings and curves the player list and the chat follow. */
    public enum Variant { STYLE2, STYLE6 }

    private final EnumSetting<Variant> variant = settings().enumValue("variant", Variant.class, Variant.STYLE2);
    private final BooleanSetting smoothTab = settings().bool("smoothtab", true);
    private final IntSetting tabSpeed = settings().when(() -> smoothTab.get() && !style6()).integer("tabspeed", 430, 180, 900);
    private final FloatSetting style6TabDuration = settings().when(() -> smoothTab.get() && style6())
        .steppedFloat("style6tabduration", 200, 50, 500, 10);
    private final BooleanSetting smoothCamera = settings().when(this::usesVanillaCameraPlacement).bool("smoothcamera", true);
    private final IntSetting cameraSpeed = settings().when(() -> usesVanillaCameraPlacement() && smoothCamera.get() && !style6())
        .integer("cameraspeed", 340, 50, 1000);
    private final FloatSetting style6CameraDuration = settings()
        .when(() -> usesVanillaCameraPlacement() && smoothCamera.get() && style6())
        .steppedFloat("style6cameraduration", 300, 50, 1000, 10);
    private final BooleanSetting smoothChat = settings().bool("smoothchat", true);
    private final IntSetting chatSpeed = settings().when(() -> smoothChat.get() && !style6()).integer("chatspeed", 400, 160, 900);
    private final FloatSetting style6ChatDuration = settings().when(() -> smoothChat.get() && style6())
        .steppedFloat("style6chatduration", 200, 50, 500, 10);
    private final BooleanSetting smoothHotbar = settings().bool("smoothhotbar", false);
    private final FloatSetting hotbarSpeed = settings().when(smoothHotbar::get).steppedFloat("hotbarspeed", 100, 50, 500, 10);
    private final BooleanSetting smoothInventory = settings().bool("smoothinventory", false);

    private final Motion tab = new Motion();
    private final Motion chat = new Motion();
    private final Motion perspective = new Motion();
    private final Motion hotbar = new Motion();
    private final Style6InterfaceMotion style6 = new Style6InterfaceMotion();
    /** The sixth style's chat rise this frame; the input reads the same value after the screen. */
    private float style6Rise;
    private final InventoryItemMotion inventory = new InventoryItemMotion();
    private Screen inventoryScreen;
    private Player hotbarPlayer;
    private Overrides overrides;
    private boolean tabDown;
    private boolean perspectiveInitialized;
    private boolean hotbarInitialized;

    public SmoothInterfaceFeature() {
        super("smoothinterface", FeatureCategory.HUD);
        smoothInventory.addListener(ignored -> resetInventory());
        smoothHotbar.addListener(ignored -> resetHotbar(null));
        variant.addListener(ignored -> resetMotion());
    }

    private boolean style6() {
        return variant.value() == Variant.STYLE6;
    }

    /** Both variants start again from a closed list and a risen chat. */
    private void resetMotion() {
        tab.set(0);
        chat.set(0);
        style6.resetTab();
        style6.resetChat();
        style6.resetLines();
        style6.resetCamera();
    }

    @Override
    public void onInstalled(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
    }

    private boolean usesVanillaCameraPlacement() {
        // Camera Tweaks owns third-person distance whenever its placement is active, even without easing.
        return overrides == null || overrides.get(OverrideSlots.CAMERA_PLACEMENT) == null;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        resetMotion();
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft != null && minecraft.options != null) {
            updatePerspective(minecraft.options.getCameraType());
        }
        overrides.set(OverrideSlots.INTERFACE_MOTION, this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (overrides != null) {
            overrides.clear(OverrideSlots.INTERFACE_MOTION);
        }
        tabDown = false;
        perspectiveInitialized = false;
        resetHotbar(null);
        resetInventory();
    }

    @Override
    public void onTick(ServiceRegistry services) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft == null || minecraft.options == null) {
            return;
        }
        if (inventoryScreen != null && inventoryScreen != minecraft.screen) {
            resetInventory();
        }
        if (minecraft.level == null) {
            resetHotbar(null);
        }
        long now = System.nanoTime();
        if (style6()) {
            style6.prune(now);
            if (!(minecraft.screen instanceof ChatScreen)) {
                style6.resetChat();
            }
        } else if (smoothChat.get()) {
            boolean open = minecraft.screen instanceof ChatScreen;
            int millis = chatSpeed.get();
            chat.towards(open ? 1 : 0, open ? millis : Math.max(180, millis * 0.78), open ? EXPO_OUT : QUART_OUT, now);
        }
        tabDown = minecraft.options.keyPlayerList.isDown();
        if (smoothTab.get() && !style6()) {
            int millis = tabSpeed.get();
            tab.towards(tabDown ? 1 : 0, tabDown ? Math.max(220, millis) : Math.max(180, millis * 0.70),
                tabDown ? EXPO_OUT : QUAD_OUT, now);
        }
        updatePerspective(minecraft.options.getCameraType());
        if (style6() && smoothCamera.get()) {
            // The distance is asked only while detached; the return to first person is seen here.
            style6.camera(minecraft.options.getCameraType() != CameraType.FIRST_PERSON, style6CameraDuration.get(), now);
        }
    }

    /** Seeds the transition from the first camera type available after each enable. */
    void updatePerspective(CameraType type) {
        boolean firstPerson = type == CameraType.FIRST_PERSON;
        if (!perspectiveInitialized || !smoothCamera.get()) {
            perspective.set(firstPerson ? 0 : 1);
            perspectiveInitialized = true;
        } else {
            double millis = cameraSpeed.get();
            perspective.towards(firstPerson ? 0 : 1, firstPerson ? millis * (180.0 / 340) : millis,
                firstPerson ? CUBIC_OUT : CIRC_OUT, System.nanoTime());
        }
    }

    private double tabProgress() {
        return smoothTab.get() ? tab.value() : 1;
    }

    private double chatProgress() {
        return smoothChat.get() ? chat.value() : 1;
    }

    @Override
    public boolean tabClosing() {
        if (style6()) {
            return smoothTab.get() && !tabKeyDown() && style6Tab(false, System.nanoTime()) >= Style6InterfaceMotion.TAB_HIDDEN;
        }
        return smoothTab.get() && !tabDown && tabProgress() > 0.005;
    }

    /** The key as this frame sees it; the sixth style starts its motion on the frame, not the tick. */
    private static boolean tabKeyDown() {
        Minecraft minecraft = Minecraft.getInstance();
        return minecraft != null && minecraft.options != null && minecraft.options.keyPlayerList.isDown();
    }

    /** The sixth style's list scale at {@code now} with the key {@code down}. */
    float style6Tab(boolean down, long now) {
        return style6.tab(down, style6TabDuration.get(), now);
    }

    @Override
    public void transformTab(Matrix3x2f pose, int screenWidth) {
        if (style6()) {
            if (smoothTab.get()) {
                transformStyle6Tab(pose, screenWidth, style6Tab(tabKeyDown(), System.nanoTime()));
            }
            return;
        }
        double progress = tabProgress();
        if (progress >= 0.999) {
            return;
        }
        float p = 1 - (float) Math.pow(1 - clamp(progress), 3);
        float inverse = 1 - p;
        float settle = 1 + (float) Math.sin(p * Math.PI) * inverse * 0.05f;
        float anchorX = screenWidth / 2.0f;
        float anchorY = 9.0f;
        pose.translate(anchorX, anchorY - (inverse * inverse * 30 + inverse * 10));
        pose.scale(0.72f + 0.28f * p, (0.52f + 0.48f * p) * settle);
        pose.translate(-anchorX, -anchorY - inverse * 7);
    }

    /** Scales the player list by {@code scale} about the top of the screen's centre line. */
    static void transformStyle6Tab(Matrix3x2f pose, int screenWidth, float scale) {
        if (scale >= 1) {
            return;
        }
        float centre = screenWidth / 2.0f;
        pose.translate(centre, 0.0f);
        pose.scale(scale, scale);
        pose.translate(-centre, 0.0f);
    }

    @Override
    public void chatOpened() {
        if (style6() && smoothChat.get()) {
            style6.chatOpened(style6ChatDuration.get(), System.nanoTime());
        }
    }

    @Override
    public int chatInputOffset() {
        return style6() ? (int) style6Rise : 0;
    }

    @Override
    public void chatLineAdded(GuiMessage.Line line, int chatWidth) {
        if (style6() && smoothChat.get()) {
            style6.lineAdded(line, chatWidth, style6ChatDuration.get(), System.nanoTime());
        }
    }

    @Override
    public int chatLineOffset(GuiMessage.Line line, int ageTicks) {
        if (style6()) {
            return smoothChat.get() ? style6.lineOffset(line, System.nanoTime()) : 0;
        }
        return chatLineOffset(ageTicks, line.endOfEntry());
    }

    @Override
    public void transformChat(Matrix3x2f pose, int screenHeight) {
        if (style6()) {
            style6Rise = smoothChat.get() ? style6.chat(System.nanoTime()) : 0;
            if (style6Rise > 0) {
                pose.translate(0.0f, style6Rise);
            }
            return;
        }
        double progress = chatProgress();
        if (progress >= 0.999) {
            return;
        }
        float p = 1 - (float) Math.pow(1 - clamp(progress), 5);
        float inverse = 1 - p;
        float settle = 1 + (float) Math.sin(p * Math.PI) * inverse * 0.04f;
        float anchorX = 4.0f;
        float anchorY = screenHeight - 14.0f;
        pose.translate(anchorX - inverse * 8, anchorY + inverse * inverse * 32 + inverse * 12);
        pose.scale(0.88f + 0.12f * p, (0.40f + 0.60f * p) * settle);
        pose.translate(-anchorX, -anchorY);
    }

    @Override
    public int chatLineOffset(int ageTicks, boolean endOfEntry) {
        if (!smoothChat.get() || ageTicks >= 14) {
            return 0;
        }
        float progress = 1 - (float) Math.pow(1 - Math.min(1, ageTicks / 14f), 3);
        float inverse = 1 - progress;
        return -Math.round((endOfEntry ? 30 : 22) * inverse + 12 * inverse * inverse);
    }

    @Override
    public float cameraDistance() {
        if (style6()) {
            Minecraft minecraft = Minecraft.getInstance();
            if (!smoothCamera.get() || minecraft == null || minecraft.options == null) {
                return 1;
            }
            boolean detached = minecraft.options.getCameraType() != CameraType.FIRST_PERSON;
            return style6.camera(detached, style6CameraDuration.get(), System.nanoTime()) / Style6InterfaceMotion.CAMERA_FAR;
        }
        return perspectiveInitialized && smoothCamera.get() ? clamp(perspective.value()) : 1;
    }

    @Override
    public float hotbarPosition(Player player, int selectedSlot, float fallback) {
        if (!smoothHotbar.get()) {
            return fallback;
        }
        if (hotbarPlayer != player) {
            resetHotbar(player);
        }
        return animateHotbar(selectedSlot, System.nanoTime());
    }

    float animateHotbar(int selectedSlot, long now) {
        if (!hotbarInitialized) {
            hotbar.set(selectedSlot);
            hotbarInitialized = true;
        }
        hotbar.towards(selectedSlot, hotbarSpeed.get(), QUAD_OUT, now);
        return (float) hotbar.value(now);
    }

    private void resetHotbar(Player player) {
        hotbarPlayer = player;
        hotbarInitialized = false;
    }

    @Override
    public boolean inventoryFrame(Screen screen, int focusedSlot, boolean carrying) {
        if (!smoothInventory.get()) {
            return false;
        }
        useInventory(screen);
        inventory.frame(focusedSlot, carrying, System.nanoTime());
        return true;
    }

    @Override
    public void inventorySlotClicked(Screen screen, int slot) {
        if (smoothInventory.get()) {
            useInventory(screen);
            inventory.press(slot, System.nanoTime());
        }
    }

    @Override
    public boolean pushInventoryItem(Matrix3x2fStack pose, int slot, float x, float y) {
        float scale = slot == -1 ? inventory.cursorScale() : inventory.slotScale(slot);
        if (scale == 1.0f) {
            return false;
        }
        pose.pushMatrix().translate(x, y).scale(scale).translate(-x, -y);
        return true;
    }

    @Override
    public float containerScale(Screen screen) {
        if (!smoothInventory.get()) {
            return 1.0f;
        }
        useInventory(screen);
        return inventory.containerScale(System.nanoTime());
    }

    @Override
    public boolean holdContainerClose(Screen screen) {
        return smoothInventory.get() && inventoryScreen == screen && inventory.holdClose(System.nanoTime());
    }

    @Override
    public boolean containerCloseDone(Screen screen) {
        return inventoryScreen == screen && inventory.closeDone(System.nanoTime());
    }

    @Override
    public void containerRemoved(Screen screen) {
        if (inventoryScreen == screen) {
            inventory.closeForgotten();
        }
    }

    @Override
    public float slotBurst(int slot) {
        return smoothInventory.get() ? inventory.burst(slot) : -1.0f;
    }

    private void useInventory(Screen screen) {
        if (inventoryScreen != screen) {
            inventory.reset();
            inventoryScreen = screen;
        }
    }

    private void resetInventory() {
        inventory.reset();
        inventoryScreen = null;
    }

    private static float clamp(double value) {
        return (float) Math.max(0, Math.min(1, value));
    }
}

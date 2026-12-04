package dev.kuruma.features.client;

import com.mojang.blaze3d.platform.InputConstants;
import dev.kuruma.api.client.GuiZoom;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.client.ZoomCamera;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.IntSetting;
import dev.kuruma.api.setting.KeyBindSetting;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;

/**
 * Held optical zoom with style 4, style 5, sixth-style (ADR-0100) and seventh-style (ADR-0402) transitions; the seventh
 * style also magnifies the interface of an open screen while the key is held with Control and Shift (ADR-0453).
 */
public final class ZoomFeature extends Feature implements ZoomCamera, GuiZoom {
    enum Mode { STYLE4, STYLE5, STYLE6, STYLE7 }

    private final KeyBindSetting key = settings().keyBind("key", GLFW.GLFW_KEY_C);
    private final EnumSetting<Mode> mode = settings().enumValue("mode", Mode.class, Mode.STYLE4);
    private final IntSetting fov = settings().when(this::style4Mode)
        .integer("fov", 30, ZoomMotion.MIN_FOV, ZoomMotion.UNZOOMED_FOV);
    private final FloatSetting speed = settings().when(this::style4Mode)
        .steppedFloat("speed", 4.0f, 1.0f, 15.0f, 0.5f);
    private final BooleanSetting wheel = settings().when(this::style4Mode).bool("wheel", true);
    private final IntSetting wheelStep = settings().when(() -> style4Mode() && wheel.get())
        .integer("wheelstep", 5, 1, 20);
    private final FloatSetting strength = settings().when(() -> mode.value() == Mode.STYLE5)
        .steppedFloat("style5strength", 0.80f, Style5ZoomMotion.MIN_STRENGTH, Style5ZoomMotion.MAX_STRENGTH, 0.01f);
    private final FloatSetting smoothness = settings().when(() -> mode.value() == Mode.STYLE5)
        .steppedFloat("style5smoothness", 0.89f, Style5ZoomMotion.MIN_SMOOTHNESS, Style5ZoomMotion.MAX_SMOOTHNESS, 0.01f);
    private final IntSetting style6Fov = settings().when(() -> mode.value() == Mode.STYLE6).integer("style6fov", 50, 5, 120);
    private final FloatSetting style7Zoom = settings().when(() -> mode.value() == Mode.STYLE7)
        .steppedFloat("style7zoom", 5.0f, 2.0f, 15.0f, 0.1f);
    private final FloatSetting style7Scroll = settings().when(() -> mode.value() == Mode.STYLE7)
        .steppedFloat("style7scroll", 1.0f, 0.1f, 5.0f, 0.1f);
    private final BooleanSetting style7Cinematic = settings().when(() -> mode.value() == Mode.STYLE7)
        .bool("style7cinematic", false);
    private final BooleanSetting style7Gui = settings().when(() -> mode.value() == Mode.STYLE7)
        .bool("style7guizoom", true);
    private final HalfLifeZoom halfLife = new HalfLifeZoom();
    private final Style7GuiZoomMotion gui = new Style7GuiZoomMotion();
    private Overrides overrides;
    private final Style7ZoomMotion style7 = new Style7ZoomMotion();
    /** Whether this feature turned the cinematic camera on for the hold, and what the option was. */
    private boolean cinematicOn;
    private boolean cinematicWas;
    private final ZoomMotion motion = new ZoomMotion();
    private final Style5ZoomMotion style5 = new Style5ZoomMotion();
    private float style5Factor = 1.0f;

    public ZoomFeature() {
        super("zoom", FeatureCategory.VISUALS);
        fov.addListener(motion::target);
        wheel.addListener(ignored -> motion.target(fov.get()));
        mode.addListener(ignored -> {
            resetMotion();
            syncGuiZoom();
        });
        style7Gui.addListener(ignored -> syncGuiZoom());
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        resetMotion();
        overrides = services.require(Overrides.class);
        overrides.set(OverrideSlots.ZOOM_CAMERA, this);
        syncGuiZoom();
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Overrides.class).clear(OverrideSlots.ZOOM_CAMERA);
        services.require(Overrides.class).clear(OverrideSlots.GUI_ZOOM);
        overrides = null;
        gui.reset();
        motion.clearTransition();
        halfLife.reset();
        resetStyle5();
        resetStyle7(Minecraft.getInstance());
    }

    @Override
    public void onTick(ServiceRegistry services) {
        if (mode.value() != Mode.STYLE5) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        if (canZoom(minecraft)) {
            style5.advance(held(minecraft), smoothness.get());
        } else {
            resetStyle5();
        }
    }

    @Override
    public void prepareFrame() {
        Minecraft minecraft = Minecraft.getInstance();
        if (!canZoom(minecraft)) {
            motion.clearTransition();
            resetStyle5();
            halfLife.reset();
            resetStyle7(minecraft);
            return;
        }
        if (mode.value() == Mode.STYLE7) {
            boolean held = held(minecraft);
            style7.frame(System.nanoTime(), held, style7Zoom.get());
            cinematic(minecraft, held && style7Cinematic.get());
        } else if (mode.value() == Mode.STYLE6) {
            halfLife.frame(System.nanoTime(), held(minecraft), minecraft.options.fov().get(), style6Fov.get());
        } else if (style4Mode()) {
            motion.advance(System.nanoTime(), held(minecraft), speed.get());
        } else {
            float partialTick = minecraft.getDeltaTracker().getGameTimeDeltaPartialTick(true);
            style5Factor = style5.factor(partialTick, strength.get());
        }
    }

    @Override
    public float factor() {
        return switch (mode.value()) {
            case STYLE4 -> motion.factor();
            case STYLE5 -> style5Factor;
            case STYLE6 -> halfLife.factor();
            case STYLE7 -> style7.factor();
        };
    }

    @Override
    public boolean scroll(double delta) {
        if (mode.value() == Mode.STYLE7) {
            Minecraft minecraft = Minecraft.getInstance();
            if (minecraft.screen != null) {
                return delta != 0.0 && Double.isFinite(delta) && gui.scroll(delta);
            }
            return delta != 0.0 && Double.isFinite(delta) && canZoom(minecraft) && held(minecraft)
                && style7.scroll(delta, style7Scroll.get());
        }
        if (mode.value() == Mode.STYLE6) {
            Minecraft minecraft = Minecraft.getInstance();
            return delta != 0.0 && Double.isFinite(delta) && canZoom(minecraft) && held(minecraft) && halfLife.scroll(delta);
        }
        if (!style4Mode() || !wheel.get() || delta == 0.0 || !Double.isFinite(delta)) {
            return false;
        }
        Minecraft minecraft = Minecraft.getInstance();
        if (!canZoom(minecraft) || !held(minecraft)) {
            return false;
        }
        motion.scroll(delta, wheelStep.get());
        return true;
    }

    /** The interface magnification is installed only while this mode and setting want it: otherwise the hooks find nothing. */
    private void syncGuiZoom() {
        if (overrides == null) {
            return;
        }
        gui.reset();
        if (mode.value() == Mode.STYLE7 && style7Gui.get()) {
            overrides.set(OverrideSlots.GUI_ZOOM, this);
        } else {
            overrides.clear(OverrideSlots.GUI_ZOOM);
        }
    }

    @Override
    public void frame() {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.screen == null || minecraft.getOverlay() != null) {
            if (gui.zooming() || gui.active()) {
                gui.reset();
            }
            return;
        }
        var window = minecraft.getWindow();
        boolean modifiers = InputConstants.isKeyDown(window, GLFW.GLFW_KEY_LEFT_CONTROL)
            || InputConstants.isKeyDown(window, GLFW.GLFW_KEY_RIGHT_CONTROL);
        modifiers &= InputConstants.isKeyDown(window, GLFW.GLFW_KEY_LEFT_SHIFT)
            || InputConstants.isKeyDown(window, GLFW.GLFW_KEY_RIGHT_SHIFT);
        boolean held = key.isDown(window) && (modifiers || gui.zooming());
        if (!held && !gui.zooming() && !gui.active()) {
            return;
        }
        // The mouse as drawn, not mapped back: the mapping reads this frame's state.
        float mouseX = (float) (minecraft.mouseHandler.xpos() * window.getGuiScaledWidth() / window.getScreenWidth());
        float mouseY = (float) (minecraft.mouseHandler.ypos() * window.getGuiScaledHeight() / window.getScreenHeight());
        gui.frame(System.nanoTime(), held, mouseX, mouseY);
    }

    @Override
    public float scale() {
        return gui.scale();
    }

    @Override
    public float pivotX() {
        return gui.pivotX();
    }

    @Override
    public float pivotY() {
        return gui.pivotY();
    }

    private static boolean canZoom(Minecraft minecraft) {
        return minecraft.player != null && minecraft.level != null && !minecraft.player.isScoping();
    }

    private boolean style4Mode() {
        return mode.value() == Mode.STYLE4;
    }

    private void resetMotion() {
        motion.reset(fov.get());
        halfLife.reset();
        resetStyle5();
        resetStyle7(Minecraft.getInstance());
    }

    private void resetStyle7(Minecraft minecraft) {
        style7.reset();
        cinematic(minecraft, false);
    }

    /** The cinematic camera while the zoom is held, with the player's own choice put back after it. */
    private void cinematic(Minecraft minecraft, boolean wanted) {
        if (wanted == cinematicOn || minecraft == null || minecraft.options == null) {
            return;
        }
        if (wanted) {
            cinematicWas = minecraft.options.smoothCamera;
            minecraft.options.smoothCamera = true;
        } else {
            minecraft.options.smoothCamera = cinematicWas;
        }
        cinematicOn = wanted;
    }

    private void resetStyle5() {
        style5.reset();
        style5Factor = 1.0f;
    }

    private boolean held(Minecraft minecraft) {
        return minecraft.screen == null && minecraft.isWindowActive() && minecraft.mouseHandler.isMouseGrabbed()
            && key.isDown(minecraft.getWindow());
    }
}

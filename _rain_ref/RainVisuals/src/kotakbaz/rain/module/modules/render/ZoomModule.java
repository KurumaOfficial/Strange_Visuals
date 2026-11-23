package kotakbaz.rain.module.modules.render;

import kotakbaz.rain.client.RainClient;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.setting.impl.BindSetting;
import kotakbaz.rain.setting.impl.BooleanSetting;
import kotakbaz.rain.setting.impl.SliderSetting;
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import org.jetbrains.annotations.NotNull;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;
import org.lwjgl.glfw.GLFW;

public final class ZoomModule extends ClientModule {
    @NotNull public static final ZoomModule INSTANCE;
    @NotNull private static final SliderSetting scrollSensitivity;
    private static long lastFrameAtNanos;
    @NotNull private static Matrix3x2fc renderTransform;
    private static final boolean ALLOW_ZOOM_OUT = false;
    private static float lastMouseY;
    private static final int ROTATE_KEY = -1;
    private static double lastBoomDivisor;
    private static final double MOUSE_RESPONSE_PER_SECOND = 14.5;
    private static final double TRANSITION_SPEED = 1.0;
    private static final double NANOS_PER_SECOND = 1.0E9;
    private static final boolean ZOOM_TRANSITION = true;
    private static double boomDivisor;
    private static boolean rotating;
    private static boolean booming;
    private static float lastScreenBoom;
    private static boolean smoothCameraRestoreValue;
    private static final int INPUT_MOUSE_OFFSET = 400;
    @NotNull private static final SliderSetting defaultZoom;
    private static final double ZOOM_RESPONSE_PER_SECOND = 18.0;
    private static final int SCREEN_ZOOM_KEY = -1;
    @NotNull private static final BooleanSetting useCinematicCamera;
    private static double screenBoom;
    @NotNull private static final BindSetting zoomKey;
    private static double prevBoomDivisor;
    private static float lastMouseX;
    private static final double MAX_ANIMATION_FRAME_SECONDS = 0.1;
    @NotNull private static Matrix3x2fc mouseTransform;
    private static final boolean ENABLE_SCREEN_ZOOM = true;
    private static final double MAX_ZOOM = 100.0;
    private static float screenRotation;
    private static final double MAX_SCREEN_ZOOM = 5.0;
    private static boolean screenZooming;
    private static final boolean ENABLE_LIMITS = true;
    private static final boolean RESUME_ZOOM = false;

    private final boolean isKeyPressed(int var1) {
        return GLFW.glfwGetKey(MinecraftAccess.getMc().getWindow().getHandle(), var1) == 1;
    }

    private final float consumeFrameDeltaSeconds() {
        long var1 = System.nanoTime();
        long var3 = lastFrameAtNanos;
        lastFrameAtNanos = var1;
        return var3 == 0L
                ? 0.0F
                : (float)
                        RangesKt.coerceAtMost(RangesKt.coerceAtLeast(var1 - var3, 0L) / 1.0E9, 0.1);
    }

    public final float modifyFov(float var1) {
        if (!this.isEnabled()) {
            return var1;
        }

        this.updateState();
        return (float) (var1 / Math.max(lastBoomDivisor, 0.01));
    }

    private final double minZoom() {
        return 1.0;
    }

    private final double maxZoomValue() {
        return 100.0;
    }

    public final double adjustMouseSensitivity(double var1) {
        if (!this.isEnabled()) {
            return var1;
        }

        this.updateState();
        return booming ? var1 / Math.max(boomDivisor, 0.01) : var1;
    }

    public void onDisable() {
        this.restoreSmoothCameraIfNeeded();
        booming = false;
        screenZooming = false;
        rotating = false;
        boomDivisor = 1.0;
        prevBoomDivisor = ((Number) defaultZoom.getValue()).floatValue();
        lastBoomDivisor = 1.0;
        screenBoom = 1.0;
        screenRotation = 0.0F;
        lastScreenBoom = 1.0F;
        lastMouseX = 0.0F;
        lastMouseY = 0.0F;
        lastFrameAtNanos = 0L;
        this.resetTransforms();
    }

    @NotNull
    public final Matrix3x2fc getRenderTransform() {
        return renderTransform;
    }

    private final void updateState() {
        if (this.isEnabled()) {
            boolean var1 = this.isKeyPressed(341) || this.isKeyPressed(345);
            boolean var2 = this.isKeyPressed(340) || this.isKeyPressed(344);
            boolean var3 =
                    this.isBindPressedNow(((Number) zoomKey.getValue()).intValue())
                            && (var1 && var2 || screenZooming);
            boolean var4 = false;
            if (screenZooming != var3) {
                screenBoom = screenZooming ? 1.0 : 2.0;
                screenZooming = var3;
            }

            rotating = var4;
            boolean var5 =
                    this.isBindPressedNow(((Number) zoomKey.getValue()).intValue())
                            && MinecraftAccess.getMc().currentScreen == null
                            && MinecraftAccess.getMc().player != null
                            && MinecraftAccess.getMc().world != null;
            if (booming != var5) {
                if (booming) {
                    prevBoomDivisor = boomDivisor;
                    boomDivisor = 1.0;
                    this.restoreSmoothCameraIfNeeded();
                } else {
                    boomDivisor = ((Number) defaultZoom.getValue()).floatValue();
                    smoothCameraRestoreValue = MinecraftAccess.getMc().options.smoothCameraEnabled;
                    if ((Boolean) useCinematicCamera.getValue()) {
                        MinecraftAccess.getMc().options.smoothCameraEnabled = true;
                    }
                }

                booming = var5;
            }
        }
    }

    private final void restoreSmoothCameraIfNeeded() {
        MinecraftAccess.getMc().options.smoothCameraEnabled = smoothCameraRestoreValue;
    }

    private final void resetTransforms() {
        renderTransform = (Matrix3x2fc) (new Matrix3x2f());
        mouseTransform = (Matrix3x2fc) (new Matrix3x2f());
    }

    public final boolean shouldTransformScreenMouse() {
        return this.isEnabled()
                && RainClient.INSTANCE.getCustomScreen() == null
                && MinecraftAccess.getMc().currentScreen != null;
    }

    private final boolean isBindPressedNow(int var1) {
        if (var1 <= 0) {
            return false;
        }

        boolean var10000;
        if (var1 >= 400) {
            int var2 = var1 - 400;
            var10000 =
                    (0 <= var2 ? var2 < 8 : false)
                            && GLFW.glfwGetMouseButton(
                                            MinecraftAccess.getMc().getWindow().getHandle(), var2)
                                    == 1;
        } else {
            var10000 = GLFW.glfwGetKey(MinecraftAccess.getMc().getWindow().getHandle(), var1) == 1;
        }

        return var10000;
    }

    private final double maxScreenZoomValue() {
        return 5.0;
    }

    private final double smoothingProgress(float var1, double var2) {
        return 1.0 - Math.exp(-var1 * var2 * 1.0);
    }

    public final void onRenderFrame(float var1) {
        float var2 = this.consumeFrameDeltaSeconds();
        this.updateState();
        if (!this.isEnabled()) {
            this.resetTransforms();
        } else {
            float var3 =
                    (float)
                            (MinecraftAccess.getMc().mouse.getX()
                                    / MinecraftAccess.getMc().getWindow().getScaleFactor());
            float var4 =
                    (float)
                            (MinecraftAccess.getMc().mouse.getY()
                                    / MinecraftAccess.getMc().getWindow().getScaleFactor());
            Matrix3x2f var5 = new Matrix3x2f().identity();
            var5.translate(lastMouseX, lastMouseY);
            var5.scale(lastScreenBoom, lastScreenBoom);
            var5.translate(-lastMouseX, -lastMouseY);
            Matrix3x2f var6 = new Matrix3x2f().identity();
            var6.translate(
                    MinecraftAccess.getMc().getWindow().getScaledWidth() / 2.0F,
                    MinecraftAccess.getMc().getWindow().getScaledHeight() / 2.0F);
            var6.rotate((float) Math.toRadians(screenRotation));
            var6.translate(
                    MinecraftAccess.getMc().getWindow().getScaledWidth() / -2.0F,
                    MinecraftAccess.getMc().getWindow().getScaledHeight() / -2.0F);
            var5.mul((Matrix3x2fc) var6);
            renderTransform = (Matrix3x2fc) (new Matrix3x2f((Matrix3x2fc) var5));
            Matrix3x2f var10000 = new Matrix3x2f((Matrix3x2fc) var6).invert();
            Intrinsics.checkNotNullExpressionValue(var10000, "invert(...)");
            mouseTransform = (Matrix3x2fc) var10000;
            double var7 = this.smoothingProgress(var2, 18.0);
            double var9 = this.smoothingProgress(var2, 14.5);
            lastBoomDivisor = lastBoomDivisor + (boomDivisor - lastBoomDivisor) * var7;
            lastScreenBoom = lastScreenBoom + ((float) screenBoom - lastScreenBoom) * (float) var7;
            lastMouseX = lastMouseX + (var3 - lastMouseX) * (float) var9;
            lastMouseY = lastMouseY + (var4 - lastMouseY) * (float) var9;
            lastScreenBoom = this.nudge(lastScreenBoom, 1.0F);
            lastMouseX = this.nudge(lastMouseX, var3);
            lastMouseY = this.nudge(lastMouseY, var4);
        }
    }

    @NotNull
    public final Matrix3x2fc getMouseTransform() {
        return mouseTransform;
    }

    public final boolean handleMouseScroll(double var1) {
        if (this.isEnabled() && RainClient.INSTANCE.getCustomScreen() == null) {
            this.updateState();
            boolean var10000;
            if (MinecraftAccess.getMc().currentScreen != null) {
                if (rotating) {
                    screenRotation += (float) var1;
                    var10000 = true;
                } else if (screenZooming) {
                    screenBoom =
                            Math.min(
                                    Math.max(this.minZoom(), screenBoom + var1 * 0.2 * screenBoom),
                                    this.maxScreenZoomValue());
                    var10000 = true;
                } else {
                    var10000 = false;
                }
            } else if (booming) {
                boomDivisor =
                        Math.min(
                                Math.max(
                                        this.minZoom(),
                                        boomDivisor
                                                + var1
                                                        * (boomDivisor / 10.0)
                                                        * ((Number) scrollSensitivity.getValue())
                                                                .floatValue()),
                                this.maxZoomValue());
                var10000 = true;
            } else {
                var10000 = false;
            }

            return var10000;
        } else {
            return false;
        }
    }

    private final float nudge(float var1, float var2) {
        return Math.abs(var2 - var1) < 0.005F ? var2 : var1;
    }

    private ZoomModule() {
        super("Zoom", ModuleCategories.getRENDER(), "Настройка приближения камеры", "ZoomModule");
    }

    public void onEnable() {
        prevBoomDivisor = ((Number) defaultZoom.getValue()).floatValue();
        lastBoomDivisor = 1.0;
        lastFrameAtNanos = 0L;
        this.resetTransforms();
    }

    static {
        INSTANCE = new ZoomModule();
        zoomKey = INSTANCE.bind("Кнопка", 67, "zoomKey");
        useCinematicCamera =
                INSTANCE.booleanSetting("Кинематографическая камера", false, "useCinematicCamera");
        defaultZoom = INSTANCE.slider("Дефолт зум", 5.0F, 2.0F, 15.0F, 0.1F, "defaultZoom");
        scrollSensitivity =
                INSTANCE.slider("Сила скролла", 1.0F, 0.1F, 5.0F, 0.1F, "scrollSensitivity");
        prevBoomDivisor = ((Number) defaultZoom.getValue()).floatValue();
        boomDivisor = 1.0;
        lastBoomDivisor = 1.0;
        screenBoom = 1.0;
        lastScreenBoom = 1.0F;
        renderTransform = (Matrix3x2fc) (new Matrix3x2f());
        mouseTransform = (Matrix3x2fc) (new Matrix3x2f());
    }
}

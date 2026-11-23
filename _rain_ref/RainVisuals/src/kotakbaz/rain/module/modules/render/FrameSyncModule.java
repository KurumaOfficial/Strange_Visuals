package kotakbaz.rain.module.modules.render;

import kotakbaz.rain.compat.InlineResult;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.setting.impl.BooleanSetting;
import kotakbaz.rain.setting.impl.SliderSetting;
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

import net.minecraft.client.gui.DrawContext;

import org.jetbrains.annotations.NotNull;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWVidMode;

import java.util.Arrays;

public final class FrameSyncModule extends ClientModule {
    @NotNull private static final BooleanSetting showFpsIndicator;
    private static boolean autoDetected;
    private static long indicatorLastUpdate;
    private static final int MIN_HZ = 1;
    private static int appliedHz;
    private static final int DEFAULT_HZ = 60;
    @NotNull private static final SliderSetting minFpsLimit;
    @NotNull private static final BooleanSetting lowEndMode;
    private static final int MAX_HZ = 500;
    @NotNull private static final FrameSyncModuleRenderLimiter limiter;
    @NotNull public static final FrameSyncModule INSTANCE;
    private static int indicatorFrames;
    private static boolean appliedEnabled;
    private static float indicatorFps;
    @NotNull private static final BooleanSetting autoDetectMonitorHz;
    @NotNull private static final SliderSetting targetMonitorHz;

    private FrameSyncModule() {
        super(
                "FrameSync",
                ModuleCategories.getRENDER(),
                "Ограничивает рендеринг до частоты монитора",
                "FrameSyncModule");
    }

    public final void renderFpsIndicator(@NotNull DrawContext drawContext) {
        StringBuilder stringBuilder;
        Intrinsics.checkNotNullParameter(drawContext, "context");
        int n = indicatorFrames;
        indicatorFrames = n + 1;
        long l = System.currentTimeMillis();
        if (l - indicatorLastUpdate >= 1000L) {
            indicatorFps =
                    indicatorLastUpdate == 0L
                            ? 0.0f
                            : (float) indicatorFrames * 1000.0f / (float) (l - indicatorLastUpdate);
            indicatorFrames = 0;
            indicatorLastUpdate = l;
        }
        if (!((Boolean) showFpsIndicator.getValue()).booleanValue()
                || MinecraftAccess.getMc().options.hudHidden) {
            return;
        }
        int n2 = this.effectiveHz();
        StringBuilder stringBuilder2 = stringBuilder = new StringBuilder();
        boolean bl = false;
        String string = "FPS: %.1f / %d Hz";
        Object[] objectArray = new Object[] {Float.valueOf(indicatorFps), n2};
        String string2 = String.format(string, Arrays.copyOf(objectArray, objectArray.length));
        Intrinsics.checkNotNullExpressionValue(string2, "format(...)");
        stringBuilder2.append(string2);
        if (!INSTANCE.isEnabled()) {
            stringBuilder2.append(" (OFF)");
        }
        String string3 = stringBuilder.toString();
        int n3 =
                indicatorFps / (float) n2 >= 0.9f
                        ? -16711936
                        : (indicatorFps / (float) n2 >= 0.7f ? -256 : -65536);
        int n4 =
                drawContext.getScaledWindowWidth()
                        - MinecraftAccess.getMc().textRenderer.getWidth(string3)
                        - 10;
        drawContext.fill(n4 - 2, 8, drawContext.getScaledWindowWidth() - 8, 22, Integer.MIN_VALUE);
        drawContext.drawTextWithShadow(MinecraftAccess.getMc().textRenderer, string3, n4, 10, n3);
    }

    static {
        INSTANCE = new FrameSyncModule();
        targetMonitorHz =
                INSTANCE.slider("Частота монитора", 60.0f, 1.0f, 500.0f, 1.0f, "targetMonitorHz");
        autoDetectMonitorHz =
                INSTANCE.booleanSetting(
                        "Автоопределение частоты монитора", true, "autoDetectMonitorHz");
        minFpsLimit = INSTANCE.slider("Минимальный FPS", 30.0f, 1.0f, 500.0f, 1.0f, "minFpsLimit");
        showFpsIndicator =
                INSTANCE.booleanSetting("Показывать индикатор FPS", false, "showFpsIndicator");
        lowEndMode = INSTANCE.booleanSetting("Режим для слабых ПК", false, "lowEndMode");
        limiter = new FrameSyncModuleRenderLimiter(60);
        appliedHz = -1;
        INSTANCE.setEnabled(true);
        autoDetectMonitorHz.onChange(FrameSyncModule::_init_$lambda$0);
    }

    public final boolean shouldRenderFrame() {
        FrameSyncModule.syncLimiter$default(this, false, 1, null);
        return limiter.canRender((Boolean) lowEndMode.getValue());
    }

    public static /* synthetic */ void syncLimiter$default(
            FrameSyncModule frameSyncModule, boolean bl, int n, Object object) {
        if ((n & 1) != 0) {
            bl = false;
        }
        frameSyncModule.syncLimiter(bl);
    }

    private final int effectiveHz() {
        if (((Boolean) autoDetectMonitorHz.getValue()).booleanValue() && !autoDetected) {
            this.detectMonitorHz();
        }
        return Math.max(
                (int) ((Number) targetMonitorHz.getValue()).floatValue(),
                (int) ((Number) minFpsLimit.getValue()).floatValue());
    }

    @Override
    public void onEnable() {
        limiter.setEnabled(true);
        appliedEnabled = true;
    }

    private final void detectMonitorHz() {
        Object object;
        Object object2 = this;
        try {
            object = object2;
            boolean bl = false;
            GLFWVidMode gLFWVidMode = GLFW.glfwGetVideoMode(GLFW.glfwGetPrimaryMonitor());
            object =
                    InlineResult.constructor_impl(
                            gLFWVidMode != null ? gLFWVidMode.refreshRate() : 60);
        } catch (Throwable throwable) {
            object = InlineResult.constructor_impl(ResultKt.createFailure(throwable));
        }
        object2 = object;
        object = 60;
        int n = ((Number) (InlineResult.isFailure_impl(object2) ? object : object2)).intValue();
        targetMonitorHz.setClamped(n);
        autoDetected = true;
    }

    @Override
    public void onDisable() {
        limiter.setEnabled(false);
        appliedEnabled = false;
    }

    private static final Unit _init_$lambda$0(boolean bl) {
        autoDetected = false;
        return Unit.INSTANCE;
    }

    private final void syncLimiter(boolean bl) {
        int n = this.effectiveHz();
        if (bl || n != appliedHz) {
            limiter.setMonitorHz(n);
            appliedHz = n;
        }
        if (bl || this.isEnabled() != appliedEnabled) {
            limiter.setEnabled(this.isEnabled());
            appliedEnabled = this.isEnabled();
        }
    }
}

package kotakbaz.rain.module.modules.hud;

import kotakbaz.rain.account.ProfileBridge;
import kotakbaz.rain.compat.InlineResult;
import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.OverlayRenderEvent;
import kotakbaz.rain.mixin.BossBarHudAccessor;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.module.modules.render.RenderTweaksModule;
import kotakbaz.rain.render.Renderers;
import kotakbaz.rain.render.color.RenderColors;
import kotakbaz.rain.render.font.FontRegistry;
import kotakbaz.rain.render.font.MsdfFont;
import kotakbaz.rain.render.pipeline.ClientRenderPipeline;
import kotakbaz.rain.render.shape.BlurredRectRenderer;
import kotakbaz.rain.setting.ModeSetting;
import kotakbaz.rain.ui.animation.LegacyEasing;
import kotakbaz.rain.ui.animation.ValueAnimation;
import kotakbaz.rain.ui.hud.HudStyle;
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

import net.minecraft.client.gui.hud.BossBarHud;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.Entity;

import org.jetbrains.annotations.NotNull;
import org.joml.Vector4f;

import java.awt.Color;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;

public final class WatermarkModule extends ClientModule {
    @NotNull private static final String USER_ICON = "w";
    private static final long FPS_ANIMATION_MAX_MILLIS = 380L;
    private static final long FPS_ANIMATION_MIN_MILLIS = 150L;
    @NotNull private static final WatermarkModuleBounds currentLogoBounds;
    private static final float BOSS_BAR_START_Y = 12.0f;
    @NotNull private static final String PING_ICON = "k";
    @NotNull private static final WatermarkModuleBounds currentBounds;
    private static final long BOSS_BAR_ANIMATION_MILLIS = 180L;
    @NotNull private static String cachedTimeText;
    @NotNull private static final Lazy roleParts$delegate;
    @NotNull private static final String TIME_ICON = "l";
    @NotNull private static final String CLIENT_ICON = "a";
    @NotNull private static final Vector4f leftLogoRound;
    private static final long FPS_TARGET_REFRESH_MILLIS = 220L;
    private static final int POSITION_CENTER = 0;
    @NotNull public static final WatermarkModule INSTANCE;
    @NotNull private static final String FPS_ICON = "j";
    @NotNull private static final Lazy timeParts$delegate;
    private static final float BOSS_BAR_HEIGHT = 10.0f;
    @NotNull private static final WatermarkModuleWatermarkLayout layout;
    @NotNull private static String cachedPingText;
    private static int cachedPing;
    private static int renderedFps;
    private static final float BOSS_BAR_STEP = 19.0f;
    private static final DateTimeFormatter timeFormatter;
    private static final int POSITION_LEFT = 1;
    private static int cachedFps;
    @NotNull private static final Lazy pingParts$delegate;
    @NotNull private static final Lazy fpsParts$delegate;
    @NotNull private static final Color dividerColor;
    @NotNull private static final ValueAnimation positionAnimation;
    private static final long POSITION_ANIMATION_MILLIS = 240L;
    @NotNull private static final Lazy rightParts$delegate;
    private static long lastFpsTargetRefresh;
    private static boolean fpsAnimationInitialized;
    @NotNull private static final ValueAnimation fpsValueAnimation;
    @NotNull private static final Color normalHeaderColor;
    private static float positionAnimationTarget;
    @NotNull private static final ModeSetting position;
    @NotNull private static final ValueAnimation bossBarOffsetAnimation;
    @NotNull private static final Lazy centerParts$delegate;
    @NotNull private static final Lazy leftParts$delegate;
    @NotNull private static String cachedFpsText;
    private static long cachedMinute;

    private final int getPing() {
        Object object = MinecraftAccess.getMc().player;
        if ((object == null || (object = ((Entity) object).getUuid()) == null)
                && (object = this.sessionUuid()) == null) {
            return -1;
        }
        Object object2 = object;
        Object object3 = MinecraftAccess.getMc().getNetworkHandler();
        return object3 != null
                        && (object3 =
                                        ((ClientPlayNetworkHandler) object3)
                                                .getPlayerListEntry((UUID) object2))
                                != null
                ? RangesKt.coerceAtLeast(((PlayerListEntry) object3).getLatency(), 0)
                : -1;
    }

    private final Color withAlpha(Color color, float f) {
        if (f >= 0.999f) {
            return color;
        }
        return RenderColors.INSTANCE.multiplyAlpha(color, f);
    }

    private final float partWidth(WatermarkModuleWatermarkPart watermarkModuleWatermarkPart) {
        int n = Float.floatToRawIntBits(watermarkModuleWatermarkPart.getSize());
        if (!Intrinsics.areEqual(
                        watermarkModuleWatermarkPart.getMeasuredText(),
                        watermarkModuleWatermarkPart.getText())
                || watermarkModuleWatermarkPart.getMeasuredSizeBits() != n) {
            watermarkModuleWatermarkPart.setMeasuredText(watermarkModuleWatermarkPart.getText());
            watermarkModuleWatermarkPart.setMeasuredSizeBits(n);
            watermarkModuleWatermarkPart.setMeasuredWidth(
                    MsdfFont.getWidth$default(
                            watermarkModuleWatermarkPart.getFont(),
                            watermarkModuleWatermarkPart.getText(),
                            watermarkModuleWatermarkPart.getSize(),
                            0.0f,
                            4,
                            null));
        }
        return watermarkModuleWatermarkPart.getMeasuredWidth();
    }

    private final WatermarkModuleWatermarkPart[] getRightParts() {
        Lazy lazy = rightParts$delegate;
        return (WatermarkModuleWatermarkPart[]) lazy.getValue();
    }

    private final float centeredTopOffset(MsdfFont msdfFont, float f, float f2) {
        return (f2 - msdfFont.getMetrics().getLineHeight() * f) * 0.5f;
    }

    static {
        INSTANCE = new WatermarkModule();
        bossBarOffsetAnimation = new ValueAnimation();
        positionAnimation = new ValueAnimation();
        fpsValueAnimation = new ValueAnimation();
        String[] stringArray = new String[2];
        stringArray[0] = "По центру";
        stringArray[1] = "Слева";
        List<String> list = CollectionsKt.listOf(stringArray);
        stringArray = new String[2];
        stringArray[0] = "center";
        stringArray[1] = "left";
        position =
                ClientModule.mode$default(
                        INSTANCE,
                        "Позиция",
                        list,
                        0,
                        "position",
                        CollectionsKt.listOf(stringArray),
                        4,
                        null);
        leftLogoRound = new Vector4f();
        timeFormatter = DateTimeFormatter.ofPattern("HH:mm");
        dividerColor = new Color(255, 255, 255, 100);
        normalHeaderColor =
                new Color(
                        HudStyle.INSTANCE.getHEADER_COLOR().getRed(),
                        HudStyle.INSTANCE.getHEADER_COLOR().getGreen(),
                        HudStyle.INSTANCE.getHEADER_COLOR().getBlue(),
                        RangesKt.coerceIn(
                                (int)
                                        ((float) HudStyle.INSTANCE.getHEADER_COLOR().getAlpha()
                                                * 0.9f),
                                0,
                                255));
        cachedFps = Integer.MIN_VALUE;
        cachedFpsText = "0";
        renderedFps = Integer.MIN_VALUE;
        cachedPing = Integer.MIN_VALUE;
        cachedPingText = "--";
        cachedMinute = Long.MIN_VALUE;
        cachedTimeText = "--:--";
        positionAnimationTarget = Float.NaN;
        leftParts$delegate =
                LazyKt.lazy(
                        LazyThreadSafetyMode.NONE, WatermarkModule::leftParts_delegate$lambda$0);
        centerParts$delegate =
                LazyKt.lazy(
                        LazyThreadSafetyMode.NONE, WatermarkModule::centerParts_delegate$lambda$0);
        rightParts$delegate =
                LazyKt.lazy(
                        LazyThreadSafetyMode.NONE, WatermarkModule::rightParts_delegate$lambda$0);
        roleParts$delegate =
                LazyKt.lazy(
                        LazyThreadSafetyMode.NONE, WatermarkModule::roleParts_delegate$lambda$0);
        pingParts$delegate =
                LazyKt.lazy(
                        LazyThreadSafetyMode.NONE, WatermarkModule::pingParts_delegate$lambda$0);
        fpsParts$delegate =
                LazyKt.lazy(LazyThreadSafetyMode.NONE, WatermarkModule::fpsParts_delegate$lambda$0);
        timeParts$delegate =
                LazyKt.lazy(
                        LazyThreadSafetyMode.NONE, WatermarkModule::timeParts_delegate$lambda$0);
        layout =
                new WatermarkModuleWatermarkLayout(
                        0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f,
                        0.0f, 0.0f, 16383, null);
        currentBounds = new WatermarkModuleBounds(0.0f, 0.0f, 0.0f, 0.0f);
        currentLogoBounds = new WatermarkModuleBounds(0.0f, 0.0f, 0.0f, 0.0f);
    }

    private final WatermarkModuleWatermarkPart[] getLeftParts() {
        Lazy lazy = leftParts$delegate;
        return (WatermarkModuleWatermarkPart[]) lazy.getValue();
    }

    private final void drawDivider(float f, float f2, float f3, float f4) {
        float f5 = HudStyle.INSTANCE.scaled(1.2f);
        float f6 = f3 / 3.5f;
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(ClientRenderPipeline.HUD_RECT)
                .color(this.withAlpha(dividerColor, f4))
                .mix(HudStyle.INSTANCE.getBLUR_MIX())
                .round(0.0f)
                .draw(f, f2 + f3 / 2.0f - f6 / 2.0f, f5, f6);
    }

    private static final WatermarkModuleWatermarkPart[] roleParts_delegate$lambda$0() {
        WatermarkModuleWatermarkPart[] watermarkModuleWatermarkPartArray =
                new WatermarkModuleWatermarkPart[2];
        watermarkModuleWatermarkPartArray[0] = INSTANCE.getLeftParts()[0];
        watermarkModuleWatermarkPartArray[1] = INSTANCE.getLeftParts()[1];
        return watermarkModuleWatermarkPartArray;
    }

    public final float anchorTopY() {
        return this.animatedTopY();
    }

    private final void refreshFpsText() {
        int n;
        long l = System.currentTimeMillis();
        int n2 = RangesKt.coerceAtLeast(MinecraftAccess.getMc().getCurrentFps(), 0);
        if (!fpsAnimationInitialized) {
            fpsValueAnimation.snap(n2);
            cachedFps = n2;
            fpsAnimationInitialized = true;
            lastFpsTargetRefresh = l;
        } else if (l - lastFpsTargetRefresh >= 220L && n2 != cachedFps) {
            n = RangesKt.coerceAtLeast(MathKt.roundToInt(fpsValueAnimation.get()), 0);
            int n3 = Math.abs(n2 - n);
            long l2 =
                    RangesKt.coerceIn(
                            150L + (long) MathKt.roundToInt((float) n3 * 0.6f), 150L, 380L);
            fpsValueAnimation.run((double) n2, l2, LegacyEasing.SINE_OUT);
            cachedFps = n2;
            lastFpsTargetRefresh = l;
        }
        fpsValueAnimation.update();
        n = RangesKt.coerceAtLeast(MathKt.roundToInt(fpsValueAnimation.get()), 0);
        if (n != renderedFps) {
            renderedFps = n;
            cachedFpsText = String.valueOf(n);
            this.getRightParts()[1].setText(cachedFpsText);
        }
    }

    private final float measure(
            WatermarkModuleWatermarkPart[] watermarkModuleWatermarkPartArray, int n) {
        float f = 0.0f;
        int n2 = n + -1;
        for (int i = 0; i < n; ++i) {
            WatermarkModuleWatermarkPart watermarkModuleWatermarkPart =
                    watermarkModuleWatermarkPartArray[i];
            f += this.partWidth(watermarkModuleWatermarkPart);
            if (i == n2) continue;
            f += watermarkModuleWatermarkPart.getSpacingAfter();
        }
        return f;
    }

    private final float lerp(float f, float f2, float f3) {
        return f + (f2 - f) * f3;
    }

    private final float desiredTopY() {
        float f = HudStyle.INSTANCE.scaled(5.0f);
        if (position.getSelectedIndex() == 1) {
            return f;
        }
        return Math.max(f, this.bossBarBottom() + HudStyle.INSTANCE.scaled(4.0f));
    }

    private static final WatermarkModuleWatermarkPart[] timeParts_delegate$lambda$0() {
        WatermarkModuleWatermarkPart[] watermarkModuleWatermarkPartArray =
                new WatermarkModuleWatermarkPart[2];
        watermarkModuleWatermarkPartArray[0] = INSTANCE.getRightParts()[3];
        watermarkModuleWatermarkPartArray[1] = INSTANCE.getRightParts()[4];
        return watermarkModuleWatermarkPartArray;
    }

    @NotNull
    public final WatermarkModuleBounds currentLogoBounds() {
        WatermarkModuleWatermarkLayout watermarkModuleWatermarkLayout = this.buildLayout();
        currentLogoBounds.setX(watermarkModuleWatermarkLayout.getCenterBackgroundX());
        currentLogoBounds.setY(watermarkModuleWatermarkLayout.getY());
        currentLogoBounds.setWidth(watermarkModuleWatermarkLayout.getCenterWidth());
        currentLogoBounds.setHeight(watermarkModuleWatermarkLayout.getHeight());
        return currentLogoBounds;
    }

    private final float updatePositionProgress() {
        float f = position.getSelectedIndex() == 1 ? 1.0f : 0.0f;
        if (!(Math.abs(positionAnimationTarget) <= Float.MAX_VALUE)) {
            positionAnimation.snap(f);
            positionAnimationTarget = f;
        } else if (!(positionAnimationTarget == f)) {
            positionAnimation.run(f, 240L, LegacyEasing.SINE_OUT);
            positionAnimationTarget = f;
        }
        positionAnimation.update();
        return RangesKt.coerceIn(positionAnimation.get(), 0.0f, 1.0f);
    }

    public static /* synthetic */ float measure$default(
            WatermarkModule watermarkModule,
            WatermarkModuleWatermarkPart[] watermarkModuleWatermarkPartArray,
            int n,
            int n2,
            Object object) {
        if ((n2 & 2) != 0) {
            n = watermarkModuleWatermarkPartArray.length;
        }
        return watermarkModule.measure(watermarkModuleWatermarkPartArray, n);
    }

    private static final WatermarkModuleWatermarkPart[] leftParts_delegate$lambda$0() {
        WatermarkModuleWatermarkPart[] watermarkModuleWatermarkPartArray =
                new WatermarkModuleWatermarkPart[5];
        watermarkModuleWatermarkPartArray[0] =
                new WatermarkModuleWatermarkPart(
                        USER_ICON,
                        FontRegistry.INSTANCE.getICON(),
                        0.0f,
                        HudStyle.INSTANCE.getTITLE_COLOR(),
                        0.0f,
                        0.0f);
        String string = ProfileBridge.getRole();
        Intrinsics.checkNotNullExpressionValue(string, "getRole(...)");
        watermarkModuleWatermarkPartArray[1] =
                new WatermarkModuleWatermarkPart(
                        string,
                        FontRegistry.INSTANCE.getGS_MEDIUM(),
                        0.0f,
                        HudStyle.INSTANCE.getTITLE_COLOR(),
                        0.0f,
                        0.0f);
        watermarkModuleWatermarkPartArray[2] =
                new WatermarkModuleWatermarkPart(
                        PING_ICON,
                        FontRegistry.INSTANCE.getICON(),
                        0.0f,
                        HudStyle.INSTANCE.getTITLE_COLOR(),
                        0.0f,
                        0.0f);
        watermarkModuleWatermarkPartArray[3] =
                new WatermarkModuleWatermarkPart(
                        cachedPingText,
                        FontRegistry.INSTANCE.getGS_MEDIUM(),
                        0.0f,
                        HudStyle.INSTANCE.getTITLE_COLOR(),
                        0.0f,
                        0.0f);
        watermarkModuleWatermarkPartArray[4] =
                new WatermarkModuleWatermarkPart(
                        "ms",
                        FontRegistry.INSTANCE.getGS_REGULAR(),
                        0.0f,
                        HudStyle.INSTANCE.getVALUE_COLOR(),
                        0.0f,
                        0.0f);
        return watermarkModuleWatermarkPartArray;
    }

    private WatermarkModule() {
        super(
                "Watermark",
                ModuleCategories.getHUD(),
                "Отображение полезной информации",
                "WatermarkModule");
    }

    private final UUID sessionUuid() {
        Object object;
        Object object2 = this;
        try {
            object = object2;
            boolean bl = false;
            object =
                    InlineResult.constructor_impl(
                            MinecraftAccess.getMc().getSession().getUuidOrNull());
        } catch (Throwable throwable) {
            object = InlineResult.constructor_impl(ResultKt.createFailure(throwable));
        }
        object2 = object;
        return (UUID) (InlineResult.isFailure_impl(object2) ? null : object2);
    }

    private static final WatermarkModuleWatermarkPart[] pingParts_delegate$lambda$0() {
        WatermarkModuleWatermarkPart[] watermarkModuleWatermarkPartArray =
                new WatermarkModuleWatermarkPart[3];
        watermarkModuleWatermarkPartArray[0] = INSTANCE.getLeftParts()[2];
        watermarkModuleWatermarkPartArray[1] = INSTANCE.getLeftParts()[3];
        watermarkModuleWatermarkPartArray[2] = INSTANCE.getLeftParts()[4];
        return watermarkModuleWatermarkPartArray;
    }

    private final void refreshDynamicText() {
        long l;
        this.refreshFpsText();
        int n = this.getPing();
        if (n != cachedPing) {
            cachedPing = n;
            cachedPingText = n >= 0 ? String.valueOf(n) : "--";
            this.getLeftParts()[3].setText(cachedPingText);
        }
        if ((l = System.currentTimeMillis() / 60000L) != cachedMinute) {
            cachedMinute = l;
            String string = LocalTime.now().format(timeFormatter);
            Intrinsics.checkNotNullExpressionValue(string, "format(...)");
            cachedTimeText = string;
            this.getRightParts()[4].setText(cachedTimeText);
        }
    }

    private static final WatermarkModuleWatermarkPart[] fpsParts_delegate$lambda$0() {
        WatermarkModuleWatermarkPart[] watermarkModuleWatermarkPartArray =
                new WatermarkModuleWatermarkPart[3];
        watermarkModuleWatermarkPartArray[0] = INSTANCE.getRightParts()[0];
        watermarkModuleWatermarkPartArray[1] = INSTANCE.getRightParts()[1];
        watermarkModuleWatermarkPartArray[2] = INSTANCE.getRightParts()[2];
        return watermarkModuleWatermarkPartArray;
    }

    private final WatermarkModuleWatermarkPart[] getTimeParts() {
        Lazy lazy = timeParts$delegate;
        return (WatermarkModuleWatermarkPart[]) lazy.getValue();
    }

    private final WatermarkModuleWatermarkPart[] getFpsParts() {
        Lazy lazy = fpsParts$delegate;
        return (WatermarkModuleWatermarkPart[]) lazy.getValue();
    }

    private final WatermarkModuleWatermarkPart[] getCenterParts() {
        Lazy lazy = centerParts$delegate;
        return (WatermarkModuleWatermarkPart[]) lazy.getValue();
    }

    private final WatermarkModuleWatermarkPart[] getPingParts() {
        Lazy lazy = pingParts$delegate;
        return (WatermarkModuleWatermarkPart[]) lazy.getValue();
    }

    private final void drawParts(
            WatermarkModuleWatermarkPart[] watermarkModuleWatermarkPartArray,
            float f,
            float f2,
            float f3) {
        float f4 = f;
        int n = watermarkModuleWatermarkPartArray.length;
        for (int i = 0; i < n; ++i) {
            WatermarkModuleWatermarkPart watermarkModuleWatermarkPart =
                    watermarkModuleWatermarkPartArray[i];
            MsdfFont.drawText$default(
                    watermarkModuleWatermarkPart.getFont().priority(ClientRenderPipeline.HUD_TEXT),
                    watermarkModuleWatermarkPart.getText(),
                    f4,
                    f2 + watermarkModuleWatermarkPart.getTopOffset(),
                    watermarkModuleWatermarkPart.getSize(),
                    this.withAlpha(watermarkModuleWatermarkPart.getColor(), f3),
                    0.0f,
                    0.0f,
                    0.0f,
                    0,
                    0.0f,
                    992,
                    null);
            f4 += this.partWidth(watermarkModuleWatermarkPart);
            if (i == ArraysKt.getLastIndex(watermarkModuleWatermarkPartArray)) continue;
            f4 += watermarkModuleWatermarkPart.getSpacingAfter();
        }
    }

    @NotNull
    public final WatermarkModuleBounds currentBounds() {
        WatermarkModuleWatermarkLayout watermarkModuleWatermarkLayout = this.buildLayout();
        currentBounds.setX(watermarkModuleWatermarkLayout.getX());
        currentBounds.setY(watermarkModuleWatermarkLayout.getY());
        currentBounds.setWidth(watermarkModuleWatermarkLayout.getWidth());
        currentBounds.setHeight(watermarkModuleWatermarkLayout.getHeight());
        return currentBounds;
    }

    private static final WatermarkModuleWatermarkPart[] rightParts_delegate$lambda$0() {
        WatermarkModuleWatermarkPart[] watermarkModuleWatermarkPartArray =
                new WatermarkModuleWatermarkPart[5];
        watermarkModuleWatermarkPartArray[0] =
                new WatermarkModuleWatermarkPart(
                        FPS_ICON,
                        FontRegistry.INSTANCE.getICON(),
                        0.0f,
                        HudStyle.INSTANCE.getTITLE_COLOR(),
                        0.0f,
                        0.0f);
        watermarkModuleWatermarkPartArray[1] =
                new WatermarkModuleWatermarkPart(
                        cachedFpsText,
                        FontRegistry.INSTANCE.getGS_MEDIUM(),
                        0.0f,
                        HudStyle.INSTANCE.getTITLE_COLOR(),
                        0.0f,
                        0.0f);
        watermarkModuleWatermarkPartArray[2] =
                new WatermarkModuleWatermarkPart(
                        "fps",
                        FontRegistry.INSTANCE.getGS_REGULAR(),
                        0.0f,
                        HudStyle.INSTANCE.getVALUE_COLOR(),
                        0.0f,
                        0.0f);
        watermarkModuleWatermarkPartArray[3] =
                new WatermarkModuleWatermarkPart(
                        TIME_ICON,
                        FontRegistry.INSTANCE.getICON(),
                        0.0f,
                        HudStyle.INSTANCE.getTITLE_COLOR(),
                        0.0f,
                        0.0f);
        watermarkModuleWatermarkPartArray[4] =
                new WatermarkModuleWatermarkPart(
                        cachedTimeText,
                        FontRegistry.INSTANCE.getGS_MEDIUM(),
                        0.0f,
                        HudStyle.INSTANCE.getTITLE_COLOR(),
                        0.0f,
                        0.0f);
        return watermarkModuleWatermarkPartArray;
    }

    private final WatermarkModuleWatermarkLayout buildLayout() {
        this.refreshDynamicText();
        float f = HudStyle.INSTANCE.margin();
        float f2 = HudStyle.INSTANCE.headerTextSize() + f * 2.2f;
        float f3 = this.animatedTopY();
        float f4 = HudStyle.INSTANCE.scaled(7.0f);
        float f5 = HudStyle.INSTANCE.scaled(5.0f);
        float f6 = HudStyle.INSTANCE.scaled(7.0f);
        float f7 = HudStyle.INSTANCE.scaled(12.0f);
        float f8 = f7 * 0.8f;
        float f9 = this.centeredTopOffset(FontRegistry.INSTANCE.getGS_MEDIUM(), f4, f2);
        float f10 =
                this.centeredTopOffset(FontRegistry.INSTANCE.getGS_REGULAR(), f5, f2)
                        + HudStyle.INSTANCE.scaled(1.0f);
        float f11 = this.centeredTopOffset(FontRegistry.INSTANCE.getICON(), f6, f2);
        float f12 = this.centeredTopOffset(FontRegistry.INSTANCE.getICON(), f8, f2);
        this.configurePart(this.getLeftParts()[0], f6, f11, HudStyle.INSTANCE.scaled(3.2f));
        this.configurePart(this.getLeftParts()[1], f4, f9, HudStyle.INSTANCE.scaled(10.0f));
        this.configurePart(this.getLeftParts()[2], f6, f11, HudStyle.INSTANCE.scaled(3.2f));
        this.configurePart(this.getLeftParts()[3], f4, f9, HudStyle.INSTANCE.scaled(0.5f));
        this.configurePart(this.getLeftParts()[4], f5, f10, 0.0f);
        this.configurePart(this.getCenterParts()[0], f8, f12, 0.0f);
        this.configurePart(this.getRightParts()[0], f6, f11, HudStyle.INSTANCE.scaled(3.2f));
        this.configurePart(this.getRightParts()[1], f4, f9, HudStyle.INSTANCE.scaled(0.5f));
        this.configurePart(this.getRightParts()[2], f5, f10, HudStyle.INSTANCE.scaled(10.0f));
        this.configurePart(this.getRightParts()[3], f6, f11, HudStyle.INSTANCE.scaled(3.2f));
        this.configurePart(this.getRightParts()[4], f4, f9, 0.0f);
        float f13 = WatermarkModule.measure$default(this, this.getLeftParts(), 0, 2, null);
        float f14 = WatermarkModule.measure$default(this, this.getRightParts(), 0, 2, null);
        float f15 = WatermarkModule.measure$default(this, this.getCenterParts(), 0, 2, null);
        float f16 = f15 + f * 2.0f;
        float f17 = WatermarkModule.measure$default(this, this.getRoleParts(), 0, 2, null);
        float f18 = WatermarkModule.measure$default(this, this.getPingParts(), 0, 2, null);
        float f19 = WatermarkModule.measure$default(this, this.getFpsParts(), 0, 2, null);
        float f20 = WatermarkModule.measure$default(this, this.getTimeParts(), 0, 2, null);
        float f21 = HudStyle.INSTANCE.scaled(10.0f);
        float f22 = this.updatePositionProgress();
        float f23 = f * 2.0f + f13 + f14 + f16 + f * 4.0f;
        float f24 = f16 + f17 + f19 + f18 + f20 + f21 * 3.0f + f * 3.0f;
        float f25 =
                (float) MinecraftAccess.getMc().getWindow().getScaledWidth() / 2.0f
                        - f16 / 2.0f
                        - f13
                        - f * 3.0f;
        float f26 = HudStyle.INSTANCE.scaled(5.0f);
        float f27 = this.lerp(f25, f26, f22);
        float f28 = this.lerp(f23, f24, f22);
        float f29 = f13 + f * 3.0f;
        float f30 = f27 + this.lerp(f29, 0.0f, f22);
        float f31 = f30 + f16 / 2.0f - f15 / 2.5f;
        layout.setLeftX(f27 + f * 1.5f);
        layout.setRightX(f27 + f29 + f16 + f * 1.5f);
        layout.setRoleX(f27 + f16 + f * 1.5f);
        layout.setFpsX(layout.getRoleX() + f17 + f21);
        layout.setPingX(layout.getFpsX() + f19 + f21);
        layout.setTimeX(layout.getPingX() + f18 + f21);
        layout.setX(f27);
        layout.setY(f3);
        layout.setWidth(f28);
        layout.setHeight(f2);
        layout.setCenterX(f31);
        layout.setCenterBackgroundX(f30);
        layout.setCenterWidth(f16);
        layout.setLeftProgress(f22);
        return layout;
    }

    private final float animatedTopY() {
        float f = HudStyle.INSTANCE.scaled(5.0f);
        float f2 = this.desiredTopY();
        bossBarOffsetAnimation.run(f2, 180L, LegacyEasing.SINE_OUT, true);
        bossBarOffsetAnimation.update();
        return Math.max(f, bossBarOffsetAnimation.get());
    }

    private static final WatermarkModuleWatermarkPart[] centerParts_delegate$lambda$0() {
        WatermarkModuleWatermarkPart[] watermarkModuleWatermarkPartArray =
                new WatermarkModuleWatermarkPart[1];
        watermarkModuleWatermarkPartArray[0] =
                new WatermarkModuleWatermarkPart(
                        CLIENT_ICON,
                        FontRegistry.INSTANCE.getICON(),
                        0.0f,
                        HudStyle.INSTANCE.getTITLE_COLOR(),
                        0.0f,
                        0.0f);
        return watermarkModuleWatermarkPartArray;
    }

    private final WatermarkModuleWatermarkPart[] getRoleParts() {
        Lazy lazy = roleParts$delegate;
        return (WatermarkModuleWatermarkPart[]) lazy.getValue();
    }

    @Subscribe
    public final void onRender(@NotNull OverlayRenderEvent overlayRenderEvent) {
        float f;
        Intrinsics.checkNotNullParameter(overlayRenderEvent, "event");
        WatermarkModuleWatermarkLayout watermarkModuleWatermarkLayout = this.buildLayout();
        float f2 =
                RangesKt.coerceIn(
                        1.0f
                                - InterfaceAnimationModule.INSTANCE.getTabProgress()
                                        * (1.0f - watermarkModuleWatermarkLayout.getLeftProgress()),
                        0.0f,
                        1.0f);
        if (f2 <= 0.0f) {
            return;
        }
        Color color = this.withAlpha(HudStyle.INSTANCE.getPANEL_COLOR(), f2);
        Color color2 =
                f2 >= 0.999f
                        ? normalHeaderColor
                        : this.withAlpha(HudStyle.INSTANCE.getHEADER_COLOR(), f2 * 0.9f);
        HudStyle.INSTANCE.drawGlow(
                watermarkModuleWatermarkLayout.getX(),
                watermarkModuleWatermarkLayout.getY(),
                watermarkModuleWatermarkLayout.getWidth(),
                watermarkModuleWatermarkLayout.getHeight(),
                HudStyle.INSTANCE.scaled(6.0f),
                f2);
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(ClientRenderPipeline.HUD_RECT)
                .color(color)
                .mix(HudStyle.INSTANCE.getBLUR_MIX())
                .round(HudStyle.INSTANCE.scaled(6.0f))
                .draw(
                        watermarkModuleWatermarkLayout.getX(),
                        watermarkModuleWatermarkLayout.getY(),
                        watermarkModuleWatermarkLayout.getWidth(),
                        watermarkModuleWatermarkLayout.getHeight());
        BlurredRectRenderer blurredRectRenderer =
                Renderers.INSTANCE
                        .getBLURRED_RECT()
                        .priority(ClientRenderPipeline.HUD_RECT)
                        .color(color2)
                        .mix(HudStyle.INSTANCE.getBLUR_MIX());
        Vector4f vector4f =
                leftLogoRound.set(
                        HudStyle.INSTANCE.scaled(6.0f)
                                * watermarkModuleWatermarkLayout.getLeftProgress(),
                        0.0f,
                        HudStyle.INSTANCE.scaled(6.0f)
                                * watermarkModuleWatermarkLayout.getLeftProgress(),
                        0.0f);
        Intrinsics.checkNotNullExpressionValue(vector4f, "set(...)");
        blurredRectRenderer
                .round(vector4f)
                .draw(
                        watermarkModuleWatermarkLayout.getCenterBackgroundX(),
                        watermarkModuleWatermarkLayout.getY(),
                        watermarkModuleWatermarkLayout.getCenterWidth(),
                        watermarkModuleWatermarkLayout.getHeight());
        this.drawParts(
                this.getCenterParts(),
                watermarkModuleWatermarkLayout.getCenterX(),
                watermarkModuleWatermarkLayout.getY(),
                f2);
        float f3 = f2 * (1.0f - watermarkModuleWatermarkLayout.getLeftProgress());
        if (f3 > 0.001f) {
            this.drawParts(
                    this.getLeftParts(),
                    watermarkModuleWatermarkLayout.getLeftX(),
                    watermarkModuleWatermarkLayout.getY(),
                    f3);
            this.drawParts(
                    this.getRightParts(),
                    watermarkModuleWatermarkLayout.getRightX(),
                    watermarkModuleWatermarkLayout.getY(),
                    f3);
            f =
                    watermarkModuleWatermarkLayout.getLeftX()
                            + this.measure(this.getLeftParts(), 2)
                            + HudStyle.INSTANCE.scaled(4.5f);
            this.drawDivider(
                    f,
                    watermarkModuleWatermarkLayout.getY(),
                    watermarkModuleWatermarkLayout.getHeight(),
                    f3);
            float f4 =
                    watermarkModuleWatermarkLayout.getRightX()
                            + this.measure(this.getRightParts(), 3)
                            + HudStyle.INSTANCE.scaled(4.5f);
            this.drawDivider(
                    f4,
                    watermarkModuleWatermarkLayout.getY(),
                    watermarkModuleWatermarkLayout.getHeight(),
                    f3);
        }
        if ((f = f2 * watermarkModuleWatermarkLayout.getLeftProgress()) > 0.001f) {
            this.drawParts(
                    this.getRoleParts(),
                    watermarkModuleWatermarkLayout.getRoleX(),
                    watermarkModuleWatermarkLayout.getY(),
                    f);
            this.drawParts(
                    this.getFpsParts(),
                    watermarkModuleWatermarkLayout.getFpsX(),
                    watermarkModuleWatermarkLayout.getY(),
                    f);
            this.drawParts(
                    this.getPingParts(),
                    watermarkModuleWatermarkLayout.getPingX(),
                    watermarkModuleWatermarkLayout.getY(),
                    f);
            this.drawParts(
                    this.getTimeParts(),
                    watermarkModuleWatermarkLayout.getTimeX(),
                    watermarkModuleWatermarkLayout.getY(),
                    f);
            this.drawDivider(
                    watermarkModuleWatermarkLayout.getRoleX()
                            + WatermarkModule.measure$default(this, this.getRoleParts(), 0, 2, null)
                            + HudStyle.INSTANCE.scaled(4.5f),
                    watermarkModuleWatermarkLayout.getY(),
                    watermarkModuleWatermarkLayout.getHeight(),
                    f);
            this.drawDivider(
                    watermarkModuleWatermarkLayout.getFpsX()
                            + WatermarkModule.measure$default(this, this.getFpsParts(), 0, 2, null)
                            + HudStyle.INSTANCE.scaled(4.5f),
                    watermarkModuleWatermarkLayout.getY(),
                    watermarkModuleWatermarkLayout.getHeight(),
                    f);
            this.drawDivider(
                    watermarkModuleWatermarkLayout.getPingX()
                            + WatermarkModule.measure$default(this, this.getPingParts(), 0, 2, null)
                            + HudStyle.INSTANCE.scaled(4.5f),
                    watermarkModuleWatermarkLayout.getY(),
                    watermarkModuleWatermarkLayout.getHeight(),
                    f);
        }
    }

    @Override
    public void onDisable() {
        bossBarOffsetAnimation.snap(this.desiredTopY());
    }

    private final float bossBarBottom() {
        if (RenderTweaksModule.INSTANCE.isEnabled()
                && ((Boolean) RenderTweaksModule.INSTANCE.getNoBossBar().getValue())
                        .booleanValue()) {
            return 0.0f;
        }
        BossBarHud bossBarHud = MinecraftAccess.getMc().inGameHud.getBossBarHud();
        BossBarHudAccessor accessor =
                bossBarHud instanceof BossBarHudAccessor
                        ? (BossBarHudAccessor) ((Object) bossBarHud)
                        : null;
        java.util.Map<?, ?> bossBars;
        if (accessor == null || (bossBars = accessor.rain$getBossBars()) == null) {
            return 0.0f;
        }
        java.util.Map<?, ?> object2 = bossBars;
        if (object2.isEmpty()) {
            return 0.0f;
        }
        int n = this.visibleBossBarCount(object2.size());
        if (n <= 0) {
            return 0.0f;
        }
        return 12.0f + (float) (n + -1) * 19.0f + 10.0f;
    }

    private final void configurePart(
            WatermarkModuleWatermarkPart watermarkModuleWatermarkPart,
            float f,
            float f2,
            float f3) {
        watermarkModuleWatermarkPart.setSize(f);
        watermarkModuleWatermarkPart.setTopOffset(f2);
        watermarkModuleWatermarkPart.setSpacingAfter(f3);
    }

    private final int visibleBossBarCount(int n) {
        int n2;
        if (n <= 0) {
            return 0;
        }
        int n3 = MinecraftAccess.getMc().getWindow().getScaledHeight() / 3;
        int n4 = 12;
        for (n2 = 0; n2 < n; ++n2) {
            if ((n4 += 19) < n3) continue;
            break;
        }
        return n2;
    }

    @Override
    public void onEnable() {
        bossBarOffsetAnimation.snap(this.desiredTopY());
        float f = position.getSelectedIndex() == 1 ? 1.0f : 0.0f;
        positionAnimation.snap(f);
        positionAnimationTarget = f;
        fpsAnimationInitialized = false;
        cachedFps = Integer.MIN_VALUE;
        renderedFps = Integer.MIN_VALUE;
    }
}

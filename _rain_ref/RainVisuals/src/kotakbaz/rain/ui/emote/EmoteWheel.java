package kotakbaz.rain.ui.emote;

import kotakbaz.rain.client.ClickGuiSettings;
import kotakbaz.rain.client.RainClient;
import kotakbaz.rain.config.ClickGuiConfigStore;
import kotakbaz.rain.emote.EmoteController;
import kotakbaz.rain.emote.EmoteWheelGeometry;
import kotakbaz.rain.event.ClientListener;
import kotakbaz.rain.event.EventBus;
import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.OverlayRenderEvent;
import kotakbaz.rain.render.Renderers;
import kotakbaz.rain.render.color.RenderColors;
import kotakbaz.rain.render.font.FontRegistry;
import kotakbaz.rain.render.font.MsdfFont;
import kotakbaz.rain.render.pipeline.ClientRenderPipeline;
import kotakbaz.rain.render.shape.BlurredSectorRenderer;
import kotakbaz.rain.social.emote.EmoteCatalog;
import kotakbaz.rain.ui.animation.AnimationUtil;
import kotakbaz.rain.ui.animation.Easings;
import kotakbaz.rain.ui.animation.easing.FunctionEasingAdapter;
import kotakbaz.rain.ui.animation.easing.StandardDecelerateEasingAdapter;
import kotakbaz.rain.ui.hud.HudStyle;
import kotakbaz.rain.ui.menu.catalog.CatalogPreviewState;
import kotakbaz.rain.ui.menu.component.EmoteSlotComponent;
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.awt.Color;
import java.net.ConnectException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.http.HttpTimeoutException;
import java.util.Iterator;
import java.util.List;

import javax.net.ssl.SSLException;

public final class EmoteWheel extends ClientListener {
    private static final int VISUAL_SLOT_COUNT = 8;
    @NotNull private static final String STOP_HINT_CLOSE_ICON = "i";
    private static final float SLOT_LENGTH = 57.0f;
    private static float lastVisibility;
    private static final float OPEN_DURATION_MS = 230.0f;
    private static boolean crouchWasDown;
    @Nullable private static EmoteWheelRect retryBounds;
    private static final float SLOT_PREVIEW_SIZE = 58.0f;
    private static final float SLOT_CENTER_GAP = 3.0f;
    private static final float STOP_HINT_TEXT_SIZE = 9.0f;
    private static final float STOP_HINT_CLOSE_OFFSET_X = -4.5f;
    private static int hoveredSlot;
    @NotNull private static final String STOP_HINT_TEXT = "Чтобы остановить эмоцию \u2014 присядь";
    private static final float WHEEL_DIAMETER = 64.0f;
    private static final float STOP_HINT_CLOSE_ICON_SIZE = 6.2f;
    private static final float CLOSE_DURATION_MS = 150.0f;
    private static final float SLOT_CLOSED_LENGTH_FACTOR = 0.45f;
    @NotNull public static final EmoteWheel INSTANCE;
    private static boolean cursorWasGrabbed;
    @NotNull private static final AnimationUtil retryHoverAnimation;
    private static final float STOP_HINT_CLOSE_OFFSET_Y = 2.0f;
    private static boolean requestedVisible;
    private static final float STOP_HINT_CLOSE_HIT_SIZE = 14.0f;
    private static final float STOP_HINT_GAP = 5.0f;
    @NotNull private static final AnimationUtil hintCloseHoverAnimation;
    @NotNull private static final AnimationUtil visibilityAnimation;
    private static final float STOP_HINT_OFFSET_X = 4.0f;
    private static boolean activationKeyHeld;

    private final EmoteWheelGeometry geometry(float f, float f2) {
        float f3 = HudStyle.INSTANCE.scale();
        float f4 = f2 + 3.0f * f3;
        float f5 = 57.0f * f3 * (0.45f + f * 0.55f);
        return new EmoteWheelGeometry(f4, f4 + f5, Math.max(8, this.visibleSlotCount()));
    }

    public final boolean handleKeyPress(int n, boolean bl, boolean bl2) {
        if (bl) {
            if (!requestedVisible) {
                return false;
            }
            if (!bl2
                    && n == 0
                    && lastVisibility > 0.05f
                    && this.visibleSlotCount() == 0
                    && !this.catalogLoading()) {
                EmoteWheelRect emoteWheelRect = retryBounds;
                boolean bl3 =
                        emoteWheelRect != null
                                ? emoteWheelRect.contains(this.cursorX(), this.cursorY())
                                : false;
                if (bl3) {
                    if (CatalogPreviewState.INSTANCE.active()) {
                        CatalogPreviewState.INSTANCE.retry();
                    } else {
                        EmoteCatalog.retry();
                    }
                    retryBounds = null;
                    return true;
                }
            }
            if (!bl2 && n == 0 && this.isHintCloseAtCursor(lastVisibility)) {
                ClickGuiConfigStore.INSTANCE.dismissStopHint();
            }
            return true;
        }
        if (n == ClickGuiSettings.INSTANCE.getEmoteWheelKey()) {
            if (bl2) {
                if (!activationKeyHeld) {
                    return requestedVisible;
                }
                activationKeyHeld = false;
                int n2 = this.slotAtCursor(lastVisibility);
                if (n2 >= 0) {
                    EmoteController.playSlot(n2);
                }
                this.closeWheel();
                return true;
            }
            if (activationKeyHeld) {
                return true;
            }
            if (RainClient.INSTANCE.getCustomScreen() != null
                    || MinecraftAccess.getMc().currentScreen != null
                    || MinecraftAccess.getMc().player == null
                    || MinecraftAccess.getMc().world == null) {
                return false;
            }
            activationKeyHeld = true;
            this.openWheel();
            return true;
        }
        return requestedVisible;
    }

    private final boolean isHintCloseAtCursor(float f) {
        if (this.visibleSlotCount() == 0) {
            return false;
        }
        if (f <= 0.05f || !ClickGuiConfigStore.INSTANCE.showStopHint()) {
            return false;
        }
        float f2 = (float) MinecraftAccess.getMc().getWindow().getScaledWidth() * 0.5f;
        float f3 = (float) MinecraftAccess.getMc().getWindow().getScaledHeight() * 0.5f;
        float f4 = EmoteWheel.geometry$default(this, f, 0.0f, 2, null).getOuterRadius();
        float f5 = f3 + f4 + HudStyle.INSTANCE.scaled(14.0f);
        float f6 =
                MsdfFont.getWidth$default(
                        FontRegistry.INSTANCE.getGS_MEDIUM(),
                        STOP_HINT_TEXT,
                        HudStyle.INSTANCE.scaled(9.0f),
                        0.0f,
                        4,
                        null);
        float f7 = FontRegistry.INSTANCE.getGS_MEDIUM().getHeight(HudStyle.INSTANCE.scaled(9.0f));
        float f8 = f6 + HudStyle.INSTANCE.scaled(5.0f) + HudStyle.INSTANCE.scaled(14.0f);
        return new EmoteWheelRect(
                        f2
                                - f8 * 0.5f
                                + HudStyle.INSTANCE.scaled(4.0f)
                                + f6
                                + HudStyle.INSTANCE.scaled(5.0f),
                        f5 + (f7 - HudStyle.INSTANCE.scaled(14.0f)) * 0.5f,
                        HudStyle.INSTANCE.scaled(14.0f),
                        HudStyle.INSTANCE.scaled(14.0f))
                .contains(this.cursorX(), this.cursorY());
    }

    private final void renderStopHint(float f, float f2, float f3, float f4) {
        if (!ClickGuiConfigStore.INSTANCE.showStopHint()) {
            return;
        }
        float f5 = this.geometry(f4, f3).getOuterRadius();
        float f6 = f2 + f5 + HudStyle.INSTANCE.scaled(14.0f);
        float f7 =
                MsdfFont.getWidth$default(
                        FontRegistry.INSTANCE.getGS_MEDIUM(),
                        STOP_HINT_TEXT,
                        HudStyle.INSTANCE.scaled(9.0f),
                        0.0f,
                        4,
                        null);
        float f8 = FontRegistry.INSTANCE.getGS_MEDIUM().getHeight(HudStyle.INSTANCE.scaled(9.0f));
        float f9 =
                MsdfFont.getWidth$default(
                        FontRegistry.INSTANCE.getICON(),
                        STOP_HINT_CLOSE_ICON,
                        HudStyle.INSTANCE.scaled(6.2f),
                        0.0f,
                        4,
                        null);
        float f10 = f7 + HudStyle.INSTANCE.scaled(5.0f) + HudStyle.INSTANCE.scaled(14.0f);
        float f11 = f - f10 * 0.5f + HudStyle.INSTANCE.scaled(4.0f);
        EmoteWheelRect emoteWheelRect =
                new EmoteWheelRect(
                        f11 + f7 + HudStyle.INSTANCE.scaled(5.0f),
                        f6 + (f8 - HudStyle.INSTANCE.scaled(14.0f)) * 0.5f,
                        HudStyle.INSTANCE.scaled(14.0f),
                        HudStyle.INSTANCE.scaled(14.0f));
        boolean bl = requestedVisible && emoteWheelRect.contains(this.cursorX(), this.cursorY());
        Easings easings = Easings.INSTANCE;
        float f12 =
                RangesKt.coerceIn(
                        hintCloseHoverAnimation.animate(
                                bl ? 1.0f : 0.0f,
                                130.0f,
                                new StandardDecelerateEasingAdapter(easings)),
                        0.0f,
                        1.0f);
        float f13 = RangesKt.coerceIn(f4 * f4, 0.0f, 1.0f);
        MsdfFont.drawText$default(
                FontRegistry.INSTANCE.getGS_MEDIUM().priority(ClientRenderPipeline.GUI_TEXT),
                STOP_HINT_TEXT,
                f11,
                f6,
                HudStyle.INSTANCE.scaled(9.0f),
                RenderColors.INSTANCE.setAlpha(HudStyle.INSTANCE.getTITLE_COLOR(), f13),
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
        float f14 =
                emoteWheelRect.getX()
                        + (emoteWheelRect.getWidth() - f9) * 0.5f
                        + HudStyle.INSTANCE.scaled(-4.5f);
        float f15 =
                f6
                        + (f8
                                        - FontRegistry.INSTANCE
                                                .getICON()
                                                .getHeight(HudStyle.INSTANCE.scaled(6.2f)))
                                * 0.5f
                        - HudStyle.INSTANCE.scaled(0.2f)
                        + HudStyle.INSTANCE.scaled(2.0f);
        MsdfFont.drawText$default(
                FontRegistry.INSTANCE.getICON().priority(ClientRenderPipeline.GUI_TEXT),
                STOP_HINT_CLOSE_ICON,
                f14,
                f15,
                HudStyle.INSTANCE.scaled(6.2f),
                RenderColors.INSTANCE.setAlpha(
                        HudStyle.INSTANCE.getICON_COLOR(), f13 * (0.62f + f12 * 0.38f)),
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
    }

    private final float cursorY() {
        return (float)
                (MinecraftAccess.getMc().mouse.getY()
                        / (double) MinecraftAccess.getMc().getWindow().getScaleFactor());
    }

    private final void closeWheel() {
        retryBounds = null;
        requestedVisible = false;
        hoveredSlot = -1;
        activationKeyHeld = false;
        if (cursorWasGrabbed
                && MinecraftAccess.getMc().currentScreen == null
                && MinecraftAccess.getMc().player != null
                && MinecraftAccess.getMc().world != null) {
            MinecraftAccess.getMc().mouse.lockCursor();
        }
        cursorWasGrabbed = false;
    }

    private final boolean catalogLoading() {
        return CatalogPreviewState.INSTANCE.active()
                ? CatalogPreviewState.INSTANCE.loading()
                : EmoteCatalog.isRefreshing();
    }

    public final boolean capturesMouseInput() {
        return requestedVisible;
    }

    private final void openWheel() {
        requestedVisible = true;
        hoveredSlot = -1;
        cursorWasGrabbed = MinecraftAccess.getMc().mouse.isCursorLocked();
        MinecraftAccess.getMc().mouse.unlockCursor();
    }

    @Subscribe
    public final void onOverlayRender(@NotNull OverlayRenderEvent overlayRenderEvent) {
        float f;
        boolean bl;
        Intrinsics.checkNotNullParameter(overlayRenderEvent, "event");
        boolean bl2 =
                bl =
                        MinecraftAccess.getMc().player != null
                                && MinecraftAccess.getMc().options.sneakKey.isPressed();
        if (bl && !crouchWasDown) {
            EmoteController.stopActiveEmote();
        }
        crouchWasDown = bl;
        if (MinecraftAccess.getMc().currentScreen != null
                || MinecraftAccess.getMc().player == null
                || MinecraftAccess.getMc().world == null) {
            this.closeWheel();
        } else {
            EmoteController.warmUp();
        }
        float f2 = requestedVisible ? 1.0f : 0.0f;
        float f3 = requestedVisible ? 230.0f : 150.0f;
        KFunction kFunction =
                requestedVisible
                        ? (KFunction) new EmoteWheelEmphasizedDecelerateAdapter(Easings.INSTANCE)
                        : (KFunction) new EmoteSlotComponent(Easings.INSTANCE);
        lastVisibility =
                f =
                        visibilityAnimation.animate(
                                f2,
                                f3,
                                new FunctionEasingAdapter((Function1) ((Object) kFunction)));
        if (f <= 0.002f) {
            return;
        }
        hoveredSlot = requestedVisible ? this.slotAtCursor(f) : -1;
        this.renderWheel(f, hoveredSlot);
    }

    private final int visibleSlotCount() {
        return CatalogPreviewState.INSTANCE.active() ? 0 : EmoteController.slotCount();
    }

    private EmoteWheel() {
        super();
    }

    private final int slotAtCursor(float f) {
        int n = this.visibleSlotCount();
        if (f <= 0.05f || n <= 0) {
            return -1;
        }
        float f2 = (float) MinecraftAccess.getMc().getWindow().getScaledWidth() * 0.5f;
        float f3 = (float) MinecraftAccess.getMc().getWindow().getScaledHeight() * 0.5f;
        float f4 =
                (float)
                        (MinecraftAccess.getMc().mouse.getX()
                                / (double) MinecraftAccess.getMc().getWindow().getScaleFactor());
        float f5 =
                (float)
                        (MinecraftAccess.getMc().mouse.getY()
                                / (double) MinecraftAccess.getMc().getWindow().getScaleFactor());
        return EmoteWheel.geometry$default(this, f, 0.0f, 2, null).slotAt(f4 - f2, f5 - f3, n);
    }

    public static /* synthetic */ EmoteWheelGeometry geometry$default(
            EmoteWheel emoteWheel, float f, float f2, int n, Object object) {
        if ((n & 2) != 0) {
            f2 = 64.0f * (0.78f + f * 0.22f) * 0.5f * HudStyle.INSTANCE.scale();
        }
        return emoteWheel.geometry(f, f2);
    }

    private final void renderCatalogStatus(float f, float f2, float f3, float f4) {
        List<String> list;
        boolean bl;
        List<String> list2;
        block13:
        {
            boolean bl3;
            List<String> list3;
            String[] statusLines;
            Throwable throwable;
            boolean bl4 = this.catalogLoading();
            Throwable throwable2 =
                    throwable =
                            CatalogPreviewState.INSTANCE.active()
                                    ? CatalogPreviewState.INSTANCE.error()
                                    : EmoteCatalog.lastError();
            float f5 =
                    bl4
                            ? 0.82f
                                    + 0.18f
                                            * (float)
                                                    Math.cos(
                                                            (double)
                                                                            (System.nanoTime()
                                                                                    % 1600000000L)
                                                                    / 1.6E9
                                                                    * Math.PI
                                                                    * (double) 2)
                            : 1.0f;
            if (bl4) {
                statusLines = new String[] {"Загружаем", "эмоции\u2026"};
                list3 = CollectionsKt.listOf(statusLines);
            } else if (throwable != null) {
                statusLines = new String[] {"Не удалось", "загрузить эмоции"};
                list3 = CollectionsKt.listOf(statusLines);
            } else {
                statusLines = new String[] {"Эмоций", "пока нет"};
                list3 = CollectionsKt.listOf(statusLines);
            }
            List<String> list4 = list3;
            Iterable<String> statusIterable = list4;
            boolean bl5 = false;
            int n = 0;
            Iterator statusIterator = statusIterable.iterator();
            while (statusIterator.hasNext()) {
                int n2;
                Object t = statusIterator.next();
                if ((n2 = n++) < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String string = (String) t;
                int n3 = n2;
                bl3 = false;
                MsdfFont.drawCenteredText$default(
                        FontRegistry.INSTANCE
                                .getGS_MEDIUM()
                                .priority(ClientRenderPipeline.GUI_TEXT),
                        string,
                        f,
                        f2 + HudStyle.INSTANCE.scaled(-17.0f + (float) n3 * 9.0f),
                        HudStyle.INSTANCE.scaled(6.5f),
                        RenderColors.INSTANCE.setAlpha(HudStyle.INSTANCE.getTITLE_COLOR(), f4 * f5),
                        0.0f,
                        32,
                        null);
            }
            EmoteWheelRect statusBounds =
                    new EmoteWheelRect(
                            f - HudStyle.INSTANCE.scaled(25.0f),
                            f2 + HudStyle.INSTANCE.scaled(7.0f),
                            HudStyle.INSTANCE.scaled(50.0f),
                            HudStyle.INSTANCE.scaled(14.0f));
            if (!bl4) {
                retryBounds = statusBounds;
            }
            float f6 =
                    RangesKt.coerceIn(
                            retryHoverAnimation.animate(
                                    !bl4
                                                    && requestedVisible
                                                    && statusBounds.contains(
                                                            this.cursorX(), this.cursorY())
                                            ? 1.0f
                                            : 0.0f,
                                    150.0f,
                                    new StandardDecelerateEasingAdapter(Easings.INSTANCE)),
                            0.0f,
                            1.0f);
            Renderers.INSTANCE
                    .getBLURRED_RECT()
                    .priority(ClientRenderPipeline.GUI_RECT)
                    .color(
                            RenderColors.INSTANCE.setAlpha(
                                    HudStyle.INSTANCE.getPANEL_COLOR(), f4 * (0.75f + f6 * 0.2f)))
                    .round(HudStyle.INSTANCE.scaled(3.0f))
                    .mix(HudStyle.INSTANCE.getBLUR_MIX())
                    .border(
                            HudStyle.INSTANCE.scaled(1.0f),
                            RenderColors.INSTANCE.setAlpha(
                                    HudStyle.INSTANCE.getTITLE_COLOR(), f4 * (0.18f + f6 * 0.2f)))
                    .draw(
                            statusBounds.getX(),
                            statusBounds.getY(),
                            statusBounds.getWidth(),
                            statusBounds.getHeight());
            MsdfFont.drawCenteredText$default(
                    FontRegistry.INSTANCE.getGS_MEDIUM().priority(ClientRenderPipeline.GUI_TEXT),
                    bl4 ? "Загрузка\u2026" : "Повторить",
                    f,
                    statusBounds.getY() + HudStyle.INSTANCE.scaled(3.0f),
                    HudStyle.INSTANCE.scaled(6.0f),
                    RenderColors.INSTANCE.setAlpha(
                            HudStyle.INSTANCE.getTITLE_COLOR(), f4 * f5 * (bl4 ? 0.55f : 0.9f)),
                    0.0f,
                    32,
                    null);
            if (bl4 || throwable == null) {
                return;
            }
            kotlin.sequences.Sequence<Throwable> errorCauses =
                    SequencesKt.take(
                            SequencesKt.generateSequence(
                                    throwable,
                                    (Function1<Throwable, Throwable>)
                                            EmoteWheel::renderCatalogStatus$lambda$1),
                            16);
            boolean bl6 = false;
            Iterator causeIterator = errorCauses.iterator();
            while (causeIterator.hasNext()) {
                Object causeValue = causeIterator.next();
                Throwable throwable3 = (Throwable) causeValue;
                bl3 = false;
                if (!(throwable3 instanceof ConnectException
                        || throwable3 instanceof UnknownHostException
                        || throwable3 instanceof HttpTimeoutException
                        || throwable3 instanceof SocketException
                        || throwable3 instanceof SSLException)) continue;
                bl = true;
                break block13;
            }
            bl = false;
        }
        if (bl) {
            String[] stringArray =
                    new String[] {
                        "Зайдите в одиночный мир, включите VPN и нажмите \u00abПовторить\u00bb.",
                        "Включение VPN на сервере может отключить вас от него."
                    };
            list = CollectionsKt.listOf(stringArray);
        } else {
            list =
                    CollectionsKt.listOf(
                            "Не удалось получить или проверить эмоции. Повторите загрузку.");
        }
        list2 = list;
        float f7 = f2 + this.geometry(f4, f3).getOuterRadius() + HudStyle.INSTANCE.scaled(12.0f);
        Iterable iterable = list2;
        boolean bl7 = false;
        int n = 0;
        Iterator iterator2 = iterable.iterator();
        while (iterator2.hasNext()) {
            int n4;
            Object t = iterator2.next();
            if ((n4 = n++) < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String string = (String) t;
            int n5 = n4;
            boolean bl8 = false;
            float f8 = HudStyle.INSTANCE.scaled(7.0f);
            float f9 =
                    Math.min(
                            f8,
                            f8
                                    * RangesKt.coerceAtLeast(
                                            (float)
                                                            MinecraftAccess.getMc()
                                                                    .getWindow()
                                                                    .getScaledWidth()
                                                    - 16.0f,
                                            1.0f)
                                    / RangesKt.coerceAtLeast(
                                            MsdfFont.getWidth$default(
                                                    FontRegistry.INSTANCE.getGS_MEDIUM(),
                                                    string,
                                                    f8,
                                                    0.0f,
                                                    4,
                                                    null),
                                            1.0f));
            MsdfFont.drawCenteredText$default(
                    FontRegistry.INSTANCE.getGS_MEDIUM().priority(ClientRenderPipeline.GUI_TEXT),
                    string,
                    f,
                    f7 + (float) n5 * HudStyle.INSTANCE.scaled(10.0f),
                    f9,
                    RenderColors.INSTANCE.setAlpha(HudStyle.INSTANCE.getVALUE_COLOR(), f4 * 0.85f),
                    0.0f,
                    32,
                    null);
        }
    }

    public final boolean shouldHideCrosshair() {
        return requestedVisible || lastVisibility > 0.002f;
    }

    private final void renderWheel(float f, int n) {
        float f2 = (float) MinecraftAccess.getMc().getWindow().getScaledWidth() * 0.5f;
        float f3 = (float) MinecraftAccess.getMc().getWindow().getScaledHeight() * 0.5f;
        float f4 = RangesKt.coerceIn(f, 0.0f, 1.0f);
        float f5 = 64.0f * (0.78f + f4 * 0.22f) * 0.5f * HudStyle.INSTANCE.scale();
        retryBounds = null;
        if (this.visibleSlotCount() == 0) {
            this.renderCatalogStatus(f2, f3, f5, f4);
        } else {
            this.renderSlots(f2, f3, f5, f4, n);
            this.renderStopHint(f2, f3, f5, f4);
        }
    }

    private final float cursorX() {
        return (float)
                (MinecraftAccess.getMc().mouse.getX()
                        / (double) MinecraftAccess.getMc().getWindow().getScaleFactor());
    }

    static {
        INSTANCE = new EmoteWheel();
        visibilityAnimation = new AnimationUtil(0.0f, 1, null);
        hoveredSlot = -1;
        hintCloseHoverAnimation = new AnimationUtil(0.0f, 1, null);
        retryHoverAnimation = new AnimationUtil(0.0f, 1, null);
    }

    private final void renderSlots(float f, float f2, float f3, float f4, int n) {
        EmoteController.beginFrame();
        EmoteWheelGeometry emoteWheelGeometry = this.geometry(f4, f3);
        int n2 = emoteWheelGeometry.getSlotCount();
        float f5 = emoteWheelGeometry.getInnerRadius();
        float f6 = emoteWheelGeometry.getOuterRadius();
        float f7 = f5 + (f6 - f5) * 0.56f;
        float f8 = emoteWheelGeometry.getInnerHalfAngle();
        float f9 = emoteWheelGeometry.getOuterHalfAngle();
        Color color = RenderColors.INSTANCE.setAlpha(HudStyle.INSTANCE.getPANEL_COLOR(), f4);
        Color color2 =
                RenderColors.INSTANCE.setAlpha(
                        RenderColors.INSTANCE.interpolateColor(
                                HudStyle.INSTANCE.getPANEL_COLOR(),
                                HudStyle.INSTANCE.getTITLE_COLOR(),
                                0.08f),
                        f4);
        float f10 = HudStyle.INSTANCE.getBLUR_MIX();
        for (int i = 0; i < n2; ++i) {
            int n3 = i;
            boolean bl = false;
            double d = emoteWheelGeometry.angle(n3);
            BlurredSectorRenderer.drawSector$default(
                    Renderers.INSTANCE.getBLURRED_POLYGON().priority(ClientRenderPipeline.GUI_RECT),
                    f,
                    f2,
                    f5,
                    f6,
                    (float) Math.cos(d),
                    (float) Math.sin(d),
                    f8,
                    f9,
                    n3 == n ? color2 : color,
                    f10,
                    0.0f,
                    0.0f,
                    3072,
                    null);
            if (CatalogPreviewState.INSTANCE.active()) continue;
            EmoteController.drawSlot(
                    n3,
                    f + (float) Math.cos(d) * f7,
                    f2 + (float) Math.sin(d) * f7,
                    58.0f * HudStyle.INSTANCE.scale(),
                    58.0f * HudStyle.INSTANCE.scale(),
                    f,
                    f2,
                    f5,
                    f6,
                    (float) Math.cos(d),
                    (float) Math.sin(d),
                    f8,
                    f9,
                    f4);
        }
        if (n >= 0) {
            String string = EmoteController.slotName(n);
            Intrinsics.checkNotNull(string);
            if (!StringsKt.isBlank(string)) {
                MsdfFont.drawCenteredText$default(
                        FontRegistry.INSTANCE
                                .getGS_MEDIUM()
                                .priority(ClientRenderPipeline.GUI_TEXT),
                        string,
                        f,
                        f2 - f6 - HudStyle.INSTANCE.scaled(22.0f),
                        HudStyle.INSTANCE.scaled(13.0f),
                        RenderColors.INSTANCE.setAlpha(HudStyle.INSTANCE.getTITLE_COLOR(), f4),
                        0.0f,
                        32,
                        null);
            }
        }
    }

    @Override
    public void init() {
        EventBus.INSTANCE.register(this);
    }

    private static final Throwable renderCatalogStatus$lambda$1(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "it");
        return throwable.getCause();
    }
}

package kotakbaz.rain.module.modules.hud;

import com.mojang.blaze3d.textures.GpuTexture;

import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.OverlayRenderEvent;
import kotakbaz.rain.integration.MediaPlayerTracker;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.render.Renderers;
import kotakbaz.rain.render.color.RenderColors;
import kotakbaz.rain.render.font.FontRegistry;
import kotakbaz.rain.render.font.MsdfFont;
import kotakbaz.rain.render.pipeline.ClientRenderPipeline;
import kotakbaz.rain.render.shape.TextureRectRenderer;
import kotakbaz.rain.render.state.ScissorState;
import kotakbaz.rain.setting.ModeSetting;
import kotakbaz.rain.ui.animation.LegacyEasing;
import kotakbaz.rain.ui.animation.ScrollingText;
import kotakbaz.rain.ui.animation.ValueAnimation;
import kotakbaz.rain.ui.hud.DraggableElement;
import kotakbaz.rain.ui.hud.HudStyle;
import kotakbaz.rain.util.MinecraftAccess;
import kotakbaz.rain.util.entity.EntityUtils;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.GlTexture;
import net.minecraft.util.Identifier;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector4f;

import java.awt.Color;
import java.util.List;

public final class MediaPlayerInfoModule extends ClientModule {
    @NotNull private static final Color inactiveBarsTrackColor;
    @NotNull private static final Vector4f drawerRound;
    @NotNull private static final MediaPlayerInfoModuleClickBounds previousControlBounds;
    @NotNull private static final Color playingBarsTrackColor;
    @NotNull private static final ValueAnimation chatDrawerAnimation;
    @NotNull private static final Color inactiveArtistColor;
    @NotNull private static final ModeSetting mode;
    private static final int MODE_STATIC = 1;
    @NotNull private static final Vector4f artworkRound;
    private static boolean controlBoundsActive;
    @NotNull private static final Color inactiveBarsColor;
    @NotNull private static String cachedRemainingText;
    @NotNull private static final Color inactiveTitleColor;
    private static final long CHAT_DRAWER_ANIMATION_MILLIS = 180L;
    @NotNull private static final MediaPlayerInfoModuleClickBounds nextControlBounds;
    @NotNull private static final Vector4f glowRound;
    @NotNull private static final Vector4f topPanelRound;
    @NotNull private static final MediaPlayerInfoModuleHudPosition hudPosition;
    @NotNull private static final ScrollingText titleScroller;
    @NotNull private static final DraggableElement draggable;
    @NotNull private static final MediaPlayerInfoModuleClickBounds playPauseControlBounds;
    @NotNull public static final MediaPlayerInfoModule INSTANCE;
    @NotNull private static final MediaPlayerInfoModuleBounds renderedBounds;
    private static final long REFRESH_INTERVAL_MS = 400L;
    private static long lastRefreshAt;
    @NotNull private static final ScrollingText artistScroller;
    private static final int MODE_FREE = 0;
    private static long cachedRemainingSeconds;

    private final void renderHud(boolean bl) {
        boolean bl2;
        float f = HudStyle.INSTANCE.margin();
        float f2 = HudStyle.INSTANCE.scaled(111.0f);
        float f3 = HudStyle.INSTANCE.headerTextSize() + f * 2.2f;
        float f4 = this.tabAlpha();
        if (f4 <= 0.0f) {
            this.clearControlBounds();
            draggable.setWidth(0.0f);
            draggable.setHeight(0.0f);
            renderedBounds.clear();
            return;
        }
        MediaPlayerInfoModuleHudPosition mediaPlayerInfoModuleHudPosition =
                this.resolvePosition(f2, f3);
        float f5 = mediaPlayerInfoModuleHudPosition.getX();
        float f6 = mediaPlayerInfoModuleHudPosition.getY();
        float f7 = this.currentDrawerProgress(bl);
        float f8 = HudStyle.INSTANCE.scaled(6.0f);
        topPanelRound.set(f8, f8, f8 * (1.0f - f7), f8 * (1.0f - f7));
        float f9 = HudStyle.INSTANCE.scaled(4.0f);
        float f10 = HudStyle.INSTANCE.scaled(2.0f);
        float f11 = f3 + f9 + f10;
        float f12 = f3 + RangesKt.coerceAtLeast(f11 - f9 - f10, 0.0f) * f7;
        renderedBounds.set(f5, f6, f2, f12);
        float f13 = f3 - f * 1.45f;
        float f14 = HudStyle.INSTANCE.scaled(5.0f);
        float f15 = f5 + f / 1.5f;
        float f16 = f6 + (f3 - f13) / 2.0f;
        float f17 = HudStyle.INSTANCE.scaled(18.0f);
        float f18 = HudStyle.INSTANCE.scaled(1.8f);
        float f19 = HudStyle.INSTANCE.scaled(2.0f);
        float f20 = f13 - f / 2.0f;
        float f21 = HudStyle.INSTANCE.scaled(2.2f);
        float f22 = HudStyle.INSTANCE.scaled(6.0f);
        float f23 = HudStyle.INSTANCE.scaled(6.0f);
        float f24 = f15 + f13 + f14;
        float f25 = f5 + f2 - f17 - HudStyle.INSTANCE.scaled(5.0f);
        float f26 = RangesKt.coerceAtLeast(f25 - f24, HudStyle.INSTANCE.scaled(20.0f));
        boolean bl3 = MediaPlayerTracker.getPlaing();
        Color color =
                this.withAlpha(bl3 ? HudStyle.INSTANCE.getTITLE_COLOR() : inactiveTitleColor, f4);
        Color color2 =
                this.withAlpha(bl3 ? HudStyle.INSTANCE.getVALUE_COLOR() : inactiveArtistColor, f4);
        String string = this.currentArtist();
        float f27 = StringsKt.isBlank(string) ? 0.0f : f / 1.5f;
        String string2 = this.currentTitle();
        MsdfFont msdfFont =
                FontRegistry.INSTANCE.getGS_MEDIUM().priority(ClientRenderPipeline.HUD_TEXT);
        MsdfFont msdfFont2 =
                FontRegistry.INSTANCE.getGS_REGULAR().priority(ClientRenderPipeline.HUD_TEXT);
        float f28 = RangesKt.coerceAtLeast(f26 - f27, 0.0f);
        float f29 = f28 / 2.0f;
        float f30 = MsdfFont.getWidth$default(msdfFont, string2, f22, 0.0f, 4, null);
        float f31 =
                StringsKt.isBlank(string)
                        ? 0.0f
                        : MsdfFont.getWidth$default(msdfFont2, string, f23, 0.0f, 4, null);
        boolean bl4 = f30 > f29;
        boolean bl5 = f31 > f29;
        float f32 =
                RangesKt.coerceAtMost(
                        StringsKt.isBlank(string)
                                ? f26
                                : (bl4 && bl5
                                        ? f29
                                        : (f31 <= 0.0f
                                                ? f26
                                                : (bl4
                                                        ? RangesKt.coerceAtLeast(
                                                                f28 - f31,
                                                                HudStyle.INSTANCE.scaled(12.0f))
                                                        : RangesKt.coerceAtLeast(
                                                                f30,
                                                                HudStyle.INSTANCE.scaled(12.0f))))),
                        f26);
        float f33 =
                f6
                        + this.centeredTopOffset(FontRegistry.INSTANCE.getGS_MEDIUM(), f22, f3)
                        - HudStyle.INSTANCE.scaled(0.1f);
        float f34 = f6 + this.centeredTopOffset(FontRegistry.INSTANCE.getGS_REGULAR(), f23, f3);
        this.clearControlBounds();
        float f35 = RangesKt.coerceAtLeast(f11 * f7 - f9 - f10, 0.0f);
        float f36 =
                f8
                        + (HudStyle.INSTANCE.scaled(5.0f) - f8)
                                * RangesKt.coerceIn(f35 / f8, 0.0f, 1.0f);
        glowRound.set(f8, f8, f36, f36);
        HudStyle.INSTANCE.drawGlow(f5, f6, f2, f3 + f35, glowRound, f4);
        if (f7 > 0.001f) {
            this.renderChatDrawer(f5, f6, f2, f3, f11, f9, f10, f7, f4, bl3);
        }
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(ClientRenderPipeline.HUD_RECT)
                .color(this.withAlpha(HudStyle.INSTANCE.getPANEL_COLOR(), f4))
                .mix(HudStyle.INSTANCE.getBLUR_MIX())
                .round(topPanelRound)
                .draw(f5, f6, f2, f3);
        this.drawArtwork(f15, f16, f13, f4);
        boolean bl6 = bl2 = f30 <= f32;
        if (bl2) {
            MsdfFont.drawText$default(
                    msdfFont, string2, f24, f33, f22, color, 0.0f, 0.0f, 0.0f, 0, 0.0f, 992, null);
        } else {
            ScrollingText.draw$default(
                    titleScroller,
                    msdfFont,
                    string2,
                    f24,
                    f33,
                    f22,
                    color,
                    f32,
                    true,
                    0.0f,
                    256,
                    null);
        }
        if (!StringsKt.isBlank(string)) {
            float f37 = bl2 ? f24 + f30 + f27 : f24 + f32 + f27;
            float f38 = RangesKt.coerceAtLeast(f25 - f37, 0.0f);
            ScrollingText.draw$default(
                    artistScroller,
                    msdfFont2,
                    string,
                    f37,
                    f34,
                    f23,
                    color2,
                    f38,
                    true,
                    0.0f,
                    256,
                    null);
        }
        this.drawBars(f5 + f2 - f17, f16 + f / 4.0f, f19, f18, f21, f20, f4, bl3);
        if (mode.getSelectedIndex() == 0) {
            draggable.setWidth(f2);
            draggable.setHeight(f3 + RangesKt.coerceAtLeast(f11 - f9 - f10, 0.0f) * f7);
        } else {
            draggable.setWidth(0.0f);
            draggable.setHeight(0.0f);
        }
    }

    private final void maybeRefreshTrackInfo(boolean bl) {
        long l = System.currentTimeMillis();
        if (!bl && l - lastRefreshAt < 400L) {
            return;
        }
        lastRefreshAt = l;
        MediaPlayerTracker.updateTrackInfo();
    }

    @Subscribe
    public final void onOverlayRender(@NotNull OverlayRenderEvent overlayRenderEvent) {
        Intrinsics.checkNotNullParameter(overlayRenderEvent, "event");
        MediaPlayerInfoModule.maybeRefreshTrackInfo$default(this, false, 1, null);
        boolean bl = MinecraftAccess.getMc().currentScreen instanceof ChatScreen;
        if (MinecraftAccess.getMc().player == null && !bl) {
            draggable.setWidth(0.0f);
            draggable.setHeight(0.0f);
            renderedBounds.clear();
            return;
        }
        this.renderHud(bl);
    }

    private final String sanitize(String string, String string2) {
        if (string == null) {
            return string2;
        }
        if (StringsKt.isBlank(string)) {
            return string2;
        }
        if (StringsKt.equals(string, "null", true)) {
            return string2;
        }
        return string;
    }

    @Override
    public void onEnable() {
        this.maybeRefreshTrackInfo(true);
        chatDrawerAnimation.snap(
                MinecraftAccess.getMc().currentScreen instanceof ChatScreen ? 1.0 : 0.0);
    }

    private final String currentTitle() {
        return this.sanitize(MediaPlayerTracker.getTrackTitle(), "Нет трека");
    }

    private final float currentDrawerProgress(boolean bl) {
        chatDrawerAnimation.run(bl ? 1.0 : 0.0, 180L, LegacyEasing.SINE_OUT, true);
        chatDrawerAnimation.update();
        return RangesKt.coerceIn(chatDrawerAnimation.get(), 0.0f, 1.0f);
    }

    private final String remainingTimeText() {
        long l;
        long l2 = RangesKt.coerceAtLeast(MediaPlayerTracker.getDuration(), 0L);
        long l3 =
                RangesKt.coerceAtLeast(
                        l2 - (l = RangesKt.coerceAtLeast(MediaPlayerTracker.getPosition(), 0L)),
                        0L);
        if (l3 != cachedRemainingSeconds) {
            cachedRemainingSeconds = l3;
            cachedRemainingText = "-" + this.formatTrackTime(l3);
        }
        return cachedRemainingText;
    }

    private final float animatedEnergy(double d, int n) {
        double d2 = Math.sin(d * 6.2 + (double) n * 0.9);
        double d3 = Math.sin(d * 9.4 + (double) n * 1.7 + 1.3);
        double d4 = Math.sin(d * 12.8 + (double) n * 2.1 + 2.6);
        double d5 = Math.abs(d2 * 0.55 + d3 * 0.3 + d4 * 0.15);
        return RangesKt.coerceIn((float) (0.18 + d5 * 0.82), 0.0f, 1.0f);
    }

    public final boolean onChatClick(int n, int n2, int n3) {
        if (n3 != 0) {
            return false;
        }
        if (!this.isEnabled()) {
            return false;
        }
        if (!(MinecraftAccess.getMc().currentScreen instanceof ChatScreen)) {
            return false;
        }
        float f = n;
        float f2 = n2;
        if (controlBoundsActive && previousControlBounds.contains(f, f2)) {
            MediaPlayerTracker.previousTrack();
            return true;
        }
        if (controlBoundsActive && playPauseControlBounds.contains(f, f2)) {
            MediaPlayerTracker.playpauseTrack();
            return true;
        }
        if (controlBoundsActive && nextControlBounds.contains(f, f2)) {
            MediaPlayerTracker.nextTrack();
            return true;
        }
        return false;
    }

    @Override
    public void onDisable() {
        draggable.setWidth(0.0f);
        draggable.setHeight(0.0f);
        renderedBounds.clear();
        chatDrawerAnimation.snap(0.0);
        this.clearControlBounds();
    }

    private final MediaPlayerInfoModuleHudPosition resolvePosition(float f, float f2) {
        if (mode.getSelectedIndex() != 1) {
            hudPosition.setX(draggable.getX());
            hudPosition.setY(draggable.getY());
            return hudPosition;
        }
        float f3 = MinecraftAccess.getMc().getWindow().getScaledWidth();
        float f4 = MinecraftAccess.getMc().getWindow().getScaledHeight();
        float f5 = 3.0f;
        float f6 = 3.0f;
        float f7 = RangesKt.coerceAtLeast(f3 - f - f5, f5);
        float f8 = RangesKt.coerceAtLeast(f4 - f2 - f6, f6);
        if (WatermarkModule.INSTANCE.isEnabled()) {
            WatermarkModuleBounds watermarkModuleBounds =
                    WatermarkModule.INSTANCE.currentLogoBounds();
            hudPosition.setX(
                    RangesKt.coerceIn(watermarkModuleBounds.getCenterX() - f / 2.0f, f5, f7));
            hudPosition.setY(
                    RangesKt.coerceIn(
                            watermarkModuleBounds.getY()
                                    + watermarkModuleBounds.getHeight()
                                    + HudStyle.INSTANCE.scaled(4.0f),
                            f6,
                            f8));
        } else {
            hudPosition.setX(RangesKt.coerceIn((f3 - f) / 2.0f, f5, f7));
            hudPosition.setY(RangesKt.coerceIn(WatermarkModule.INSTANCE.anchorTopY(), f6, f8));
        }
        return hudPosition;
    }

    private final void clearControlBounds() {
        controlBoundsActive = false;
    }

    private final String currentArtist() {
        return this.sanitize(MediaPlayerTracker.getArtist(), "Медиа сессия неактивна");
    }

    @Nullable
    public final MediaPlayerInfoModuleBounds attachedBounds() {
        if (!this.isEnabled()
                || mode.getSelectedIndex() != 1
                || renderedBounds.getHeight() <= 0.0f) {
            return null;
        }
        return renderedBounds;
    }

    private final String formatTrackTime(long l) {
        long l2 = l / 60L;
        long l3 = l % 60L;
        return l2 + ":" + (l3 < 10L ? "0" : "") + l3;
    }

    private MediaPlayerInfoModule() {
        super(
                "MediaPlayerInfo",
                ModuleCategories.getHUD(),
                "Отображает инфо от играющей песне",
                "MediaPlayerInfoModule");
    }

    private final void drawBars(
            float f, float f2, float f3, float f4, float f5, float f6, float f7, boolean bl) {
        double d = (double) System.nanoTime() / 1.0E9;
        Color color =
                this.withAlpha(bl ? HudStyle.INSTANCE.getTITLE_COLOR() : inactiveBarsColor, f7);
        Color color2 = this.withAlpha(bl ? playingBarsTrackColor : inactiveBarsTrackColor, f7);
        for (int i = 0; i < 5; ++i) {
            float f8 = bl ? this.animatedEnergy(d, i) : 0.18f + (float) i * 0.03f;
            float f9 = f5 + (f6 - f5) * f8;
            float f10 = f + (float) i * f3;
            float f11 = f2;
            float f12 = f2 + (f6 - f9);
            Renderers.INSTANCE
                    .getBLURRED_RECT()
                    .priority(ClientRenderPipeline.HUD_RECT)
                    .color(color2)
                    .mix(HudStyle.INSTANCE.getBLUR_MIX())
                    .round(f3 / 2.0f)
                    .draw(f10, f11, f3, f6);
            Renderers.INSTANCE
                    .getBLURRED_RECT()
                    .priority(ClientRenderPipeline.HUD_RECT)
                    .color(color)
                    .mix(HudStyle.INSTANCE.getBLUR_MIX())
                    .round(f3 / 2.0f)
                    .draw(f10, f12, f3, f9);
        }
    }

    static {
        INSTANCE = new MediaPlayerInfoModule();
        draggable = INSTANCE.draggable(INSTANCE.getName(), 210.0f, 120.0f);
        String[] stringArray = new String[2];
        stringArray[0] = "Свободный";
        stringArray[1] = "Статичный";
        List<String> list = CollectionsKt.listOf(stringArray);
        stringArray = new String[2];
        stringArray[0] = "free";
        stringArray[1] = "static";
        mode =
                ClientModule.mode$default(
                        INSTANCE,
                        "Режим",
                        list,
                        0,
                        "mode",
                        CollectionsKt.listOf(stringArray),
                        4,
                        null);
        titleScroller = new ScrollingText(0L, 0L, 0L, 7, null);
        artistScroller = new ScrollingText(0L, 0L, 0L, 7, null);
        chatDrawerAnimation = new ValueAnimation();
        topPanelRound = new Vector4f();
        glowRound = new Vector4f();
        artworkRound = new Vector4f();
        drawerRound = new Vector4f();
        hudPosition = new MediaPlayerInfoModuleHudPosition(0.0f, 0.0f, 3, null);
        inactiveTitleColor =
                RenderColors.INSTANCE.setAlpha(HudStyle.INSTANCE.getTITLE_COLOR(), 0.72f);
        inactiveArtistColor =
                RenderColors.INSTANCE.setAlpha(HudStyle.INSTANCE.getVALUE_COLOR(), 0.82f);
        inactiveBarsColor =
                RenderColors.INSTANCE.setAlpha(HudStyle.INSTANCE.getTITLE_COLOR(), 0.45f);
        playingBarsTrackColor =
                RenderColors.INSTANCE.setAlpha(HudStyle.INSTANCE.getTITLE_COLOR(), 0.16f);
        inactiveBarsTrackColor =
                RenderColors.INSTANCE.setAlpha(HudStyle.INSTANCE.getTITLE_COLOR(), 0.08f);
        previousControlBounds =
                new MediaPlayerInfoModuleClickBounds(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        playPauseControlBounds =
                new MediaPlayerInfoModuleClickBounds(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        nextControlBounds = new MediaPlayerInfoModuleClickBounds(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        renderedBounds = new MediaPlayerInfoModuleBounds(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        cachedRemainingSeconds = Long.MIN_VALUE;
        cachedRemainingText = "-0:00";
    }

    private final float centeredTopOffset(MsdfFont msdfFont, float f, float f2) {
        return (f2 - msdfFont.getMetrics().getLineHeight() * f) * 0.5f;
    }

    private final Color withAlpha(Color color, float f) {
        if (f >= 0.999f) {
            return color;
        }
        return RenderColors.INSTANCE.setAlpha(color, (float) color.getAlpha() / 255.0f * f);
    }

    private final void drawArtwork(float f, float f2, float f3, float f4) {
        Identifier identifier = MediaPlayerTracker.getTextureId();
        if (identifier != null
                && MediaPlayerTracker.getTextureWidth() > 0
                && MediaPlayerTracker.getTextureHeight() > 0) {
            GlTexture glTexture;
            AbstractTexture abstractTexture =
                    MinecraftAccess.getMc().getTextureManager().getTexture(identifier);
            Intrinsics.checkNotNullExpressionValue(abstractTexture, "getTexture(...)");
            GpuTexture gpuTexture = EntityUtils.getGlTextureView(abstractTexture).texture();
            GlTexture glTexture2 =
                    glTexture = gpuTexture instanceof GlTexture ? (GlTexture) gpuTexture : null;
            if (glTexture != null) {
                float f5 = HudStyle.INSTANCE.scaled(6.0f);
                float f6 = HudStyle.INSTANCE.scaled(4.5f);
                artworkRound.set(f5, f6, f5, f6);
                Renderers.INSTANCE
                        .getBLURRED_RECT()
                        .priority(ClientRenderPipeline.HUD_RECT)
                        .color(this.withAlpha(HudStyle.INSTANCE.getHEADER_COLOR(), f4))
                        .mix(HudStyle.INSTANCE.getBLUR_MIX())
                        .round(artworkRound)
                        .draw(f, f2, f3, f3);
                TextureRectRenderer textureRectRenderer =
                        Renderers.INSTANCE
                                .getTEXTURE_RECT()
                                .priority(ClientRenderPipeline.HUD_SPECIAL)
                                .texture(glTexture.getGlId());
                Color color = Color.WHITE;
                Intrinsics.checkNotNullExpressionValue(color, "WHITE");
                textureRectRenderer.draw(
                        f, f2, f3, f3, color, f3 * 0.2f, 0.0f, 0.0f, 1.0f, 1.0f, -1.0f, f4);
                return;
            }
        }
        MsdfFont.drawCenteredText$default(
                FontRegistry.INSTANCE.getGS_MEDIUM().priority(ClientRenderPipeline.HUD_TEXT),
                "M",
                f + f3 / 2.0f,
                f2
                        + this.centeredTopOffset(
                                FontRegistry.INSTANCE.getGS_MEDIUM(),
                                HudStyle.INSTANCE.scaled(6.5f),
                                f3)
                        - HudStyle.INSTANCE.scaled(0.5f),
                HudStyle.INSTANCE.scaled(6.5f),
                this.withAlpha(HudStyle.INSTANCE.getTITLE_COLOR(), f4),
                0.0f,
                32,
                null);
    }

    private final float tabAlpha() {
        return RangesKt.coerceIn(
                1.0f - InterfaceAnimationModule.INSTANCE.getTabProgress(), 0.0f, 1.0f);
    }

    private final void renderChatDrawer(
            float f,
            float f2,
            float f3,
            float f4,
            float f5,
            float f6,
            float f7,
            float f8,
            float f9,
            boolean bl) {
        float f10 = f;
        float f11 = f2 + f4 - f6 - f7;
        float f12 = RangesKt.coerceAtLeast(f3, 0.0f);
        float f13 = f5 * f8;
        if (f12 <= 0.0f || f13 <= 0.5f) {
            return;
        }
        float f14 = f11 + f6 + f7;
        float f15 = RangesKt.coerceAtLeast(f5 - f6 - f7, 0.0f);
        Color color = this.withAlpha(HudStyle.INSTANCE.getPANEL_COLOR(), f8 * f9);
        Color color2 = this.withAlpha(HudStyle.INSTANCE.getHEADER_COLOR(), f8 * f9 * 0.9f);
        float f16 = HudStyle.INSTANCE.scaled(5.0f);
        drawerRound.set(f16 * (1.0f - f8), f16 * (1.0f - f8), f16, f16);
        Color color3 = this.withAlpha(HudStyle.INSTANCE.getTITLE_COLOR(), 0.12f * f8 * f9);
        Color color4 = this.withAlpha(HudStyle.INSTANCE.getTITLE_COLOR(), 0.92f * f8 * f9);
        Color color5 =
                bl
                        ? this.withAlpha(HudStyle.INSTANCE.getTITLE_COLOR(), f8 * f9)
                        : this.withAlpha(HudStyle.INSTANCE.getTITLE_COLOR(), 0.72f * f8 * f9);
        Color color6 =
                bl
                        ? this.withAlpha(HudStyle.INSTANCE.getVALUE_COLOR(), f8 * f9)
                        : this.withAlpha(HudStyle.INSTANCE.getVALUE_COLOR(), 0.82f * f8 * f9);
        float f17 = HudStyle.INSTANCE.scaled(5.1f);
        float f18 = HudStyle.INSTANCE.scaled(5.6f);
        float f19 = HudStyle.INSTANCE.scaled(6.0f);
        float f20 = (1.0f - f8) * HudStyle.INSTANCE.scaled(4.0f);
        MsdfFont msdfFont =
                FontRegistry.INSTANCE.getGS_MEDIUM().priority(ClientRenderPipeline.HUD_TEXT);
        MsdfFont msdfFont2 =
                FontRegistry.INSTANCE.getGS_MEDIUM().priority(ClientRenderPipeline.HUD_TEXT);
        MsdfFont msdfFont3 =
                FontRegistry.INSTANCE.getICON().priority(ClientRenderPipeline.HUD_TEXT);
        String string = MediaPlayerTracker.getTrackTime();
        String string2 = this.remainingTimeText();
        String string3 = "m";
        String string4 = bl ? "o" : "p";
        String string5 = "n";
        MsdfFont msdfFont4 = msdfFont3;
        MsdfFont msdfFont5 = msdfFont3;
        MsdfFont msdfFont6 = msdfFont3;
        float f21 = HudStyle.INSTANCE.scaled(3.0f);
        float f22 = MsdfFont.getWidth$default(msdfFont4, string3, f18, 0.0f, 4, null);
        float f23 = MsdfFont.getWidth$default(msdfFont5, string4, f18, 0.0f, 4, null);
        float f24 = MsdfFont.getWidth$default(msdfFont6, string5, f18, 0.0f, 4, null);
        float f25 = f22 + f23 + f24 + f21 * 2.0f;
        float f26 = f10 + f12 - f19 - f25;
        float f27 = MsdfFont.getWidth$default(msdfFont, string2, f17, 0.0f, 4, null);
        float f28 = f26 - HudStyle.INSTANCE.scaled(6.0f) - f27;
        float f29 = f10 + f19;
        Intrinsics.checkNotNull(string);
        float f30 = MsdfFont.getWidth$default(msdfFont, string, f17, 0.0f, 4, null);
        float f31 = f29 + f30 + HudStyle.INSTANCE.scaled(6.0f);
        float f32 = RangesKt.coerceAtLeast(f28 - HudStyle.INSTANCE.scaled(6.0f), f31);
        float f33 = RangesKt.coerceAtLeast(f32 - f31, HudStyle.INSTANCE.scaled(12.0f));
        float f34 = HudStyle.INSTANCE.scaled(1.8f);
        float f35 = f14 + f15 / 2.0f - f34 / 2.0f + f20;
        float f36 =
                f14 + this.centeredTopOffset(FontRegistry.INSTANCE.getGS_MEDIUM(), f17, f15) + f20;
        float f37 = f14 + this.centeredTopOffset(FontRegistry.INSTANCE.getICON(), f18, f15) + f20;
        float f38 = f14 + this.centeredTopOffset(FontRegistry.INSTANCE.getICON(), f18, f15) + f20;
        float f39 = f14 + this.centeredTopOffset(FontRegistry.INSTANCE.getICON(), f18, f15) + f20;
        float f40 = HudStyle.INSTANCE.scaled(2.5f);
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(ClientRenderPipeline.HUD_RECT)
                .color(color)
                .mix(HudStyle.INSTANCE.getBLUR_MIX())
                .round(drawerRound)
                .draw(f10, f11, f12, f13);
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(ClientRenderPipeline.HUD_RECT)
                .color(color2)
                .mix(HudStyle.INSTANCE.getBLUR_MIX())
                .round(drawerRound)
                .draw(f10, f11, f12, f13);
        ScissorState.INSTANCE.start(f10, f11, f12, f13);
        MsdfFont.drawText$default(
                msdfFont, string, f29, f36, f17, color5, 0.0f, 0.0f, 0.0f, 0, 0.0f, 992, null);
        MsdfFont.drawText$default(
                msdfFont, string2, f28, f36, f17, color6, 0.0f, 0.0f, 0.0f, 0, 0.0f, 992, null);
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(ClientRenderPipeline.HUD_RECT)
                .color(color3)
                .mix(HudStyle.INSTANCE.getBLUR_MIX())
                .round(f34 / 2.0f)
                .draw(f31, f35, f33, f34);
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(ClientRenderPipeline.HUD_RECT)
                .color(color4)
                .mix(HudStyle.INSTANCE.getBLUR_MIX())
                .round(f34 / 2.0f)
                .draw(
                        f31,
                        f35,
                        f33 * RangesKt.coerceIn(MediaPlayerTracker.getProgress(), 0.0f, 1.0f),
                        f34);
        float f41 = f26;
        previousControlBounds.set(f41 - f40, f14, f22 + f40 * 2.0f, f15);
        MsdfFont.drawText$default(
                msdfFont4, string3, f41, f37, f18, color5, 0.0f, 0.0f, 0.0f, 0, 0.0f, 992, null);
        playPauseControlBounds.set((f41 += f22 + f21) - f40, f14, f23 + f40 * 2.0f, f15);
        MsdfFont.drawText$default(
                msdfFont5, string4, f41, f38, f18, color5, 0.0f, 0.0f, 0.0f, 0, 0.0f, 992, null);
        nextControlBounds.set((f41 += f23 + f21) - f40, f14, f24 + f40 * 2.0f, f15);
        MsdfFont.drawText$default(
                msdfFont6, string5, f41, f39, f18, color5, 0.0f, 0.0f, 0.0f, 0, 0.0f, 992, null);
        controlBoundsActive = true;
        ScissorState.INSTANCE.end();
    }

    public static /* synthetic */ void maybeRefreshTrackInfo$default(
            MediaPlayerInfoModule mediaPlayerInfoModule, boolean bl, int n, Object object) {
        if ((n & 1) != 0) {
            bl = false;
        }
        mediaPlayerInfoModule.maybeRefreshTrackInfo(bl);
    }
}

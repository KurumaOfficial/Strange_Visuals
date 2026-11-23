package kotakbaz.rain.module.modules.hud;

import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.OverlayRenderEvent;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.render.Renderers;
import kotakbaz.rain.render.color.RenderColors;
import kotakbaz.rain.render.font.FontRegistry;
import kotakbaz.rain.render.font.MsdfFont;
import kotakbaz.rain.render.pipeline.ClientRenderPipeline;
import kotakbaz.rain.render.shape.BlurredRectRenderer;
import kotakbaz.rain.ui.hud.DraggableElement;
import kotakbaz.rain.ui.hud.HudStyle;
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.jvm.internal.Intrinsics;

import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.MathHelper;

import org.jetbrains.annotations.NotNull;
import org.joml.Vector4f;

import java.awt.Color;

public final class CoordinatesHUDModule extends ClientModule {
    @NotNull private static final Color dividerColor;
    @NotNull private static final DraggableElement draggable;
    private static int cachedZ;
    @NotNull private static final String HUD_ICON = "s";
    private static int cachedY;
    @NotNull private static String xText;
    private static int cachedX;
    @NotNull public static final CoordinatesHUDModule INSTANCE;
    @NotNull private static final Vector4f iconPanelRound;
    @NotNull private static final String X_LABEL = "X";
    @NotNull private static final String Z_LABEL = "Z";
    @NotNull private static final String Y_LABEL = "Y";
    @NotNull private static String yText;
    @NotNull private static String zText;

    private final float drawCoordinatePart(
            String string,
            String string2,
            float f,
            float f2,
            float f3,
            float f4,
            float f5,
            float f6,
            float f7,
            float f8,
            Color color,
            Color color2) {
        MsdfFont.drawText$default(
                FontRegistry.INSTANCE.getGS_REGULAR().priority(ClientRenderPipeline.HUD_TEXT),
                string,
                f,
                f2,
                f4,
                color,
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
        float f9 = f + f6 + f8;
        MsdfFont.drawText$default(
                FontRegistry.INSTANCE.getGS_MEDIUM().priority(ClientRenderPipeline.HUD_TEXT),
                string2,
                f9,
                f3,
                f5,
                color2,
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
        return f9 + f7;
    }

    @Override
    public void onDisable() {
        draggable.setWidth(0.0f);
        draggable.setHeight(0.0f);
    }

    private final void drawDivider(float f, float f2, float f3, float f4, Color color) {
        float f5 = f3 / 2.5f;
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(ClientRenderPipeline.HUD_RECT)
                .color(color)
                .mix(HudStyle.INSTANCE.getBLUR_MIX())
                .round(0.0f)
                .draw(f, f2 + f3 / 2.0f - f5 / 2.0f, f4, f5);
    }

    private final float centeredTopOffset(MsdfFont msdfFont, float f, float f2) {
        return (f2 - msdfFont.getMetrics().getLineHeight() * f) * 0.5f;
    }

    private CoordinatesHUDModule() {
        super(
                "CoordinatesHUD",
                ModuleCategories.getHUD(),
                "Отображает ваши координаты",
                "CoordinatesHudModule");
    }

    private final void updateCoordinateText(int n, int n2, int n3) {
        if (cachedX != n) {
            cachedX = n;
            xText = String.valueOf(n);
        }
        if (cachedY != n2) {
            cachedY = n2;
            yText = String.valueOf(n2);
        }
        if (cachedZ != n3) {
            cachedZ = n3;
            zText = String.valueOf(n3);
        }
    }

    private final void renderHud() {
        float f = draggable.getX();
        float f2 = draggable.getY();
        float f3 = HudStyle.INSTANCE.margin();
        float f4 = HudStyle.INSTANCE.headerTextSize() + f3 * 2.2f;
        float f5 = f4 + HudStyle.INSTANCE.scaled(2.5f);
        float f6 = f3 * 1.15f;
        float f7 = HudStyle.INSTANCE.scaled(5.3f);
        float f8 = HudStyle.INSTANCE.scaled(7.2f);
        float f9 = HudStyle.INSTANCE.scaled(10.0f);
        float f10 = HudStyle.INSTANCE.scaled(2.2f);
        float f11 = HudStyle.INSTANCE.scaled(5.5f);
        float f12 = HudStyle.INSTANCE.rowDividerWidth();
        float f13 = HudStyle.INSTANCE.scaled(6.0f);
        float f14 =
                MsdfFont.getWidth$default(
                        FontRegistry.INSTANCE.getGS_REGULAR(), X_LABEL, f7, 0.0f, 4, null);
        float f15 =
                MsdfFont.getWidth$default(
                        FontRegistry.INSTANCE.getGS_REGULAR(), Y_LABEL, f7, 0.0f, 4, null);
        float f16 =
                MsdfFont.getWidth$default(
                        FontRegistry.INSTANCE.getGS_REGULAR(), Z_LABEL, f7, 0.0f, 4, null);
        float f17 =
                MsdfFont.getWidth$default(
                        FontRegistry.INSTANCE.getGS_MEDIUM(), xText, f8, 0.0f, 4, null);
        float f18 =
                MsdfFont.getWidth$default(
                        FontRegistry.INSTANCE.getGS_MEDIUM(), yText, f8, 0.0f, 4, null);
        float f19 =
                MsdfFont.getWidth$default(
                        FontRegistry.INSTANCE.getGS_MEDIUM(), zText, f8, 0.0f, 4, null);
        float f20 = f11 * 2.0f + f12;
        float f21 = f14 + f15 + f16 + f17 + f18 + f19 + f10 * 3.0f + f20 * 2.0f;
        float f22 = f6 * 2.0f + f21;
        float f23 = f5 + f22;
        Color color = HudStyle.INSTANCE.getTITLE_COLOR();
        Color color2 = HudStyle.INSTANCE.getVALUE_COLOR();
        Color color3 = HudStyle.INSTANCE.getTITLE_COLOR();
        Color color4 = HudStyle.INSTANCE.getPANEL_COLOR();
        Color color5 = HudStyle.INSTANCE.getHEADER_COLOR();
        HudStyle.drawGlow$default(HudStyle.INSTANCE, f, f2, f23, f4, f13, 0.0f, 32, null);
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(ClientRenderPipeline.HUD_RECT)
                .color(color4)
                .mix(HudStyle.INSTANCE.getBLUR_MIX())
                .round(f13)
                .draw(f, f2, f23, f4);
        BlurredRectRenderer blurredRectRenderer =
                Renderers.INSTANCE
                        .getBLURRED_RECT()
                        .priority(ClientRenderPipeline.HUD_RECT)
                        .color(color5)
                        .mix(HudStyle.INSTANCE.getBLUR_MIX());
        Vector4f vector4f = iconPanelRound.set(f13, 0.0f, f13, 0.0f);
        Intrinsics.checkNotNullExpressionValue(vector4f, "set(...)");
        blurredRectRenderer.round(vector4f).draw(f, f2, f5 - HudStyle.INSTANCE.scaled(2.5f), f4);
        MsdfFont.drawCenteredText$default(
                FontRegistry.INSTANCE.getICON().priority(ClientRenderPipeline.HUD_TEXT),
                HUD_ICON,
                f + f5 / 2.0f,
                f2 + this.centeredTopOffset(FontRegistry.INSTANCE.getICON(), f9, f4),
                f9,
                color,
                0.0f,
                32,
                null);
        float f24 = f2 + this.centeredTopOffset(FontRegistry.INSTANCE.getGS_REGULAR(), f7, f4);
        float f25 = f2 + this.centeredTopOffset(FontRegistry.INSTANCE.getGS_MEDIUM(), f8, f4);
        float f26 = f + f5 + f6 - HudStyle.INSTANCE.scaled(2.5f);
        f26 =
                this.drawCoordinatePart(
                        X_LABEL, xText, f26, f24, f25, f7, f8, f14, f17, f10, color2, color3);
        this.drawDivider(f26 + f11, f2, f4, f12, dividerColor);
        f26 += f20;
        f26 =
                this.drawCoordinatePart(
                        Y_LABEL, yText, f26, f24, f25, f7, f8, f15, f18, f10, color2, color3);
        this.drawDivider(f26 + f11, f2, f4, f12, dividerColor);
        this.drawCoordinatePart(
                Z_LABEL, zText, f26 += f20, f24, f25, f7, f8, f16, f19, f10, color2, color3);
        draggable.setWidth(f23);
        draggable.setHeight(f4);
    }

    @Subscribe
    public final void onOverlayRender(@NotNull OverlayRenderEvent overlayRenderEvent) {
        Intrinsics.checkNotNullParameter(overlayRenderEvent, "event");
        ClientPlayerEntity clientPlayerEntity = MinecraftAccess.getMc().player;
        boolean bl = MinecraftAccess.getMc().currentScreen instanceof ChatScreen;
        if (clientPlayerEntity == null && !bl) {
            draggable.setWidth(0.0f);
            draggable.setHeight(0.0f);
            return;
        }
        ClientPlayerEntity clientPlayerEntity2 = clientPlayerEntity;
        ClientPlayerEntity clientPlayerEntity3 = clientPlayerEntity;
        ClientPlayerEntity clientPlayerEntity4 = clientPlayerEntity;
        this.updateCoordinateText(
                MathHelper.floor(clientPlayerEntity2 != null ? clientPlayerEntity2.getX() : 0.0),
                MathHelper.floor(clientPlayerEntity3 != null ? clientPlayerEntity3.getY() : 0.0),
                MathHelper.floor(clientPlayerEntity4 != null ? clientPlayerEntity4.getZ() : 0.0));
        this.renderHud();
    }

    static {
        INSTANCE = new CoordinatesHUDModule();
        draggable = INSTANCE.draggable(INSTANCE.getName(), 200.0f, 260.0f);
        iconPanelRound = new Vector4f();
        Color color = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color, "WHITE");
        dividerColor = RenderColors.INSTANCE.setAlpha(color, 0.39f);
        cachedX = Integer.MIN_VALUE;
        cachedY = Integer.MIN_VALUE;
        cachedZ = Integer.MIN_VALUE;
        xText = "0";
        yText = "0";
        zText = "0";
    }
}

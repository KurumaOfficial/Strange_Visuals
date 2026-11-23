package kotakbaz.rain.ui.menu.render;

import kotakbaz.rain.account.ProfileBridge;
import kotakbaz.rain.client.ThemeColors;
import kotakbaz.rain.render.Renderers;
import kotakbaz.rain.render.color.RenderColors;
import kotakbaz.rain.render.effect.PanelGlowRenderer;
import kotakbaz.rain.render.font.FontRegistry;
import kotakbaz.rain.render.font.MsdfFont;
import kotakbaz.rain.render.matrix.RenderMatrices;
import kotakbaz.rain.render.mesh.BoxMeshRenderer;
import kotakbaz.rain.render.shape.TextureRectRenderer;
import kotakbaz.rain.render.texture.RainGlTexture;
import kotakbaz.rain.render.texture.TextureLoader;
import kotakbaz.rain.ui.animation.ScrollingText;
import kotakbaz.rain.ui.api.PipelinedRender;
import kotakbaz.rain.ui.menu.layout.MenuLayout;
import kotakbaz.rain.ui.menu.layout.SquareBounds;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import org.jetbrains.annotations.NotNull;
import org.joml.Vector4f;

import java.awt.Color;

public final class UserCardRenderer {
    @NotNull private final PipelinedRender pipelines;
    @NotNull private final ScrollingText userScroller;
    @NotNull private final ScrollingText subScroller;

    private final void renderUserCard(MenuLayout menuLayout, float f, float f2, float f3) {
        SquareBounds squareBounds = menuLayout.getProfileCardBounds();
        float f4 = squareBounds.getHeight();
        float f5 = squareBounds.getX();
        float f6 = squareBounds.getY();
        float f7 = squareBounds.getWidth();
        float f8 = 5.5f;
        BoxMeshRenderer.INSTANCE.draw(this.pipelines.rectPipeline(), f5, f6, f7, f4, f8, f);
        float f9 = 14.0f;
        float f10 = f5 + 4.0f;
        float f11 = f6 + (f4 - f9) * 0.5f;
        float f12 = 3.5f;
        RainGlTexture rainGlTexture = TextureLoader.INSTANCE.get("interface_avatar");
        if (rainGlTexture != null) {
            TextureRectRenderer textureRectRenderer =
                    Renderers.INSTANCE
                            .getTEXTURE_RECT()
                            .priority(this.pipelines.iconsPipeline())
                            .texture(rainGlTexture.getTexId());
            Color color = Color.WHITE;
            Intrinsics.checkNotNullExpressionValue(color, "WHITE");
            textureRectRenderer.draw(
                    f10, f11, f9, f9, color, f12, 0.0f, 0.0f, 1.0f, 1.0f, -1.0f, f);
        } else {
            Renderers.INSTANCE
                    .getBASIC_RECT()
                    .priority(this.pipelines.rectPipeline())
                    .round(f12)
                    .color(new Color(40, 45, 55, (int) ((float) 200 * f)))
                    .draw(f10, f11, f9, f9);
        }
        float f13 = 6.0f;
        float f14 =
                f5
                        + f7
                        - 8.5f
                        - MsdfFont.getWidth$default(
                                FontRegistry.INSTANCE.getICON(), "f", f13, 0.0f, 4, null);
        float f15 = f6 + (f4 - FontRegistry.INSTANCE.getICON().getHeight(f13)) * 0.5f;
        float f16 = RangesKt.coerceIn(f3, 0.0f, 1.0f) * (float) Math.PI;
        Color color = new Color(110, 115, 125);
        String string = ProfileBridge.getUsername();
        int n = ProfileBridge.getUid();
        float f17 = f10 + f9 + 3.5f;
        float f18 = f6 + 3.8f;
        float f19 = 6.0f;
        float f20 = 5.3f;
        float f21 = f18 + 1.05f;
        float f22 = 2.5f;
        float f23 = f14 - f17 - 3.0f;
        MsdfFont msdfFont =
                FontRegistry.INSTANCE.getGS_MEDIUM().priority(this.pipelines.textPipeline());
        Intrinsics.checkNotNull(string);
        float f24 = MsdfFont.getWidth$default(msdfFont, string, f19, 0.0f, 4, null);
        String string2 = "[" + n + "]";
        float f25 = MsdfFont.getWidth$default(msdfFont, string2, f20, 0.0f, 4, null);
        float f26 = f24 + f22 + f25;
        ScrollingText.draw$default(
                this.userScroller,
                msdfFont,
                f26,
                f17,
                f18,
                f19,
                f23,
                true,
                string + "#" + n,
                0.0f,
                (kotlin.jvm.functions.Function1<Float, Unit>)
                        (Float rain$drawX) ->
                                UserCardRenderer.renderUserCard$lambda$0(
                                        msdfFont,
                                        string,
                                        f18,
                                        f19,
                                        f,
                                        string2,
                                        f24,
                                        f22,
                                        f21,
                                        f20,
                                        rain$drawX.floatValue()),
                256,
                null);
        String string3 = ProfileBridge.getSubscriptionTill();
        float f27 = f6 + 12.0f;
        float f28 = 4.8f;
        MsdfFont msdfFont2 =
                FontRegistry.INSTANCE.getGS_REGULAR().priority(this.pipelines.textPipeline());
        Intrinsics.checkNotNull(string3);
        ScrollingText.draw$default(
                this.subScroller,
                msdfFont2,
                string3,
                f17,
                f27,
                f28,
                RenderColors.INSTANCE.setAlpha(new Color(95, 100, 110), f * 0.85f),
                f23,
                true,
                0.0f,
                256,
                null);
        RenderMatrices.INSTANCE.pushMatrix();
        RenderMatrices.matrix4fStack.translate(f14 + f13 * 0.5f, f15 + f13 * 0.5f, 0.0f);
        RenderMatrices.matrix4fStack.rotateZ(f16);
        RenderMatrices.matrix4fStack.translate(-(f14 + f13 * 0.5f), -(f15 + f13 * 0.5f), 0.0f);
        MsdfFont.drawText$default(
                FontRegistry.INSTANCE.getICON().priority(this.pipelines.iconsPipeline()),
                "f",
                f14,
                f15,
                f13,
                RenderColors.INSTANCE.setAlpha(color, f),
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
        RenderMatrices.INSTANCE.popMatrix();
    }

    public UserCardRenderer(@NotNull PipelinedRender pipelinedRender) {
        this(prepareConstructor1(pipelinedRender), pipelinedRender);
    }

    private final void renderHeader(MenuLayout menuLayout, float f) {
        float f2 = 14.5f;
        float f3 = menuLayout.getX() + 11.0f;
        float f4 = menuLayout.getY() + 11.5f;
        MsdfFont.drawText$default(
                FontRegistry.INSTANCE.getICON().priority(this.pipelines.iconsPipeline()),
                "a",
                f3,
                f4,
                f2,
                ThemeColors.INSTANCE.accent(f),
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
        float f5 = menuLayout.getX() + 27.2f;
        float f6 = 6.2f;
        float f7 = 4.8f;
        float f8 = 0.8f;
        float f9 = f6 + f8 + f7;
        float f10 = f4 + (f2 - f9) * 0.5f;
        MsdfFont.drawText$default(
                FontRegistry.INSTANCE.getGS_MEDIUM().priority(this.pipelines.textPipeline()),
                "Rain",
                f5,
                f10,
                f6,
                ThemeColors.INSTANCE.accent(f),
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
        float f11 =
                MsdfFont.getWidth$default(
                        FontRegistry.INSTANCE.getGS_MEDIUM(), "Rain", f6, 0.0f, 4, null);
        MsdfFont.drawText$default(
                FontRegistry.INSTANCE.getGS_MEDIUM().priority(this.pipelines.textPipeline()),
                "Visuals",
                f5 + f11,
                f10,
                f6,
                RenderColors.INSTANCE.setAlpha(new Color(160, 165, 175), f * 0.9f),
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
        float f12 = f10 + FontRegistry.INSTANCE.getGS_MEDIUM().getHeight(f6) + f8;
        MsdfFont.drawText$default(
                FontRegistry.INSTANCE.getGS_REGULAR().priority(this.pipelines.textPipeline()),
                "1.21.11",
                f5,
                f12,
                f7,
                RenderColors.INSTANCE.setAlpha(new Color(95, 100, 110), f * 0.8f),
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
    }

    private static final Unit renderUserCard$lambda$0(
            MsdfFont msdfFont,
            String string,
            float f,
            float f2,
            float f3,
            String string2,
            float f4,
            float f5,
            float f6,
            float f7,
            float f8) {
        Intrinsics.checkNotNull(string);
        Color color = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color, "WHITE");
        MsdfFont.drawText$default(
                msdfFont,
                string,
                f8,
                f,
                f2,
                RenderColors.INSTANCE.setAlpha(color, f3),
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
        MsdfFont.drawText$default(
                msdfFont,
                string2,
                f8 + f4 + f5,
                f6,
                f7,
                RenderColors.INSTANCE.setAlpha(new Color(100, 105, 115), f3 * 0.9f),
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
        return Unit.INSTANCE;
    }

    public final void render(@NotNull MenuLayout menuLayout, float f, float f2, float f3) {
        Intrinsics.checkNotNullParameter(menuLayout, "layout");
        PanelGlowRenderer.draw$default(
                PanelGlowRenderer.INSTANCE,
                this.pipelines.rectPipeline(),
                menuLayout.getX(),
                menuLayout.getY(),
                menuLayout.getWidth(),
                menuLayout.getHeight(),
                menuLayout.getRadius(),
                f,
                0.0f,
                128,
                null);
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(this.pipelines.rectPipeline())
                .round(menuLayout.getRadius())
                .color(
                        ThemeColors.INSTANCE.panel(
                                (float) ThemeColors.INSTANCE.getPanelBase().getAlpha()
                                        / 255.0f
                                        * f))
                .mix(ThemeColors.INSTANCE.getBLUR_MIX())
                .draw(
                        menuLayout.getX(),
                        menuLayout.getY(),
                        menuLayout.getWidth(),
                        menuLayout.getHeight());
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(this.pipelines.rectPipeline())
                .round(new Vector4f(menuLayout.getRadius(), 0.0f, menuLayout.getRadius(), 0.0f))
                .color(
                        ThemeColors.INSTANCE.surface(
                                ((float) ThemeColors.INSTANCE.getSurfaceBase().getAlpha() + 5.0f)
                                        / 255.0f
                                        * f))
                .mix(ThemeColors.INSTANCE.getBLUR_MIX())
                .draw(
                        menuLayout.getX(),
                        menuLayout.getY(),
                        menuLayout.getPanelWidth(),
                        menuLayout.getHeight());
        this.renderHeader(menuLayout, f);
        this.renderUserCard(menuLayout, f, f2, f3);
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull PipelinedRender pipelinedRender) {

        Intrinsics.checkNotNullParameter(pipelinedRender, "pipelines");

        return null;
    }

    private UserCardRenderer(
            ConstructorPrelude1 constructorPrelude, @NotNull PipelinedRender pipelinedRender) {
        super();
        this.pipelines = pipelinedRender;
        this.userScroller = new ScrollingText(3500L, 1200L, 200L);
        this.subScroller = new ScrollingText(3500L, 1200L, 200L);
    }
}

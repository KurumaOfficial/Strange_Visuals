package kotakbaz.rain.ui.hud;

import kotakbaz.rain.client.ClickGuiSettings;
import kotakbaz.rain.client.ClientTheme;
import kotakbaz.rain.render.effect.PanelGlowRenderer;
import kotakbaz.rain.render.pipeline.ClientRenderPipeline;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.joml.Vector4f;

import java.awt.Color;

public final class HudStyle {
    public static final float ROW_DIVIDER_WIDTH = 1.2F;
    public static final float ROW_LEADING_GAP = 6.0F;
    public static final float CONTAINER_ANIMATION_DURATION = 80.0F;
    @NotNull public static final HudStyle INSTANCE;
    public static final float ELEMENT_ANIMATION_DURATION = 80.0F;
    public static final float HEADER_TEXT_SIZE = 9.0F;
    public static final float MARGIN = 6.0F;
    public static final float ROW_TEXT_SIZE = 7.0F;

    @NotNull
    public final Color getHEADER_COLOR() {
        return ClientTheme.INSTANCE.getPalette().getHeader();
    }

    public final void drawGlow(
            float var1, float var2, float var3, float var4, @NotNull Vector4f var5, float var6) {
        Intrinsics.checkNotNullParameter(var5, "radius");
        PanelGlowRenderer.INSTANCE.draw(
                ClientRenderPipeline.HUD_RECT, var1, var2, var3, var4, var5, var6, this.scale());
    }

    public final void drawGlow(
            float var1, float var2, float var3, float var4, float var5, float var6) {
        PanelGlowRenderer.INSTANCE.draw(
                ClientRenderPipeline.HUD_RECT, var1, var2, var3, var4, var5, var6, this.scale());
    }

    @NotNull
    public final Color getTITLE_COLOR() {
        return ClientTheme.INSTANCE.getPalette().getTitle();
    }

    @NotNull
    public final Color getICON_COLOR() {
        return ClientTheme.INSTANCE.getPalette().getIcon();
    }

    public final float headerTextSize() {
        return this.scaled(9.0F);
    }

    public final float rowTextSize() {
        return this.scaled(7.0F);
    }

    public final float getBLUR_MIX() {
        return ClickGuiSettings.INSTANCE.hudBlurMix();
    }

    @NotNull
    public final Color getPANEL_COLOR() {
        return ClientTheme.INSTANCE.getPalette().getPanel();
    }

    private HudStyle() {}

    public final float rowLeadingSize(float var1) {
        return var1 + this.scaled(1.0F);
    }

    public final float rowDividerWidth() {
        return this.scaled(1.2F);
    }

    public final float margin() {
        return this.scaled(6.0F);
    }

    public final float scaled(float var1) {
        return var1 * this.scale();
    }

    public final float scale() {
        return ClickGuiSettings.INSTANCE.hudScale();
    }

    public final float rowLeadingGap() {
        return this.scaled(6.0F);
    }

    @NotNull
    public final Color getVALUE_COLOR() {
        return ClientTheme.INSTANCE.getPalette().getValue();
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ void drawGlow$default(
            HudStyle hudStyle,
            float f,
            float f2,
            float f3,
            float f4,
            Vector4f vector4f,
            float f5,
            int n,
            Object object) {
        if ((n & 0x20) != 0) {
            f5 = 1.0f;
        }
        hudStyle.drawGlow(f, f2, f3, f4, vector4f, f5);
    }

    public static /* synthetic */ void drawGlow$default(
            HudStyle hudStyle,
            float f,
            float f2,
            float f3,
            float f4,
            float f5,
            float f6,
            int n,
            Object object) {
        if ((n & 0x20) != 0) {
            f6 = 1.0f;
        }
        hudStyle.drawGlow(f, f2, f3, f4, f5, f6);
    }

    static {
        INSTANCE = new HudStyle();
    }
}

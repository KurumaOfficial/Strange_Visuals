package kotakbaz.rain.mixin;

import com.mojang.blaze3d.pipeline.RenderPipeline;

import kotakbaz.rain.module.modules.hud.InterfaceAnimationModule;
import kotakbaz.rain.module.modules.hud.RainUserDirectory;
import kotakbaz.rain.render.entity.SocialMarkerRenderer;

import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.PlayerSkinDrawer;
import net.minecraft.client.gui.hud.PlayerListHud;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerListHud.class)
public class MixinPlayerListHud {
    @Unique private static final Identifier RAIN_SOCIAL_TEXTURE;

    @Unique
    private float rain$tabAlpha() {
        return InterfaceAnimationModule.INSTANCE.isEnabled()
                        && InterfaceAnimationModule.INSTANCE.getSmoothTab().getValue()
                ? InterfaceAnimationModule.INSTANCE.getTabProgress()
                : 1.0F;
    }

    @Redirect(
            method = "render",
            at =
                    @At(
                            value = "INVOKE",
                            target = "Lnet/minecraft/client/gui/DrawContext;fill(IIIII)V"))
    private void rain$fadeTabFill(DrawContext drawcontext, int i, int j, int k, int l, int i1) {
        drawcontext.fill(i, j, k, l, this.rain$fadeColor(i1));
    }

    @Unique
    private int rain$fadeColor(int i) {
        float f = this.rain$tabAlpha();
        if (f >= 0.999F) {
            return i;
        }

        int j = MathHelper.clamp(Math.round((i >>> 24 & 0xFF) * f), 0, 255);
        return i & 16777215 | j << 24;
    }

    @Redirect(
            method = "render",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/gui/DrawContext;drawTextWithShadow(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/text/OrderedText;III)V"))
    private void rain$fadeTabOrderedText(
            DrawContext drawcontext,
            TextRenderer textrenderer,
            OrderedText orderedtext,
            int i,
            int j,
            int k) {
        drawcontext.drawTextWithShadow(textrenderer, orderedtext, i, j, this.rain$fadeColor(k));
    }

    @Inject(method = "getPlayerName", at = @At("RETURN"), cancellable = true)
    private void rain$addSocialMarker(
            PlayerListEntry playerlistentry, CallbackInfoReturnable<Text> callbackinforeturnable) {
        Text text = (Text) callbackinforeturnable.getReturnValue();
        if (text != null
                && !SocialMarkerRenderer.isMarked(text)
                && RainUserDirectory.INSTANCE.isRainUser(playerlistentry.getProfile().id())) {
            callbackinforeturnable.setReturnValue(SocialMarkerRenderer.markForTab(text));
        }
    }

    @Redirect(
            method = {"render", "renderScoreboardObjective", "renderHearts"},
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/gui/DrawContext;drawTextWithShadow(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/text/Text;III)V"))
    private void rain$fadeTabText(
            DrawContext drawcontext, TextRenderer textrenderer, Text text, int i, int j, int k) {
        int l = this.rain$fadeColor(k);
        if (SocialMarkerRenderer.isMarked(text)) {
            drawcontext.drawTexture(
                    RenderPipelines.GUI_TEXTURED,
                    RAIN_SOCIAL_TEXTURE,
                    i,
                    j,
                    77.0F,
                    89.0F,
                    5,
                    7,
                    190,
                    276,
                    463,
                    484,
                    l);
        }

        drawcontext.drawTextWithShadow(textrenderer, text, i, j, l);
    }

    @Redirect(
            method = "render",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/gui/PlayerSkinDrawer;draw(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/util/Identifier;IIIZZI)V"))
    private void rain$fadeTabSkin(
            DrawContext drawcontext,
            Identifier identifier,
            int i,
            int j,
            int k,
            boolean flag,
            boolean flag1,
            int l) {
        PlayerSkinDrawer.draw(
                drawcontext, identifier, i, j, k, flag, flag1, this.rain$fadeColor(l));
    }

    @Redirect(
            method = {"renderLatencyIcon", "renderHearts"},
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/gui/DrawContext;drawGuiTexture(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/util/Identifier;IIII)V"))
    private void rain$fadeTabTexture(
            DrawContext drawcontext,
            RenderPipeline renderpipeline,
            Identifier identifier,
            int i,
            int j,
            int k,
            int l) {
        drawcontext.drawGuiTexture(renderpipeline, identifier, i, j, k, l, this.rain$tabAlpha());
    }

    static {
        RAIN_SOCIAL_TEXTURE = Identifier.of("rain", "textures/font/socials-logo.png");
    }
}

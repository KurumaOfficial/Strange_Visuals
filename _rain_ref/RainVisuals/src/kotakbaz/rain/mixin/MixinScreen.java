package kotakbaz.rain.mixin;

import kotakbaz.rain.client.RainClient;
import kotakbaz.rain.render.access.InventoryAnimationAccess;
import kotakbaz.rain.ui.animation.ScreenFadeOverlay;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.KeyInput;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(Screen.class)
public class MixinScreen {
    @Shadow public int height;
    @Shadow public int width;
    @Unique private boolean rain$inventoryAnimationPose;

    @Unique
    private int rain$multiplyAlpha(int i, float f) {
        int j = Math.round((i >>> 24) * f);
        return i & 16777215 | j << 24;
    }

    @Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true)
    public void onKeyPress(
            KeyInput keyinput, CallbackInfoReturnable<Boolean> callbackinforeturnable) {
        if (RainClient.INSTANCE.getCustomScreen() != null) {
            callbackinforeturnable.cancel();
        }
    }

    @Inject(
            method = "renderWithTooltip",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/gui/screen/Screen;render(Lnet/minecraft/client/gui/DrawContext;IIF)V",
                            shift = Shift.AFTER))
    private void rain$finishInventoryAnimation(
            DrawContext drawcontext, int i, int j, float f, CallbackInfo callbackinfo) {
        if (this.rain$inventoryAnimationPose) {
            ((InventoryAnimationAccess) (Object) this).rain$popInventoryAnimation(drawcontext);
            this.rain$inventoryAnimationPose = false;
        }
    }

    @Inject(method = "shouldCloseOnEsc", at = @At("HEAD"), cancellable = true)
    public void onCloseOnEsc(CallbackInfoReturnable<Boolean> callbackinforeturnable) {
        if (RainClient.INSTANCE.getCustomScreen() != null) {
            callbackinforeturnable.setReturnValue(false);
        }
    }

    @ModifyArgs(
            method = "renderInGameBackground",
            at =
                    @At(
                            value = "INVOKE",
                            target = "Lnet/minecraft/client/gui/DrawContext;fillGradient(IIIIII)V"))
    private void rain$animateInventoryBackground(Args args) {
        if ((Object) this instanceof InventoryAnimationAccess inventoryAnimationAccess) {
            float f = inventoryAnimationAccess.rain$getInventoryAnimationProgress();
            args.set(4, this.rain$multiplyAlpha((Integer) args.get(4), f));
            args.set(5, this.rain$multiplyAlpha((Integer) args.get(5), f));
        }
    }

    @Inject(
            method = "renderWithTooltip",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/gui/screen/Screen;render(Lnet/minecraft/client/gui/DrawContext;IIF)V"))
    private void rain$beginInventoryAnimation(
            DrawContext drawcontext, int i, int j, float f, CallbackInfo callbackinfo) {
        if ((Object) this instanceof InventoryAnimationAccess inventoryAnimationAccess) {
            this.rain$inventoryAnimationPose =
                    inventoryAnimationAccess.rain$pushInventoryAnimation(drawcontext);
        }
    }

    @Inject(method = "renderWithTooltip", at = @At("TAIL"))
    private void rain$renderTransition(
            DrawContext drawcontext, int i, int j, float f, CallbackInfo callbackinfo) {
        ScreenFadeOverlay.render(drawcontext, this.width, this.height);
    }
}

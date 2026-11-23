package kotakbaz.rain.mixin;

import kotakbaz.rain.module.modules.hud.InterfaceAnimationModule;
import kotakbaz.rain.module.modules.player.SensitiveTextMasker;
import kotakbaz.rain.module.modules.render.ItemViewModelModule;

import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

@Mixin(ChatScreen.class)
public abstract class MixinChatScreen extends Screen {
    @Unique private int rain$chatRenderOffset;
    @Unique private long rain$chatOpenAnimationStart = -1L;
    @Unique private static final int RAIN_PASSWORD_MASK_Y_OFFSET = -1;
    @Shadow protected TextFieldWidget chatField;

    @Inject(method = "mouseScrolled", at = @At("HEAD"), cancellable = true)
    private void rain$resizeViewModelItem(
            double d0,
            double d1,
            double d2,
            double d3,
            CallbackInfoReturnable<Boolean> callbackinforeturnable) {
        if (ItemViewModelModule.INSTANCE.scrollChatItem(d0, d1, d3, this.width, this.height)) {
            callbackinforeturnable.setReturnValue(true);
        }
    }

    @Unique
    private int rain$getChatAnimationOffset() {
        if (!this.rain$shouldAnimateChat()) {
            return 0;
        }

        long i = System.currentTimeMillis();
        if (this.rain$chatOpenAnimationStart < 0L) {
            this.rain$chatOpenAnimationStart = i;
        }

        double d0 = Math.min((i - this.rain$chatOpenAnimationStart) / 160.0, 1.0);
        double d1 = 1.0 - Math.pow(1.0 - d0, 2.0);
        return (int) Math.round((1.0 - d1) * 14.0);
    }

    public boolean mouseReleased(Click click) {
        boolean flag = click.button() == 0 && ItemViewModelModule.INSTANCE.endChatDrag();
        return flag || super.mouseReleased(click);
    }

    @Unique
    private boolean rain$shouldAnimateChat() {
        return InterfaceAnimationModule.INSTANCE.isEnabled()
                && (Boolean) InterfaceAnimationModule.INSTANCE.getAnimateChat().getValue();
    }

    @Redirect(
            method = "render",
            at =
                    @At(
                            value = "INVOKE",
                            target = "Lnet/minecraft/client/gui/DrawContext;fill(IIIII)V"))
    private void rain$animateChatInputBackground(
            DrawContext drawcontext, int i, int j, int k, int l, int i1) {
        int j1 = this.rain$getChatAnimationOffset();
        drawcontext.fill(i, j + j1, k, l + j1, i1);
    }

    @Inject(method = "render", at = @At("RETURN"))
    private void rain$restoreChatInput(
            DrawContext drawcontext, int i, int j, float f, CallbackInfo callbackinfo) {
        if (this.chatField != null && this.rain$chatRenderOffset != 0) {
            this.chatField.setY(this.chatField.getY() - this.rain$chatRenderOffset);
        }

        this.rain$chatRenderOffset = 0;
    }

    @Inject(
            method = "render",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/gui/screen/Screen;render(Lnet/minecraft/client/gui/DrawContext;IIF)V",
                            shift = Shift.AFTER))
    private void rain$renderPasswordPanels(
            DrawContext drawcontext, int i, int j, float f, CallbackInfo callbackinfo) {
        if (SensitiveTextMasker.INSTANCE.shouldMask()
                && this.chatField != null
                && this.textRenderer != null) {
            String s = this.chatField.getText();
            if (s != null && !s.isEmpty()) {
                List list = SensitiveTextMasker.INSTANCE.findSensitiveRanges(s);
                if (!list.isEmpty()) {
                    int k =
                            ((TextFieldWidgetAccessor) (Object) this.chatField)
                                    .rain$getFirstCharacterIndex();
                    if (k < s.length()) {
                        int l = this.chatField.getInnerWidth();
                        int i1 = this.textRenderer.trimToWidth(s.substring(k), l).length();
                        int j1 = k + i1;
                        int k1 = this.chatField.getX() + (this.chatField.drawsBackground() ? 4 : 0);
                        int l1 = this.chatField.getY() + (this.chatField.getHeight() - 9) / 2 + -1;
                        int i2 = l1 + 9;

                        for (int[] aint : (java.util.List<int[]>) list) {
                            if (aint != null && aint.length >= 2) {
                                int j2 = Math.max(aint[0], k);
                                int k2 = Math.min(aint[1], j1);
                                if (k2 > j2) {
                                    for (int l2 = j2; l2 < k2; l2++) {
                                        int i3 =
                                                k1 + this.textRenderer.getWidth(s.substring(k, l2));
                                        int j3 =
                                                k1
                                                        + this.textRenderer.getWidth(
                                                                s.substring(k, l2 + 1));
                                        if (j3 > i3) {
                                            drawcontext.fill(i3, l1, j3, i2, -16777216);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Inject(method = "removed", at = @At("TAIL"))
    private void rain$stopViewModelDrag(CallbackInfo callbackinfo) {
        ItemViewModelModule.INSTANCE.endChatDrag();
    }

    @Inject(method = "mouseClicked", at = @At("HEAD"), cancellable = true)
    private void rain$startViewModelDrag(
            Click click, boolean flag, CallbackInfoReturnable<Boolean> callbackinforeturnable) {
        if (click.button() == 0
                && ItemViewModelModule.INSTANCE.beginChatDrag(
                        click.x(), click.y(), this.width, this.height)) {
            callbackinforeturnable.setReturnValue(true);
        }
    }

    protected MixinChatScreen(Text text) {
        super(text);
        this.rain$chatRenderOffset = 0;
    }

    public boolean mouseDragged(Click click, double d0, double d1) {
        return click.button() == 0
                        && ItemViewModelModule.INSTANCE.dragChatItem(
                                click.x(), click.y(), this.width, this.height)
                ? true
                : super.mouseDragged(click, d0, d1);
    }

    @Inject(method = "init", at = @At("TAIL"))
    private void rain$initChatAnimation(CallbackInfo callbackinfo) {
        this.rain$chatOpenAnimationStart = System.currentTimeMillis();
    }

    @Inject(method = "render", at = @At("HEAD"))
    private void rain$offsetChatInput(
            DrawContext drawcontext, int i, int j, float f, CallbackInfo callbackinfo) {
        if (this.chatField != null) {
            this.rain$chatRenderOffset = this.rain$getChatAnimationOffset();
            if (this.rain$chatRenderOffset != 0) {
                this.chatField.setY(this.chatField.getY() + this.rain$chatRenderOffset);
            }
        }
    }
}

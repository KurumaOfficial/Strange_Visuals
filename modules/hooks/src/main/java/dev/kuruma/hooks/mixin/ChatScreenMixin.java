package dev.kuruma.hooks.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import dev.kuruma.hooks.ChatStacking;
import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.CommandSuggestions;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.input.MouseButtonEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * The chat screen is where HUD elements are dragged, as in style 1, and where the chat translator's
 * bar sits over the chat line ({@link dev.kuruma.api.client.ChatTranslation}).
 */
@Mixin(ChatScreen.class)
public abstract class ChatScreenMixin {

    @org.spongepowered.asm.mixin.Shadow
    protected net.minecraft.client.gui.components.EditBox input;

    /** How far the input is moved below its place by the interface motion now. */
    @org.spongepowered.asm.mixin.Unique
    private int kuruma$inputShift;

    @Inject(method = "mouseClicked", at = @At("HEAD"), cancellable = true)
    private void kuruma$translatorClick(MouseButtonEvent event, boolean doubleClick, CallbackInfoReturnable<Boolean> callbackInfo) {
        net.minecraft.client.gui.screens.Screen screen = (net.minecraft.client.gui.screens.Screen) (Object) this;
        if (dev.kuruma.hooks.ChatEmojis.click(event.x(), event.y(), event.button(), screen.width, screen.height, input)
            || RuntimeBridge.translatorClick(event.x(), event.y(), event.button(), screen.width, screen.height, input.getValue())
            || ChatStacking.copyClicked(event.x(), event.y(), event.button(), screen.height)) {
            callbackInfo.setReturnValue(true);
        }
    }

    @Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true)
    private void kuruma$translatorKey(net.minecraft.client.input.KeyEvent event, CallbackInfoReturnable<Boolean> callbackInfo) {
        if (dev.kuruma.hooks.ChatEmojis.key(event.key(), event.hasControlDown(), input)
            || RuntimeBridge.translatorKey(event.key(), event.hasControlDown())
            || input.getValue().isEmpty() && RuntimeBridge.hudKey(event.key(), event.hasControlDown(), event.hasShiftDown())) {
            callbackInfo.setReturnValue(true);
        }
    }

    /** The text changed: the emoji hint searches the names again. */
    @Inject(method = "onEdited", at = @At("TAIL"))
    private void kuruma$emojiEdited(String text, CallbackInfo callbackInfo) {
        dev.kuruma.hooks.ChatEmojis.edited(input);
    }

    /** A key may have moved the cursor without changing the text. */
    @Inject(method = "keyPressed", at = @At("RETURN"))
    private void kuruma$emojiCursorKey(net.minecraft.client.input.KeyEvent event, CallbackInfoReturnable<Boolean> callbackInfo) {
        dev.kuruma.hooks.ChatEmojis.edited(input);
    }

    /** A click may have moved the cursor without changing the text. */
    @Inject(method = "mouseClicked", at = @At("RETURN"))
    private void kuruma$emojiCursorClick(MouseButtonEvent event, boolean doubleClick, CallbackInfoReturnable<Boolean> callbackInfo) {
        dev.kuruma.hooks.ChatEmojis.edited(input);
    }

    @ModifyVariable(method = "handleChatInput", at = @At("HEAD"), argsOnly = true)
    private String kuruma$fixCommandLayout(String message) {
        dev.kuruma.api.client.OverrideSlots.ChatValue chat = RuntimeBridge.override(dev.kuruma.api.client.OverrideSlots.CHAT);
        return chat != null && chat.fixCommandLayout() ? dev.kuruma.hooks.CommandLayout.fix(message) : message;
    }

    @Inject(method = "handleChatInput", at = @At("HEAD"), cancellable = true)
    private void kuruma$translate(String message, boolean addToHistory, CallbackInfo callbackInfo) {
        if (RuntimeBridge.translatorSend(message, addToHistory)) {
            callbackInfo.cancel();
        }
    }

    @ModifyExpressionValue(method = "updateNarrationState", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/gui/components/EditBox;getValue()Ljava/lang/String;"))
    private String kuruma$narrateMaskedText(String value) {
        return RuntimeBridge.maskChatInput(input, value);
    }

    @WrapWithCondition(method = "render", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/gui/components/CommandSuggestions;render(Lnet/minecraft/client/gui/GuiGraphics;II)V"))
    private boolean kuruma$showSuggestions(CommandSuggestions suggestions, GuiGraphics graphics, int mouseX, int mouseY) {
        return !RuntimeBridge.hideAuthSuggestions(input);
    }

    @Inject(method = "render", at = @At("HEAD"))
    private void kuruma$editHud(GuiGraphics graphics, int mouseX, int mouseY, float partialTick, CallbackInfo callbackInfo) {
        RuntimeBridge.editHud(graphics, mouseX, mouseY, input.getValue().isEmpty());
    }

    @Inject(method = "mouseClicked", at = @At("HEAD"), cancellable = true)
    private void kuruma$grabHud(MouseButtonEvent event, boolean doubleClick, CallbackInfoReturnable<Boolean> callbackInfo) {
        if (RuntimeBridge.grabHud(event.x(), event.y(), event.button(), input.getValue().isEmpty())) {
            callbackInfo.setReturnValue(true);
        }
    }

    @Inject(method = "mouseScrolled", at = @At("HEAD"), cancellable = true)
    private void kuruma$handWheel(double x, double y, double horizontal, double vertical,
                                  CallbackInfoReturnable<Boolean> callbackInfo) {
        net.minecraft.client.gui.screens.Screen screen = (net.minecraft.client.gui.screens.Screen) (Object) this;
        if (dev.kuruma.hooks.ChatEmojis.scroll(x, y, vertical, screen.width, screen.height)) {
            callbackInfo.setReturnValue(true);
        } else if (input.getValue().isEmpty() && RuntimeBridge.scrollHand(x, y, vertical)) {
            callbackInfo.setReturnValue(true);
        }
    }

    @Inject(method = "removed", at = @At("HEAD"))
    private void kuruma$releaseHud(CallbackInfo callbackInfo) {
        dev.kuruma.hooks.ChatEmojis.closed();
        RuntimeBridge.releaseHud();
    }

    @Inject(method = "render", at = @At("HEAD"))
    private void kuruma$rise(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTick,
                             org.spongepowered.asm.mixin.injection.callback.CallbackInfo callback) {
        graphics.pose().pushMatrix();
        dev.kuruma.hooks.RuntimeBridge.transformChat(graphics.pose(), graphics.guiHeight());
        int shift = RuntimeBridge.chatInputOffset();
        if (shift != kuruma$inputShift) {
            input.setY(input.getY() - kuruma$inputShift + shift);
            kuruma$inputShift = shift;
        }
    }

    /** A new layout builds a new input at its place; the motion starts again from there. */
    @Inject(method = "init", at = @At("TAIL"))
    private void kuruma$laidOut(CallbackInfo callbackInfo) {
        kuruma$inputShift = 0;
        input.setWidth(input.getWidth() - dev.kuruma.hooks.ChatEmojis.inputReserve());
        RuntimeBridge.chatOpened();
    }

    @Inject(method = "render", at = @At("RETURN"))
    private void kuruma$translatorBar(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTick,
                                      org.spongepowered.asm.mixin.injection.callback.CallbackInfo callback) {
        RuntimeBridge.translatorBar(graphics, mouseX, mouseY, graphics.guiWidth(), graphics.guiHeight(), input.getValue());
        dev.kuruma.hooks.ChatEmojis.draw(graphics, mouseX, mouseY, graphics.guiWidth(), graphics.guiHeight(), input);
    }

    @Inject(method = "render", at = @At("RETURN"))
    private void kuruma$risen(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTick,
                              org.spongepowered.asm.mixin.injection.callback.CallbackInfo callback) {
        graphics.pose().popMatrix();
    }
}

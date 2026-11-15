package dev.kuruma.hooks.mixin;

import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.input.KeyEvent;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Forwards key presses of the game window to the runtime while no screen is open.
 *
 * <p>Only a fresh press is forwarded: a held key repeats and a release is none of the runtime's
 * business. When the runtime acts on the press, vanilla never sees it, so a key that opens the menu
 * cannot also trigger its normal action.
 */
@Mixin(KeyboardHandler.class)
public abstract class KeyboardHandlerMixin {

    @Inject(method = "keyPress", at = @At("HEAD"), cancellable = true)
    private void kuruma$keyPress(long window, int action, KeyEvent event, CallbackInfo callbackInfo) {
        if (action != GLFW.GLFW_PRESS || event.key() == GLFW.GLFW_KEY_UNKNOWN) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.screen != null || window != minecraft.getWindow().handle()) {
            return;
        }
        if (RuntimeBridge.press(event.key())) {
            callbackInfo.cancel();
        }
    }
}

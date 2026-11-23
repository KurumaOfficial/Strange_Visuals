package kotakbaz.rain.mixin;

import kotakbaz.rain.client.RainClient;
import kotakbaz.rain.event.EventBus;
import kotakbaz.rain.event.impl.KeyEvent;
import kotakbaz.rain.input.KeybindDispatcher;
import kotakbaz.rain.module.modules.render.ZoomModule;
import kotakbaz.rain.ui.emote.EmoteWheel;

import net.minecraft.client.Mouse;
import net.minecraft.client.input.MouseInput;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Mouse.class)
public class MixinMouse {
    @Inject(method = "onMouseScroll", at = @At("HEAD"), cancellable = true)
    public void onScroll(long i, double d0, double d1, CallbackInfo callbackinfo) {
        if (EmoteWheel.INSTANCE.capturesMouseInput()) {
            callbackinfo.cancel();
        } else if (RainClient.INSTANCE.getCustomScreen() != null) {
            RainClient.INSTANCE
                    .getCustomScreen()
                    .onMouseScroll(
                            KeybindDispatcher.INSTANCE.mouseX(),
                            KeybindDispatcher.INSTANCE.mouseY(),
                            (float) d1);
            callbackinfo.cancel();
        } else {
            if (ZoomModule.INSTANCE.handleMouseScroll(d1)) {
                callbackinfo.cancel();
            }
        }
    }

    @Inject(method = "onMouseButton", at = @At("HEAD"), cancellable = true)
    public void onMouse(long i, MouseInput mouseinput, int j, CallbackInfo callbackinfo) {
        KeyEvent keyEvent = new KeyEvent();
        keyEvent.put(KeyEvent.Companion.getBUTTON(), mouseinput.button());
        keyEvent.put(KeyEvent.Companion.getMOUSE(), true);
        keyEvent.put(KeyEvent.Companion.getRELEASE(), j == 0);
        EventBus.INSTANCE.post(keyEvent);
        if (RainClient.INSTANCE.getCustomScreen() != null
                || EmoteWheel.INSTANCE.capturesMouseInput()) {
            callbackinfo.cancel();
        }
    }
}

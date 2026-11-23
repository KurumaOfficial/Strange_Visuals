package kotakbaz.rain.mixin;

import kotakbaz.rain.client.RainClient;
import kotakbaz.rain.event.EventBus;
import kotakbaz.rain.event.impl.KeyEvent;

import net.minecraft.client.Keyboard;
import net.minecraft.client.input.KeyInput;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Keyboard.class)
public class MixinKeyboard {
    @Inject(method = "onKey", at = @At("HEAD"), cancellable = true)
    public void onKey(long i, int j, KeyInput keyinput, CallbackInfo callbackinfo) {
        boolean flag = RainClient.INSTANCE.getCustomScreen() != null;
        KeyEvent keyEvent = new KeyEvent();
        keyEvent.put(KeyEvent.Companion.getBUTTON(), keyinput.key());
        keyEvent.put(KeyEvent.Companion.getMOUSE(), false);
        keyEvent.put(KeyEvent.Companion.getRELEASE(), j == 0);
        EventBus.INSTANCE.post(keyEvent);
        if (flag || RainClient.INSTANCE.getCustomScreen() != null) {
            callbackinfo.cancel();
        }
    }
}

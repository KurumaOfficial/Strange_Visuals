package kotakbaz.rain.mixin;

import kotakbaz.rain.event.EventBus;
import kotakbaz.rain.event.impl.DropItemEvent;
import kotakbaz.rain.event.impl.PlayerUpdateEvent;

import net.minecraft.client.network.ClientPlayerEntity;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientPlayerEntity.class)
public class MixinClientPlayerEntity {
    @Inject(method = "tick", at = @At("HEAD"))
    public void tickHook(CallbackInfo callbackinfo) {
        EventBus.INSTANCE.post(new PlayerUpdateEvent());
    }

    @Inject(method = "dropSelectedItem", at = @At("HEAD"), cancellable = true)
    private void rain$lockSlotOnDrop(
            boolean flag, CallbackInfoReturnable<Boolean> callbackinforeturnable) {
        ClientPlayerEntity clientplayerentity = (ClientPlayerEntity) (Object) this;
        DropItemEvent dropItemEvent =
                new DropItemEvent(clientplayerentity.getInventory().getSelectedSlot(), flag);
        EventBus.INSTANCE.post(dropItemEvent);
        if (dropItemEvent.getCancel()) {
            callbackinforeturnable.setReturnValue(false);
        }
    }
}

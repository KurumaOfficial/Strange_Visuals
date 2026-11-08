package dev.kuruma.hooks.mixin;

import dev.kuruma.api.render.EndCrystalService;
import dev.kuruma.core.KurumaCore;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Forwards crystal removal/disconnect events to the EndCrystal break-phantom tracker.
 */
@Mixin(ClientLevel.class)
public abstract class ClientLevelMixin {
    @Inject(method = "removeEntity", at = @At("HEAD"))
    private void kuruma$crystalRemoved(
        int entityId,
        Entity.RemovalReason reason,
        CallbackInfo callbackInfo
    ) {
        EndCrystalService service = KurumaCore.endCrystalService();
        if (service == null || !service.active()) {
            return;
        }
        Entity entity = ((ClientLevel) (Object) this).getEntity(entityId);
        if (entity instanceof EndCrystal crystal) {
            service.crystalRemoved(crystal.getX(), crystal.getY(), crystal.getZ());
        }
    }

    @Inject(method = "disconnect", at = @At("HEAD"))
    private void kuruma$clearCrystals(Component reason, CallbackInfo callbackInfo) {
        EndCrystalService service = KurumaCore.endCrystalService();
        if (service != null) {
            service.clearTracking();
        }
    }
}

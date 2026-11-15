package dev.kuruma.hooks.mixin;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.multiplayer.ClientLevel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/**
 * Pins the time of day while it is overridden.
 *
 * <p>Every write of the client's day time - the server's time packet and the local tick between
 * packets - stores the overriding time instead, so the sky never drifts back between packets.
 */
@Mixin(ClientLevel.ClientLevelData.class)
public abstract class ClientLevelDataMixin {

    @ModifyVariable(method = "setDayTime", at = @At("HEAD"), argsOnly = true)
    private long kuruma$pinDayTime(long dayTime) {
        Long pinned = RuntimeBridge.override(OverrideSlots.DAY_TIME);
        return pinned == null ? dayTime : pinned;
    }
}

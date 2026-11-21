package dev.kuruma.hooks.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.multiplayer.ClientLevel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Returns the visual day time while it is overridden. The stored clock continues to track the
 * server and can be restored immediately when the override is cleared.
 */
@Mixin(ClientLevel.ClientLevelData.class)
public abstract class ClientLevelDataMixin {

    @ModifyReturnValue(method = "getDayTime", at = @At("RETURN"))
    private long kuruma$pinDayTime(long dayTime) {
        Long pinned = RuntimeBridge.override(OverrideSlots.DAY_TIME);
        return pinned == null ? dayTime : pinned;
    }
}

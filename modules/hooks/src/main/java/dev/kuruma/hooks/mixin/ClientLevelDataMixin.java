package dev.kuruma.hooks.mixin;

import dev.kuruma.api.render.TimeService;
import dev.kuruma.core.KurumaCore;
import net.minecraft.client.multiplayer.ClientLevel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/**
 * Replaces the client day-time argument with the configured hour.
 *
 * <p>Soup overrode {@code ClientWorld.Properties.setTimeOfDay} on 1.21.4; 1.21.11 stores the same
 * value through {@code ClientLevel.ClientLevelData.setDayTime}. The hook is a no-op while the
 * feature is disabled.</p>
 */
@Mixin(ClientLevel.ClientLevelData.class)
public abstract class ClientLevelDataMixin {
    @ModifyVariable(method = "setDayTime", at = @At("HEAD"), argsOnly = true)
    private long kuruma$time(long dayTime) {
        TimeService time = KurumaCore.timeService();
        if (time == null || !time.active()) {
            return dayTime;
        }
        return (long) time.hours() * 1000L;
    }
}

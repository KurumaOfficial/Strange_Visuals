/**
 * Mixin для MinecraftClient — прокидывает событие тика.
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.hooks.mixin;

import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.event.events.TickEvent;
import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftClient.class)
public abstract class MixinMinecraftClient {

    /**
     * Инжектим в конец игрового тика.
     */
    @Inject(
        method = "tick",
        at = @At("TAIL")
    )
    private void holo$onTick(CallbackInfo ci) {
        HoloCoreAccessor core = HoloCoreAccessor.getInstance();
        if (core == null || !core.isInitialized()) {
            return;
        }

        // Используем синглтон для избежания аллокаций
        core.events().publish(TickEvent.INSTANCE);
    }
}

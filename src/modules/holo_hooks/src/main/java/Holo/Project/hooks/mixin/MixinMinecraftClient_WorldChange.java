/**
 * Mixin для {@link MinecraftClient} — прокидывает событие смены мира.
 *
 * <p>Метод {@code setWorld(ClientWorld)} принадлежит {@link MinecraftClient},
 * а не {@code ClientWorld}; имя класса отражает фактический target.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.hooks.mixin;

import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.event.events.WorldChangeEvent;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftClient.class)
public abstract class MixinMinecraftClient_WorldChange {

    /**
     * Инжектим при установке мира — публикуем {@link WorldChangeEvent}.
     */
    @Inject(
        method = "setWorld",
        at = @At("HEAD")
    )
    private void holo$onWorldChange(ClientWorld world, CallbackInfo ci) {
        HoloCoreAccessor core = HoloCoreAccessor.getInstance();
        if (core == null || !core.isInitialized()) {
            return;
        }

        MinecraftClient client = (MinecraftClient) (Object) this;
        ClientWorld previousWorld = client.world;

        core.events().publish(
            new WorldChangeEvent(previousWorld, world)
        );
    }
}

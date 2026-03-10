/**
 * Mixin для InGameHud — прокидывает событие рендеринга HUD.
 *
 * <p>Минимальная логика — только публикация события в EventBus.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.hooks.mixin;

import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.event.events.RenderHudEvent;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public abstract class MixinInGameHud {

    /**
     * Инжектим после рендеринга основного HUD.
     */
    @Inject(
        method = "render",
        at = @At("TAIL")
    )
    private void holo$onRenderHud(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        HoloCoreAccessor core = HoloCoreAccessor.getInstance();
        if (core == null || !core.isInitialized()) {
            return;
        }

        // Публикуем событие — Core обработает и вызовет фичи
        core.events().publish(
            new RenderHudEvent(context, tickCounter.getTickDelta(true))
        );
    }
}

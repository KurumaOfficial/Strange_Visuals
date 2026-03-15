/**
 * MixinHandledScreen_Trinket — инъекция мышиных событий Trinket.
 *
 * <p>Цель — {@link net.minecraft.client.gui.screen.ingame.HandledScreen}, а не
 * {@link net.minecraft.client.gui.screen.ingame.InventoryScreen}, потому что
 * {@code mouseClicked}/{@code mouseReleased}/{@code mouseDragged} объявлены в
 * {@code HandledScreen} и НЕ переопределены в {@code InventoryScreen}.
 * Mixin ищет методы только в точном целевом классе — инъекция в InventoryScreen
 * привела бы к {@code InvalidInjectionException} (не находит метод в refmap).</p>
 *
 * <p>Каждый инжект сразу проверяет {@code instanceof InventoryScreen}, чтобы
 * хук срабатывал только на экране инвентаря игрока.</p>
 *
 * @author Kuruma (порт F049 Trinket)
 * @since 4.0.0
 */
package Holo.Project.hooks.mixin;

import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.feature.settings.TrinketRenderService;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Optional;

@Mixin(HandledScreen.class)
public abstract class MixinHandledScreen_Trinket {

    // ── Service accessor ──────────────────────────────────────────────────

    @Unique
    private Optional<TrinketRenderService> holo$trinketService() {
        HoloCoreAccessor core = HoloCoreAccessor.getInstance();
        if (core == null || !core.isInitialized()) return Optional.empty();
        return core.services().get(TrinketRenderService.class);
    }

    // ── mouseClicked ──────────────────────────────────────────────────────

    /**
     * Начинает drag-захват Trinket и блокирует клик по слотам если курсор
     * над иконкой (1:1 с SurvivalInventoryMixin.mouseClicked).
     */
    @Inject(method = "mouseClicked", at = @At("HEAD"), cancellable = true)
    private void holo$mouseClicked(double mouseX, double mouseY, int button,
                                   CallbackInfoReturnable<Boolean> cir) {
        if (!((Object) this instanceof InventoryScreen)) return;
        Optional<TrinketRenderService> opt = holo$trinketService();
        if (opt.isEmpty()) return;
        TrinketRenderService t = opt.get();
        if (!t.isActive()) return;
        t.handleMouseClick(mouseX, mouseY, button);
        // Блокируем клик по инвентарю если курсор над иконкой Trinket
        if (t.isMouseOver(mouseX, mouseY)) {
            cir.setReturnValue(true);
        }
    }

    // ── mouseReleased ─────────────────────────────────────────────────────

    /**
     * Применяет throw-velocity при отпускании кнопки мыши
     * (1:1 с SurvivalInventoryMixin.mouseReleased).
     */
    @Inject(method = "mouseReleased", at = @At("HEAD"))
    private void holo$mouseReleased(double mouseX, double mouseY, int button,
                                    CallbackInfoReturnable<Boolean> cir) {
        if (!((Object) this instanceof InventoryScreen)) return;
        holo$trinketService().ifPresent(t -> t.handleMouseRelease(mouseX, mouseY, button));
    }

    // ── mouseDragged ──────────────────────────────────────────────────────

    /**
     * Форвардинг mouseDragged — позиция обновляется в {@code renderInInventory}
     * (1:1 с SurvivalInventoryMixin.mouseDragged).
     */
    @Inject(method = "mouseDragged", at = @At("HEAD"))
    private void holo$mouseDragged(double mouseX, double mouseY, int button,
                                   double deltaX, double deltaY,
                                   CallbackInfoReturnable<Boolean> cir) {
        if (!((Object) this instanceof InventoryScreen)) return;
        holo$trinketService().ifPresent(t ->
                t.handleMouseDrag(mouseX, mouseY, button, deltaX, deltaY));
    }
}

/**
 * Mixin for ItemCooldownManager — forwards cooldown events to CoolDownsFeature.
 *
 * <h2>F009 CoolDowns integration:</h2>
 * <p>Injects at HEAD of {@code set(ItemStack, int)} (public API, called when a cooldown
 * is applied to an item). Looks up {@code CoolDownsHudSettings} from the service registry
 * and delegates the event, mirroring the original's {@code packet(PacketEvent)} handler.</p>
 *
 * <h2>Известные расхождения (GAP):</h2>
 * <ul>
 *   <li>In MC 1.21.4, {@code set(ItemStack, int)} is the public entry point; the internal
 *       {@code set(ItemCooldownEntry, int)} handles grouping. If the public signature changes
 *       in future versions, this inject target needs updating.</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.hooks.mixin;

import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.feature.settings.CoolDownsHudSettings;
import net.minecraft.entity.player.ItemCooldownManager;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemCooldownManager.class)
public abstract class MixinItemCooldownManager {

    /**
     * Intercepts {@link ItemCooldownManager#set(ItemStack, int)} to notify
     * {@code CoolDownsFeature} of the new cooldown.
     *
     * <p>Only fires for {@code durationTicks > 0} (duration == 0 means clear, handled by
     * the feature's {@code onTick()} expiry check via {@code isCoolingDown()}).</p>
     */
    @Inject(method = "set(Lnet/minecraft/item/ItemStack;I)V", at = @At("HEAD"))
    private void holo$onCooldownSet(ItemStack stack, int durationTicks, CallbackInfo ci) {
        if (durationTicks <= 0) return;

        HoloCoreAccessor core = HoloCoreAccessor.getInstance();
        if (core == null || !core.isInitialized()) return;

        core.services().get(CoolDownsHudSettings.class)
            .ifPresent(s -> s.onCooldownSet(stack, durationTicks));
    }
}

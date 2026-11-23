package kotakbaz.rain.mixin;

import kotakbaz.rain.ui.tooltip.ContainerTooltipComponent;
import kotakbaz.rain.ui.tooltip.ContainerTooltipData;

import net.minecraft.client.gui.tooltip.TooltipComponent;
import net.minecraft.item.tooltip.TooltipData;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(TooltipComponent.class)
public interface MixinClientTooltipComponent {
    @Inject(
            method =
                    "of(Lnet/minecraft/item/tooltip/TooltipData;)Lnet/minecraft/client/gui/tooltip/TooltipComponent;",
            at = @At("HEAD"),
            cancellable = true)
    private static void rain$createShulkerPreview(
            TooltipData tooltipdata,
            CallbackInfoReturnable<TooltipComponent> callbackinforeturnable) {
        if (tooltipdata instanceof ContainerTooltipData containerTooltipData) {
            callbackinforeturnable.setReturnValue(
                    new ContainerTooltipComponent(containerTooltipData));
        }
    }
}

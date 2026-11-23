package me.mioclient.mixin;

import me.mioclient.TooltipsModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.component.type.BundleContentsComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BundleContentsComponent.class)
public abstract class MioType1903 {
   private static TooltipsModule m$$DU19ZLS4w2SvTRhu99gKRPXZXfnfOIjrTe101pwCjY3O5QkqWhwmUuk6iXtMAIxUOn8AhQxRBDzEHg0rNWRj0nBbRxmDNl7xS;

   @Shadow
   public abstract int size();

   @Inject(method = "getNumberOfStacksShown()I", at = @At("HEAD"), cancellable = true)
   private void m$$VzuGEw6f0oKo5OLqk5sACQr9LQHPg3Qc8HhwotLIQj5JXB2qtiq3xzjlEgyJHGrlnNgWdwwfNlpx6ttdWyXwxa3j0loZzd98l(CallbackInfoReturnable var1) {
      if (((TooltipsModule)NativeBridge.module(TooltipsModule.class)).isToggled()
         && (Boolean)((TooltipsModule)NativeBridge.module(TooltipsModule.class))
            .m$$Qmsw4nJatK6Ck8bXRD4xKdrXD2oYn5fGalkAW9Ik8JKJELaNBx16pAKmrj6BYEdDH8CfoL5XlyHnZqeOoYYdsobaUjSOb2FEH
            .getValue()) {
         var1.setReturnValue(this.size());
      }
   }
}

package me.mioclient.mixin;

import java.util.function.Supplier;
import me.mioclient.MioContract1746;
import net.minecraft.text.TextColor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(TextColor.class)
public class MioType1818 implements MioContract1746 {
   @Unique
   private Supplier m$$K82RPGQaVNSyXbf0zabzhXQEVV2QJUQjrodX3c6kLv7bjWmAvWWtFrJJ4oIRzGmPplUU76FEUgoTrFYVnxVyL7FUH4m3rpAdh = null;
   private static int protectionSeed;

   @Inject(method = "getRgb()I", at = @At("HEAD"), cancellable = true)
   private void m$$LvJiA5cH14Il6ql2knEW4c9jLY1oK6MKY0TBcC3C9yafGnu45MfEWSQQeC6DcyCdu1HKDXO3WoFwZpRWrVrjKisJsXRdvidzp(CallbackInfoReturnable var1) {
      if (this.m$$K82RPGQaVNSyXbf0zabzhXQEVV2QJUQjrodX3c6kLv7bjWmAvWWtFrJJ4oIRzGmPplUU76FEUgoTrFYVnxVyL7FUH4m3rpAdh != null) {
         var1.setReturnValue((Integer)this.m$$K82RPGQaVNSyXbf0zabzhXQEVV2QJUQjrodX3c6kLv7bjWmAvWWtFrJJ4oIRzGmPplUU76FEUgoTrFYVnxVyL7FUH4m3rpAdh.get());
      }
   }

   @Override
   public Supplier getSupplier() {
      return this.m$$K82RPGQaVNSyXbf0zabzhXQEVV2QJUQjrodX3c6kLv7bjWmAvWWtFrJJ4oIRzGmPplUU76FEUgoTrFYVnxVyL7FUH4m3rpAdh;
   }

   @Override
   public void setSupplier(Supplier var1) {
      this.m$$K82RPGQaVNSyXbf0zabzhXQEVV2QJUQjrodX3c6kLv7bjWmAvWWtFrJJ4oIRzGmPplUU76FEUgoTrFYVnxVyL7FUH4m3rpAdh = var1;
   }
}

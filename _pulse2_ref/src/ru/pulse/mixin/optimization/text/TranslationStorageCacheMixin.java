package ru.pulse.mixin.optimization.text;

import net.minecraft.client.resources.language.ClientLanguage;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.util.FormattedCharSequence;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pulse.nI;

@Mixin({ClientLanguage.class})
public class TranslationStorageCacheMixin {
   @Unique
   private nI pulse$reorders;

   @Unique
   private nI pulse$reorders() {
      nI var1 = this.pulse$reorders;
      if (var1 == null) {
         var1 = new nI();
         this.pulse$reorders = var1;
      }

      return var1;
   }

   @Inject(
      method = {"getVisualOrder"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void pulse$cachedOrder(FormattedText var1, CallbackInfoReturnable<FormattedCharSequence> var2) {
      if (var1 instanceof Component var3 && !nI.a()) {
         FormattedCharSequence var4 = this.pulse$reorders().a(var3);
         if (var4 != null) {
            var2.setReturnValue(var4);
         }
      }
   }

   @Inject(
      method = {"getVisualOrder"},
      at = {@At("RETURN")}
   )
   private void pulse$storeOrder(FormattedText var1, CallbackInfoReturnable<FormattedCharSequence> var2) {
      if (var1 instanceof Component var3 && !nI.a()) {
         this.pulse$reorders().a(var3, (FormattedCharSequence)var2.getReturnValue());
      }
   }
}

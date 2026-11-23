package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import me.mioclient.MioContract1086;
import net.minecraft.client.gui.hud.ChatHud.Interactable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Interactable.class)
public class MioType1810 implements MioContract1086 {
   @Unique
   private int m$$LvJiA5cH14Il6ql2knEW4c9jLY1oK6MKY0TBcC3C9yafGnu45MfEWSQQeC6DcyCdu1HKDXO3WoFwZpRWrVrjKisJsXRdvidzp;
   private static int protectionSeed;

   @Override
   public void mio$updateX(int var1) {
      this.m$$LvJiA5cH14Il6ql2knEW4c9jLY1oK6MKY0TBcC3C9yafGnu45MfEWSQQeC6DcyCdu1HKDXO3WoFwZpRWrVrjKisJsXRdvidzp = var1;
   }

   @ModifyExpressionValue(method = "text", at = @At(value = "CONSTANT", args = "intValue=0"))
   private int m$$Dn9M0JYOq3k6wN6twaASj1459JDW56rUqkAnjdWwdTnm4Uz1LDJ0rr8ABxgDyWnAZCwvJ2oz9HPxLKPhXRVsrk2lkbdrYA2jJ(int var1) {
      return this.m$$LvJiA5cH14Il6ql2knEW4c9jLY1oK6MKY0TBcC3C9yafGnu45MfEWSQQeC6DcyCdu1HKDXO3WoFwZpRWrVrjKisJsXRdvidzp != 0
         ? this.m$$LvJiA5cH14Il6ql2knEW4c9jLY1oK6MKY0TBcC3C9yafGnu45MfEWSQQeC6DcyCdu1HKDXO3WoFwZpRWrVrjKisJsXRdvidzp
         : var1;
   }
}

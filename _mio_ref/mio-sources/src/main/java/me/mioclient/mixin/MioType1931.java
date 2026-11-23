package me.mioclient.mixin;

import me.mioclient.MioContract1766;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.registry.entry.RegistryEntry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(StatusEffectInstance.class)
public class MioType1931 implements MioContract1766 {
   @Shadow
   private int duration;
   @Unique
   private int m$$You6RCKrvMAlLOV1qxOlFT8etLUVvcStVn4TIgqjoRapeY6bdfG44BeSuIUXCLY2lKbS9k91AJsoK1CktKvSKYvrjarGalgHh;
   private static int protectionSeed;

   @Inject(method = "<init>(Lnet/minecraft/registry/entry/RegistryEntry;IIZZZLnet/minecraft/entity/effect/StatusEffectInstance;)V", at = @At("TAIL"))
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      RegistryEntry var1, int var2, int var3, boolean var4, boolean var5, boolean var6, StatusEffectInstance var7, CallbackInfo var8
   ) {
      this.m$$You6RCKrvMAlLOV1qxOlFT8etLUVvcStVn4TIgqjoRapeY6bdfG44BeSuIUXCLY2lKbS9k91AJsoK1CktKvSKYvrjarGalgHh = var2;
   }

   @Inject(method = "copyFrom(Lnet/minecraft/entity/effect/StatusEffectInstance;)V", at = @At("TAIL"))
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      StatusEffectInstance var1, CallbackInfo var2
   ) {
      this.m$$You6RCKrvMAlLOV1qxOlFT8etLUVvcStVn4TIgqjoRapeY6bdfG44BeSuIUXCLY2lKbS9k91AJsoK1CktKvSKYvrjarGalgHh = var1.getDuration();
   }

   @Inject(
      method = "upgrade(Lnet/minecraft/entity/effect/StatusEffectInstance;)Z",
      at = @At(value = "FIELD", target = "Lnet/minecraft/entity/effect/StatusEffectInstance;duration:I", opcode = 181, shift = Shift.AFTER)
   )
   private void m$$2EXjjY3bVr78JFAp5tBAas7BOOHp9DIQGs7WoJlqEGP9S2IrYiib9Dxj9SD5ncd8vSIWpzG5oB0w3sbStKzXXFKTEdrFRbM53(CallbackInfoReturnable var1) {
      this.m$$You6RCKrvMAlLOV1qxOlFT8etLUVvcStVn4TIgqjoRapeY6bdfG44BeSuIUXCLY2lKbS9k91AJsoK1CktKvSKYvrjarGalgHh = this.duration;
   }

   @Override
   public float mio$getDurationRation() {
      return (float)this.duration / this.m$$You6RCKrvMAlLOV1qxOlFT8etLUVvcStVn4TIgqjoRapeY6bdfG44BeSuIUXCLY2lKbS9k91AJsoK1CktKvSKYvrjarGalgHh;
   }
}

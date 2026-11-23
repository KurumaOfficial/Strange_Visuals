package me.mioclient.mixin;

import me.mioclient.MioContract1416;
import me.mioclient.MioType0454;
import me.mioclient.MioType1140;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemStack.class)
public abstract class MioType1982 {
   private static int protectionSeed;

   @Shadow
   public abstract Item getItem();

   @Inject(method = "finishUsing(Lnet/minecraft/world/World;Lnet/minecraft/entity/LivingEntity;)Lnet/minecraft/item/ItemStack;", at = @At("HEAD"))
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      World var1, LivingEntity var2, CallbackInfoReturnable var3
   ) {
      if (var2 instanceof ClientPlayerEntity) {
         MioType0454.MioType0455 var4 = new MioType0454.MioType0455((ItemStack)(java.lang.Object)(this));
         MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
            .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var4);
      }
   }

   @Inject(method = "hasGlint()Z", at = @At("HEAD"), cancellable = true)
   private void m$$KyzlN4CZOYsM8qnlhDBE89RhcONlil21tRDbLiaeeKvXWpbogVqPRUwgYCK3Ece6JRwcA6blaUZeLMTFkIy0kga1p0J0WmQj6(CallbackInfoReturnable var1) {
      MioType1140.MioEnum1141 var2 = MioType1140.m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(
         this.getItem(), 216748601 - (protectionSeed & 65535) + (protectionSeed >>> 16 & 65535) ^ protectionSeed
      );
      if (var2 != null) {
         var1.setReturnValue(var2 == MioType1140.MioEnum1141.ALWAYS);
         var1.cancel();
      }
   }
}

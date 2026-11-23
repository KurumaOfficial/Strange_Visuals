package me.mioclient.mixin;

import me.mioclient.MioContract0950;
import net.minecraft.client.particle.BillboardParticle;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.world.ClientWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BillboardParticle.class)
public class MioType1911 implements MioContract0950 {
   @Shadow
   protected float alpha;
   @Unique
   private float m$$JsieKAYOHN38ZOy2bZ9BLebB9LExq4KKFe7lpitUf303cK4MHI1piUQmHR4Czm5c1pAx4DjwHnIKeOj2kljRe7VDsECNwBKA1;
   private static int protectionSeed;

   @Inject(method = "<init>(Lnet/minecraft/client/world/ClientWorld;DDDLnet/minecraft/client/texture/Sprite;)V", at = @At("TAIL"))
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      ClientWorld var1, double var2, double var4, double var6, Sprite var8, CallbackInfo var9
   ) {
      this.m$$JsieKAYOHN38ZOy2bZ9BLebB9LExq4KKFe7lpitUf303cK4MHI1piUQmHR4Czm5c1pAx4DjwHnIKeOj2kljRe7VDsECNwBKA1 = this.alpha;
   }

   @Inject(method = "<init>(Lnet/minecraft/client/world/ClientWorld;DDDDDDLnet/minecraft/client/texture/Sprite;)V", at = @At("TAIL"))
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      ClientWorld var1, double var2, double var4, double var6, double var8, double var10, double var12, Sprite var14, CallbackInfo var15
   ) {
      this.m$$JsieKAYOHN38ZOy2bZ9BLebB9LExq4KKFe7lpitUf303cK4MHI1piUQmHR4Czm5c1pAx4DjwHnIKeOj2kljRe7VDsECNwBKA1 = this.alpha;
   }

   @ModifyVariable(method = "setAlpha(F)V", at = @At("HEAD"), ordinal = 0, argsOnly = true)
   private float m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(float var1) {
      return var1 * this.m$$JsieKAYOHN38ZOy2bZ9BLebB9LExq4KKFe7lpitUf303cK4MHI1piUQmHR4Czm5c1pAx4DjwHnIKeOj2kljRe7VDsECNwBKA1;
   }

   @Override
   public void mio$setInitialAlpha(float var1) {
      this.m$$JsieKAYOHN38ZOy2bZ9BLebB9LExq4KKFe7lpitUf303cK4MHI1piUQmHR4Czm5c1pAx4DjwHnIKeOj2kljRe7VDsECNwBKA1 = var1;
      this.alpha = var1;
   }

   @Override
   public float mio$getInitialAlpha() {
      return this.m$$JsieKAYOHN38ZOy2bZ9BLebB9LExq4KKFe7lpitUf303cK4MHI1piUQmHR4Czm5c1pAx4DjwHnIKeOj2kljRe7VDsECNwBKA1;
   }
}

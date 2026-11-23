package me.mioclient.mixin;

import me.mioclient.MioContract0677;
import me.mioclient.MioType0557;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.ZombifiedPiglinEntity;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ZombifiedPiglinEntity.class)
public abstract class MioType1794 extends MobEntity implements MioContract0677 {
   @Unique
   private MioType0557 stopwatch;
   private static int protectionSeed;

   protected MioType1794(EntityType var1, World var2) {
      super(var1, var2);
   }

   @Inject(method = "<init>", at = @At("TAIL"))
   private void m$$5oW47g4JXltHL1QD95CicVF4v6qXtOPLYWg7BNYaozDVPvu2sjzrHSpWIPbCkeXpKw35OxlAGpdleLqCSTZy5O2XX0W8hNYU6(
      EntityType var1, World var2, CallbackInfo var3
   ) {
      this.stopwatch = new MioType0557();
   }

   @Override
   public boolean mio$isAttacking() {
      if (this.isAttacking() || this.handSwingTicks > 0) {
         this.stopwatch.reset((772730400 ^ protectionSeed) >>> (protectionSeed & 31) | (772730400 ^ protectionSeed) << 32 - (protectionSeed & 31));
      }

      return !this.stopwatch
         .m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
            1000L, (-1642379449 ^ protectionSeed & 65535) - (protectionSeed >> 16 & 65535)
         );
   }
}

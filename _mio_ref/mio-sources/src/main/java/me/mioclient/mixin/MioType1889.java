package me.mioclient.mixin;

import com.mojang.authlib.GameProfile;
import me.mioclient.MioContract1125;
import me.mioclient.MioContract1416;
import net.minecraft.client.network.OtherClientPlayerEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(OtherClientPlayerEntity.class)
public abstract class MioType1889 extends PlayerEntity implements MioContract1125, MioContract1416 {
   private static int protectionSeed;

   public MioType1889(World var1, GameProfile var2) {
      super(var1, var2);
   }

   @Override
   public boolean damageSuper(DamageSource var1, float var2) {
      return super.damage((ServerWorld)this.getEntityWorld(), var1, var2);
   }
}

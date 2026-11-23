package me.mioclient.mixin;

import me.mioclient.MioContract1508;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(EntityRenderState.class)
public class MioType1936 implements MioContract1508 {
   @Unique
   private Entity m$$TMNcllchZEipW7lpvWoSwKd3QhYMusnCdCFh60zZ6hcL4c0pTGU3gsDKKHCi5suqWqKxGRG3RMyAUenHxv6wejuWNKX4RusFp;
   private static int protectionSeed;

   @Override
   public Entity mio$getEntity() {
      return this.m$$TMNcllchZEipW7lpvWoSwKd3QhYMusnCdCFh60zZ6hcL4c0pTGU3gsDKKHCi5suqWqKxGRG3RMyAUenHxv6wejuWNKX4RusFp;
   }

   @Override
   public void mio$setEntity(Entity var1) {
      this.m$$TMNcllchZEipW7lpvWoSwKd3QhYMusnCdCFh60zZ6hcL4c0pTGU3gsDKKHCi5suqWqKxGRG3RMyAUenHxv6wejuWNKX4RusFp = var1;
   }
}

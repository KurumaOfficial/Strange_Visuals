package me.mioclient.mixin;

import me.mioclient.MioContract0756;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EndCrystalEntity.class)
public class MioType1986 implements MioContract0756 {
   @Unique
   private long spawnTime;
   @Unique
   private boolean m$$0PK1l5ZMuKju4GErj0nhB1tC0YFh8GgyYWbZnmvyfxpH1FmyAhUtnesf5AOfaebT7AehXYw69BwszVcf9ainW2ZYaLJ0aNwqH;
   private static int protectionSeed;

   @Inject(method = "<init>(Lnet/minecraft/entity/EntityType;Lnet/minecraft/world/World;)V", at = @At("RETURN"))
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      EntityType var1, World var2, CallbackInfo var3
   ) {
      this.spawnTime = System.currentTimeMillis();
      this.m$$0PK1l5ZMuKju4GErj0nhB1tC0YFh8GgyYWbZnmvyfxpH1FmyAhUtnesf5AOfaebT7AehXYw69BwszVcf9ainW2ZYaLJ0aNwqH = false;
   }

   @Override
   public long getSpawnTime() {
      return this.spawnTime;
   }

   @Override
   public boolean isMioAttacked() {
      return this.m$$0PK1l5ZMuKju4GErj0nhB1tC0YFh8GgyYWbZnmvyfxpH1FmyAhUtnesf5AOfaebT7AehXYw69BwszVcf9ainW2ZYaLJ0aNwqH;
   }

   @Override
   public void setMioAttacked(boolean var1) {
      this.m$$0PK1l5ZMuKju4GErj0nhB1tC0YFh8GgyYWbZnmvyfxpH1FmyAhUtnesf5AOfaebT7AehXYw69BwszVcf9ainW2ZYaLJ0aNwqH = var1;
   }
}

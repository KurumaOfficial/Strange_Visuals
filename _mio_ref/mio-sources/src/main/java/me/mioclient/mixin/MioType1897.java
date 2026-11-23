package me.mioclient.mixin;

import me.mioclient.MioContract0345;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LightningEntity;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LightningEntity.class)
public final class MioType1897 implements MioContract0345 {
   @Unique
   private boolean m$$ZQAx7sVkUv5n4pgzvIaRmzeIW69zuwlUIxEVgCcU1J2NRq2gUOY0kZIlzbL5s1ZMrUhhOltLD1pfUZiQw1lqkoT6o2E70VFbV;
   private static int protectionSeed;

   @Inject(method = "<init>", at = @At("RETURN"))
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      EntityType var1, World var2, CallbackInfo var3
   ) {
      this.m$$ZQAx7sVkUv5n4pgzvIaRmzeIW69zuwlUIxEVgCcU1J2NRq2gUOY0kZIlzbL5s1ZMrUhhOltLD1pfUZiQw1lqkoT6o2E70VFbV = false;
   }

   @Override
   public boolean mio$isClient() {
      return this.m$$ZQAx7sVkUv5n4pgzvIaRmzeIW69zuwlUIxEVgCcU1J2NRq2gUOY0kZIlzbL5s1ZMrUhhOltLD1pfUZiQw1lqkoT6o2E70VFbV;
   }

   @Override
   public void mio$setClient(boolean var1) {
      this.m$$ZQAx7sVkUv5n4pgzvIaRmzeIW69zuwlUIxEVgCcU1J2NRq2gUOY0kZIlzbL5s1ZMrUhhOltLD1pfUZiQw1lqkoT6o2E70VFbV = var1;
   }
}

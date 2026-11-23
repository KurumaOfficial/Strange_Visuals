package me.mioclient.mixin;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.data.TrackedData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(LivingEntity.class)
public interface MioContract1875 {
   @Accessor("lastLeaningPitch")
   float mio$getLastLeaningPitch();

   @Accessor("lastLeaningPitch")
   void mio$setLastLeaningPitch(float var1);

   @Accessor("glidingTicks")
   void mio$setGlidingTicks(int var1);

   @Accessor("leaningPitch")
   float mio$getLeaningPitch();

   @Accessor("leaningPitch")
   void mio$setLeaningPitch(float var1);

   @Invoker("getHandSwingDuration")
   int getSwingDuration();

   @Accessor("itemUseTimeLeft")
   void setItemUseTimeLeft(int var1);

   @Accessor("POTION_SWIRLS")
   static TrackedData mio$potion_swirls() {
      return null;
   }
}

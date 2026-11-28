package ru.pulse.mixin.optimization;

import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.np;

@Mixin({BlockEntity.class})
public class BlockEntityCacheMixin implements np {
   @Unique
   private BlockState pulse$validState;
   @Unique
   private boolean pulse$valid;
   @Unique
   private long pulse$distanceClock;
   @Unique
   private boolean pulse$inDistance;
   @Unique
   private long pulse$lightClock;
   @Unique
   private int pulse$light;

   @Inject(
      method = {"<init>"},
      at = {@At("TAIL")}
   )
   private void pulse$initDefaults(CallbackInfo var1) {
      this.pulse$distanceClock = Long.MIN_VALUE;
      this.pulse$lightClock = Long.MIN_VALUE;
   }

   @Override
   public BlockState pulse$validState() {
      return this.pulse$validState;
   }

   @Override
   public boolean pulse$valid() {
      return this.pulse$valid;
   }

   @Override
   public void pulse$valid(BlockState var1, boolean var2) {
      this.pulse$validState = var1;
      this.pulse$valid = var2;
   }

   @Override
   public long pulse$distanceClock() {
      return this.pulse$distanceClock;
   }

   @Override
   public boolean pulse$inDistance() {
      return this.pulse$inDistance;
   }

   @Override
   public void pulse$inDistance(boolean var1, long var2) {
      this.pulse$inDistance = var1;
      this.pulse$distanceClock = var2;
   }

   @Override
   public long pulse$lightClock() {
      return this.pulse$lightClock;
   }

   @Override
   public int pulse$light() {
      return this.pulse$light;
   }

   @Override
   public void pulse$light(int var1, long var2) {
      this.pulse$light = var1;
      this.pulse$lightClock = var2;
   }
}

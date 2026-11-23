package me.mioclient.mixin;

import net.minecraft.util.PlayerInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(PlayerInput.class)
public interface MioContract1807 {
   @Mutable
   @Accessor("sneak")
   void mio$setSneak(boolean var1);

   @Mutable
   @Accessor("sprint")
   void mio$setSprint(boolean var1);

   @Mutable
   @Accessor("jump")
   void mio$setJump(boolean var1);

   @Mutable
   @Accessor("forward")
   void mio$setForward(boolean var1);

   @Mutable
   @Accessor("backward")
   void mio$setBack(boolean var1);

   @Mutable
   @Accessor("left")
   void mio$setLeft(boolean var1);

   @Mutable
   @Accessor("right")
   void mio$setRight(boolean var1);
}

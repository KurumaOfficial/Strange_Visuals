package me.mioclient.mixin;

import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.screen.slot.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(HandledScreen.class)
public interface MioContract1970 {
   @Accessor("y")
   int getY();

   @Accessor("backgroundHeight")
   int getBgHeight();

   @Accessor("focusedSlot")
   Slot mio$getFocusedSlot();

   @Accessor("x")
   int getX();

   @Accessor("backgroundWidth")
   int getBgWidth();
}

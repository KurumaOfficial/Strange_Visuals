package ru.pulse.mixin.accessor;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({Screen.class})
public interface ScreenAccessor {
   @Accessor("minecraft")
   @Mutable
   void pulse$setClient(Minecraft var1);

   @Accessor("font")
   @Mutable
   void pulse$setTextRenderer(Font var1);
}

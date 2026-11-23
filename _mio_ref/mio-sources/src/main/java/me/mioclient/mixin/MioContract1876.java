package me.mioclient.mixin;

import java.util.List;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.screen.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(Screen.class)
public interface MioContract1876 {
   @Accessor("drawables")
   List getDrawables();

   @Accessor("drawables")
   void setDrawables(List var1);

   @Invoker("addDrawableChild")
   Element addDrawableChildHook(Element var1);
}

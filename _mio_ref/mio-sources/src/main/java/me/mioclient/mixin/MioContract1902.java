package me.mioclient.mixin;

import net.minecraft.client.gui.screen.ingame.MerchantScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(MerchantScreen.class)
public interface MioContract1902 {
   @Accessor("selectedIndex")
   void mio$setSelected(int var1);

   @Invoker("syncRecipeIndex")
   void mio$syncRecipe();
}

package me.mioclient.mixin;

import net.minecraft.client.main.Main;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Main.class)
public class MioType1941 {
   private static int protectionSeed;

   @Inject(method = "main*", at = @At("HEAD"), remap = false)
   private static void m$$oV0vk2SNYWSabpDrsUc5vqby2jdNMmtBL6ZF4aVaQWo4UE4IHj8lW9B50bKjgE9QVmlAfWADvSoQ4yiU4Jc31zucAAzeN85Ov(CallbackInfo var0) {
      System.setProperty("java.awt.headless", "false");
   }
}

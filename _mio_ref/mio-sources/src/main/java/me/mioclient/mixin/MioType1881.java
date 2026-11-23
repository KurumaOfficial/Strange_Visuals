package me.mioclient.mixin;

import net.minecraft.client.gui.screen.world.LevelLoadingScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LevelLoadingScreen.class)
public class MioType1881 {
   private static int protectionSeed;

   @Inject(method = "shouldCloseOnEsc", at = @At("HEAD"), cancellable = true)
   private void m$$J92UHu15sei0hny7gWXJsH8lCKgAjWW0o74E73LRkAoS5ibvtEBg89RfuaLZ2l0Y4PUrfsxIj9legA8UzKPI0Qjemd92MxqxP(CallbackInfoReturnable var1) {
      var1.setReturnValue(true);
   }
}

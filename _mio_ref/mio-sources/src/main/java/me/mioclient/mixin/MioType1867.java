package me.mioclient.mixin;

import net.minecraft.client.WindowEventHandler;
import net.minecraft.client.WindowSettings;
import net.minecraft.client.util.MonitorTracker;
import net.minecraft.client.util.Window;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Window.class)
public class MioType1867 {
   private static int protectionSeed;

   @Inject(
      method = "<init>",
      at = @At(value = "INVOKE_ASSIGN", target = "Lorg/lwjgl/glfw/GLFW;glfwCreateWindow(IILjava/lang/CharSequence;JJ)J", shift = Shift.BEFORE, remap = false)
   )
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      WindowEventHandler var1, MonitorTracker var2, WindowSettings var3, String var4, String var5, CallbackInfo var6
   ) {
      GLFW.glfwWindowHint(
         ((int)(96655L - (protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)) & 65535) << 16
            | (int)(37907L - (protectionSeed >>> 16 & 65535) + (protectionSeed & 65535)) & 65535,
         0
      );
   }
}

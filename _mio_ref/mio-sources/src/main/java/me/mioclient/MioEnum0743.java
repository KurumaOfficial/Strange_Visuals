package me.mioclient;

import java.util.function.Supplier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.Window;
import net.minecraft.util.crash.CrashException;
import org.lwjgl.glfw.GLFW;

public enum MioEnum0743 {
   STANDARD(() -> {
      int var0 = 221185;
      long var1 = GLFW.glfwCreateStandardCursor(var0);
      return var1;
   }),
   POINTER(() -> {
      int var0 = 221188;
      long var1 = GLFW.glfwCreateStandardCursor(var0);
      return var1;
   }),
   INPUT(() -> {
      int var0 = 221186;
      long var1 = GLFW.glfwCreateStandardCursor(var0);
      return var1;
   });

   private static MioEnum0743 m$$gwv8WeMGGGw8FRUYO3VK18IL0jPyigU7BrTwo1Kbl7XUmQO2BgLFzu0q9iE2MyvbXiKNWPLhnNQ708v1WJdKNOxyVKbuzFtbX = STANDARD;
   private final Supplier<Long> m$$DFH4zoS1RJsReO7iWtQGkhpzO57ApiA07x1Y73au5pMCQm153jGo52uLpwChqSZwRoN9grYh1azIo2BHW1fB5kOVua92tJxdZ;
   private long m$$ydzRLie9fkyjn9dQURwqBZ9pJWls5oPg1WjaHbukt4iv2RoS2S6aj3qLzaGRZ7jGzMPyb40Ym35pcr5WhEs1UdYNBGRJz1FAR = -1L;

   MioEnum0743(Supplier<Long> var3) {
      this.m$$DFH4zoS1RJsReO7iWtQGkhpzO57ApiA07x1Y73au5pMCQm153jGo52uLpwChqSZwRoN9grYh1azIo2BHW1fB5kOVua92tJxdZ = var3;
   }

   public long m$$VeovpCz8Cvq4BOHZQbLUyrcV2Zgo4T53uQDoOGsGj1z6Zlr0FG7dELmwhaE2vRA07K3gKEKBpc41wgr3Hdkc7CnS84QMKq8t2() {
      if (this.m$$ydzRLie9fkyjn9dQURwqBZ9pJWls5oPg1WjaHbukt4iv2RoS2S6aj3qLzaGRZ7jGzMPyb40Ym35pcr5WhEs1UdYNBGRJz1FAR == -1L) {
         Supplier var1 = this.m$$DFH4zoS1RJsReO7iWtQGkhpzO57ApiA07x1Y73au5pMCQm153jGo52uLpwChqSZwRoN9grYh1azIo2BHW1fB5kOVua92tJxdZ;
         Long var2 = (Long)var1.get();
         this.m$$ydzRLie9fkyjn9dQURwqBZ9pJWls5oPg1WjaHbukt4iv2RoS2S6aj3qLzaGRZ7jGzMPyb40Ym35pcr5WhEs1UdYNBGRJz1FAR = var2;
      }

      return this.m$$ydzRLie9fkyjn9dQURwqBZ9pJWls5oPg1WjaHbukt4iv2RoS2S6aj3qLzaGRZ7jGzMPyb40Ym35pcr5WhEs1UdYNBGRJz1FAR;
   }

   public void m$$kAQQ2cdj1ufA4OuMQRnJ0PYHc6QGIV5fotvB7vQQclRf1sk9iDGt1ZMZY719GCVrNzaHwo9QumxMPDjJhHjnuSq2yauNHrArx() {
      if (this != m$$gwv8WeMGGGw8FRUYO3VK18IL0jPyigU7BrTwo1Kbl7XUmQO2BgLFzu0q9iE2MyvbXiKNWPLhnNQ708v1WJdKNOxyVKbuzFtbX) {
         MinecraftClient var1 = MinecraftClient.getInstance();
         Window var2 = var1.getWindow();
         long var10000 = var2.getHandle();
         MioEnum0743 var3 = this;
         long var6 = var3.m$$VeovpCz8Cvq4BOHZQbLUyrcV2Zgo4T53uQDoOGsGj1z6Zlr0FG7dELmwhaE2vRA07K3gKEKBpc41wgr3Hdkc7CnS84QMKq8t2();
         long var4 = var10000;
         GLFW.glfwSetCursor(var4, var6);
         m$$gwv8WeMGGGw8FRUYO3VK18IL0jPyigU7BrTwo1Kbl7XUmQO2BgLFzu0q9iE2MyvbXiKNWPLhnNQ708v1WJdKNOxyVKbuzFtbX = this;
      }
   }

   // $VF: synthetic method
   private static MioEnum0743[] m$$xbuZusGWRu8ZIWlpUMHf2GgyUiMsGm6QRONpsdrHWG8l9S8gHpHIDEQbjesZMaIsAstava00bQ4dvGLq8aH0KqeExTNrsLyq8() {
      return new MioEnum0743[]{STANDARD, POINTER, INPUT};
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}

package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public final class jn {
   private jn() {
   }

   public static native void a(GuiGraphicsExtractor var0, float var1);

   private static native void a(GuiGraphicsExtractor var0, float var1, Minecraft var2, oq var3, int var4, int var5);

   static {
      NativeMethodLookup.lookup(jn.class, 1129);
   }
}

package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public final class jm {
   private static GuiGraphicsExtractor a;
   private static Runnable b;

   private jm() {
   }

   public static native void a(GuiGraphicsExtractor var0);

   public static native GuiGraphicsExtractor a();

   public static native void b();

   public static native void a(Runnable var0);

   public static native void c();

   static {
      NativeMethodLookup.lookup(jm.class, 1128);
   }
}

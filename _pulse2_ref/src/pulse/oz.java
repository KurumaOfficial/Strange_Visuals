package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.slf4j.Logger;

public final class oz {
   private static final Logger a;
   private static boolean b;
   private static boolean c;

   private oz() {
   }

   private static native void e();

   public static native void a();

   public static native void a(oC var0);

   public static native void b();

   public static native void c();

   public static native void a(GuiGraphicsExtractor var0);

   public static native void d();

   public static native void a(float var0);

   static {
      NativeMethodLookup.lookup(oz.class, 1493);
      compiled$clinit$5e8b5021();
   }
}

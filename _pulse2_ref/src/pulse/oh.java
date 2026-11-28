package pulse;

import aethereal.NativeMethodLookup;
import java.awt.image.BufferedImage;

public final class oh {
   public static final int a = 64;

   private oh() {
   }

   public static native BufferedImage a(BufferedImage var0, int var1);

   private static native BufferedImage b(BufferedImage var0, int var1);

   static {
      NativeMethodLookup.lookup(oh.class, 1471);
   }
}

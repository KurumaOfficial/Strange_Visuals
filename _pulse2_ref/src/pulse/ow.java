package pulse;

import aethereal.NativeMethodLookup;
import java.awt.Font;
import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import net.minecraft.resources.Identifier;

public class ow {
   public final Identifier a;
   public volatile int b;
   private final ov[] e;
   private final int f;
   private final int g;
   private final Font h;
   private final int i;
   public int c;
   public int d;
   private boolean j;

   public ow(int var1, int var2, Font var3, Identifier var4, int var5) {
      this.compiled$init$5e8b501e$1590(var1, var2, var3, var4, var5);
   }

   public native void a(Identifier var1, BufferedImage var2);

   private static native Object a(WritableRaster var0);

   public native ov a(int var1);

   public native boolean b(int var1);

   private native Font c(int var1);

   private static native String d(int var0);

   public native void a();

   static {
      NativeMethodLookup.lookup(ow.class, 1490);
   }
}

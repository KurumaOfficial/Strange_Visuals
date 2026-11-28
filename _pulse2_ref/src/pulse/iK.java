package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;

@io(
   a = true
)
public class iK extends in implements jY {
   private static final Color b;
   private static final int c = 16;
   private static final float d = 8.0F;
   private static final float g = 0.22F;
   private static final float h = 500.0F;
   private static final float i = 1000.0F;
   public static volatile boolean a;

   public native void a(long var1, long var3);

   private native void a(ob var1, PoseStack var2, int var3, int var4, int var5);

   private native float b(long var1, long var3);

   static {
      NativeMethodLookup.lookup(iK.class, 1090);
      compiled$clinit$5e8b4f38();
   }
}

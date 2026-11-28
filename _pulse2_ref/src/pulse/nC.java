package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.VertexConsumer;

public final class nC {
   public static final int a = 36;
   private static final boolean b;

   private nC() {
   }

   public static native nB a(VertexConsumer var0);

   public static native long a(
      long var0, float var2, float var3, float var4, int var5, float var6, float var7, int var8, int var9, float var10, float var11, float var12
   );

   private static native void a(long var0, int var2);

   public static native byte a(float var0);

   static {
      NativeMethodLookup.lookup(nC.class, 1434);
      compiled$clinit$5e8b4fcb();
   }
}

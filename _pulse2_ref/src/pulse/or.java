package pulse;

import aethereal.NativeMethodLookup;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
final class or {
   private final om a;

   or(om var1) {
      this.compiled$init$5e8b5019$1585(var1);
   }

   native void a(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, float[] var10);

   native void a(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, float var10, float[] var11);

   native void a(
      float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, int var10, int var11, int var12, float[] var13
   );

   native void a(float var1, float var2, float var3, float var4, float var5, int var6, float[] var7);

   native void a();

   static {
      NativeMethodLookup.lookup(or.class, 1485);
   }
}

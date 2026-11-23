package pulse.utils.render.core;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import pulse.utils.render.backends.gl.GlBackend;

@Environment(EnvType.CLIENT)
final class ShapeBatcher {
   private final GlBackend a;

   ShapeBatcher(GlBackend var1) {
      this.a = var1;
   }

   void a(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, float[] var10) {
      this.a.a(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
   }

   void a(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, float var10, float[] var11) {
      this.a.a(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
   }

   void a(
      float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, int var10, int var11, int var12, float[] var13
   ) {
      this.a.a(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13);
   }

   void a(float var1, float var2, float var3, float var4, float var5, int var6, float[] var7) {
      this.a.a(var1, var2, var3, var4, var5, var6, var7);
   }

   void a() {
      this.a.c();
   }
}

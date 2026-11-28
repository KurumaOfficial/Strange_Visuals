package pulse;

import aethereal.NativeMethodLookup;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class os {
   private float[] a;
   private int b;
   private final float[] c;

   public os() {
      this.compiled$init$5e8b501a$1586();
   }

   public native void a();

   public native void b();

   public native void a(float var1);

   public native void a(float var1, float var2);

   public native void b(float var1, float var2);

   public native void a(float var1, float var2, float var3, float var4);

   public native void a(float var1, float var2, float var3);

   public native void a(float var1, float var2, float var3, float var4, float var5, float var6);

   public native void a(float[] var1);

   public native void c();

   public native void a(int var1);

   public native float[] d();

   private native int e();

   private static native void a(float[] var0, int var1);

   private static native void a(
      float[] var0,
      int var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float[] var11,
      int var12
   );

   static {
      NativeMethodLookup.lookup(os.class, 1486);
   }
}

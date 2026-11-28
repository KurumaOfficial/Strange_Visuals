package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;

public class az implements aE {
   public static final float a = 20.0F;
   private static final float b = 8.0F;
   private static final float c = 18.0F;
   private static final float d = 10.0F;
   private static final float e = 5.0F;
   private static final Color f;
   private static final Color g;
   private final String h;
   private boolean i;
   private final qz j;
   private final Z k;
   private final Z l;
   private final sj m;
   private boolean n;
   private boolean o;

   public az(String var1, boolean var2) {
      this(null, var1, var2);
   }

   public az(qz var1) {
      this(var1, var1.p(), var1.d());
   }

   private az(qz var1, String var2, boolean var3) {
      this.compiled$init$5e8b4e6f$169(var1, var2, var3);
   }

   @Override
   public native String a();

   @Override
   public native float b();

   public native boolean c();

   public native void a(boolean var1);

   @Override
   public native void a(PoseStack var1, ob var2, float var3, float var4, float var5, int var6, int var7, float var8, float var9);

   private native void a(PoseStack var1, ob var2, float var3, float var4, float var5, float var6, float var7);

   @Override
   public native boolean a(float var1, float var2, float var3, int var4, int var5);

   @Override
   public native boolean d();

   static {
      NativeMethodLookup.lookup(az.class, 154);
      compiled$clinit$5e8b4e6f();
   }
}

package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.function.Supplier;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;

public final class eF implements jY {
   private static final float a = 16.0F;
   private static final float[] b;
   private static final float[] c;
   private static final float[] d;
   private static final float[] g;
   private static final float[] h;
   private static final float i = 10.0F;
   private static final float j = 8.0F;
   private static final float k = 2.0F;
   private static final float l = 37.0F;
   private static final int m = 11;
   private static final int n = 14;
   private static final int o = 11;
   private static final float p = 4.0F;
   private static final float q = 2.0F;
   private static final float r = 1024.0F;
   private static final float s = 4.0F;
   private static final int t = 14;
   private static final int u = 11;
   private static final float v = 4.0F;
   private static final float w = 186.0F;
   private static final float x = 96.0F;
   private static final float y = 3.0F;
   private static final float z = 8.0F;
   private static final float A = 4.0F;
   private static final float B = 4.0F;
   private static final float C = 2.0F;
   private static final float D = 8.0F;
   private static final float E = 13.0F;
   private static final int F = 11;
   private static final float G = 16.0F;
   private static final Color H;
   private static final Color I;
   private static final int J = 2;
   private static final float K = 0.55F;
   private static final float L = 20.0F;
   private final Z M;
   private final Z N;
   private final Z O;
   private Boolean P;
   private float Q;
   private final Supplier<KeyMapping> R;
   private boolean S;
   private int T;
   private int U;

   public eF(Supplier<KeyMapping> var1) {
      this.compiled$init$5e8b4eb7$609(var1);
   }

   public native void a(int var1);

   public native void a();

   public native void b();

   public native boolean c();

   public native void a(boolean var1);

   public native float d();

   public native int e();

   public native void b(int var1);

   public native void a(double var1);

   public native void a(PoseStack var1, eF.a var2);

   private native void a(PoseStack var1, ob var2, float var3, float var4, float var5, float var6);

   private native float a(eF.a var1);

   private native void a(PoseStack var1, ob var2, eF.a var3, float var4, float var5, float var6);

   private native void a(PoseStack var1, ob var2, eF.a var3, int var4, float var5, float var6, float var7, float var8, int var9);

   private native void a(PoseStack var1, ob var2, String var3, String var4, float var5, float var6, float var7, float var8);

   private native float a(float var1, float var2);

   private native float a(String var1, String var2);

   private native ou f();

   private native ou g();

   private native ou h();

   private static native void a(ob var0, PoseStack var1, Identifier var2, float var3, float var4, float var5, float var6, float var7, float var8);

   private native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   private native void b(PoseStack var1, ob var2, float var3, float var4, float var5);

   private native float a(ou var1, String var2, String var3, String var4);

   private native float a(ou var1, String var2);

   private native float a(PoseStack var1, ob var2, ou var3, float var4, float var5, float var6, String var7, String var8, String var9);

   private static native float c(int var0);

   private static native float d(int var0);

   private static native float e(int var0);

   private static native float f(int var0);

   private static native float a(float var0, float var1, float var2);

   private static native String a(String var0, ou var1, float var2);

   static {
      NativeMethodLookup.lookup(eF.class, 562);
      compiled$clinit$5e8b4eb7();
   }

   public interface a {
      int a();

      String a(int var1);

      int b(int var1);

      Identifier c(int var1);

      float d(int var1);
   }
}

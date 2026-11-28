package pulse;

import aethereal.NativeMethodLookup;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public record fT() {
   private final float a;
   private final Vector3f b;
   private final Vector3f c;
   private final Quaternionf d;
   private final Vector3f e;
   private final String f;
   private final Vector3f g;
   private final Vector3f h;
   private final Vector3f i;
   private final fU j;
   private final fU k;
   private final fU l;
   private final fU m;
   private final fU n;
   private final fU o;

   public fT(
      float var1,
      Vector3f var2,
      Vector3f var3,
      Quaternionf var4,
      Vector3f var5,
      String var6,
      Vector3f var7,
      Vector3f var8,
      Vector3f var9,
      fU var10,
      fU var11,
      fU var12
   ) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, null, null, null);
   }

   public fT(float var1, Vector3f var2, Vector3f var3, Quaternionf var4, Vector3f var5, String var6) {
      this(var1, var2, var3, var4, var5, var6, null, null, null, null, null, null);
   }

   public fT(float var1, Vector3f var2, Vector3f var3, Quaternionf var4, Vector3f var5, String var6, fU var7, fU var8, fU var9) {
      this(var1, var2, var3, var4, var5, var6, null, null, null, var7, var8, var9);
   }

   public fT(
      float var1,
      Vector3f var2,
      Vector3f var3,
      Quaternionf var4,
      Vector3f var5,
      String var6,
      Vector3f var7,
      Vector3f var8,
      Vector3f var9,
      fU var10,
      fU var11,
      fU var12,
      fU var13,
      fU var14,
      fU var15
   ) {
      this.compiled$init$5e8b4ee4$822(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15);
   }

   public native Vector3f a(float var1);

   public native Vector3f b(float var1);

   public native Vector3f c(float var1);

   public native Vector3f d(float var1);

   public native boolean a();

   public native Vector3f e(float var1);

   public native Vector3f f(float var1);

   private static native Vector3f a(Vector3f var0, fU var1, float var2, Vector3f var3);

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native float b();

   public native Vector3f c();

   public native Vector3f d();

   public native Quaternionf e();

   public native Vector3f f();

   public native String g();

   public native Vector3f h();

   public native Vector3f i();

   public native Vector3f j();

   public native fU k();

   public native fU l();

   public native fU m();

   public native fU n();

   public native fU o();

   public native fU p();

   static {
      NativeMethodLookup.lookup(fT.class, 766);
   }
}

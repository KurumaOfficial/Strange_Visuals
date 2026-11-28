package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.function.BooleanSupplier;

final class dB extends dr {
   private final String a;
   private final String b;
   private final String c;
   private final String d;
   private final df e;
   private final dB.a f;
   private final dB.a g;
   private BooleanSupplier h;

   dB(String var1, String var2, String var3, String var4, df var5, dB.a var6, dB.a var7) {
      this.compiled$init$5e8b4e94$495(var1, var2, var3, var4, var5, var6, var7);
   }

   native dB a(BooleanSupplier var1);

   native df a();

   @Override
   public native String b();

   @Override
   public native String c();

   @Override
   public native String d();

   @Override
   public native String k();

   @Override
   public native boolean n();

   @Override
   public native float a(float var1, float var2);

   @Override
   public native float b(float var1, float var2);

   @Override
   public native void g();

   @Override
   public native void c(float var1, float var2);

   @Override
   public native float h();

   @Override
   public native float i();

   @Override
   public native boolean d(float var1, float var2);

   @Override
   public native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native boolean a(float var1, float var2, int var3);

   @Override
   public native void b(float var1, float var2, int var3);

   @Override
   public native boolean a(float var1, float var2, double var3);

   static {
      NativeMethodLookup.lookup(dB.class, 449);
   }

   interface a {
      float at(float var1, float var2, df var3);
   }
}

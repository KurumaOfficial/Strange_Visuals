package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;

public class en extends dc implements ds.a {
   private static final float a = 6.0F;
   private static final float x = 5.0F;
   private static final float y = 8.0F;
   private final de z;
   private final eU A;
   private final Z B;
   private Boolean C;
   private Runnable D;

   public en(String var1, String var2) {
      super();
      this.compiled$init$5e8b4edf$572(var1, var2);
   }

   public native en a();

   public native en c(df var1);

   public native en a(int var1);

   public native en a(de.a var1);

   public native en a(Runnable var1);

   public native en b(Runnable var1);

   public native en b();

   public native eU e();

   public native String h();

   public native void a(String var1);

   @Override
   public native void o();

   public native void i();

   public native void j();

   public native boolean k();

   @Override
   public native void c();

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native boolean a_(float var1, float var2, int var3);

   @Override
   public native boolean a(int var1, int var2);

   @Override
   public native boolean a(char var1);

   @Override
   public native boolean d();

   static {
      NativeMethodLookup.lookup(en.class, 525);
   }
}

package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.client.player.LocalPlayer;

public final class se {
   private static final double a = 4.0;
   private static final int b = 40;
   private float c;
   private double d;
   private LocalPlayer e;
   private double f;
   private boolean g;
   private int h;

   public se() {
      this.compiled$init$5e8b5088$1916();
   }

   public native void a(LocalPlayer var1);

   private native void a(LocalPlayer var1, double var2);

   public native void a(double var1, boolean var3);

   public native void a(double var1, boolean var3, float var4);

   public native float a();

   public native double b();

   private native void d();

   public native void c();

   static {
      NativeMethodLookup.lookup(se.class, 1787);
   }
}

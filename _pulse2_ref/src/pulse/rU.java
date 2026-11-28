package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.Map;

public class rU {
   private static final rU a;
   private final Map<rU.b, List<rU.a>> b;
   private rU.b c;
   private boolean d;
   private int e;
   private int f;
   private int g;
   private int h;
   private double i;
   private double j;
   private rU.b k;

   private rU() {
      this.compiled$init$5e8b5059$1905();
   }

   public static native rU a();

   public native void b();

   public native void a(int var1, int var2);

   public native void a(rU.b var1, float var2, float var3, float var4, float var5);

   public native void a(rU.b var1, float var2, float var3, float var4, float var5, float var6);

   private native void c();

   private native void d();

   public native boolean a(rU.b var1);

   public native boolean a(rU.b var1, double var2, double var4);

   public native rU.b a(double var1, double var3);

   public native boolean b(rU.b var1, double var2, double var4);

   public native boolean c(rU.b var1, double var2, double var4);

   static {
      NativeMethodLookup.lookup(rU.class, 1776);
      compiled$clinit$5e8b5059();
   }

   private static class a {
      final float a;
      final float b;
      final float c;
      final float d;
      final float e;

      a(float var1, float var2, float var3, float var4, float var5) {
         this.compiled$init$68f8a2d6$1903(var1, var2, var3, var4, var5);
      }

      native boolean a(double var1, double var3);

      static {
         NativeMethodLookup.lookup(rU.a.class, 1774);
      }
   }

   public static enum b {
      a,
      b,
      c,
      d,
      e,
      f,
      g,
      h,
      i,
      j,
      k;

      private final int l;

      private b(int var3) {
         this.compiled$init$68f8a2d7$1904(var1, var2, var3);
      }

      public native int a();

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(rU.b.class, 1775);
         compiled$clinit$68f8a2d7();
      }
   }
}

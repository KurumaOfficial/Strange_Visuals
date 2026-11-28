package pulse;

import aethereal.NativeMethodLookup;
import java.util.BitSet;

public final class mn {
   private static final int a = 1;
   private static final int b = 2;
   private static final int c = 4;
   private static final int d = 8;
   private static final int e = 16;
   private static final int f = 32;
   private final int g;
   private final double h;
   private final mk i;
   private final mm j;
   private final BitSet k;
   private final ml[] l;
   private final ml m;
   private final ml n;
   private final ml o;
   private final int[] p;
   private final boolean[] q;
   private boolean r;
   private final int[] s;
   private boolean t;

   private static native int a(double var0);

   public mn(int var1, mk var2) {
      this(var1, var2, new mj(var1), 0.5);
   }

   public mn(int var1, mk var2, mm var3, double var4) {
      this.compiled$init$5e8b4fd7$1441(var1, var2, var3, var4);
   }

   public native void a();

   public native boolean a(ml var1, ml var2, ml var3);

   private native boolean a(ml var1, ml var2, byte var3, byte var4);

   private native boolean a(int[] var1, ml var2, ml var3);

   private native boolean a(ml var1, ml[] var2, int var3);

   private native boolean a(
      ml var1,
      int var2,
      int var3,
      int var4,
      double var5,
      double var7,
      double var9,
      int var11,
      int var12,
      int var13,
      int var14,
      double var15,
      double var17,
      double var19
   );

   private native int a(int var1, int var2, int var3);

   private native void a(ml var1, boolean var2);

   static {
      NativeMethodLookup.lookup(mn.class, 1350);
   }

   private static enum a {
      a,
      b,
      c;

      static native mn.a a(int var0, int var1, int var2);

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(mn.a.class, 1349);
         compiled$clinit$68f6bad4();
      }
   }
}

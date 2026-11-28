package pulse;

import aethereal.NativeMethodLookup;
import java.util.EnumMap;
import java.util.Map;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;

public final class hw {
   private static hw.a a;
   private static hw.a b;
   private static final EnumMap<hx.a, hw.a> c;
   private static final EnumMap<hx.a, hw.a> d;
   private static final EnumMap<hx.a, hw.d> e;
   private static final EnumMap<hx.a, hw.d> f;
   private static final Map<Identifier, hw.b> g;
   private static final EnumMap<hx.a, Boolean> h;
   private static final EnumMap<hx.a, Boolean> i;

   private hw() {
   }

   public static native void a();

   public static native boolean a(hx.a var0, boolean var1);

   public static native void b(hx.a var0, boolean var1);

   public static native void c(hx.a var0, boolean var1);

   public static native hw.a d(hx.a var0, boolean var1);

   public static native hw.a a(boolean var0);

   public static native void a(hx.a var0, boolean var1, hw.a var2);

   public static native void a(boolean var0, hw.a var1);

   public static native void b(boolean var0);

   public static native hw.a e(hx.a var0, boolean var1);

   public static native hw.a c(boolean var0);

   private static native hw.a a(hw.a var0);

   public static native void f(hx.a var0, boolean var1);

   private static native hw.d g(hx.a var0, boolean var1);

   private static native void d(boolean var0);

   private static native void h(hx.a var0, boolean var1);

   private static native void e(boolean var0);

   private static native void i(hx.a var0, boolean var1);

   private static native hw.a f(boolean var0);

   private static native void a(hw.b var0, boolean var1);

   public static native void a(Identifier var0, boolean var1);

   private static native Identifier a(ItemStack var0);

   public static native hw.a a(ItemStack var0, hx.a var1, boolean var2);

   public static native boolean a(ItemStack var0, boolean var1);

   public static native void a(Identifier var0, hx.a var1, hw.a var2, hw.a var3);

   public static native hw.a a(Identifier var0, hx.a var1, boolean var2);

   public static native Map<Identifier, hw.c> b();

   public static native void a(Identifier var0);

   public static native void c();

   private static native void b(Identifier var0);

   private static native boolean a(hw.a var0, hw.a var1);

   private static native boolean a(float var0, float var1);

   static {
      NativeMethodLookup.lookup(hw.class, 956);
      compiled$clinit$5e8b4f45();
   }

   public static final class a {
      public float a;
      public float b;
      public float c;
      public float d;
      public float e;
      public float f;
      public float g;

      public a(float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
         this.compiled$init$68f496c2$1035(var1, var2, var3, var4, var5, var6, var7);
      }

      public native hw.a a();

      public native void a(hw.a var1);

      static {
         NativeMethodLookup.lookup(hw.a.class, 952);
      }
   }

   public static final class b {
      hx.a a;
      hw.a b;
      hw.a c;
      hw.d d;
      hw.d e;

      b(hx.a var1) {
         this.compiled$init$68f496c3$1036(var1);
      }

      native hw.a a(boolean var1);

      native void a(boolean var1, hw.a var2);

      native hw.d b(boolean var1);

      public native hx.a a();

      public native hw.a b();

      public native hw.a c();

      static {
         NativeMethodLookup.lookup(hw.b.class, 953);
      }
   }

   public static final class c {
      private final hx.a a;
      private final hw.a b;
      private final hw.a c;

      public c(hx.a var1, hw.a var2, hw.a var3) {
         this.compiled$init$68f496c4$1037(var1, var2, var3);
      }

      public native hx.a a();

      public native hw.a b();

      public native hw.a c();

      static {
         NativeMethodLookup.lookup(hw.c.class, 954);
      }
   }

   private static final class d {
      float a;
      float b;
      float c;
      float d;
      float e;
      float f;
      float g;

      native void a(hw.a var1, hw.a var2);

      static {
         NativeMethodLookup.lookup(hw.d.class, 955);
      }
   }
}

package pulse;

import aethereal.NativeMethodLookup;
import java.util.Map;
import java.util.Set;

public final class aM {
   private static int a;
   private static boolean b;
   private static boolean c;
   private static boolean d;
   private static int e;
   private static boolean f;
   private static boolean g;
   private static boolean h;
   private static boolean i;
   private static boolean j;
   private static final Set<String> k;
   private static final Map<Integer, aM.a> l;

   private aM() {
   }

   public static native int a();

   public static native void a(int var0);

   public static native boolean b();

   public static native void a(boolean var0);

   public static native boolean c();

   public static native void b(boolean var0);

   public static native boolean d();

   public static native void c(boolean var0);

   public static native int e();

   public static native void b(int var0);

   public static native boolean f();

   public static native void d(boolean var0);

   public static native boolean g();

   public static native void e(boolean var0);

   public static native boolean h();

   public static native void f(boolean var0);

   public static native boolean i();

   public static native void g(boolean var0);

   public static native boolean j();

   public static native void h(boolean var0);

   public static native boolean a(String var0);

   public static native void b(String var0);

   public static native Set<String> k();

   public static native boolean c(int var0);

   public static native void a(int var0, String var1, long var2);

   public static native void d(int var0);

   public static native Map<Integer, aM.a> l();

   static {
      NativeMethodLookup.lookup(aM.class, 174);
      compiled$clinit$5e8b4e42();
   }

   public record a() {
      private final String a;
      private final long b;

      public a(String var1, long var2) {
         this.compiled$init$68f0ca7f$201(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String a();

      public native long b();

      static {
         NativeMethodLookup.lookup(aM.a.class, 173);
      }
   }
}

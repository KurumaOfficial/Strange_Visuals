package pulse;

import aethereal.NativeMethodLookup;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import net.minecraft.resources.Identifier;

public final class nL {
   private static final long b = 2600L;
   private static final long c = 700L;
   private static final long d = 1500L;
   public static final long a = 500L;
   private static final int e = 3;
   private static final long f = 15000L;
   private static final nL g;
   private final Map<Integer, nL.b> h;
   private final List<Integer> i;
   private volatile List<Integer> j;
   private final Map<String, nL.a> k;
   private final ArrayDeque<Long> l;

   private nL() {
      this.compiled$init$5e8b4fd4$1546();
   }

   public static native nL a();

   public native void b();

   public native void a(int var1, String var2, String var3, Identifier var4);

   public native void a(int var1, Identifier var2);

   public native nL.b a(int var1);

   public native int c();

   public native void a(Collection<Integer> var1);

   public native List<Integer> d();

   public native String e();

   public native void b(int var1);

   public native void a(String var1, int var2);

   private native void a(String var1, nL.b var2);

   private static native long c(int var0);

   public native boolean f();

   public native nL.a a(String var1);

   public native void b(String var1);

   public native void g();

   public native String h();

   static {
      NativeMethodLookup.lookup(nL.class, 1450);
      compiled$clinit$5e8b4fd4();
   }

   public record a() {
      private final String a;
      private final long b;
      private final long c;

      public a(String var1, long var2, long var4) {
         this.compiled$init$68f6af91$1544(var1, var2, var4);
      }

      public native long a();

      public native boolean b();

      public native float c();

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String d();

      public native long e();

      public native long f();

      static {
         NativeMethodLookup.lookup(nL.a.class, 1448);
      }
   }

   public record b() {
      private final int a;
      private final String b;
      private final String c;
      private final Identifier d;

      public b(int var1, String var2, String var3, Identifier var4) {
         this.compiled$init$68f6af92$1545(var1, var2, var3, var4);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native int a();

      public native String b();

      public native String c();

      public native Identifier d();

      static {
         NativeMethodLookup.lookup(nL.b.class, 1449);
      }
   }
}

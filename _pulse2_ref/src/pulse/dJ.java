package pulse;

import aethereal.NativeMethodLookup;
import java.awt.Color;
import java.util.List;
import java.util.Set;

public final class dJ {
   public static final String[] a;
   private final String b;
   private String c;
   private int d;
   private Color e;
   private Color f;
   private boolean g;
   private String h;
   private final List<dJ.c> i;
   private boolean j;
   private boolean k;
   private final Set<Integer> l;

   public dJ(String var1, String var2, int var3, Color var4, Color var5, boolean var6, String var7, boolean var8) {
      this.compiled$init$5e8b4e9c$509(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public native String a();

   public native String b();

   public native void a(String var1);

   public native int c();

   public native String d();

   public native void a(int var1);

   public native Color e();

   public native void a(Color var1);

   public native Color f();

   public native void b(Color var1);

   public native boolean g();

   public native void a(boolean var1);

   public native String h();

   public native void b(String var1);

   public native List<dJ.c> i();

   public native boolean j();

   public native void b(boolean var1);

   public native Set<Integer> k();

   public native boolean b(int var1);

   public native boolean l();

   public native void c(boolean var1);

   public native boolean m();

   public native dJ.d a(dL var1);

   public native int n();

   public native List<dJ.c> a(dJ.d var1);

   static {
      NativeMethodLookup.lookup(dJ.class, 463);
      compiled$clinit$5e8b4e9c();
   }

   public static enum a {
      a,
      b,
      c,
      d,
      e,
      f;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(dJ.a.class, 459);
         compiled$clinit$68f21c59();
      }
   }

   public record b() {
      private final String a;
      private final dL b;
      private final long c;

      public b(String var1, dL var2, long var3) {
         this.compiled$init$68f21c5a$506(var1, var2, var3);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String a();

      public native dL b();

      public native long c();

      static {
         NativeMethodLookup.lookup(dJ.b.class, 460);
      }
   }

   public record c() {
      private final dL a;
      private final dJ.d b;
      private final boolean c;

      public c(dL var1, dJ.d var2, boolean var3) {
         this.compiled$init$68f21c5b$507(var1, var2, var3);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native dL a();

      public native dJ.d b();

      public native boolean c();

      static {
         NativeMethodLookup.lookup(dJ.c.class, 461);
      }
   }

   public static enum d {
      a,
      b,
      c;

      private final String d;

      private d(String var3) {
         this.compiled$init$68f21c5c$508(var1, var2, var3);
      }

      public native String a();

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(dJ.d.class, 462);
         compiled$clinit$68f21c5c();
      }
   }
}

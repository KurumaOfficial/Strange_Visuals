package pulse;

import aethereal.NativeMethodLookup;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.CameraType;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.LivingEntity;

public final class bz {
   private static final bz a;
   private static final double b = 5.0E7;
   private final Map<String, bz.d> c;
   private final List<String> d;
   private final Map<String, String> e;
   private final Map<String, Identifier> f;
   private final Set<String> g;
   private final Map<Integer, bz.b> h;
   private volatile Integer i;
   private volatile bF j;
   private volatile bF k;
   private CameraType l;

   private bz() {
      this.compiled$init$5e8b4e8e$308();
   }

   public static native bz a();

   public static native boolean a(LivingEntity var0);

   public native void a(bF var1, bF var2);

   public native void a(String var1, bB var2, int var3, boolean var4);

   public native void a(String var1, bB var2, int var3, boolean var4, List<bG> var5);

   public native void a(String var1, String var2);

   public native String a(String var1);

   public native void a(String var1, Identifier var2);

   public native Identifier b(String var1);

   public native void b();

   public native void c();

   public native boolean c(String var1);

   public native int d();

   public native void a(Collection<String> var1);

   public native List<String> e();

   public native boolean f();

   public native boolean g();

   public native boolean h();

   public native String i();

   public native void d(String var1);

   public native boolean j();

   public native void k();

   public native void e(String var1);

   public native boolean l();

   public native void a(AbstractClientPlayer var1, String var2);

   public native void a(AbstractClientPlayer var1);

   public native Map<Integer, bz.c> m();

   public native void n();

   public native boolean b(AbstractClientPlayer var1);

   public native bz.a c(AbstractClientPlayer var1);

   private native Integer o();

   private native float a(bz.b var1);

   static {
      NativeMethodLookup.lookup(bz.class, 270);
      compiled$clinit$5e8b4e8e();
   }

   public record a() {
      private final bF a;
      private final bB b;
      private final float c;
      private final List<bG> d;
      private final float[][] e;

      public a(bF var1, bB var2, float var3, List<bG> var4, float[][] var5) {
         this.compiled$init$68f1e7cb$304(var1, var2, var3, var4, var5);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native bF a();

      public native bB b();

      public native float c();

      public native List<bG> d();

      public native float[][] e();

      static {
         NativeMethodLookup.lookup(bz.a.class, 266);
      }
   }

   private static final class b {
      final String a;
      final bz.d b;
      final long c;
      float[][] d;
      bz.a e;
      long f;

      b(String var1, bz.d var2, long var3) {
         this.compiled$init$68f1e7cc$305(var1, var2, var3);
      }

      static {
         NativeMethodLookup.lookup(bz.b.class, 267);
      }
   }

   public record c() {
      private final String a;
      private final long b;

      public c(String var1, long var2) {
         this.compiled$init$68f1e7cd$306(var1, var2);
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
         NativeMethodLookup.lookup(bz.c.class, 268);
      }
   }

   private record d() {
      private final bB a;
      private final int b;
      private final boolean c;
      private final List<bG> d;

      private d(bB var1, int var2, boolean var3, List<bG> var4) {
         this.compiled$init$68f1e7ce$307(var1, var2, var3, var4);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native bB a();

      public native int b();

      public native boolean c();

      public native List<bG> d();

      static {
         NativeMethodLookup.lookup(bz.d.class, 269);
      }
   }
}

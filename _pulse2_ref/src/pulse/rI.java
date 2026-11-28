package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import jdk.jfr.Recording;
import net.minecraft.client.Minecraft;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public final class rI {
   private static final String[] b;
   private static List<rI.a> c;
   private static int d;
   private static long e;
   private static long f;
   private static long g;
   private static long h;
   private static volatile String i;
   private static long j;
   private static boolean k;
   private static long[] l;
   private static long[] m;
   private static int n;
   private static long o;
   private static long p;
   private static long q;
   private static long r;
   private static long s;
   private static long t;
   private static float u;
   private static long v;
   private static long w;
   private static long x;
   public static volatile boolean a;
   private static Recording y;
   private static String z;
   private static final String A = "label;frames;fps_mean;ms_median;fps_low1;ms_mean;ms_p95;ms_p99;ms_p999;ms_max;fps_low01;cpu_ms_mean;cpu_ms_median;cpu_ms_p95;alloc_kb_frame;alloc_mb_s;gc_count;gc_ms;t_start;t_end";

   private rI() {
   }

   public static native void a();

   private static native boolean a(String var0);

   private static native boolean b();

   private static native rI.a b(String var0);

   private static native void c(String var0);

   private static native void a(Minecraft var0, String var1, String var2);

   private static native void d(String var0);

   public static native void a(long var0);

   private static native void c();

   private static native long a(long[] var0, double var1);

   private static native double a(long[] var0, int var1);

   private static native long d();

   private static native long e();

   private static native long[] f();

   private static native boolean a(Minecraft var0);

   private static native void g();

   private static native void h();

   private static native void a(Minecraft var0, int var1);

   private static native void a(Minecraft var0, String var1);

   private static native void b(Minecraft var0, String var1);

   private static native void e(String var0);

   private static native void f(String var0);

   private static native void g(String var0);

   private static native void h(String var0);

   private static native void i(String var0);

   private static native void j(String var0);

   private static native void c(Minecraft var0, String var1);

   private static native void b(Minecraft var0, int var1);

   private static native ItemStack a(Item var0, float var1);

   private static native CompoundTag a(String var0, int var1, int var2, int var3);

   private static native void d(Minecraft var0, String var1);

   private static native void e(Minecraft var0, String var1);

   static {
      NativeMethodLookup.lookup(rI.class, 1759);
      compiled$clinit$5e8b504d();
   }

   private record a() {
      private final long a;
      private final boolean b;
      private final String c;
      private final String d;

      private a(long var1, boolean var3, String var4, String var5) {
         this.compiled$init$68f875ca$1887(var1, var3, var4, var5);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native long a();

      public native boolean b();

      public native String c();

      public native String d();

      static {
         NativeMethodLookup.lookup(rI.a.class, 1758);
      }
   }
}

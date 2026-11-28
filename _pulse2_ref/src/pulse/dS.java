package pulse;

import aethereal.NativeMethodLookup;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import org.json.JSONArray;
import org.json.JSONObject;

final class dS {
   static final dS a;
   private static final int b = 60;
   private static final int c = 61;
   private static final int d = 62;
   private static final int e = 63;
   private static final int f = 64;
   private static final int g = 65;
   private static final long h = 30000L;
   private static final long i = 300000L;
   private static final int j = 50;
   private static final long k = 5000L;
   private static final long l = 9007199254740991L;
   private static final int m = 1024;
   private static final long n = 86400000L;
   private static final long o = 2000L;
   private static final long p = 30000L;
   private static final long q = 2000L;
   private final Map<Long, dG> r;
   private final Map<Integer, Long> s;
   private final Map<Long, dL> t;
   private final Map<Long, dJ> u;
   private final Map<Long, Map<Integer, dL>> v;
   private final Map<Long, Long> w;
   private long x;
   private final Map<Long, Long> y;
   private final Map<Long, Long> z;
   private static final int A = 150;
   private final Map<Long, Set<Long>> B;
   private final Map<Long, Long> C;
   private final Map<Long, Long> D;
   private final Map<Long, Long> E;
   private final Map<Long, Integer> F;
   private final Set<Long> G;
   private final Set<Long> H;
   private final Set<Long> I;
   private final Map<Long, Long> J;
   private static final long K = 10000L;
   private final ArrayDeque<Long> L;
   private boolean M;
   private static final int N = 4;
   private final Map<Integer, List<dS.a>> O;
   private final Set<Long> P;
   private final Set<Long> Q;
   private final Map<Long, Long> R;
   private final Map<Long, List<dD>> S;
   private int T;
   private int U;
   private long V;
   private boolean W;
   private long X;
   private static final long Y = 5000L;
   private boolean Z;
   private int aa;
   private long ab;
   private int ac;
   private final List<dS.b> ad;

   private static native rm b();

   native void a(dH var1);

   private native long c();

   private native void a(long var1, Runnable var3);

   private native void d();

   native void b(dH var1);

   public native void a();

   private native void b(dH var1, JSONObject var2);

   private static native List<dL> a(JSONArray var0);

   private native void a(dH var1, JSONArray var2);

   static native String a(long var0);

   static native long a(dJ var0);

   native dJ b(long var1);

   native dJ a(dH var1, JSONObject var2);

   private static native dL b(dH var0, dL var1);

   native void a(dH var1, long var2);

   private native void c(dH var1, JSONObject var2);

   private native void e();

   private native void a(long var1, dG var3, dL var4);

   private native Long a(dG var1);

   private native dD a(dH var1, long var2, JSONObject var4);

   private native dL a(dH var1, long var2, int var4);

   private static native String c(JSONObject var0);

   private native void a(dH var1, long var2, dG var4, JSONObject var5, boolean var6);

   private static native void a(dG var0, dD var1);

   private native void a(dG var1, long var2, dD var4, dD var5);

   private static native long b(dG var0);

   private static native dD a(dG var0, String var1);

   private static native dD a(dG var0, String var1, dD.a var2);

   private native boolean a(long var1, long var3);

   private native dD a(long var1, long var3, String var5);

   private native void a(dG var1, long var2);

   private static native long c(dG var0);

   private native long a(dH var1, long var2, dG var4, JSONArray var5);

   native void a(dH var1, dG var2);

   private native void a(dH var1, long var2, dG var4);

   private native void c(dH var1);

   private native void a(dH var1, long var2, dG var4, long var5, long var7, int var9);

   private native void a(dH var1, long var2, dG var4, long var5, long var7, int var9, int var10);

   native dG a(dH var1, dL var2);

   private native void a(dH var1, dL var2, dG var3, dS.a var4);

   private native void a(dH var1, dL var2, dG var3, int var4);

   private native void b(dH var1, long var2, dG var4);

   private native void a(dH var1, long var2, dG var4, int var5);

   native void b(dH var1, dG var2);

   native void a(dH var1, dG var2, String var3, Consumer<dD> var4);

   private native void a(dH var1, long var2, dG var4, dD var5, Consumer<dD> var6);

   private native void a(dG var1, Long var2, dD var3, String var4, Consumer<dD> var5, boolean var6);

   native void c(dH var1, dG var2);

   private native void c(long var1);

   native void a(dH var1, String var2, JSONObject var3);

   private native void e(dH var1, JSONObject var2);

   private static native void b(dG var0, long var1);

   private static native dL a(dH var0, int var1);

   static native dL a(JSONObject var0);

   private static native String a(JSONObject var0, String var1);

   private static native boolean d(JSONObject var0);

   static native boolean b(JSONObject var0);

   private static native String b(JSONObject var0, String var1);

   private static native void a(String var0, String var1);

   private static native String f();

   private dS() {
      this.compiled$init$5e8b4ea5$522();
   }

   static {
      NativeMethodLookup.lookup(dS.class, 475);
      compiled$clinit$5e8b4ea5();
   }

   private interface a {
      void a(long var1);

      void a(String var1);
   }

   private record b() {
      private final long a;
      private final int b;
      private final Runnable c;

      private b(long var1, int var3, Runnable var4) {
         this.compiled$init$68f23e23$521(var1, var3, var4);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native long a();

      public native int b();

      public native Runnable c();

      static {
         NativeMethodLookup.lookup(dS.b.class, 474);
      }
   }
}

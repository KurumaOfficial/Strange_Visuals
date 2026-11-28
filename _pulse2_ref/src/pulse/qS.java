package pulse;

import aethereal.NativeMethodLookup;
import java.io.File;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONObject;
import org.json.JSONString;

public final class qS {
   public static final int a = 15;
   public static final int b = 16;
   static final int c = 65536;
   static final int d = 62464;
   static final int e = 200;
   private static final int g = 600;
   private static final int h = 3;
   private static final int i = 200;
   private static final long j = 5000L;
   private static final long k = 600000L;
   private static final long l = 600000L;
   private static final long m = 10000L;
   private static final int n = 6;
   private static final int o = 30;
   private static final Set<String> p;
   private static final Set<String> q;
   static final Set<String> f;
   private static final qS r;
   private final ArrayDeque<qS.b> s;
   private final Map<String, Integer> t;
   private final Map<String, Boolean> u;
   private final ArrayDeque<JSONObject> v;
   private final Map<String, Long> w;
   private final Map<String, JSONObject> x;
   private volatile qP y;
   private volatile long z;
   private volatile boolean A;
   private volatile boolean B;
   private volatile String C;
   private ScheduledExecutorService D;
   private boolean E;
   private long F;
   private long G;
   private long H;
   private int I;
   private int J;
   private long K;
   private long L;
   private static final String M;

   public static native qS a();

   private qS() {
      this.compiled$init$5e8b5038$1822();
   }

   public synchronized native void b();

   public native qP c();

   public native boolean d();

   public native void e();

   public native void f();

   native void a(String var1, String var2, JSONObject var3, JSONObject var4, boolean var5, boolean var6);

   private native void c(String var1);

   private native void a(Iterator<qS.b> var1, qS.b var2);

   private native void h();

   private native void i();

   private native void j();

   private native void k();

   private native JSONObject a(qS.b var1);

   private static native String a(qS.b var0, JSONObject var1);

   private native qS.a a(int var1);

   private native JSONObject a(String var1, long var2, qS.a var4, qP var5);

   private native void a(rm var1, qP var2);

   private native void a(List<qS.b> var1);

   native boolean a(String var1);

   private native void a(long var1, String var3);

   private static native long a(long var0);

   private native void b(List<qS.b> var1);

   private native void c(List<qS.b> var1);

   private native void b(long var1);

   private native void a(rm var1);

   private static native JSONObject a(JSONObject var0);

   private static native File l();

   private native void m();

   private static native void a(qP var0);

   native void a(String var1, JSONObject var2, String var3);

   static native int b(String var0);

   private static native String n();

   static native String g();

   static {
      NativeMethodLookup.lookup(qS.class, 1695);
      compiled$clinit$5e8b5038();
   }

   private static native String readBuildSha();

   private record a() {
      private final List<qS.b> a;
      private final JSONObject b;
      private final List<String> c;

      private a(List<qS.b> var1, JSONObject var2, List<String> var3) {
         this.compiled$init$68f826f5$1819(var1, var2, var3);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native List<qS.b> a();

      public native JSONObject b();

      public native List<String> c();

      static {
         NativeMethodLookup.lookup(qS.a.class, 1692);
      }
   }

   static final class b {
      final String a;
      final String b;
      final JSONObject c;
      final JSONObject d;
      final long e;
      final String f;
      boolean g;
      int h;
      int i;

      b(String var1, String var2, JSONObject var3, JSONObject var4, long var5) {
         this.compiled$init$68f826f6$1820(var1, var2, var3, var4, var5);
      }

      static {
         NativeMethodLookup.lookup(qS.b.class, 1693);
      }
   }

   private record c() implements JSONString {
      private final String a;

      private c(String var1) {
         this.compiled$init$68f826f7$1821(var1);
      }

      public native String toJSONString();

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String a();

      static {
         NativeMethodLookup.lookup(qS.c.class, 1694);
      }
   }
}

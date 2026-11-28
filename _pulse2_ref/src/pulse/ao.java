package pulse;

import aethereal.NativeMethodLookup;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONObject;
import org.slf4j.Logger;

final class ao {
   static final String a = "pulse.browser.dir";
   static final String b = ".pulse-engine.json";
   static final int c = 2;
   static final long d = 86400000L;
   private static final Logger f;
   private static final String g = "current.json";
   private static final String h = "state.lock";
   static final int e = 65536;
   private static final long i = 10000L;
   private static final Map<Path, ReentrantLock> j;
   private final Path k;
   private final Path l;
   private final String m;
   private int n;
   private int o;
   private int p;
   private final Set<Integer> q;
   private final Map<Integer, Integer> r;
   private final Map<Integer, Long> s;
   private boolean t;
   private int u;
   private static final long v;

   ao(Path var1, Path var2) {
      this.compiled$init$5e8b4e64$142(var1, var2);
   }

   static native Path a(Path var0);

   static native Path a();

   static native String b();

   native Path c();

   native Path d();

   native Path e();

   native Path a(int var1);

   native Path f();

   native Path g();

   native Path h() throws IOException;

   static native void b(Path var0) throws IOException;

   static native void c(Path var0) throws IOException;

   synchronized native ao.b i();

   native boolean j();

   private native ao.b k(int var1);

   private static native JSONObject e(Path var0);

   private native List<Integer> r();

   private static native int a(String var0);

   synchronized native int k();

   synchronized native int l();

   synchronized native int m();

   synchronized native boolean b(int var1);

   synchronized native boolean c(int var1);

   synchronized native boolean d(int var1);

   native boolean e(int var1);

   native void f(int var1) throws IOException;

   native void g(int var1) throws IOException;

   native boolean h(int var1) throws IOException;

   native boolean a(int var1, long var2) throws IOException;

   native void n() throws IOException;

   native Path i(int var1) throws IOException;

   private native Set<Integer> s();

   native Path j(int var1) throws IOException;

   native void a(an var1, Path var2) throws IOException;

   native void o();

   private native boolean t();

   private native boolean u();

   private native void a(int var1, Path var2);

   private native void v();

   native void p();

   private native void w();

   private static native long f(Path var0);

   private native void g(Path var1);

   static native void d(Path var0) throws IOException;

   private native void a(ao.a var1) throws IOException;

   private static native FileLock a(FileChannel var0) throws IOException;

   private native JSONObject h(Path var1) throws IOException;

   private synchronized native void x();

   private static native boolean a(JSONObject var0);

   private native void y() throws IOException;

   static native void a(Path var0, byte[] var1) throws IOException;

   private static native void a(Path var0, Path var1) throws IOException;

   static {
      NativeMethodLookup.lookup(ao.class, 137);
      compiled$clinit$5e8b4e64();
   }

   private interface a {
      void apply() throws IOException;
   }

   record b() {
      private final Path a;
      private final int b;
      private final String c;
      private final boolean d;

      b(Path var1, int var2, String var3, boolean var4) {
         this.compiled$init$68f14a22$141(var1, var2, var3, var4);
      }

      native Path a();

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native Path b();

      public native int c();

      public native String d();

      public native boolean e();

      static {
         NativeMethodLookup.lookup(ao.b.class, 136);
      }
   }
}

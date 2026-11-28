package pulse;

import aethereal.NativeMethodLookup;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;
import org.slf4j.Logger;

final class af implements AutoCloseable {
   static final int a = 1;
   private static final Logger f;
   static final int b = 262144;
   private static final int g = 1024;
   static final long c = 8388608L;
   private static final int h = 4096;
   private static final long i = 5000L;
   private static final long j = 30000L;
   private static final long k = 2000L;
   private static final long l = 15000L;
   private static final String m = "\u0000move";
   private final List<String> n;
   private final Path o;
   private final Path p;
   private Process q;
   private OutputStream r;
   private Thread s;
   private volatile Path t;
   private volatile Path u;
   private final ArrayDeque<af.a> v;
   private long w;
   private final LinkedBlockingDeque<String> x;
   private final AtomicReference<String> y;
   private final CountDownLatch z;
   private static final String A;
   private volatile JSONObject B;
   private volatile af.b C;
   private volatile boolean D;
   private volatile boolean E;
   private volatile boolean F;
   private volatile boolean G;
   private volatile long H;
   private volatile int I;
   private volatile int J;
   private volatile long K;
   private volatile boolean L;
   private volatile long M;
   private long N;
   private long O;
   private int P;
   long d;
   long e;

   af(List<String> var1, Path var2, Path var3) {
      this.compiled$init$5e8b4e5b$110(var1, var2, var3);
   }

   static native List<String> a(Path var0, Path var1, Path var2);

   static native String a(Locale var0);

   native void a() throws IOException;

   private native void a(InputStream var1);

   private native void a(ByteArrayOutputStream var1);

   private native void b(ByteArrayOutputStream var1);

   private native void a(af.a var1, String var2);

   private static native boolean a(String var0);

   private native void a(af.b var1);

   private native void q();

   native JSONObject b();

   native long c();

   native long d();

   native void a(long var1) throws InterruptedException;

   native af.b b(long var1) throws InterruptedException;

   native JSONObject e();

   private native void r();

   native void a(JSONObject var1);

   native void b(JSONObject var1);

   native void f();

   native boolean g();

   native boolean h();

   native boolean i();

   native boolean j();

   native boolean k();

   native int l();

   native int m();

   native int n();

   @Override
   public native void close();

   native void c(long var1);

   native void a(Path var1, Path var2);

   native void o();

   private native void s();

   static native String p();

   static {
      NativeMethodLookup.lookup(af.class, 104);
      compiled$clinit$5e8b4e5b();
   }

   private record a() {
      private final JSONObject a;
      private final int b;

      private a(JSONObject var1, int var2) {
         this.compiled$init$68f12858$108(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native JSONObject a();

      public native int b();

      static {
         NativeMethodLookup.lookup(af.a.class, 102);
      }
   }

   static enum b {
      a,
      b,
      c,
      d,
      e,
      f;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(af.b.class, 103);
         compiled$clinit$68f12859();
      }
   }
}

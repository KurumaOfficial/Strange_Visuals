package pulse;

import aethereal.NativeMethodLookup;
import java.io.IOException;
import java.nio.file.Path;
import java.security.PublicKey;
import java.time.Duration;
import java.util.List;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import org.slf4j.Logger;

final class ap {
   private static final Logger g;
   static final List<String> a;
   static final String b;
   static final String c = "manifest.json.minisig";
   private static final String h = "/pulse-browser.properties";
   static final int d = 65536;
   private static final int i = 64;
   static final long e = 838860800L;
   static final long f = 2147483648L;
   private static final Duration j;
   private static final Duration k;
   private static final long l = 65536L;
   private final ao m;
   private final ap.b n;
   private final OkHttpClient o;
   private volatile ap.c p;
   private volatile long q;
   private volatile long r;
   private volatile boolean s;
   private volatile Call t;
   private volatile boolean u;
   private volatile String v;

   ap(ao var1, ap.b var2) {
      this.compiled$init$5e8b4e65$149(var1, var2);
   }

   static native ap a(ao var0);

   native ap.a local$native$b$1() throws am;

   native void local$native$a$2(an var1) throws am;

   native void c();

   native List<String> b(String var1);

   private static native String d(String var0);

   native ap.c d();

   native long e();

   native long f();

   native void g();

   static native void a(Path var0) throws am, IOException;

   static native List<String> a(String var0, Path var1);

   static {
      NativeMethodLookup.lookup(ap.class, 141);
      compiled$clinit$5e8b4e65();
   }

   ap.a b() throws am {
      return new ap.a(null, false);
   }

   void a(an var1) throws am {
   }

   record a() {
      private final an a;
      private final boolean b;

      a(an var1) {
         this(var1, false);
      }

      a(an var1, boolean var2) {
         this.compiled$init$68f14de2$144(var1, var2);
      }

      native boolean a();

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native an b();

      public native boolean c();

      static {
         NativeMethodLookup.lookup(ap.a.class, 138);
      }
   }

   record b() {
      private final String a;
      private final PublicKey b;
      private final boolean c;
      private final long d;
      private final long e;
      private final Duration f;
      private final Duration g;
      private final long h;
      private final List<String> i;

      b(String var1, PublicKey var2, boolean var3, long var4, long var6, Duration var8, Duration var9, long var10, List<String> var12) {
         this.compiled$init$68f14de3$145(var1, var2, var3, var4, var6, var8, var9, var10, var12);
      }

      b(String var1, PublicKey var2, boolean var3, long var4, long var6, Duration var8, Duration var9, long var10) {
         this(var1, var2, var3, var4, var6, var8, var9, var10, List.of());
      }

      b(String var1, PublicKey var2, boolean var3, long var4, long var6) {
         this(var1, var2, var3, var4, var6, ap.j, ap.k, 65536L);
      }

      native List<String> a();

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String b();

      public native PublicKey c();

      public native boolean d();

      public native long e();

      public native long f();

      public native Duration g();

      public native Duration h();

      public native long i();

      public native List<String> j();

      static {
         NativeMethodLookup.lookup(ap.b.class, 139);
      }
   }

   static enum c {
      a,
      b,
      c,
      d,
      e;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(ap.c.class, 140);
         compiled$clinit$68f14de4();
      }
   }
}

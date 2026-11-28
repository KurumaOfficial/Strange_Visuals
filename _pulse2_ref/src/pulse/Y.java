package pulse;

import aethereal.NativeMethodLookup;
import com.google.gson.JsonObject;
import java.net.http.HttpClient;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Supplier;
import java.util.regex.Pattern;

public final class Y {
   private static final String a = "54fd49e4-2103-4044-9603-2b028c814ec3";
   private static final String b = "XboxLive.signin%20XboxLive.offline_access";
   private static final Duration c;
   private static final Pattern d;
   private static final String e = "$1-$2-$3-$4-$5";
   private static final HttpClient f;
   private static volatile Thread g;
   private static final AtomicBoolean h;

   private Y() {
   }

   public static native boolean a();

   public static native void b();

   public static native void a(Y.c var0);

   public static native void a(Supplier<String> var0, Y.c var1);

   private static native void a(Y.c var0, Y.b var1);

   private static native Y.d a(String var0, String var1) throws Exception;

   private static native String a(String var0);

   private static native HttpResponse<String> b(String var0, String var1) throws Exception;

   private static native HttpResponse<String> c(String var0, String var1) throws Exception;

   private static native JsonObject a(HttpResponse<String> var0, String var1) throws Y.a;

   private static native String a(JsonObject var0, String var1);

   private static native String b(String var0);

   static {
      NativeMethodLookup.lookup(Y.class, 93);
      compiled$clinit$72889f63();
   }

   private static final class a extends Exception {
      a(String var1) {
         super(var1);
      }
   }

   private interface b {
      Y.d run() throws Exception;
   }

   public interface c {
      void a(String var1, String var2);

      void a(Y.d var1);

      void a(String var1);
   }

   public static final class d {
      public final String a;
      public final UUID b;
      public final String c;
      public final String d;
      final String e;

      d(String var1, UUID var2, String var3, String var4, String var5) {
         this.compiled$init$72de5763$96(var1, var2, var3, var4, var5);
      }

      static {
         NativeMethodLookup.lookup(Y.d.class, 92);
      }
   }
}

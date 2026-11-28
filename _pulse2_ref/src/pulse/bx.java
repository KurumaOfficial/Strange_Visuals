package pulse;

import aethereal.NativeMethodLookup;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.nio.file.Path;
import java.util.List;
import org.json.JSONArray;

public final class bx {
   private static final String a = "/assets/pulse/emotes/bobj/";
   private static final int b = 6;
   private static final int c = 5000;
   private static bF d;

   private bx() {
   }

   public static native void a();

   private static native void b();

   private static native void a(String var0);

   private static native List<bG> a(String var0, JSONArray var1);

   private static native void a(String var0, String var1);

   private static native String a(HttpURLConnection var0) throws Exception;

   private static native Path c();

   private static native Path d();

   private static native Path e();

   private static native String f();

   private static native String g();

   private static native void b(String var0, String var1);

   private static native InputStream b(String var0);

   static {
      NativeMethodLookup.lookup(bx.class, 264);
   }
}

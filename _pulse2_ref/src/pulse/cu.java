package pulse;

import aethereal.NativeMethodLookup;
import java.net.HttpURLConnection;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

public final class cu {
   private static final int a = 6;
   private static final int b = 5000;
   private static final Map<Integer, cx> c;
   private static volatile List<cx> d;

   private cu() {
   }

   public static native cx a(int var0);

   public static native List<cx> a();

   public static native void b();

   private static native void c();

   private static native boolean b(int var0);

   private static native void a(String var0);

   private static native void a(List<Integer> var0);

   private static native String a(HttpURLConnection var0) throws Exception;

   private static native Path d();

   private static native Path e();

   private static native Path f();

   private static native String g();

   private static native String h();

   private static native void a(String var0, String var1);

   static {
      NativeMethodLookup.lookup(cu.class, 325);
      compiled$clinit$5e8b4ea8();
   }
}

package pulse;

import aethereal.NativeMethodLookup;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public final class im {
   private static final String a = ".json";
   private static final String b = ".active_profile";

   private im() {
   }

   static native List<String> a();

   static native boolean a(String var0);

   static native boolean b(String var0);

   static native boolean c(String var0);

   static native boolean a(Path var0, String var1);

   public static native String b();

   public static native Path c();

   private static native String d(String var0);

   private static native Path f();

   static native Path d();

   static native boolean e();

   private static native Path g();

   private static native Path e(String var0);

   private static native Path h();

   private static native boolean f(String var0);

   private static native boolean i() throws IOException;

   private static native void b(Path var0, String var1) throws IOException;

   private static native void a(Path var0, Path var1) throws IOException;

   private static native void b(Path var0, Path var1) throws IOException;

   static {
      NativeMethodLookup.lookup(im.class, 1043);
   }
}

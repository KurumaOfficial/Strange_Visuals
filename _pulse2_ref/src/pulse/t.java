package pulse;

import aethereal.NativeMethodLookup;
import java.nio.file.Path;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;

public final class t {
   public static final Set<String> a;
   public static final long b = 524288L;
   public static final int c = 300;
   private static final int d = 2000;
   private static final int e = 8;
   private static final String[] f;
   private static final String[] g;
   private static final Pattern h;
   private static final Pattern i;
   private static final Pattern j;
   private static final Set<String> k;

   public static native boolean a(String var0);

   public static native boolean b(String var0);

   public static native String a(Path var0, Path var1);

   public static native Path a(Path var0, String var1);

   public static native List<Path> b(Path var0, String var1);

   private t() {
   }

   static {
      NativeMethodLookup.lookup(t.class, 45);
      compiled$clinit$72889f7e();
   }
}

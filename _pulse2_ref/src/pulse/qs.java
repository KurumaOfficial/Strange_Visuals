package pulse;

import aethereal.NativeMethodLookup;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

public final class qs {
   private static final byte[] a;
   private static final int b = 128;
   private final Path c;
   private final byte[] d;
   private final long e;
   private final int f;
   private final Map<String, long[]> g;

   private qs(Path var1, byte[] var2, long var3, int var5, Map<String, long[]> var6) {
      this.compiled$init$5e8b5058$1748(var1, var2, var3, var5, var6);
   }

   public native int a();

   public native boolean a(String var1);

   public native List<String> b();

   public native byte[] b(String var1);

   static {
      NativeMethodLookup.lookup(qs.class, 1643);
      compiled$clinit$5e8b5058();
   }
}

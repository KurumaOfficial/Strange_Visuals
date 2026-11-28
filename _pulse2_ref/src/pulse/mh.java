package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;

public final class mh {
   private static final List<mg> a;

   private mh() {
   }

   public static native List<mg> a();

   private static native mg a(String var0, md var1, long var2, mf... var4);

   private static native mf a(String var0, float var1, float var2);

   static {
      NativeMethodLookup.lookup(mh.class, 1344);
      compiled$clinit$5e8b4fd1();
   }

   private static native List<mg> buildAll();
}

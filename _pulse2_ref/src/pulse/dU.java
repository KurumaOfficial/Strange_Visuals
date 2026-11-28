package pulse;

import aethereal.NativeMethodLookup;
import org.json.JSONObject;

final class dU {
   static final dU a;
   private static final int b = 79;
   private static final long c = 15000L;
   private String d;
   private String e;
   private boolean f;
   private long g;
   private long h;
   private static final long i = 10000L;
   private int j;

   private dU() {
   }

   private native long a();

   native void a(dH var1, String var2);

   native void a(dH var1);

   native void b(dH var1);

   native void b(dH var1, String var2);

   private native long b();

   private static native boolean a(JSONObject var0);

   private native void c(dH var1);

   private static native dO a(String var0);

   static {
      NativeMethodLookup.lookup(dU.class, 479);
      compiled$clinit$5e8b4ea7();
   }
}

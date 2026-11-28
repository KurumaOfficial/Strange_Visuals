package pulse;

import aethereal.NativeMethodLookup;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import net.minecraft.resources.Identifier;

public class rn {
   private static final ConcurrentHashMap<String, Identifier> a;
   private static final Set<String> b;
   private static final ConcurrentHashMap<String, Long> c;
   private static final ConcurrentHashMap<String, Integer> d;
   private static final long e = 60000L;
   private static final long f = 600000L;
   private static final long g = 1800000L;
   private static final int h = 5242880;
   private static final int i = 4096;
   private static final ExecutorService j;
   private static volatile String k;

   public static native void a(String var0);

   public static native Identifier b(String var0);

   private static native String c(String var0);

   private static native void d(String var0);

   private static native void a(String var0, long var1);

   private static native boolean a(byte[] var0);

   private static native String e(String var0);

   static {
      NativeMethodLookup.lookup(rn.class, 1726);
      compiled$clinit$5e8b5072();
   }
}

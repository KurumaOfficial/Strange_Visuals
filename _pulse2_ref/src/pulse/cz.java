package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;

public final class cz {
   private static final cz b;
   private static final int c = 16;
   private static final int d = 16;
   private static final int e = 64;
   private static final int f = 50;
   public static final long a = 90000L;
   private final List<cv> g;
   private final Map<String, Integer> h;
   private final Map<Integer, Integer> i;
   private volatile String j;
   private volatile List<Integer> k;

   private cz() {
      this.compiled$init$5e8b4ead$379();
   }

   public static native cz a();

   public native void a(List<Integer> var1, Map<Integer, Integer> var2);

   public native void a(int var1, int var2);

   public native List<cx> b();

   public native cx c();

   public native void a(cx var1);

   public native int b(cx var1);

   public native List<cv> d();

   public native void a(BlockPos var1, Direction var2, Direction var3);

   public native void a(String var1, int var2, BlockPos var3, int var4, int var5, String var6);

   public native void a(String var1);

   private native int g();

   private native int h();

   private native int b(String var1);

   private native void c(String var1);

   private native void i();

   public native void e();

   public native String f();

   static {
      NativeMethodLookup.lookup(cz.class, 332);
      compiled$clinit$5e8b4ead();
   }
}

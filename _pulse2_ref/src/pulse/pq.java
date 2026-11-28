package pulse;

import aethereal.NativeMethodLookup;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;

public final class pq {
   private static final Long2IntOpenHashMap a;
   private static volatile LongOpenHashSet b;
   private static volatile Level c;

   private pq() {
   }

   public static native boolean a(Level var0, BlockPos var1);

   public static synchronized native void a(Level var0, long[] var1);

   public static synchronized native void b(Level var0, long[] var1);

   private static native void a();

   static {
      NativeMethodLookup.lookup(pq.class, 1545);
      compiled$clinit$5e8b5037();
   }
}

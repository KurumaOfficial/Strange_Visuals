package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;

public record cv() {
   private final String a;
   private final BlockPos b;
   private final Direction c;
   private final Direction d;
   private final cx e;
   private final long f;
   private final String g;

   public cv(String var1, BlockPos var2, Direction var3, Direction var4, cx var5, long var6, String var8) {
      this.compiled$init$5e8b4ea9$372(var1, var2, var3, var4, var5, var6, var8);
   }

   public native boolean a(BlockPos var1, Direction var2);

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native String a();

   public native BlockPos b();

   public native Direction c();

   public native Direction d();

   public native cx e();

   public native long f();

   public native String g();

   static {
      NativeMethodLookup.lookup(cv.class, 326);
   }
}

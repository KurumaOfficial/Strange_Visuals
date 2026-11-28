package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

final class pJ {
   static final float a = 3.6F;
   static final float b = 4.2F;
   private static int c;
   private final ClientLevel d;
   private final List<pJ.a> e;
   private final List<pJ.b> f;
   private final int[] g;
   private int h;
   private int i;
   private boolean j;

   private pJ(ClientLevel var1, List<pJ.a> var2, List<pJ.b> var3) {
      this.compiled$init$5e8b5010$1690(var1, var2, var3);
   }

   static native pJ a(ClientLevel var0, double var1, double var3, double var5);

   private static native float a(int var0, int var1, int var2);

   native void a(float var1, float var2, float var3);

   private native void a(int var1, int var2, boolean var3);

   native void a();

   static {
      NativeMethodLookup.lookup(pJ.class, 1586);
      compiled$clinit$5e8b5010();
   }

   private record a() {
      private final int a;
      private final BlockPos b;
      private final int c;
      private final float d;

      private a(int var1, BlockPos var2, int var3, float var4) {
         this.compiled$init$68f790cd$1688(var1, var2, var3, var4);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native int a();

      public native BlockPos b();

      public native int c();

      public native float d();

      static {
         NativeMethodLookup.lookup(pJ.a.class, 1584);
      }
   }

   private record b() {
      private final long a;
      private final BlockState b;
      private final float c;

      private b(long var1, BlockState var3, float var4) {
         this.compiled$init$68f790ce$1689(var1, var3, var4);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native long a();

      public native BlockState b();

      public native float c();

      static {
         NativeMethodLookup.lookup(pJ.b.class, 1585);
      }
   }
}

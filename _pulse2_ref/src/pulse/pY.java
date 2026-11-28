package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.renderpearl.api.textures.GpuTexture;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import java.nio.ByteBuffer;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;

public final class pY {
   public static final float a = -20000.0F;
   private static final int b = 32;
   private static final int c = 64;
   private static final int d = 256;
   private static final int e = 16;
   private static final int f = 8;
   private static final long g = Long.MIN_VALUE;
   private static final int[] h;
   private final float[] i;
   private final int[] j;
   private final BlockState[] k;
   private static int l;
   private int m;
   private final long[] n;
   private final boolean[] o;
   private final ByteBuffer p;
   private final MutableBlockPos q;
   private ClientLevel r;
   private GpuTexture s;
   private GpuTextureView t;
   private int u;
   private int v;
   private int w;

   public pY() {
      this.compiled$init$5e8b501f$1719();
   }

   public native GpuTextureView a();

   public native int b();

   public native int c();

   public native double a(int var1, int var2);

   public native void a(ClientLevel var1, double var2, double var4);

   private static native int b(int var0, int var1);

   private static native long c(int var0, int var1);

   private native void a(int var1, int var2, LevelChunk var3);

   private native void a(int var1);

   private static native int a(LevelChunk var0, int var1, int var2, int var3, int var4);

   private static native int a(BlockState var0, LevelChunk var1, BlockPos var2);

   private native void b(int var1);

   private native void e();

   private static native short a(float var0);

   public native void d();

   static {
      NativeMethodLookup.lookup(pY.class, 1614);
      compiled$clinit$5e8b501f();
   }

   private static native int[] order();
}

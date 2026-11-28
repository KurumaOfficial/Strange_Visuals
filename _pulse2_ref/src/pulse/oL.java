package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.renderpearl.api.textures.GpuSampler;
import com.mojang.renderpearl.api.textures.GpuTexture;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import java.util.Random;
import java.util.concurrent.CompletableFuture;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;

public final class oL {
   public static final String a = "NoiseAtlas";
   static final int b = 64;
   static final int c = 66;
   static final int d = 8;
   static final int e = 528;
   private static final Logger f;
   @Nullable
   private static CompletableFuture<byte[]> g;
   @Nullable
   private static GpuTexture h;
   @Nullable
   private static GpuTextureView i;
   private static boolean j;
   private static boolean k;
   private static final AutoCloseable l;

   private oL() {
   }

   public static native void a();

   @Nullable
   public static native GpuTextureView b();

   public static native GpuSampler c();

   private static native void f();

   private static native void g();

   static native byte[] d();

   static native byte[] e();

   private static native void a(float[] var0, int var1, float var2, Random var3);

   private static native float a(float var0);

   private static native void b(float[] var0, int var1, float var2, Random var3);

   static {
      NativeMethodLookup.lookup(oL.class, 1510);
      compiled$clinit$5e8b4ff3();
   }
}

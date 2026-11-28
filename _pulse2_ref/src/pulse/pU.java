package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import java.nio.ByteBuffer;
import java.util.Map;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.jspecify.annotations.Nullable;

public final class pU {
   private static final int a = 0;
   private static final int b = 1;
   private static final int c = 2;
   private static final int d = 3;
   private static final int e = 4;
   private static final int f = 5;
   private static final int g = 6;
   private static final int h = 7;
   private static final int[] i;
   private final int[] j;
   private final int[] k;
   private final float[][] l;
   private final int[][] m;
   private final Map<String, Integer> n;
   private final ByteBuffer o;
   private final oS p;
   @Nullable
   private GpuBufferSlice q;
   private final Matrix4f r;

   public pU(String var1, String... var2) {
      this.compiled$init$5e8b501b$1713(var1, var2);
   }

   public native pU a(String var1, float... var2);

   public native pU a(String var1, Matrix4fc var2);

   public native pU a(String var1, int... var2);

   private static native boolean a(int var0);

   public native GpuBufferSlice a();

   @Nullable
   public native GpuBufferSlice b();

   static {
      NativeMethodLookup.lookup(pU.class, 1608);
      compiled$clinit$5e8b501b();
   }
}

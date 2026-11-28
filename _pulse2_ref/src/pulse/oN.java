package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.renderpearl.api.GpuFormat;
import org.joml.Vector4fc;
import org.jspecify.annotations.Nullable;

public final class oN implements AutoCloseable {
   private final String a;
   @Nullable
   private final GpuFormat b;
   @Nullable
   private final GpuFormat c;
   @Nullable
   private RenderTarget d;

   public oN(String var1, @Nullable GpuFormat var2, @Nullable GpuFormat var3) {
      this.compiled$init$5e8b4ff5$1614(var1, var2, var3);
   }

   public native RenderTarget a(int var1, int var2);

   public native RenderTarget a();

   public native void a(Vector4fc var1, boolean var2);

   @Nullable
   public native RenderTarget b();

   @Override
   public native void close();

   @Override
   public native String toString();

   static {
      NativeMethodLookup.lookup(oN.class, 1512);
   }
}

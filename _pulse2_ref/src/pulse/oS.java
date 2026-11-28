package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.client.renderer.DynamicGpuDataStorageMapped;
import net.minecraft.client.renderer.DynamicGpuDataStorage.DynamicGpuData;
import org.jspecify.annotations.Nullable;

public final class oS implements AutoCloseable {
   private static final List<oS> a;
   private static boolean b;
   private final String c;
   private final int d;
   @Nullable
   private DynamicGpuDataStorageMapped<oS.a> e;
   private boolean f;

   public oS(String var1, int var2) {
      this.compiled$init$5e8b4ffa$1620(var1, var2);
   }

   public native GpuBufferSlice a(Consumer<Std140Builder> var1);

   public native GpuBufferSlice a(ByteBuffer var1);

   private native GpuBufferSlice b(Consumer<ByteBuffer> var1);

   @Override
   public native void close();

   private static native void a(oS var0);

   private static native void a();

   static {
      NativeMethodLookup.lookup(oS.class, 1518);
      compiled$clinit$5e8b4ffa();
   }

   private record a() implements DynamicGpuData {
      private final Consumer<ByteBuffer> a;

      private a(Consumer<ByteBuffer> var1) {
         this.compiled$init$68f73e37$1619(var1);
      }

      public native void write(ByteBuffer var1);

      @Override
      public native boolean equals(Object var1);

      @Override
      public native int hashCode();

      @Override
      public final native String toString();

      public native Consumer<ByteBuffer> a();

      static {
         NativeMethodLookup.lookup(oS.a.class, 1517);
      }
   }
}

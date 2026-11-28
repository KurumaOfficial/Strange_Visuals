package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.commands.GpuFence;
import java.nio.ByteBuffer;
import java.util.List;
import org.jspecify.annotations.Nullable;

public final class oJ implements AutoCloseable {
   private static final int a = 2;
   private static final List<oJ> b;
   private static boolean c;
   private final String d;
   private final int e;
   private long f;
   @Nullable
   private GpuBuffer g;
   private long h;
   private final List<GpuBuffer> i;
   private final List<oJ.a> j;
   private final List<GpuBuffer> k;
   private boolean l;

   public oJ(String var1, int var2) {
      this(var1, var2, 40);
   }

   static native oJ a(String var0, int var1);

   private oJ(String var1, int var2, int var3) {
      this.compiled$init$5e8b4ff1$1608(var1, var2, var3);
   }

   public native GpuBufferSlice a(ByteBuffer var1);

   native GpuBufferSlice a(ByteBuffer var1, int var2);

   private native GpuBuffer a(int var1);

   private static native long a(long var0, int var2);

   private native void a();

   @Override
   public native void close();

   private static native void a(oJ var0);

   private static native void b();

   static {
      NativeMethodLookup.lookup(oJ.class, 1506);
      compiled$clinit$5e8b4ff1();
   }

   private record a() {
      private final List<GpuBuffer> a;
      private final GpuFence b;

      private a(List<GpuBuffer> var1, GpuFence var2) {
         this.compiled$init$68f71c6e$1606(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native List<GpuBuffer> a();

      public native GpuFence b();

      static {
         NativeMethodLookup.lookup(oJ.a.class, 1505);
      }
   }
}

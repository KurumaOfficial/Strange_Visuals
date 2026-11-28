package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.renderpearl.api.textures.GpuTexture;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Path;

final class ae implements AutoCloseable {
   static final int a = 826688080;
   static final int b = 1;
   static final int c = 64;
   private static final long d = 4096L;
   private static final long e = 16384L;
   private static final int f = 0;
   private static final int g = 4;
   private static final int h = 8;
   private static final int i = 12;
   private static final int j = 16;
   private static final int k = 20;
   private static final int l = 24;
   private static final int m = 28;
   private static final int n = 32;
   private static final int o = 40;
   private static final int p = 48;
   private static final VarHandle q;
   private final FileChannel r;
   private final long s;
   private final int t;
   private final int u;
   private final long[] v;
   private ByteBuffer w;
   private long x;
   private int y;
   private boolean z;
   private GpuTexture A;
   private int B;
   private int C;
   private int D;
   private int E;
   private final ae.c F;

   private ae(FileChannel var1, ByteBuffer var2, long var3) throws ae.a {
      this.compiled$init$5e8b4e5a$107(var1, var2, var3);
   }

   static native ae a(Path var0) throws IOException;

   private long b(int var1) {
      return Integer.toUnsignedLong((int)q.getAcquire((ByteBuffer)this.w, (int)var1));
   }

   native int a();

   native int b();

   native int c();

   native boolean d();

   native ae.b e();

   native ByteBuffer a(ae.b var1);

   native void f();

   native void a(int var1, int var2, int var3);

   private native void b(ae.b var1);

   native int g();

   native int h();

   native boolean a(int var1);

   native void a(PoseStack var1, float var2, float var3, float var4, float var5);

   native void i();

   @Override
   public native void close();

   private static native void a(ByteBuffer var0);

   static {
      NativeMethodLookup.lookup(ae.class, 101);
      compiled$clinit$5e8b4e5a();
   }

   static final class a extends IOException {
      a(String var1) {
         super(var1);
      }
   }

   record b() {
      private final long a;
      private final int b;
      private final int c;
      private final int d;
      private final int e;
      private final long f;

      b(long var1, int var3, int var4, int var5, int var6, long var7) {
         this.compiled$init$68f12498$104(var1, var3, var4, var5, var6, var7);
      }

      native long a();

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native long b();

      public native int c();

      public native int d();

      public native int e();

      public native int f();

      public native long g();

      static {
         NativeMethodLookup.lookup(ae.b.class, 98);
      }
   }

   static final class c {
      static final long a = 250L;
      private static final int b = 8;
      private long c;

      native ae.c.a a(int var1, int var2, int var3, int var4, boolean var5, long var6);

      static {
         NativeMethodLookup.lookup(ae.c.class, 100);
      }

      static enum a {
         a,
         b,
         c;

         // $VF: Failed to inline enum fields
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         static {
            NativeMethodLookup.lookup(ae.c.a.class, 99);
            compiled$clinit$713a6716();
         }
      }
   }
}

package ru.pulse.clips;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice.MappedView;
import pulse.oN;
import pulse.pb;

final class c {
   private static final int a = 4;
   private static final int b = 0;
   private static final int c = 1;
   private static final int d = 2;
   private int e;
   private int f;
   private long g;
   private long h;
   private long i;
   private final oN j;
   private final GpuBuffer[] k;
   private final MappedView[] l;
   private final boolean[] m;
   private final long[] n;
   private final int[] o;
   private final long[] p;
   private int q;
   private long r;
   private int s;
   private int t;
   private boolean u;
   private long v;

   c() {
      this.compiled$init$2b98a135$218();
   }

   native void a(int var1, int var2, int var3, ClipsNative.Api var4);

   native int a();

   native long b();

   native void a(RenderTarget var1, ClipsNative.Api var2);

   private native void a(int var1, int var2, int var3);

   private native void a(ClipsNative.Api var1);

   private native void a(int var1);

   private native int d();

   private native int b(int var1);

   native void c();

   private native boolean e();

   private static native void a(pb var0, RenderTarget var1);

   private static native pb f();

   static {
      NativeMethodLookup.lookup(c.class, 187);
   }
}

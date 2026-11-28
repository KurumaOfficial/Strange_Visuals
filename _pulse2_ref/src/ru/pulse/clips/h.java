package ru.pulse.clips;

import aethereal.NativeMethodLookup;
import com.mojang.renderpearl.api.GpuFormat;
import com.mojang.renderpearl.api.textures.GpuTexture;
import com.sun.jna.Pointer;
import java.nio.ByteBuffer;
import java.nio.file.Path;
import java.util.function.Consumer;

public final class h {
   private final ClipsNative.Api a;
   private volatile int b;
   private volatile boolean c;
   private boolean d;
   private GpuTexture e;
   private GpuTexture f;
   private int g;
   private int h;
   private int i;
   private int j;
   private ByteBuffer k;
   private Pointer l;
   private final long[] m;
   private final long[] n;
   private boolean o;
   private long p;
   private long q;

   private h(ClipsNative.Api var1) {
      this.compiled$init$2b98a13a$225(var1);
   }

   public native boolean a();

   public native boolean b();

   public native boolean c();

   public native int d();

   public native int e();

   public native boolean f();

   public native boolean g();

   public native long h();

   private native void l();

   public native void a(boolean var1);

   public native void i();

   public native void a(long var1, boolean var3);

   public native void a(float var1);

   public native void b(float var1);

   public native long j();

   public native void a(int var1, int var2);

   private static native GpuTexture a(String var0, GpuFormat var1, int var2, int var3);

   public native void a(float var1, float var2, float var3, float var4, float var5, float var6);

   public native void a(Path var1, Consumer<Boolean> var2);

   private static native int a(double var0);

   public native void k();

   private native void m();

   static {
      NativeMethodLookup.lookup(h.class, 195);
   }
}

package ru.pulse.clips;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import pulse.Z;
import pulse.ob;
import pulse.ou;

final class m {
   static final float a = 13.0F;
   static final float b = 6.0F;
   static final float c = 5.0F;
   static final float d = 7.0F;
   static final int e = 16;
   static final float f = 4.0F;
   static final double g = 0.12;
   static final double h = 0.2;
   ob i;
   PoseStack j;
   float k;
   float l;
   int m;
   private int v;
   private int w;
   private final List<m.b> x;
   private final List<m.b> y;
   private final Map<Object, Z> z;
   private final Map<Object, Float> A;
   private final Map<Object, Z> B;
   m.a n;
   boolean o;
   static final String p = "\uf130";
   static final float q = 15.0F;
   static final float r = 9.0F;
   static final float s = 12.0F;
   static final float t = 7.0F;
   Object u;

   m() {
      this.compiled$init$2b98a13f$236();
   }

   native void a(ob var1, PoseStack var2, float var3, float var4);

   native void a();

   native void a(Object var1, float var2, float var3, float var4, float var5, Runnable var6);

   native void a(Object var1, float var2, float var3, float var4, float var5, Runnable var6, Runnable var7, m.a var8);

   native boolean a(float var1, float var2, float var3, float var4);

   native boolean a(float var1, float var2, int var3);

   native void a(float var1, float var2);

   private native m.b b(float var1, float var2);

   native boolean b();

   native float a(Object var1, boolean var2);

   native float a(Object var1, boolean var2, double var3);

   native float a(Object var1, float var2, double var3);

   native void a(Object var1);

   native float a(Object var1, double var2);

   static native float a(float var0);

   native float b(Object var1);

   native void a(Object var1, float var2, float var3);

   native void a(Object var1, float var2);

   native void c(Object var1);

   static native ou a(int var0);

   static native float a(String var0, int var1);

   native void a(String var1, float var2, float var3, float var4, int var5, Color var6);

   native void b(String var1, float var2, float var3, float var4, int var5, Color var6);

   native void c(String var1, float var2, float var3, float var4, int var5, Color var6);

   static native List<String> b(String var0, int var1, float var2);

   native void a(String var1, float var2, float var3, float var4, Color var5);

   native void a(String var1, float var2, float var3, float var4, Color var5, float var6);

   native void a(float var1, float var2, float var3, float var4, Color var5, Color var6);

   native void a(float var1, float var2, float var3, Color var4);

   native void b(String var1, float var2, float var3, float var4, Color var5);

   private static native int b(float var0);

   native void a(float var1, float var2, float var3, float var4, float var5, Color var6);

   native void a(float var1, float var2, float var3, float var4, float var5, Color var6, Color var7);

   native void b(float var1, float var2, float var3, float var4, float var5, Color var6);

   static native float a(String var0, String var1);

   native void a(Object var1, float var2, float var3, float var4, String var5, String var6, m.c var7, boolean var8, Runnable var9);

   native void a(Object var1, float var2, float var3, float var4, float var5, String var6, float var7, String var8, m.c var9, boolean var10, Runnable var11);

   native void a(Object var1, float var2, float var3, float var4, String var5, float var6, Color var7, Color var8, boolean var9, Runnable var10);

   native void a(Object var1, float var2, float var3, boolean var4, Runnable var5);

   native void a(Object var1, float var2, float var3, float var4, String[] var5, int var6, IntConsumer var7);

   native void a(Object var1, float var2, float var3, float var4, float var5, String[] var6, int var7, IntConsumer var8);

   native void a(Object var1, float var2, float var3, float var4, float var5, Consumer<Float> var6, Runnable var7);

   native void a(String var1, float var2, float var3, float var4, Color var5, Color var6);

   static native float a(String var0);

   native void a(float var1, float var2, float var3, float var4, float var5, String var6);

   static {
      NativeMethodLookup.lookup(m.class, 205);
   }

   interface a {
      void a(float var1, float var2);

      default void b(float var1, float var2) {
      }
   }

   record b() {
      private final Object a;
      private final float b;
      private final float c;
      private final float d;
      private final float e;
      private final int f;
      private final Runnable g;
      private final Runnable h;
      private final m.a i;

      b(Object var1, float var2, float var3, float var4, float var5, int var6, Runnable var7, Runnable var8, m.a var9) {
         this.compiled$init$27f5523d$234(var1, var2, var3, var4, var5, var6, var7, var8, var9);
      }

      native boolean a(float var1, float var2);

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native Object a();

      public native float b();

      public native float c();

      public native float d();

      public native float e();

      public native int f();

      public native Runnable g();

      public native Runnable h();

      public native m.a i();

      static {
         NativeMethodLookup.lookup(m.b.class, 203);
      }
   }

   static enum c {
      a,
      b,
      c,
      d;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(m.c.class, 204);
         compiled$clinit$27f5523e();
      }
   }
}

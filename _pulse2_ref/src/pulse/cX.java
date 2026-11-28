package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.List;

final class cX {
   private final List<cX.b> a;
   private final List<cX.a> b;
   private final float c;
   private float d;
   private float e;
   private float f;
   private float g;

   private cX(float var1) {
      this.compiled$init$5e8b4e8b$429(var1);
   }

   native float a();

   native float b();

   native float c();

   native float d();

   static native cX a(String var0, float var1);

   static native cX b(String var0, float var1);

   private native void a(String var1, boolean var2);

   private static native List<cX.e> a(String var0, cX.d var1);

   private static native boolean a(List<cX.e> var0, StringBuilder var1, cX.d var2, boolean var3);

   private static native void a(List<cX.e> var0, String var1, cX.d var2, boolean var3);

   private native void a(List<cX.e> var1, int var2, float var3);

   private native void a(List<cX.c> var1, StringBuilder var2, float var3, float var4, cX.d var5, int var6);

   private native void a(List<cX.c> var1, int var2);

   private native void a(List<String> var1);

   private native void e();

   static native float a(int var0);

   native void a(PoseStack var1, ob var2, float var3, float var4, float var5, Color var6);

   private static native Color a(cX.d var0, Color var1);

   static {
      NativeMethodLookup.lookup(cX.class, 381);
   }

   private record a() {
      private final float a;
      private final float b;

      private a(float var1, float var2) {
         this.compiled$init$68f1dc88$424(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native float a();

      public native float b();

      static {
         NativeMethodLookup.lookup(cX.a.class, 376);
      }
   }

   private record b() {
      private final float a;
      private final int b;
      private final List<cX.c> c;

      private b(float var1, int var2, List<cX.c> var3) {
         this.compiled$init$68f1dc89$425(var1, var2, var3);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native float a();

      public native int b();

      public native List<cX.c> c();

      static {
         NativeMethodLookup.lookup(cX.b.class, 377);
      }
   }

   private record c() {
      private final String a;
      private final float b;
      private final float c;
      private final cX.d d;

      private c(String var1, float var2, float var3, cX.d var4) {
         this.compiled$init$68f1dc8a$426(var1, var2, var3, var4);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String a();

      public native float b();

      public native float c();

      public native cX.d d();

      static {
         NativeMethodLookup.lookup(cX.c.class, 378);
      }
   }

   private static enum d {
      a,
      b,
      c,
      d;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(cX.d.class, 379);
         compiled$clinit$68f1dc8b();
      }
   }

   private record e() {
      private final String a;
      private final cX.d b;
      private final boolean c;

      private e(String var1, cX.d var2, boolean var3) {
         this.compiled$init$68f1dc8c$428(var1, var2, var3);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String a();

      public native cX.d b();

      public native boolean c();

      static {
         NativeMethodLookup.lookup(cX.e.class, 380);
      }
   }
}

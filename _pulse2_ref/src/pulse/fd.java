package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;

public class fd extends df {
   private static final float a = 6.0F;
   private final fd.a b;
   private float c;
   private int d;
   private int e;
   private int f;
   private int g;
   private int[] h;
   private boolean x;

   public fd(fd.a var1) {
      this.compiled$init$5e8b4ef4$670(var1);
   }

   public static native float a();

   public static native float b();

   @Override
   public native void c();

   @Override
   public native void c(float var1, float var2);

   private native float d();

   private native float e();

   private native int a(float var1);

   private native int b(float var1);

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   private native void f();

   private native void a(Color var1);

   private native void b(float var1, float var2);

   private native void a(int var1, int var2, Color var3);

   private native void a(float var1, float var2, Color var3);

   private native void a(nk var1, int var2, int var3, int var4);

   private native void b(nk var1, int var2, int var3, int var4);

   private native void c(nk var1, int var2, int var3, int var4);

   private static native boolean a(int var0);

   private native void g();

   @Override
   public native boolean a_(float var1, float var2, int var3);

   @Override
   public native boolean b_(float var1, float var2, int var3);

   static {
      NativeMethodLookup.lookup(fd.class, 619);
   }

   public interface a {
      nk a();

      fd.b b();

      int c();

      boolean d();

      boolean e();

      void a(int var1);

      void a(int[] var1);
   }

   public static enum b {
      a,
      b,
      c;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(fd.b.class, 618);
         compiled$clinit$68f366b2();
      }
   }
}

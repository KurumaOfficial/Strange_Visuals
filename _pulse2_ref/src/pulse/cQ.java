package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

final class cQ extends df {
   private final h a;
   private final i b;
   private final Consumer<e> c;
   private final List<cQ.b> d;
   private final cV e;
   private final cV f;
   private final cV g;

   cQ(h var1, i var2, cQ.a var3) {
      this.compiled$init$5e8b4e84$409(var1, var2, var3);
   }

   private native void a();

   private native boolean b();

   private native boolean d();

   private native boolean e();

   @Override
   public native void c();

   @Override
   public native void c(float var1, float var2);

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native boolean a_(float var1, float var2, int var3);

   @Override
   protected native void b(PoseStack var1, ob var2, float var3, float var4, float var5);

   static {
      NativeMethodLookup.lookup(cQ.class, 361);
   }

   interface a {
      void a(i var1);

      void b(i var1);

      void c(i var1);

      void a(e var1);
   }

   private final class b extends df {
      private final e b;
      private float c;
      private int d;
      private String e;
      private String f;
      private float g;
      private String h;
      private float x;
      private String y;
      private float z;

      b(e var2) {
         Objects.requireNonNull(cQ.this);
         super();
         this.compiled$init$68f1c242$408(cQ.this, var2);
      }

      @Override
      public native void c();

      private native String a();

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(cQ.b.class, 360);
      }
   }
}

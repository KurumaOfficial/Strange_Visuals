package pulse;

import aethereal.NativeMethodLookup;
import java.util.EnumMap;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;

final class fX {
   private static final float a = 0.05F;
   private static final float b = 2.16F;
   private static final float c = 0.24F;
   private static final float d = 0.04F;
   private static final float e = 0.85F;
   private final EnumMap<HumanoidArm, fX.a> f;

   fX() {
      this.compiled$init$5e8b4ee8$834();
   }

   native void a(Minecraft var1);

   native fX.b a(HumanoidArm var1, float var2);

   private static native ItemStack a(Minecraft var0, HumanoidArm var1);

   static {
      NativeMethodLookup.lookup(fX.class, 776);
   }

   private static final class a {
      private float a;
      private float b;
      private float c;
      private float d;
      private float e;
      private float f;
      private float g;
      private float h;
      private float i;
      private float j;
      private float k;
      private float l;
      private float m;
      private float n;
      private float o;
      private float p;
      private float q;
      private float r;
      private float s;
      private float t;
      private float u;
      private float v;
      private float w;
      private float x;
      private float y;
      private float z;
      private float A;
      private float B;
      private float C;
      private boolean D;
      private int E;
      private boolean F;
      private ItemStack G;
      private boolean H;

      private a() {
         this.compiled$init$68f339a5$832();
      }

      native boolean a(ItemStack var1);

      native void a(Minecraft var1, boolean var2);

      native void a();

      native fX.b a(HumanoidArm var1, float var2);

      private static native float a(float var0);

      private static native float b(float var0);

      private static native float c(float var0);

      private static native float a(float var0, float var1, float var2);

      private static native float d(float var0);

      static {
         NativeMethodLookup.lookup(fX.a.class, 774);
      }
   }

   record b() {
      private final float a;
      private final float b;
      private final float c;
      private final float d;
      private final float e;
      private final float f;
      private final float g;
      private final float h;
      private final float i;
      private final float j;
      private final float k;
      private final float l;
      private final float m;

      b(
         float var1,
         float var2,
         float var3,
         float var4,
         float var5,
         float var6,
         float var7,
         float var8,
         float var9,
         float var10,
         float var11,
         float var12,
         float var13
      ) {
         this.compiled$init$68f339a6$833(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13);
      }

      native boolean a();

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native float b();

      public native float c();

      public native float d();

      public native float e();

      public native float f();

      public native float g();

      public native float h();

      public native float i();

      public native float j();

      public native float k();

      public native float l();

      public native float m();

      public native float n();

      static {
         NativeMethodLookup.lookup(fX.b.class, 775);
      }
   }
}

package pulse;

import aethereal.NativeMethodLookup;
import java.util.EnumMap;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;

final class gf {
   private static final float a = 0.05F;
   private static final float b = 2.16F;
   private static final float c = 0.32F;
   private static final float d = 0.055F;
   private static final float e = 0.82F;
   private final EnumMap<HumanoidArm, gf.a> f;

   gf() {
      this.compiled$init$5e8b4f15$864();
   }

   native void a(Minecraft var1);

   native gf.b a(HumanoidArm var1, float var2);

   private static native ItemStack a(Minecraft var0, HumanoidArm var1);

   static {
      NativeMethodLookup.lookup(gf.class, 804);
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
      private boolean q;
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
      private float D;
      private float E;
      private boolean F;
      private boolean G;
      private int H;
      private float I;
      private ItemStack J;
      private boolean K;

      private a() {
         this.compiled$init$68f3e292$862();
      }

      native boolean a(Minecraft var1, ItemStack var2);

      native void a(Minecraft var1, boolean var2);

      native void a();

      native gf.b a(HumanoidArm var1, float var2);

      private static native float a(float var0);

      private static native float b(float var0);

      private static native float a(float var0, float var1, float var2);

      private static native float c(float var0);

      private static native float d(float var0);

      static {
         NativeMethodLookup.lookup(gf.a.class, 802);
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

      b(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10) {
         this.compiled$init$68f3e293$863(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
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

      static {
         NativeMethodLookup.lookup(gf.b.class, 803);
      }
   }
}

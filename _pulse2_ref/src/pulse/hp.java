package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.EnumMap;
import java.util.HashMap;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class hp {
   private static final hp g;
   public static float a;
   public static float b;
   public static float c;
   public static float d;
   public static float e;
   public static float f;
   private float h;
   private float i;
   private long j;
   private float k;
   private float l;
   private float m;
   private float n;
   private float o;
   private float p;
   private float q;
   private boolean r;
   private boolean s;
   private boolean t;
   private long u;
   private Boolean v;
   private final HashMap<hp.c, hp.b> w;
   private final HashMap<hp.c, Matrix4f> x;
   private final EnumMap<HumanoidArm, ItemStack> y;

   public hp() {
      this.compiled$init$5e8b4f3e$1012();
   }

   public static native hp a();

   public native void a(HumanoidArm var1, ItemStack var2);

   public native void a(LocalPlayer var1, float var2);

   public native void a(PoseStack var1, ht.d var2, Vector3f var3, ht.e var4, HumanoidArm var5, float var6, float var7, boolean var8);

   public native Matrix4f a(Matrix4f var1, ht.d var2, Vector3f var3, ht.e var4, HumanoidArm var5, float var6);

   public native Matrix4f a(Matrix4f var1, ht.d var2, Vector3f var3, ht.e var4, HumanoidArm var5, float var6, String var7);

   public native Matrix4f a(Matrix4f var1, ht.d var2, Vector3f var3, ht.e var4, HumanoidArm var5, float var6, String var7, float var8);

   private native Matrix4f a(
      Matrix4f var1, ht.d var2, Vector3f var3, ht.e var4, HumanoidArm var5, float var6, String var7, float var8, float var9, boolean var10
   );

   private static native boolean a(Matrix4f var0);

   private static native boolean b();

   private static native Boolean c();

   public native Matrix4f a(HumanoidArm var1);

   private static native float a(float var0, float var1);

   private native void d();

   private static native hp.a a(ht.e var0);

   static {
      NativeMethodLookup.lookup(hp.class, 931);
      compiled$clinit$5e8b4f3e();
   }

   private static final class a {
      float a;
      float b;
      float c;
      float d;
      float e;
      float f;
      float g;
      float h;
      boolean i;
      boolean j;
   }

   private static final class b {
      private static final float y = 18.0F;
      private static final float z = 16.0F;
      private static final float A = 18.0F;
      private static final float B = 32.0F;
      private static final float C = 36.0F;
      private static final float D = 42.0F;
      private static final float E = 30.0F;
      private static final float F = 34.0F;
      private static final float G = 220.0F;
      private static final float H = 1.8F;
      private static final float I = 460.0F;
      private static final float J = 120.0F;
      private static final float K = 180.0F;
      private static final float L = 240.0F;
      private static final float M = 4.5F;
      private static final float N = 6.0F;
      private static final float O = 28.0F;
      private static final float P = 18.0F;
      private static final float Q = 0.016666668F;
      private static final float R = 0.08F;
      float a;
      float b;
      float c;
      float d;
      float e;
      float f;
      float g;
      float h;
      float i;
      float j;
      float k;
      float l;
      float m;
      float n;
      float o;
      boolean p;
      boolean q;
      boolean r;
      float s;
      boolean t;
      boolean u;
      long v;
      long w;
      long x;

      private b() {
         this.compiled$init$68f47c7c$1010();
      }

      native void a(float var1, float var2, float var3, float var4, float var5, boolean var6, hp.a var7, HumanoidArm var8);

      native boolean a();

      native void b();

      native void a(
         float var1,
         float var2,
         float var3,
         float var4,
         float var5,
         float var6,
         float var7,
         float var8,
         boolean var9,
         hp.a var10,
         HumanoidArm var11,
         boolean var12
      );

      private static native float a(float var0, float var1);

      static {
         NativeMethodLookup.lookup(hp.b.class, 929);
      }
   }

   private record c() {
      private final HumanoidArm a;
      private final String b;

      private c(HumanoidArm var1, String var2) {
         this.compiled$init$68f47c7d$1011(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native HumanoidArm a();

      public native String b();

      static {
         NativeMethodLookup.lookup(hp.c.class, 930);
      }
   }
}

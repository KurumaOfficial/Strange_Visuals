package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.animal.equine.AbstractHorse;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class hO {
   private static final double a = 4.0E-4;
   private static final float b = 0.05F;
   private static final float c = 0.16F;
   private static final float d = 0.22F;
   private static final String e = "absolute_riding_pose";
   private static final float f = 0.12F;
   private static final String g = "newhorse_riding_idle";
   private static final String h = "newhorse_riding_loop";
   private static final String i = "newhorse_riding_mount";
   private static final float j = 0.14F;
   private static final float k = 0.18F;
   private boolean l;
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
   private boolean w;
   private int x;
   private int y;
   private int z;
   private String A;
   private fQ B;
   private fQ C;
   private fQ D;
   private final fO E;

   public hO() {
      this.compiled$init$5e8b4f1d$1075();
   }

   public native void a(Minecraft var1);

   private native void c();

   private native hO.b a(Minecraft var1, AbstractHorse var2);

   public native boolean a();

   public native void a(Matrix4f var1, float var2, HumanoidArm var3, Vector3f var4);

   private native hO.a a(HumanoidArm var1, float var2);

   private native void d();

   private native float b(HumanoidArm var1, float var2);

   private native float a(HumanoidArm var1);

   private static native boolean a(fQ var0);

   private native hO.a a(String var1, hO.a var2, float var3);

   public native void a(ModelPart var1, float var2);

   public native boolean b();

   public native float a(float var1);

   public native boolean b(float var1);

   private native fO.d a(fQ var1, String var2, float var3);

   private native fO.d b(String var1, float var2);

   private native HumanoidArm e();

   private native boolean f();

   private static native boolean a(fQ var0, HumanoidArm var1);

   public native boolean a(String var1, float var2);

   public native boolean c(float var1);

   private static native float a(fQ var0, float var1);

   private static native float b(fQ var0, float var1);

   private static native float d(float var0);

   private static native float e(float var0);

   private native void a(String var1, String var2, float var3, float var4, fO.d var5, hO.a var6, hO.a var7);

   private static native String a(Vector3f var0);

   private static native hO.a a(fO.d var0);

   private static native Matrix4f a(Matrix4f var0, float var1);

   private static native hO.a a(hO.a var0, hO.a var1, float var2);

   private static native Vector3f a(Vector3f var0, Vector3f var1, float var2);

   private static native float a(float var0, float var1, float var2);

   private native void a(AbstractHorse var1, hO.b var2, HumanoidArm var3);

   static {
      NativeMethodLookup.lookup(hO.class, 990);
   }

   private record a() {
      private final Vector3f a;
      private final Vector3f b;
      private final Vector3f c;

      private a(Vector3f var1, Vector3f var2, Vector3f var3) {
         this.compiled$init$68f4009a$1073(var1, var2, var3);
      }

      private static native hO.a d();

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native Vector3f a();

      public native Vector3f b();

      public native Vector3f c();

      static {
         NativeMethodLookup.lookup(hO.a.class, 988);
      }
   }

   private record b() {
      private final boolean a;
      private final boolean b;
      private final boolean c;
      private final double d;

      private b(boolean var1, boolean var2, boolean var3, double var4) {
         this.compiled$init$68f4009b$1074(var1, var2, var3, var4);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native boolean a();

      public native boolean b();

      public native boolean c();

      public native double d();

      static {
         NativeMethodLookup.lookup(hO.b.class, 989);
      }
   }
}

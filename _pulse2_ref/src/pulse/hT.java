package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.Objects;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.HumanoidArm;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class hT {
   public static final String a = "handanim_moves_idle";
   public static final String b = "handanim_moves_walk";
   public static final String c = "handanim_moves_walk_forward";
   public static final String d = "handanim_moves_walk_backward";
   public static final String e = "handanim_moves_walk_left";
   public static final String f = "handanim_moves_walk_right";
   public static final String g = "handanim_moves_sprint";
   public static final String h = "handanim_moves_sprint_forward";
   public static final String i = "handanim_moves_sprint_left";
   public static final String j = "handanim_moves_sprint_right";
   public static final String k = "handanim_moves_jump";
   public static final String l = "handanim_moves_fall";
   public static final String m = "handanim_moves_land";
   private static final float n = 0.05F;
   private static final double o = 4.0E-4;
   private static final double p = 3.0;
   private static final int q = 2;
   private static final double r = 0.08;
   private static final float s = 0.2F;
   private static final float t = 0.18F;
   private static final float u = 0.18F;
   private static final float v = 0.24F;
   private static final float w = 0.12F;
   private static final float x = 0.05F;
   private static final float y = 0.18F;
   private static final float z = 0.55F;
   private final fO A;
   private final List<hT.a> B;
   private fQ C;
   private fQ D;
   private fQ E;
   private fQ F;
   private fQ G;
   private fQ H;
   private fQ I;
   private fQ J;
   private fQ K;
   private fQ L;
   private fQ M;
   private fQ N;
   private fQ O;
   private boolean P;
   private boolean Q;
   private boolean R;
   private int S;
   private double T;
   private boolean U;
   private float V;
   private float W;
   private float X;
   private float Y;
   private float Z;
   private float aa;
   private float ab;
   private float ac;
   private float ad;
   private float ae;
   private float af;
   private float ag;
   private float ah;
   private float ai;
   private float aj;
   private float ak;
   private float al;
   private float am;
   private float an;
   private float ao;
   private float ap;
   private float aq;
   private String ar;

   public hT() {
      this.compiled$init$5e8b4f22$1087();
   }

   public native void a(Minecraft var1);

   public native boolean a();

   public native void a(Matrix4f var1, float var2, HumanoidArm var3, Vector3f var4);

   public native float a(float var1);

   private native void a(LocalPlayer var1, boolean var2, boolean var3);

   private native void a(LocalPlayer var1, boolean var2);

   private native void b(LocalPlayer var1, boolean var2);

   private static native hT.d a(LocalPlayer var0);

   private native hT.b a(boolean var1, boolean var2, boolean var3);

   private native void a(hT.b var1);

   private native void a(hT.b var1, float var2);

   private native void b();

   private native void c();

   private native float b(float var1);

   private native hT.a d();

   private native hT.b e();

   private static native float a(hT.b var0, hT.b var1);

   private native void b(LocalPlayer var1, boolean var2, boolean var3);

   private native hT.c a(String var1, float var2);

   private native float c(float var1);

   private native float d(float var1);

   private native float e(float var1);

   private native float a(boolean var1, float var2);

   private native hT.c a(boolean var1, String var2, float var3, float var4);

   private native hT.c b(String var1, float var2);

   private native hT.a a(int var1);

   private native hT.c a(hT.a var1, String var2, float var3);

   private native float a(double var1);

   private native boolean b(Minecraft var1);

   private native fQ b(LocalPlayer var1);

   private native fQ c(LocalPlayer var1);

   private native fQ d(LocalPlayer var1);

   private native fQ a(LocalPlayer var1, String var2, String... var3);

   private native fQ a(LocalPlayer var1, fQ var2, String... var3);

   private native void f();

   private native void g();

   private native float a(fQ var1, float var2, fQ var3, float var4);

   private static native boolean c(Minecraft var0);

   private native fQ b(hT.b var1);

   private native fQ h();

   private native fQ i();

   private native hT.c a(fQ var1, String var2, float var3);

   private static native float a(fQ var0, float var1);

   private native hT.c b(fQ var1, String var2, float var3);

   private native void j();

   private static native boolean a(fQ var0);

   private static native float f(float var0);

   private static native float g(float var0);

   private static native hT.c a(fO.d var0);

   private static native hT.c a(hT.c var0, hT.c var1);

   private static native float b(hT.c var0, hT.c var1);

   private static native hT.c a(hT.c var0, hT.c var1, float var2);

   private static native Vector3f a(Vector3f var0, Vector3f var1, float var2);

   private static native float a(float var0, float var1, float var2);

   private static native float a(float var0, float var1);

   private static native float h(float var0);

   static {
      NativeMethodLookup.lookup(hT.class, 1002);
   }

   private static final class a {
      private static final hT.a a;
      private final hT.b b;
      private final hT.b c;
      private final boolean d;
      private final float e;
      private float f;
      private float g;
      private float h;
      private float i;

      private a(hT.b var1, hT.b var2, float var3) {
         this.compiled$init$68f4135f$1082(var1, var2, var3);
      }

      private native void a();

      private native float a(float var1);

      private native float b(float var1);

      private native boolean b();

      private native boolean a(fQ var1);

      static {
         NativeMethodLookup.lookup(hT.a.class, 997);
         compiled$clinit$68f4135f();
      }
   }

   private static enum b {
      a,
      b,
      c,
      d;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(hT.b.class, 998);
         compiled$clinit$68f41360();
      }
   }

   private record c() {
      private final Vector3f a;
      private final Vector3f b;
      private final Vector3f c;

      private c(Vector3f var1, Vector3f var2, Vector3f var3) {
         this.compiled$init$68f41361$1084(var1, var2, var3);
      }

      private static native hT.c d();

      private native boolean e();

      private static native hT.c a(fO.d var0);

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
         NativeMethodLookup.lookup(hT.c.class, 999);
      }
   }

   private record d() {
      private final float a;
      private final float b;
      private final float c;
      private final float d;

      private d(float var1, float var2, float var3, float var4) {
         this.compiled$init$68f41362$1085(var1, var2, var3, var4);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native float a();

      public native float b();

      public native float c();

      public native float d();

      static {
         NativeMethodLookup.lookup(hT.d.class, 1000);
      }
   }

   private final class e {
      private hT.c b;
      private float c;

      private e() {
         Objects.requireNonNull(hT.this);
         super();
      }

      private native void a(fQ var1, float var2, String var3, float var4);

      static {
         NativeMethodLookup.lookup(hT.e.class, 1001);
      }
   }
}

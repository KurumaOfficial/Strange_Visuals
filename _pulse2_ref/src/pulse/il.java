package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class il {
   private static final boolean a = false;
   private static final int b = 20;
   private static final float c = 1.7F;
   private static final float d = 4.5F;
   private static final float e = 1.15F;
   private static final float f = 0.2F;
   private static final float g = 0.25F;
   private static final String h = "start_here_if_off_hand_item";
   private static final String i = "start_if_offhand_item";
   private static final String j = "stop_if_offhand_item";
   private il.b k;
   private gr.g l;
   private fQ m;
   private fQ n;
   private fQ o;
   private fQ p;
   private ItemStack q;
   private Boolean r;
   private String s;
   private String t;
   private String u;
   private il.b v;
   private boolean w;
   private il.b x;
   private float y;
   private boolean z;
   private int A;
   private int B;
   private fQ C;
   private final fO D;
   private boolean E;
   private fQ F;
   private float G;
   private float H;
   private boolean I;
   private final fO J;
   private boolean K;
   private float L;
   private float M;
   private static final float N = 0.12F;
   private static final float O = 0.12F;
   private static final float P = 0.2F;
   private static final float Q = 0.2F;
   private float R;
   private float S;
   private boolean T;
   private fQ U;
   private float V;
   private float W;
   private float X;
   private boolean Y;
   private float Z;
   private float aa;
   private boolean ab;
   private float ac;
   private float ad;

   public il() {
      this.compiled$init$5e8b4f59$1128();
   }

   public native void a(Minecraft var1);

   private native void c(Minecraft var1);

   private native void a(il.b var1, fQ var2, float var3);

   private native void b(il.b var1, fQ var2, float var3);

   private native void a(fQ var1, Minecraft var2, boolean var3);

   private native boolean a(fQ var1);

   private native float a(fQ var1, float var2);

   private native void g();

   private native void h();

   private native void i();

   private native void j();

   private native void a(boolean var1);

   private native void k();

   private native void b(boolean var1);

   private native void l();

   private native void m();

   private native boolean d(Minecraft var1);

   private native boolean a(ItemStack var1);

   private native il.d a(Minecraft var1, ItemStack var2, gr.g var3);

   private native fQ a(String var1, Minecraft var2, String var3);

   private native il.c e(Minecraft var1);

   private native boolean f(Minecraft var1);

   private native il.c a(Minecraft var1, il.c var2);

   private native il.c b(Minecraft var1, il.c var2);

   private native boolean c(Minecraft var1, il.c var2);

   private native boolean d(Minecraft var1, il.c var2);

   private native boolean g(Minecraft var1);

   private native boolean h(Minecraft var1);

   private native boolean i(Minecraft var1);

   private native boolean j(Minecraft var1);

   private native boolean n();

   private native boolean b(fQ var1);

   private native boolean b(fQ var1, float var2);

   private native boolean c(fQ var1);

   private native boolean a(fO var1);

   private native void o();

   private native boolean p();

   private native void q();

   private native void c(boolean var1);

   private native void r();

   public native void a(LocalPlayer var1);

   private native void s();

   private native il.b t();

   private native void a(il.b var1, float var2);

   private native void a(il.b var1, float var2, HumanoidArm var3);

   private native boolean a(fO var1, fQ var2, Minecraft var3);

   private native boolean u();

   public native boolean b(Minecraft var1);

   private native void v();

   private native boolean b(fO var1);

   private native boolean w();

   private native boolean d(fQ var1);

   private native boolean e(fQ var1);

   private native void a(String var1, String var2);

   private native String b(ItemStack var1);

   private native boolean k(Minecraft var1);

   private native Float l(Minecraft var1);

   private native Float a(fQ var1, String var2);

   private native boolean m(Minecraft var1);

   private native void x();

   private native void a(InteractionHand var1, boolean var2);

   private native void y();

   private native void c(fQ var1, float var2);

   private native void n(Minecraft var1);

   private native void z();

   public native void a(Matrix4f var1, float var2, HumanoidArm var3);

   public native void b(Matrix4f var1, float var2, HumanoidArm var3);

   private native il.a a(fQ var1, String var2, float var3);

   private native float a(float var1, fQ var2);

   public native boolean a();

   public native boolean b();

   public native boolean c();

   public native boolean d();

   public native boolean a(String var1, float var2);

   public native boolean a(String var1, float var2, HumanoidArm var3);

   public native float a(float var1, HumanoidArm var2);

   private native boolean A();

   private native float a(float var1);

   private native float a(float var1, float var2);

   private native float b(float var1);

   private native HumanoidArm B();

   private native InteractionHand o(Minecraft var1);

   private native HumanoidArm p(Minecraft var1);

   private native boolean a(Minecraft var1, HumanoidArm var2);

   private native HumanoidArm a(LocalPlayer var1, InteractionHand var2);

   private native HumanoidArm f(fQ var1);

   private native boolean q(Minecraft var1);

   private native boolean a(ItemStack var1, ItemStack var2);

   private native ItemStack c(ItemStack var1);

   private native boolean a(il.d var1);

   private native boolean g(fQ var1);

   public native boolean e();

   public native boolean f();

   private native void a(Minecraft var1, gr.g var2, il.d var3, il.c var4);

   private native void a(gr.g var1, il.d var2);

   private native void a(String var1, fQ var2);

   private native void a(String var1, fQ var2, Float var3);

   private static native String h(fQ var0);

   private static native boolean b(String var0, String var1);

   static {
      NativeMethodLookup.lookup(il.class, 1042);
   }

   private record a() {
      private final Vector3f a;
      private final Vector3f b;
      private final Vector3f c;

      private a(Vector3f var1, Vector3f var2, Vector3f var3) {
         this.compiled$init$68f4e1d6$1124(var1, var2, var3);
      }

      private native il.a a(float var1);

      private native il.a a(il.a var1, float var2);

      private static native il.a a(fO.d var0);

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
         NativeMethodLookup.lookup(il.a.class, 1038);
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
         NativeMethodLookup.lookup(il.b.class, 1039);
         compiled$clinit$68f4e1d7();
      }
   }

   private record c() {
      private final boolean a;
      private final String b;

      private c(boolean var1, String var2) {
         this.compiled$init$68f4e1d8$1126(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native boolean a();

      public native String b();

      static {
         NativeMethodLookup.lookup(il.c.class, 1040);
      }
   }

   private record d() {
      private final fQ a;
      private final fQ b;
      private final fQ c;
      private static final il.d d;

      private d(fQ var1, fQ var2, fQ var3) {
         this.compiled$init$68f4e1d9$1127(var1, var2, var3);
      }

      private native boolean d();

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native fQ a();

      public native fQ b();

      public native fQ c();

      static {
         NativeMethodLookup.lookup(il.d.class, 1041);
         compiled$clinit$68f4e1d9();
      }
   }
}

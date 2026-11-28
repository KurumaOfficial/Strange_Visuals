package pulse;

import aethereal.NativeMethodLookup;
import java.util.Deque;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;
import org.joml.Vector3f;

public class hN {
   private static final long a = 1800000000L;
   private static hN b;
   private static volatile boolean c;
   private static volatile String d;
   private static volatile int e;
   private static volatile boolean f;
   private static volatile int g;
   private static volatile int h;
   private static volatile int i;
   private static final String j = "swap_end";
   private static final String k = "swap_items";
   private static final String l = "swap_item";
   private static final int m = 4;
   private static final int n = 4;
   private static final int o = 2;
   private static final int p = 10;
   private static final int q = 2;
   private static final float r = 2.6F;
   private static final float s = 0.1F;
   private static final float t = 0.05F;
   private static final float u = 5.0E-4F;
   private hN.b v;
   private boolean w;
   private int x;
   private int y;
   private int z;
   private final Deque<Integer> A;
   private ItemStack B;
   private ItemStack C;
   private ItemStack D;
   private ItemStack E;
   private boolean F;
   private boolean G;
   private boolean H;
   private boolean I;
   private boolean J;
   private boolean K;
   private boolean L;
   private boolean M;
   private boolean N;
   private boolean O;
   private boolean P;
   private boolean Q;
   private boolean R;
   private boolean S;
   private boolean T;
   private boolean U;
   private boolean V;
   private boolean W;
   private boolean X;
   private boolean Y;
   private boolean Z;
   private fQ aa;
   private fQ ab;
   private float ac;
   private float ad;
   private fQ ae;
   private fQ af;
   private fQ ag;
   private HumanoidArm ah;
   private boolean ai;
   private boolean aj;
   private boolean ak;

   public native void a(Minecraft var1);

   public hN() {
      this.compiled$init$5e8b4f1c$1072();
   }

   public static native void a();

   public static native void a(Minecraft var0, InteractionHand var1);

   public static native void b(Minecraft var0, InteractionHand var1);

   private native void a(Minecraft var1, LocalPlayer var2, ItemStack var3, ItemStack var4, boolean var5, boolean var6);

   private native void a(LocalPlayer var1, InteractionHand var2);

   private native void b(LocalPlayer var1, InteractionHand var2);

   private native boolean a(LocalPlayer var1, ItemStack var2, ItemStack var3, boolean var4, boolean var5);

   private native void a(Minecraft var1, LocalPlayer var2, ItemStack var3, ItemStack var4, boolean var5);

   private native void b(Minecraft var1, LocalPlayer var2, ItemStack var3, ItemStack var4, boolean var5);

   private native boolean f(LocalPlayer var1);

   private native void g(LocalPlayer var1);

   private native void h(LocalPlayer var1);

   private native void a(LocalPlayer var1, boolean var2);

   private native void i(LocalPlayer var1);

   private native void j(LocalPlayer var1);

   private native void k(LocalPlayer var1);

   private native void l(LocalPlayer var1);

   private native void m(LocalPlayer var1);

   private native void n(LocalPlayer var1);

   private native boolean n();

   private native void o(LocalPlayer var1);

   private native void a(LocalPlayer var1, ItemStack var2, ItemStack var3, boolean var4, boolean var5, boolean var6);

   private native void p(LocalPlayer var1);

   private native void q(LocalPlayer var1);

   private native void r(LocalPlayer var1);

   private native void s(LocalPlayer var1);

   private native void t(LocalPlayer var1);

   private native boolean a(LocalPlayer var1, ItemStack var2, ItemStack var3, boolean var4);

   private native boolean a(Minecraft var1, ItemStack var2, boolean var3, boolean var4);

   private native boolean u(LocalPlayer var1);

   private native boolean a(LocalPlayer var1, boolean var2, boolean var3);

   private native boolean v(LocalPlayer var1);

   private native boolean o();

   private native InteractionHand w(LocalPlayer var1);

   private native boolean p();

   private native void q();

   public static native boolean b();

   public static native boolean c();

   public static native boolean d();

   public static native boolean e();

   public static native boolean a(InteractionHand var0);

   public static native boolean c(Minecraft var0, InteractionHand var1);

   public static native boolean f();

   public static native String g();

   public static native boolean h();

   public static native boolean b(InteractionHand var0);

   public static native boolean i();

   public static native boolean j();

   public static native boolean a(LocalPlayer var0);

   public static native boolean b(LocalPlayer var0);

   public static native ItemStack c(LocalPlayer var0);

   private static native boolean r();

   public static native boolean b(Minecraft var0);

   public static native boolean d(Minecraft var0, InteractionHand var1);

   public static native boolean c(Minecraft var0);

   public static native void d(LocalPlayer var0);

   private native boolean c(LocalPlayer var1, InteractionHand var2);

   private native boolean d(LocalPlayer var1, InteractionHand var2);

   private native boolean x(LocalPlayer var1);

   private native void y(LocalPlayer var1);

   private native hN.c a(HumanoidArm var1);

   private native boolean a(fQ var1);

   private native boolean s();

   private native boolean t();

   private native boolean a(ItemStack var1, ItemStack var2);

   private native boolean b(ItemStack var1, ItemStack var2);

   private native boolean a(ItemStack var1, ItemStack var2, ItemStack var3, ItemStack var4, boolean var5, boolean var6);

   private native boolean c(ItemStack var1, ItemStack var2);

   private native float b(fQ var1);

   private native boolean a(fQ var1, float var2);

   private native void u();

   private native void v();

   private native void w();

   private native boolean x();

   private native boolean y();

   private native boolean z();

   private native boolean c(fQ var1);

   private native boolean A();

   private native void b(LocalPlayer var1, boolean var2);

   private native void d(fQ var1);

   private native boolean B();

   private native void a(String var1, boolean var2);

   private native void a(String var1);

   private static native String e(fQ var0);

   private native boolean C();

   private native boolean f(fQ var1);

   private native boolean g(fQ var1);

   private native boolean h(fQ var1);

   private native boolean a(fQ var1, String var2);

   private native boolean D();

   private native float i(fQ var1);

   private native boolean a(fT var1);

   private native boolean a(Vector3f var1);

   private native boolean b(Vector3f var1);

   private native boolean a(fQ var1, HumanoidArm var2);

   private native boolean a(String var1, HumanoidArm var2);

   private native boolean j(fQ var1);

   private native boolean E();

   private native boolean a(ItemStack var1);

   private native void b(LocalPlayer var1, ItemStack var2, ItemStack var3, boolean var4, boolean var5);

   private native void z(LocalPlayer var1);

   private native boolean F();

   private native boolean A(LocalPlayer var1);

   private native void B(LocalPlayer var1);

   private native void C(LocalPlayer var1);

   public static native boolean a(Minecraft var0, int var1);

   private native boolean b(ItemStack var1);

   public native boolean k();

   public static native boolean l();

   public native boolean m();

   private native boolean a(LocalPlayer var1, ItemStack var2);

   private static native boolean G();

   public native boolean e(LocalPlayer var1);

   private native boolean c(ItemStack var1);

   private native void a(LocalPlayer var1, ItemStack var2, boolean var3);

   private native void b(LocalPlayer var1, ItemStack var2);

   private native boolean H();

   private native boolean D(LocalPlayer var1);

   private native boolean E(LocalPlayer var1);

   private native void F(LocalPlayer var1);

   private native void a(String var1, LocalPlayer var2);

   private native void b(String var1, LocalPlayer var2);

   private native boolean G(LocalPlayer var1);

   private native void c(LocalPlayer var1, ItemStack var2);

   private native boolean H(LocalPlayer var1);

   private native boolean I();

   private native boolean k(fQ var1);

   private native boolean l(fQ var1);

   private native boolean J();

   private native boolean I(LocalPlayer var1);

   private native boolean d(ItemStack var1, ItemStack var2);

   private native boolean K();

   private native void b(LocalPlayer var1, ItemStack var2, ItemStack var3, boolean var4, boolean var5, boolean var6);

   private native void a(LocalPlayer var1, ItemStack var2, ItemStack var3, ItemStack var4, ItemStack var5, boolean var6, boolean var7, boolean var8);

   private native boolean J(LocalPlayer var1);

   private native boolean K(LocalPlayer var1);

   private native void a(int var1);

   private native boolean a(ItemStack var1, ItemStack var2, ItemStack var3, ItemStack var4, boolean var5, boolean var6, boolean var7);

   private native boolean e(ItemStack var1, ItemStack var2);

   private native HumanoidArm L(LocalPlayer var1);

   private native HumanoidArm e(LocalPlayer var1, InteractionHand var2);

   private native InteractionHand a(LocalPlayer var1, HumanoidArm var2);

   private native hN.a L();

   private native hN.a M(LocalPlayer var1);

   private native ItemStack a(InteractionHand var1, ItemStack var2, ItemStack var3, LocalPlayer var4);

   private native hN.a a(ItemStack var1, InteractionHand var2, String var3);

   private native hN.a a(hN.a var1, hN.a var2);

   private native float M();

   private native ItemStack d(ItemStack var1);

   private native String m(fQ var1);

   private native String a(float var1);

   private native void a(String var1, LocalPlayer var2, ItemStack var3);

   private native boolean e(ItemStack var1);

   private native boolean f(LocalPlayer var1, InteractionHand var2);

   private native boolean f(ItemStack var1, ItemStack var2);

   private native boolean a(DataComponentType<?> var1);

   private native boolean a(ItemStack var1, ItemStack var2, boolean var3, boolean var4);

   private native boolean f(ItemStack var1);

   private native boolean a(ItemStack var1, boolean var2);

   private native void g(ItemStack var1, ItemStack var2);

   private native boolean h(ItemStack var1, ItemStack var2);

   private native boolean i(ItemStack var1, ItemStack var2);

   private native boolean g(ItemStack var1);

   private native boolean h(ItemStack var1);

   private native boolean N();

   private native boolean a(gr.g var1, String var2, fQ var3);

   private native int N(LocalPlayer var1);

   static {
      NativeMethodLookup.lookup(hN.class, 987);
      compiled$clinit$5e8b4f1c();
   }

   private record a() {
      private final fQ a;
      private final gr.g b;
      private final InteractionHand c;
      private final boolean d;

      private a(fQ var1, gr.g var2, InteractionHand var3, boolean var4) {
         this.compiled$init$68f3fcd9$1069(var1, var2, var3, var4);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native fQ a();

      public native gr.g b();

      public native InteractionHand c();

      public native boolean d();

      static {
         NativeMethodLookup.lookup(hN.a.class, 984);
      }
   }

   private static enum b {
      a,
      b,
      c;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(hN.b.class, 985);
         compiled$clinit$68f3fcda();
      }
   }

   private record c() {
      private final fQ a;
      private final float b;

      private c(fQ var1, float var2) {
         this.compiled$init$68f3fcdb$1071(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native fQ a();

      public native float b();

      static {
         NativeMethodLookup.lookup(hN.c.class, 986);
      }
   }
}

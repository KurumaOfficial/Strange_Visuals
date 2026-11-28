package pulse;

import aethereal.NativeMethodLookup;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

public final class fZ {
   private static final EnumMap<HumanoidArm, fO> a;
   private static final EnumMap<HumanoidArm, fQ> b;
   private static final EnumMap<HumanoidArm, fQ> c;
   private static final EnumMap<HumanoidArm, Float> d;
   private static final EnumMap<HumanoidArm, String> e;
   private static final EnumMap<HumanoidArm, gr.g> f;
   private static final EnumMap<HumanoidArm, gr.g> g;
   private static final EnumMap<HumanoidArm, gr.g> h;
   private static final EnumMap<HumanoidArm, String> i;
   private static final EnumMap<HumanoidArm, Boolean> j;
   private static final EnumMap<HumanoidArm, Boolean> k;
   private static final EnumMap<HumanoidArm, Integer> l;
   private static final EnumMap<HumanoidArm, Integer> m;
   private static final EnumMap<HumanoidArm, Integer> n;
   private static final EnumMap<HumanoidArm, Boolean> o;
   private static final EnumMap<HumanoidArm, String> p;
   private static final EnumMap<HumanoidArm, fQ> q;
   private static final EnumMap<HumanoidArm, Float> r;
   private static final EnumMap<HumanoidArm, Long> s;
   private static final EnumMap<HumanoidArm, Long> t;
   private static final EnumMap<InteractionHand, fZ.b> u;
   private static final EnumMap<InteractionHand, fZ.c> v;
   private static final float w = 0.0F;
   private static final float x = 0.4F;
   private static final float y = 0.55F;
   private static final float z = 0.6F;
   private static final float A = 1.0F;
   private static final float B = 0.0F;
   private static final float C = 0.18F;
   private static final float D = 1.0F;
   private static final int E = 100;
   private static final float F = 3.0F;
   private static final float G = 3.6F;
   private static final float H = 0.05F;
   private static final int I = 4;
   private static final int J = 6;
   private static final String K = "useDrink";
   private static final String L = "useEat";
   private static final boolean M = false;
   private static final EnumMap<HumanoidArm, Long> N;

   private fZ() {
   }

   public static native void a(InteractionHand var0, String var1, boolean var2);

   public static native void a(InteractionHand var0, String var1, Boolean var2, boolean var3);

   public static native void a(InteractionHand var0, String var1);

   public static native void a();

   public static native void a(Minecraft var0);

   public static native void a(HumanoidArm var0, Map<String, ModelPart> var1, float var2);

   public static native boolean a(HumanoidArm var0);

   public static native boolean b(HumanoidArm var0);

   public static native gr.g c(HumanoidArm var0);

   private static native boolean a(ga var0, ItemStack var1, boolean var2);

   private static native String a(ItemStack var0, ga var1);

   private static native void a(fO var0, HumanoidArm var1);

   private static native void a(Minecraft var0, HumanoidArm var1, fO var2);

   private static native void a(fQ var0, float var1, float var2, Minecraft var3);

   private static native void a(fQ var0, float var1, Minecraft var2);

   private static native void a(String var0, Minecraft var1);

   private static native fZ.a a(Minecraft var0, HumanoidArm var1, ItemStack var2);

   private static native fZ.a b(Minecraft var0, HumanoidArm var1, ItemStack var2);

   private static native boolean a(String var0);

   private static native boolean a(HumanoidArm var0, String var1, fQ var2);

   private static native String a(Minecraft var0, HumanoidArm var1);

   private static native String b(Minecraft var0, HumanoidArm var1);

   private static native boolean c(Minecraft var0, HumanoidArm var1);

   private static native fZ.b d(Minecraft var0, HumanoidArm var1);

   private static native fZ.c e(Minecraft var0, HumanoidArm var1);

   private static native boolean f(Minecraft var0, HumanoidArm var1);

   private static native ItemStack g(Minecraft var0, HumanoidArm var1);

   private static native InteractionHand h(Minecraft var0, HumanoidArm var1);

   private static native fQ a(ga var0, ItemStack var1, String var2, Minecraft var3, HumanoidArm var4);

   private static native fQ a(ga var0, gr.g var1, HumanoidArm var2, String var3);

   private static native fQ a(ga var0, String var1);

   private static native fQ a(ga var0, String var1, HumanoidArm var2);

   private static native boolean a(ga var0, fQ var1, gr.g var2, HumanoidArm var3);

   private static native boolean a(ga var0, fO var1, HumanoidArm var2, String var3, gr.g var4, String var5, float var6);

   private static native gr.g b(ga var0, ItemStack var1, String var2, Minecraft var3, HumanoidArm var4);

   private static native String a(gr.g var0);

   private static native float a(HumanoidArm var0, fO var1, fQ var2, float var3);

   private static native void a(fO var0, HumanoidArm var1, fQ var2, float var3, fQ var4);

   private static native float a(fQ var0, float var1, float var2);

   private static native boolean b(String var0);

   private static native boolean c(String var0);

   private static native boolean b(gr.g var0);

   private static native String a(ItemStack var0, String var1);

   private static native boolean a(ItemStack var0);

   private static native void a(HumanoidArm var0, ItemStack var1, String var2, fQ var3, fQ var4, gr.g var5, boolean var6, String var7);

   private static native void b(InteractionHand var0, String var1, boolean var2);

   private static native int d(String var0);

   private static native String e(String var0);

   private static native boolean a(String var0, String var1);

   private static native int c(gr.g var0);

   private static native boolean a(gr.g var0, Minecraft var1, HumanoidArm var2);

   private static native boolean b(gr.g var0, Minecraft var1, HumanoidArm var2);

   private static native boolean a(Level var0, Player var1);

   private static native boolean a(gr.B var0, Level var1, Player var2, HumanoidArm var3);

   private static native boolean a(gr.A var0, Level var1);

   private static native boolean a(gr.e var0, Level var1, BlockPos var2);

   private static native boolean a(gr.d var0, Level var1, BlockPos var2);

   private static native boolean a(Level var0, BlockPos var1, List<String> var2);

   private static native boolean a(BlockState var0, List<String> var1);

   static {
      NativeMethodLookup.lookup(fZ.class, 783);
      compiled$clinit$5e8b4eea();
   }

   private record a() {
      private final String a;
      private final Boolean b;
      private final boolean c;
      private final boolean d;
      private static final fZ.a e;

      a(String var1, Boolean var2, boolean var3) {
         this(var1, var2, var3, false);
      }

      private a(String var1, Boolean var2, boolean var3, boolean var4) {
         this.compiled$init$68f34127$840(var1, var2, var3, var4);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String a();

      public native Boolean b();

      public native boolean c();

      public native boolean d();

      static {
         NativeMethodLookup.lookup(fZ.a.class, 780);
         compiled$clinit$68f34127();
      }
   }

   private record b() {
      private final String a;
      private final boolean b;

      private b(String var1, boolean var2) {
         this.compiled$init$68f34128$841(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String a();

      public native boolean b();

      static {
         NativeMethodLookup.lookup(fZ.b.class, 781);
      }
   }

   private record c() {
      private final String a;
      private final Boolean b;
      private final boolean c;

      private c(String var1, Boolean var2, boolean var3) {
         this.compiled$init$68f34129$842(var1, var2, var3);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String a();

      public native Boolean b();

      public native boolean c();

      static {
         NativeMethodLookup.lookup(fZ.c.class, 782);
      }
   }
}

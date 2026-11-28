package pulse;

import aethereal.NativeMethodLookup;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.slf4j.Logger;

public final class fN {
   private static final Logger a;
   private static final Set<String> b;
   private static final EnumMap<HumanoidArm, fO> c;
   private static final EnumMap<HumanoidArm, fQ> d;
   private static final EnumMap<HumanoidArm, String> e;
   private static final EnumMap<HumanoidArm, gr.g> f;
   private static final EnumMap<HumanoidArm, Boolean> g;
   private static final EnumMap<HumanoidArm, fQ> h;
   private static final EnumMap<HumanoidArm, Float> i;
   private static final EnumMap<InteractionHand, fN.b> j;
   private static final EnumMap<InteractionHand, fN.c> k;
   private static final float l = 0.0F;
   private static final float m = 0.4F;
   private static final float n = 3.0F;
   private static final float o = 3.6F;
   private static final float p = 0.05F;

   private fN() {
   }

   static native void a();

   public static native void a(InteractionHand var0, String var1);

   public static native void a(InteractionHand var0, String var1, boolean var2);

   public static native void a(InteractionHand var0, String var1, Boolean var2);

   public static native void a(InteractionHand var0, String var1, Boolean var2, boolean var3);

   public static native void b(InteractionHand var0, String var1);

   public static native void b();

   public static native boolean a(String var0);

   public static native void a(Minecraft var0);

   public static native void a(HumanoidArm var0, Map<String, ModelPart> var1, float var2);

   public static native void a(fO var0, fQ var1, gr.g var2, boolean var3);

   private static native fQ a(Minecraft var0, HumanoidArm var1, ItemStack var2, String var3);

   private static native void a(HumanoidArm var0, ItemStack var1, String var2, String var3, String var4, gr.g var5, fL.a var6);

   private static native void a(HumanoidArm var0, ItemStack var1, String var2, fQ var3, gr.g var4, String var5, boolean var6, boolean var7, String var8);

   private static native float a(HumanoidArm var0, fO var1, fQ var2, float var3, float var4);

   private static native void a(fO var0, HumanoidArm var1, fQ var2, float var3, fQ var4);

   private static native float a(fQ var0, float var1, float var2);

   private static native fN.a a(Minecraft var0, HumanoidArm var1, ItemStack var2);

   private static native fN.b a(Minecraft var0, HumanoidArm var1);

   private static native fN.c b(Minecraft var0, HumanoidArm var1);

   private static native boolean b(HumanoidArm var0);

   private static native ItemStack c(Minecraft var0, HumanoidArm var1);

   private static native boolean a(fQ var0, String var1);

   private static native boolean a(fQ var0);

   private static native float a(fQ var0, String var1, float var2);

   private static native String a(ItemStack var0, String var1);

   private static native gr.g a(ItemStack var0, String var1, Minecraft var2, HumanoidArm var3);

   private static native void a(HumanoidArm var0, ItemStack var1, String var2, List<gr.g> var3, gr.g var4, String var5);

   private static native String a(ItemStack var0);

   private static native String a(gr.g var0);

   private static native boolean b(ItemStack var0, String var1);

   private static native String b(String var0);

   public static native boolean a(HumanoidArm var0);

   private static native boolean a(ItemStack var0, boolean var1);

   private static native int b(gr.g var0);

   private static native boolean a(gr.g var0, Minecraft var1, HumanoidArm var2);

   private static native boolean a(Level var0, Player var1);

   private static native boolean a(gr.B var0, Level var1);

   private static native boolean a(gr.A var0, Level var1);

   private static native boolean a(gr.e var0, Level var1, BlockPos var2);

   private static native boolean a(gr.d var0, Level var1, BlockPos var2);

   private static native boolean a(Level var0, BlockPos var1, List<String> var2);

   private static native boolean a(BlockState var0, List<String> var1);

   private static native boolean a(ItemStack var0, List<String> var1);

   static {
      NativeMethodLookup.lookup(fN.class, 739);
      compiled$clinit$5e8b4ede();
   }

   private record a() {
      private final String a;
      private final Boolean b;
      private final boolean c;
      private final boolean d;
      private static final fN.a e;

      a(String var1, Boolean var2, boolean var3) {
         this(var1, var2, var3, false);
      }

      private a(String var1, Boolean var2, boolean var3, boolean var4) {
         this.compiled$init$68f3141b$785(var1, var2, var3, var4);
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
         NativeMethodLookup.lookup(fN.a.class, 736);
         compiled$clinit$68f3141b();
      }
   }

   private record b() {
      private final String a;
      private final boolean b;

      private b(String var1, boolean var2) {
         this.compiled$init$68f3141c$786(var1, var2);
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
         NativeMethodLookup.lookup(fN.b.class, 737);
      }
   }

   private record c() {
      private final String a;
      private final Boolean b;
      private final boolean c;

      private c(String var1, Boolean var2, boolean var3) {
         this.compiled$init$68f3141d$787(var1, var2, var3);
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
         NativeMethodLookup.lookup(fN.c.class, 738);
      }
   }
}

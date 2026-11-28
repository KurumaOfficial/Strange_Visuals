package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.List;
import java.util.Map;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public class jD extends je {
   private static final Color n;
   private static final Color o;
   private static final Color p;
   private static final Color q;
   private static final Color r;
   private static final Color s;
   private static final Color t;
   private static final Color u;
   private static final Color v;
   private static final Color w;
   private static final Color x;
   private static final float y = 98.0F;
   private static final float z = 5.5F;
   private static final float A = 4.0F;
   private static final float B = 12.0F;
   private static final float C = 4.0F;
   private static final float D = 4.0F;
   private static final float E = 10.0F;
   private static final float F = 2.0F;
   private static final float G = 3.5F;
   private static final float H = 6.0F;
   private static final float I = 2.0F;
   private static final float J = 6.0F;
   private static final float K = 4.0F;
   private static final float L = 2.0F;
   private static final float M = 1.0F;
   private static final float N = 5.0F;
   private static final float O = 10.0F;
   private static final int P = 14;
   private static final int Q = 13;
   private static final int R = 9;
   private static final float S = 7.0F;
   private static final float T = 0.2F;
   private static final Color U;
   private static final float V = 0.30392158F;
   private static final double W = 0.08;
   private static final double X = 0.25;
   private static final float Y = 4.0F;
   private static final double Z = 0.2;
   private final Z aa;
   private final Z ab;
   private final Z ac;
   private final Z ad;
   private final Z ae;
   private Boolean af;
   private final Z ag;
   private boolean ah;
   private float ai;
   private LivingEntity aj;
   private final Map<Integer, jD.a> ak;
   private String al;
   private float am;
   private float an;
   private Identifier ao;
   private String ap;
   private Color[] aq;
   private String ar;
   private String as;
   private float at;
   private boolean au;
   private final Z av;
   private final Z aw;
   private boolean ax;
   private static final double ay = 0.24;
   private static final double az = 0.14;
   private static final double aA = 0.36;
   private final Z aB;
   private final Z aC;
   private final Z aD;
   private boolean aE;
   private boolean aF;
   private float aG;
   private ItemStack aH;
   private boolean aI;
   private boolean aJ;
   private static final ItemStackRenderState aK;
   private Component aL;
   private String aM;
   private jD.b aN;

   public jD(float var1, float var2) {
      super(var1, var2);
      this.compiled$init$5e8b4f50$1247(var1, var2);
   }

   private native void C();

   @Override
   public native String b();

   @Override
   public native kA l_();

   @Override
   protected native void e();

   private native float d(float var1);

   private native float e(float var1);

   private native int D();

   private native boolean E();

   private native boolean F();

   private native void G();

   @Override
   public native void a(PoseStack var1, ob var2, float var3, float var4);

   private native void H();

   private native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   private native void a(String var1, float var2);

   private native void a(PoseStack var1, ou var2, float var3, float var4, float var5, Color var6, float var7);

   private native float I();

   private native void a(PoseStack var1, ob var2, ou var3, String var4, float var5, float var6, float var7, float var8, float var9);

   private static native float a(float var0, float var1, float var2);

   private native String f(float var1);

   private native void J();

   private native List<ItemStack> K();

   private native boolean L();

   private native void a(PoseStack var1, ItemStack var2, float var3, float var4, float var5, float var6);

   private native void a(PoseStack var1, ob var2, float var3, float var4, float var5, float var6);

   private native Identifier a(Player var1);

   private native jD.b M();

   private native jD.b a(Component var1, String var2);

   private native void a(jD.b var1, boolean var2);

   private native Component b(Player var1);

   private native boolean a(String var1);

   private native String N();

   private native Color a(Color var1, float var2);

   private native Color a(Color var1, Color var2, float var3);

   static {
      NativeMethodLookup.lookup(jD.class, 1162);
      compiled$clinit$5e8b4f50();
   }

   private static class a {
      ItemStack a;
      final Z b;
      final Z c;

      private a() {
         this.compiled$init$68f4c00d$1245();
      }

      static {
         NativeMethodLookup.lookup(jD.a.class, 1160);
      }
   }

   private record b() {
      private final String a;
      private final Color[] b;

      private b(String var1, Color[] var2) {
         this.compiled$init$68f4c00e$1246(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String a();

      public native Color[] b();

      static {
         NativeMethodLookup.lookup(jD.b.class, 1161);
      }
   }
}

package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.List;
import java.util.Map;
import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class jB extends je {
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
   private static final Color y;
   private static final float z = 5.0F;
   private static final float A = 6.0F;
   private static final float B = 9.0F;
   private static final float C = 4.0F;
   private static final float D = 1.0F;
   private static final float E = 8.0F;
   private static final float F = 8.0F;
   private static final float G = 2.0F;
   private static final float H = 4.0F;
   private static final float I = 2.0F;
   private static final float J = 4.0F;
   private static final int K = 13;
   private static final int L = 13;
   private static final float M = 4.0F;
   private static final int N = 200;
   private static final double O = 0.2;
   private static final long P = 1000L;
   private static final float Q = 8.0F;
   private final Map<Holder<MobEffect>, jB.b> R;
   private final List<jB.d> S;
   private final Z T;
   private final Z U;
   private final Z V;
   private float W;
   private final Map<String, jB.a> X;
   private final Z Y;
   private long Z;
   private int aa;
   private boolean ab;
   private boolean ac;
   private boolean ad;
   private boolean ae;
   private boolean af;
   private final Z ag;
   private Boolean ah;
   private final Z ai;
   private Boolean aj;
   private final Z ak;
   private Boolean al;
   private final Map<Holder<MobEffect>, Map<Integer, String>> am;
   private final Map<String, String> an;
   private char ao;

   public jB(float var1, float var2) {
      super(var1, var2);
      this.compiled$init$5e8b4f4e$1243(var1, var2);
   }

   private native void C();

   private native void D();

   private native boolean a(List<jB.e> var1);

   @Override
   public native float y();

   @Override
   public native String b();

   @Override
   public native kA l_();

   @Override
   protected native void e();

   @Override
   public native void a(PoseStack var1, ob var2, float var3, float var4);

   private native void a(
      PoseStack var1,
      ob var2,
      ou var3,
      ou var4,
      float var5,
      float var6,
      String var7,
      String var8,
      Color var9,
      float var10,
      Identifier var11,
      Item var12,
      int var13,
      float var14,
      float var15
   );

   private native float a(ou var1, ou var2, String var3, String var4, float var5);

   private static native boolean a(Z var0);

   private native boolean E();

   private native boolean F();

   private native boolean G();

   private native float d(float var1);

   private native float e(float var1);

   private native float a(ou var1, String var2, float var3);

   private native String a(ou var1, String var2);

   private native ou a(int var1, float var2);

   private native Color a(Holder<MobEffect> var1);

   private native float a(int var1, int var2);

   private native boolean H();

   private native void a(PoseStack var1, ItemStack var2, float var3, float var4, float var5, float var6);

   private native Color a(Color var1, float var2);

   private native Color a(Color var1, Color var2, float var3);

   private native List<jB.c> I();

   private native List<jB.e> J();

   private native String b(Holder<MobEffect> var1);

   private native String a(String var1);

   private native String b(int var1);

   private native String c(int var1);

   private native Identifier c(Holder<MobEffect> var1);

   private native String d(Holder<MobEffect> var1);

   static {
      NativeMethodLookup.lookup(jB.class, 1158);
      compiled$clinit$5e8b4f4e();
   }

   private static class a {
      final String a;
      String b;
      int c;
      Holder<MobEffect> d;
      Item e;
      boolean f;
      boolean g;
      final Z h;
      final Z i;
      boolean j;
      int k;

      a(String var1, String var2, int var3, Holder<MobEffect> var4, Item var5, boolean var6, boolean var7) {
         this.compiled$init$68f4b88b$1238(var1, var2, var3, var4, var5, var6, var7);
      }

      static {
         NativeMethodLookup.lookup(jB.a.class, 1153);
      }
   }

   private static class b {
      final Holder<MobEffect> a;
      String b;
      String c;
      int d;
      final Z e;
      final Z f;
      boolean g;
      int h;

      b(Holder<MobEffect> var1, String var2, String var3, int var4) {
         this.compiled$init$68f4b88c$1239(var1, var2, var3, var4);
      }

      static {
         NativeMethodLookup.lookup(jB.b.class, 1154);
      }
   }

   private static class c {
      final String a;
      final String b;
      final int c;
      final Holder<MobEffect> d;
      final Item e;
      final boolean f;
      final boolean g;

      c(String var1, String var2, int var3, Holder<MobEffect> var4, Item var5, boolean var6, boolean var7) {
         this.compiled$init$68f4b88d$1240(var1, var2, var3, var4, var5, var6, var7);
      }

      static {
         NativeMethodLookup.lookup(jB.c.class, 1155);
      }
   }

   private static class d {
      final Holder<MobEffect> a;
      final String b;
      final String c;

      d(Holder<MobEffect> var1, String var2, String var3) {
         this.compiled$init$68f4b88e$1241(var1, var2, var3);
      }

      static {
         NativeMethodLookup.lookup(jB.d.class, 1156);
      }
   }

   private static class e {
      final Holder<MobEffect> a;
      final String b;
      final String c;
      final int d;

      e(Holder<MobEffect> var1, String var2, String var3, int var4) {
         this.compiled$init$68f4b88f$1242(var1, var2, var3, var4);
      }

      static {
         NativeMethodLookup.lookup(jB.e.class, 1157);
      }
   }
}

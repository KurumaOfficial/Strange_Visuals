package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.List;
import java.util.Map;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class js extends je {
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
   private static final float y = 5.0F;
   private static final float z = 6.0F;
   private static final float A = 9.0F;
   private static final float B = 4.0F;
   private static final float C = 8.0F;
   private static final double D = 0.2;
   private static final long E = 1000L;
   private static final ItemStackRenderState F;
   private final Map<Item, js.a> G;
   private final List<js.c> H;
   private final Z I;
   private final Z J;
   private final Z K;
   private long L;
   private int M;
   private boolean N;
   private float O;
   private boolean P;
   private boolean Q;
   private final Z R;
   private Boolean S;
   private final Z T;
   private Boolean U;
   private final Z V;
   private Boolean W;
   private boolean X;

   public js(float var1, float var2) {
      super(var1, var2);
      this.compiled$init$5e8b4f7f$1223(var1, var2);
   }

   private native void C();

   private native boolean a(List<js.b> var1);

   private native void D();

   @Override
   public native String b();

   @Override
   public native String a();

   @Override
   public native kA l_();

   @Override
   protected native void e();

   @Override
   public native void a(PoseStack var1, ob var2, float var3, float var4);

   private native void a(
      PoseStack var1, ob var2, ou var3, ou var4, float var5, float var6, String var7, String var8, ItemStack var9, float var10, float var11, float var12
   );

   private native float a(ou var1, ou var2, String var3, String var4, float var5);

   private static native boolean a(Z var0);

   private native boolean E();

   private native boolean F();

   private native boolean G();

   private native float d(float var1);

   private native float e(float var1);

   private native boolean H();

   private native void a(PoseStack var1, ItemStack var2, float var3, float var4, float var5, float var6);

   private native Color a(Color var1, float var2);

   private native List<js.b> I();

   private native String a(ItemStack var1);

   private native String b(int var1);

   static {
      NativeMethodLookup.lookup(js.class, 1137);
      compiled$clinit$5e8b4f7f();
   }

   private static class a {
      final Item a;
      ItemStack b;
      String c;
      String d;
      int e;
      int f;
      final Z g;
      final Z h;
      boolean i;

      a(Item var1, ItemStack var2, String var3, String var4, int var5) {
         this.compiled$init$68f5707c$1220(var1, var2, var3, var4, var5);
      }

      native float a();

      static {
         NativeMethodLookup.lookup(js.a.class, 1134);
      }
   }

   private static class b {
      final Item a;
      final ItemStack b;
      final String c;
      final String d;
      final int e;

      b(Item var1, ItemStack var2, String var3, String var4, int var5) {
         this.compiled$init$68f5707d$1221(var1, var2, var3, var4, var5);
      }

      static {
         NativeMethodLookup.lookup(js.b.class, 1135);
      }
   }

   private static class c {
      final Item a;
      final String b;
      final String c;
      final rV d;

      c(Item var1, String var2, String var3) {
         this.compiled$init$68f5707e$1222(var1, var2, var3);
      }

      static {
         NativeMethodLookup.lookup(js.c.class, 1136);
      }
   }
}

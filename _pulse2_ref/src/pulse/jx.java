package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.List;
import java.util.function.Function;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Options;

public class jx extends je {
   private static final float n = 18.0F;
   private static final float o = 2.0F;
   private static final float p = 10.0F;
   private static final float q = 14.0F;
   private static final float r = 1.5F;
   private static final float s = 4.0F;
   private static final float t = 2.0F;
   private static final int u = 14;
   private static final int v = 13;
   private static final int w = 11;
   private static final double x = 0.07;
   private static final double y = 0.22;
   private static final double z = 0.16;
   private static final float A = 0.05F;
   private static final float B = 0.55F;
   private final jx.a C;
   private final jx.a D;
   private final jx.a E;
   private final jx.a F;
   private final jx.a G;
   private final jx.a H;
   private final jx.a I;
   private final List<jx.a> J;
   private boolean K;

   public jx(float var1, float var2) {
      super(var1, var2);
      this.compiled$init$5e8b4f84$1232(var1, var2);
   }

   @Override
   public native String b();

   @Override
   public native kA l_();

   @Override
   public native float y();

   private native void C();

   private native boolean D();

   private native boolean E();

   private native boolean F();

   @Override
   protected native void e();

   @Override
   public native void a(PoseStack var1, ob var2, float var3, float var4);

   private native void a(PoseStack var1, ob var2, jx.a var3, float var4, float var5, float var6, float var7, float var8);

   private native void a(PoseStack var1, ob var2, jx.a var3, float var4, float var5, float var6, float var7, float var8, float var9);

   private native void b(PoseStack var1, ob var2, jx.a var3, float var4, float var5, float var6, float var7, float var8, float var9);

   private native void a(PoseStack var1, ob var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9);

   private native void a(PoseStack var1, ou var2, String var3, float var4, float var5, float var6, Color var7, float var8);

   private static native Color d(float var0);

   private static native ou a(String var0, int var1, float var2, float var3);

   static {
      NativeMethodLookup.lookup(jx.class, 1147);
   }

   private static final class a {
      final Function<Options, KeyMapping> a;
      final Z b;
      final Z c;
      String d;
      int e;

      a(Function<Options, KeyMapping> var1) {
         this.compiled$init$68f58341$1231(var1);
      }

      native void a(Options var1);

      native void a(int var1);

      private static native String a(KeyMapping var0);

      static {
         NativeMethodLookup.lookup(jx.a.class, 1146);
      }
   }
}

package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import net.minecraft.resources.Identifier;

public class jA extends je {
   private static final float n = 125.0F;
   private static final float o = 11.0F;
   private static final float p = 9.0F;
   private static final float q = 2.0F;
   private static final float r = 7.0F;
   private static final int s = 14;
   private static final double t = 0.2;
   private final List<jA.a> u;
   private final Z v;
   private boolean w;
   private boolean x;
   private List<kO.a> y;
   private boolean z;
   private int A;
   private long B;

   public jA(float var1, float var2) {
      super(var1, var2);
      this.compiled$init$5e8b4f4d$1237(var1, var2);
   }

   @Override
   public native String b();

   @Override
   public native kA l_();

   @Override
   public native float y();

   private native void C();

   private native boolean D();

   private native void a(kO var1);

   private native void a(jA.a var1);

   private native jA.a a(String var1, boolean var2);

   private native List<kO.a> E();

   private native Identifier a(String var1);

   private native boolean b(kO var1);

   private native float d(float var1);

   @Override
   protected native void e();

   @Override
   public native void a(PoseStack var1, ob var2, float var3, float var4);

   static {
      NativeMethodLookup.lookup(jA.class, 1152);
   }

   private static final class a {
      final String a;
      final String b;
      final boolean c;
      final Z d;
      float e;
      boolean f;
      float g;
      boolean h;
      Identifier i;
      boolean j;
      double k;
      double l;

      a(String var1, boolean var2) {
         this.compiled$init$68f4b4ca$1236(var1, var2);
      }

      static {
         NativeMethodLookup.lookup(jA.a.class, 1151);
      }
   }
}

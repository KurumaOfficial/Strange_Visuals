package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.Queue;
import lombok.Generated;
import net.minecraft.client.Minecraft;

public class jG implements jj {
   private static jG a;
   private static final Minecraft b;
   private static final Color c;
   private static final Color d;
   private static final Color e;
   private static final Color f;
   private static final float g = 12.0F;
   private static final float h = 7.0F;
   private static final float i = 19.0F;
   private final jI j;
   private final Queue<jK> k;
   private jK l;
   private jN m;
   private jM n;
   private final Z o;
   private final Z p;
   private final Z q;
   private final Z r;
   private final Z s;
   private float t;
   private float u;
   private float v;
   private float w;
   private final jH x;
   private long y;
   private boolean z;
   private static final long A = 3000L;
   private int B;
   private int C;
   private long D;
   private static final long E = 300L;
   private final Z F;
   private boolean G;
   private float H;

   public jG() {
      this.compiled$init$5e8b4f53$1250();
   }

   @Override
   public native float q();

   @Override
   public native float r();

   public native float h();

   @Override
   public native float s();

   @Override
   public native float t();

   @Override
   public native String a();

   @Override
   public native boolean i_();

   @Override
   public native String b();

   @Override
   public native kA l_();

   @Override
   public native boolean d();

   @Override
   public native void a_(boolean var1);

   public static native jG i();

   public static native void a(String var0, boolean var1);

   public static native void a(String var0, String var1, String var2);

   public static native void a(String var0, String var1);

   public static native void a(jN var0);

   public static native void a(String var0);

   public static native void b(String var0, String var1);

   public static native void j();

   private native jM p();

   public static native void k();

   @Deprecated
   public static native void c(String var0, String var1);

   private native void a(jK var1);

   public native boolean a(double var1, double var3, int var5);

   private native boolean b(double var1, double var3);

   public native void b(double var1, double var3, int var5);

   public native boolean a(double var1, double var3, double var5);

   public native void a(double var1, double var3, double var5, double var7);

   public native void l();

   private native void b(String var1, boolean var2);

   private native boolean u();

   private native void v();

   private native void w();

   private native void x();

   public native void a(PoseStack var1, ob var2);

   private native int C();

   private native float D();

   public native void a(double var1, double var3);

   public native void m();

   private native Color a(Color var1, float var2);

   private native boolean E();

   @Generated
   public native jK n();

   @Generated
   public native jH o();

   static {
      NativeMethodLookup.lookup(jG.class, 1166);
      compiled$clinit$5e8b4f53();
   }
}

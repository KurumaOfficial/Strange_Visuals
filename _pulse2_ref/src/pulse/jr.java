package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.Map;
import java.util.UUID;
import net.minecraft.client.gui.components.LerpingBossEvent;
import org.joml.Matrix3x2fStack;

public class jr extends je implements jp {
   private static final float n = 8.0F;
   private static final Color o;
   private static final String p = "Bossbar";
   private static final int q = 182;
   private static jr r;
   private boolean s;
   private float t;
   private float u;
   private float v;
   private float w;
   private final Z x;
   private long y;
   private int z;
   private int A;

   public jr(float var1, float var2) {
      super(var1, var2);
      this.compiled$init$5e8b4f7e$1219(var1, var2);
   }

   public static native jr C();

   @Override
   public native boolean h();

   @Override
   public native boolean c();

   @Override
   public native void a(boolean var1);

   public native void D();

   public native boolean E();

   private native Map<UUID, LerpingBossEvent> G();

   private native float H();

   private native void I();

   private native float J();

   private native float K();

   @Override
   public native boolean A();

   @Override
   public native String b();

   @Override
   public native String a();

   @Override
   protected native void e();

   private native void d(float var1, float var2);

   @Override
   public native boolean a(double var1, double var3, int var5);

   public native void F();

   @Override
   public native void a(jS var1, float var2, float var3);

   private native void a(boolean var1, float var2, float var3);

   public native void a(Matrix3x2fStack var1);

   @Override
   public native void a(PoseStack var1, ob var2, float var3, float var4);

   private native void a(PoseStack var1);

   static {
      NativeMethodLookup.lookup(jr.class, 1133);
      compiled$clinit$5e8b4f7e();
   }
}

package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.Comparator;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.PlayerScoreEntry;
import org.joml.Matrix3x2fStack;

public class jC extends je implements jp {
   private static final float n = 8.0F;
   private static final Color o;
   private static final String p = "Scoreboard";
   private static final int q = 9;
   private static final Comparator<PlayerScoreEntry> r;
   private static jC s;
   private boolean t;
   private boolean u;
   private long v;
   private Objective w;
   private int x;
   private int y;
   private float z;
   private float A;
   private float B;
   private float C;
   private final Z D;

   public jC(float var1, float var2) {
      super(var1, var2);
      this.compiled$init$5e8b4f4f$1244(var1, var2);
   }

   public static native jC C();

   @Override
   public native boolean h();

   @Override
   public native boolean c();

   @Override
   public native void a(boolean var1);

   public native boolean D();

   private native Objective F();

   private native float G();

   private native void H();

   private native float I();

   private native float J();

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

   public native void E();

   @Override
   public native void a(jS var1, float var2, float var3);

   private native void a(boolean var1, float var2, float var3);

   public native void a(Matrix3x2fStack var1);

   @Override
   public native void a(PoseStack var1, ob var2, float var3, float var4);

   static native Color a(Color var0, int var1);

   private native void a(PoseStack var1);

   static {
      NativeMethodLookup.lookup(jC.class, 1159);
      compiled$clinit$5e8b4f4f();
   }
}

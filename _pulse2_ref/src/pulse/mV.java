package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.awt.Color;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

@kB(
   a = "Target ESP",
   b = "Отображает ESP вокруг цели",
   c = kz.VISUALS,
   d = "Рисует эффект вокруг цели, на которую вы сейчас нацелены, и плавно его показывает и прячет. Форма эффекта выбирается в настройке `Режим`: призраки, круг, квадратик, орбита (по умолчанию), кольца, ленты или сканер; у каждого режима свои настройки, которые видны только для него. Цвет задаётся в `Цвет`. При ударе по цели эффект может краснеть и ускоряться, это настраивается блоком «При ударе». На слабом компьютере у режима «Ленты» свечение выключается автоматически."
)
public class mV extends kA {
   private final qG c;
   private final qJ d;
   private final qH g;
   private final qH h;
   private final qH i;
   private final qH j;
   private final qJ k;
   private final qH l;
   private final qH m;
   private final qH n;
   private final qJ o;
   private final qH p;
   private final qJ q;
   private final qH r;
   private final qH s;
   private final qJ t;
   private final qG u;
   private final qH v;
   private final qH w;
   private final qH x;
   private final qH y;
   private final qH z;
   private final qH A;
   private final qz B;
   private final qz C;
   private final qG D;
   private final qz E;
   private final qH F;
   private final qH G;
   private final qJ H;
   private final qH I;
   private final qH J;
   private final qH K;
   private final qH L;
   private final qH M;
   private final qz N;
   private final qJ O;
   private final qH P;
   private final qJ Q;
   private final qL R;
   private final qJ S;
   private final qz T;
   private final qz U;
   private final qA V;
   private final qz W;
   private final qH X;
   private final qH Y;
   private static final float[] Z;
   private static final float[] aa;
   private static final Vec3[] ab;
   private final Map<LivingEntity, Z> ac;
   private final Identifier ad;
   private final Map<LivingEntity, Integer> ae;
   private final Map<LivingEntity, Long> af;
   private final Map<LivingEntity, Double> ag;
   private final Map<LivingEntity, Double> ah;
   private long ai;
   private final pS aj;
   private final pw ak;
   private LivingEntity al;
   private final double[] am;
   private final double[] an;
   private final double[] ao;
   private int ap;
   private float[] aq;
   private float[] ar;
   private float[] as;
   private float[] at;
   private float[] au;
   private float[] av;
   private int[] aw;
   private final pO ax;
   private final pO.d ay;

   public mV() {
      this.compiled$init$5e8b4fbf$1484();
   }

   @EventHandler
   public native void a(ci var1);

   private native void a(LivingEntity var1, float var2);

   private native boolean a(LivingEntity var1);

   private native void a(ci var1, LivingEntity var2, float var3);

   private native void b(ci var1, LivingEntity var2, float var3);

   private native void a(ci var1, Vec3 var2, int var3, int var4, double var5, double var7, double var9, double var11, float var13, int var14);

   private native void c(ci var1, LivingEntity var2, float var3);

   private native void d(ci var1, LivingEntity var2, float var3);

   private native void a(
      PoseStack var1,
      Vec3 var2,
      Color var3,
      boolean var4,
      float var5,
      float var6,
      float var7,
      double var8,
      double var10,
      double var12,
      double var14,
      double var16,
      double var18,
      double var20,
      double var22,
      double var24,
      float var26,
      int var27
   );

   private native void b(
      PoseStack var1,
      Vec3 var2,
      Color var3,
      boolean var4,
      float var5,
      float var6,
      float var7,
      double var8,
      double var10,
      double var12,
      double var14,
      double var16,
      double var18,
      double var20,
      double var22,
      double var24,
      float var26,
      int var27
   );

   private native void a(
      PoseStack var1,
      Vec3 var2,
      Color var3,
      boolean var4,
      float var5,
      float var6,
      float var7,
      double var8,
      double var10,
      double var12,
      double var14,
      double var16,
      double var18,
      float var20,
      int var21
   );

   private native void a(
      PoseStack var1,
      Color var2,
      boolean var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      int var13
   );

   private native void a(
      PoseStack var1,
      Color var2,
      boolean var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      float var15,
      float var16,
      float var17,
      float var18,
      int var19
   );

   private native void e(ci var1, LivingEntity var2, float var3);

   private native void a(LivingEntity var1, float var2, Vec3 var3, float var4);

   private native void a(VertexConsumer var1, Matrix4f var2, float var3, float var4);

   private native void f(ci var1, LivingEntity var2, float var3);

   private static native float b(int var0);

   private static native float a(float var0);

   private static native int a(float var0, float var1, float var2);

   private static native int a(int var0, float var1);

   private native LivingEntity y();

   private native boolean z();

   public native boolean p();

   public native boolean q();

   public native boolean a(Entity var1);

   public native LivingEntity r();

   public native float b(Entity var1);

   public native float s();

   public native float t();

   public native float u();

   public native float v();

   public native float w();

   public native Color x();

   private native Color b(LivingEntity var1);

   private native Color A();

   private native float B();

   private native float c(LivingEntity var1);

   @Override
   public native void a(jb.a var1);

   @Override
   public native void f();

   static {
      NativeMethodLookup.lookup(mV.class, 1390);
      compiled$clinit$5e8b4fbf();
   }
}

package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.awt.Color;
import java.util.Deque;
import java.util.List;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

@kB(
   a = "Trails",
   b = "Отображает след игрока",
   c = kz.VISUALS,
   d = "Рисует след за игроком. `Режим ходьбы` выбирает только след, только частицы или оба сразу, а `Тип следа` задаёт сплошной, пунктирный, затухающий, ленты или эхо. От первого лица след скрыт, пока не включена `Показывать от первого лица`. Частицы появляются только при движении. Главные настройки: `Цвет следа`, `Длина следа`, `Ширина следа` (у лент и эха длины нет). Команд и денег не касается."
)
public class mX extends kA {
   private final qG c;
   private final qz d;
   private final qJ g;
   private final qG h;
   private final qH i;
   private final qH j;
   private final qH k;
   private final qH l;
   private final qz m;
   private final qz n;
   private final qH o;
   private final qH p;
   private final qH q;
   private final qL r;
   private final qJ s;
   private final qG t;
   private final qG u;
   private final qG v;
   private final qz w;
   private final qA x;
   private final qH y;
   private final qH z;
   private final qH A;
   private final qH B;
   private final qL C;
   private final Deque<mX.a> D;
   private Color E;
   private double F;
   private double G;
   private double H;
   private boolean I;
   private final pS J;
   private final pw K;
   private Player L;
   private float M;
   private double N;
   private final double[] O;
   private final double[] P;
   private final double[] Q;
   private final float[] R;
   private final float[] S;
   private final float[] T;
   private final float[] U;
   private final float[] V;
   private final Matrix4f W;
   private final float[] X;
   private final float[] Y;
   private final float[] Z;
   private final float[] aa;
   private final float[] ab;
   private final float[] ac;
   private final int[] ad;
   private final float[] ae;
   private final float[] af;
   private final float[] ag;
   private final float[] ah;
   private final int[] ai;
   private float aj;
   private float ak;
   private float al;
   private float am;
   private float an;
   private float ao;
   private final pR ap;
   private Vec3 aq;
   private double ar;
   private oK as;

   public mX() {
      this.compiled$init$5e8b4fc1$1491();
   }

   @EventHandler
   public native void a(bW var1);

   @EventHandler
   public native void a(cr var1);

   @EventHandler
   public native void b(cr var1);

   @EventHandler
   public native void a(ci var1);

   private native void a(Vec3 var1, double var2, int var4);

   private native void a(Matrix4f var1, float var2, List<mX.a> var3, Vec3 var4);

   private native void b(Matrix4f var1, float var2, List<mX.a> var3, Vec3 var4);

   private native void c(Matrix4f var1, float var2, List<mX.a> var3, Vec3 var4);

   private native void a(Matrix4f var1, float var2, List<mX.a> var3, Vec3 var4, boolean var5);

   private native void a(Matrix4f var1, List<mX.a> var2, Vec3 var3, boolean var4);

   private native void a(VertexConsumer var1, Matrix4f var2, mX.a var3, mX.a var4, Vec3 var5, float var6, int var7, int var8);

   private native List<mX.a> a(List<mX.a> var1, float var2);

   private native float a(int var1, int var2, boolean var3);

   private native Color b(int var1);

   private native boolean p();

   private native void b(ci var1);

   private native boolean a(float var1, Vec3 var2);

   private native void a(VertexConsumer var1, Matrix4f var2, float var3, float var4);

   private native void a(VertexConsumer var1, Matrix4f var2);

   private static native float c(int var0);

   private static native float a(float var0);

   private static native int a(float var0, float var1, float var2);

   private static native int a(int var0, float var1);

   private native Color q();

   private native Color r();

   private native Identifier s();

   private native void a(VertexConsumer var1, Matrix4f var2, float var3, Vec3 var4, Vec3 var5, Color var6, float var7);

   private native void a(VertexConsumer var1, Matrix4f var2, Vec3 var3, Vec3 var4, Color var5, float var6);

   @Override
   public native void a(jb.a var1);

   @Override
   public native void f();

   static {
      NativeMethodLookup.lookup(mX.class, 1397);
   }

   private static class a {
      final Vec3 a;
      final long b;

      a(Vec3 var1) {
         this(var1, System.currentTimeMillis());
      }

      a(Vec3 var1, long var2) {
         this.compiled$init$68f6683e$1490(var1, var2);
      }

      native boolean a(int var1);

      static {
         NativeMethodLookup.lookup(mX.a.class, 1396);
      }
   }
}

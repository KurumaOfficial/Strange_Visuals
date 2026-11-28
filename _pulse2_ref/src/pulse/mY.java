package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.pipeline.RenderTarget;
import java.util.List;
import java.util.Map;
import java.util.Random;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome.Precipitation;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

@kB(
   a = "Weather",
   b = "Шейдерная погода: ливень с лужами и отражениями, гроза с молниями, снегопад, метель, Хэллоуин и дождливая осень",
   c = kz.VISUALS,
   d = "Шейдерная погода поверх мира: дождь, гроза с молниями, снегопад, метель, Хэллоуин или осень. `Погода` выбирает режим, а `Как на сервере` оставляет серверную погоду, но с собственным видом. `Сила осадков`, `Ветер` и `Лужи` меняют картинку, `Звуки погоды` включают шум режима. Работает только в мирах с небом: в Нижнем мире и Крае не действует. При выборе слабого уровня ПК тяжёлые эффекты выключаются сами."
)
public class mY extends kA {
   private static final String d = "Как на сервере";
   private static final String g = "Дождь";
   private static final String h = "Гроза";
   private static final String i = "Снегопад";
   private static final String j = "Метель";
   private static final String k = "Хэллоуин";
   private static final String l = "Осень";
   private static final String m = "С перерывами";
   private static final String n = "Без перерыва";
   private static final String o = "Без дождя";
   private static final String p = "Полный";
   private static final String q = "Лёгкий";
   private static final String r = "Выкл";
   private static final float[] s;
   private static final float[] t;
   private static final float[] u;
   private static final int v = 4;
   private static final float w = 343.0F;
   private static final double x = 140.0;
   private static final double y = 28.0;
   private final qG z;
   private final qG A;
   private final qH B;
   private final qH C;
   private final qH D;
   private final qz E;
   private final qz F;
   private final qz G;
   private final qz H;
   private final qz I;
   private final qz J;
   private final qH K;
   private final qz L;
   private final qH M;
   private final qz N;
   private final qz O;
   private final qH P;
   private final qz Q;
   private final qH R;
   private final qz S;
   private final qz T;
   private final qz U;
   private final qG V;
   private final qz W;
   private final qa X;
   private final pY Y;
   private final qb Z;
   private final double[] aa;
   private int ab;
   private final Map<Integer, int[]> ac;
   private static final double ad = 1.4;
   private final Map<Long, qb.a> ae;
   private final qc af;
   private final pW ag;
   private final Random ah;
   private final List<mY.a> ai;
   private boolean aj;
   private boolean ak;
   private boolean al;
   private float am;
   private float an;
   private float ao;
   private float ap;
   private float aq;
   private float ar;
   private float as;
   private float at;
   private double au;
   private final double av;
   private long aw;
   private boolean ax;
   private String ay;
   private float az;
   private boolean aA;
   private boolean aB;
   private ClientLevel aC;
   private long aD;
   private double aE;
   public static boolean c;

   public mY() {
      this.compiled$init$5e8b4fc2$1493();
   }

   @Override
   public native void e();

   @Override
   public native void f();

   public native void p();

   @Override
   public native void a(jb.a var1);

   private native boolean x();

   private native boolean y();

   private native boolean z();

   public native boolean a(Level var1);

   public native float q();

   public native float r();

   public native Precipitation s();

   public native void a(float var1, float var2, float var3);

   public native boolean t();

   public native boolean u();

   public native boolean v();

   public native boolean w();

   public native void a(Camera var1, Matrix4f var2, Matrix4f var3, float var4);

   public native void a(float var1);

   @EventHandler
   public native void a(cm var1);

   private native void a(float var1, ClientLevel var2, Camera var3, float var4);

   private native void a(float var1, ClientLevel var2, Vec3 var3, float var4);

   private native void a(ClientLevel var1, Vec3 var2, float var3);

   private native void A();

   private native qb.a a(LivingEntity var1);

   private native float a(double var1);

   private native void b(float var1);

   private native void a(float var1, ClientLevel var2, Camera var3);

   private native void a(ClientLevel var1, Camera var2);

   private native void a(ClientLevel var1, Vec3 var2, mY.a var3);

   private native double a(ClientLevel var1, double var2, double var4, double var6);

   private native void a(ClientLevel var1, Camera var2, Vec3 var3, RenderTarget var4, oF var5, float var6);

   private static native float b(float var0, float var1, float var2);

   private static native double a(double var0, double var2);

   private static native float c(float var0, float var1, float var2);

   static {
      NativeMethodLookup.lookup(mY.class, 1399);
      compiled$clinit$5e8b4fc2();
   }

   private static final class a {
      final double a;
      final double b;
      final double c;
      final double d;
      final boolean e;

      a(double var1, double var3, double var5, double var7, boolean var9) {
         this.compiled$init$68f66bff$1492(var1, var3, var5, var7, var9);
      }

      static {
         NativeMethodLookup.lookup(mY.a.class, 1398);
      }
   }
}

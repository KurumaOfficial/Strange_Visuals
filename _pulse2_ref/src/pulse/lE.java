package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import java.awt.Color;
import java.util.List;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

@kB(
   a = "Predictions",
   b = "Предсказывает траекторию снарядов",
   c = kz.UTILITIES,
   d = "Рисует траекторию полёта предмета из основной руки: стрелы с луком или арбалетом, эндер-перлы, трезубцы и зелья. Показывает линию и точку приземления, при попадании в моба цвет меняется. Лук и трезубец дают траекторию, пока их натягиваете, арбалет - когда заряжен. Тип снарядов включается настройками `Стрелы`, `Эндер-перлы`, `Трезубцы` и `Зелья`. Летящие снаряды оставляют частицы-след (`Партикл-след`). На слабом ПК частиц автоматически меньше. `Камера приземления` (при включённых `Эндер-перлы`) добавляет окно HUD с видом на место, куда упадёт перл: оно показывается, пока перл в руке или летит; двигается в правке HUD (открытый чат), размер и удаление камеры - `Размер камеры` и `Дистанция камеры`. С Sodium окно не работает."
)
public class lE extends kA {
   private final qJ c;
   private final qz d;
   private final qz g;
   private final qz h;
   private final qz i;
   private final qJ j;
   private final qz k;
   private final qH l;
   private final qz m;
   private final qH n;
   private final qJ o;
   private final qH p;
   private final qL q;
   private final qz r;
   private final qA s;
   private final qA t;
   private final qz u;
   private final qH v;
   private final qz w;
   private final qJ x;
   private final qz y;
   private final qH z;
   private final qz A;
   private final qH B;
   private final qz C;
   private final qH D;
   private final qJ E;
   private final qz F;
   private final qG G;
   private final qG H;
   private final qH I;
   private final qH J;
   private final qH K;
   private final qL L;
   private final qz M;
   private final qA N;
   private long O;
   private final List<List<Vec3>> P;
   private final List<Vec3> Q;
   private boolean R;
   private long S;
   private final Z T;
   private final Z U;
   private final List<List<Vec3>> V;
   private final List<Vec3> W;
   private boolean X;
   private boolean Y;
   private long Z;
   private Item aa;

   public lE() {
      this.compiled$init$5e8b4f8f$1396();
   }

   @EventHandler
   public native void a(ci var1);

   private native void u();

   private native boolean a(Entity var1);

   private native int v();

   private native int w();

   private native boolean a(lE.b var1);

   private native void a(ci var1, ItemStack var2);

   private native lE.a a(Vec3 var1, Vec3 var2, lE.b var3);

   private native List<LivingEntity> a(AABB var1);

   private native EntityHitResult a(Vec3 var1, Vec3 var2, List<LivingEntity> var3);

   private native void b(ci var1);

   private native void c(ci var1);

   private native void a(
      VertexConsumer var1,
      Pose var2,
      Vec3 var3,
      Vec3 var4,
      Vec3 var5,
      int var6,
      int var7,
      int var8,
      Color var9,
      Color var10,
      float var11,
      float var12,
      float var13,
      boolean var14
   );

   private native float a(int var1, int var2, float var3, float var4, boolean var5);

   private native void a(PoseStack var1, float var2);

   private native void a(ci var1, Vec3 var2, Vec3 var3);

   private native Color x();

   private native Color y();

   private native Color a(Color var1);

   public native boolean p();

   public native float q();

   public native boolean r();

   public native float s();

   public native Color t();

   private native Vec3 a(Vec3 var1, lE.b var2);

   private native Vec3 z();

   private native Vec3 a(ItemStack var1, float var2);

   private native boolean a(ItemStack var1);

   private native Vec3 a(float var1);

   private native Vec3 a(float var1, float var2);

   @Override
   public native void a(jb.a var1);

   @Override
   public native void f();

   static {
      NativeMethodLookup.lookup(lE.class, 1309);
   }

   private static final class a {
      final List<Vec3> a;
      final boolean b;

      a(List<Vec3> var1, boolean var2) {
         this.compiled$init$68f5ac8c$1394(var1, var2);
      }

      static {
         NativeMethodLookup.lookup(lE.a.class, 1307);
      }
   }

   private static enum b {
      a,
      b,
      c,
      d;

      final double e;
      final double f;

      private b(double var3, double var5) {
         this.compiled$init$68f5ac8d$1395(var1, var2, var3, var5);
      }

      public static native lE.b a(ItemStack var0);

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(lE.b.class, 1308);
         compiled$clinit$68f5ac8d();
      }
   }
}

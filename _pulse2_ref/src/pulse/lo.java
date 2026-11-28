package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.Direction.Axis;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

@kB(
   a = "FT Helper",
   b = "Предпросмотр зоны действия донат-предметов",
   c = kz.UTILITIES,
   d = "Рисует зоны донат-предметов FunTime, когда держишь нужный предмет: трапки, пласта, дезориентации, явной пыли, снежка и бура. Зона становится зелёной, если внутри другой игрок. `Таймер действия` над хотбаром показывает, сколько осталось действовать трапке или пласту. `Подсветка очищения` выделяет молоко и мембрану фантома в инвентаре при негативном эффекте, а `Уведомление о дебаффе` в PvP предупреждает о новом таком эффекте. `Быстрая установка блоков` убирает паузу между блоками при зажатом ПКМ, а `Пополнение блоков` достаёт такой же блок из инвентаря в текущий слот, когда он закончился в руке (на миг останавливает ходьбу); обе настройки по умолчанию выключены и в режиме PvP не работают."
)
public class lo extends kA {
   private final qJ c;
   private final qz d;
   private final qz g;
   private final qz h;
   private final qz i;
   private final qz j;
   private final qz k;
   private final qH l;
   private final qz m;
   private final qJ n;
   private final qG o;
   private final qL p;
   private final qA q;
   private final qJ r;
   private final qz s;
   private final qz t;
   private final qz u;
   private final qH v;
   private final qA w;
   private final qA x;
   private final qJ y;
   private final qz z;
   private final qz A;
   private final ma B;
   private final qJ C;
   private final qz D;
   private final qz E;
   private final qz F;
   private final qJ G;
   private final qz H;
   private long I;
   private final lo.b J;
   private final lo.b K;
   private static final int L = 4;
   private final mi M;
   private static final long N = 1200L;
   private static final double O = 8.0;
   private final List<lo.a> P;
   private Vec3 Q;
   private final List<Vec3> R;
   private static final double S = 2.0;
   private static final Identifier T;
   private static final float U = 22.0F;
   private static final float V = 6.0F;
   private static final float W = 56.0F;
   private static final float X = 3.5F;
   private static final float Y = 14.0F;
   private static final float Z = 4.5F;
   private static final float aa = 3.5F;
   private static final float ab = 0.5F;
   private static final float ac = 5.0F;
   private static final float ad = 1.5F;
   private static final float ae = 3.0F;
   private static final float af = 4.5F;
   private static final float ag = 17.5F;
   private static final long ah = 180L;
   private static final long ai = 250L;
   private static final float aj = 5.0F;
   private static final float ak = 11.0F;
   private static final int al = 170;
   private static final long am = 5000L;
   private final Set<Holder<MobEffect>> an;
   private long ao;

   public lo() {
      this.compiled$init$5e8b4fb9$1371();
   }

   @EventHandler
   public native void a(ci var1);

   private native void a(PoseStack var1);

   private native BlockPos a(BlockPos var1, Axis var2, int var3, int var4);

   private native boolean a(Item var1);

   private native int[] b(ItemStack var1);

   @EventHandler
   public native void a(cr var1);

   @EventHandler
   public native void a(bZ var1);

   @EventHandler
   public native void a(cf var1);

   @EventHandler
   public native void a(cg var1);

   @EventHandler
   public native void a(cs var1);

   @Override
   public native void f();

   private native void a(PoseStack var1, float var2);

   private native Vec3 a(float var1);

   private native Vec3 b(float var1);

   private native Vec3 a(float var1, float var2);

   private static native float c(float var0);

   public native void a(GuiGraphicsExtractor var1);

   @EventHandler
   public native void a(cl var1);

   private native void a(PoseStack var1, ob var2, lo.a var3, long var4, Vec3 var6, double var7);

   private native void a(PoseStack var1, ob var2, float var3, float var4, Color var5, float var6);

   private native void a(PoseStack var1, ob var2, float var3, float var4, float var5, float var6, Color var7, float var8);

   private native float a(lo.a var1, long var2, double var4, double var6);

   private static native Color a(Color var0, float var1);

   private native void b(PoseStack var1);

   private native void c(PoseStack var1);

   private native void b(PoseStack var1, float var2);

   private native void c(PoseStack var1, float var2);

   private native Vec3 d(float var1);

   private native boolean a(AABB var1);

   private native boolean a(Vec3 var1, double var2);

   private native boolean a(List<BlockPos> var1);

   public native boolean p();

   public native boolean q();

   public native int a(ItemStack var1);

   private native boolean t();

   private native Color v();

   private native qe w();

   static {
      NativeMethodLookup.lookup(lo.class, 1283);
      compiled$clinit$5e8b4fb9();
   }

   private static final class a {
      final md a;
      final String b;
      final long c;
      final int d;
      final float e;
      final float f;
      final Vec3 g;
      final Z h;
      Vec3 i;
      long j;

      a(md var1, String var2, int var3, float var4, float var5, Vec3 var6) {
         this.compiled$init$68f64a36$1369(var1, var2, var3, var4, var5, var6);
      }

      native boolean a();

      native long a(long var1);

      native double b();

      native float b(long var1);

      static {
         NativeMethodLookup.lookup(lo.a.class, 1281);
      }
   }

   private final class b {
      private final Item b;
      private boolean c;
      private int d;
      private int e;
      private lo.a f;
      private int g;

      b(Item var2) {
         Objects.requireNonNull(lo.this);
         super();
         this.compiled$init$68f64a37$1370(lo.this, var2);
      }

      native void a(Supplier<lo.a> var1);

      static {
         NativeMethodLookup.lookup(lo.b.class, 1282);
      }
   }
}

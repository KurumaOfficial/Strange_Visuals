package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.regex.Pattern;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction.Axis;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

@kB(
   a = "HW Helper",
   b = "ESP на стан и взрывную трапку",
   c = kz.UTILITIES,
   d = "Подсвечивает зоны при нужном предмете в руке: стан (звезда Нижнего мира), взрывная трапка (осколок призмарина), трапка (хорус), «Бур» и светильник Джейка. В строке действий показывает таймер трапок, а в подсказках предметов - цену в коинах, данные золотого спавнера и итог заявки на бирже; для цен и заявок нужен загруженный курс коинов. Команд в чат не шлёт. Настройки: `Бур хелпер`, `Таймер действия`, `Данные спавнера`, `Инфо по заявкам`."
)
public class lt extends kA {
   private final qJ c;
   private final qz d;
   private final qz g;
   private final qz h;
   private final qz i;
   private final qz j;
   private final qz k;
   private final qJ l;
   private final qz m;
   private final qz n;
   private final qz o;
   private final qJ p;
   private final qz q;
   private final qz r;
   private final qJ s;
   private final qz t;
   private final qz u;
   private boolean v;
   private static final Pattern w;
   private static final Pattern x;
   private static final String y = "mob-farmer-enchant";
   private static final int z = 1714683733;
   private static final int A = 1728000819;
   private static final IdentityHashMap<CustomData, Integer> B;
   private static final int C = 11962111;
   private boolean D;
   private long E;
   private int F;
   private boolean G;
   private long H;
   private int I;
   private static final Pattern J;

   public lt() {
      this.compiled$init$5e8b4fbe$1379();
   }

   public static native String a(long var0);

   public static native boolean a(List<Component> var0);

   public native int a(ItemStack var1);

   private static native int a(CompoundTag var0);

   private static native MutableComponent a(String var0, boolean var1);

   private static native MutableComponent b(String var0);

   private static native String e(String var0);

   private static native String h(String var0);

   private static native String b(int var0);

   @EventHandler
   public native void a(ci var1);

   private native void a(PoseStack var1, float var2);

   private static native boolean c(ItemStack var0);

   private native boolean a(Vec3 var1, double var2);

   private native void a(PoseStack var1);

   private native BlockPos a(BlockPos var1, Axis var2, int var3, int var4);

   private native boolean a(Item var1);

   private native int d(ItemStack var1);

   @EventHandler
   public native void a(cf var1);

   @EventHandler
   public native void a(cr var1);

   private native void b(PoseStack var1, float var2);

   private native void b(PoseStack var1);

   private native void c(PoseStack var1);

   private native Vec3 a(float var1);

   private native boolean a(AABB var1);

   static {
      NativeMethodLookup.lookup(lt.class, 1292);
      compiled$clinit$5e8b4fbe();
   }

   public record a() {
      private final String a;
      private final long b;

      public a(String var1, long var2) {
         this.compiled$init$68f65cfb$1378(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String a();

      public native long b();

      static {
         NativeMethodLookup.lookup(lt.a.class, 1291);
      }
   }
}

package pulse;

import aethereal.NativeMethodLookup;
import java.awt.Color;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

@kB(
   a = "Mace Helper",
   b = "Показывает заряд булавы при ударе и подсвечивает её текстуру",
   c = kz.UTILITIES,
   d = "Показывает заряд булавы в момент удара и окрашивает её текстуру от красного, когда разряжена, до зелёного, при полном заряде, в руке и в хотбаре. Работает, только если булава в основной руке. Настройки: `Сообщение в чат`, выключено по умолчанию, пишет заряд в процентах; `Урон по игроку`, включено по умолчанию, пишет, сколько HP снял удар, и сообщает, если урон снёс тотем. Урон может не посчитаться, если удар не прошёл, например из-за щита."
)
public class lB extends kA {
   private final qz c;
   private final qz d;
   private final qz g;
   private final qz h;
   private static final long i = 1500L;
   private static final float j = 0.01F;
   private LivingEntity k;
   private float l;
   private float m;
   private final sm n;
   private static final ThreadLocal<Integer> o;

   public lB() {
      this.compiled$init$5e8b4f8c$1390();
   }

   public static native void b(int var0);

   public static native int p();

   public native boolean a(ItemStack var1);

   public native boolean q();

   public native float r();

   public native Color a(float var1);

   public native boolean s();

   public native boolean t();

   @Override
   public native void f();

   @EventHandler
   public native void a(bP var1);

   @EventHandler
   public native void a(cr var1);

   @EventHandler
   public native void a(cq var1);

   public native void a(float var1, float var2, boolean var3);

   private static native String b(float var0);

   static {
      NativeMethodLookup.lookup(lB.class, 1303);
      compiled$clinit$5e8b4f8c();
   }
}

package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.awt.font.FontRenderContext;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.resources.Identifier;

@kB(
   a = "Low HP",
   b = "Пульсирующее сердце с остатком здоровья и подсветка краёв экрана на критическом хп",
   c = kz.HUD,
   d = "Когда здоровье (с учётом поглощения) падает ниже порога, на экране появляется пульсирующее сердце с числом здоровья и красная подсветка по краям. Чем ниже здоровье, тем быстрее пульс и ярче цвет. Не работает в творческом режиме, в режиме наблюдателя и когда интерфейс скрыт клавишей F1. Настройки: `Порог, %` - при каком проценте здоровья включается предупреждение; `Позиция` - где выводится сердце; `Сердцебиение` - звук удара, выключен по умолчанию."
)
public class kN extends kA {
   private final qH c;
   private final qJ d;
   private final qG g;
   private final qz h;
   private final qz i;
   private final qH j;
   private final qJ k;
   private final qz l;
   private final qH m;
   private static final Identifier n;
   private static final float o = 14.0F;
   private static final float p = 6.0F;
   private static final Color q;
   private static final Color r;
   private final Z s;
   private double t;
   private long u;
   private float v;
   private int w;
   private static final FontRenderContext x;
   private static final Map<ou, float[]> y;

   public kN() {
      this.compiled$init$5e8b4f79$1337();
   }

   @Override
   public native void e();

   @EventHandler
   private native void a(ck var1);

   private native void a(LocalPlayer var1, boolean var2, float var3);

   private static native float a(double var0);

   private static native double a(double var0, double var2, double var4);

   private native void a(ob var1, PoseStack var2, float var3, float var4, Color var5, float var6, float var7, float var8);

   private native void a(ob var1, PoseStack var2, LocalPlayer var3, float var4, float var5, Color var6, float var7, float var8, float var9);

   private native float[] a(LocalPlayer var1, float var2, float var3, float var4);

   private static native float[] a(ou var0);

   private static native String a(float var0);

   private static native Color a(Color var0, float var1);

   private static native Color a(Color var0, Color var1, float var2);

   static {
      NativeMethodLookup.lookup(kN.class, 1251);
      compiled$clinit$5e8b4f79();
   }
}

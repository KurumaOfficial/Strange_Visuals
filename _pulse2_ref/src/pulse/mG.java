package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.awt.Color;
import java.util.List;
import meteordevelopment.orbit.EventHandler;
import org.joml.Quaternionf;

@kB(
   a = "Hit Bubble",
   b = "Показывает анимированные пузыри при атаке",
   c = kz.VISUALS,
   d = "При каждом ударе по живому существу появляется полупрозрачный пузырь, который расширяется и гаснет. Точка появления находится на расстоянии удара перед вами, в направлении прицела. `Время жизни` - как долго висит пузырь, от 10 до 150, по умолчанию 40. `Текстура` - «Пузырь 1» или «Пузырь 2». `Цвет` задаёт оттенок и прозрачность пузыря."
)
public class mG extends kA {
   private final qH c;
   private final qG d;
   private final qJ g;
   private final qL h;
   private final List<mG.a> i;
   private final Quaternionf j;

   public mG() {
      this.compiled$init$5e8b4fb0$1463();
   }

   @EventHandler
   public native void a(bP var1);

   @EventHandler
   public native void a(ci var1);

   private native void a(PoseStack var1, VertexConsumer var2, float var3, float var4, float var5, float var6, float var7, float var8);

   private native Color q();

   static {
      NativeMethodLookup.lookup(mG.class, 1371);
   }

   public static class a {
      public final float a;
      public final float b;
      public final float c;
      public final float d;
      public final float e;
      public final long f;

      public a(float var1, float var2, float var3, float var4, float var5, long var6) {
         this.compiled$init$68f6286d$1462(var1, var2, var3, var4, var5, var6);
      }

      static {
         NativeMethodLookup.lookup(mG.a.class, 1370);
      }
   }
}

package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.world.entity.item.ItemEntity;

@kB(
   a = "Item Physic",
   b = "Реалистичная физика выпавших предметов",
   c = kz.VISUALS,
   d = "Выпавшие предметы падают и ложатся на землю, а не висят в воздухе. `Режим` - «3D»: предметы кувыркаются в полёте и ложатся плашмя, блоки встают на грань; «2D»: плоские спрайты всегда повёрнуты к камере, в воздухе крутятся, на земле стоят ровно. В воде и лаве предмет медленно вращается. Настроек, кроме режима, нет. Меняется только внешний вид предметов."
)
public class mK extends kA {
   private static final String c = "3D";
   private static final String d = "2D";
   private static final float g = 12.0F;
   private static final float h = 45.0F;
   private static final float i = 40.0F;
   private static final float j = 3.0F;
   private static final float k = 0.25F;
   private static final float l = 0.3F;
   private static final float m = 0.3F;
   private final qG n;

   public mK() {
      this.compiled$init$5e8b4fb4$1468();
   }

   public native boolean p();

   public native float c(boolean var1);

   public native void a(ItemEntity var1, mK.a var2);

   static {
      NativeMethodLookup.lookup(mK.class, 1376);
   }

   public static final class a {
      private float a;
      private float b;
      private float c;
      private float d;
      private float e;
      private float f;
      private final float g;

      public a(ItemEntity var1) {
         this.compiled$init$68f63771$1467(var1);
      }

      public native float a(float var1);

      public native float b(float var1);

      public native void c(float var1);

      static {
         NativeMethodLookup.lookup(mK.a.class, 1375);
      }
   }
}

package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.VertexConsumer;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvent;
import org.joml.Matrix4f;

@kB(
   a = "Fall Damage",
   b = "Показывает высоту падения и будет ли урон смертельным",
   c = kz.HUD,
   d = "Показывает на HUD карточку с высотой падения и тем, будет ли урон смертельным, а в мире рисует кружок в точке приземления. Никаких условий по серверу или рангу в коде нет. Настройки: `Безопасное падение` - показывать падение без урона (в воду, на слизь, на сено); `Точка приземления` - кружок на земле; `Превью в сердцах` - мигающие полупрозрачные сердца, которые снимет падение; `Масштаб` - размер карточки. Учитывает удары булавой и взрывы, которые меняют падение."
)
public class kH extends kA {
   private static final float d = 0.45F;
   private static final float g = 0.02F;
   private static final float h = 0.22F;
   private static final float i = 2.0F;
   public final qz c;
   private final qz j;
   private final qz k;
   private final qz l;
   private final qH m;
   private rL.b n;
   private final se o;
   private static final double p = 0.01;
   private static final int q = 20;
   private static final int r = 5;
   private int s;
   private double t;
   private float u;
   private boolean v;
   private int w;

   public kH() {
      this.compiled$init$5e8b4f73$1331();
   }

   public native rL.b p();

   public native kH.a q();

   @Override
   public native void f();

   @EventHandler
   public native void a(cr var1);

   @EventHandler
   public native void a(bP var1);

   @EventHandler
   public native void a(cf var1);

   private static native boolean a(Holder<SoundEvent> var0);

   private native void c(boolean var1);

   @EventHandler
   public native void a(cs var1);

   private native rL.b a(rL.b var1);

   @EventHandler
   public native void a(ci var1);

   private static native void a(VertexConsumer var0, Matrix4f var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8);

   static {
      NativeMethodLookup.lookup(kH.class, 1245);
   }

   public record a() {
      private final int a;
      private final int b;

      public a(int var1, int var2) {
         this.compiled$init$68f54370$1330(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native int a();

      public native int b();

      static {
         NativeMethodLookup.lookup(kH.a.class, 1244);
      }
   }
}

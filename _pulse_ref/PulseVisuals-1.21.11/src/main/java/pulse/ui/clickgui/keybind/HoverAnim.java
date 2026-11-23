package pulse.ui.clickgui.keybind;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import pulse.utils.animation.Animation;
import pulse.utils.animation.util.Easings;

@Environment(EnvType.CLIENT)
public class HoverAnim {
   private final Animation a = new Animation();
   private final double b;

   public HoverAnim() {
      this(0.15000009016662266);
   }

   public HoverAnim(double var1) {
      this.b = var1;
      this.a.d(0.0);
   }

   public float a(boolean var1) {
      this.a.a();
      float var2 = var1 ? 1.0F : 0.0F;
      if (Math.abs(this.a.j() - var2) > 0.0010000000150104443 && this.a.d()) {
         this.a.a(var2, this.b, Easings.h);
      }

      return (float)this.a.j();
   }

   public float a() {
      return (float)this.a.j();
   }
}

package pulse.ui.clickgui.keybind;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import pulse.utils.animation.Animation;
import pulse.utils.animation.util.Easings;

@Environment(EnvType.CLIENT)
public class KbGuiOverlay {
   private static final KbGuiOverlay a = new KbGuiOverlay();
   private static final double b = 0.20000000233067977;
   private final Animation c = new Animation();
   private boolean d;
   private KeybindManagerScreen e;

   public static KbGuiOverlay a() {
      return a;
   }

   public void b() {
      this.d = false;
      this.e = null;
      this.c.d(0.0);
      this.c.a(1.0, 0.20000000233067977, Easings.n);
   }

   public void a(KeybindManagerScreen var1) {
      this.d = true;
      this.e = var1;
      this.c.d(this.c.j());
      this.c.a(0.0, 0.20000000233067977, Easings.n);
   }

   public float c() {
      this.c.a();
      return (float)this.c.j();
   }

   public boolean d() {
      return this.d;
   }

   public KeybindManagerScreen e() {
      return this.e;
   }

   public void f() {
      this.d = false;
      this.e = null;
   }
}

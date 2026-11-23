package pulse.utils.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class OverlayFramebuffer {
   private boolean a = false;

   public void a(float var1, float var2, float var3, float var4) {
      this.a = true;
   }

   public void a(float var1) {
      this.a = false;
   }

   public boolean a() {
      return this.a;
   }
}

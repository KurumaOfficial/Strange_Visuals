package pulse.utils.math;

import lombok.Generated;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class Vec2i {
   int a;
   int b;

   public Vec2i(int x, int y) {
      this.a = x;
      this.b = y;
   }

   @Generated
   public int a() {
      return this.a;
   }

   @Generated
   public int b() {
      return this.b;
   }
}

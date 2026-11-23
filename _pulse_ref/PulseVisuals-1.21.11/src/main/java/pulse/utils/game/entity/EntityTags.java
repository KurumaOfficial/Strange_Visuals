package pulse.utils.game.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public enum EntityTags {
   a,
   b,
   c,
   d,
   e,
   f;

   private static EntityTags[] a() {
      return new EntityTags[]{a, b, c, d, e, f};
   }
}

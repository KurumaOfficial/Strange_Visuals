package pulse.utils.animation;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public enum AnimationType {
   a,
   b;

   private static AnimationType[] a() {
      return new AnimationType[]{a, b};
   }
}

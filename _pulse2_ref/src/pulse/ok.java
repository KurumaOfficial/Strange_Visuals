package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.platform.NativeImage;
import java.util.function.Supplier;
import net.minecraft.client.renderer.texture.DynamicTexture;

public class ok extends DynamicTexture {
   public ok(Supplier<String> var1, NativeImage var2) {
      super(var1, var2);
      this.compiled$init$5e8b5012$1576(var1, var2);
   }

   static {
      NativeMethodLookup.lookup(ok.class, 1476);
   }
}

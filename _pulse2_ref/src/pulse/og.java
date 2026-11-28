package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.renderpearl.api.textures.GpuTexture;
import java.util.Map;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.ReloadableTexture;

public final class og {
   private static final Map<GpuTexture, Boolean> a;

   private og() {
   }

   public static native void a(AbstractTexture var0);

   public static native void a(int var0);

   public static native void b(AbstractTexture var0);

   private static native void a(int var0, int var1);

   private static native boolean a(ReloadableTexture var0);

   static {
      NativeMethodLookup.lookup(og.class, 1470);
      compiled$clinit$5e8b500e();
   }
}

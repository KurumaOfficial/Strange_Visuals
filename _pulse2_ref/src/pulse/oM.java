package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import java.util.function.Consumer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.SubmitNodeStorage;
import org.jspecify.annotations.Nullable;

public final class oM {
   @Nullable
   private static SubmitNodeStorage a;

   private oM() {
   }

   public static native boolean a();

   public static native boolean a(GpuTextureView var0, @Nullable GpuTextureView var1, Consumer<SubmitNodeCollector> var2);

   private static native void a(SubmitNodeStorage var0);

   static {
      NativeMethodLookup.lookup(oM.class, 1511);
   }
}

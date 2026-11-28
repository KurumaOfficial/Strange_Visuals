package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

public final class pC {
   public static final RenderPipeline a;
   private static final Matrix4f b;
   private static final Matrix4f c;
   private static Vec3 d;
   private static long e;
   private static final oS f;
   private static final oN g;

   private pC() {
   }

   public static native void a();

   public static native void a(float var0);

   static {
      NativeMethodLookup.lookup(pC.class, 1570);
      compiled$clinit$5e8b5009();
   }
}

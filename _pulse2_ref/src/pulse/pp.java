package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.SubmitNodeStorage;

public final class pp {
   private static final String b = "pulse";
   public static final RenderPipeline a;
   private static final oS c;
   private static final oN d;
   private static final SubmitNodeStorage e;
   private static boolean f;
   private static boolean g;

   private pp() {
   }

   public static native void a();

   public static native boolean b();

   public static native GpuTextureView c();

   public static native void d();

   public static native SubmitNodeCollector e();

   public static native void f();

   public static native void g();

   private static native void h();

   static {
      NativeMethodLookup.lookup(pp.class, 1544);
      compiled$clinit$5e8b5036();
   }
}

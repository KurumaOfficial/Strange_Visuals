package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.renderpearl.api.commands.CommandEncoder;
import com.mojang.renderpearl.api.device.GpuDevice;
import com.mojang.renderpearl.api.textures.GpuSampler;
import java.util.Set;
import org.slf4j.Logger;

public final class oH {
   public static final boolean a;
   private static final Logger b;
   private static final Set<String> c;
   private static GpuDevice d;
   private static boolean e;

   private oH() {
   }

   public static native boolean a();

   public static native boolean b();

   public static native boolean c();

   public static native boolean d();

   public static native boolean a(String var0);

   public static native CommandEncoder e();

   public static native RenderTarget f();

   public static native int g();

   public static native int h();

   public static native GpuSampler i();

   public static native GpuSampler j();

   static {
      NativeMethodLookup.lookup(oH.class, 1503);
      compiled$clinit$5e8b4fef();
   }
}

package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.textures.GpuSampler;
import com.mojang.renderpearl.api.textures.GpuTexture;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import com.mojang.renderpearl.backend.opengl.GlCommandEncoder;
import com.mojang.renderpearl.backend.opengl.GlDevice;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.Nullable;

public final class oT {
   private oT() {
   }

   private static native void d();

   public static native GlDevice a();

   public static native GlCommandEncoder b();

   public static native int a(GpuTexture var0);

   public static native int a(GpuTextureView var0);

   public static native int a(AbstractTexture var0);

   public static native int a(Identifier var0);

   public static native int a(@Nullable GpuTextureView var0, @Nullable GpuTextureView var1);

   public static native int a(RenderTarget var0);

   public static native int c();

   public static native int a(GpuBuffer var0);

   public static native int a(GpuSampler var0);

   static {
      NativeMethodLookup.lookup(oT.class, 1519);
   }
}

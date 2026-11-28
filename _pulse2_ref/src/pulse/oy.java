package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.pipeline.RenderTarget;
import net.minecraft.client.renderer.chunk.ChunkSectionsToRender;
import org.jspecify.annotations.Nullable;

public final class oy {
   private oC a;
   private RenderTarget b;
   private oF c;
   private boolean d;
   private float e;
   @Nullable
   private ChunkSectionsToRender f;

   oy() {
   }

   native oy a(oC var1, RenderTarget var2, oF var3, boolean var4, float var5, @Nullable ChunkSectionsToRender var6);

   public native oC a();

   public native RenderTarget b();

   public native oF c();

   public native boolean d();

   public native float e();

   @Nullable
   public native ChunkSectionsToRender f();

   static {
      NativeMethodLookup.lookup(oy.class, 1492);
   }
}

package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.vertex.VertexFormat;
import java.awt.Color;
import org.joml.Matrix4f;

public final class pu {
   private static final VertexFormat a;
   private static final RenderPipeline b;
   private static final RenderPipeline c;
   private static final int d = 96;
   private final pn e;
   private final pV f;
   private final Matrix4f g;
   private final Matrix4f h;
   private final float[] i;
   private final float[] j;
   private final oS k;
   private float l;
   private float m;
   private float n;
   private int o;

   public pu() {
      this.compiled$init$5e8b503b$1652();
   }

   private static native RenderPipeline a(boolean var0);

   public native boolean a(Matrix4f var1, float var2, float var3, float var4, float var5, float var6, float var7);

   public native void a(float var1, float var2, float var3, float var4, float var5, float var6, float var7, Color var8);

   public native void a();

   private native void a(int var1, pn var2, boolean var3);

   static {
      NativeMethodLookup.lookup(pu.class, 1549);
      compiled$clinit$5e8b503b();
   }
}

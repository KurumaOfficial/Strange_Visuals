package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.vertex.VertexFormat;
import java.nio.ByteBuffer;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class pG {
   public static final float a = 0.42F;
   public static final float b = 0.6F;
   public static final float c = 0.78F;
   public static final float d = 1.05F;
   public static final float e = 2.13F;
   public static final float f = 2.25F;
   public static final float g = 3.35F;
   public static final float h = 3.8F;
   public static final float i = 4.2F;
   public static final float j = 4.26F;
   public static final float k = 6.0F;
   public static final float l = 6.8F;
   private static final Identifier m;
   private static final Identifier n;
   private static final Identifier o;
   private static final int p = 3;
   private static final BlockState q;
   private static final VertexFormat r;
   private static final pV s;
   private static final pV t;
   private static final RenderPipeline u;
   private static final RenderPipeline v;
   private static final int w = 256;
   private static final ByteBuffer x;
   private static final oS y;
   private final ClientLevel z;
   private final double A;
   private final double B;
   private final double C;
   private final long D;
   private final float E;
   private final pH F;
   private final pH.b G;
   private final pA.c H;
   private final int I;
   private final Vector3f J;
   private final Matrix4f K;
   private final Matrix4f L;
   private float M;
   private boolean N;

   private static native RenderPipeline a(String var0, VertexFormat var1, boolean var2, BlendFunction var3, boolean var4, boolean var5);

   public static native void a();

   public pG(ClientLevel var1, double var2, double var4, double var6, Vec3 var8, float var9, float var10, float var11) {
      this.compiled$init$5e8b500d$1682(var1, var2, var4, var6, var8, var9, var10, var11);
   }

   public native float b();

   public native void c();

   public native qn.a d();

   public native void a(Vec3 var1);

   private static native boolean a(float var0, float var1, float var2);

   private native void a(Vector3f var1, int var2, double var3);

   private native void f();

   private native void g();

   private native void h();

   private native void i();

   private native void j();

   private native void a(Vector3f var1, int var2, float var3, int var4);

   private native void k();

   private native void l();

   private native void m();

   public native void e();

   private native GpuBufferSlice a(Matrix4f var1, Vec3 var2, float var3, int var4, float var5);

   private native float n();

   static {
      NativeMethodLookup.lookup(pG.class, 1578);
      compiled$clinit$5e8b500d();
   }
}

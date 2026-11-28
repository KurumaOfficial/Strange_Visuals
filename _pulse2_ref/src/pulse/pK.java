package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import com.mojang.renderpearl.api.vertex.VertexFormat;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class pK {
   public static final float a = 1.9F;
   public static final float b = 4.2F;
   public static final float c = 10.9F;
   private static final int d = 7;
   private static final int e = 3;
   private static final float f = 2.8F;
   private static final float g = 0.2F;
   private static final float h = 1.2F;
   private static final Identifier i;
   private static final Identifier j;
   private static final Identifier k;
   private static final Identifier l;
   private static final int m = -10096;
   private static final int n = -34276;
   private static final int o = -5230582;
   private static final int p = -12970490;
   private static final VertexFormat q;
   private static final RenderPipeline r;
   private static final RenderPipeline s;
   private static final RenderPipeline t;
   private static final RenderPipeline u;
   private static final RenderPipeline v;
   private static final Matrix4f w;
   private static GpuBuffer x;
   private static GpuBuffer y;
   private static pU z;
   private static pU A;
   private static pU B;
   private static final int C = 2;
   private final ClientLevel D;
   private final double E;
   private final double F;
   private final double G;
   private final Vector3f H;
   private float[] I;
   private float J;
   private final float K;
   private final long L;
   private final boolean M;
   private final Map<Long, Float> N;
   private final MutableBlockPos O;
   private final pI P;
   private final pA.c Q;
   private final pJ R;
   private final List<pA.a> S;
   private final int T;
   private final float[] U;
   private final Vector3f V;
   private final Matrix4f W;
   private oN X;
   private oN Y;
   private int Z;
   private boolean aa;
   private boolean ab;

   public pK(ClientLevel var1, double var2, double var4, double var6, Vec3 var8, float var9, boolean var10, boolean var11) {
      this.compiled$init$5e8b5011$1694(var1, var2, var4, var6, var8, var9, var10, var11);
   }

   private static native RenderPipeline a(String var0, VertexFormat var1, boolean var2, BlendFunction var3, boolean var4);

   private static native RenderPipeline a(String var0, String var1, BlendFunction var2, String... var3);

   public static native void a();

   private static native void g();

   public native float b();

   public native void c();

   private native void a(double var1, double var3, double var5, Vec3 var7, float var8);

   private native float[] a(double var1, double var3, double var5, float var7, float var8);

   private native float a(int var1, int var2, float var3);

   private native boolean a(int var1, int var2, float var3, int var4);

   private native float a(float var1);

   private static native float a(float var0, float var1);

   public native qn.b d();

   public native qn.a a(boolean var1, float var2);

   public native void a(Vec3 var1);

   private native void a(float var1, Vec3 var2);

   private native void b(Vec3 var1);

   private static native Vec3 a(ThreadLocalRandom var0, double var1);

   private native void a(float var1, ThreadLocalRandom var2);

   private native void a(int var1, float var2, float var3, ThreadLocalRandom var4);

   private native void b(float var1, ThreadLocalRandom var2);

   private native void c(float var1, ThreadLocalRandom var2);

   public native void e();

   public native void f();

   private static native pI.d a(pU var0);

   private native GpuTextureView a(RenderTarget var1);

   private native float b(float var1, float var2);

   private native float a(int var1, int var2);

   private native float h();

   static {
      NativeMethodLookup.lookup(pK.class, 1590);
      compiled$clinit$5e8b5011();
   }
}

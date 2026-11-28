package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.textures.GpuSampler;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import java.util.List;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.GlobalSettingsUniform;
import net.minecraft.client.renderer.Projection;
import net.minecraft.client.renderer.ProjectionMatrixBuffer;
import net.minecraft.client.renderer.ViewArea;
import net.minecraft.client.renderer.chunk.ChunkSectionLayerGroup;
import net.minecraft.client.renderer.chunk.ChunkSectionsToRender;
import net.minecraft.client.renderer.chunk.SectionRenderDispatcher;
import net.minecraft.client.renderer.chunk.SectionRenderDispatcher.RenderSection;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.jspecify.annotations.Nullable;

public final class pE {
   private static final Minecraft c;
   public static final int a = 640;
   public static final int b = 360;
   private static final float d = 70.0F;
   private static final float e = 96.0F;
   private static final double f = 56.0;
   private static final double g = 40.0;
   private static final int h = 4;
   private static final long i = 16666666L;
   private static final int j = 300;
   private static final double k = 0.99;
   private static final double l = 0.03;
   private static final double m;
   private static final double n;
   private static final double o = 10.0;
   private static final int p = 14;
   private static final double q = 0.75;
   private static final boolean r;
   private static final pE.b s;
   private static final List<RenderSection> t;
   private static final List<Vec3> u;
   private static final Matrix4f v;
   private static final Projection w;
   private static final Matrix4f x;
   private static final Matrix4f y;
   private static final Matrix4f z;
   private static final oN A;
   private static final oS B;
   private static final pV C;
   private static final pE.c D;
   @Nullable
   private static ProjectionMatrixBuffer E;
   @Nullable
   private static GlobalSettingsUniform F;
   private static final CameraRenderState G;
   private static final List<EntityRenderState> H;
   private static boolean I;
   private static boolean J;
   private static boolean K;
   private static boolean L;
   private static boolean M;
   private static boolean N;
   private static boolean O;
   private static boolean P;
   private static int Q;
   private static int R;
   private static int S;
   private static float T;
   private static float U;
   private static Vec3 V;
   private static Vec3 W;
   private static Vec3 X;
   private static long Y;
   private static long Z;

   private pE() {
   }

   public static native boolean a();

   public static native boolean b();

   public static native boolean c();

   public static native boolean d();

   public static native boolean e();

   public static native float f();

   public static native float g();

   @Nullable
   public static native GpuTextureView h();

   public static native int i();

   public static native boolean j();

   public static native void a(boolean var0);

   public static native void a(float var0);

   public static native void k();

   public static native void l();

   private static native boolean a(lE var0, float var1);

   private static native void a(ThrownEnderpearl var0, float var1);

   private static native void a(pE.a var0);

   private static native ThrownEnderpearl n();

   private static native pE.a a(Vec3 var0, Vec3 var1, Entity var2);

   private static native Vec3 b(Vec3 var0, Vec3 var1, Entity var2);

   private static native boolean a(ClientLevel var0, Vec3 var1);

   private static native void a(lE var0, boolean var1);

   private static native boolean b(float var0);

   private static native void a(ClientLevel var0, ViewArea var1, Vec3 var2, Frustum var3);

   private static native double a(RenderSection var0, Vec3 var1);

   @Nullable
   private static native ChunkSectionsToRender a(SectionRenderDispatcher var0, GpuTextureView var1);

   private static native void a(
      ChunkSectionsToRender var0, ChunkSectionLayerGroup var1, GpuTextureView var2, GpuTextureView var3, GpuSampler var4, GpuTextureView var5
   );

   private static native void a(ClientLevel var0, EntityRenderDispatcher var1, Frustum var2, Vec3 var3, float var4, GpuTextureView var5, GpuTextureView var6);

   private static native void a(Vec3 var0, GpuTextureView var1, GpuTextureView var2, GpuBufferSlice var3);

   private static native int a(int var0, float var1);

   private static native void a(pE.c var0, float var1, float var2, float var3, float var4, float var5, int var6, float var7, float var8);

   private static native void a(pE.c var0, float var1, float var2, float var3, Vec3 var4, int var5);

   private static native void a(pE.c var0, Vec3 var1, int var2);

   public static native void m();

   static {
      NativeMethodLookup.lookup(pE.class, 1575);
      compiled$clinit$5e8b500b();
   }

   private record a() {
      private final Vec3 a;
      private final int b;
      private final boolean c;
      private final boolean d;
      private final List<Vec3> e;

      private a(Vec3 var1, int var2, boolean var3, boolean var4, List<Vec3> var5) {
         this.compiled$init$68f77e08$1676(var1, var2, var3, var4, var5);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native Vec3 a();

      public native int b();

      public native boolean c();

      public native boolean d();

      public native List<Vec3> e();

      static {
         NativeMethodLookup.lookup(pE.a.class, 1572);
      }
   }

   private static final class b extends Camera {
      native void a(ClientLevel var1, Entity var2, Vec3 var3, float var4, float var5);

      static {
         NativeMethodLookup.lookup(pE.b.class, 1573);
      }
   }

   private static final class c {
      private float[] a;
      private int[] b;
      private float[] c;
      private int[] d;
      private int e;

      private c() {
         this.compiled$init$68f77e0a$1678();
      }

      native void a();

      native void a(float var1, float var2, float var3, int var4);

      native void a(pV var1);

      static {
         NativeMethodLookup.lookup(pE.c.class, 1574);
      }
   }
}

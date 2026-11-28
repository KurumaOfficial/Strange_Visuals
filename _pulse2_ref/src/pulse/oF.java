package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.jspecify.annotations.Nullable;

public final class oF {
   private static final oF a;
   private static oF b;
   private final boolean c;
   private final long d;
   private final Vec3 e;
   private final Matrix4f f;
   private final Matrix4f g;
   private final Matrix4f h;
   private final Matrix4f i;
   private final Matrix4f j;
   private final Matrix4f k;
   private final float l;
   private final int m;
   private final int n;
   private final boolean o;
   @Nullable
   private final GpuBufferSlice p;

   private oF() {
      this.compiled$init$5e8b4fed$1599();
   }

   private oF(Matrix4fc var1, GpuBufferSlice var2, CameraRenderState var3, Matrix4fc var4, int var5, int var6, boolean var7) {
      this.compiled$init$5e8b4fed$1600(var1, var2, var3, var4, var5, var6, var7);
   }

   public static native void a(Matrix4fc var0, GpuBufferSlice var1, CameraRenderState var2);

   public static native oF a();

   public native boolean b();

   public native Vec3 c();

   public native Matrix4fc d();

   public native Matrix4fc e();

   public native Matrix4fc f();

   public native Matrix4fc g();

   public native Matrix4fc h();

   public native Matrix4f i();

   public native float j();

   public native float k();

   public native int l();

   public native int m();

   public native boolean n();

   public native float a(float var1);

   public native float b(float var1);

   @Nullable
   public native Vector3f a(double var1, double var3, double var5);

   @Nullable
   public native GpuBufferSlice o();

   static {
      NativeMethodLookup.lookup(oF.class, 1499);
      compiled$clinit$5e8b4fed();
   }
}

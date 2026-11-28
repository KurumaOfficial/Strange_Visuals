package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class qn {
   private static final Identifier a;
   private static final Identifier b;
   private static final SoundEvent c;
   private static final float d = 26.0F;
   private static final float e = 0.35F;
   private static qn f;
   private static final Map<LivingEntityRenderState, qn> g;
   private static HumanoidModel<?> h;
   private static final PartPose[] i;
   private final LivingEntityRenderer j;
   private final LivingEntityRenderState k;
   private final qn.d l;
   private final qg m;
   private final qf n;
   private final ClientLevel o;
   private final double p;
   private final double q;
   private final double r;
   private final Quaternionf s;
   private final float t;
   private final float u;
   private final float v;
   private final float w;
   private final float[] x;
   private final float[] y;
   private final Vector3f z;
   private final boolean A;
   private qn.a B;
   private int C;
   private boolean D;
   private Color E;

   private qn(LivingEntityRenderer<?, ?, ?> var1, LivingEntityRenderState var2, qn.d var3, LivingEntity var4, double var5, Vec3 var7, boolean var8, qn.b var9) {
      this.compiled$init$5e8b5053$1743(var1, var2, var3, var4, var5, var7, var8, var9);
   }

   private native qp.a a(qn.b var1);

   private native void a(Vector3f var1, Vector3f var2);

   public static native boolean a(LivingEntity var0);

   public static native qn a(LivingEntity var0, qn.d var1, double var2, Vec3 var4);

   public static native qn a(LivingEntity var0, qn.d var1, double var2, Vec3 var4, qn.b var5);

   public native void a(qn.a var1);

   private static native void b(LivingEntityRenderState var0);

   public native float a();

   private native void a(float var1, float[] var2);

   public static native boolean a(Object var0);

   public static native boolean a(EntityModel<?> var0, LivingEntityRenderState var1);

   public static native boolean b();

   public static native boolean a(LivingEntityRenderState var0);

   public static native void c();

   public static native void a(Object var0, Object var1);

   public static native void d();

   private native void a(HumanoidModel<?> var1);

   private static native void e();

   private static native ModelPart[] b(HumanoidModel<?> var0);

   public native void a(PoseStack var1, CameraRenderState var2, float var3, SubmitNodeCollector var4);

   private native void a(float var1, PoseStack var2, SubmitNodeCollector var3, CameraRenderState var4, int var5);

   private native Vec3 a(float var1, float var2, float var3);

   private native Vec3 a(int var1, float var2, float var3, float var4);

   private native void f();

   public native void a(float var1, Color var2);

   private native void a(int var1, float var2, float var3, Color var4);

   private native void a(Color var1);

   private native void b(float var1, Color var2);

   private native void a(float var1, Color var2, ThreadLocalRandom var3);

   private native void a(Vec3 var1, Color var2);

   private native void b(float var1, Color var2, ThreadLocalRandom var3);

   private native void a(Vec3 var1, double var2, double var4, double var6, float var8, Color var9);

   private native void a(float var1, Color var2, qq var3);

   private native void b(Vec3 var1, Color var2);

   private native BlockState g();

   private native void a(Vec3 var1, int var2, double var3);

   private native void a(SoundEvent var1, float var2, float var3);

   private static native int a(int var0, float var1);

   private static native Color a(Color var0, float var1);

   private static native int b(Color var0, float var1);

   static {
      NativeMethodLookup.lookup(qn.class, 1638);
      compiled$clinit$5e8b5053();
   }

   public interface a {
      boolean a(float var1);

      void a(float var1, PoseStack var2);

      float b(float var1);

      default void a(float var1, LivingEntityRenderState var2) {
      }
   }

   public interface b {
      void a(Vector3f var1);

      void a(float var1, Vector3f var2);
   }

   private final class c implements ql.a {
      private final Map<Long, Float> b;
      private final MutableBlockPos c;
      private final Vector3f d;

      private c() {
         Objects.requireNonNull(qn.this);
         super();
         this.compiled$init$68f88c52$1741(qn.this);
      }

      @Override
      public native float a(float var1, float var2);

      private native float a(int var1, int var2);

      static {
         NativeMethodLookup.lookup(qn.c.class, 1636);
      }
   }

   public static enum d {
      a,
      b,
      c,
      d,
      e,
      f;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(qn.d.class, 1637);
         compiled$clinit$68f88c53();
      }
   }
}

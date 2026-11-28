package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.renderpearl.api.pipeline.BindGroupLayout;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import java.awt.Color;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector4f;

public final class pN {
   private static final String d = "pulse";
   private static final BindGroupLayout e;
   public static final RenderPipeline a;
   public static final RenderPipeline b;
   public static final RenderPipeline c;
   private static final long f;
   private static final oN[] g;
   private static final RenderTarget[] h;
   private static final oS i;
   private static final oS j;
   private static boolean k;
   private static boolean l;
   private static boolean m;
   private static float n;
   private static LivingEntity o;
   private static Color p;
   private static final Matrix4f q;
   private static Vec3 r;
   private static RenderTarget s;
   private static final Vector4f t;
   private static final int[] u;

   public static native void a(RenderTarget var0);

   public static native RenderTarget a();

   private pN() {
   }

   public static native void b();

   private static native void f();

   public static native boolean c();

   public static native boolean d();

   public static native boolean b(RenderTarget var0);

   private static native int[] b(LivingEntity var0, int var1, int var2, float var3);

   public static native int[] a(LivingEntity var0, int var1, int var2, float var3);

   static native Matrix4fc e();

   public static native int[] a(LivingEntity var0, int var1, int var2, float var3, Matrix4f var4, Vec3 var5);

   static {
      NativeMethodLookup.lookup(pN.class, 1594);
      compiled$clinit$5e8b5014();
   }
}

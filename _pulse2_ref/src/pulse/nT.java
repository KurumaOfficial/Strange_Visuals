package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.commands.CommandEncoder;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import java.awt.Color;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.world.InteractionHand;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;

public final class nT {
   private static final Logger c;
   public static final int a = 0;
   public static final int b = 1;
   private static final int d = 8;
   private static final int e = 3;
   private static final int f = 3;
   private static final RenderPipeline g;
   private static final RenderPipeline h;
   private static final oN[] i;
   private static final oN j;
   private static pU k;
   private static int l;
   private static int m;
   private static int n;
   private static int o;
   private static boolean p;
   private static int q;
   private static final boolean[] r;
   private static boolean s;
   private static final boolean[] t;
   private static final SubmitNodeStorage u;
   @Nullable
   private static GpuTextureView v;
   private static boolean w;
   private static final GpuBuffer[] x;
   private static final boolean[] y;
   private static long z;
   private static long A;
   private static int B;
   private static byte[] C;
   private static int D;
   private static int E;
   private static final float[][] F;

   private nT() {
   }

   public static native void a();

   public static native void a(@Nullable GpuTextureView var0);

   public static native void b();

   public static native SubmitNodeCollector a(InteractionHand var0, SubmitNodeCollector var1);

   public static native void c();

   public static native boolean d();

   public static native void e();

   private static native RenderTarget c(int var0);

   private static native void g();

   private static native void a(CommandEncoder var0);

   private static native int h();

   private static native void i();

   public static native void f();

   public static native boolean a(int var0);

   public static native float[] b(int var0);

   public static native int a(float var0, float var1);

   public static native void a(int var0, float var1, float var2, nT.a var3);

   private static native void a(int var0, int var1);

   private static native void a(pb var0, String var1, Color var2);

   private static native void j();

   static {
      NativeMethodLookup.lookup(nT.class, 1457);
      compiled$clinit$5e8b4fdc();
   }

   public static final class a {
      public float a;
      public float b;
      public float c;
      public float d;
      public float e;
      public Color f;
      public Color g;
      public float h;
      public float i;

      public a() {
         this.compiled$init$68f6cd99$1555();
      }

      static {
         NativeMethodLookup.lookup(nT.a.class, 1456);
      }
   }
}

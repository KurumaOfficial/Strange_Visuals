package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.renderpearl.api.textures.GpuTexture;
import java.util.Deque;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class nM {
   private static final Minecraft a;
   private static final List<nM.b> b;
   private static final List<nM.b> c;
   private static final List<nM.b> d;
   private static List<nM.b> e;
   private static int f;
   private static GuiGraphicsExtractor g;
   private static final long h = 30000000000L;
   private static final long i = 1000000000L;
   private static long j;
   private static final Deque<nM.a> k;

   public static native void a();

   private static native void j();

   private static native void a(List<nM.b> var0, long var1);

   public static native void b();

   public static native void a(GuiGraphicsExtractor var0);

   public static native void b(GuiGraphicsExtractor var0);

   public static native void a(float var0, float var1, float var2, float var3);

   private static native void a(float var0, float var1, float var2, float var3, boolean var4);

   public static native void a(ob var0, float var1, PoseStack var2);

   public static native boolean c();

   public static native boolean a(float var0);

   public static native void b(float var0, float var1, float var2, float var3);

   private static native boolean c(float var0, float var1, float var2, float var3);

   private static native boolean a(nM.a var0);

   public static native boolean d();

   public static native int e();

   public static native void f();

   public static native void g();

   public static native void h();

   public static native void i();

   private static native nM.b a(int var0, int var1);

   private static native void k();

   static {
      NativeMethodLookup.lookup(nM.class, 1452);
      compiled$clinit$5e8b4fd5();
   }

   private static final class a {
      nM.b a;
      boolean b;
      int c;
      int d;
      int e;
      float f;
      float g;
      float h;
      float i;
      int j;
      int k;
      boolean l;
      boolean m;
   }

   private static final class b {
      private final oN a;
      private GpuTexture b;
      private int c;
      private int d;
      private int e;
      private int f;
      private long g;

      private b() {
         this.compiled$init$68f6b353$1548();
      }

      private native boolean a(int var1, int var2);

      private native boolean b(int var1, int var2);

      private native void a();

      static {
         NativeMethodLookup.lookup(nM.b.class, 1451);
      }
   }
}

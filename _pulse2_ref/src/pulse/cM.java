package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import java.awt.Color;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public class cM extends Screen implements jY, nN {
   private static final float a = 16.0F;
   private static final Color b;
   private static final Color c;
   private static final float d = 6.0F;
   private static final float g = 107.0F;
   private static final float h = 144.0F;
   private static final float i = 395.5F;
   private static final float j = 118.5F;
   private static final float k = 12.0F;
   private static final float l = 8.0F;
   private static final float m = 6.0F;
   private static final float n = 8.0F;
   private static final float o = 4.0F;
   private static final float p = 4.0F;
   private static final float q = 2.0F;
   private static final float r = 8.0F;
   private static final int s = 16;
   private static final float t = 4.0F;
   private static final float u = 8.0F;
   private static final float v = 16.0F;
   private static final float w = 4.0F;
   private static final float x = 1.0F;
   private static final float y = 24.0F;
   private static final float z = 2.0F;
   private static final float A = 4.0F;
   private static final float B = 4.0F;
   private static final float C = 1.5F;
   private static final float D = 89.0F;
   private static final float E = 4.5F;
   private static final float F = 4.0F;
   private static final float G = 8.0F;
   private static final float H = 4.0F;
   private static final float I = 4.0F;
   private static final float J = 3.0F;
   private static final float K = 6.0F;
   private static final float L = 4.0F;
   private static final float M = 7.0F;
   private static final int N = 16;
   private static final float O = 110.0F;
   private static final float P = 8.0F;
   private static final float Q = 6.0F;
   private static final float R = 8.0F;
   private static final float S = 4.0F;
   private static final float T = 2.0F;
   private static final float U = 4.0F;
   private static final int V = 256;
   private static final Color W;
   private static final float X = 8.0F;
   private static final float Y = 4.0F;
   private static final float Z = 100.0F;
   private static final float aa = 6.0F;
   private static final float ab = 1.4F;
   private static final int ac = 14;
   private static final int ad = 14;
   private static final int ae = 13;
   private static final int af = 11;
   private static final int ag = 11;
   private static final int ah = 12;
   private static final int ai = 13;
   private static final int aj = 11;
   private static final int ak = 11;
   private static final double al = 0.25;
   private static final double am = 0.15;
   private static final double an = 0.15;
   private static final double ao = 0.2;
   private static final double ap = 0.3;
   private static final int aq = 1450;
   private static final String ar = "textures/keybind/mouse/";
   private static final float as = 107.0F;
   private static final float at = 132.6965F;
   private static final cM.d[] au;
   private static final cM.b[][] av;
   private final Screen aw;
   private final Z ax;
   private final Map<Object, Z> ay;
   private int az;
   private int aA;
   private boolean aB;
   private int aC;
   private boolean aD;
   private boolean aE;
   private int aF;
   private boolean aG;
   private boolean aH;
   private final de aI;
   private final eU aJ;
   private final List<cM.c> aK;
   private final List<cM.a> aL;
   private float aM;
   private float aN;
   private float aO;
   private float aP;
   private final Z aQ;
   private float aR;
   private float aS;
   private float aT;
   private boolean aU;
   private List<ke> aV;
   private float aW;
   private float aX;
   private float aY;
   private float aZ;
   private float ba;
   private float bb;
   private float bc;
   private float bd;
   private float be;
   private final Int2ObjectMap<String[]> bf;
   private final Int2ObjectMap<String[]> bg;
   private final kc.a bh;

   private native boolean a();

   public cM() {
      this(null);
   }

   public cM(Screen var1) {
      super(Component.literal("Keybind Manager"));
      this.compiled$init$5e8b4e80$403(var1);
   }

   protected native void init();

   private static native String[] a(Int2ObjectMap<String[]> var0, String var1, int var2);

   private native float a(Object var1, boolean var2);

   private native float a(Object var1, boolean var2, double var3, ab var5);

   private native float b(Object var1, boolean var2);

   public native void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4);

   public native void extractBackground(GuiGraphicsExtractor var1, int var2, int var3, float var4);

   @Override
   public native void a(int var1, int var2, float var3);

   private native void b(int var1, int var2, float var3);

   private native void a(PoseStack var1, ob var2, float var3, float var4);

   private native void a(PoseStack var1, ob var2, float var3, float var4, sp var5);

   private native float b();

   private native void a(PoseStack var1, ob var2, ke var3, float var4, float var5, float var6, sp var7);

   private native void b(PoseStack var1, ob var2, float var3, float var4, sp var5);

   private native void a(PoseStack var1, ob var2, cM.b var3, float var4, float var5, float var6, sp var7);

   private native void c(PoseStack var1, ob var2, float var3, float var4, sp var5);

   private native void a(ob var1, PoseStack var2, cM.d var3, float var4, float var5, Color var6);

   private native void d(PoseStack var1, ob var2, float var3, float var4, sp var5);

   private native float a(ou var1, String var2);

   private native float a(ou var1);

   private native void a(PoseStack var1, ob var2, ou var3, String var4, String var5, String var6, float var7, float var8, float var9, boolean var10, sp var11);

   private native void e(PoseStack var1, ob var2, float var3, float var4, sp var5);

   private native cM.c c();

   private native void a(PoseStack var1, ob var2, float var3, float var4, sp var5, float var6);

   private native void a(PoseStack var1, ob var2, List<ke> var3, float var4, float var5, sp var6, float var7);

   private native void b(PoseStack var1, ob var2, ke var3, float var4, float var5, float var6, sp var7);

   private native void b(PoseStack var1, ob var2, float var3, float var4, sp var5, float var6);

   private native void a(PoseStack var1, ob var2, float var3, float var4, float var5, sp var6);

   private native void a(PoseStack var1, ob var2, ou var3, float var4, float var5, float var6, sp var7);

   private native void a(PoseStack var1, ob var2, sp var3, float var4);

   private native void b(PoseStack var1, ob var2, sp var3, float var4);

   private native void a(ob var1, PoseStack var2, float var3, float var4, float var5);

   private native void a(ob var1, PoseStack var2, float var3, float var4, float var5, float var6);

   private native void a(ob var1, PoseStack var2, float var3);

   private native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   private native void a(PoseStack var1, ob var2, float var3, float var4, float var5, float var6);

   private native float d();

   private native float a(PoseStack var1, ob var2, float var3, float var4, String var5, String var6, String var7);

   private native float a(PoseStack var1, ou var2, String var3, float var4, float var5, float var6);

   private native void a(PoseStack var1, ob var2, ou var3, String var4, String var5, float var6, float var7, float var8, boolean var9, sp var10);

   private native void a(
      PoseStack var1, ob var2, ou var3, String var4, String var5, String var6, float var7, float var8, float var9, Color var10, Color var11, sp var12
   );

   private native float a(int var1);

   private native float e();

   private native float f();

   private native kA g();

   private static native String a(String var0, kA var1);

   private native boolean h();

   private native void i();

   private native void a(boolean var1);

   private native void b(int var1);

   private native void c(int var1);

   private native void j();

   private native void k();

   private native void d(int var1);

   private native void l();

   public native boolean mouseClicked(MouseButtonEvent var1, boolean var2);

   public native boolean mouseScrolled(double var1, double var3, double var5, double var7);

   public native boolean keyPressed(KeyEvent var1);

   public native boolean charTyped(CharacterEvent var1);

   private native boolean m();

   public native void onClose();

   protected native void extractMenuBackground(GuiGraphicsExtractor var1);

   public native boolean isPauseScreen();

   static {
      NativeMethodLookup.lookup(cM.class, 354);
      compiled$clinit$5e8b4e80();
   }

   private record a() {
      private final float a;
      private final float b;
      private final float c;
      private final float d;
      private final Runnable e;

      private a(float var1, float var2, float var3, float var4, Runnable var5) {
         this.compiled$init$68f1b33d$398(var1, var2, var3, var4, var5);
      }

      native boolean a(float var1, float var2);

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native float a();

      public native float b();

      public native float c();

      public native float d();

      public native Runnable e();

      static {
         NativeMethodLookup.lookup(cM.a.class, 350);
      }
   }

   private record b() {
      private final String a;
      private final int b;
      private final float c;

      private b(String var1, int var2, float var3) {
         this.compiled$init$68f1b33e$399(var1, var2, var3);
      }

      static native cM.b a(String var0, int var1);

      static native cM.b a(String var0, int var1, float var2);

      static native cM.b b(String var0, int var1);

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String a();

      public native int b();

      public native float c();

      static {
         NativeMethodLookup.lookup(cM.b.class, 351);
      }
   }

   private record c() {
      private final int a;
      private final float b;
      private final float c;
      private final float d;
      private final float e;

      private c(int var1, float var2, float var3, float var4, float var5) {
         this.compiled$init$68f1b33f$400(var1, var2, var3, var4, var5);
      }

      native boolean a(float var1, float var2);

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native int a();

      public native float b();

      public native float c();

      public native float d();

      public native float e();

      static {
         NativeMethodLookup.lookup(cM.c.class, 352);
      }
   }

   private record d() {
      private final String a;
      private final float b;
      private final float c;
      private final float d;
      private final float e;
      private final int f;
      private final int g;

      private d(String var1, float var2, float var3, float var4, float var5, int var6, int var7) {
         this.compiled$init$68f1b340$401(var1, var2, var3, var4, var5, var6, var7);
      }

      static native cM.d a(String var0, float var1, float var2, float var3, float var4, int var5, int var6);

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String a();

      public native float b();

      public native float c();

      public native float d();

      public native float e();

      public native int f();

      public native int g();

      static {
         NativeMethodLookup.lookup(cM.d.class, 353);
      }
   }
}

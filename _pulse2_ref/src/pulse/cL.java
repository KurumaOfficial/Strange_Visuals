package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

public class cL extends Screen implements jY, nN, qw {
   private static final float a = 16.0F;
   private static final Color b;
   private static final Color c;
   private static final float d = 6.0F;
   private static final float g = 184.0F;
   private static final float h = 12.0F;
   private static final float i = 8.0F;
   private static final float j = 6.0F;
   private static final float k = 8.0F;
   private static final float l = 4.0F;
   private static final float m = 4.0F;
   private static final float n = 2.0F;
   private static final float o = 8.0F;
   private static final int p = 16;
   private static final float q = 4.0F;
   private static final int r = 9;
   private static final float s = 20.0F;
   private static final float t = 2.0F;
   private static final float u = 4.0F;
   private static final float v = 16.0F;
   private static final float w = 6.0F;
   private static final float x = 196.0F;
   private static final float y = 116.0F;
   private static final float z = 212.0F;
   private static final float A = 4.5F;
   private static final float B = 4.0F;
   private static final float C = 8.0F;
   private static final float D = 4.0F;
   private static final float E = 4.0F;
   private static final float F = 3.0F;
   private static final float G = 6.0F;
   private static final float H = 4.0F;
   private static final float I = 7.0F;
   private static final int J = 16;
   private static final float K = 120.0F;
   private static final float L = 100.0F;
   private static final float M = 8.0F;
   private static final float N = 6.0F;
   private static final float O = 8.0F;
   private static final float P = 4.0F;
   private static final float Q = 2.0F;
   private static final float R = 4.0F;
   private static final float S = 8.0F;
   private static final Color T;
   private static final float U = 1.4F;
   private static final int V = 14;
   private static final int W = 13;
   private static final int X = 11;
   private static final int Y = 12;
   private static final int Z = 13;
   private static final int aa = 11;
   private static final double ab = 0.25;
   private static final double ac = 0.15;
   private static final double ad = 0.15;
   private static final double ae = 0.2;
   private static final long af = 350L;
   private static final de.a ag;
   private static final String ah = "Введите название внизу и сохраните текущий инвентарь - он появится в этом списке.";
   private static final String ai = "Наведите на сохранение, чтобы увидеть его содержимое";
   private final Screen aj;
   private final Z ak;
   private final Map<Object, Z> al;
   private final List<cL.a> am;
   private List<kb.a> an;
   private final de ao;
   private final eU ap;
   private boolean aq;
   private final Z ar;
   private float as;
   private float at;
   private float au;
   private float av;
   private String aw;
   private long ax;
   private final Map<String, Map<Integer, ItemStack>> ay;
   private String az;
   private final Z aA;
   private String aB;
   private String aC;
   private String aD;
   private cL.b aE;
   private String aF;
   private String aG;
   private cL.b aH;
   private final de aI;
   private final eU aJ;
   private final Z aK;
   private float aL;
   private float aM;
   private float aN;
   private float aO;
   private boolean aP;

   public cL() {
      this(null);
   }

   public cL(Screen var1) {
      super(Component.literal("Inventory Manager"));
      this.compiled$init$5e8b4e7f$397(var1);
   }

   protected native void init();

   private native boolean a();

   private native float a(Object var1, boolean var2);

   private native float a(Object var1, boolean var2, double var3, ab var5);

   private native float b(Object var1, boolean var2);

   public native void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4);

   @Override
   public native void a(int var1, int var2, float var3);

   private native void b(int var1, int var2, float var3);

   private native void a(PoseStack var1, ob var2, float var3, float var4);

   private native float b();

   private native float a(PoseStack var1, ob var2, String var3, String var4, float var5, float var6, float var7);

   private native void a(PoseStack var1, ob var2, float var3, float var4, float var5, sp var6);

   private native void a(PoseStack var1, float var2, float var3, float var4, float var5);

   private native float c();

   private native void a(PoseStack var1, ob var2, kb.a var3, float var4, float var5, float var6, float var7, float var8, sp var9);

   private native void a(PoseStack var1, ob var2, ou var3, String var4, float var5, float var6, float var7, boolean var8, boolean var9);

   private native void a(float var1, float var2, float var3, float var4, float var5, float var6, Runnable var7);

   private native void b(PoseStack var1, ob var2, float var3, float var4, float var5, sp var6);

   private native void c(PoseStack var1, ob var2, float var3, float var4, float var5, sp var6);

   private native void a(PoseStack var1, ob var2, Map<Integer, ItemStack> var3, int var4, float var5, float var6, float var7, List<cL.c> var8, sp var9);

   private native void a(PoseStack var1, ob var2, ItemStack var3, float var4, float var5, float var6);

   private native void a(PoseStack var1, ob var2, float var3, float var4, sp var5);

   private native void a(PoseStack var1, ob var2, float var3, float var4, float var5, float var6, sp var7);

   private native void a(
      PoseStack var1, ob var2, ou var3, String var4, String var5, String var6, float var7, float var8, float var9, boolean var10, boolean var11, sp var12
   );

   private native float a(ou var1, String var2);

   private native float d();

   private native void b(PoseStack var1, ob var2, float var3, float var4, sp var5);

   private native void a(PoseStack var1, ob var2, float var3, float var4, sp var5, float var6);

   private native void b(PoseStack var1, ob var2, float var3, float var4, sp var5, float var6);

   private native float[] a(cL.b var1, float var2, float var3, float var4);

   private native void a(ob var1, PoseStack var2, float var3, float var4, float var5);

   private native void a(ob var1, PoseStack var2, float var3);

   private native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   private native float e();

   private native float a(PoseStack var1, float var2, float var3, String var4, String var5);

   private native float a(PoseStack var1, ou var2, String var3, float var4, float var5, float var6);

   private native void a(
      PoseStack var1,
      ob var2,
      ou var3,
      String var4,
      String var5,
      String var6,
      float var7,
      float var8,
      float var9,
      Color var10,
      Color var11,
      boolean var12,
      sp var13
   );

   private native iz f();

   private native void g();

   private native boolean a(String var1);

   private native boolean a(kb.a var1);

   private native void b(String var1);

   private native Map<Integer, ItemStack> h();

   private native boolean i();

   private native boolean j();

   private native boolean k();

   private static native boolean a(sp var0, float var1, float var2, float var3, float var4);

   private native void l();

   private native void b(kb.a var1);

   private native void c(kb.a var1);

   private native void a(ItemStack var1);

   private native void a(String var1, cL.b var2);

   private native void b(String var1, cL.b var2);

   private native void m();

   private native void n();

   private native void c(String var1);

   private native void o();

   private static native boolean p();

   public native boolean mouseClicked(MouseButtonEvent var1, boolean var2);

   public native boolean mouseScrolled(double var1, double var3, double var5, double var7);

   public native boolean keyPressed(KeyEvent var1);

   public native boolean charTyped(CharacterEvent var1);

   public native void removed();

   public native void onClose();

   public native void extractBackground(GuiGraphicsExtractor var1, int var2, int var3, float var4);

   protected native void extractMenuBackground(GuiGraphicsExtractor var1);

   public native boolean isPauseScreen();

   static {
      NativeMethodLookup.lookup(cL.class, 349);
      compiled$clinit$5e8b4e7f();
   }

   private record a() {
      private final float a;
      private final float b;
      private final float c;
      private final float d;
      private final Runnable e;

      private a(float var1, float var2, float var3, float var4, Runnable var5) {
         this.compiled$init$68f1af7c$393(var1, var2, var3, var4, var5);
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
         NativeMethodLookup.lookup(cL.a.class, 346);
      }
   }

   private record b() {
      private final float a;
      private final float b;
      private final float c;
      private final float d;

      private b(float var1, float var2, float var3, float var4) {
         this.compiled$init$68f1af7d$394(var1, var2, var3, var4);
      }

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

      static {
         NativeMethodLookup.lookup(cL.b.class, 347);
      }
   }

   private record c() {
      private final ItemStack a;
      private final float b;
      private final float c;

      private c(ItemStack var1, float var2, float var3) {
         this.compiled$init$68f1af7e$395(var1, var2, var3);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native ItemStack a();

      public native float b();

      public native float c();

      static {
         NativeMethodLookup.lookup(cL.c.class, 348);
      }
   }
}

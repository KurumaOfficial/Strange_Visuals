package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.List;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public class cO extends Screen implements jY, nN, qw {
   private static final Color a;
   private static final Color b;
   private final eK c;
   private final eD d;
   private final List<eR> g;
   private final eP h;
   private final fj i;
   private final eN j;
   private final cU k;
   private final ey l;
   private final eE m;
   private final ew n;
   private final fm o;
   private final ff p;
   private final fi q;
   private final fa r;
   private final eY s;
   private final eZ t;
   private final fc u;
   private final qA v;
   private aR w;
   private final eA.c x;
   private kA y;
   private int z;
   private int A;
   private float B;
   private static cO C;
   private static boolean D;
   private final float E;
   private final int F;

   public static native cO a();

   protected native void init();

   public native void onClose();

   public cO() {
      super(Component.literal("Pulse"));
      this.compiled$init$5e8b4e82$406();
   }

   private native void b(int var1);

   private native kA f();

   private native void c(kA var1);

   private native void g();

   private native void h();

   private native void d(kA var1);

   private native void a(List<kA> var1);

   private native g i();

   public native void b();

   public native eK c();

   public native eD d();

   public native df a(String var1);

   public native eR a(kA var1);

   public native void b(String var1);

   public native void a(int var1);

   public native void a(kA var1, boolean var2);

   public native eL b(kA var1);

   public native void a(kz var1);

   private native void a(aR var1);

   private native void j();

   private native void a(fr var1);

   private native void a(fs var1);

   private native void b(kz var1);

   private native void e(kA var1);

   private native void k();

   public native void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4);

   public native void extractBackground(GuiGraphicsExtractor var1, int var2, int var3, float var4);

   @Override
   public native void a(int var1, int var2, float var3);

   private native void a(PoseStack var1, ob var2, int var3, int var4, float var5);

   private native void l();

   private static native sp a(double var0, double var2);

   private native cO m();

   private static native cO n();

   private native void a(kA var1, Float var2);

   public native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   private native void a(PoseStack var1, ob var2, sp var3, float var4);

   private native void a(float var1, float var2);

   private native void a(float var1);

   private native void b(float var1);

   private native void o();

   private native void a(eL var1);

   private native void b(float var1, float var2);

   private native void c(float var1, float var2);

   private native void d(float var1, float var2);

   private native void e(float var1, float var2);

   private native void b(eL var1);

   private native float a(eR var1, float var2, List<eR> var3);

   private native eR a(float var1, float var2, List<eR> var3);

   private native boolean b(float var1, float var2, List<eR> var3);

   private native boolean a(float var1, float var2, float var3, float var4);

   private native void p();

   public native boolean e();

   private native void a(PoseStack var1, ob var2, float var3);

   private native df q();

   private native List<fz> r();

   private native boolean a(df var1);

   private native boolean a(float var1, float var2, rU.b var3);

   public native boolean mouseClicked(MouseButtonEvent var1, boolean var2);

   public native boolean mouseReleased(MouseButtonEvent var1);

   public native boolean mouseScrolled(double var1, double var3, double var5, double var7);

   private native boolean s();

   public native boolean keyPressed(KeyEvent var1);

   public native boolean charTyped(CharacterEvent var1);

   public native void removed();

   protected native void extractMenuBackground(GuiGraphicsExtractor var1);

   public native boolean isPauseScreen();

   static {
      NativeMethodLookup.lookup(cO.class, 357);
      compiled$clinit$5e8b4e82();
   }
}

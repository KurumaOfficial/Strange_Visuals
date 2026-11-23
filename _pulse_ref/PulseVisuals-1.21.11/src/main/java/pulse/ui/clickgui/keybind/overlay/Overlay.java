package pulse.ui.clickgui.keybind.overlay;

import java.awt.Color;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import pulse.utils.animation.Animation;
import pulse.utils.animation.util.Easings;
import pulse.ui.clickgui.keybind.KbColors;
import pulse.ui.clickgui.keybind.KbUtil;
import pulse.ui.clickgui.keybind.KeybindManagerScreen;
import pulse.utils.render.Render;

@Environment(EnvType.CLIENT)
public abstract class Overlay {
   protected static final float a = 8.0F;
   protected final KeybindManagerScreen b;
   protected final float c;
   protected final float d;
   protected final KbUtil.ArrowDir e;
   private final Animation k = new Animation();
   private boolean l;
   protected boolean f = true;
   protected float g;
   protected float h;
   protected float i;
   protected float j;

   public void a(boolean var1) {
      this.f = var1;
   }

   protected Overlay(KeybindManagerScreen var1, float var2, float var3, KbUtil.ArrowDir var4) {
      this.b = var1;
      this.c = var2;
      this.d = var3;
      this.e = var4;
      this.k.d(0.0);
      this.k.a(1.0, 0.18000002991936354, Easings.n);
   }

   protected Color c() {
      return KbColors.b;
   }

   protected abstract float a();

   protected abstract float b();

   protected abstract void a(MatrixStack var1, Render var2, int var3, int var4, float var5);

   public final void a(MatrixStack var1, Render var2, int var3, int var4, float var5, float var6) {
      this.k.a();
      float var7 = (float)this.k.j();
      float var8 = this.a();
      float var9 = this.b();
      if (this.e == KbUtil.ArrowDir.a) {
         this.g = this.c - var8 / 2.0F;
         this.h = this.d + KbUtil.c();
      } else {
         this.g = this.c + KbUtil.c();
         this.h = this.d - var9 / 2.0F;
      }

      this.g = Math.max(4.0F, Math.min(this.g, var5 - var8 - 4.0F));
      this.h = Math.max(4.0F, Math.min(this.h, var6 - var9 - 4.0F));
      this.i = var8;
      this.j = var9;
      Color var10 = KbUtil.a(this.c(), var7);
      var2.a(this.g, this.h, var8, var9, 8.0F, var10, var1);
      KbUtil.a(var1, var2, this.g, this.h, var8, var9, this.e, var10);
      this.a(var1, var2, var3, var4, var7);
   }

   public boolean a(int var1, int var2, int var3) {
      return false;
   }

   public boolean b(int var1, int var2, int var3) {
      return false;
   }

   public boolean a(char var1, int var2) {
      return false;
   }

   public boolean d() {
      return false;
   }

   public void a(int var1) {
   }

   public boolean a(double var1, double var3) {
      return KbUtil.a(var1, var3, this.g, this.h, this.i, this.j);
   }

   public void e() {
      if (!this.l) {
         this.l = true;
         this.k.a(0.0, 0.15000007171190669, Easings.n);
      }
   }

   public boolean f() {
      return this.l;
   }

   public boolean g() {
      return this.l && this.k.d();
   }
}

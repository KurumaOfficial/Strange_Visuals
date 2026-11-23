package pulse.ui.clickgui.keybind;

import aethereal.NativeMethodLookup;
import aethereal.api.Compile;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import pulse.utils.animation.Animation;
import pulse.utils.animation.util.Easings;
import pulse.core.input.Keybind;
import pulse.core.input.KeybindManager;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;

@Environment(EnvType.CLIENT)
public class AllBindsElement {
   public static final float a = 128.0F;
   public static final float b = 152.0F;
   private static final float c = 8.0F;
   private static final float d = 16.0F;
   private static final float e = 16.0F;
   private static final float f = 6.0F;
   private static final float g = 4.0F;
   private static final float h = 112.0F;
   private static final float i = 25.5F;
   private static final float j = 4.0F;
   private static final float k = 4.0F;
   private static final float l = 1.0F;
   private static final float m = 4.0F;
   private static final float n = 1.0F;
   private static final float o = 2.0F;
   private final KeybindManagerScreen p;
   private float q;
   private final Animation r = new Animation();
   private boolean s;
   private float t;

   public AllBindsElement(KeybindManagerScreen var1) {
      this.p = var1;
   }

   private float b(float var1) {
      return var1 + 8.0F + 16.0F + 6.0F;
   }

   private float b() {
      return 114.0F;
   }

   private float a(int var1) {
      return var1 == 0 ? 0.0F : var1 * 25.5F + (var1 - 1) * 4.0F;
   }

   private float b(int var1) {
      return Math.max(0.0F, this.a(var1) - this.b());
   }

   private int c() {
      return KeybindManager.a().b().size();
   }

   public void a(MatrixStack var1, Render var2, float var3, float var4, int var5, int var6, float var7, boolean var8) {
      var2.a(var3, var4, 128.0F, 152.0F, 16.0F, KbUtil.a(KbColors.a, var7), var1);
      FontRenderer var9 = Fonts.d[16];
      FontRenderer var10 = Fonts.b[16];
      float var11 = var4 + 8.0F + 8.0F;
      float var12 = KbUtil.a(var9, "\ue92e");
      float var13 = var9.a("\ue92e");
      float var14 = KbUtil.a(var10, "Все бинды");
      var9.a("\ue92e", var3 + 8.0F, var11 - var12 / 2.0F, KbUtil.a(KbColors.e, var7), var1);
      var10.a("Все бинды", var3 + 8.0F + var13 + 4.0F, var11 - var14 / 2.0F, KbUtil.a(KbColors.f, var7), var1);
      List var15 = KeybindManager.a().b();
      float var16 = this.b();
      float var17 = this.b(var4);
      float var18 = var3 + 8.0F;
      float var19 = this.b(var15.size());
      if (this.q > var19) {
         this.q = var19;
         this.r.d(var19);
      }

      this.r.a();
      float var20 = Math.max(0.0F, Math.min((float)this.r.j(), var19));
      var2.b(var18, var17, 116.0F, var16, var1);

      for (int var21 = 0; var21 < var15.size(); var21++) {
         float var22 = var17 + var21 * 29.5F - var20;
         if (!(var22 + 25.5F < var17) && !(var22 > var17 + var16)) {
            boolean var23 = var8 && KbUtil.a(var5, var6, var18, var17, 112.0F, var16) && KbUtil.a(var5, var6, var18, var22, 112.0F, 25.5F);
            KbUtil.a(var23);
            this.a(var1, var2, (Keybind)var15.get(var21), var18, var22, var7);
         }
      }

      var2.a(var1);
      if (var19 > 0.0F) {
         float var26 = var3 + 128.0F;
         float var27 = this.a(var15.size());
         float var24 = Math.max(8.0F, var16 * (var16 / var27));
         float var25 = var17 + var20 / var19 * (var16 - var24);
         var2.a(var26 - 0.5F, var17, 1.0F, var16, 1.0F, KbUtil.a(KbColors.g, var7), var1);
         var2.a(var26 - 1.0F, var25, 2.0F, var24, 2.0F, KbUtil.a(KbColors.k, var7), var1);
         KbUtil.a(var8 && (this.s || KbUtil.a(var5, var6, var26 - 3.0F, var25, 6.0F, var24)));
      }
   }

   private void a(MatrixStack var1, Render var2, Keybind var3, float var4, float var5, float var6) {
      var2.a(var4, var5, 112.0F, 25.5F, 8.0F, KbUtil.a(KbColors.b, var6), var1);
      FontRenderer var7 = Fonts.b[12];
      float var8 = KbUtil.b(var7, var3.f());
      FontRenderer var9 = Fonts.b[16];
      FontRenderer var10 = Fonts.a[12];
      float var11 = 104.0F - var8 - 4.0F;
      String var12 = KbUtil.b(var9, var3.h(), var11);
      String var13 = KbUtil.b(var10, var3.i(), var11);
      float var14 = KbUtil.a(var9, var12);
      float var15 = KbUtil.a(var10, var13);
      float var16 = var14 + 1.0F + var15;
      float var17 = var5 + (25.5F - var16) / 2.0F;
      var9.a(var12, var4 + 4.0F, var17, KbUtil.a(KbColors.f, var6), var1);
      var10.a(var13, var4 + 4.0F, var17 + var14 + 1.0F, KbUtil.a(KbColors.e, var6), var1);
      float var18 = var4 + 112.0F - 4.0F - var8;
      float var19 = var5 + 6.75F;
      KbUtil.a(var1, var2, var18, var19, var7, var3.f(), KbColors.d, KbColors.f, var6);
   }

   public boolean a(float var1, float var2, double var3, double var5) {
      return KbUtil.a(var3, var5, var1, var2, 128.0F, 152.0F);
   }

   public void a(float var1) {
      float var2 = this.b(this.c());
      this.q = Math.max(0.0F, Math.min(this.q - var1 * 18.0F, var2));
      this.r.a(this.q, 0.25, Easings.n);
   }

   @Compile
   private float[] a(float var1, float var2) {
      int count = this.c();
      float maximumScroll = this.b(count);
      if (maximumScroll <= 0.0F) {
         return null;
      }
      float top = this.b(var2);
      float viewportHeight = this.b();
      float contentHeight = this.a(count);
      float thumbHeight = Math.max(8.0F, (viewportHeight / contentHeight) * viewportHeight);
      return new float[]{
         var1 + 128.0F,
         top,
         viewportHeight,
         thumbHeight,
         (Math.max(0.0F, Math.min((float)this.r.j(), maximumScroll)) / maximumScroll) * (viewportHeight - thumbHeight) + top
      };
   }

   @Compile
   private boolean c(float var1, float var2, int var3, int var4) {
      float[] geometry = this.a(var1, var2);
      if (geometry != null) {
         float x = geometry[0];
         float y = geometry[4];
         float height = geometry[3];
         if (KbUtil.a((double)var3, (double)var4, x - 3.0F, y, 6.0F, height)) {
            this.s = true;
            this.t = (float)var4 - y;
            return true;
         }
      }
      return false;
   }

   @Compile
   public boolean a(float var1, float var2, int var3, int var4) {
      if (!this.s) {
         return false;
      }
      float[] geometry = this.a(var1, var2);
      if (geometry == null) {
         this.s = false;
         return false;
      }
      float top = geometry[1];
      float trackHeight = geometry[2];
      float thumbHeight = geometry[3];
      float travel = trackHeight - thumbHeight;
      float maximum = this.b(this.c());
      float clamped = Math.max(top, Math.min((float)var4 - this.t, travel + top));
      float fraction = travel <= 0.0F ? 0.0F : (clamped - top) / travel;
      this.q = maximum * fraction;
      this.r.d((double)this.q);
      return true;
   }

   public void a() {
      this.s = false;
   }

   @Compile
   public boolean b(float var1, float var2, int var3, int var4) {
      Animation animation = this.r;
      KeybindManagerScreen screen = this.p;
      if (this.c(var1, var2, var3, var4)) {
         return true;
      }
      List<Keybind> bindings = KeybindManager.a().b();
      float height = this.b();
      float top = this.b(var2);
      float left = var1 + 8.0F;
      float maximum = this.b(bindings.size());
      float scroll = Math.max(0.0F, Math.min((float)animation.j(), maximum));
      if (!KbUtil.a((double)var3, (double)var4, left, top, 112.0F, height)) {
         return false;
      }
      for (int index = 0; index < bindings.size(); index++) {
         float row = ((float)index * 29.5F + top) - scroll;
         if (!(top <= row + 25.5F)) {
            continue;
         }
         if (row > top + height) {
            continue;
         }
         if (KbUtil.a((double)var3, (double)var4, left, row, 112.0F, 25.5F)) {
            Keybind binding = bindings.get(index);
            screen.a(binding.a(), left + 56.0F, row + 25.5F);
            return true;
         }
      }
      return false;
   }

   static {
      NativeMethodLookup.lookup(AllBindsElement.class, 8);
   }
}

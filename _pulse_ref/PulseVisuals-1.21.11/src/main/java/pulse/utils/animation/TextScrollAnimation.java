package pulse.utils.animation;

import java.awt.Color;
import lombok.Generated;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import pulse.utils.animation.util.Easings;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;

@Environment(EnvType.CLIENT)
public class TextScrollAnimation {
   public static final long a = 750L;
   public static final long b = 500L;
   public static final long c = 2500L;
   public static final float d = 0.2F;
   private long e = 0L;
   private boolean f = false;
   private boolean g = false;
   private float h = 0.0F;
   private final Animation i = new Animation();

   public float a(String var1, FontRenderer var2, float var3, float var4) {
      float var5 = var2.a(var1) * var4;
      if (this.f && !(var5 <= var3)) {
         float var6 = 0.0F;
         if (var5 > var3) {
            long var7 = (System.currentTimeMillis() - this.e) % 2500L;
            float var9;
            if (var7 < 750L) {
               var9 = (float)var7 / 750.0F;
            } else if (var7 < 1250L) {
               var9 = 1.0F;
            } else if (var7 < 2000L) {
               var9 = 1.0F - (float)(var7 - 1250L) / 750.0F;
            } else {
               var9 = 0.0F;
            }

            var6 = -(var5 - var3) * var9;
         }

         float var10;
         if (!this.g) {
            this.h = var6;
            var10 = var6;
         } else {
            this.i.a();
            var10 = (float)this.i.j();
            if (this.i.d()) {
               this.f = false;
               this.g = false;
               var10 = 0.0F;
            }
         }

         return var10;
      } else {
         return 0.0F;
      }
   }

   public void a(boolean var1) {
      if (var1 && !this.f) {
         this.f = true;
         this.e = System.currentTimeMillis();
         this.g = false;
      }

      if (!var1 && this.f && !this.g) {
         this.g = true;
         this.i.d(this.h);
         this.i.a(0.0, 0.2F, Easings.h);
      }
   }

   public void a(MatrixStack var1, Render var2, FontRenderer var3, String var4, float var5, float var6, float var7, float var8, Color var9, float var10) {
      float var11 = var3.a(var4) * var8;
      float var12 = this.a(var4, var3, var7, var8);
      int var13 = (int)(255.0F * var10);
      Color var14 = new Color(var9.getRed(), var9.getGreen(), var9.getBlue(), var13);
      if (var11 > var7) {
         var2.a().a(var5, var6 - 5.0F, var7, 20.0F, var1);
      }

      var1.push();
      var1.translate(var5 + var12, var6, 0.0F);
      var1.scale(var8, var8, 1.0F);
      var1.translate(-(var5 + var12), -var6, 0.0F);
      var3.a(var4, var5 + var12, var6, var14, var1);
      var1.pop();
      if (var11 > var7) {
         var2.a().a(var1);
      }
   }

   @Generated
   public long a() {
      return this.e;
   }

   @Generated
   public boolean b() {
      return this.f;
   }

   @Generated
   public boolean c() {
      return this.g;
   }

   @Generated
   public float d() {
      return this.h;
   }

   @Generated
   public Animation e() {
      return this.i;
   }

   @Generated
   public void b(boolean var1) {
      this.f = var1;
   }

   @Generated
   public void c(boolean var1) {
      this.g = var1;
   }

   @Generated
   public void a(float var1) {
      this.h = var1;
   }
}

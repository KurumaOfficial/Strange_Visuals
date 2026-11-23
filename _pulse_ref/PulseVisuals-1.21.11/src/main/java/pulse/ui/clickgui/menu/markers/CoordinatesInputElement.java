package pulse.ui.clickgui.menu.markers;

import java.util.function.Consumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import pulse.ui.clickgui.common.InputFieldElement;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;

@Environment(EnvType.CLIENT)
public class CoordinatesInputElement {
   private static final float a = 22.0F;
   private static final float b = 5.0F;
   private static final float c = 7.5F;
   private final InputFieldElement d = new InputFieldElement(InputFieldElement.InputType.c, "0", "X");
   private final InputFieldElement e = new InputFieldElement(InputFieldElement.InputType.c, "0", "Y");
   private final InputFieldElement f = new InputFieldElement(InputFieldElement.InputType.c, "0", "Z");
   private Consumer<int[]> g;

   public CoordinatesInputElement() {
      this.d.b(true);
      this.e.b(true);
      this.f.b(true);
      this.d.a(7.5F);
      this.e.a(7.5F);
      this.f.a(7.5F);
      this.d.a(10);
      this.e.a(10);
      this.f.a(10);
      this.d.a(var1 -> this.f());
      this.e.a(var1 -> this.f());
      this.f.a(var1 -> this.f());
   }

   public void a(int var1, int var2, int var3) {
      this.d.b(String.valueOf(var1));
      this.e.b(String.valueOf(var2));
      this.f.b(String.valueOf(var3));
   }

   public int a() {
      return this.d.c();
   }

   public int b() {
      return this.e.c();
   }

   public int c() {
      return this.f.c();
   }

   public void a(Consumer<int[]> var1) {
      this.g = var1;
   }

   private void f() {
      if (this.g != null) {
         this.g.accept(new int[]{this.a(), this.b(), this.c()});
      }
   }

   public void a(MatrixStack var1, Render var2, float var3, float var4, float var5, int var6, int var7, float var8) {
      FontRenderer var9 = Fonts.a[14];
      float var10 = (var5 - 10.0F) / 3.0F;
      float var12 = var3 + var10 + 5.0F;
      float var13 = var3 + (var10 + 5.0F) * 2.0F;
      this.d.a(var1, var2, var3, var4, var10, 22.0F, var6, var7, var8);
      this.e.a(var1, var2, var12, var4, var10, 22.0F, var6, var7, var8);
      this.f.a(var1, var2, var13, var4, var10, 22.0F, var6, var7, var8);
   }

   public boolean a(int var1, int var2) {
      boolean var3 = false;
      if (this.d.a(var1, var2)) {
         var3 = true;
      }

      if (this.e.a(var1, var2)) {
         var3 = true;
      }

      if (this.f.a(var1, var2)) {
         var3 = true;
      }

      return var3;
   }

   public boolean b(int var1, int var2, int var3) {
      if (this.d.d()) {
         return this.d.a(var1, var2, var3);
      } else if (this.e.d()) {
         return this.e.a(var1, var2, var3);
      } else {
         return this.f.d() ? this.f.a(var1, var2, var3) : false;
      }
   }

   public boolean a(char var1, int var2) {
      if (this.d.d()) {
         return this.d.a(var1, var2);
      } else if (this.e.d()) {
         return this.e.a(var1, var2);
      } else {
         return this.f.d() ? this.f.a(var1, var2) : false;
      }
   }

   public boolean d() {
      return this.d.d() || this.e.d() || this.f.d();
   }

   public static float e() {
      return 22.0F;
   }
}

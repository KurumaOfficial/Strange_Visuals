package pulse.utils.render;

import java.awt.Color;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.Window;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

@Environment(EnvType.CLIENT)
public interface Render {
   void a(float var1, float var2, float var3, float var4, Color var5, MatrixStack var6);

   void a(float var1, float var2, float var3, float var4, float var5, Color var6, MatrixStack var7);

   void a(float var1, float var2, float var3, float var4, float var5, Color var6, Color var7, Color var8, Color var9, MatrixStack var10);

   void a(
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      Color var9,
      Color var10,
      Color var11,
      Color var12,
      MatrixStack var13
   );

   void a(float var1, float var2, float var3, Color var4, MatrixStack var5);

   void a(float var1, float var2, float var3, float var4, float var5, float var6, Color var7, MatrixStack var8);

   void b(float var1, float var2, float var3, float var4, float var5, Color var6, MatrixStack var7);

   void b(float var1, float var2, float var3, float var4, float var5, float var6, Color var7, MatrixStack var8);

   void a(float var1, float var2, float var3, float var4, MatrixStack var5);

   void a(int var1, float var2, float var3, float var4, float var5, Color var6, MatrixStack var7);

   void a(Identifier var1, float var2, float var3, float var4, float var5, Color var6, MatrixStack var7);

   void a(Identifier var1, float var2, float var3, float var4, float var5, float var6, Color var7, MatrixStack var8);

   void a(
      Identifier var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      Color var11,
      MatrixStack var12
   );

   void b(
      Identifier var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      Color var11,
      MatrixStack var12
   );

   void a(float var1, float var2, float var3, float var4, float var5, float var6, MatrixStack var7);

   void b(float var1, float var2, float var3, float var4, float var5, float var6, MatrixStack var7);

   void b(float var1, float var2, float var3, float var4, MatrixStack var5);

   void a(float var1, float var2, float var3, float var4, float var5, MatrixStack var6);

   void a(MatrixStack var1);

   ScissorStack a();

   void a(float var1);

   void b();

   void c(float var1, float var2, float var3, float var4, MatrixStack var5);

   void a(float var1, MatrixStack var2);

   Window c();

   Color a(Color var1, float var2);

   Color a(Color var1, int var2);
}

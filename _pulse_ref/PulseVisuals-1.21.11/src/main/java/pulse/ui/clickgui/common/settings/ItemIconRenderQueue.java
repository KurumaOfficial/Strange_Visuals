package pulse.ui.clickgui.common.settings;

import java.util.ArrayList;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.ItemStack;
import org.joml.Matrix3x2fStack;
import pulse.ui.clickgui.ClickGuiColors;
import pulse.features.modules.hud.HudRenderContext;

@Environment(EnvType.CLIENT)
public final class ItemIconRenderQueue {
   private static final List<ItemIconRenderQueue.Entry> a = new ArrayList<>();

   private ItemIconRenderQueue() {
   }

   public static void a(ItemStack var0, float var1, float var2, float var3, float var4, float[] var5, int var6, int var7) {
      if (var0 != null && !var0.isEmpty() && !(var4 < 0.01F)) {
         a.add(new ItemIconRenderQueue.Entry(var0.copy(), var1, var2, var3, var5 == null ? null : (float[])var5.clone(), a(var6), a(var7)));
      }
   }

   public static void a(ItemStack var0, float var1, float var2, float var3, float var4, float[] var5) {
      a(var0, var1, var2, var3, var4, var5, 0, 0);
   }

   public static void a() {
      if (!a.isEmpty()) {
         DrawContext var0 = HudRenderContext.a();
         MinecraftClient var1 = MinecraftClient.getInstance();
         if (var0 != null && var1.player != null && var1.world != null) {
            float var2 = var1.getWindow().getScaleFactor();
            if (var2 <= 0.0F) {
               var2 = 1.0F;
            }

            float var3 = 2.0F / var2;
            Matrix3x2fStack var4 = var0.getMatrices();

            for (ItemIconRenderQueue.Entry var6 : a) {
               boolean var7 = a(var0, var6.clip, var3);
               float var8 = var6.size * var3 / 16.0F;
               float var9 = var6.x * var3;
               float var10 = var6.y * var3;
               var4.pushMatrix();
               var4.translate(var9, var10);
               if (Math.abs(var8 - 1.0F) > 1.0E-4F) {
                  var4.scale(var8, var8);
               }

               try {
                  var0.drawItem(var6.stack, 0, 0);
               } finally {
                  var4.popMatrix();
               }

               if (var7) {
                  var0.disableScissor();
               }
            }

            boolean var22 = false;

            for (ItemIconRenderQueue.Entry var25 : a) {
               if (var25.dimTop > 2 || var25.dimBot > 2) {
                  var22 = true;
                  break;
               }
            }

            if (var22) {
               var0.state.createNewRootLayer();
               int var24 = ClickGuiColors.f.getRGB() & 16777215;

               for (ItemIconRenderQueue.Entry var27 : a) {
                  if (var27.dimTop > 2 || var27.dimBot > 2) {
                     boolean var28 = a(var0, var27.clip, var3);
                     float var29 = var27.size * var3 / 16.0F;
                     float var11 = var27.x * var3;
                     float var12 = var27.y * var3;
                     int var13 = var27.dimTop << 24 | var24;
                     int var14 = var27.dimBot << 24 | var24;
                     var4.pushMatrix();
                     var4.translate(var11, var12);
                     if (Math.abs(var29 - 1.0F) > 1.0E-4F) {
                        var4.scale(var29, var29);
                     }

                     try {
                        var0.fillGradient(0, 0, 16, 16, var13, var14);
                     } finally {
                        var4.popMatrix();
                     }

                     if (var28) {
                        var0.disableScissor();
                     }
                  }
               }
            }

            a.clear();
         } else {
            a.clear();
         }
      }
   }

   public static void b() {
      a.clear();
   }

   private static boolean a(DrawContext var0, float[] var1, float var2) {
      if (var1 == null) {
         return false;
      } else {
         int var3 = Math.round(var1[0] * var2);
         int var4 = Math.round(var1[1] * var2);
         int var5 = Math.round((var1[0] + var1[2]) * var2);
         int var6 = Math.round((var1[1] + var1[3]) * var2);
         if (var5 > var3 && var6 > var4) {
            var0.enableScissor(var3, var4, var5, var6);
            return true;
         } else {
            return false;
         }
      }
   }

   private static int a(int var0) {
      if (var0 < 0) {
         return 0;
      } else {
         return var0 > 255 ? 255 : var0;
      }
   }

   @Environment(EnvType.CLIENT)
   private record Entry(ItemStack stack, float x, float y, float size, float[] clip, int dimTop, int dimBot) {
   }
}

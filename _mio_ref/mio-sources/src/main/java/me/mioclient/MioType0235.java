package me.mioclient;

import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.awt.Color;
import net.minecraft.client.font.TextRenderer.TextLayerType;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.DiffuseLighting.Type;
import net.minecraft.client.render.command.OrderedRenderCommandQueueImpl;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.text.OrderedText;
import net.minecraft.util.Identifier;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;
import org.joml.Matrix4f;

public final class MioType0235 implements MioContract1416 {
   static final MioType0138 m$$lJDM9iZSyhvVbJtIROVdJLiHETFfoGDR8Q3VvpjO71yxC8srjS7jY1vRSHKQKiC4PiAldZyC8zayPaAQxZSLRpNeRKlcbewIG = MioType0138.m$$nvMAzHrDijcjtOftd020NQs0DiYXIc4d2i2DKPvMULn28m9oQCNqKh8rk2agcfrTpdW8MLLZmsNcfXpSnPjswOUEyribPz6dn();
   static final MioType0138 m$$TosklerxgYU2noKxPB1Knw5vIzJVfZqakmdPlPWfJQTSaIA5NOxe3SpTaDm9EqhafrCK1bfZ9VH6e6t56fuSxgxyWWRfb9Ab7 = MioType0138.m$$nvMAzHrDijcjtOftd020NQs0DiYXIc4d2i2DKPvMULn28m9oQCNqKh8rk2agcfrTpdW8MLLZmsNcfXpSnPjswOUEyribPz6dn();
   static final MioType0138 m$$iq3oTHiYMHURCB9MFZGV1pEYjloZ0E709VJxr3Dc1WtrhZwywoSDTXtzG7Xtd3FTbtEw2tCmsVcvMMKiG8VPzfWyyUYKJXfjt = MioType0138.m$$nvMAzHrDijcjtOftd020NQs0DiYXIc4d2i2DKPvMULn28m9oQCNqKh8rk2agcfrTpdW8MLLZmsNcfXpSnPjswOUEyribPz6dn();
   private static int protectionSeed;

   private MioType0235() {
   }

   private static void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
      MatrixStack var0, float var1, float var2, float var3, float var4, Color var5
   ) {
      m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var0, var1, var3, var2 + var4, var3 + var4, var5);
   }

   private static void m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
      MatrixStack var0, float var1, float var2, float var3, float var4, Color var5
   ) {
      m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var0, var1, var2 + var4, var1 + var4, var3, var5);
   }

   public static void m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
      MatrixStack var0, float var1, float var2, float var3, float var4, Color var5
   ) {
      m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var0, var1, var3, var2, 1.0F, var5);
      m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var0, var3, var2, var4, 1.0F, var5);
      m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var0, var1, var3, var4, 1.0F, var5);
      m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var0, var1, var2, var4, 1.0F, var5);
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var0, float var1, float var2, float var3, float var4, float var5, Color var6
   ) {
      int var7 = var6.hashCode();
      if (var6.getAlpha() != 0) {
         MioType1022.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            m$$TosklerxgYU2noKxPB1Knw5vIzJVfZqakmdPlPWfJQTSaIA5NOxe3SpTaDm9EqhafrCK1bfZ9VH6e6t56fuSxgxyWWRfb9Ab7,
            var0.peek(),
            var1,
            var4,
            0.0F,
            var3,
            var4,
            0.0F,
            1.0F,
            var7
         );
         MioType1022.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            m$$TosklerxgYU2noKxPB1Knw5vIzJVfZqakmdPlPWfJQTSaIA5NOxe3SpTaDm9EqhafrCK1bfZ9VH6e6t56fuSxgxyWWRfb9Ab7,
            var0.peek(),
            var3,
            var4,
            0.0F,
            var3,
            var2,
            0.0F,
            1.0F,
            var7
         );
         MioType1022.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            m$$TosklerxgYU2noKxPB1Knw5vIzJVfZqakmdPlPWfJQTSaIA5NOxe3SpTaDm9EqhafrCK1bfZ9VH6e6t56fuSxgxyWWRfb9Ab7,
            var0.peek(),
            var3,
            var2,
            0.0F,
            var1,
            var2,
            0.0F,
            1.0F,
            var7
         );
         MioType1022.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            m$$TosklerxgYU2noKxPB1Knw5vIzJVfZqakmdPlPWfJQTSaIA5NOxe3SpTaDm9EqhafrCK1bfZ9VH6e6t56fuSxgxyWWRfb9Ab7,
            var0.peek(),
            var1,
            var2,
            0.0F,
            var1,
            var4,
            0.0F,
            1.0F,
            var7
         );
      }
   }

   public static void m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(
      MatrixStack var0, float var1, float var2, float var3, float var4, Color var5
   ) {
      m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var0, var1, var2, var3, var4, var5.hashCode());
   }

   public static void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
      MatrixStack var0, float var1, float var2, float var3, float var4, int var5
   ) {
      if (ColorHelper.getAlpha(var5) != 0) {
         MioType1022.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            m$$lJDM9iZSyhvVbJtIROVdJLiHETFfoGDR8Q3VvpjO71yxC8srjS7jY1vRSHKQKiC4PiAldZyC8zayPaAQxZSLRpNeRKlcbewIG,
            var0.peek().getPositionMatrix(),
            var1,
            var2,
            var3,
            var4,
            var5
         );
      }
   }

   public static void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
      MatrixStack var0, float var1, float var2, float var3, float var4, int var5, int var6
   ) {
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var0.peek().getPositionMatrix(), var1, var2, var3, var4, var5, var5, var6, var6
      );
   }

   public static void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
      MatrixStack var0, float var1, float var2, float var3, float var4, int var5, int var6
   ) {
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var0.peek().getPositionMatrix(), var1, var2, var3, var4, var5, var6, var6, var5
      );
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      Matrix4f var0, float var1, float var2, float var3, float var4, int var5, int var6, int var7, int var8
   ) {
      MioType1022.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         m$$lJDM9iZSyhvVbJtIROVdJLiHETFfoGDR8Q3VvpjO71yxC8srjS7jY1vRSHKQKiC4PiAldZyC8zayPaAQxZSLRpNeRKlcbewIG,
         var0,
         var1,
         var2,
         var1 + var3,
         var2 + var4,
         var5,
         var6,
         var7,
         var8
      );
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var0, float var1, float var2, float var3, float var4, int var5, int var6, int var7, int var8
   ) {
      MioType1022.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         m$$iq3oTHiYMHURCB9MFZGV1pEYjloZ0E709VJxr3Dc1WtrhZwywoSDTXtzG7Xtd3FTbtEw2tCmsVcvMMKiG8VPzfWyyUYKJXfjt,
         var0.peek().getPositionMatrix(),
         var1,
         var2,
         var1 + var3,
         var2 + var4,
         var5,
         var6,
         var7,
         var8
      );
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      Matrix4f var0, float var1, float var2, float var3, float var4, int... var5
   ) {
      if (var5.length >= 2) {
         float var6 = var3 / var5.length;

         for (int var7 = 1; var7 < var5.length; var7++) {
            float var8 = var7 == var5.length - 1 ? var3 : var6 * var7;
            int var9 = var5[var7];
            int var10 = var5[var7 - 1];
            m$$lJDM9iZSyhvVbJtIROVdJLiHETFfoGDR8Q3VvpjO71yxC8srjS7jY1vRSHKQKiC4PiAldZyC8zayPaAQxZSLRpNeRKlcbewIG.vertex(var0, var1 + var8, var2, 0.0F)
               .color(var9);
            m$$lJDM9iZSyhvVbJtIROVdJLiHETFfoGDR8Q3VvpjO71yxC8srjS7jY1vRSHKQKiC4PiAldZyC8zayPaAQxZSLRpNeRKlcbewIG.vertex(
                  var0, var1 + var6 * (var7 - 1), var2, 0.0F
               )
               .color(var10);
            m$$lJDM9iZSyhvVbJtIROVdJLiHETFfoGDR8Q3VvpjO71yxC8srjS7jY1vRSHKQKiC4PiAldZyC8zayPaAQxZSLRpNeRKlcbewIG.vertex(
                  var0, var1 + var6 * (var7 - 1), var2 + var4, 0.0F
               )
               .color(var10);
            m$$lJDM9iZSyhvVbJtIROVdJLiHETFfoGDR8Q3VvpjO71yxC8srjS7jY1vRSHKQKiC4PiAldZyC8zayPaAQxZSLRpNeRKlcbewIG.vertex(var0, var1 + var8, var2 + var4, 0.0F)
               .color(var9);
         }
      }
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var0, String var1, int var2, int var3, int var4, boolean var5
   ) {
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var0, var1, var2, var3, var4, var5, TextLayerType.NORMAL
      );
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var0, String var1, int var2, int var3, int var4, boolean var5, TextLayerType var6
   ) {
      boolean var7 = var5 && MioType0674.m$$y51CWUTIXBao1QHPJsdnS6lLQb2ROvA1SOfCEXxWdvNCEPNDOQmPLNEZdwYwLBMvLUvhTMfo6kbgFGDrydB2gG816vpYmN2EQ();
      m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.textRenderer
         .draw(
            var1,
            var2,
            var3,
            var4,
            var7,
            var0.peek().getPositionMatrix(),
            MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
               .m$$UJLH76v3UN7bFSCmh7ev9frX05PfWStzZEUytaZKVIo2dfLOp5vW4GofWSdIWag6hDsZDvXVRdJS4IB262GMQKAqd7Btx7TSm()
               .m$$S9KtIHNoPVrtqIPc1xVaAusBbVCckudbNHOZEYmonH6q9kqIttDSmtCjSDidkEAgiozxElFIXTDQWQcgTg1SX96AkUvoa39VP(-1580262839),
            var6,
            0,
            15728880
         );
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var0, OrderedText var1, int var2, int var3, int var4, boolean var5
   ) {
      m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.textRenderer
         .draw(
            var1,
            var2,
            var3,
            var4,
            var5,
            var0.peek().getPositionMatrix(),
            MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
               .m$$UJLH76v3UN7bFSCmh7ev9frX05PfWStzZEUytaZKVIo2dfLOp5vW4GofWSdIWag6hDsZDvXVRdJS4IB262GMQKAqd7Btx7TSm()
               .m$$S9KtIHNoPVrtqIPc1xVaAusBbVCckudbNHOZEYmonH6q9kqIttDSmtCjSDidkEAgiozxElFIXTDQWQcgTg1SX96AkUvoa39VP(-1580262839),
            TextLayerType.NORMAL,
            0,
            15728880
         );
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var0, Identifier var1, int var2, int var3, float var4, float var5, int var6, int var7, int var8, int var9, int var10
   ) {
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var0, var1, var2, var3, var4, var5, var6, var7, var6, var7, var8, var9, var10
      );
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var0, Identifier var1, int var2, int var3, float var4, float var5, int var6, int var7, int var8, int var9, int var10, int var11, int var12
   ) {
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var0, var1, var2, var2 + var6, var3, var3 + var7, (var4 + 0.0F) / var10, (var4 + var8) / var10, (var5 + 0.0F) / var11, (var5 + var9) / var11, var12
      );
   }

   private static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var0, Identifier var1, int var2, int var3, int var4, int var5, float var6, float var7, float var8, float var9, int var10
   ) {
      RenderLayer var11 = MioType0368.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1, false);
      Matrix4f var12 = var0.peek().getPositionMatrix();
      VertexConsumer var13 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getBufferBuilders()
         .getEntityVertexConsumers()
         .getBuffer(var11);
      var13.vertex(var12, var2, var4, 0.0F).texture(var6, var8).color(var10);
      var13.vertex(var12, var2, var5, 0.0F).texture(var6, var9).color(var10);
      var13.vertex(var12, var3, var5, 0.0F).texture(var7, var9).color(var10);
      var13.vertex(var12, var3, var4, 0.0F).texture(var7, var8).color(var10);
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var0, ItemStack var1, float var2, float var3, float var4
   ) {
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var0, var1, var2, var3, var4, true);
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var0, ItemStack var1, float var2, float var3, float var4, boolean var5
   ) {
      if (!var1.isEmpty()) {
         ItemRenderState var6 = new ItemRenderState();
         OrderedRenderCommandQueueImpl var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer
            .getEntityRenderCommandQueue();
         m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getItemModelManager()
            .clearAndUpdate(
               var6,
               var1,
               ItemDisplayContext.GUI,
               m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world,
               null,
               0
            );
         byte var8 = 1;
         if (var6.isSideLit()) {
            m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer
               .getDiffuseLighting()
               .setShaderLights(Type.ITEMS_3D);
            var8 = 16;
         } else {
            m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer
               .getDiffuseLighting()
               .setShaderLights(Type.ITEMS_FLAT);
         }

         var0.push();
         var0.translate(var2 + 8.0F, var3 + 8.0F, 150.0F + var4);

         try {
            var0.scale(16.0F, -16.0F, var8);
            var6.render(var0, var7, 15728880, OverlayTexture.DEFAULT_UV, 0);
            if (var5) {
               MioType0910.m$$cu6i1rWG6Qct7qeAI3Q5diRyXunlw3oPVXDajLwSGQFBq1h3bbQdk2yOsPEPwt85PBxjp2rDnKMBjN44HGBCW0wM2mZ5Qhlvg
                  .m$$xAIpKq2CGe0lthao1l5QDgMYrcu1p6oROgELnJf3O7AOrpBVMR436RiXjTSwO6wkb08ZCEEBzGpSB9DuWtzF3vE9WgfhRNyrs();
            }
         } catch (Throwable var10) {
            throw new CrashException(CrashReport.create(var10, "Rendering item"));
         }

         var0.pop();
      }
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var0, ItemStack var1, float var2, float var3
   ) {
      if (var1.isItemBarVisible()) {
         float var4 = var2 + 2.0F;
         float var5 = var3 + 13.0F;
         var0.translate(0.0F, 0.0F, 1.0F);
         m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(
            var0, var4, var5, var4 + 13.0F, var5 + 2.0F, Color.black
         );
         m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
            var0, var4, var5, var4 + var1.getItemBarStep(), var5 + 1.0F, ColorHelper.fullAlpha(var1.getItemBarColor())
         );
         var0.translate(0.0F, 0.0F, -1.0F);
      }
   }

   public static void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
      MatrixStack var0, ItemStack var1, float var2, float var3
   ) {
      ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      float var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getRenderTickCounter()
         .getTickProgress(true);
      float var6 = var4 == null ? 0.0F : var4.getItemCooldownManager().getCooldownProgress(var1, var5);
      if (var6 > 0.0F) {
         float var7 = var3 + MathHelper.floor(16.0F * (1.0F - var6));
         float var8 = var7 + MathHelper.ceil(16.0F * var6);
         m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
            var0, var2, var7, var2 + 16.0F, var8, Integer.MAX_VALUE
         );
      }
   }

   public static void m$$pxFxgnAYmefN38FGDiI7JyXOXFHcmZyMTAhrQ62IifAyWMFVnt7xlZUyhpeRLtfplwrFsyfFWv1okdrrXWbFH2jss2GBhM1wN() {
      m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(true);
   }

   public static void m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(boolean var0) {
      m$$lJDM9iZSyhvVbJtIROVdJLiHETFfoGDR8Q3VvpjO71yxC8srjS7jY1vRSHKQKiC4PiAldZyC8zayPaAQxZSLRpNeRKlcbewIG.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
         MioType0368.m$$UhCliDRyufpTa1lrcFGR3sxFAnropgXqSmidXUwlWVrbZumX9rFP4hcK8GLegfa8hp5eVeIu8Fti7GkHWiop7vA0MsYfKOlQ9()
      );
      m$$TosklerxgYU2noKxPB1Knw5vIzJVfZqakmdPlPWfJQTSaIA5NOxe3SpTaDm9EqhafrCK1bfZ9VH6e6t56fuSxgxyWWRfb9Ab7.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
         MioType0368.m$$9Fbby8BNsLN7MALv0hdaV06CoNcJQGhuZg3UulIXM4lxioNeSxfWimStyvVwZRtePJqC8tWODkBzrlKsAF7pefZ1z6clW84zE()
      );
      m$$iq3oTHiYMHURCB9MFZGV1pEYjloZ0E709VJxr3Dc1WtrhZwywoSDTXtzG7Xtd3FTbtEw2tCmsVcvMMKiG8VPzfWyyUYKJXfjt.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
         MioType0368.m$$VKUDxLTRDzLtrlllcKZGX7fhaHDJ5X0Jp2LqXIOAmMKrOZ8AoJAqXiIn3soXIQhgNYsd43rUJdLx0jJSDOo9N3cou80RA8Oa1()
      );
      if (var0) {
         MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
            .m$$pxFxgnAYmefN38FGDiI7JyXOXFHcmZyMTAhrQ62IifAyWMFVnt7xlZUyhpeRLtfplwrFsyfFWv1okdrrXWbFH2jss2GBhM1wN();
      }
   }

   public static void m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(boolean var0) {
      m$$lJDM9iZSyhvVbJtIROVdJLiHETFfoGDR8Q3VvpjO71yxC8srjS7jY1vRSHKQKiC4PiAldZyC8zayPaAQxZSLRpNeRKlcbewIG.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
         MioType0368.m$$4rvrl5nN7nUuqJ7QZtsK2iRN0WoSQcJOrnS8lfpdvXHSoEzrCHceHUrQbgRWOBQNMDhftAzlTBNFygrgXeTYEuZiFIxJ4Ia4B()
      );
      m$$TosklerxgYU2noKxPB1Knw5vIzJVfZqakmdPlPWfJQTSaIA5NOxe3SpTaDm9EqhafrCK1bfZ9VH6e6t56fuSxgxyWWRfb9Ab7.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
         MioType0368.m$$myyOURMJdMBxGiKj73kdXOFuspJda6LGFoXAmmykbWd59abepULCbiGXWeckeyqMtU6eFp2lGGXTAIyOutXaFfEOHpkcOdVem()
      );
      if (var0) {
         MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
            .m$$pxFxgnAYmefN38FGDiI7JyXOXFHcmZyMTAhrQ62IifAyWMFVnt7xlZUyhpeRLtfplwrFsyfFWv1okdrrXWbFH2jss2GBhM1wN();
      }
   }

   public static VertexConsumer m$$AJsqMmsHUdIPgTZDP69ob1dtbi0TgRPM3oCZVISHefHIKhMRVIhv8K41EQ5pcdFVaZRe0mEJJg5vaFTP7zEEpZ8pOI0CUtCnn() {
      return m$$lJDM9iZSyhvVbJtIROVdJLiHETFfoGDR8Q3VvpjO71yxC8srjS7jY1vRSHKQKiC4PiAldZyC8zayPaAQxZSLRpNeRKlcbewIG;
   }

   public static VertexConsumer m$$9zN56PHqKrqkH3bP1MXuAaNE5KvzHtAg2PWx685zBsBwDcZzONnwZUTkrKa7cPutgOOsaHJ9eT2HJeQZS2ru76ID4YCYSWYqG() {
      return m$$TosklerxgYU2noKxPB1Knw5vIzJVfZqakmdPlPWfJQTSaIA5NOxe3SpTaDm9EqhafrCK1bfZ9VH6e6t56fuSxgxyWWRfb9Ab7;
   }

   static {
      m$$lJDM9iZSyhvVbJtIROVdJLiHETFfoGDR8Q3VvpjO71yxC8srjS7jY1vRSHKQKiC4PiAldZyC8zayPaAQxZSLRpNeRKlcbewIG.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         DrawMode.QUADS, VertexFormats.POSITION_COLOR
      );
      m$$TosklerxgYU2noKxPB1Knw5vIzJVfZqakmdPlPWfJQTSaIA5NOxe3SpTaDm9EqhafrCK1bfZ9VH6e6t56fuSxgxyWWRfb9Ab7.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         DrawMode.LINES, VertexFormats.POSITION_COLOR_NORMAL_LINE_WIDTH
      );
      m$$iq3oTHiYMHURCB9MFZGV1pEYjloZ0E709VJxr3Dc1WtrhZwywoSDTXtzG7Xtd3FTbtEw2tCmsVcvMMKiG8VPzfWyyUYKJXfjt.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         DrawMode.QUADS, VertexFormats.POSITION_COLOR
      );
   }
}

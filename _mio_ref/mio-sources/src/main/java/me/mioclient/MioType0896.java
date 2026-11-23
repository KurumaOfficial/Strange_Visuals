package me.mioclient;

import it.unimi.dsi.fastutil.chars.AbstractChar2ObjectMap;
import it.unimi.dsi.fastutil.chars.Char2ObjectOpenHashMap;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.font.FontRenderContext;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.Collection;
import javax.imageio.ImageIO;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import org.lwjgl.BufferUtils;

public class MioType0896 {
   public static final Identifier m$$uZ1t935wfe6KIt0fLXTh5Nyc7lgvulG5pbXzxQhAE8fSJcDchDU8B2aJKEV9RORsze1IFH4YWm3pFrrM2WgrVowXuaUMO0z3c = Identifier.of(
      "mio", "textures/font.png"
   );
   public static final String m$$9MK31nur5DrcIlncSiuDqHXysXdvGBSKXPXlNnsTnj3QjtvAVwV0OT8ilmQdjAef3xrZeJmggM0jLivQDglpMoXxnvCmletxS = m$$uZ1t935wfe6KIt0fLXTh5Nyc7lgvulG5pbXzxQhAE8fSJcDchDU8B2aJKEV9RORsze1IFH4YWm3pFrrM2WgrVowXuaUMO0z3c.toTranslationKey();
   private static final String m$$uDpO5BPDnO4LINlqZHnhh49x4T2Tm5gj7K5MopdViUOl0LMAfQX61wmvvnpFuBrLIowxeIYQ5m14wQdbmHKO9DE6fH502sObF = "Dialog";
   public static final int m$$Igind6BEQ8dpYL1D27qmVtYmc1oQPjQt0tiYfQkB4B3aU1ru6wpKZaulPbi7duO4eVymBxCitKQvphCUceXYxjuzeiZdliV2S = 2;
   public static final int m$$TjRU6mH9u2kWIFGjJRpsiohY6japyYSuvXHFIZjwmBsXq174PYgwgzsJ6V65DR5mG3yHc8tgAzigr3K4XB7G5a5U7abUYJwAT = 2;
   public static final float m$$B6Ha81MabHZHuWZ8YEwjQAIctSZjHsu98GHxrKzxsRl1tFQBreHeLVtLEmdgLb7l4aH8hbJIgACi9eSgH8lA3KU2NnHuLltQk = 0.25F;
   private final AbstractChar2ObjectMap m$$ZsJCthAjmMqx4nrNQ41bIXqNVBQtjqTRX65jEeAi83OseOynNmIJVxcVEDyJXZeLdk891JQGsGYiELYkdsDQvMYKkfoUZpxSN = new Char2ObjectOpenHashMap();
   private final Font m$$uMUAsgQIpg8HzGnER8GRB8CrPl4erIv3GKizvU6xynfoPTb7IfZSKxe3cxNhGMzkJgj2Z77OQ2tsAOU510H35iVo4xkI783Qp;
   private int m$$rfTSquMPT9gca1mSs3dULtFBfnxXTlgpscoovsGNXNIs25u2SqsyLyBe0S58Mhvo3oA4lFULh020CWJ7NdF7JXCfOEixR6V7c = -1;
   private int m$$NWTmdmtURRXgfrywV7NorbDNqRaPOukZgFhYoApliYkApwiOIf7V1RjiKLI3vgK5H3cIT6LJhNLV7TcIGSdPheG6wNP4FflF2 = -1;
   private static int protectionSeed = 1406773184;

   public MioType0896(Font var1) {
      this.m$$uMUAsgQIpg8HzGnER8GRB8CrPl4erIv3GKizvU6xynfoPTb7IfZSKxe3cxNhGMzkJgj2Z77OQ2tsAOU510H35iVo4xkI783Qp = var1;
   }

   public void m$$n7eJQzT9Tjiv97G8HEqp7XcBFgWcHLhkVRcp5Dvj2LXon24cDvUO1qXi9ynfbfUXb2REr2VGi321Phg88SYx9FgMK2qR5DTdI(int var1) {
      this.m$$ZsJCthAjmMqx4nrNQ41bIXqNVBQtjqTRX65jEeAi83OseOynNmIJVxcVEDyJXZeLdk891JQGsGYiELYkdsDQvMYKkfoUZpxSN.clear();
      MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh
         .getTextureManager()
         .destroyTexture(m$$uZ1t935wfe6KIt0fLXTh5Nyc7lgvulG5pbXzxQhAE8fSJcDchDU8B2aJKEV9RORsze1IFH4YWm3pFrrM2WgrVowXuaUMO0z3c);
   }

   public void m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(Collection var1, int var2) {
      this.m$$NWTmdmtURRXgfrywV7NorbDNqRaPOukZgFhYoApliYkApwiOIf7V1RjiKLI3vgK5H3cIT6LJhNLV7TcIGSdPheG6wNP4FflF2 = m$$mKQipGVbNY9l5MVidAlDYbkqeZ9b0rOzB9QhAhmInAGLzu45r8kLfOjfjzjTftASYtFu9nfij13KL4FFRcQwi5HiS9pVdXi3y(
         this.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var1),
         Integer.reverse(((Integer.reverseBytes(1107735322) ^ var2 - 37) + 43 << 16 | (Integer.reverseBytes(1107735322) ^ var2 - 37) + 43 >>> 16) ^ 1406773225)
            - 37,
         (
               (((-422096063 ^ protectionSeed + var2) >>> 7 | (-422096063 ^ protectionSeed + var2) << 25) ^ var2) >>> 3
                  | (((-422096063 ^ protectionSeed + var2) >>> 7 | (-422096063 ^ protectionSeed + var2) << 25) ^ var2) << 29
            )
            ^ protectionSeed
      );
      BufferedImage var3 = new BufferedImage(1, 1, (-16355420 ^ protectionSeed & var2) - (protectionSeed ^ var2) ^ (protectionSeed | var2));
      Graphics2D var4 = var3.createGraphics();
      var4.setFont(this.m$$uMUAsgQIpg8HzGnER8GRB8CrPl4erIv3GKizvU6xynfoPTb7IfZSKxe3cxNhGMzkJgj2Z77OQ2tsAOU510H35iVo4xkI783Qp);
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4);
      FontMetrics var5 = var4.getFontMetrics();
      int var6 = 0;
      int var7 = 0;
      int var8 = 0;

      for (char var10 : ((java.util.Collection<java.lang.Character>) (java.util.Collection) (var1))) {
         Rectangle2D var11 = var5.getStringBounds(Character.toString(var10), var4);
         int var12 = m$$mKQipGVbNY9l5MVidAlDYbkqeZ9b0rOzB9QhAhmInAGLzu45r8kLfOjfjzjTftASYtFu9nfij13KL4FFRcQwi5HiS9pVdXi3y(
            var11.getBounds().width + (Integer.reverse((1153351868 ^ var2 << 3) + 5495207 ^ var2) - protectionSeed),
            (374129536 + (~var2 & protectionSeed) ^ var2 >>> 3) - 1332125440,
            ((-714947535 + var2 >>> 5 | -714947535 + var2 << 27) ^ var2 >>> 8) - protectionSeed
         );
         int var13 = m$$mKQipGVbNY9l5MVidAlDYbkqeZ9b0rOzB9QhAhmInAGLzu45r8kLfOjfjzjTftASYtFu9nfij13KL4FFRcQwi5HiS9pVdXi3y(
            var11.getBounds().height,
            Integer.reverse(
                  ((Integer.reverseBytes(1107735322) ^ var2 - 37) + 43 << 16 | (Integer.reverseBytes(1107735322) ^ var2 - 37) + 43 >>> 16) ^ 1406773225
               )
               - 37,
            (-711067582 + (~var2 & protectionSeed) ^ var2 >>> 3) - 1332125440
         );
         if (var7 + var12 >= this.m$$NWTmdmtURRXgfrywV7NorbDNqRaPOukZgFhYoApliYkApwiOIf7V1RjiKLI3vgK5H3cIT6LJhNLV7TcIGSdPheG6wNP4FflF2) {
            var7 = 0;
            var8 += var6 + (472666953 - (-1406773185 | var2) ^ var2 >>> 1);
            var6 = 0;
         }

         int var14 = var7;
         int var15 = var8;
         if (var13 > this.m$$rfTSquMPT9gca1mSs3dULtFBfnxXTlgpscoovsGNXNIs25u2SqsyLyBe0S58Mhvo3oA4lFULh020CWJ7NdF7JXCfOEixR6V7c) {
            this.m$$rfTSquMPT9gca1mSs3dULtFBfnxXTlgpscoovsGNXNIs25u2SqsyLyBe0S58Mhvo3oA4lFULh020CWJ7NdF7JXCfOEixR6V7c = var13;
         }

         if (var13 > var6) {
            var6 = var13;
         }

         var7 += var12;
         MioType0896.MioType0898 var16 = new MioType0896.MioType0898(
            (float)var14 / this.m$$NWTmdmtURRXgfrywV7NorbDNqRaPOukZgFhYoApliYkApwiOIf7V1RjiKLI3vgK5H3cIT6LJhNLV7TcIGSdPheG6wNP4FflF2,
            (float)var15 / this.m$$NWTmdmtURRXgfrywV7NorbDNqRaPOukZgFhYoApliYkApwiOIf7V1RjiKLI3vgK5H3cIT6LJhNLV7TcIGSdPheG6wNP4FflF2
         );
         MioType0896.MioType0898 var17 = new MioType0896.MioType0898(
            (float)(var14 + var12) / this.m$$NWTmdmtURRXgfrywV7NorbDNqRaPOukZgFhYoApliYkApwiOIf7V1RjiKLI3vgK5H3cIT6LJhNLV7TcIGSdPheG6wNP4FflF2,
            (float)(var15 + var13) / this.m$$NWTmdmtURRXgfrywV7NorbDNqRaPOukZgFhYoApliYkApwiOIf7V1RjiKLI3vgK5H3cIT6LJhNLV7TcIGSdPheG6wNP4FflF2
         );
         this.m$$ZsJCthAjmMqx4nrNQ41bIXqNVBQtjqTRX65jEeAi83OseOynNmIJVxcVEDyJXZeLdk891JQGsGYiELYkdsDQvMYKkfoUZpxSN
            .put(var10, new MioType0896.MioType0897(var14, var15, var12, var13, var16, var17));
      }

      if ("Dialog".equals(this.m$$uMUAsgQIpg8HzGnER8GRB8CrPl4erIv3GKizvU6xynfoPTb7IfZSKxe3cxNhGMzkJgj2Z77OQ2tsAOU510H35iVo4xkI783Qp.getFamily())) {
         this.m$$rfTSquMPT9gca1mSs3dULtFBfnxXTlgpscoovsGNXNIs25u2SqsyLyBe0S58Mhvo3oA4lFULh020CWJ7NdF7JXCfOEixR6V7c = this.m$$rfTSquMPT9gca1mSs3dULtFBfnxXTlgpscoovsGNXNIs25u2SqsyLyBe0S58Mhvo3oA4lFULh020CWJ7NdF7JXCfOEixR6V7c
            - ((374129536 + (~var2 & protectionSeed) ^ var2 >>> 3) - 1332125440);
      }

      var4.dispose();
   }

   private int m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(Collection var1) {
      double var2 = -1.0;
      double var4 = -1.0;
      AffineTransform var6 = new AffineTransform();
      FontRenderContext var7 = new FontRenderContext(var6, true, true);

      for (char var9 : ((java.util.Collection<java.lang.Character>) (java.util.Collection) (var1))) {
         Rectangle2D var10 = this.m$$uMUAsgQIpg8HzGnER8GRB8CrPl4erIv3GKizvU6xynfoPTb7IfZSKxe3cxNhGMzkJgj2Z77OQ2tsAOU510H35iVo4xkI783Qp
            .getStringBounds(Character.toString(var9), var7);
         if (var2 < var10.getWidth()) {
            var2 = var10.getWidth();
         }

         if (var4 < var10.getHeight()) {
            var4 = var10.getHeight();
         }
      }

      var2 += 8.0;
      var4 += 4.0;
      return (int)Math.ceil(
            Math.max(Math.ceil(Math.sqrt(var2 * var2 * var1.size()) / var2), Math.ceil(Math.sqrt(var4 * var4 * var1.size()) / var4)) * Math.max(var2, var4)
         )
         + 1;
   }

   private BufferedImage m$$Qn5vdy8a2h7YVHyEyzlGwRzIKJqYSv3ag9UDfGEgb20AGjdqNxpDrSZQqO0BFePtvTuYFfwYZrF2x6CdbMdCS3KzCq9xUz1VW(int var1, int var2) {
      int var3 = 1 << var1;
      int var4 = this.m$$NWTmdmtURRXgfrywV7NorbDNqRaPOukZgFhYoApliYkApwiOIf7V1RjiKLI3vgK5H3cIT6LJhNLV7TcIGSdPheG6wNP4FflF2 / var3;
      BufferedImage var5 = new BufferedImage(
         var4, var4, ((-1740385764 - (protectionSeed ^ var2) ^ var2 + 31) >>> 13 | (-1740385764 - (protectionSeed ^ var2) ^ var2 + 31) << 19) ^ 1406773201
      );
      Graphics2D var6 = var5.createGraphics();
      Font var7 = var1 == 0
         ? this.m$$uMUAsgQIpg8HzGnER8GRB8CrPl4erIv3GKizvU6xynfoPTb7IfZSKxe3cxNhGMzkJgj2Z77OQ2tsAOU510H35iVo4xkI783Qp
         : this.m$$uMUAsgQIpg8HzGnER8GRB8CrPl4erIv3GKizvU6xynfoPTb7IfZSKxe3cxNhGMzkJgj2Z77OQ2tsAOU510H35iVo4xkI783Qp
            .deriveFont(this.m$$uMUAsgQIpg8HzGnER8GRB8CrPl4erIv3GKizvU6xynfoPTb7IfZSKxe3cxNhGMzkJgj2Z77OQ2tsAOU510H35iVo4xkI783Qp.getSize2D() / var3);
      var6.setFont(var7);
      var6.setColor(
         new Color(
            (((1985323894 ^ var2 + 8) + 18 >>> 18 | (1985323894 ^ var2 + 8) + 18 << 14) ^ protectionSeed) - 8,
            ((-1097773249 - (((protectionSeed ^ var2) & 0xFF) << 2) ^ var2) - (((protectionSeed ^ var2) & 0xFF) << 1) ^ protectionSeed)
               - ((protectionSeed ^ var2) & 0xFF),
            (1720761050 - (protectionSeed & ~var2) ^ ~var2) - (protectionSeed & var2),
            0
         )
      );
      var6.fillRect(0, 0, var4, var4);
      var6.setColor(Color.white);
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6);
      FontMetrics var8 = var6.getFontMetrics();
      int var9 = Math.max(1, ((16777728 + (var2 & 3) ^ 512) - (var2 & 65536) ^ 16777216) / var3);

      for (char var11 : this.m$$ZsJCthAjmMqx4nrNQ41bIXqNVBQtjqTRX65jEeAi83OseOynNmIJVxcVEDyJXZeLdk891JQGsGYiELYkdsDQvMYKkfoUZpxSN.keySet()) {
         MioType0896.MioType0897 var12 = (MioType0896.MioType0897)this.m$$ZsJCthAjmMqx4nrNQ41bIXqNVBQtjqTRX65jEeAi83OseOynNmIJVxcVEDyJXZeLdk891JQGsGYiELYkdsDQvMYKkfoUZpxSN
            .get(var11);
         int var13 = var12.a() / var3;
         int var14 = var12.b() / var3;
         var6.drawString(Character.toString(var11), var13 + var9, var14 + var8.getAscent());
      }

      var5.flush();
      var6.dispose();
      return var5;
   }

   private static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Graphics2D var0) {
      var0.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
      var0.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
      var0.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
   }

   private static int m$$mKQipGVbNY9l5MVidAlDYbkqeZ9b0rOzB9QhAhmInAGLzu45r8kLfOjfjzjTftASYtFu9nfij13KL4FFRcQwi5HiS9pVdXi3y(int var0, int var1, int var2) {
      int var3 = var0 % var1;
      return var3 == 0 ? var0 : var0 + (var1 - var3);
   }

   public void m$$mklFS81CrmayhtTQQGxIh7ozdVjlrKvygF9wP9H4IElXrNbQIM1QGKDUHR5u3kws2VtO5fz6sHXoTSpUHZb2SzEWxvPPkLdOD(int var1) {
      try {
         NativeImage[] var2 = new NativeImage[Integer.reverse((-1953587740 ^ var1 << 3) + 5495207 ^ var1) - protectionSeed];

         for (int var3 = 0;
            var3
               < (
                  Integer.reverseBytes(
                        ((-1849779523 + (protectionSeed - var1) >>> 6 | -1849779523 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1
                     )
                     ^ protectionSeed
               );
            var3++
         ) {
            var2[var3] = m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               this.m$$Qn5vdy8a2h7YVHyEyzlGwRzIKJqYSv3ag9UDfGEgb20AGjdqNxpDrSZQqO0BFePtvTuYFfwYZrF2x6CdbMdCS3KzCq9xUz1VW(
                  var3,
                  Integer.reverseBytes(
                        ((-1733267193 + (protectionSeed - var1) >>> 6 | -1733267193 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1
                     )
                     ^ protectionSeed
               )
            );
         }

         MioType0119 var5 = new MioType0119(() -> m$$9MK31nur5DrcIlncSiuDqHXysXdvGBSKXPXlNnsTnj3QjtvAVwV0OT8ilmQdjAef3xrZeJmggM0jLivQDglpMoXxnvCmletxS, var2);
         MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh
            .getTextureManager()
            .registerTexture(m$$uZ1t935wfe6KIt0fLXTh5Nyc7lgvulG5pbXzxQhAE8fSJcDchDU8B2aJKEV9RORsze1IFH4YWm3pFrrM2WgrVowXuaUMO0z3c, var5);
      } catch (Exception var4) {
         throw new RuntimeException(var4);
      }
   }

   private static NativeImage m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(BufferedImage var0) {
      try {

      ByteArrayOutputStream var1 = new ByteArrayOutputStream();
      ImageIO.write(var0, "png", var1);
      byte[] var2 = var1.toByteArray();
      ByteBuffer var3 = BufferUtils.createByteBuffer(var2.length).put(var2);
      var3.flip();
      return NativeImage.read(var3);
   
      } catch (Throwable $sourceException26) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException26);
      }
}

   public float m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var1, VertexConsumer var2, char var3, float var4, float var5, int var6
   ) {
      MioType0896.MioType0897 var7 = (MioType0896.MioType0897)this.m$$ZsJCthAjmMqx4nrNQ41bIXqNVBQtjqTRX65jEeAi83OseOynNmIJVxcVEDyJXZeLdk891JQGsGYiELYkdsDQvMYKkfoUZpxSN
         .get(var3);
      if (var7 == null) {
         return 0.0F;
      }

      float var8 = MioType0674.m$$2dtYEbAyGhz2JPc76TJ5smkwEBWPY8olBBczAKcZTBR5qWUdAs2xTNEgaMisyn4mfE0VuscMEGycC5D0Hs7KqyN2MqSEld0Ag();
      float var9 = var7.c;
      float var10 = var7.d;
      var2.vertex(var1.peek(), var4, var5 + var10, var8).color(var6).texture(var7.e().a(), var7.f().b());
      var2.vertex(var1.peek(), var4 + var9, var5 + var10, var8).color(var6).texture(var7.f().a(), var7.f().b());
      var2.vertex(var1.peek(), var4 + var9, var5, var8).color(var6).texture(var7.f().a(), var7.e().b());
      var2.vertex(var1.peek(), var4, var5, var8).color(var6).texture(var7.e().a(), var7.e().b());
      return var9 - 8.0F;
   }

   public float m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(char var1, int var2) {
      int lookup = var1;
      if (!this.m$$ZsJCthAjmMqx4nrNQ41bIXqNVBQtjqTRX65jEeAi83OseOynNmIJVxcVEDyJXZeLdk891JQGsGYiELYkdsDQvMYKkfoUZpxSN.containsKey((char)var1)) {
         lookup = (
               (((21019505 ^ protectionSeed + var2) >>> 7 | (21019505 ^ protectionSeed + var2) << 25) ^ var2) >>> 3
                  | (((21019505 ^ protectionSeed + var2) >>> 7 | (21019505 ^ protectionSeed + var2) << 25) ^ var2) << 29
            )
            ^ protectionSeed;
      }

      return ((MioType0896.MioType0897)this.m$$ZsJCthAjmMqx4nrNQ41bIXqNVBQtjqTRX65jEeAi83OseOynNmIJVxcVEDyJXZeLdk891JQGsGYiELYkdsDQvMYKkfoUZpxSN
            .get((char)lookup))
         .c;
   }

   public int m$$rQ5JEVWl4Q2tCMkXGFsQcuF4Cqcksx5GPnufiNH35B8wBXTcZBLy0ESWUtPG3iete4gADFMrLmC90RBUKzFNiM43J4SPQ2vll(int var1) {
      return this.m$$rfTSquMPT9gca1mSs3dULtFBfnxXTlgpscoovsGNXNIs25u2SqsyLyBe0S58Mhvo3oA4lFULh020CWJ7NdF7JXCfOEixR6V7c;
   }

   record MioType0897(int a, int b, int c, int d, MioType0896.MioType0898 e, MioType0896.MioType0898 f) {
   }

   record MioType0898(float a, float b) {
   }
}

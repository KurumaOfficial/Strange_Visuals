package me.mioclient;

import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import it.unimi.dsi.fastutil.chars.Char2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.chars.CharArraySet;
import java.awt.Font;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.OrderedText;
import net.minecraft.util.Formatting;

public class MioType1540 {
   private static final Map m$$YgLYRipyzEL7KsxaBAtTTrtTl8hnxw3Pm4LNVOcy872O599HSZlLQ4EdEPuqW1bWRKRFDC3koI8J45wQiPzsdJNFVXaJ33jQi = new Char2ObjectOpenHashMap();
   private static FontsModule m$$j6eqfOUfntMw0Q6OoCP30cAdZOgeftXEoX3Of5M0D4pOzJpjjdjHlyhCnbqAhbVLe9NAjCagxyOhKFsZdotVJfuCLc48z2THk;
   protected static final MioType0138 m$$IMwEG0KHM5s6dzRsAocuBzHGjkjddel3HS8hJVoUFHhpBVEtK8xkT3rQeQYcyKGZDoewD4EThkJJruIJOxGsdt1ldHBc72yH3 = MioType0138.m$$nvMAzHrDijcjtOftd020NQs0DiYXIc4d2i2DKPvMULn28m9oQCNqKh8rk2agcfrTpdW8MLLZmsNcfXpSnPjswOUEyribPz6dn();
   private static final BufferAllocator m$$R5lGCEwSeF6GVeRUC3VAHdJD9tAKL5pdkdDNsyQt8IyE15CycvIeY2RbSlr06zuN0GasXgvs3tACCdjtqa3mSJvtnnU8tWVp9 = new BufferAllocator(
      2048
   );
   private static final Immediate m$$EFLUcrSqieAv8PXjZc9EZ8el5RgERlgglmfHaSypCCjsn0TN1Nz0Kl8pimznfa5evHUcosdQ6OTaz30jeawLukTYJlb6DF8di = VertexConsumerProvider.immediate(
      m$$R5lGCEwSeF6GVeRUC3VAHdJD9tAKL5pdkdDNsyQt8IyE15CycvIeY2RbSlr06zuN0GasXgvs3tACCdjtqa3mSJvtnnU8tWVp9
   );
   private static RenderLayer m$$ccBSNDIC1oqW3jmBjT3Fadx1a6GtcB4DrEZyoysUDcnU1FZNi6pFiXBhy14cZOnQr1jhwk76r6piZmgHGwPcAMm0Zb1SxpPrQ;
   private static final VertexConsumerProvider m$$ij0VR0AsdyflnyVnrIxEuteMrw2GQWsWoGVqjpJyxrFAzrMX8iJlBirT9cAbRTAjWoEKKmRgnFloRgDNTDQpopEm0z4s3Lcfb = var0 -> {
      if (m$$ccBSNDIC1oqW3jmBjT3Fadx1a6GtcB4DrEZyoysUDcnU1FZNi6pFiXBhy14cZOnQr1jhwk76r6piZmgHGwPcAMm0Zb1SxpPrQ != null
         && m$$ccBSNDIC1oqW3jmBjT3Fadx1a6GtcB4DrEZyoysUDcnU1FZNi6pFiXBhy14cZOnQr1jhwk76r6piZmgHGwPcAMm0Zb1SxpPrQ != var0) {
         MioType0235.m$$pxFxgnAYmefN38FGDiI7JyXOXFHcmZyMTAhrQ62IifAyWMFVnt7xlZUyhpeRLtfplwrFsyfFWv1okdrrXWbFH2jss2GBhM1wN();
      }

      return m$$EFLUcrSqieAv8PXjZc9EZ8el5RgERlgglmfHaSypCCjsn0TN1Nz0Kl8pimznfa5evHUcosdQ6OTaz30jeawLukTYJlb6DF8di.getBuffer(var0);
   };
   private final MioType1333 m$$YXdKgpfxCMxjk4pRDTlXDSa7Wt92r2f1X9VY5g364Dj1mxkhRRnlw8dt9lBsckUd4oAXL7CRcuXNx0EKV34P6Fcu6XB7RAXcu = new MioType1333(this);
   private final MioType0896 m$$PLKHUEGZPOrTvlszVWbUsDdOMT0nXnvJCbeZ7SxpKkdC12cgd8tYjlf31lREK2AqsBeeUjuLoldDpQp9g2r67sLxulIfmoIKW;
   private float m$$0w8DKt8TecUxjt9rU5mgaQytxDD9rc98kbtOdgospt4qBEqkzWVWajYPpPJCY9ztSI5nYWTB8zJt7ufNwnWjE0AYoP7npgQNt;
   private float m$$QmuKhdcA9BI8HFRJzMNjIMkAmSgPQT4TgsKRhH7N2PRZvzNImiifdrxaJQWG767j47Bpk58qCy8kzOONCKZMrbAxJ1sByhMyQ;
   private static int protectionSeed = -1563889337;

   public MioType1540(MioType0896 var1) {
      this.m$$PLKHUEGZPOrTvlszVWbUsDdOMT0nXnvJCbeZ7SxpKkdC12cgd8tYjlf31lREK2AqsBeeUjuLoldDpQp9g2r67sLxulIfmoIKW = var1;
   }

   public static MioType1540 m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      String var0, int var1, MioEnum1169 var2, Set var3
   ) {
      CharArraySet var4 = new CharArraySet(
         m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var3, 1304043505)
      );

      for (MioEnum0333 var6 : ((java.util.Set<me.mioclient.MioEnum0333>) (java.util.Set) (var3))) {
         var6.m$$qlGLVsIAvU85NMPhdX6bqNSgejVDCMaF3aVxbrRNwAJ1jxmGPVP7y7PH87GzCmEjRTjxL6897HocMghIlLBoDXgJ7iLTJK0Pw()
            .m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var4);
      }
      MioType0896 var7 = switch (MioTypeEnumSwitches6.m$$Q1tDYGSSaP0rS6HnhtrMZ0ctz3EzxsjOd8uuHt38bdbELW9jerlQt9oc6PobR1Y19fZ2o8Ea8oLNrxCl2Jxj9RCYXtXK5YK5D[var2.ordinal()]) {
         case 1 -> new MioType0896(new Font(var0, 0, var1));
         case 2 -> new MioType0896(new Font(var0, 1, var1));
         case 3 -> new MioType0896(new Font(var0, 2, var1));
         case 4 -> new MioType0896(new Font(var0, 3, var1));
         default -> throw new MatchException(null, null);
      };
      var7.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(var4, -1118129647);
      var7.m$$mklFS81CrmayhtTQQGxIh7ozdVjlrKvygF9wP9H4IElXrNbQIM1QGKDUHR5u3kws2VtO5fz6sHXoTSpUHZb2SzEWxvPPkLdOD(-2013031143);
      return new MioType1540(var7);
   }

   public int m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
      MatrixStack var1, String var2, float var3, float var4, int var5
   ) {
      return this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var2, var3, var4, var5, true);
   }

   public int m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var1, String var2, double var3, double var5, int var7
   ) {
      return this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var1, var2, (float)var3, (float)var5, var7, true
      );
   }

   public int m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
      MatrixStack var1, String var2, float var3, float var4, int var5, int var6
   ) {
      return this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var2, var3, var4, var5, false);
   }

   public int m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
      MatrixStack var1, String var2, double var3, double var5, int var7
   ) {
      return this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var1, var2, (float)var3, (float)var5, var7, false
      );
   }

   public int m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
      MatrixStack var1, String var2, double var3, double var5, int var7, int var8
   ) {
      return this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var1,
         var2,
         (float)var3 - this.m$$PSivWM9N49gB1bIhNzK0BDMUuvIeap3UEWyiwbdtqqHthcJFTpLcsPEyZgWwLYDfOEbAJ6LBoZTPV1uP7CcpqeKz5JOI9z3SE(var2, -15686490) / 2.0F,
         (float)var5,
         var7,
         false
      );
   }

   public int m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
      MatrixStack var1, String var2, double var3, double var5, int var7, int var8
   ) {
      return this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var1,
         var2,
         (float)var3 - this.m$$PSivWM9N49gB1bIhNzK0BDMUuvIeap3UEWyiwbdtqqHthcJFTpLcsPEyZgWwLYDfOEbAJ6LBoZTPV1uP7CcpqeKz5JOI9z3SE(var2, -15686490) / 2.0F,
         (float)var5,
         var7,
         true
      );
   }

   public int m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var1, OrderedText var2, float var3, float var4, int var5, boolean var6
   ) {
      int var9;
      if (var6) {
         MioType0614 var8 = new MioType0614(
            var1, var5, 0.25F, this.m$$PLKHUEGZPOrTvlszVWbUsDdOMT0nXnvJCbeZ7SxpKkdC12cgd8tYjlf31lREK2AqsBeeUjuLoldDpQp9g2r67sLxulIfmoIKW
         );
         var9 = var8.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var2,
            var3 + MioType0674.m$$9N13suhgufr7RODTgVEFrvMDnOrak2sg5owfeXMrc37KkcgPQLkldJKgCOtb2i6fk1f9GTKX0LR2FmASz6BXnToabi2qZbnKz(),
            var4 + MioType0674.m$$9N13suhgufr7RODTgVEFrvMDnOrak2sg5owfeXMrc37KkcgPQLkldJKgCOtb2i6fk1f9GTKX0LR2FmASz6BXnToabi2qZbnKz()
         );
         var8 = new MioType0614(var1, var5, 1.0F, this.m$$PLKHUEGZPOrTvlszVWbUsDdOMT0nXnvJCbeZ7SxpKkdC12cgd8tYjlf31lREK2AqsBeeUjuLoldDpQp9g2r67sLxulIfmoIKW);
         var9 = Math.max(var9, var8.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2, var3, var4));
      } else {
         MioType0614 var11 = new MioType0614(
            var1, var5, 1.0F, this.m$$PLKHUEGZPOrTvlszVWbUsDdOMT0nXnvJCbeZ7SxpKkdC12cgd8tYjlf31lREK2AqsBeeUjuLoldDpQp9g2r67sLxulIfmoIKW
         );
         var9 = var11.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2, var3, var4);
      }

      return var9;
   }

   public int m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var1, String var2, float var3, float var4, int var5, boolean var6
   ) {
      int var8;
      if (var6) {
         var8 = this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
            var1,
            var2,
            var3 + MioType0674.m$$9N13suhgufr7RODTgVEFrvMDnOrak2sg5owfeXMrc37KkcgPQLkldJKgCOtb2i6fk1f9GTKX0LR2FmASz6BXnToabi2qZbnKz(),
            var4 + MioType0674.m$$9N13suhgufr7RODTgVEFrvMDnOrak2sg5owfeXMrc37KkcgPQLkldJKgCOtb2i6fk1f9GTKX0LR2FmASz6BXnToabi2qZbnKz(),
            var5,
            true
         );
         var8 = Math.max(
            var8,
            this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1, var2, var3, var4, var5, false)
         );
      } else {
         var8 = this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1, var2, var3, var4, var5, false);
      }

      return var8;
   }

   private int m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
      MatrixStack var1, String var2, float var3, float var4, int var5, boolean var6
   ) {
      if (var2 == null) {
         return 0;
      }

      if ((var5 & -67108864) == 0) {
         var5 |= -16777216;
      }

      if (var6) {
         var5 = (var5 & 16579836) >> 2 | var5 & 0xFF000000;
      }

      this.m$$0w8DKt8TecUxjt9rU5mgaQytxDD9rc98kbtOdgospt4qBEqkzWVWajYPpPJCY9ztSI5nYWTB8zJt7ufNwnWjE0AYoP7npgQNt = var3 * 2.0F;
      this.m$$QmuKhdcA9BI8HFRJzMNjIMkAmSgPQT4TgsKRhH7N2PRZvzNImiifdrxaJQWG767j47Bpk58qCy8kzOONCKZMrbAxJ1sByhMyQ = var4 * 2.0F;
      this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var2, var6, var5);
      return (int)(this.m$$0w8DKt8TecUxjt9rU5mgaQytxDD9rc98kbtOdgospt4qBEqkzWVWajYPpPJCY9ztSI5nYWTB8zJt7ufNwnWjE0AYoP7npgQNt / 4.0F);
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var1, String var2, boolean var3, int var4
   ) {
      int var5 = var4;
      var1.push();
      var1.translate(
         MioType0674.m$$7zVRJWKyFvGN03MBcjyzPRaZitaUftvB53Ko0nGvfdq6i954unHLtZJ1fugLcSPUDsoc6mU48UBXMTEyiaHIJHDxBNAiIJ18Z(),
         MioType0674.m$$f7WdYweqfYNY6F8xWxON85AzRbMIM6F3YeajNckb0j4JFDvKhebCRxLzIXn6bS3ERcBxcGtdDLX1tyu72uQfj1EarVLlSUszK(),
         0.0F
      );
      var1.scale(0.25F, 0.25F, 1.0F);
      if (!m$$IMwEG0KHM5s6dzRsAocuBzHGjkjddel3HS8hJVoUFHhpBVEtK8xkT3rQeQYcyKGZDoewD4EThkJJruIJOxGsdt1ldHBc72yH3.m$$YwhiJX2Iqmwa6o90Iqjrp3LXppqVR2lMFffZfg2HEYDQfRB1arbOLErlisPqgi28xpuLVlZyZIfavQT5mvAoBi2KNreNIZhWe()
         )
       {
         m$$IMwEG0KHM5s6dzRsAocuBzHGjkjddel3HS8hJVoUFHhpBVEtK8xkT3rQeQYcyKGZDoewD4EThkJJruIJOxGsdt1ldHBc72yH3.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
            DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR
         );
      }

      boolean var6 = false;

      for (char var10 : var2.toCharArray()) {
         if (var6) {
            var6 = false;
            Formatting var11 = (Formatting)m$$YgLYRipyzEL7KsxaBAtTTrtTl8hnxw3Pm4LNVOcy872O599HSZlLQ4EdEPuqW1bWRKRFDC3koI8J45wQiPzsdJNFVXaJ33jQi.get(
               Character.toLowerCase(var10)
            );
            if (var11 == null || var11 == Formatting.RESET) {
               var5 = var4;
            } else if (var11.getColorValue() != null) {
               var5 = var11.getColorValue();
            }
         } else if (var10 == 167) {
            var6 = true;
         } else {
            float var12 = this.m$$PLKHUEGZPOrTvlszVWbUsDdOMT0nXnvJCbeZ7SxpKkdC12cgd8tYjlf31lREK2AqsBeeUjuLoldDpQp9g2r67sLxulIfmoIKW
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                  var1,
                  m$$IMwEG0KHM5s6dzRsAocuBzHGjkjddel3HS8hJVoUFHhpBVEtK8xkT3rQeQYcyKGZDoewD4EThkJJruIJOxGsdt1ldHBc72yH3,
                  var10,
                  this.m$$0w8DKt8TecUxjt9rU5mgaQytxDD9rc98kbtOdgospt4qBEqkzWVWajYPpPJCY9ztSI5nYWTB8zJt7ufNwnWjE0AYoP7npgQNt,
                  this.m$$QmuKhdcA9BI8HFRJzMNjIMkAmSgPQT4TgsKRhH7N2PRZvzNImiifdrxaJQWG767j47Bpk58qCy8kzOONCKZMrbAxJ1sByhMyQ,
                  var5
               );
            this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var12, this.m$$PLKHUEGZPOrTvlszVWbUsDdOMT0nXnvJCbeZ7SxpKkdC12cgd8tYjlf31lREK2AqsBeeUjuLoldDpQp9g2r67sLxulIfmoIKW
            );
         }
      }

      var1.pop();
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(float var1, MioType0896 var2) {
      this.m$$0w8DKt8TecUxjt9rU5mgaQytxDD9rc98kbtOdgospt4qBEqkzWVWajYPpPJCY9ztSI5nYWTB8zJt7ufNwnWjE0AYoP7npgQNt += var1;
   }

   private MioType0896 m$$ocI9x6O8n01CM2OwvK6sKfaGP0tUVj8nSZS6lBsvMhDOqQCmGzUArffky7MVhtvA9zYAnZG5Th2Yk06oF6kYSiCa1Y5zitZWK(int var1) {
      return this.m$$PLKHUEGZPOrTvlszVWbUsDdOMT0nXnvJCbeZ7SxpKkdC12cgd8tYjlf31lREK2AqsBeeUjuLoldDpQp9g2r67sLxulIfmoIKW;
   }

   public int m$$9R952OeassWr6Xu3lKdrBugF5mMJEBL3goi4PEhImElLPc29tdXNTfXT6Ex30P19yrgCPvpq4hPFQ6bmYfvc19iVyOmwDERv4(int var1) {
      return (int)(
         this.m$$PLKHUEGZPOrTvlszVWbUsDdOMT0nXnvJCbeZ7SxpKkdC12cgd8tYjlf31lREK2AqsBeeUjuLoldDpQp9g2r67sLxulIfmoIKW
               .m$$rQ5JEVWl4Q2tCMkXGFsQcuF4Cqcksx5GPnufiNH35B8wBXTcZBLy0ESWUtPG3iete4gADFMrLmC90RBUKzFNiM43J4SPQ2vll(
                  (-1058553069 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1)
               )
            * Float.intBitsToFloat(
               ((1056537519 + (protectionSeed ^ var1) ^ 24) >>> 10 | (1056537519 + (protectionSeed ^ var1) ^ 24) << 22) - (var1 << 18) ^ 42673093
            )
      );
   }

   public int m$$PSivWM9N49gB1bIhNzK0BDMUuvIeap3UEWyiwbdtqqHthcJFTpLcsPEyZgWwLYDfOEbAJ6LBoZTPV1uP7CcpqeKz5JOI9z3SE(String var1, int var2) {
      if (var1 == null) {
         return 0;
      }

      int var3 = 0;
      boolean var4 = false;
      MioType0896 var5 = this.m$$ocI9x6O8n01CM2OwvK6sKfaGP0tUVj8nSZS6lBsvMhDOqQCmGzUArffky7MVhtvA9zYAnZG5Th2Yk06oF6kYSiCa1Y5zitZWK(
         Integer.reverse((-1686437967 ^ var2 << 3) + 10668273 ^ var2) - protectionSeed
      );

      for (char var9 : var1.toCharArray()) {
         if (var4) {
            var4 = false;
         } else if (var9
            == (((1057465981 - (protectionSeed ^ var2) ^ var2 + 31) >>> 13 | (1057465981 - (protectionSeed ^ var2) ^ var2 + 31) << 19) ^ -1563889320)) {
            var4 = true;
         } else {
            var3 += (int)(
               var5.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
                     var9, (524383246 ^ var2 >>> 4) - 1960590048 ^ protectionSeed & var2
                  )
                  - Float.intBitsToFloat(((-25800330 + var2 >>> 15 | -25800330 + var2 << 17) ^ var2 >>> 4) - protectionSeed)
            );
         }
      }

      return (int)(
         var3 * Float.intBitsToFloat((((496213036 ^ var2 + 6) + 17 >>> 17 | (496213036 ^ var2 + 6) + 17 << 15) ^ protectionSeed) - 6)
            + Float.intBitsToFloat(
               Integer.reverse(
                     ((Integer.reverseBytes(480418831) ^ var2 - 37) + 43 << 16 | (Integer.reverseBytes(480418831) ^ var2 - 37) + 43 >>> 16) ^ -1563889296
                  )
                  - 37
            )
      );
   }

   public float m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(char var1, int var2) {
      return (
            this.m$$ocI9x6O8n01CM2OwvK6sKfaGP0tUVj8nSZS6lBsvMhDOqQCmGzUArffky7MVhtvA9zYAnZG5Th2Yk06oF6kYSiCa1Y5zitZWK(
                     (-1994957681 + (var2 & 3) ^ 0) - (var2 & 65536) ^ 0
                  )
                  .m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
                     var1, ((-1534529384 + var2 >>> 5 | -1534529384 + var2 << 27) ^ var2 >>> 8) - protectionSeed
                  )
               - Float.intBitsToFloat(
                  Integer.reverseBytes(
                        ((-1854846325 + (protectionSeed - var2) >>> 6 | -1854846325 + (protectionSeed - var2) << 26) ^ protectionSeed + var2) - var2
                     )
                     ^ protectionSeed
               )
         )
         * Float.intBitsToFloat(
            ((1974785880 - (((protectionSeed ^ var2) & 0xFF) << 2) ^ var2) - (((protectionSeed ^ var2) & 0xFF) << 1) ^ protectionSeed)
               - ((protectionSeed ^ var2) & 0xFF)
         );
   }

   public void m$$pxFxgnAYmefN38FGDiI7JyXOXFHcmZyMTAhrQ62IifAyWMFVnt7xlZUyhpeRLtfplwrFsyfFWv1okdrrXWbFH2jss2GBhM1wN(int var1) {
      if (m$$IMwEG0KHM5s6dzRsAocuBzHGjkjddel3HS8hJVoUFHhpBVEtK8xkT3rQeQYcyKGZDoewD4EThkJJruIJOxGsdt1ldHBc72yH3.m$$YwhiJX2Iqmwa6o90Iqjrp3LXppqVR2lMFffZfg2HEYDQfRB1arbOLErlisPqgi28xpuLVlZyZIfavQT5mvAoBi2KNreNIZhWe()
         )
       {
         boolean var2 = (Boolean)((FontsModule)NativeBridge.module(FontsModule.class))
            .m$$zIUtBi5dzBxpVNBmnpXDSpc4vuUTTTSMKO0JwzlKNZj9mvbZcUycZ3YiwCo4wkEgitYOAg2jKgSJeqOkrO73Wj68hGqEPN2xB
            .getValue();
         MioType1201.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
            MioType0368.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               MioType0896.m$$uZ1t935wfe6KIt0fLXTh5Nyc7lgvulG5pbXzxQhAE8fSJcDchDU8B2aJKEV9RORsze1IFH4YWm3pFrrM2WgrVowXuaUMO0z3c, var2
            )
         );
         MioType0138.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            m$$IMwEG0KHM5s6dzRsAocuBzHGjkjddel3HS8hJVoUFHhpBVEtK8xkT3rQeQYcyKGZDoewD4EThkJJruIJOxGsdt1ldHBc72yH3
         );
      }

      m$$xBYDm9n8hIlwbnheUQGu5rg6JWuULoCihxaxXqSPuOnZ4WQKdDF0iAAAQFDTgjh4GTsfsc8Mqjhmu56v53zSfGGlinKt0etj4(
         (1724843030 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1)
      );
   }

   public static void m$$xBYDm9n8hIlwbnheUQGu5rg6JWuULoCihxaxXqSPuOnZ4WQKdDF0iAAAQFDTgjh4GTsfsc8Mqjhmu56v53zSfGGlinKt0etj4(int var0) {
      m$$EFLUcrSqieAv8PXjZc9EZ8el5RgERlgglmfHaSypCCjsn0TN1Nz0Kl8pimznfa5evHUcosdQ6OTaz30jeawLukTYJlb6DF8di.draw();
      m$$ccBSNDIC1oqW3jmBjT3Fadx1a6GtcB4DrEZyoysUDcnU1FZNi6pFiXBhy14cZOnQr1jhwk76r6piZmgHGwPcAMm0Zb1SxpPrQ = null;
   }

   public VertexConsumerProvider m$$S9KtIHNoPVrtqIPc1xVaAusBbVCckudbNHOZEYmonH6q9kqIttDSmtCjSDidkEAgiozxElFIXTDQWQcgTg1SX96AkUvoa39VP(int var1) {
      return m$$ij0VR0AsdyflnyVnrIxEuteMrw2GQWsWoGVqjpJyxrFAzrMX8iJlBirT9cAbRTAjWoEKKmRgnFloRgDNTDQpopEm0z4s3Lcfb;
   }

   public MioType1333 m$$BTjMwUastDOzVnICsIs9HbnrVEwdwut7lhgc1iTgJj9dLFXETGdIkcD8tCc1wNCpRC7kyRzFbGDnTtQH0FF23LuINVKT0FoJw(int var1) {
      return this.m$$YXdKgpfxCMxjk4pRDTlXDSa7Wt92r2f1X9VY5g364Dj1mxkhRRnlw8dt9lBsckUd4oAXL7CRcuXNx0EKV34P6Fcu6XB7RAXcu;
   }

   private static int m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(Collection var0, int var1) {
      int var2 = (1427034945 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1);
      if (var0.contains(MioEnum0333.CHINESE)) {
         var2 += 2500;
      }

      if (var0.contains(MioEnum0333.JAPANESE)) {
         var2 += 3000;
      }

      return var2;
   }

   static {
      for (Formatting var3 : Formatting.values()) {
         m$$YgLYRipyzEL7KsxaBAtTTrtTl8hnxw3Pm4LNVOcy872O599HSZlLQ4EdEPuqW1bWRKRFDC3koI8J45wQiPzsdJNFVXaJ33jQi.put(var3.getCode(), var3);
      }
   }
}

package me.mioclient;

import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.CharacterVisitor;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Style;
import net.minecraft.text.TextColor;
import net.minecraft.util.math.ColorHelper;

public class MioType0614 implements CharacterVisitor {
   private final int m$$BMCZ9P2S2i8V6Xeqdj89dq8c6xmwIEeO7Xfcm8WeXFRXdwikT4jj1qFgTlI8yJRbEiK5KR9CVAJe7tH307Kx0iKg43FEtEJao;
   private final MioType0896 m$$CqBHtIAz8beLIUKvlN7xgVNZid2CbIgSiu3emgxYwZFHqS1SffL9brdNHV2A5DVgOxsDB2QyDKuVpfrMRh1vFbMn2RVb84A4y;
   private final int m$$1HPNSpMVywnBioQMVixINKg8GL229xSz6k0RWFM6KUWqKyBHGAnAr5BfETTaBl4NZcckDreU8DpStcZrMRL0BaPmEbePKpkbH;
   private final MatrixStack m$$wZ5CpNU9SD1vS4kS3HSfMBFxSuSUt0waGjlDl6PLPZjPrk4kUM02R4feKv4uwmKFRvUdBGvtOZaicGTid9xN2FUe27eV1qfwQ;
   private float m$$0w8DKt8TecUxjt9rU5mgaQytxDD9rc98kbtOdgospt4qBEqkzWVWajYPpPJCY9ztSI5nYWTB8zJt7ufNwnWjE0AYoP7npgQNt;
   private float m$$QmuKhdcA9BI8HFRJzMNjIMkAmSgPQT4TgsKRhH7N2PRZvzNImiifdrxaJQWG767j47Bpk58qCy8kzOONCKZMrbAxJ1sByhMyQ;

   public MioType0614(MatrixStack var1, int var2, float var3, MioType0896 var4) {
      this.m$$1HPNSpMVywnBioQMVixINKg8GL229xSz6k0RWFM6KUWqKyBHGAnAr5BfETTaBl4NZcckDreU8DpStcZrMRL0BaPmEbePKpkbH = var2;
      this.m$$BMCZ9P2S2i8V6Xeqdj89dq8c6xmwIEeO7Xfcm8WeXFRXdwikT4jj1qFgTlI8yJRbEiK5KR9CVAJe7tH307Kx0iKg43FEtEJao = (int)(var3 * 255.0F);
      this.m$$CqBHtIAz8beLIUKvlN7xgVNZid2CbIgSiu3emgxYwZFHqS1SffL9brdNHV2A5DVgOxsDB2QyDKuVpfrMRh1vFbMn2RVb84A4y = var4;
      this.m$$wZ5CpNU9SD1vS4kS3HSfMBFxSuSUt0waGjlDl6PLPZjPrk4kUM02R4feKv4uwmKFRvUdBGvtOZaicGTid9xN2FUe27eV1qfwQ = var1;
   }

   int m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(OrderedText var1, float var2, float var3) {
      if (var1 == null) {
         return 0;
      }

      this.m$$0w8DKt8TecUxjt9rU5mgaQytxDD9rc98kbtOdgospt4qBEqkzWVWajYPpPJCY9ztSI5nYWTB8zJt7ufNwnWjE0AYoP7npgQNt = var2 / 0.25F;
      this.m$$QmuKhdcA9BI8HFRJzMNjIMkAmSgPQT4TgsKRhH7N2PRZvzNImiifdrxaJQWG767j47Bpk58qCy8kzOONCKZMrbAxJ1sByhMyQ = var3 / 0.25F;
      this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         this.m$$wZ5CpNU9SD1vS4kS3HSfMBFxSuSUt0waGjlDl6PLPZjPrk4kUM02R4feKv4uwmKFRvUdBGvtOZaicGTid9xN2FUe27eV1qfwQ, var1
      );
      return (int)(this.m$$0w8DKt8TecUxjt9rU5mgaQytxDD9rc98kbtOdgospt4qBEqkzWVWajYPpPJCY9ztSI5nYWTB8zJt7ufNwnWjE0AYoP7npgQNt * 0.25F / 2.0F);
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MatrixStack var1, OrderedText var2) {
      var1.push();
      var1.translate(
         MioType0674.m$$7zVRJWKyFvGN03MBcjyzPRaZitaUftvB53Ko0nGvfdq6i954unHLtZJ1fugLcSPUDsoc6mU48UBXMTEyiaHIJHDxBNAiIJ18Z(),
         MioType0674.m$$f7WdYweqfYNY6F8xWxON85AzRbMIM6F3YeajNckb0j4JFDvKhebCRxLzIXn6bS3ERcBxcGtdDLX1tyu72uQfj1EarVLlSUszK(),
         0.0F
      );
      var1.scale(0.25F, 0.25F, 1.0F);
      if (!MioType1540.m$$IMwEG0KHM5s6dzRsAocuBzHGjkjddel3HS8hJVoUFHhpBVEtK8xkT3rQeQYcyKGZDoewD4EThkJJruIJOxGsdt1ldHBc72yH3
         .m$$YwhiJX2Iqmwa6o90Iqjrp3LXppqVR2lMFffZfg2HEYDQfRB1arbOLErlisPqgi28xpuLVlZyZIfavQT5mvAoBi2KNreNIZhWe()) {
         MioType1540.m$$IMwEG0KHM5s6dzRsAocuBzHGjkjddel3HS8hJVoUFHhpBVEtK8xkT3rQeQYcyKGZDoewD4EThkJJruIJOxGsdt1ldHBc72yH3
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
               DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR
            );
      }

      var2.accept(this);
      var1.pop();
   }

   public boolean accept(int var1, Style var2, int var3) {
      TextColor var4 = var2.getColor();
      int var5 = this.m$$1HPNSpMVywnBioQMVixINKg8GL229xSz6k0RWFM6KUWqKyBHGAnAr5BfETTaBl4NZcckDreU8DpStcZrMRL0BaPmEbePKpkbH;
      if (var4 != null) {
         var5 = ColorHelper.withAlpha(
            ColorHelper.getAlpha(this.m$$1HPNSpMVywnBioQMVixINKg8GL229xSz6k0RWFM6KUWqKyBHGAnAr5BfETTaBl4NZcckDreU8DpStcZrMRL0BaPmEbePKpkbH), var4.getRgb()
         );
      }

      if (this.m$$BMCZ9P2S2i8V6Xeqdj89dq8c6xmwIEeO7Xfcm8WeXFRXdwikT4jj1qFgTlI8yJRbEiK5KR9CVAJe7tH307Kx0iKg43FEtEJao != 255) {
         var5 = MioType1030.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
            var5,
            this.m$$BMCZ9P2S2i8V6Xeqdj89dq8c6xmwIEeO7Xfcm8WeXFRXdwikT4jj1qFgTlI8yJRbEiK5KR9CVAJe7tH307Kx0iKg43FEtEJao,
            this.m$$BMCZ9P2S2i8V6Xeqdj89dq8c6xmwIEeO7Xfcm8WeXFRXdwikT4jj1qFgTlI8yJRbEiK5KR9CVAJe7tH307Kx0iKg43FEtEJao,
            this.m$$BMCZ9P2S2i8V6Xeqdj89dq8c6xmwIEeO7Xfcm8WeXFRXdwikT4jj1qFgTlI8yJRbEiK5KR9CVAJe7tH307Kx0iKg43FEtEJao
         );
      }

      float var6 = this.m$$CqBHtIAz8beLIUKvlN7xgVNZid2CbIgSiu3emgxYwZFHqS1SffL9brdNHV2A5DVgOxsDB2QyDKuVpfrMRh1vFbMn2RVb84A4y
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            this.m$$wZ5CpNU9SD1vS4kS3HSfMBFxSuSUt0waGjlDl6PLPZjPrk4kUM02R4feKv4uwmKFRvUdBGvtOZaicGTid9xN2FUe27eV1qfwQ,
            MioType1540.m$$IMwEG0KHM5s6dzRsAocuBzHGjkjddel3HS8hJVoUFHhpBVEtK8xkT3rQeQYcyKGZDoewD4EThkJJruIJOxGsdt1ldHBc72yH3,
            Character.toString(var3).charAt(0),
            this.m$$0w8DKt8TecUxjt9rU5mgaQytxDD9rc98kbtOdgospt4qBEqkzWVWajYPpPJCY9ztSI5nYWTB8zJt7ufNwnWjE0AYoP7npgQNt,
            this.m$$QmuKhdcA9BI8HFRJzMNjIMkAmSgPQT4TgsKRhH7N2PRZvzNImiifdrxaJQWG767j47Bpk58qCy8kzOONCKZMrbAxJ1sByhMyQ,
            var5
         );
      this.m$$0w8DKt8TecUxjt9rU5mgaQytxDD9rc98kbtOdgospt4qBEqkzWVWajYPpPJCY9ztSI5nYWTB8zJt7ufNwnWjE0AYoP7npgQNt += var6;
      return true;
   }
}

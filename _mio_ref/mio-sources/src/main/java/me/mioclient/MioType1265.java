package me.mioclient;

import java.awt.Color;
import java.util.function.Function;
import net.minecraft.client.util.math.MatrixStack;

public class MioType1265 extends MioType0797 {
   private final MioType0074 m$$Lx4qXHcvot4xCD77H9uxCKObjxQV0QxZo8bbTLLExMjKoc1RkSMqvWg6wMgsxbM1AeKUicRP0SbB5ipd0euPcbEOPs8zBufvI;
   private final MioType0042 m$$6hakQn5QzKZyPIrQjUhFnWlRWmVfLZu3YrLhpG6lxM41OEheh2Ih1nybYpFBwOvOdmMky2ELDFRu8kpLejOHFNqVYsePXXw0N;
   private boolean m$$uviITVzeiYoHi6gAHPYeVGwqzfyy5OF3xTt9gZLJSVhRoBXgFwJLVaYL2hGZA3jSgIgnQnCWILe2FTWetu292d03fhsxa7kwf;
   private static int protectionSeed = -1275301266;

   public MioType1265(int var1, MioType0074 var2) {
      super(var2.m$$fFnW4tzipXPM4FuNX4w0qJNvyeTlkI6LnPE9FbCvgnjuvvVviGMo3HgczaVNzsSAapLDzmufcgaYvWTpvQMqkkyFOsphRwQ40(), var1);
      this.m$$Lx4qXHcvot4xCD77H9uxCKObjxQV0QxZo8bbTLLExMjKoc1RkSMqvWg6wMgsxbM1AeKUicRP0SbB5ipd0euPcbEOPs8zBufvI = var2;
      this.m$$6hakQn5QzKZyPIrQjUhFnWlRWmVfLZu3YrLhpG6lxM41OEheh2Ih1nybYpFBwOvOdmMky2ELDFRu8kpLejOHFNqVYsePXXw0N = null;
   }

   public MioType1265(int var1, MioType0074 var2, MioType0042 var3) {
      super(var2.m$$fFnW4tzipXPM4FuNX4w0qJNvyeTlkI6LnPE9FbCvgnjuvvVviGMo3HgczaVNzsSAapLDzmufcgaYvWTpvQMqkkyFOsphRwQ40(), var1);
      this.m$$Lx4qXHcvot4xCD77H9uxCKObjxQV0QxZo8bbTLLExMjKoc1RkSMqvWg6wMgsxbM1AeKUicRP0SbB5ipd0euPcbEOPs8zBufvI = var2;
      this.m$$6hakQn5QzKZyPIrQjUhFnWlRWmVfLZu3YrLhpG6lxM41OEheh2Ih1nybYpFBwOvOdmMky2ELDFRu8kpLejOHFNqVYsePXXw0N = var3;
   }

   @Override
   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(double var1, double var3, int var5) {
      if (this.m$$Lx4qXHcvot4xCD77H9uxCKObjxQV0QxZo8bbTLLExMjKoc1RkSMqvWg6wMgsxbM1AeKUicRP0SbB5ipd0euPcbEOPs8zBufvI
         .m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc()) {
         super.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1, var3, var5);
         if (this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1, var3)
            && this.m$$Lx4qXHcvot4xCD77H9uxCKObjxQV0QxZo8bbTLLExMjKoc1RkSMqvWg6wMgsxbM1AeKUicRP0SbB5ipd0euPcbEOPs8zBufvI
               .m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc()) {
            if (var5 == 0) {
               this.m$$uviITVzeiYoHi6gAHPYeVGwqzfyy5OF3xTt9gZLJSVhRoBXgFwJLVaYL2hGZA3jSgIgnQnCWILe2FTWetu292d03fhsxa7kwf = !this.m$$uviITVzeiYoHi6gAHPYeVGwqzfyy5OF3xTt9gZLJSVhRoBXgFwJLVaYL2hGZA3jSgIgnQnCWILe2FTWetu292d03fhsxa7kwf;
               return;
            }

            if (this.m$$uviITVzeiYoHi6gAHPYeVGwqzfyy5OF3xTt9gZLJSVhRoBXgFwJLVaYL2hGZA3jSgIgnQnCWILe2FTWetu292d03fhsxa7kwf) {
               this.modifyKeybind(
                  ((java.util.function.Function<me.mioclient.Keybind, me.mioclient.Keybind>) (var1x -> var1x.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var5)
                     .m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(true, -60701936))),
                  -2032568270
               );
               this.m$$uviITVzeiYoHi6gAHPYeVGwqzfyy5OF3xTt9gZLJSVhRoBXgFwJLVaYL2hGZA3jSgIgnQnCWILe2FTWetu292d03fhsxa7kwf = !this.m$$uviITVzeiYoHi6gAHPYeVGwqzfyy5OF3xTt9gZLJSVhRoBXgFwJLVaYL2hGZA3jSgIgnQnCWILe2FTWetu292d03fhsxa7kwf;
               return;
            }

            if (var5 == 1) {
               this.modifyKeybind(
                  ((java.util.function.Function<me.mioclient.Keybind, me.mioclient.Keybind>) (var0 -> var0.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                     Keybind.MioEnum1293.values()[(
                           var0.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(-789644938).ordinal() + 1
                        )
                        % Keybind.MioEnum1293.values().length]
                  ))),
                  -2032568270
               );
            }
         }
      }
   }

   @Override
   public void m$$nDArp4INhbbDeY63ZEO4LuqP9YJa5h3shU2J5aFHV1otuWhosmT2Frt07iBfuVE9YB6oLEVGL96DlxKCNwIBlQsY9xwqxrS8E(int var1) {
      if (this.m$$uviITVzeiYoHi6gAHPYeVGwqzfyy5OF3xTt9gZLJSVhRoBXgFwJLVaYL2hGZA3jSgIgnQnCWILe2FTWetu292d03fhsxa7kwf) {
         boolean var2 = var1 == 261 || var1 == 256;
         this.modifyKeybind(
            ((java.util.function.Function<me.mioclient.Keybind, me.mioclient.Keybind>) (var2x -> var2x.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
                  var2 ? MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD : var1
               )
               .m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(false, -60701936))),
            -2032568270
         );
         this.m$$uviITVzeiYoHi6gAHPYeVGwqzfyy5OF3xTt9gZLJSVhRoBXgFwJLVaYL2hGZA3jSgIgnQnCWILe2FTWetu292d03fhsxa7kwf = false;
         MioClient.m$$iy0cu0p1Kb75nwyxvj1d7QecszznXC2SjxST4jQu8yWZhWutVMkKtFv0CCS3Ft9fDM1ToULsV8KxkO81SY9UkrKOW9XzMWJqA(-264121043)
            .m$$l9h7AzKN90ZgpurBkX5J0iL5ZrEA7Yf3hWxoWQZJrq3mXsjgsHCujgtIKnA8qc0IPScX9ixh7NccjXpK6EkgBCLfp8yYfcIlC(-1217706016);
      }
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MatrixStack var1, double var2, double var4) {
      super.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var2, var4);
      if (this.m$$aULPPDDrJcA4hdWuaVQ5lP3Tlh3pmbQ5bFZMABFU7jq0Gq5m1oqhVBCDJ9k5fJMgurE9Fdbf89mHPBqw5kE0EnhdWEl9SwUYI) {
         MioType0380.m$$k1YgVsW6y11HLvrDDiEhnYiPrOIPcos4kVe5XxluJfWh2r9a00j09lZ9DmrBYA48Avi5w6iIIf3rb8sLTWc0fCjqdypfR63bZ = MioEnum0743.INPUT;
      }

      String var6 = "Key";
      if (this.m$$aULPPDDrJcA4hdWuaVQ5lP3Tlh3pmbQ5bFZMABFU7jq0Gq5m1oqhVBCDJ9k5fJMgurE9Fdbf89mHPBqw5kE0EnhdWEl9SwUYI
         || this.getKeybind(1724080116).m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(-789644938)
            != Keybind.MioEnum1293.TOGGLE) {
         var6 = this.getKeybind(1724080116)
            .m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(-789644938)
            .getName();
      }

      String var7 = this.getKeybind(1724080116).m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT();
      if (this.m$$uviITVzeiYoHi6gAHPYeVGwqzfyy5OF3xTt9gZLJSVhRoBXgFwJLVaYL2hGZA3jSgIgnQnCWILe2FTWetu292d03fhsxa7kwf) {
         var7 = "...";
      }

      MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var1,
            new MioType1511()
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7)
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6)
               .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ("\u0001 \u0001"),
            this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getX(-1624988687) + 4,
            this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getY(977417090)
               + this.m$$GxhN2UcrRR25FWhZq9RwOs9hgXtEZkff5inwkVG34wg4xEmTiuJ0iFQHd0SMKDYtCh59AYjlpW3YVKraUZSiro79TGveMXH6G()
               - this.m$$ePQGDZYgyd1c0UCswXv9a8k4oZr4Y5DyelkxDCMnd3ADu9el4lgksBvjsmw9BsoYI67FbXF8ujMvXxcKVeoeRlwfGnPs5s3uv()
               + this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx,
            (Color)this.m$$aQaAOC6aaaWVFY1tTM1ItzeIQxWBz6Q5pehi2w2pwX6HoIMMhPW1PvKe3GihxfaEyL8VI03wkIxjJYikFHXXUeJxdhGN86Roa()
               .m$$TsD0LOyYabeNz90fys330RDlNQGWMu1CGu2jg76YIHHFEpo2LqNPzN5st2zQdTbzC4la4nnpyWu6N4AvAy9U90FrOMEhh8zJa
               .getValue()
         );
   }

   private void modifyKeybind(Function var1, int var2) {
      if (this.m$$6hakQn5QzKZyPIrQjUhFnWlRWmVfLZu3YrLhpG6lxM41OEheh2Ih1nybYpFBwOvOdmMky2ELDFRu8kpLejOHFNqVYsePXXw0N == null) {
         this.m$$Lx4qXHcvot4xCD77H9uxCKObjxQV0QxZo8bbTLLExMjKoc1RkSMqvWg6wMgsxbM1AeKUicRP0SbB5ipd0euPcbEOPs8zBufvI
            .m$$RCJUs9wvixLqYP0FxVYS5aeGnBJ9wJrKOivnKumt9YNcQFta1OPlC8IUMlfDwvpPD6q3zzIBQFOqphj9wyMsaRBYPvfhRMr9B
            .modifyKeybind(var1, (((200440711 ^ var2 + 15) + 13 >>> 13 | (200440711 ^ var2 + 15) + 13 << 19) ^ protectionSeed) - 15);
      } else {
         this.m$$6hakQn5QzKZyPIrQjUhFnWlRWmVfLZu3YrLhpG6lxM41OEheh2Ih1nybYpFBwOvOdmMky2ELDFRu8kpLejOHFNqVYsePXXw0N
            .m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(
               (Keybind)var1.apply(
                  (Keybind)this.m$$6hakQn5QzKZyPIrQjUhFnWlRWmVfLZu3YrLhpG6lxM41OEheh2Ih1nybYpFBwOvOdmMky2ELDFRu8kpLejOHFNqVYsePXXw0N.getValue()
               )
            );
      }
   }

   private Keybind getKeybind(int var1) {
      return this.m$$6hakQn5QzKZyPIrQjUhFnWlRWmVfLZu3YrLhpG6lxM41OEheh2Ih1nybYpFBwOvOdmMky2ELDFRu8kpLejOHFNqVYsePXXw0N == null
         ? this.m$$Lx4qXHcvot4xCD77H9uxCKObjxQV0QxZo8bbTLLExMjKoc1RkSMqvWg6wMgsxbM1AeKUicRP0SbB5ipd0euPcbEOPs8zBufvI
            .m$$RCJUs9wvixLqYP0FxVYS5aeGnBJ9wJrKOivnKumt9YNcQFta1OPlC8IUMlfDwvpPD6q3zzIBQFOqphj9wyMsaRBYPvfhRMr9B
            .getKeybind()
         : (Keybind)this.m$$6hakQn5QzKZyPIrQjUhFnWlRWmVfLZu3YrLhpG6lxM41OEheh2Ih1nybYpFBwOvOdmMky2ELDFRu8kpLejOHFNqVYsePXXw0N.getValue();
   }
}

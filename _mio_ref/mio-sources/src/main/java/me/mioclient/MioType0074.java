package me.mioclient;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Objects;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import org.jetbrains.annotations.Nullable;

public class MioType0074 extends MioType0797 implements MioContract0389 {
   public final ArrayList m$$an5ekuHyyWl8buXMpCQFcnUiUmZUvIAgDeyMiwgmkLud7umm9Qi1ZOVESCpY0H8Sz1i7xt0lsfd1aSIydpXO3ebQBZJCnWeyb = new ArrayList();
   public final MioType0150 m$$1P3VwWe4yF7YMaQsp7tPHdVN4U4Iw51x1Bs2mOykS1qUPpqykl4cfwPMfpmu0pvmcS287eBhctwwZZt2Kj3fbGe2kVttmnS7F = new MioType0150(
      () -> (Float)this.m$$aQaAOC6aaaWVFY1tTM1ItzeIQxWBz6Q5pehi2w2pwX6HoIMMhPW1PvKe3GihxfaEyL8VI03wkIxjJYikFHXXUeJxdhGN86Roa()
            .m$$MMLVyy2cCmbOks9x7F9uyMiqWXKBSJGgeXFo9WqNkq7XqQ7WUkPdspTfLZWSC6ouHWKnKI9TesILYXNNymVD5Hu3MOzU7Bgvb
            .getValue()
         * 2.0F,
      true
   );
   private final MioType1557 m$$vdWPnZVECt2eNEa88rfUTrZR3PLQTsyfNboGroFIbj2geMUvr5BnQlPdlC6uCH63yv6Xop56w75aXGuuM0zBlba7baoyuXoKt = new MioType1557(
      () -> 2.0F
         * (Float)UIModule.m$$u8jVGYB5jJW2zXj0x8KT8BsMDmKa8J99KWnsoAPZDo56XfOg7svu1tElfZMgdYlJ0XzVCRb2simgHGTnt5W93KfrPxR8N55qc
            .m$$MMLVyy2cCmbOks9x7F9uyMiqWXKBSJGgeXFo9WqNkq7XqQ7WUkPdspTfLZWSC6ouHWKnKI9TesILYXNNymVD5Hu3MOzU7Bgvb
            .getValue(),
      true
   );
   private final MioType1456 m$$TNyF2wT2qrxR1KjO8miFm121LUOPLxCdmKYBLfj4UIXmsPVnVXu9h9HdavrK2TyZEqW1hir7RmQ90na4AWcHndkn5WKOFfAel = new MioType1456();
   protected final Module m$$RCJUs9wvixLqYP0FxVYS5aeGnBJ9wJrKOivnKumt9YNcQFta1OPlC8IUMlfDwvpPD6q3zzIBQFOqphj9wyMsaRBYPvfhRMr9B;
   private int m$$6IdYvyFFXZoNCJlmDpT9eJOPRtLSabkDpQkDcs6VX3DP4PaTsdSBgHRRvH9Wyxogk0btUjpuYnWJR1KgeCuUBumtAlYTPtS8J = 0;
   private boolean m$$PnLPG0uQ2H2BIjWRnCmEg2uc2zqGUEEgrkwi01vsF2ygP2IPYq5zITwgz8xRfSAMPanC4m423wHoEzxEtKSrDm2KZnEdT7TxE;
   private boolean m$$47aCwVYWtJlPaSJLQOs3vo5RlcrQLCAne0LYmj06Lr95dfcVV5KKq4V0zVcllE5jxfgKyTs24B3HD8AbF1pM7K5p5Nw41C2sI;
   public float m$$G09AEnRiCkIXykQu2Kv1IbpWXnSKu80WNaHWIBVXgKypBgAEJjwiyZVGVk7utswS9NVtoRqOHlTR8tuSJ46FgMM5nOcfmCvp2;
   private static int protectionSeed = 1365979966;

   public MioType0074(Module var1, MioType0051 var2, int var3) {
      super(var2, var3);
      this.m$$RCJUs9wvixLqYP0FxVYS5aeGnBJ9wJrKOivnKumt9YNcQFta1OPlC8IUMlfDwvpPD6q3zzIBQFOqphj9wyMsaRBYPvfhRMr9B = var1;
      int var4 = this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx
         + this.m$$QfwDyF15CqBiMJBoYUyljUbyrjssMll9nthlSo1flQkv1fXa4n7C92Lzil8BcfGUHeyQZs9jF2iNKhQKbZ7TmlXbEdrnUy6ci();

      for (MioType0042 var6 : ((java.util.List<me.mioclient.MioType0042>) (java.util.List) (var1.getRegistry(2029360860)))) {
         MioType0618 var7 = this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2, var6);
         if (var7 != null) {
            var7.m$$xbuZusGWRu8ZIWlpUMHf2GgyUiMsGm6QRONpsdrHWG8l9S8gHpHIDEQbjesZMaIsAstava00bQ4dvGLq8aH0KqeExTNrsLyq8(var4);
            var7.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioEnum1256.PADDING_SHIFT);
            this.m$$an5ekuHyyWl8buXMpCQFcnUiUmZUvIAgDeyMiwgmkLud7umm9Qi1ZOVESCpY0H8Sz1i7xt0lsfd1aSIydpXO3ebQBZJCnWeyb.add(var7);
         }

         var4 += 11;
      }

      if (!(var1 instanceof MioType1768) && !(var1 instanceof MioType0844)) {
         this.m$$an5ekuHyyWl8buXMpCQFcnUiUmZUvIAgDeyMiwgmkLud7umm9Qi1ZOVESCpY0H8Sz1i7xt0lsfd1aSIydpXO3ebQBZJCnWeyb.add(new MioType1265(var4, this));
      }

      this.m$$1P3VwWe4yF7YMaQsp7tPHdVN4U4Iw51x1Bs2mOykS1qUPpqykl4cfwPMfpmu0pvmcS287eBhctwwZZt2Kj3fbGe2kVttmnS7F
         .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(
            this.m$$aeTjXmTqvAq1k32JmNYtOenU4MPeZQXuiNhTNs3nU30I82WjB1SXXPY2HoxvYY8kBjyDA5em4vUJmY92SiKvLG00uBCW0Hg0A(-981456334), 329914885
         );
   }

   @Nullable
   private MioType0618 m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0051 var1, MioType0042 var2) {
      if (var2 instanceof MioType1310 var11) {
         return new MioType0173(var1, this, var11);
      } else {
         return switch (var2.m$$kfRAF9Ou0CAfZton5JWmLOyhJeKUK5IDJ2mvYR4SJsbk9b27WyVNTIYiXU0T9KOy75lz8KaF0cRqVuv3ZHyawIM3e5g28AP06(-1247798321)) {
            case Boolean var5 -> new MioType1426(var1, this, var2);
            case Number var6 -> new MioType1214(var1, this, var2);
            case Color var7 -> new MioType0143(var1, this, var2);
            case String var8 -> new MioType1578(var1, this, var2);
            case Enum var9 -> new MioType1583(var1, this, var2);
            case MioType0478 var10 -> new MioType0335(var1, this, var2);
            default -> null;
         };
      }
   }

   public Module m$$r0xySvlnVAjQ6WKxDbeNdr0N7XKLpSj35AujsSAP2kHqVSKGJqpvsRXeBxkbeinLtzOi9VuoYmUUIG6WpqwTMtphzHjT1fQ1k(int var1) {
      return this.m$$RCJUs9wvixLqYP0FxVYS5aeGnBJ9wJrKOivnKumt9YNcQFta1OPlC8IUMlfDwvpPD6q3zzIBQFOqphj9wyMsaRBYPvfhRMr9B;
   }

   @Override
   public int m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt() {
      return (int)this.m$$G09AEnRiCkIXykQu2Kv1IbpWXnSKu80WNaHWIBVXgKypBgAEJjwiyZVGVk7utswS9NVtoRqOHlTR8tuSJ46FgMM5nOcfmCvp2;
   }

   private int m$$aeTjXmTqvAq1k32JmNYtOenU4MPeZQXuiNhTNs3nU30I82WjB1SXXPY2HoxvYY8kBjyDA5em4vUJmY92SiKvLG00uBCW0Hg0A(int var1) {
      int var2 = this.m$$QfwDyF15CqBiMJBoYUyljUbyrjssMll9nthlSo1flQkv1fXa4n7C92Lzil8BcfGUHeyQZs9jF2iNKhQKbZ7TmlXbEdrnUy6ci();
      if (this.m$$47aCwVYWtJlPaSJLQOs3vo5RlcrQLCAne0LYmj06Lr95dfcVV5KKq4V0zVcllE5jxfgKyTs24B3HD8AbF1pM7K5p5Nw41C2sI) {
         for (MioContract0271 var4 : ((java.util.ArrayList<me.mioclient.MioContract0271>) (java.util.ArrayList) (this.m$$an5ekuHyyWl8buXMpCQFcnUiUmZUvIAgDeyMiwgmkLud7umm9Qi1ZOVESCpY0H8Sz1i7xt0lsfd1aSIydpXO3ebQBZJCnWeyb))) {
            var2 += var4.m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt();
         }
      }

      return var2;
   }

   @Override
   public void m$$xbuZusGWRu8ZIWlpUMHf2GgyUiMsGm6QRONpsdrHWG8l9S8gHpHIDEQbjesZMaIsAstava00bQ4dvGLq8aH0KqeExTNrsLyq8(int var1) {
      this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx = var1;
      int var2 = this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx
         + this.m$$QfwDyF15CqBiMJBoYUyljUbyrjssMll9nthlSo1flQkv1fXa4n7C92Lzil8BcfGUHeyQZs9jF2iNKhQKbZ7TmlXbEdrnUy6ci();
      if (this.m$$47aCwVYWtJlPaSJLQOs3vo5RlcrQLCAne0LYmj06Lr95dfcVV5KKq4V0zVcllE5jxfgKyTs24B3HD8AbF1pM7K5p5Nw41C2sI) {
         for (MioContract0271 var4 : ((java.util.ArrayList<me.mioclient.MioContract0271>) (java.util.ArrayList) (this.m$$an5ekuHyyWl8buXMpCQFcnUiUmZUvIAgDeyMiwgmkLud7umm9Qi1ZOVESCpY0H8Sz1i7xt0lsfd1aSIydpXO3ebQBZJCnWeyb))) {
            var4.m$$xbuZusGWRu8ZIWlpUMHf2GgyUiMsGm6QRONpsdrHWG8l9S8gHpHIDEQbjesZMaIsAstava00bQ4dvGLq8aH0KqeExTNrsLyq8(var2);
            var2 += var4.m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt();
         }
      }
   }

   @Override
   public void m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(double var1, double var3) {
      if (MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
         .m$$HisUnejRcK4V042GBMyJK069XegM6QWTm1MsG4i880E55A5OETWwZkBjpNTKwCvn4tyNx9839qYK9zXUURuisH5qzTnh2lyIt()) {
         this.m$$1P3VwWe4yF7YMaQsp7tPHdVN4U4Iw51x1Bs2mOykS1qUPpqykl4cfwPMfpmu0pvmcS287eBhctwwZZt2Kj3fbGe2kVttmnS7F
            .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(
               this.m$$aeTjXmTqvAq1k32JmNYtOenU4MPeZQXuiNhTNs3nU30I82WjB1SXXPY2HoxvYY8kBjyDA5em4vUJmY92SiKvLG00uBCW0Hg0A(-981456334), 329914885
            );
      } else {
         this.m$$1P3VwWe4yF7YMaQsp7tPHdVN4U4Iw51x1Bs2mOykS1qUPpqykl4cfwPMfpmu0pvmcS287eBhctwwZZt2Kj3fbGe2kVttmnS7F
            .m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(
               this.m$$aeTjXmTqvAq1k32JmNYtOenU4MPeZQXuiNhTNs3nU30I82WjB1SXXPY2HoxvYY8kBjyDA5em4vUJmY92SiKvLG00uBCW0Hg0A(-981456334)
            );
      }

      this.m$$G09AEnRiCkIXykQu2Kv1IbpWXnSKu80WNaHWIBVXgKypBgAEJjwiyZVGVk7utswS9NVtoRqOHlTR8tuSJ46FgMM5nOcfmCvp2 = this.m$$1P3VwWe4yF7YMaQsp7tPHdVN4U4Iw51x1Bs2mOykS1qUPpqykl4cfwPMfpmu0pvmcS287eBhctwwZZt2Kj3fbGe2kVttmnS7F
         .m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2();
      this.m$$PnLPG0uQ2H2BIjWRnCmEg2uc2zqGUEEgrkwi01vsF2ygP2IPYq5zITwgz8xRfSAMPanC4m423wHoEzxEtKSrDm2KZnEdT7TxE = super.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         var1, var3
      );
      if (this.m$$47aCwVYWtJlPaSJLQOs3vo5RlcrQLCAne0LYmj06Lr95dfcVV5KKq4V0zVcllE5jxfgKyTs24B3HD8AbF1pM7K5p5Nw41C2sI) {
         this.m$$an5ekuHyyWl8buXMpCQFcnUiUmZUvIAgDeyMiwgmkLud7umm9Qi1ZOVESCpY0H8Sz1i7xt0lsfd1aSIydpXO3ebQBZJCnWeyb
            .forEach(((java.util.function.Consumer<me.mioclient.MioContract0271>) (var4 -> var4.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var1, var3))));
      }
   }

   @Override
   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(double var1, double var3, int var5) {
      if (!MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
         .m$$HisUnejRcK4V042GBMyJK069XegM6QWTm1MsG4i880E55A5OETWwZkBjpNTKwCvn4tyNx9839qYK9zXUURuisH5qzTnh2lyIt()) {
         super.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1, var3, var5);
         if (this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1, var3)
            && !MioClient.m$$iy0cu0p1Kb75nwyxvj1d7QecszznXC2SjxST4jQu8yWZhWutVMkKtFv0CCS3Ft9fDM1ToULsV8KxkO81SY9UkrKOW9XzMWJqA(-264121043)
               .m$$AxNqxM9U7hOhAKkMwsL7tzGQSrxthPKCvJTacNuKHEMypYDVYdbuGBD9rPeUt5gbebyPdAyBj9raYdhiq7Hm2WO3xLORYUYBf(1501015374)
               .getText()
               .isEmpty()) {
            this.m$$7yPxRoOMIYQECvCMra7UZzVG4nMmDopqHuE26WftHQ8QJYpUiWpDwgyc7HglnByogC27Uw5uhi3khNSMUZsyNfOpxB8LYTFSl(2040762825);
         }

         if (this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1, var3)
            && var5 == 0
            && this.m$$BpbEoSMAxaDiYqzygh8kJjgpCXwkXAH72P2TIf1dIzXjknWzBEOejJubVBVnHSq6iZW9Oecxi9CvG9EMmY3VLTZyvOvipXlfk()) {
            this.m$$RCJUs9wvixLqYP0FxVYS5aeGnBJ9wJrKOivnKumt9YNcQFta1OPlC8IUMlfDwvpPD6q3zzIBQFOqphj9wyMsaRBYPvfhRMr9B
               .m$$4o9Fu4gBowLJhKKWTeJo2GJ4uke6u8omIBSJKgnESYuxNywydEbI5mjFuhiFCVcszRcqOX9ViHQG9mG9ULgtePBPj6LfwAPAq();
         }

         if (this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1, var3) && var5 == 1) {
            this.m$$qqmQveVuDAXeRbksb9UJI7ZhJXUuCJeOd6zWw9dncuOJBzLqIU3oYr6fJ45WaKGZY12TnE8XRCGMay61p8jjBNNHYvOOniQyY(148902297);
         }

         this.m$$an5ekuHyyWl8buXMpCQFcnUiUmZUvIAgDeyMiwgmkLud7umm9Qi1ZOVESCpY0H8Sz1i7xt0lsfd1aSIydpXO3ebQBZJCnWeyb
            .forEach(((java.util.function.Consumer<me.mioclient.MioContract0271>) (var5x -> var5x.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1, var3, var5))));
      }
   }

   @Override
   public void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(double var1, double var3, int var5) {
      this.m$$an5ekuHyyWl8buXMpCQFcnUiUmZUvIAgDeyMiwgmkLud7umm9Qi1ZOVESCpY0H8Sz1i7xt0lsfd1aSIydpXO3ebQBZJCnWeyb
         .forEach(((java.util.function.Consumer<me.mioclient.MioContract0271>) (var5x -> var5x.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var1, var3, var5))));
   }

   @Override
   public void m$$nDArp4INhbbDeY63ZEO4LuqP9YJa5h3shU2J5aFHV1otuWhosmT2Frt07iBfuVE9YB6oLEVGL96DlxKCNwIBlQsY9xwqxrS8E(int var1) {
      this.m$$QMWWEWV0qEXEEmxeMmu4sFODi6XD478JWJrXQLbs2qHo0nTkQqkI8U5HgPxbJvivg2NKy0mJ5TBoANaRSlJSqmqhu1TvRY0ap(var1, -1985865861);
      this.m$$an5ekuHyyWl8buXMpCQFcnUiUmZUvIAgDeyMiwgmkLud7umm9Qi1ZOVESCpY0H8Sz1i7xt0lsfd1aSIydpXO3ebQBZJCnWeyb
         .forEach(((java.util.function.Consumer<me.mioclient.MioContract0271>) (var1x -> var1x.m$$nDArp4INhbbDeY63ZEO4LuqP9YJa5h3shU2J5aFHV1otuWhosmT2Frt07iBfuVE9YB6oLEVGL96DlxKCNwIBlQsY9xwqxrS8E(var1))));
   }

   @Override
   public void m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(double var1, double var3, double var5) {
      for (MioContract0271 var8 : ((java.util.ArrayList<me.mioclient.MioContract0271>) (java.util.ArrayList) (this.m$$an5ekuHyyWl8buXMpCQFcnUiUmZUvIAgDeyMiwgmkLud7umm9Qi1ZOVESCpY0H8Sz1i7xt0lsfd1aSIydpXO3ebQBZJCnWeyb))) {
         var8.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var1, var3, var5);
      }
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MatrixStack var1, double var2, double var4) {
      super.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var2, var4);
      this.m$$vdWPnZVECt2eNEa88rfUTrZR3PLQTsyfNboGroFIbj2geMUvr5BnQlPdlC6uCH63yv6Xop56w75aXGuuM0zBlba7baoyuXoKt
         .m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(
            this.m$$RCJUs9wvixLqYP0FxVYS5aeGnBJ9wJrKOivnKumt9YNcQFta1OPlC8IUMlfDwvpPD6q3zzIBQFOqphj9wyMsaRBYPvfhRMr9B.isToggled(), 612736200
         );
      if (this.m$$RCJUs9wvixLqYP0FxVYS5aeGnBJ9wJrKOivnKumt9YNcQFta1OPlC8IUMlfDwvpPD6q3zzIBQFOqphj9wyMsaRBYPvfhRMr9B instanceof UIModule) {
         this.m$$vdWPnZVECt2eNEa88rfUTrZR3PLQTsyfNboGroFIbj2geMUvr5BnQlPdlC6uCH63yv6Xop56w75aXGuuM0zBlba7baoyuXoKt
            .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(true, 522785955);
      }

      boolean var6 = (Boolean)this.m$$aQaAOC6aaaWVFY1tTM1ItzeIQxWBz6Q5pehi2w2pwX6HoIMMhPW1PvKe3GihxfaEyL8VI03wkIxjJYikFHXXUeJxdhGN86Roa()
         .m$$Cht9zY3xVkEoV6bQUgIVfSajY3otPSwO3665JcgkDPRLJ8bqehpVDgsn81PbqkH8RTjs2ka6UAOWgtoDzsTyOFdI9ob5YKCsq
         .getValue();
      float var7 = this.m$$vdWPnZVECt2eNEa88rfUTrZR3PLQTsyfNboGroFIbj2geMUvr5BnQlPdlC6uCH63yv6Xop56w75aXGuuM0zBlba7baoyuXoKt
         .m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2();
      float var8 = this.m$$ePQGDZYgyd1c0UCswXv9a8k4oZr4Y5DyelkxDCMnd3ADu9el4lgksBvjsmw9BsoYI67FbXF8ujMvXxcKVeoeRlwfGnPs5s3uv();
      int var9 = this.m$$QfwDyF15CqBiMJBoYUyljUbyrjssMll9nthlSo1flQkv1fXa4n7C92Lzil8BcfGUHeyQZs9jF2iNKhQKbZ7TmlXbEdrnUy6ci();
      if (this.m$$RCJUs9wvixLqYP0FxVYS5aeGnBJ9wJrKOivnKumt9YNcQFta1OPlC8IUMlfDwvpPD6q3zzIBQFOqphj9wyMsaRBYPvfhRMr9B.isToggled() || var7 > 0.01) {
         MioType0235.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(
            var1,
            this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getX(-1624988687) + 1.0F,
            this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getY(977417090)
                  + this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx
               + 0.5F,
            this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getX(-1624988687)
               + (
                     this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc
                           .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
                        - 1.0F
                  )
                  * var7,
            this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getY(977417090)
                  + this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx
                  + var9
               - 0.5F,
            (Color)this.m$$aQaAOC6aaaWVFY1tTM1ItzeIQxWBz6Q5pehi2w2pwX6HoIMMhPW1PvKe3GihxfaEyL8VI03wkIxjJYikFHXXUeJxdhGN86Roa()
               .m$$dtTa3kMDCVPvFcNcpSPNHuczU3QhmlrNOkXxeFTAow7xOagyjpdjOqrBjjVuFaf50zeR1NVpOWPQGRK4FIXJgwlokQKszGAfn
               .getValue()
         );
      }

      if (var6) {
         this.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var1, 1.0F, 1039653279);
      } else if (var7 < 1.0F) {
         this.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var1, var7, 1039653279);
      }

      if (this.m$$6IdYvyFFXZoNCJlmDpT9eJOPRtLSabkDpQkDcs6VX3DP4PaTsdSBgHRRvH9Wyxogk0btUjpuYnWJR1KgeCuUBumtAlYTPtS8J > 0) {
         float var10 = this.m$$TNyF2wT2qrxR1KjO8miFm121LUOPLxCdmKYBLfj4UIXmsPVnVXu9h9HdavrK2TyZEqW1hir7RmQ90na4AWcHndkn5WKOFfAel
            .m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2(-87863182);
         MioType0235.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
            var1,
            this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getX(-1624988687) + 1.0F,
            this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getY(977417090)
                  + this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx
               + 0.5F,
            this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getX(-1624988687)
                  + this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc
                     .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
               - 1.0F,
            this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getY(977417090)
                  + this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx
                  + var9
               - 0.5F,
            MioType1030.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(1.0F, 0.0F, 0.0F, var10)
         );
         if (var10 == 1.0F || var10 == 0.0F) {
            this.m$$TNyF2wT2qrxR1KjO8miFm121LUOPLxCdmKYBLfj4UIXmsPVnVXu9h9HdavrK2TyZEqW1hir7RmQ90na4AWcHndkn5WKOFfAel
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((var10 + 1.0F) % 2.0F, 150L);
         }

         if (var10 == 0.0F) {
            this.m$$6IdYvyFFXZoNCJlmDpT9eJOPRtLSabkDpQkDcs6VX3DP4PaTsdSBgHRRvH9Wyxogk0btUjpuYnWJR1KgeCuUBumtAlYTPtS8J = (
                  this.m$$6IdYvyFFXZoNCJlmDpT9eJOPRtLSabkDpQkDcs6VX3DP4PaTsdSBgHRRvH9Wyxogk0btUjpuYnWJR1KgeCuUBumtAlYTPtS8J + 1
               )
               % 4;
         }
      }

      MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var1,
            this.m$$RCJUs9wvixLqYP0FxVYS5aeGnBJ9wJrKOivnKumt9YNcQFta1OPlC8IUMlfDwvpPD6q3zzIBQFOqphj9wyMsaRBYPvfhRMr9B.getName(),
            this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getX(-1624988687) + 3,
            this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getY(977417090)
               + this.m$$GxhN2UcrRR25FWhZq9RwOs9hgXtEZkff5inwkVG34wg4xEmTiuJ0iFQHd0SMKDYtCh59AYjlpW3YVKraUZSiro79TGveMXH6G()
               - var8
               + this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx,
            this.m$$RCJUs9wvixLqYP0FxVYS5aeGnBJ9wJrKOivnKumt9YNcQFta1OPlC8IUMlfDwvpPD6q3zzIBQFOqphj9wyMsaRBYPvfhRMr9B.isToggled()
               ? (Color)this.m$$aQaAOC6aaaWVFY1tTM1ItzeIQxWBz6Q5pehi2w2pwX6HoIMMhPW1PvKe3GihxfaEyL8VI03wkIxjJYikFHXXUeJxdhGN86Roa()
                  .m$$1zkPhYFmrOnDOKopmLxLl7iGgqjDu9A9fj9gty1bNAFBT4CLt0ViUGUeo3TXAtmQUKiy0WKoBmz8VDOCjnyblTR1h4ZXugsru
                  .getValue()
               : (Color)this.m$$aQaAOC6aaaWVFY1tTM1ItzeIQxWBz6Q5pehi2w2pwX6HoIMMhPW1PvKe3GihxfaEyL8VI03wkIxjJYikFHXXUeJxdhGN86Roa()
                  .m$$TsD0LOyYabeNz90fys330RDlNQGWMu1CGu2jg76YIHHFEpo2LqNPzN5st2zQdTbzC4la4nnpyWu6N4AvAy9U90FrOMEhh8zJa
                  .getValue()
         );
      if ((Boolean)this.m$$aQaAOC6aaaWVFY1tTM1ItzeIQxWBz6Q5pehi2w2pwX6HoIMMhPW1PvKe3GihxfaEyL8VI03wkIxjJYikFHXXUeJxdhGN86Roa()
            .m$$eQJmfmEOnN0EdJnkKhZ8D7R5ciyMoxoXFWD1jUxHJnn1ziYjaZl1vAn2aoAebZ2jR2bL4g3jPcK9umVIAJb5fhTRLlVltfFvd
            .getValue()
         && !this.m$$an5ekuHyyWl8buXMpCQFcnUiUmZUvIAgDeyMiwgmkLud7umm9Qi1ZOVESCpY0H8Sz1i7xt0lsfd1aSIydpXO3ebQBZJCnWeyb.isEmpty()) {
         String var13 = this.m$$47aCwVYWtJlPaSJLQOs3vo5RlcrQLCAne0LYmj06Lr95dfcVV5KKq4V0zVcllE5jxfgKyTs24B3HD8AbF1pM7K5p5Nw41C2sI ? "-" : "+";
         MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var1,
               var13,
               this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getX(-1624988687)
                     + this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc
                        .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
                     - 4
                  - MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
                     .m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(var13),
               this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getY(977417090)
                  + this.m$$GxhN2UcrRR25FWhZq9RwOs9hgXtEZkff5inwkVG34wg4xEmTiuJ0iFQHd0SMKDYtCh59AYjlpW3YVKraUZSiro79TGveMXH6G()
                  + this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx,
               (Color)this.m$$aQaAOC6aaaWVFY1tTM1ItzeIQxWBz6Q5pehi2w2pwX6HoIMMhPW1PvKe3GihxfaEyL8VI03wkIxjJYikFHXXUeJxdhGN86Roa()
                  .m$$TsD0LOyYabeNz90fys330RDlNQGWMu1CGu2jg76YIHHFEpo2LqNPzN5st2zQdTbzC4la4nnpyWu6N4AvAy9U90FrOMEhh8zJa
                  .getValue()
            );
      }

      MutableText var14 = Text.empty();
      if (this.m$$RCJUs9wvixLqYP0FxVYS5aeGnBJ9wJrKOivnKumt9YNcQFta1OPlC8IUMlfDwvpPD6q3zzIBQFOqphj9wyMsaRBYPvfhRMr9B.isWip(788116905)) {
         var14.append("beta ");
      }

      if ((Boolean)this.m$$aQaAOC6aaaWVFY1tTM1ItzeIQxWBz6Q5pehi2w2pwX6HoIMMhPW1PvKe3GihxfaEyL8VI03wkIxjJYikFHXXUeJxdhGN86Roa()
            .m$$mtzdq1gl9MHnQG6kKXUqiA1mfbDsa3JtiWaV0oKBS2zznUHxhbBffjpTCamy6pwxCYKjEdejGlRGFwNzYWErHnyDL3a9xLBTa
            .getValue()
         && this.m$$RCJUs9wvixLqYP0FxVYS5aeGnBJ9wJrKOivnKumt9YNcQFta1OPlC8IUMlfDwvpPD6q3zzIBQFOqphj9wyMsaRBYPvfhRMr9B
               .getKeybind()
               .m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(-1423410056)
            != -1) {
         String var11 = this.m$$RCJUs9wvixLqYP0FxVYS5aeGnBJ9wJrKOivnKumt9YNcQFta1OPlC8IUMlfDwvpPD6q3zzIBQFOqphj9wyMsaRBYPvfhRMr9B
            .getKeybind()
            .m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT();
         var14.append("[").append(var11.toUpperCase(Locale.ROOT)).append("]");
      }

      if (!var14.getSiblings().isEmpty()) {
         float var15 = FontsModule.m$$Vqs64G6FFwZND0qalTfCrtywXfACVzzlRm03L8upbVgXZeNNvyqL2jNkIGryaf97UzodqAVRone4b0ybtx8DsJPJ2VJTC4Kag.isToggled()
            ? 0.65F
            : 0.5F;
         float var12 = FontsModule.m$$Vqs64G6FFwZND0qalTfCrtywXfACVzzlRm03L8upbVgXZeNNvyqL2jNkIGryaf97UzodqAVRone4b0ybtx8DsJPJ2VJTC4Kag.isToggled()
            ? 0.0F
            : 1.0F;
         MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var1,
               var14,
               this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getX(-1624988687)
                  + MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
                     .m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(
                        this.m$$RCJUs9wvixLqYP0FxVYS5aeGnBJ9wJrKOivnKumt9YNcQFta1OPlC8IUMlfDwvpPD6q3zzIBQFOqphj9wyMsaRBYPvfhRMr9B.getName()
                     )
                  + 3.0F,
               this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getY(977417090)
                  + this.m$$GxhN2UcrRR25FWhZq9RwOs9hgXtEZkff5inwkVG34wg4xEmTiuJ0iFQHd0SMKDYtCh59AYjlpW3YVKraUZSiro79TGveMXH6G()
                  - var8
                  + this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx
                  + var12,
               var15,
               (Color)this.m$$aQaAOC6aaaWVFY1tTM1ItzeIQxWBz6Q5pehi2w2pwX6HoIMMhPW1PvKe3GihxfaEyL8VI03wkIxjJYikFHXXUeJxdhGN86Roa()
                  .m$$TsD0LOyYabeNz90fys330RDlNQGWMu1CGu2jg76YIHHFEpo2LqNPzN5st2zQdTbzC4la4nnpyWu6N4AvAy9U90FrOMEhh8zJa
                  .getValue()
            );
      }

      var1.push();
      if (this.m$$G09AEnRiCkIXykQu2Kv1IbpWXnSKu80WNaHWIBVXgKypBgAEJjwiyZVGVk7utswS9NVtoRqOHlTR8tuSJ46FgMM5nOcfmCvp2 > var9
         || this.m$$47aCwVYWtJlPaSJLQOs3vo5RlcrQLCAne0LYmj06Lr95dfcVV5KKq4V0zVcllE5jxfgKyTs24B3HD8AbF1pM7K5p5Nw41C2sI) {
         MioType0235.m$$pxFxgnAYmefN38FGDiI7JyXOXFHcmZyMTAhrQ62IifAyWMFVnt7xlZUyhpeRLtfplwrFsyfFWv1okdrrXWbFH2jss2GBhM1wN();
         MioType1636.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
            this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getX(-1624988687),
            this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getY(977417090)
               + this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx
               + var9,
            this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc
                  .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
               - 1,
            (int)this.m$$G09AEnRiCkIXykQu2Kv1IbpWXnSKu80WNaHWIBVXgKypBgAEJjwiyZVGVk7utswS9NVtoRqOHlTR8tuSJ46FgMM5nOcfmCvp2 - var9
         );

         for (MioContract0271 var17 : ((java.util.ArrayList<me.mioclient.MioContract0271>) (java.util.ArrayList) (this.m$$an5ekuHyyWl8buXMpCQFcnUiUmZUvIAgDeyMiwgmkLud7umm9Qi1ZOVESCpY0H8Sz1i7xt0lsfd1aSIydpXO3ebQBZJCnWeyb))) {
            var17.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var2, var4);
         }

         MioType0235.m$$pxFxgnAYmefN38FGDiI7JyXOXFHcmZyMTAhrQ62IifAyWMFVnt7xlZUyhpeRLtfplwrFsyfFWv1okdrrXWbFH2jss2GBhM1wN();
         MioType1636.m$$u3oNiiYo1UunB9vBY6XHFmZT8RcQ1bPnFA59U0IqEVoG4sDVFePecTU21zpWNJxlnGmjsND7NZd7bfCGw80aA2fuwgmfEM1F0();
      }

      var1.pop();
      if ((Boolean)this.m$$aQaAOC6aaaWVFY1tTM1ItzeIQxWBz6Q5pehi2w2pwX6HoIMMhPW1PvKe3GihxfaEyL8VI03wkIxjJYikFHXXUeJxdhGN86Roa()
            .m$$XazyC52cxQuLeailsu15ywkUm1YWgD37a64jGhNGdWp1ryxW43xconGjOTz4MCIc23egvmAHs4H1N0sSu1sn5RTXEhM5uNYJS
            .getValue()
         && this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var2, var4)) {
         MioClient.m$$iy0cu0p1Kb75nwyxvj1d7QecszznXC2SjxST4jQu8yWZhWutVMkKtFv0CCS3Ft9fDM1ToULsV8KxkO81SY9UkrKOW9XzMWJqA(-264121043)
            .m$$ZXHSUsr5LLr6ZlQRn7UDZAv3vhZyAs0GJ4DyGcfwGydPuL8ZQZZN8F3V8IP33Bzv9kCXGTQc2ZrNXicpyZGddwMpaqjpNFlmY(
               this.m$$RCJUs9wvixLqYP0FxVYS5aeGnBJ9wJrKOivnKumt9YNcQFta1OPlC8IUMlfDwvpPD6q3zzIBQFOqphj9wyMsaRBYPvfhRMr9B.getDescription(), -1078539480
            );
      }
   }

   private void m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(MatrixStack var1, float var2, int var3) {
      if ((Boolean)this.m$$aQaAOC6aaaWVFY1tTM1ItzeIQxWBz6Q5pehi2w2pwX6HoIMMhPW1PvKe3GihxfaEyL8VI03wkIxjJYikFHXXUeJxdhGN86Roa()
         .m$$Cht9zY3xVkEoV6bQUgIVfSajY3otPSwO3665JcgkDPRLJ8bqehpVDgsn81PbqkH8RTjs2ka6UAOWgtoDzsTyOFdI9ob5YKCsq
         .getValue()) {
         Color var5 = (Color)this.m$$aQaAOC6aaaWVFY1tTM1ItzeIQxWBz6Q5pehi2w2pwX6HoIMMhPW1PvKe3GihxfaEyL8VI03wkIxjJYikFHXXUeJxdhGN86Roa()
            .m$$VDAI556y846i4AmfBHXw11F5h1qsAzmzSPOUFgMycbbFjpbbqMZkUBUB6NW2ZzFIKrtpREc8yp4UDHUzlGfrzIF9x6P1pMjML
            .getValue();
         var5 = MioType1030.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var5,
            var5.getAlpha()
               / Float.intBitsToFloat((-1166084226 ^ protectionSeed & var3) - (protectionSeed ^ var3) ^ (protectionSeed | var3))
               * Float.intBitsToFloat(((-1564008270 + var3 >>> 5 | -1564008270 + var3 << 27) ^ var3 >>> 8) - protectionSeed)
         );
         MioType0235.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
            var1,
            this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc
                  .getX((((-1429530737 ^ var3 + 17) + 16 >>> 16 | (-1429530737 ^ var3 + 17) + 16 << 16) ^ protectionSeed) - 17)
               + 1,
            this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc
                     .getY(((874138002 + var3 >>> 5 | 874138002 + var3 << 27) ^ var3 >>> 8) - protectionSeed)
                  + this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx
               + Float.intBitsToFloat(
                  ((638993832 + (protectionSeed ^ var3) ^ 22) >>> 10 | (638993832 + (protectionSeed ^ var3) ^ 22) << 22) - (var3 << 16) ^ 21343436
               ),
            (
                  this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc
                        .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
                     - (
                        Integer.reverse(
                              ((Integer.reverseBytes(980193294) ^ var3 - 37) + 43 << 16 | (Integer.reverseBytes(980193294) ^ var3 - 37) + 43 >>> 16)
                                 ^ 1365980007
                           )
                           - 37
                     )
               )
               * var2,
            this.m$$QfwDyF15CqBiMJBoYUyljUbyrjssMll9nthlSo1flQkv1fXa4n7C92Lzil8BcfGUHeyQZs9jF2iNKhQKbZ7TmlXbEdrnUy6ci()
               - Float.intBitsToFloat(
                  Integer.reverseBytes(
                        ((-1096869219 + (protectionSeed - var3) >>> 6 | -1096869219 + (protectionSeed - var3) << 26) ^ protectionSeed + var3) - var3
                     )
                     ^ protectionSeed
               ),
            var5.hashCode(),
            MioType1030.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var5, 0)
         );
      } else {
         float var4 = this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc
                  .getX(((-1584388319 + (protectionSeed ^ var3) ^ 33) >>> 10 | (-1584388319 + (protectionSeed ^ var3) ^ 33) << 22) - (var3 << 16) ^ 10421)
               + this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc
                  .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
            - Float.intBitsToFloat((1048642045 + (var3 & 3) ^ 512) - (var3 & 65536) ^ 16777216);
         MioType0235.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(
            var1,
            Math.min(
               this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc
                        .getX(
                           (
                                 (((1254947962 ^ protectionSeed + var3) >>> 7 | (1254947962 ^ protectionSeed + var3) << 25) ^ var3) >>> 3
                                    | (((1254947962 ^ protectionSeed + var3) >>> 7 | (1254947962 ^ protectionSeed + var3) << 25) ^ var3) << 29
                              )
                              ^ protectionSeed
                        )
                     + 1
                  + this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc
                        .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
                     * var2,
               var4
            ),
            this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc
                     .getY(((737663410 + (protectionSeed ^ var3) ^ 28) >>> 10 | (737663410 + (protectionSeed ^ var3) ^ 28) << 22) - (var3 << 16) ^ 333491)
                  + this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx
               + Float.intBitsToFloat(((-857685165 + var3 >>> 5 | -857685165 + var3 << 27) ^ var3 >>> 8) - protectionSeed),
            var4,
            this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc
                     .getY(
                        ((1457443908 - (((protectionSeed ^ var3) & 0xFF) << 2) ^ var3) - (((protectionSeed ^ var3) & 0xFF) << 1) ^ protectionSeed)
                           - ((protectionSeed ^ var3) & 0xFF)
                     )
                  + this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx
                  + this.m$$QfwDyF15CqBiMJBoYUyljUbyrjssMll9nthlSo1flQkv1fXa4n7C92Lzil8BcfGUHeyQZs9jF2iNKhQKbZ7TmlXbEdrnUy6ci()
               - Float.intBitsToFloat((-345425477 ^ var3 >>> 4) - -1168952572 ^ protectionSeed & var3),
            (Color)this.m$$aQaAOC6aaaWVFY1tTM1ItzeIQxWBz6Q5pehi2w2pwX6HoIMMhPW1PvKe3GihxfaEyL8VI03wkIxjJYikFHXXUeJxdhGN86Roa()
               .m$$VDAI556y846i4AmfBHXw11F5h1qsAzmzSPOUFgMycbbFjpbbqMZkUBUB6NW2ZzFIKrtpREc8yp4UDHUzlGfrzIF9x6P1pMjML
               .getValue()
         );
      }
   }

   @Override
   public void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(char var1) {
      this.m$$an5ekuHyyWl8buXMpCQFcnUiUmZUvIAgDeyMiwgmkLud7umm9Qi1ZOVESCpY0H8Sz1i7xt0lsfd1aSIydpXO3ebQBZJCnWeyb
         .forEach(((java.util.function.Consumer<me.mioclient.MioContract0271>) (var1x -> var1x.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var1))));
   }

   @Override
   public void init() {
      for (MioContract0271 var2 : ((java.util.ArrayList<me.mioclient.MioContract0271>) (java.util.ArrayList) (this.m$$an5ekuHyyWl8buXMpCQFcnUiUmZUvIAgDeyMiwgmkLud7umm9Qi1ZOVESCpY0H8Sz1i7xt0lsfd1aSIydpXO3ebQBZJCnWeyb))) {
         var2.init();
      }
   }

   @Override
   public boolean m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(double var1, double var3) {
      return var1 > this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getX(-1624988687)
         && var1
            < this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getX(-1624988687)
               + this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc
                  .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
         && var3
            > this.m$$3STTeRjKLi1SjP0xPr0tYLGIJ0Nzy4Si4QZIJpj3WLnR33Y8mvOYlodsxAmmCH2vZMw5HNemtWTRyq5SAYgkz2AAHpu5ycmkp(
               this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getY(977417090)
                  + this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx
            )
         && var3
            < this.m$$3STTeRjKLi1SjP0xPr0tYLGIJ0Nzy4Si4QZIJpj3WLnR33Y8mvOYlodsxAmmCH2vZMw5HNemtWTRyq5SAYgkz2AAHpu5ycmkp(
               this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getY(977417090)
                  + this.m$$QfwDyF15CqBiMJBoYUyljUbyrjssMll9nthlSo1flQkv1fXa4n7C92Lzil8BcfGUHeyQZs9jF2iNKhQKbZ7TmlXbEdrnUy6ci()
                  + this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx
            );
   }

   @Override
   public boolean isClosed() {
      return this.m$$G09AEnRiCkIXykQu2Kv1IbpWXnSKu80WNaHWIBVXgKypBgAEJjwiyZVGVk7utswS9NVtoRqOHlTR8tuSJ46FgMM5nOcfmCvp2
            > this.m$$QfwDyF15CqBiMJBoYUyljUbyrjssMll9nthlSo1flQkv1fXa4n7C92Lzil8BcfGUHeyQZs9jF2iNKhQKbZ7TmlXbEdrnUy6ci() + 1
         ? false
         : !this.m$$47aCwVYWtJlPaSJLQOs3vo5RlcrQLCAne0LYmj06Lr95dfcVV5KKq4V0zVcllE5jxfgKyTs24B3HD8AbF1pM7K5p5Nw41C2sI;
   }

   private void m$$QMWWEWV0qEXEEmxeMmu4sFODi6XD478JWJrXQLbs2qHo0nTkQqkI8U5HgPxbJvivg2NKy0mJ5TBoANaRSlJSqmqhu1TvRY0ap(int var1, int var2) {
      if (this.m$$PnLPG0uQ2H2BIjWRnCmEg2uc2zqGUEEgrkwi01vsF2ygP2IPYq5zITwgz8xRfSAMPanC4m423wHoEzxEtKSrDm2KZnEdT7TxE
         && MioType1213.m$$CLTFq48WbJhu3cHPBPXFqFy2rV7pgKJ1fUxWNly1mlTUQCGLlYZx4cs0fyyVdKVVts3GyuFJIwvdkPWsNJddsILat3XleUx01(
            (1858667593 - (protectionSeed & ~var2) ^ ~var2) - (protectionSeed & var2)
         )
         && var1 == ((-2550403 + var2 >>> 15 | -2550403 + var2 << 17) ^ var2 >>> 4) - protectionSeed) {
         MioType0028 var3 = MioClient.m$$tj2kCotmAdXegFtooUDbf0EuduuV32sWMu9luczIfPgcW6VC1U4oG4u5QjSt28RSsfKzHxaWEh8uJJeu094hf6avIdnvK2nYt
            .m$$6BmKeUXPNlacg2RuZmVLOHIuAydhzukGk8c61bvS5H0fqhtawlXLwqOlmVNhiuKSkDmwUzAE5POkKnfLAGdSylFFPGQSoXkGf(
               (
                     (((-549368939 ^ protectionSeed + var2) >>> 7 | (-549368939 ^ protectionSeed + var2) << 25) ^ var2) >>> 3
                        | (((-549368939 ^ protectionSeed + var2) >>> 7 | (-549368939 ^ protectionSeed + var2) << 25) ^ var2) << 29
                  )
                  ^ protectionSeed
            );
         String var4 = var3.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(
            this.m$$RCJUs9wvixLqYP0FxVYS5aeGnBJ9wJrKOivnKumt9YNcQFta1OPlC8IUMlfDwvpPD6q3zzIBQFOqphj9wyMsaRBYPvfhRMr9B,
            Integer.reverseBytes(((-970673610 + (protectionSeed - var2) >>> 6 | -970673610 + (protectionSeed - var2) << 26) ^ protectionSeed + var2) - var2)
               ^ protectionSeed
         );
         m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.keyboard.setClipboard(var4);
      }
   }

   public void m$$7yPxRoOMIYQECvCMra7UZzVG4nMmDopqHuE26WftHQ8QJYpUiWpDwgyc7HglnByogC27Uw5uhi3khNSMUZsyNfOpxB8LYTFSl(int var1) {
      this.m$$TNyF2wT2qrxR1KjO8miFm121LUOPLxCdmKYBLfj4UIXmsPVnVXu9h9HdavrK2TyZEqW1hir7RmQ90na4AWcHndkn5WKOFfAel
         .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(
            0.0F,
            Integer.reverseBytes(((1027598965 + (protectionSeed - var1) >>> 6 | 1027598965 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1)
               ^ protectionSeed
         );
      this.m$$TNyF2wT2qrxR1KjO8miFm121LUOPLxCdmKYBLfj4UIXmsPVnVXu9h9HdavrK2TyZEqW1hir7RmQ90na4AWcHndkn5WKOFfAel
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            Float.intBitsToFloat((795639056 ^ var1 >>> 4) - -1168952572 ^ protectionSeed & var1), 150L
         );
      this.m$$6IdYvyFFXZoNCJlmDpT9eJOPRtLSabkDpQkDcs6VX3DP4PaTsdSBgHRRvH9Wyxogk0btUjpuYnWJR1KgeCuUBumtAlYTPtS8J = 1;
   }

   public void m$$qqmQveVuDAXeRbksb9UJI7ZhJXUuCJeOd6zWw9dncuOJBzLqIU3oYr6fJ45WaKGZY12TnE8XRCGMay61p8jjBNNHYvOOniQyY(int var1) {
      this.m$$Ln4J1aMxsEdgRZNR4vio6nw7XfMceEqOL35B8YE4NjxDY9OkFZ4sWHeaN4tQQOpCC07Ec33wXd9QYxWIRYPG7lG4kSzGXG4vz(
         !this.m$$47aCwVYWtJlPaSJLQOs3vo5RlcrQLCAne0LYmj06Lr95dfcVV5KKq4V0zVcllE5jxfgKyTs24B3HD8AbF1pM7K5p5Nw41C2sI,
         ((-1711939998 + var1 >>> 15 | -1711939998 + var1 << 17) ^ var1 >>> 4) - protectionSeed
      );
      if (this.m$$47aCwVYWtJlPaSJLQOs3vo5RlcrQLCAne0LYmj06Lr95dfcVV5KKq4V0zVcllE5jxfgKyTs24B3HD8AbF1pM7K5p5Nw41C2sI
         && !MioClient.m$$iy0cu0p1Kb75nwyxvj1d7QecszznXC2SjxST4jQu8yWZhWutVMkKtFv0CCS3Ft9fDM1ToULsV8KxkO81SY9UkrKOW9XzMWJqA(
               ((2077822712 + var1 >>> 15 | 2077822712 + var1 << 17) ^ var1 >>> 4) - protectionSeed
            )
            .m$$Mll3dduE5sgpyli32k9ZPVE95U5xYjLbVOYYBFDTlh0aycWk0dhqZa2gVxJ7Zzkd6B8ItUAbTOUrmAiwoOO8kiTgNGK6t8u9m
            .contains(this)) {
         MioClient.m$$iy0cu0p1Kb75nwyxvj1d7QecszznXC2SjxST4jQu8yWZhWutVMkKtFv0CCS3Ft9fDM1ToULsV8KxkO81SY9UkrKOW9XzMWJqA(
               (55973921 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1)
            )
            .m$$Mll3dduE5sgpyli32k9ZPVE95U5xYjLbVOYYBFDTlh0aycWk0dhqZa2gVxJ7Zzkd6B8ItUAbTOUrmAiwoOO8kiTgNGK6t8u9m
            .add(this);
      }

      this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc
         .m$$JmmPsjbToKMJwYshQGtUtJWMPbVrcd6pQLR9Mo7kTLlO2eKF0JZsBZV1r796j6IipXxI5ZYPCv091iZoox0MPVpkVAM1tWs4E(
            Integer.reverseBytes(((656805302 + (protectionSeed - var1) >>> 6 | 656805302 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1)
               ^ protectionSeed
         );
   }

   public void m$$Ln4J1aMxsEdgRZNR4vio6nw7XfMceEqOL35B8YE4NjxDY9OkFZ4sWHeaN4tQQOpCC07Ec33wXd9QYxWIRYPG7lG4kSzGXG4vz(boolean var1, int var2) {
      this.m$$47aCwVYWtJlPaSJLQOs3vo5RlcrQLCAne0LYmj06Lr95dfcVV5KKq4V0zVcllE5jxfgKyTs24B3HD8AbF1pM7K5p5Nw41C2sI = var1;
   }

   @Override
   public boolean m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc() {
      return this.m$$47aCwVYWtJlPaSJLQOs3vo5RlcrQLCAne0LYmj06Lr95dfcVV5KKq4V0zVcllE5jxfgKyTs24B3HD8AbF1pM7K5p5Nw41C2sI;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         MioType0074 var2 = (MioType0074)var1;
         return Objects.equals(
            this.m$$RCJUs9wvixLqYP0FxVYS5aeGnBJ9wJrKOivnKumt9YNcQFta1OPlC8IUMlfDwvpPD6q3zzIBQFOqphj9wyMsaRBYPvfhRMr9B,
            var2.m$$RCJUs9wvixLqYP0FxVYS5aeGnBJ9wJrKOivnKumt9YNcQFta1OPlC8IUMlfDwvpPD6q3zzIBQFOqphj9wyMsaRBYPvfhRMr9B
         );
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return Objects.hashCode(this.m$$RCJUs9wvixLqYP0FxVYS5aeGnBJ9wJrKOivnKumt9YNcQFta1OPlC8IUMlfDwvpPD6q3zzIBQFOqphj9wyMsaRBYPvfhRMr9B);
   }
}

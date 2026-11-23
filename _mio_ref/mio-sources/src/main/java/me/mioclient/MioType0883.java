package me.mioclient;

import java.awt.Color;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

public abstract class MioType0883 implements MioContract0271, MioContract1416 {
   private static final Color m$$rybYMCX0F2uaawoPJ7p3xYz03u0e7wwhkfNT1bDvRL5r7RH2vGyuKCTTT76z2G6L2TbJtbCL8NfJtv8y3wH0mRQnt2zg8HH9r = new Color(0, 0, 0, 120);
   public static boolean m$$xCvP2THCoFbeah3KVE6C9wiT4qTNzTp7f8Uq27osY0OE4IXwBhtGRbkCkMNtjiZRCh3ds6Pudan79SQ7R1r0huko9bFosCfYA = false;
   protected final MioType1768 m$$l8OZJgTbXYukG0LhBejTRmj9FTldCIUysf59T4icbEjNAbiv12fKr5OFYCYE14exreX1k93UtSfJmkJbzYZHMVYfgluUzO2LX;
   private final MioType1456 m$$PUfv2nb2LkupLNtMEv1GsiaBkxHFgWfPrTD6hOkc7m5SooXBKYsBhcSn0EzwS95Cbvya11fJ3WfjrDu4Br039YPlDL7KIyJVT = new MioType1456();
   private final MioType1456 m$$X87gLNTI226OBJprU2JutcD8gavpfsYd5XTiRL3eKdAXDqySwNYSEMXFUQNJXPxSye9SE9Z54mCwoYVMzBKMKUSZdnzDQC89d = new MioType1456();
   private MioEnum1753 m$$oSIVVEvcqV2pNtKVBubtyv5pv3g5wmM2je5Au2lOuXzUlOVp7ghKBJj5tcZUc32iet9LXZ5eOTaDtMXF3NCICOtdlyRcyCHSl = MioEnum1753.NONE;
   private MioEnum0112 m$$R1hhBN0oDcSTGUcDHihw8VOGHwxCKRGS1d5dTdzyaA5AIB78tL5xYXJQT0hUZNrGffK4mPyOEGXhCjLGbnr4bRX6o04F4Qtgl = MioEnum0112.FREE;
   private MioEnum1697 m$$mtWPpxrXn4o42bRqLM9K8H2RZ1vXscqaIIOWVASIiiTvE6WGcuPml7qVQpBKaRlc8Tde8jCel4coAgEyeqQH42l6TLEexv1BR = MioEnum1697.FREE;
   private float m$$0pdDd5BWonYIB8L8PLsOUjPf3R7XmGt3tPj8FzJGpYOFoJ9k26VHamkcHlwbgct3ZDqUHuVv1qItZQrucC971JEAA3TmMxHpN = 0.5F;
   private float m$$NMbldumWoPuM41N8NpoelvXyYwNQYklTDpWZ65bmRCLvtJy5b2KHukgifloutbRYOkiRWs2FJdekLcxtSSmfe1RkVieAmRn6z = 0.5F;
   private int m$$zRRdQWI4lJlHqLR4VqZ6zP5MPwPW23JVgq11bhthuP5poBzGjPPz515eVZR8lX3PlBgupsYozDltE7iO2EdYK7W7LG0Z84PYk;
   private int m$$XZI2jf2dlFsNDjy1kI1af6YL5gNTpZWfu90RR1Vy5dV6UC36HNXkQYG2qsAJ33b62C3byVvwKOO5vGvMuRwDZlEeJr5Vw0WCU;
   private float[] m$$EQhuiECWuZxjCPzwLOHnTAfDZjCFIildSbYn30BZ7iT4xvZ4KIE2Xo7YADsF8xXqXVB8gHiH7REk35LjpCO4mhfvohtnLQFUF = new float[2];
   private boolean m$$gB2tQvBWjgtC0vdsnPnmJYiupwu3MebPsV20Sk0vBFth1Bb3L7AC9wnSEwKfhxdSDTjPIppqiQ32EqLnLDYkNqISxBpPDPc9K;
   private long m$$sKrvBgwGUbSaTUZ2aFtp5CkSwzUn4NjvPd8cGAZtms3DBmqQ8V1XiGPcvjgIRg1BHVWxb2iISk9tz5mLuGlTMdRIeYcyY3viH;
   private static int protectionSeed = 464057776;

   protected MioType0883(MioType1768 var1) {
      this.m$$l8OZJgTbXYukG0LhBejTRmj9FTldCIUysf59T4icbEjNAbiv12fKr5OFYCYE14exreX1k93UtSfJmkJbzYZHMVYfgluUzO2LX = var1;
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MatrixStack var1, double var2, double var4) {
      float[] var6 = this.m$$28CpJ1c1xQM1V3BjvJQAwCpxrYQOiaFiaUMG00eAF9oH9ur2AuSRzXOcsIEpuoVnZG8BVtwciZBEaAw1TL33woAWPEdBjJnoo();
      if (this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var2, var4)
         && !this.m$$gB2tQvBWjgtC0vdsnPnmJYiupwu3MebPsV20Sk0vBFth1Bb3L7AC9wnSEwKfhxdSDTjPIppqiQ32EqLnLDYkNqISxBpPDPc9K) {
         if (this.m$$sKrvBgwGUbSaTUZ2aFtp5CkSwzUn4NjvPd8cGAZtms3DBmqQ8V1XiGPcvjgIRg1BHVWxb2iISk9tz5mLuGlTMdRIeYcyY3viH == -1L) {
            this.m$$sKrvBgwGUbSaTUZ2aFtp5CkSwzUn4NjvPd8cGAZtms3DBmqQ8V1XiGPcvjgIRg1BHVWxb2iISk9tz5mLuGlTMdRIeYcyY3viH = System.currentTimeMillis();
         }

         if (this.m$$sKrvBgwGUbSaTUZ2aFtp5CkSwzUn4NjvPd8cGAZtms3DBmqQ8V1XiGPcvjgIRg1BHVWxb2iISk9tz5mLuGlTMdRIeYcyY3viH + 300L <= System.currentTimeMillis()) {
            float var7 = this.m$$4k4LrI0s75U0LIFBcbyfDmIYqQ634Rzp4dre4uMVDkym1VI3qQExeKLF84zo0FsjIpvgfRMnWgCnx1jVMaeAqik1qhVKMcERT() == 1
               ? this.m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd() + var6[0] + 2.0F
               : this.m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd()
                  - 2.0F
                  - MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
                     .m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(
                        this.m$$l8OZJgTbXYukG0LhBejTRmj9FTldCIUysf59T4icbEjNAbiv12fKr5OFYCYE14exreX1k93UtSfJmkJbzYZHMVYfgluUzO2LX.getName()
                     );
            MioType1050.m$$KrIBfGyoWRj8k870kaOo19vF6p5WGq9KwxsshIGMqTz2pM6F9SltbXoElvdz8gFwYtD16Zn5TUs9sRM4JwbVb1bqVg34wNYf8
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                  this.m$$l8OZJgTbXYukG0LhBejTRmj9FTldCIUysf59T4icbEjNAbiv12fKr5OFYCYE14exreX1k93UtSfJmkJbzYZHMVYfgluUzO2LX.getName(),
                  var7,
                  this.m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK(),
                  this.m$$4k4LrI0s75U0LIFBcbyfDmIYqQ634Rzp4dre4uMVDkym1VI3qQExeKLF84zo0FsjIpvgfRMnWgCnx1jVMaeAqik1qhVKMcERT()
               );
         }
      } else {
         this.m$$sKrvBgwGUbSaTUZ2aFtp5CkSwzUn4NjvPd8cGAZtms3DBmqQ8V1XiGPcvjgIRg1BHVWxb2iISk9tz5mLuGlTMdRIeYcyY3viH = -1L;
      }

      if (!m$$xCvP2THCoFbeah3KVE6C9wiT4qTNzTp7f8Uq27osY0OE4IXwBhtGRbkCkMNtjiZRCh3ds6Pudan79SQ7R1r0huko9bFosCfYA) {
         if (this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var2, var4)) {
            MioType0380.m$$k1YgVsW6y11HLvrDDiEhnYiPrOIPcos4kVe5XxluJfWh2r9a00j09lZ9DmrBYA48Avi5w6iIIf3rb8sLTWc0fCjqdypfR63bZ = MioEnum0743.POINTER;
         }

         float var12 = this.m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd();
         float var8 = this.m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK();
         float var9 = MioType0910.m$$Wq6B3JdS2XOJQHdh2rmAluw80IYjK3lQFPyTarRInytdSAuvtJHZBqnCt9iL7gpaVKODhlCxEN7SrD4T3LyHaF1Z0SotkZHw9()[3] / 255.0F;
         float var10 = MioClient.m$$hBADbMy100FQjyFmYJJSq95jdeB84KKyukPU66dji0XzOaZMFzU6zBjqKRwp8p2Kx4Y6vJfrSp1qsszHJW2We8o8gECos9eLP(210489675)
               .m$$Yyd1FNgDvM5mI70OA1IMwFFRmIAyKcBJbjYRfeaIBsg9wn9CvKtr8rM7RSoHnWL15UiIhjr1swpEE53Ti78CxHZSFX7nakrco(-1208767851)
            * var9
            * m$$rybYMCX0F2uaawoPJ7p3xYz03u0e7wwhkfNT1bDvRL5r7RH2vGyuKCTTT76z2G6L2TbJtbCL8NfJtv8y3wH0mRQnt2zg8HH9r.getAlpha()
            / 255.0F;
         MioType0235.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
            var1,
            var12,
            var8,
            var12 + Math.max(var6[0], 4.0F),
            var8 + Math.max(var6[1], 4.0F),
            MioType1030.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
               m$$rybYMCX0F2uaawoPJ7p3xYz03u0e7wwhkfNT1bDvRL5r7RH2vGyuKCTTT76z2G6L2TbJtbCL8NfJtv8y3wH0mRQnt2zg8HH9r, var10
            )
         );
         float var11 = this.m$$PUfv2nb2LkupLNtMEv1GsiaBkxHFgWfPrTD6hOkc7m5SooXBKYsBhcSn0EzwS95Cbvya11fJ3WfjrDu4Br039YPlDL7KIyJVT
            .m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2(-87863182);
         if (var11 > 0.0F) {
            MioType0235.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
               var1,
               var12 - 1.0F,
               var8 - 1.0F,
               var12 + Math.max(var6[0], 4.0F),
               var8 + Math.max(var6[1], 4.0F),
               MioType1030.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
                  MioType1030.m$$4XZ2ozYHCTKJWLcJeAkzdlAzcgCwmxEyPKFbrAfCQQ1oHrlHtgV7AYqW8rkR4Npxh62J1gPVs5m0Cj5vVxgOw510vF9iRqU1v(), (int)(var11 * 255.0F)
               )
            );
         }

         if (var9 != 1.0F) {
            MioType0235.m$$pxFxgnAYmefN38FGDiI7JyXOXFHcmZyMTAhrQ62IifAyWMFVnt7xlZUyhpeRLtfplwrFsyfFWv1okdrrXWbFH2jss2GBhM1wN();
         }
      }
   }

   @Override
   public boolean m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(double var1, double var3) {
      float[] var5 = this.m$$28CpJ1c1xQM1V3BjvJQAwCpxrYQOiaFiaUMG00eAF9oH9ur2AuSRzXOcsIEpuoVnZG8BVtwciZBEaAw1TL33woAWPEdBjJnoo();
      return var1 >= this.m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd()
         && var1 <= this.m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd() + Math.max(var5[0], 4.0F)
         && var3 >= this.m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK()
         && var3 <= this.m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK() + Math.max(var5[1], 4.0F);
   }

   public void m$$OUiIQRrv0x37lfTosbNsq2LL3srHHkUGKTbDE1wHdz6NByzdvL7QlVmhBLoAPNOuNmCcIITopZBqtrM1IYJJkBJJ63fDHcuF1() {
      this.m$$X87gLNTI226OBJprU2JutcD8gavpfsYd5XTiRL3eKdAXDqySwNYSEMXFUQNJXPxSye9SE9Z54mCwoYVMzBKMKUSZdnzDQC89d
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            this.m$$rrTPq1eGmebRz98bzMCPuSQhegHU6GLBJiQMRWHT5yBQdYezkuIfrCOgxhUVrAEIiYIlNLzOLYUNngRE4YbegmllGwEGofX4J() ? 1.0F : 0.0F, 250L
         );
   }

   public abstract float[] m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW();

   public float m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd() {
      return Math.min(
         this.m$$0pdDd5BWonYIB8L8PLsOUjPf3R7XmGt3tPj8FzJGpYOFoJ9k26VHamkcHlwbgct3ZDqUHuVv1qItZQrucC971JEAA3TmMxHpN
            * m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getWindow().getScaledWidth(),
         m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getWindow().getScaledWidth()
            - this.m$$28CpJ1c1xQM1V3BjvJQAwCpxrYQOiaFiaUMG00eAF9oH9ur2AuSRzXOcsIEpuoVnZG8BVtwciZBEaAw1TL33woAWPEdBjJnoo()[0]
      );
   }

   public float m$$SBe5DcjLbf39rOJvldufQMZPpLGZQhLDBIKg0uvP0GPUiGqRRgV3KCovZralm1gCE9THkoO7CpRkjxMLwrYr5FPGRdXyFy05E() {
      return this.m$$0pdDd5BWonYIB8L8PLsOUjPf3R7XmGt3tPj8FzJGpYOFoJ9k26VHamkcHlwbgct3ZDqUHuVv1qItZQrucC971JEAA3TmMxHpN;
   }

   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(float var1, boolean var2) {
      if (var2) {
         this.m$$0pdDd5BWonYIB8L8PLsOUjPf3R7XmGt3tPj8FzJGpYOFoJ9k26VHamkcHlwbgct3ZDqUHuVv1qItZQrucC971JEAA3TmMxHpN = var1
            / m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getWindow().getScaledWidth();
      } else {
         this.m$$0pdDd5BWonYIB8L8PLsOUjPf3R7XmGt3tPj8FzJGpYOFoJ9k26VHamkcHlwbgct3ZDqUHuVv1qItZQrucC971JEAA3TmMxHpN = MathHelper.clamp(var1, 0.0F, 1.0F);
      }
   }

   public float m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK() {
      return Math.min(
         this.m$$NMbldumWoPuM41N8NpoelvXyYwNQYklTDpWZ65bmRCLvtJy5b2KHukgifloutbRYOkiRWs2FJdekLcxtSSmfe1RkVieAmRn6z
            * m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getWindow().getScaledHeight(),
         m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getWindow().getScaledHeight()
            - this.m$$28CpJ1c1xQM1V3BjvJQAwCpxrYQOiaFiaUMG00eAF9oH9ur2AuSRzXOcsIEpuoVnZG8BVtwciZBEaAw1TL33woAWPEdBjJnoo()[1]
      );
   }

   public float m$$47gTF1qpYH2U0agpecFDPrGLL9qs1sa6vEtQHSpc5drVgobT9IwnkstFwHB5XA1mqKZFca6ZDKHunW1r2GGe2ycKf8gVEGFSF() {
      return this.m$$NMbldumWoPuM41N8NpoelvXyYwNQYklTDpWZ65bmRCLvtJy5b2KHukgifloutbRYOkiRWs2FJdekLcxtSSmfe1RkVieAmRn6z;
   }

   public void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(float var1, boolean var2) {
      if (var2) {
         this.m$$NMbldumWoPuM41N8NpoelvXyYwNQYklTDpWZ65bmRCLvtJy5b2KHukgifloutbRYOkiRWs2FJdekLcxtSSmfe1RkVieAmRn6z = var1
            / m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getWindow().getScaledHeight();
      } else {
         this.m$$NMbldumWoPuM41N8NpoelvXyYwNQYklTDpWZ65bmRCLvtJy5b2KHukgifloutbRYOkiRWs2FJdekLcxtSSmfe1RkVieAmRn6z = MathHelper.clamp(var1, 0.0F, 1.0F);
      }
   }

   @Override
   public int m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt() {
      int var1 = MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
         .m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt();
      if (FontsModule.m$$Vqs64G6FFwZND0qalTfCrtywXfACVzzlRm03L8upbVgXZeNNvyqL2jNkIGryaf97UzodqAVRone4b0ybtx8DsJPJ2VJTC4Kag.isToggled()) {
         var1--;
      }

      return var1;
   }

   public void m$$yx5gbWwuo07MenGjvRbVFVeyyJWSFj2AfIJHZbr6MJMwECx5ptttnwDfzsiRb8rqlhBdVpri2PcHIIJQrbexxt7GCjOTmf8UP(boolean var1) {
      if (this.m$$gB2tQvBWjgtC0vdsnPnmJYiupwu3MebPsV20Sk0vBFth1Bb3L7AC9wnSEwKfhxdSDTjPIppqiQ32EqLnLDYkNqISxBpPDPc9K != var1) {
         this.m$$PUfv2nb2LkupLNtMEv1GsiaBkxHFgWfPrTD6hOkc7m5SooXBKYsBhcSn0EzwS95Cbvya11fJ3WfjrDu4Br039YPlDL7KIyJVT
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1 ? 1.0F : 0.0F, 250L);
         this.m$$gB2tQvBWjgtC0vdsnPnmJYiupwu3MebPsV20Sk0vBFth1Bb3L7AC9wnSEwKfhxdSDTjPIppqiQ32EqLnLDYkNqISxBpPDPc9K = var1;
      }
   }

   public boolean m$$i3JkrlkMtyicxMpoOF4azD8wsYtRqWclxjI69JnnDsWaHYRfL2TSqbXPREiw1ih0rm4sTapp4DYrXKnqxykKB6DGDoJWp7Mpz() {
      return this.m$$gB2tQvBWjgtC0vdsnPnmJYiupwu3MebPsV20Sk0vBFth1Bb3L7AC9wnSEwKfhxdSDTjPIppqiQ32EqLnLDYkNqISxBpPDPc9K;
   }

   public float[] m$$28CpJ1c1xQM1V3BjvJQAwCpxrYQOiaFiaUMG00eAF9oH9ur2AuSRzXOcsIEpuoVnZG8BVtwciZBEaAw1TL33woAWPEdBjJnoo() {
      return this.m$$EQhuiECWuZxjCPzwLOHnTAfDZjCFIildSbYn30BZ7iT4xvZ4KIE2Xo7YADsF8xXqXVB8gHiH7REk35LjpCO4mhfvohtnLQFUF;
   }

   public void m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(float[] var1) {
      this.m$$EQhuiECWuZxjCPzwLOHnTAfDZjCFIildSbYn30BZ7iT4xvZ4KIE2Xo7YADsF8xXqXVB8gHiH7REk35LjpCO4mhfvohtnLQFUF = var1;
   }

   public MioEnum1753 m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC() {
      return this.m$$oSIVVEvcqV2pNtKVBubtyv5pv3g5wmM2je5Au2lOuXzUlOVp7ghKBJj5tcZUc32iet9LXZ5eOTaDtMXF3NCICOtdlyRcyCHSl;
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioEnum1753 var1) {
      this.m$$oSIVVEvcqV2pNtKVBubtyv5pv3g5wmM2je5Au2lOuXzUlOVp7ghKBJj5tcZUc32iet9LXZ5eOTaDtMXF3NCICOtdlyRcyCHSl = var1;
   }

   public boolean m$$rrTPq1eGmebRz98bzMCPuSQhegHU6GLBJiQMRWHT5yBQdYezkuIfrCOgxhUVrAEIiYIlNLzOLYUNngRE4YbegmllGwEGofX4J() {
      return this.m$$l8OZJgTbXYukG0LhBejTRmj9FTldCIUysf59T4icbEjNAbiv12fKr5OFYCYE14exreX1k93UtSfJmkJbzYZHMVYfgluUzO2LX.isToggled();
   }

   public float m$$r9FoprATTdFhoi1IbvsnMQPGcfyLECzBFdc7GfVRel3qdhXfvrWSTjointCkUbuTstyJWKhHk3DbPdt7NyubFzf5vi2MlU0pt(float var1) {
      if (this.m$$oSIVVEvcqV2pNtKVBubtyv5pv3g5wmM2je5Au2lOuXzUlOVp7ghKBJj5tcZUc32iet9LXZ5eOTaDtMXF3NCICOtdlyRcyCHSl == MioEnum1753.TOP_CENTER) {
         return this.m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd()
            + this.m$$EQhuiECWuZxjCPzwLOHnTAfDZjCFIildSbYn30BZ7iT4xvZ4KIE2Xo7YADsF8xXqXVB8gHiH7REk35LjpCO4mhfvohtnLQFUF[0] / 2.0F
            - var1 / 2.0F;
      } else {
         return this.m$$4k4LrI0s75U0LIFBcbyfDmIYqQ634Rzp4dre4uMVDkym1VI3qQExeKLF84zo0FsjIpvgfRMnWgCnx1jVMaeAqik1qhVKMcERT() == -1
            ? this.m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd()
               + this.m$$EQhuiECWuZxjCPzwLOHnTAfDZjCFIildSbYn30BZ7iT4xvZ4KIE2Xo7YADsF8xXqXVB8gHiH7REk35LjpCO4mhfvohtnLQFUF[0]
               - var1
            : this.m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd();
      }
   }

   public float m$$bIh7Z2iw22RIXQNqmDPtFeV5v50AxFxGJ3Udqi7PwsfEQyuctyrHQMdJ5vMbSKYQLH16rJOT6SPQNGle7YjADjD4imCg3WXgq(float var1) {
      return this.m$$JwLUFDPOuDLoDEOVSuh0r0uOoLAHmHtr5pkA7WxiU9M3B4y4sMBRJyVSpgF4IlyILXsDlBmJaEv64S2mZUmr8yyddZHEZ1UbJ() == -1
         ? this.m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK()
            + this.m$$EQhuiECWuZxjCPzwLOHnTAfDZjCFIildSbYn30BZ7iT4xvZ4KIE2Xo7YADsF8xXqXVB8gHiH7REk35LjpCO4mhfvohtnLQFUF[1]
            - var1
         : this.m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK();
   }

   public int m$$4k4LrI0s75U0LIFBcbyfDmIYqQ634Rzp4dre4uMVDkym1VI3qQExeKLF84zo0FsjIpvgfRMnWgCnx1jVMaeAqik1qhVKMcERT() {
      if (this.m$$zRRdQWI4lJlHqLR4VqZ6zP5MPwPW23JVgq11bhthuP5poBzGjPPz515eVZR8lX3PlBgupsYozDltE7iO2EdYK7W7LG0Z84PYk == 0) {
         this.m$$MtgvfKjfYH2u82oBUd3C0A3l1DQMUbjPLhREOF1hE5rtzYCdcYHrcPFjGv7sNcIfLuOQOU9mSk26NE2c8DcOIq97orI1diFWs();
      }

      return this.m$$zRRdQWI4lJlHqLR4VqZ6zP5MPwPW23JVgq11bhthuP5poBzGjPPz515eVZR8lX3PlBgupsYozDltE7iO2EdYK7W7LG0Z84PYk;
   }

   public int m$$JwLUFDPOuDLoDEOVSuh0r0uOoLAHmHtr5pkA7WxiU9M3B4y4sMBRJyVSpgF4IlyILXsDlBmJaEv64S2mZUmr8yyddZHEZ1UbJ() {
      if (this.m$$XZI2jf2dlFsNDjy1kI1af6YL5gNTpZWfu90RR1Vy5dV6UC36HNXkQYG2qsAJ33b62C3byVvwKOO5vGvMuRwDZlEeJr5Vw0WCU == 0) {
         this.m$$MtgvfKjfYH2u82oBUd3C0A3l1DQMUbjPLhREOF1hE5rtzYCdcYHrcPFjGv7sNcIfLuOQOU9mSk26NE2c8DcOIq97orI1diFWs();
      }

      return this.m$$XZI2jf2dlFsNDjy1kI1af6YL5gNTpZWfu90RR1Vy5dV6UC36HNXkQYG2qsAJ33b62C3byVvwKOO5vGvMuRwDZlEeJr5Vw0WCU;
   }

   public void m$$MtgvfKjfYH2u82oBUd3C0A3l1DQMUbjPLhREOF1hE5rtzYCdcYHrcPFjGv7sNcIfLuOQOU9mSk26NE2c8DcOIq97orI1diFWs() {
      this.m$$zRRdQWI4lJlHqLR4VqZ6zP5MPwPW23JVgq11bhthuP5poBzGjPPz515eVZR8lX3PlBgupsYozDltE7iO2EdYK7W7LG0Z84PYk = this.m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd()
               + this.m$$EQhuiECWuZxjCPzwLOHnTAfDZjCFIildSbYn30BZ7iT4xvZ4KIE2Xo7YADsF8xXqXVB8gHiH7REk35LjpCO4mhfvohtnLQFUF[0] / 2.0F
            > m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getWindow().getScaledWidth() / 2.0F
         ? -1
         : 1;
      this.m$$XZI2jf2dlFsNDjy1kI1af6YL5gNTpZWfu90RR1Vy5dV6UC36HNXkQYG2qsAJ33b62C3byVvwKOO5vGvMuRwDZlEeJr5Vw0WCU = this.m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK()
               + this.m$$EQhuiECWuZxjCPzwLOHnTAfDZjCFIildSbYn30BZ7iT4xvZ4KIE2Xo7YADsF8xXqXVB8gHiH7REk35LjpCO4mhfvohtnLQFUF[1] / 2.0F
            > m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getWindow().getScaledHeight() / 2.0F
         ? -1
         : 1;
   }

   public MioType1216 m$$HQejc0N44zxvbXdSpcTT4yWXyJWjudx9afQsHgzS4OFogUqZBW5yDZMBlznozpcCoObYBCH9qVeFHmJEmzyVbuZIp89IWNKFK() {
      return MioType1216.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
         this.m$$0pdDd5BWonYIB8L8PLsOUjPf3R7XmGt3tPj8FzJGpYOFoJ9k26VHamkcHlwbgct3ZDqUHuVv1qItZQrucC971JEAA3TmMxHpN
            * m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getWindow().getScaledWidth(),
         this.m$$NMbldumWoPuM41N8NpoelvXyYwNQYklTDpWZ65bmRCLvtJy5b2KHukgifloutbRYOkiRWs2FJdekLcxtSSmfe1RkVieAmRn6z
            * m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getWindow().getScaledHeight(),
         this.m$$EQhuiECWuZxjCPzwLOHnTAfDZjCFIildSbYn30BZ7iT4xvZ4KIE2Xo7YADsF8xXqXVB8gHiH7REk35LjpCO4mhfvohtnLQFUF[0],
         this.m$$EQhuiECWuZxjCPzwLOHnTAfDZjCFIildSbYn30BZ7iT4xvZ4KIE2Xo7YADsF8xXqXVB8gHiH7REk35LjpCO4mhfvohtnLQFUF[1],
         -1632228768
      );
   }

   public MioType1768 m$$W5pPv7dyALJWbvmFvCCtxKUcwaH67TCZ96KKVfMKSOzEDdwSGH3AfHUCoZYcUBXW2MsFj4d76fXAyoZeJFXqt7dHOaWDKk8i4() {
      return this.m$$l8OZJgTbXYukG0LhBejTRmj9FTldCIUysf59T4icbEjNAbiv12fKr5OFYCYE14exreX1k93UtSfJmkJbzYZHMVYfgluUzO2LX;
   }

   public float m$$sYrWZGkNLs1JUgSaY24hhpaeOrOwtSp5HIZVoO7EtKGTUj3bwmw0lV5wlw5gKjSgWnEdoFEwXOB2wzD1BUQLMmOY4ig4z7Lsf() {
      return this.m$$X87gLNTI226OBJprU2JutcD8gavpfsYd5XTiRL3eKdAXDqySwNYSEMXFUQNJXPxSye9SE9Z54mCwoYVMzBKMKUSZdnzDQC89d
         .m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2(-87863182);
   }

   public MioEnum0112 m$$CTDchprrFZIYG0tTvGJSMerKQf2ww5nVmG8e8Deg6DoKz66owa7e5zJ83OiBamjAtnGXTJwz1CHHPtZD0rXPZWhpxDESJE5y9() {
      return this.m$$R1hhBN0oDcSTGUcDHihw8VOGHwxCKRGS1d5dTdzyaA5AIB78tL5xYXJQT0hUZNrGffK4mPyOEGXhCjLGbnr4bRX6o04F4Qtgl;
   }

   public MioEnum1697 m$$BIdsRRY56rL2YgkPB6ddLpkTMPMQW5hHv5gx53MBEP8LEJzzWrOdCcmHzw1jZz4gywO23o9VrmGjPNFwMGgpWjRevfUQT1WpC() {
      return this.m$$mtWPpxrXn4o42bRqLM9K8H2RZ1vXscqaIIOWVASIiiTvE6WGcuPml7qVQpBKaRlc8Tde8jCel4coAgEyeqQH42l6TLEexv1BR;
   }

   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioEnum1697 var1) {
      this.m$$mtWPpxrXn4o42bRqLM9K8H2RZ1vXscqaIIOWVASIiiTvE6WGcuPml7qVQpBKaRlc8Tde8jCel4coAgEyeqQH42l6TLEexv1BR = var1;
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioEnum0112 var1) {
      this.m$$R1hhBN0oDcSTGUcDHihw8VOGHwxCKRGS1d5dTdzyaA5AIB78tL5xYXJQT0hUZNrGffK4mPyOEGXhCjLGbnr4bRX6o04F4Qtgl = var1;
   }

   public void m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(float var1, float var2, float var3) {
      float var4 = this.m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd();
      float var5 = this.m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK();
      float var6 = this.m$$EQhuiECWuZxjCPzwLOHnTAfDZjCFIildSbYn30BZ7iT4xvZ4KIE2Xo7YADsF8xXqXVB8gHiH7REk35LjpCO4mhfvohtnLQFUF[0];
      float var7 = this.m$$EQhuiECWuZxjCPzwLOHnTAfDZjCFIildSbYn30BZ7iT4xvZ4KIE2Xo7YADsF8xXqXVB8gHiH7REk35LjpCO4mhfvohtnLQFUF[1];
      float var8 = var4 + var6 / 2.0F;
      float var9 = var5 + var7 / 2.0F;
      this.m$$IPXPMjwOBIfY1pfBPv44QkipXv1ZbT6uCA6APd97jMjHH3yDVA3cuwppjaiajDrL80VbidRa3mvn5wz2jMMWc6VpmZW1D32ci();
      if (var4 < var3) {
         this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioEnum0112.LEFT);
      } else if (var4 + var6 > var1 - var3) {
         this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioEnum0112.RIGHT);
      } else if (Math.abs(var8 - var1 / 2.0F) <= var3) {
         this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioEnum0112.CENTER);
      }

      if (var5 < var3) {
         this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioEnum1697.TOP);
      } else if (var5 + var7 > var2 - var3) {
         this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioEnum1697.BOTTOM);
      } else if (Math.abs(var9 - var2 / 2.0F) <= var3) {
         this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioEnum1697.CENTER);
      }
   }

   public void m$$IPXPMjwOBIfY1pfBPv44QkipXv1ZbT6uCA6APd97jMjHH3yDVA3cuwppjaiajDrL80VbidRa3mvn5wz2jMMWc6VpmZW1D32ci() {
      this.m$$R1hhBN0oDcSTGUcDHihw8VOGHwxCKRGS1d5dTdzyaA5AIB78tL5xYXJQT0hUZNrGffK4mPyOEGXhCjLGbnr4bRX6o04F4Qtgl = MioEnum0112.FREE;
      this.m$$mtWPpxrXn4o42bRqLM9K8H2RZ1vXscqaIIOWVASIiiTvE6WGcuPml7qVQpBKaRlc8Tde8jCel4coAgEyeqQH42l6TLEexv1BR = MioEnum1697.FREE;
   }
}

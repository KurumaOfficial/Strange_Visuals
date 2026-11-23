package me.mioclient;

import me.mioclient.portable.NativeBridge;
import net.minecraft.client.util.math.MatrixStack;

public class MioType1372 extends MioType0883 {
   private static HUDModule m$$5xfA8sQwRYcy8z6KpJ8hKv98e0cbBdEzcib2QwfJB1q2UWVZQY0ZtYXdj2UgPjNCanaMXA24ErcCK6ed2iN2vfmuXGLB4HXTJ;
   private static MioType1372 m$$9N91sPuECFVkalTa7G33NwYQ3Cb0FgQk8k4Vn1aTa0PiaLkj5ayzfwSjMAOk8NkKR6ePeqbtCYD3W1jNkGxzHGkRhLFOEiSwT;
   private final MioType0042 m$$n4fw2QpkVN38cotJaAQTB0hrU9ir2t5JYKPGg2wK5qY0W5XzMJif8d4IB68mMOSR961tbrKcGSDxTsKorgh46juIQamOwPl33 = new MioType0535(
      "Size", 1.0F, 0.5F, 2.0F
   );
   private final MioType1456 m$$1L9KVbRMF5tOTVk60mhyVFARNCWk8iwqA3p7murXUT8RLOotYPAtnaKVWV9HkeHjuaKqRIGQcrbgE134gmYvTThgvX4y9jshZ = new MioType1456();
   private boolean m$$dzNi5Q0wkmw4Evc5VamvRvchjQLDqcSsv9EG3kbc4lIPBAZRmb6DSV5tkwvbnB00v9f1LWZdmnXntu3aP8TlL5sFhKNHUeqHJ;
   private boolean m$$WPTO8ZKuIItSn2joYwdPyMtMoAKoItMQuM38zgLf84s9oPkGhiddGlS2PnFXVYLiYaXII01dezSQGySuqU3aIRtManCdGWHfv;
   private static int protectionSeed = 2016707938;

   public MioType1372(MioType1768 var1) {
      super(var1);
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MatrixStack var1, double var2, double var4) {
      super.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var2, var4);
      float[] var6 = this.m$$l8OZJgTbXYukG0LhBejTRmj9FTldCIUysf59T4icbEjNAbiv12fKr5OFYCYE14exreX1k93UtSfJmkJbzYZHMVYfgluUzO2LX
         .m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW();
      var1.push();
      var1.scale(
         this.m$$Y2Ci9YjzHLiOT6xJIHBy2XluTe7Ma1hE7EbTY5VPRjEarhFjtxDO78IdyuculUiLVxSXTXxKRmEZHZpUH8dLF9eSdxHaaNdV0(1361142484),
         this.m$$Y2Ci9YjzHLiOT6xJIHBy2XluTe7Ma1hE7EbTY5VPRjEarhFjtxDO78IdyuculUiLVxSXTXxKRmEZHZpUH8dLF9eSdxHaaNdV0(1361142484),
         1.0F
      );
      var1.translate(
         this.m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd()
            / this.m$$Y2Ci9YjzHLiOT6xJIHBy2XluTe7Ma1hE7EbTY5VPRjEarhFjtxDO78IdyuculUiLVxSXTXxKRmEZHZpUH8dLF9eSdxHaaNdV0(1361142484),
         this.m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK()
            / this.m$$Y2Ci9YjzHLiOT6xJIHBy2XluTe7Ma1hE7EbTY5VPRjEarhFjtxDO78IdyuculUiLVxSXTXxKRmEZHZpUH8dLF9eSdxHaaNdV0(1361142484),
         0.0F
      );
      this.m$$l8OZJgTbXYukG0LhBejTRmj9FTldCIUysf59T4icbEjNAbiv12fKr5OFYCYE14exreX1k93UtSfJmkJbzYZHMVYfgluUzO2LX
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1);
      if (!m$$xCvP2THCoFbeah3KVE6C9wiT4qTNzTp7f8Uq27osY0OE4IXwBhtGRbkCkMNtjiZRCh3ds6Pudan79SQ7R1r0huko9bFosCfYA
         && this.m$$WPTO8ZKuIItSn2joYwdPyMtMoAKoItMQuM38zgLf84s9oPkGhiddGlS2PnFXVYLiYaXII01dezSQGySuqU3aIRtManCdGWHfv) {
         boolean var7 = this.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var2, var4, -808444648);
         if (m$$9N91sPuECFVkalTa7G33NwYQ3Cb0FgQk8k4Vn1aTa0PiaLkj5ayzfwSjMAOk8NkKR6ePeqbtCYD3W1jNkGxzHGkRhLFOEiSwT == this) {
            double var8 = var6[0];
            double var10 = var6[1];
            double var12 = Math.min(
               (var2 - this.m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd()) / var8,
               (var4 - this.m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK()) / var10
            );
            this.m$$n4fw2QpkVN38cotJaAQTB0hrU9ir2t5JYKPGg2wK5qY0W5XzMJif8d4IB68mMOSR961tbrKcGSDxTsKorgh46juIQamOwPl33
               .m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(
                  (float)MioType1663.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var12, 2)
               );
         }

         if (var7 && MioType1213.m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(1, 1324550072)) {
            this.m$$n4fw2QpkVN38cotJaAQTB0hrU9ir2t5JYKPGg2wK5qY0W5XzMJif8d4IB68mMOSR961tbrKcGSDxTsKorgh46juIQamOwPl33
               .m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(1.0F);
         }

         if (var7 && MioType1213.m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(0, 1324550072)) {
            m$$9N91sPuECFVkalTa7G33NwYQ3Cb0FgQk8k4Vn1aTa0PiaLkj5ayzfwSjMAOk8NkKR6ePeqbtCYD3W1jNkGxzHGkRhLFOEiSwT = this;
         } else if (!MioType1213.m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(0, 1324550072)) {
            m$$9N91sPuECFVkalTa7G33NwYQ3Cb0FgQk8k4Vn1aTa0PiaLkj5ayzfwSjMAOk8NkKR6ePeqbtCYD3W1jNkGxzHGkRhLFOEiSwT = null;
         }

         if (m$$9N91sPuECFVkalTa7G33NwYQ3Cb0FgQk8k4Vn1aTa0PiaLkj5ayzfwSjMAOk8NkKR6ePeqbtCYD3W1jNkGxzHGkRhLFOEiSwT == this) {
            this.m$$1L9KVbRMF5tOTVk60mhyVFARNCWk8iwqA3p7murXUT8RLOotYPAtnaKVWV9HkeHjuaKqRIGQcrbgE134gmYvTThgvX4y9jshZ
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(0.6F, 250L);
         } else if (var7) {
            this.m$$1L9KVbRMF5tOTVk60mhyVFARNCWk8iwqA3p7murXUT8RLOotYPAtnaKVWV9HkeHjuaKqRIGQcrbgE134gmYvTThgvX4y9jshZ
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(0.4F, 250L);
         } else {
            this.m$$1L9KVbRMF5tOTVk60mhyVFARNCWk8iwqA3p7murXUT8RLOotYPAtnaKVWV9HkeHjuaKqRIGQcrbgE134gmYvTThgvX4y9jshZ
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(0.2F, 250L);
         }

         int var14 = MioType1030.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
            MioType1030.m$$4XZ2ozYHCTKJWLcJeAkzdlAzcgCwmxEyPKFbrAfCQQ1oHrlHtgV7AYqW8rkR4Npxh62J1gPVs5m0Cj5vVxgOw510vF9iRqU1v(),
            this.m$$1L9KVbRMF5tOTVk60mhyVFARNCWk8iwqA3p7murXUT8RLOotYPAtnaKVWV9HkeHjuaKqRIGQcrbgE134gmYvTThgvX4y9jshZ
                  .m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2(-87863182)
               * MioClient.m$$hBADbMy100FQjyFmYJJSq95jdeB84KKyukPU66dji0XzOaZMFzU6zBjqKRwp8p2Kx4Y6vJfrSp1qsszHJW2We8o8gECos9eLP(210489675)
                  .m$$Yyd1FNgDvM5mI70OA1IMwFFRmIAyKcBJbjYRfeaIBsg9wn9CvKtr8rM7RSoHnWL15UiIhjr1swpEE53Ti78CxHZSFX7nakrco(-1208767851)
         );
         MioType0235.m$$AJsqMmsHUdIPgTZDP69ob1dtbi0TgRPM3oCZVISHefHIKhMRVIhv8K41EQ5pcdFVaZRe0mEJJg5vaFTP7zEEpZ8pOI0CUtCnn()
            .vertex(var1.peek(), var6[0] - 5.0F, var6[1] + 0.0F, 0.0F)
            .color(var14);
         MioType0235.m$$AJsqMmsHUdIPgTZDP69ob1dtbi0TgRPM3oCZVISHefHIKhMRVIhv8K41EQ5pcdFVaZRe0mEJJg5vaFTP7zEEpZ8pOI0CUtCnn()
            .vertex(var1.peek(), var6[0] + 0.0F, var6[1] + 0.0F, 0.0F)
            .color(var14);
         MioType0235.m$$AJsqMmsHUdIPgTZDP69ob1dtbi0TgRPM3oCZVISHefHIKhMRVIhv8K41EQ5pcdFVaZRe0mEJJg5vaFTP7zEEpZ8pOI0CUtCnn()
            .vertex(var1.peek(), var6[0] + 0.0F, var6[1] - 5.0F, 0.0F)
            .color(var14);
         MioType0235.m$$AJsqMmsHUdIPgTZDP69ob1dtbi0TgRPM3oCZVISHefHIKhMRVIhv8K41EQ5pcdFVaZRe0mEJJg5vaFTP7zEEpZ8pOI0CUtCnn()
            .vertex(var1.peek(), var6[0] - 5.0F, var6[1] + 0.0F, 0.0F)
            .color(var14);
      }

      var1.pop();
   }

   @Override
   public float[] m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW() {
      float[] var1 = this.m$$l8OZJgTbXYukG0LhBejTRmj9FTldCIUysf59T4icbEjNAbiv12fKr5OFYCYE14exreX1k93UtSfJmkJbzYZHMVYfgluUzO2LX
         .m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW();
      var1[0] *= this.m$$Y2Ci9YjzHLiOT6xJIHBy2XluTe7Ma1hE7EbTY5VPRjEarhFjtxDO78IdyuculUiLVxSXTXxKRmEZHZpUH8dLF9eSdxHaaNdV0(1361142484);
      var1[1] *= this.m$$Y2Ci9YjzHLiOT6xJIHBy2XluTe7Ma1hE7EbTY5VPRjEarhFjtxDO78IdyuculUiLVxSXTXxKRmEZHZpUH8dLF9eSdxHaaNdV0(1361142484);
      return var1;
   }

   public void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1768 var1, int var2) {
      this.m$$WPTO8ZKuIItSn2joYwdPyMtMoAKoItMQuM38zgLf84s9oPkGhiddGlS2PnFXVYLiYaXII01dezSQGySuqU3aIRtManCdGWHfv = true;
      var1.register(
         this.m$$n4fw2QpkVN38cotJaAQTB0hrU9ir2t5JYKPGg2wK5qY0W5XzMJif8d4IB68mMOSR961tbrKcGSDxTsKorgh46juIQamOwPl33,
         ((-643537536 + (protectionSeed ^ var2) ^ 33) >>> 10 | (-643537536 + (protectionSeed ^ var2) ^ 33) << 22) - (var2 << 13) ^ 1923
      );
   }

   public void m$$DQ0fwb4lNWo9Y72e8eZ9vUWpNr71VdPX2ordkJj6bvXLuZo4xjtkeu5Et8VNEkrJ1z8kTRUdx1JN7Y2TmK21jutWHCEnoDg2k(int var1) {
      this.m$$dzNi5Q0wkmw4Evc5VamvRvchjQLDqcSsv9EG3kbc4lIPBAZRmb6DSV5tkwvbnB00v9f1LWZdmnXntu3aP8TlL5sFhKNHUeqHJ = true;
   }

   public float m$$Y2Ci9YjzHLiOT6xJIHBy2XluTe7Ma1hE7EbTY5VPRjEarhFjtxDO78IdyuculUiLVxSXTXxKRmEZHZpUH8dLF9eSdxHaaNdV0(int var1) {
      float var2 = this.m$$dzNi5Q0wkmw4Evc5VamvRvchjQLDqcSsv9EG3kbc4lIPBAZRmb6DSV5tkwvbnB00v9f1LWZdmnXntu3aP8TlL5sFhKNHUeqHJ
         ? ((HUDModule)NativeBridge.module(HUDModule.class))
            .m$$Y2Ci9YjzHLiOT6xJIHBy2XluTe7Ma1hE7EbTY5VPRjEarhFjtxDO78IdyuculUiLVxSXTXxKRmEZHZpUH8dLF9eSdxHaaNdV0(
               ((1357603461 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
                  - ((protectionSeed ^ var1) & 0xFF)
            )
         : Float.intBitsToFloat(
            Integer.reverseBytes(((-1783846704 + (protectionSeed - var1) >>> 6 | -1783846704 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1)
               ^ protectionSeed
         );
      return (Float)this.m$$n4fw2QpkVN38cotJaAQTB0hrU9ir2t5JYKPGg2wK5qY0W5XzMJif8d4IB68mMOSR961tbrKcGSDxTsKorgh46juIQamOwPl33.getValue() * var2;
   }

   public boolean m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(double var1, double var3, int var5) {
      if (!this.m$$WPTO8ZKuIItSn2joYwdPyMtMoAKoItMQuM38zgLf84s9oPkGhiddGlS2PnFXVYLiYaXII01dezSQGySuqU3aIRtManCdGWHfv) {
         return false;
      }

      float[] var6 = this.m$$28CpJ1c1xQM1V3BjvJQAwCpxrYQOiaFiaUMG00eAF9oH9ur2AuSRzXOcsIEpuoVnZG8BVtwciZBEaAw1TL33woAWPEdBjJnoo();
      float var7 = this.m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd()
         + Math.max(
            var6[0],
            Float.intBitsToFloat(
               (
                     (((1914676991 ^ protectionSeed + var5) >>> 7 | (1914676991 ^ protectionSeed + var5) << 25) ^ var5) >>> 3
                        | (((1914676991 ^ protectionSeed + var5) >>> 7 | (1914676991 ^ protectionSeed + var5) << 25) ^ var5) << 29
                  )
                  ^ protectionSeed
            )
         );
      float var8 = this.m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK()
         + Math.max(
            var6[1],
            Float.intBitsToFloat(
               Integer.reverse(
                     ((Integer.reverseBytes(-88057525) ^ var5 - 37) + 43 << 16 | (Integer.reverseBytes(-88057525) ^ var5 - 37) + 43 >>> 16) ^ 2016707979
                  )
                  - 37
            )
         );
      return var1 >= var7 - Float.intBitsToFloat((723578533 ^ var5 >>> 4) - 523102836 ^ protectionSeed & var5)
         && var1 <= var7
         && var3
            >= var8
               - Float.intBitsToFloat(
                  ((1650334347 + (protectionSeed ^ var5) ^ 21) >>> 10 | (1650334347 + (protectionSeed ^ var5) ^ 21) << 22) - (var5 << 18) ^ 252088492
               )
         && var3 <= var8;
   }
}

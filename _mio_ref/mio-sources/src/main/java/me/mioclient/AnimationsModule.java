package me.mioclient;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.entity.EndCrystalEntityRenderer;
import net.minecraft.client.render.entity.EntityRenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class AnimationsModule extends Module {
   private static final double m$$3ZloXgOe8mh40lXdYN2pwWgMXtfhnWDd9nls7pYkego625qPu6D7QyW6XEzc8bYOv1CQkfLwuoOuw6aekK0wY8tMzIovce8Ea = 1.0;
   private static final double m$$3TCpCaciD8yxs3IO9sGpHZRuisiH4nD9foJ5CmszO3ygKwyEABZdXdXDgCxBM53bul4aXVJtNOjwuBuVuq2N2xMVLtYtvKcDe = 0.7;
   private MioType0042 m$$rd3wXpvaLs5CXGbI8qdpKyYdJ6BcmDST9GWOJAFEEJzRATUy1PdJNlz1byPPQsFd22jW9ofCau1thzlrliUNyjHBvTf34Htdx;
   public MioType0042 m$$UOBNyaPfLw8PgquqwDHiNZeXD2BUawqY9fHcPlWURQE1D3FO8R5ZI0mKa9FIwvKqa00JU4E0RXZmZTSfz2iHdadlr2tnjr0zn;
   public MioType0042 m$$2OK084fCRbzgqexSV3y1ssyKdHrBuWKLYiWgnOz9r5zQQCQSEjnEkaQs0z1PcXVTHCLoPsH6wXCym4mtqkm23Yon3khgtIXa9;
   public MioType0042 m$$bPmqQKnZTWxWvN74OamSoBIXDHCMwLK53ZvwkPUSukBtVjxttZUArb5YbqdykYWOabk9Yz0HFbgZpGiBTBLJpkpijNYgTZcCA;
   public MioType0042 m$$ZsIBwgld5r5jrhDTwssTzgHKKYXfkzTGJGeQPmPjHXzqSV991YgHZMuy9vPJIu6fhEUMOFBHbmgTvCGSWTNZ18YJlHCGCNNsl;
   private MioType0042 m$$RTth7K0U5lAzLY2kZeT9dc22JU90VIXezaNKenkZajDOGIDtSUFWXLlo4XXzeBu1CVOZRcdimN3C6HxxR0IA74e6JS2DxJnDS;
   private MioType0042 m$$aCRe2n7cMsVrWHN0gd0NJIZW9xYcQBIPJp5BQtLtcyZhLktMGX6qzEpsRJf4KGSdfFBXLMmyiGgi9vavEjkYU5rnCw86SkzDG;
   private MioType0042 m$$UUPfrx4PwqSTqrzzWxP8yoKC7Y2qdqMROzAwKh9IVADcly8FQE0YjSNOs12wi3RAN7QBffSnD9RkW8AK8wILDmeRSJ6JCOAr5;
   private MioType0042 m$$pTvSjs387YwYV4uQZFMzgNSxSo6fPpqUV9PlcfQnpcO7BmTvSksyTZv4A3J6NbSbT4ikVp0NzYCSS92HebIsgDemclzz5rQxz;
   private MioType0042 m$$4SuLwO4LEKeRi6Nq4BMwJDwwMxHeWI9TA0faKybwDpIBn42UVo6tDaxml61UlDfgmTzjJBQjaymRwjIF73xW0AQJPRsIUyOBp;
   public MioType0042 m$$9i2Z42se8ozZlIQHXQfUHibhBbJgV34i3aVs9EXkSP380htOddmRUhooUPCSmTBZX1m1QcB9yo1xx6tQMMAJ533MatMijnHAd;
   public MioType0042 m$$kwkwPQgFrvDjJ7kh32IU3wHes8tdLrN3jSE7L7fR04oLEFI64HRHnnKAW7GclSpvC0oXo3pzCIjMl8OPv8EaMSysZ9nqdGYqu;
   public MioType0042 m$$JgfUdMuWr9a0FKZiF83qCzEOvaSlARkeGRXRj7yh15s7nLExf3bgRh6NqhoqR93XRj6zB9doRMVfT8aj6jlLlLvz02DvMADkl;
   public MioType0042 m$$H6470SYGl46O0FQVHgZFforYEDMi72Ko9pEAik4EUp9UT2RxVIWrYHmTGfPc1s9F1pSs8WVUr9DOFjzzssz5KGz09E3Ez5CTi;
   private boolean m$$Vj5Om7tlvCdF13SdCP2QISMll1YsJT7rnXlJOTnfwpbcJK8GPOPVyROwQwaZR4BNc78AWDzz4wZhDHlUrL1bGAkGENyKT7wYi;
   private boolean m$$XZG9EAJ0HfV3rdMUKJp9h8NAMs7NX9jnLu0bpKYjlTaDWAlwBDS5Q4rKmfqNI1H8gbT2ckKkoAlqMz0aWqdt3QuljPuUyYCW9;
   private Vec3d m$$AgffzfTuV1hZQgjigcFQEkvokAMARMyehj8DKMYLAQmhAFQdIlKC3jLfLtBHZFBMOSTeRYW9iQGAOKJb0fVEXui7eZqAXC3z9;
   private Vec3d m$$MxpzxYeZVjkUPXUCECoVyZke7PwAVagsQCAWMKzUJWa2YdIuCi1FOb9gPZdjg0adujYkt82XC5aHtFUIo4xUI9w9kqdLsmOqc;
   private static int protectionSeed = 1459834482;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public AnimationsModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.RENDER);
      AnimationsModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      MioType0042 var10000 = this.m$$UOBNyaPfLw8PgquqwDHiNZeXD2BUawqY9fHcPlWURQE1D3FO8R5ZI0mKa9FIwvKqa00JU4E0RXZmZTSfz2iHdadlr2tnjr0zn;
      Runnable var3 = this::m$$I6xZ2RMGci8n7vSn0W0tfP0lAnmzlqupIydM6uY7hAMn9PCKzqc3yzRtq2wXTrfh66iFKGnSgqcSYuIJpUO235usrgAQBUwXW;
      MioType0042 var2 = var10000;
      var2.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var3);
   }

   @Override
   public void onDisable() {
      AnimationsModule var1 = this;
      var1.m$$I6xZ2RMGci8n7vSn0W0tfP0lAnmzlqupIydM6uY7hAMn9PCKzqc3yzRtq2wXTrfh66iFKGnSgqcSYuIJpUO235usrgAQBUwXW();
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = 100)
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType0776 var1) {
      MioType0042 var6 = this.m$$rd3wXpvaLs5CXGbI8qdpKyYdJ6BcmDST9GWOJAFEEJzRATUy1PdJNlz1byPPQsFd22jW9ofCau1thzlrliUNyjHBvTf34Htdx;
      Boolean var7 = (Boolean)var6.getValue();
      if (var7) {
         GameOptions var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options;
         Perspective var9 = var8.getPerspective();
         if (var9.isFirstPerson()) {
            if (this.m$$AgffzfTuV1hZQgjigcFQEkvokAMARMyehj8DKMYLAQmhAFQdIlKC3jLfLtBHZFBMOSTeRYW9iQGAOKJb0fVEXui7eZqAXC3z9 != null
               && this.m$$MxpzxYeZVjkUPXUCECoVyZke7PwAVagsQCAWMKzUJWa2YdIuCi1FOb9gPZdjg0adujYkt82XC5aHtFUIo4xUI9w9kqdLsmOqc != null) {
               ClientPlayerEntity var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               if (!((PlayerEntity)var10).getAbilities().flying) {
                  MioType0776 var11 = var1;
                  float var2 = var11.m$$uQl6C9cOXoq4faCklD5MBDxRwe2uJjm3uuRR9s0t0dUIjWmf95OhIuqDaLW6rfbTPHF7GHjXEQG9Wd8kPvh7Aic0ZqK7bce6o();
                  double var14 = var2;
                  Vec3d var13 = this.m$$AgffzfTuV1hZQgjigcFQEkvokAMARMyehj8DKMYLAQmhAFQdIlKC3jLfLtBHZFBMOSTeRYW9iQGAOKJb0fVEXui7eZqAXC3z9;
                  Vec3d var12 = this.m$$MxpzxYeZVjkUPXUCECoVyZke7PwAVagsQCAWMKzUJWa2YdIuCi1FOb9gPZdjg0adujYkt82XC5aHtFUIo4xUI9w9kqdLsmOqc;
                  Vec3d var3 = var12.lerp(var13, var14);
                  GameRenderer var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
                  Camera var4 = var16.getCamera();
                  float var19 = var4.cameraY;
                  float var18 = var4.lastCameraY;
                  float var17 = var2;
                  float var5 = MathHelper.lerp(var17, var18, var19);
                  double var10003 = var5;
                  double var25 = 0.0;
                  double var23 = var10003;
                  double var21 = 0.0;
                  Vec3d var20 = var3;
                  Vec3d var28 = var20.add(var21, var23, var25);
                  MioType0776 var27 = var1;
                  var27.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(var28);
                  MioType0776 var29 = var1;
                  var29.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
               }
            }
         }
      }
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType0320 var1) {
      ClientPlayerEntity var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var2 = ((Entity)var11).getEntityPos();
      MioType0042 var12 = this.m$$rd3wXpvaLs5CXGbI8qdpKyYdJ6BcmDST9GWOJAFEEJzRATUy1PdJNlz1byPPQsFd22jW9ofCau1thzlrliUNyjHBvTf34Htdx;
      Boolean var13 = (Boolean)var12.getValue();
      if (var13
         && this.m$$AgffzfTuV1hZQgjigcFQEkvokAMARMyehj8DKMYLAQmhAFQdIlKC3jLfLtBHZFBMOSTeRYW9iQGAOKJb0fVEXui7eZqAXC3z9 != null
         && this.m$$MxpzxYeZVjkUPXUCECoVyZke7PwAVagsQCAWMKzUJWa2YdIuCi1FOb9gPZdjg0adujYkt82XC5aHtFUIo4xUI9w9kqdLsmOqc != null) {
         double var5;
         double var7;
         label30: {
            this.m$$MxpzxYeZVjkUPXUCECoVyZke7PwAVagsQCAWMKzUJWa2YdIuCi1FOb9gPZdjg0adujYkt82XC5aHtFUIo4xUI9w9kqdLsmOqc = this.m$$AgffzfTuV1hZQgjigcFQEkvokAMARMyehj8DKMYLAQmhAFQdIlKC3jLfLtBHZFBMOSTeRYW9iQGAOKJb0fVEXui7eZqAXC3z9;
            int var16 = -701744804;
            Vec3d var15 = var2;
            Vec3d var14 = this.m$$AgffzfTuV1hZQgjigcFQEkvokAMARMyehj8DKMYLAQmhAFQdIlKC3jLfLtBHZFBMOSTeRYW9iQGAOKJb0fVEXui7eZqAXC3z9;
            double var3 = MioType0527.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var14, var15, var16);
            double var17 = var2.y - this.m$$AgffzfTuV1hZQgjigcFQEkvokAMARMyehj8DKMYLAQmhAFQdIlKC3jLfLtBHZFBMOSTeRYW9iQGAOKJb0fVEXui7eZqAXC3z9.y;
            var5 = Math.abs(var17);
            long var19 = 4613937818241073152L;
            double var25 = 3.0;
            double var23 = var3;
            boolean var22 = this.m$$XZG9EAJ0HfV3rdMUKJp9h8NAMs7NX9jnLu0bpKYjlTaDWAlwBDS5Q4rKmfqNI1H8gbT2ckKkoAlqMz0aWqdt3QuljPuUyYCW9;
            AnimationsModule var21 = this;
            this.m$$XZG9EAJ0HfV3rdMUKJp9h8NAMs7NX9jnLu0bpKYjlTaDWAlwBDS5Q4rKmfqNI1H8gbT2ckKkoAlqMz0aWqdt3QuljPuUyYCW9 = var21.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var22, var23, var25
            );
            long var27 = 4615063718147915776L;
            double var33 = 3.5;
            double var31 = var5;
            boolean var30 = this.m$$Vj5Om7tlvCdF13SdCP2QISMll1YsJT7rnXlJOTnfwpbcJK8GPOPVyROwQwaZR4BNc78AWDzz4wZhDHlUrL1bGAkGENyKT7wYi;
            AnimationsModule var29 = this;
            this.m$$Vj5Om7tlvCdF13SdCP2QISMll1YsJT7rnXlJOTnfwpbcJK8GPOPVyROwQwaZR4BNc78AWDzz4wZhDHlUrL1bGAkGENyKT7wYi = var29.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var30, var31, var33
            );
            long var35 = 4607182418800017408L;
            double var39 = var3;
            double var37 = 1.0;
            var7 = Math.min(var37, var39) / var3;
            double var41 = var7;
            if (!Double.isNaN(var41)) {
               long var43 = 4634204016564240384L;
               if (!(var3 > 64.0)) {
                  if (this.m$$XZG9EAJ0HfV3rdMUKJp9h8NAMs7NX9jnLu0bpKYjlTaDWAlwBDS5Q4rKmfqNI1H8gbT2ckKkoAlqMz0aWqdt3QuljPuUyYCW9) {
                     long var47 = 4617315517961601024L;
                     double var51 = var3;
                     double var49 = 5.0;
                     var7 = Math.min(var49, var51) / var3;
                  }
                  break label30;
               }
            }

            long var45 = 4607182418800017408L;
            var7 = 1.0;
         }

         long var53 = 4604480259023595110L;
         double var57 = var5;
         double var55 = 0.7;
         double var9 = Math.min(var55, var57) / var5;
         double var59 = var9;
         if (Double.isNaN(var59) || this.m$$Vj5Om7tlvCdF13SdCP2QISMll1YsJT7rnXlJOTnfwpbcJK8GPOPVyROwQwaZR4BNc78AWDzz4wZhDHlUrL1bGAkGENyKT7wYi) {
            long var61 = 4607182418800017408L;
            var9 = 1.0;
         }

         double var67 = var2.x;
         double var65 = this.m$$AgffzfTuV1hZQgjigcFQEkvokAMARMyehj8DKMYLAQmhAFQdIlKC3jLfLtBHZFBMOSTeRYW9iQGAOKJb0fVEXui7eZqAXC3z9.x;
         double var63 = var7;
         double var10003 = MathHelper.lerp(var63, var65, var67);
         double var73 = var2.y;
         double var71 = this.m$$AgffzfTuV1hZQgjigcFQEkvokAMARMyehj8DKMYLAQmhAFQdIlKC3jLfLtBHZFBMOSTeRYW9iQGAOKJb0fVEXui7eZqAXC3z9.y;
         double var69 = var9;
         double var10004 = MathHelper.lerp(var69, var71, var73);
         double var79 = var2.z;
         double var77 = this.m$$AgffzfTuV1hZQgjigcFQEkvokAMARMyehj8DKMYLAQmhAFQdIlKC3jLfLtBHZFBMOSTeRYW9iQGAOKJb0fVEXui7eZqAXC3z9.z;
         double var75 = var7;
         this.m$$AgffzfTuV1hZQgjigcFQEkvokAMARMyehj8DKMYLAQmhAFQdIlKC3jLfLtBHZFBMOSTeRYW9iQGAOKJb0fVEXui7eZqAXC3z9 = new Vec3d(
            var10003, var10004, MathHelper.lerp(var75, var77, var79)
         );
      } else {
         this.m$$MxpzxYeZVjkUPXUCECoVyZke7PwAVagsQCAWMKzUJWa2YdIuCi1FOb9gPZdjg0adujYkt82XC5aHtFUIo4xUI9w9kqdLsmOqc = this.m$$AgffzfTuV1hZQgjigcFQEkvokAMARMyehj8DKMYLAQmhAFQdIlKC3jLfLtBHZFBMOSTeRYW9iQGAOKJb0fVEXui7eZqAXC3z9 = var2;
      }
   }

   public boolean m$$7QiTFB9SrtjAfiupMx2iTNVbOhg2oKq8ZxxTwev6WhoRmyz6FRQBHD9pb8nOj7OKujateFFUUCYTcXJSmGzlT5wFz2bSBeZFM(int var1) {
      AnimationsModule var2 = this;
      if (var2.isToggled()) {
         MioType0042 var3 = this.m$$9i2Z42se8ozZlIQHXQfUHibhBbJgV34i3aVs9EXkSP380htOddmRUhooUPCSmTBZX1m1QcB9yo1xx6tQMMAJ533MatMijnHAd;
         Boolean var4 = (Boolean)var3.getValue();
         if (var4) {
            MioType0042 var5 = this.m$$H6470SYGl46O0FQVHgZFforYEDMi72Ko9pEAik4EUp9UT2RxVIWrYHmTGfPc1s9F1pSs8WVUr9DOFjzzssz5KGz09E3Ez5CTi;
            Float var6 = (Float)var5.getValue();
            float var10000 = var6;
            int var7 = (
                  (((-71330606 ^ protectionSeed + var1) >>> 7 | (-71330606 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
                     | (((-71330606 ^ protectionSeed + var1) >>> 7 | (-71330606 ^ protectionSeed + var1) << 25) ^ var1) << 29
               )
               ^ protectionSeed;
            if (var10000 != Float.intBitsToFloat(var7)) {
               return true;
            }
         }
      }

      return false;
   }

   public boolean m$$WGi0ld58JUZ1Ytl9dOasz3fSYZzRzWiXskP2rb6yzrEs6U3xnMlcrhwkENrH7hQU1QXDdjc2gmLTN9dVlweAIpraTJ7ePomre(int var1) {
      AnimationsModule var2 = this;
      if (var2.isToggled()) {
         MioType0042 var3 = this.m$$9i2Z42se8ozZlIQHXQfUHibhBbJgV34i3aVs9EXkSP380htOddmRUhooUPCSmTBZX1m1QcB9yo1xx6tQMMAJ533MatMijnHAd;
         Boolean var4 = (Boolean)var3.getValue();
         if (var4) {
            MioType0042 var5 = this.m$$kwkwPQgFrvDjJ7kh32IU3wHes8tdLrN3jSE7L7fR04oLEFI64HRHnnKAW7GclSpvC0oXo3pzCIjMl8OPv8EaMSysZ9nqdGYqu;
            Boolean var6 = (Boolean)var5.getValue();
            if (var6) {
               return true;
            }
         }
      }

      return false;
   }

   public boolean m$$vzOx0clR4jObA5xhy0T0k4U5JUq8rtj6QeBLnZMfQkUJwOZOVp5EYH29tvfS3ObEYxS2euWG6uaTbuZ1kuuBryGtL4pynJ4Ib(int var1) {
      AnimationsModule var2 = this;
      if (var2.isToggled()) {
         MioType0042 var3 = this.m$$9i2Z42se8ozZlIQHXQfUHibhBbJgV34i3aVs9EXkSP380htOddmRUhooUPCSmTBZX1m1QcB9yo1xx6tQMMAJ533MatMijnHAd;
         Boolean var4 = (Boolean)var3.getValue();
         if (var4) {
            MioType0042 var5 = this.m$$JgfUdMuWr9a0FKZiF83qCzEOvaSlARkeGRXRj7yh15s7nLExf3bgRh6NqhoqR93XRj6zB9doRMVfT8aj6jlLlLvz02DvMADkl;
            Boolean var6 = (Boolean)var5.getValue();
            if (var6) {
               return true;
            }
         }
      }

      return false;
   }

   public boolean m$$jnYUPmbSxWTaNP3XLHnsofrDvm5zmiwbyMkPVnvM9gY3dZq2Q5jrf3iEzvICFmATJU4Ssfvs0yFXF1l3WN3E7r1q8aaRxoafF(int var1) {
      AnimationsModule var2 = this;
      if (var2.isToggled()) {
         MioType0042 var3 = this.m$$UOBNyaPfLw8PgquqwDHiNZeXD2BUawqY9fHcPlWURQE1D3FO8R5ZI0mKa9FIwvKqa00JU4E0RXZmZTSfz2iHdadlr2tnjr0zn;
         Boolean var4 = (Boolean)var3.getValue();
         if (var4) {
            return true;
         }
      }

      return false;
   }

   public boolean m$$AcykhH1Z6oaECx7ss6rM7O5uDmRPkne5gIQwRjolmdpjFxyoF3ki0DoYbCtlBNdvP8uGxpGUQrJDxxXfqUkra5oAvDVcyPk2z(int var1, int var2) {
      AnimationsModule var3 = this;
      if (!var3.isToggled()) {
         return false;
      }

      return switch (var1) {
         case 0 -> {
            int var5 = ((1838270162 - (protectionSeed ^ var2) ^ var2 + 31) >>> 13 | (1838270162 - (protectionSeed ^ var2) ^ var2 + 31) << 19) ^ 1459834499;
            AnimationsModule var4 = this;
            yield var4.m$$6cqcbk8ETSPsmFGs9GmixuCOOulxWiTxiu7XFGlinJpWZsvtKJgOw2cp9Tm2QyDpjwJ6obEmQ1Y4sehpu2Xx7Cil8T8s93GXq(var5);
         }
         case 1 -> {
            int var7 = ((1232336645 + var2 >>> 5 | 1232336645 + var2 << 27) ^ var2 >>> 8) - protectionSeed;
            AnimationsModule var6 = this;
            yield var6.m$$an5ov8cC2cIYyRq1ZbUmiUgB85f2TXfqpK1xRCQ7LZVjXio1fyLsIyDIVu5lhRhVCJPVbV9Exx0dFcxOkIk9RFBqGtYKGF1W3(var7);
         }
         case 2 -> {
            int var9 = (1153523752 ^ protectionSeed & var2) - (protectionSeed ^ var2) ^ (protectionSeed | var2);
            AnimationsModule var8 = this;
            yield var8.m$$7GInIL6UeVyV8GHjy7TIhhdW1K1ZOSMPEKhzDtMogx6IrKDUygiomBkwXb1mu9yPEmm5mJedKLZHzvyQk6VecOq7hZXHI6O3z(var9);
         }
         case 3 -> {
            int var11 = ((699194166 - (protectionSeed ^ var2) ^ var2 + 31) >>> 13 | (699194166 - (protectionSeed ^ var2) ^ var2 + 31) << 19) ^ 1459834499;
            AnimationsModule var10 = this;
            yield var10.m$$ew3pK6FsDz0RGUZgDW5t6fLdNPKOVZDLcpwFOiqcAdGCMAUXYa7okHZZhLvzZb8ZsGkizfoCnqJfqjvqoz9gGbzcK9AV2cngQ(var11);
         }
         default -> false;
      };
   }

   public boolean m$$7GInIL6UeVyV8GHjy7TIhhdW1K1ZOSMPEKhzDtMogx6IrKDUygiomBkwXb1mu9yPEmm5mJedKLZHzvyQk6VecOq7hZXHI6O3z(int var1) {
      int var3 = (1737467280 ^ var1 >>> 4) - -1544370636 ^ protectionSeed & var1;
      AnimationsModule var2 = this;
      if (var2.m$$jnYUPmbSxWTaNP3XLHnsofrDvm5zmiwbyMkPVnvM9gY3dZq2Q5jrf3iEzvICFmATJU4Ssfvs0yFXF1l3WN3E7r1q8aaRxoafF(var3)) {
         MioType0042 var4 = this.m$$aCRe2n7cMsVrWHN0gd0NJIZW9xYcQBIPJp5BQtLtcyZhLktMGX6qzEpsRJf4KGSdfFBXLMmyiGgi9vavEjkYU5rnCw86SkzDG;
         Boolean var5 = (Boolean)var4.getValue();
         if (!var5) {
            return true;
         }
      }

      return false;
   }

   public boolean m$$an5ov8cC2cIYyRq1ZbUmiUgB85f2TXfqpK1xRCQ7LZVjXio1fyLsIyDIVu5lhRhVCJPVbV9Exx0dFcxOkIk9RFBqGtYKGF1W3(int var1) {
      int var3 = (-617484868 + (var1 & 3) ^ 512) - (var1 & 65536) ^ 16777216;
      AnimationsModule var2 = this;
      if (var2.m$$jnYUPmbSxWTaNP3XLHnsofrDvm5zmiwbyMkPVnvM9gY3dZq2Q5jrf3iEzvICFmATJU4Ssfvs0yFXF1l3WN3E7r1q8aaRxoafF(var3)) {
         MioType0042 var4 = this.m$$UUPfrx4PwqSTqrzzWxP8yoKC7Y2qdqMROzAwKh9IVADcly8FQE0YjSNOs12wi3RAN7QBffSnD9RkW8AK8wILDmeRSJ6JCOAr5;
         Boolean var5 = (Boolean)var4.getValue();
         if (!var5) {
            return true;
         }
      }

      return false;
   }

   public boolean m$$ew3pK6FsDz0RGUZgDW5t6fLdNPKOVZDLcpwFOiqcAdGCMAUXYa7okHZZhLvzZb8ZsGkizfoCnqJfqjvqoz9gGbzcK9AV2cngQ(int var1) {
      int var3 = (-2075620318 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
      AnimationsModule var2 = this;
      if (var2.m$$jnYUPmbSxWTaNP3XLHnsofrDvm5zmiwbyMkPVnvM9gY3dZq2Q5jrf3iEzvICFmATJU4Ssfvs0yFXF1l3WN3E7r1q8aaRxoafF(var3)) {
         MioType0042 var4 = this.m$$pTvSjs387YwYV4uQZFMzgNSxSo6fPpqUV9PlcfQnpcO7BmTvSksyTZv4A3J6NbSbT4ikVp0NzYCSS92HebIsgDemclzz5rQxz;
         Boolean var5 = (Boolean)var4.getValue();
         if (!var5) {
            return true;
         }
      }

      return false;
   }

   public boolean m$$6cqcbk8ETSPsmFGs9GmixuCOOulxWiTxiu7XFGlinJpWZsvtKJgOw2cp9Tm2QyDpjwJ6obEmQ1Y4sehpu2Xx7Cil8T8s93GXq(int var1) {
      int var2 = (-306058834 ^ var1 << 3) + 5702478 ^ var1;
      int var4 = Integer.reverse(var2) - protectionSeed;
      AnimationsModule var3 = this;
      if (var3.m$$jnYUPmbSxWTaNP3XLHnsofrDvm5zmiwbyMkPVnvM9gY3dZq2Q5jrf3iEzvICFmATJU4Ssfvs0yFXF1l3WN3E7r1q8aaRxoafF(var4)) {
         MioType0042 var5 = this.m$$4SuLwO4LEKeRi6Nq4BMwJDwwMxHeWI9TA0faKybwDpIBn42UVo6tDaxml61UlDfgmTzjJBQjaymRwjIF73xW0AQJPRsIUyOBp;
         Boolean var6 = (Boolean)var5.getValue();
         if (!var6) {
            return true;
         }
      }

      return false;
   }

   private boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(boolean var1, double var2, double var4) {
      if (!(var2 > var4)) {
         int var6 = -2002170807;
         if (!MioType0342.m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK(var6)) {
            long var7 = 4591870180066957722L;
            if (var2 < 0.1) {
               return false;
            }

            return var1;
         }
      }

      return true;
   }

   public void m$$I6xZ2RMGci8n7vSn0W0tfP0lAnmzlqupIydM6uY7hAMn9PCKzqc3yzRtq2wXTrfh66iFKGnSgqcSYuIJpUO235usrgAQBUwXW() {
      EndCrystalEntity var1 = new EndCrystalEntity(
         EntityType.END_CRYSTAL, m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world
      );
      MinecraftClient var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
      EntityRenderManager var10000 = var3.getEntityRenderDispatcher();
      EndCrystalEntity var5 = var1;
      EntityRenderManager var4 = var10000;
      EndCrystalEntityRenderer var2 = (EndCrystalEntityRenderer)(java.lang.Object)(var4.getRenderer((Entity)var5));
      var2.model.cube.hidden = false;
      var2.model.innerGlass.hidden = false;
      var2.model.outerGlass.hidden = false;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "Bi\u00c8\u00c6\u0097\u00f5=\u0089NI\u0083\u0094\u00ba\u001cjYzak\u00e2H\u00e8-\u0088\u008f\u00e0|", "\u00d0\u00c2\u001a\u0096ff\u00e8Y7\u00da"
      };
      e = var0;
      String[] var1 = new String[2];
      f = var1;
      long[] var2 = new long[]{
         -2485572106488791708L,
         -3810271758201798900L,
         -7271771394229490619L,
         4112552180413351472L,
         -8986369493574658133L,
         3183224054076011098L,
         5171295398136275655L,
         -1319561533578189105L,
         -1930248834802460138L,
         3220893224767124703L,
         -3666520278961492310L,
         8730337756451075681L,
         2365500121164489623L,
         9140735652322459848L,
         -1338512691564623854L,
         4958684675083932971L,
         2841138318382516005L,
         4553992149797817802L,
         -41404905670928284L,
         7143801408821653939L,
         -3684226671126329592L,
         -6958407609507892342L,
         -4013972347960033207L,
         8485622742805979311L,
         -792341655892712877L,
         7501863197971598117L,
         -6388831848939824818L,
         -5332859149530881913L,
         1990780690833595901L,
         4966422778188178540L,
         1515721742081406424L,
         6451426786728462457L,
         1136704541723213647L,
         -1380080545652543842L,
         2326864853739849953L,
         1275089062208269124L,
         -6638310428289142137L,
         3119268945537312662L,
         6872887054240803778L,
         -123505332104129312L,
         -4496656509450381647L,
         942962541608607495L
      };
      g = var2;
      Integer[] var3 = new Integer[42];
      h = var3;
      long[] var4 = new long[]{
         7377763169610204798L,
         5761986662847025992L,
         3683579804770138455L,
         5046160360876057294L,
         561962412882519335L,
         175507221918755419L,
         5216237692950809663L,
         2901881771996337110L,
         1780291983673819754L,
         2639243101028581373L,
         6554819264502541741L,
         8844004397326186212L
      };
      i = var4;
      Long[] var5 = new Long[12];
      j = var5;
      Object[] var6 = new Object[]{
         ";^\u0011E\u001dm5WVM\u001avxV\u001b\f1A!~ZD?4\u0019Vz\u001b\u0018E9_nN::`|[C\rS$\fH\\Al4HW~=G\u0018]Yo6M\u0014\fJB6M\u000e\u007fXB\u0015Q%Zko5U\u0013LV\u00109K\u0007YTi>5d\\W~B[\"kuD\u0013dbn\be8g\u0002\u0002ze5",
         long.class,
         int.class,
         "`\n}\u001e0yk\u0005lQZz\u007f\tg\u001a",
         double.class,
         "jZ\u0016\\\u001fjdSQT\u0018q)R\u001c\u0015,1pjJY\fDIOpG\u0012Ptm\u0001c:`4JS\\/jS\rNd76LU~|A@}Rw@?I0]VPBgtni~<jekvZ\u0004@fgYI$lh\u000fBUGo1Em\u0005\u001d0INR\u0002\u0006VozZ\u0004 ta\\ib$",
         boolean.class,
         "9\u0011}',I2\u001elh@J<\u001cn'l",
         "t]@n\u0006#\u007fRQ!a!jYQjZ",
         "\u000e\u0007~Hn\u0010\u0000\u000e9@i\u000bM\u000ft\u00017(-8$\u007f4\u001e&\biR4FQP8NK\u0005\t\u0012\u0004kQ\u0010P'\u0018bO\u000f\u0011\u0005#kt\u0016\u001a/\u001cFn29\u0012;P]\u0011[\n`V3\u0017'\u000ebtf*\u00176\u0016\u0011F\u0014,\u00014UAM91\b`_/*:icN4,ZfBv\u0007\u000e\r7lc",
         "Kc^\u000bs\b@lOD\u0012\u0006KgK\u001e",
         "\u0019Q\u0007E1\"\u0019Q\u0010\u0019=-\u0003\u001a\u0010\u0007=8\u0004k@Zi",
         "r7dfLlr7s:@ch|s$@vo\r%|\u0018=",
         "P(as3\nP(v/?\u0005Jcv1?\u0010M\u0012&hmQ",
         float.class,
         "\u0003bIx\u000f\u0011\u0003b^$\u0003\u001e\u0019)^:\u0003\u000b\u001eX\u000fbQ",
         "Gz6l0pGz!0<\u007f]1!.<jZ@uvk",
         ")&6\u0014%X)&!H)W3m!V)B4\u001cs\f}\u0007",
         "6Z7I'i8SpA ruR=\u0000\u007fK\rM*A\u0004\\<gmi\u0018l:\u0007Mf\u001e08W[}<~\u0018\bX\u001d\u000b|\u001e[OW#j.jLa(`i\u000b\\\u0014 w7\u000ezW\"1*\u000bMh{D)r.L<Q\u0012\u000e}]\tr\u0017zIV7A\fskv#bm[ta!n\u001f\u0007a\u0013'",
         void.class,
         "YN\u0014\u0018snWGS\u0010tu\u001aF\u001eQHH\rYh\u0011NlCMC<Ud\u0002FQ:Ko\u0005RN9YGA_u\u001cuw]mQ4/Nnr[\u0010\\n[AY#+f}\u0012H\u0018wo{Ms\u0016Rr\u0001r\nE.v\u0004\u001er:\"pm~S#^R\u0004\u0018^=pt{\u001ak\u0004x7\u0000[_\u001e~",
         "\u0018\u0006F:40\u0018\u0006Qf8?\u0002MQx8*\u0005<\u0005!n",
         "*]{\u0012\u001c'*]lN\u0010(0\u0016lP\u0010=7g;\rIz",
         "\u0005+\u0018YjA\u000b\"_QmZF#\u0012\u0010B~[\u007ftrkL:vxq3M\u0006\u0019O\\m\u001d\u001dwBxTM$\"TfgB]&}\u0002y`\u0006\"RL7z+!TF6\u0018#!NPmE \u0003xfm[P{GSI\u001b\u000b\u0005\u0001d6\u001e\u0019\u001d\u0001~@^P\u000fYuQ]0:[wf\u001a_\"\u000eb[",
         "\u0005n\u0007ml%\u000ea\u0016\"\u0010<\u0001a\u0010n.,",
         "4Kjj\u001eT:B-b\u0019OwC`#4w\rh53Ol;d,rDX\u0011~\u0006W/}(h=5\u0005mn^#L=\n?{<P9W \u001f)k#n\bm\u0003K\u001bb\u0003Vpd\u0004\u000b?W=Q\u0013p\u000fx0tD| [\u0002M>L/J/W H\u0017d c\u0004r\u0015O04/W<{<7F",
         "\u001b<}w\u0002\u0015\u00103l8a\u0018\u00055",
         "R\u0007VV\b\u001a\\\u000e\u0011^\u000f\u0001\u0011\u000f\\\u001f(,\u0006(3I\u0000CM%KO2\u0014l[\u001ac\f&\\ \u001ea\u0006 \u00073.L-=|T\fp36H54K\u0007Dn37\u000e/8kT7q5\rZ2\u0001\u0002';JP)WW \n Kq\u00104G\u0011;}\u000b\u0013i\u0004\nr\u000f\u0014{(\u0015cT9o1\fv\u0019",
         "nR\u007f\u0006\u0018/e]nIp/kR}",
         " jN\u000f\u001a\u000b jYS\u0016\u0004:!YM\u0016\u0011=P\t\u0010G",
         "\r8\u007f,\u001dj\r8hp\u0011e\u0017shn\u0011p\u0010\u00023;H",
         "VRpX)aVRg\u0004%nL\u0019g\u001a%{Kh5D}?",
         "\\#b1,}\\#um rFhus gA\u0019.&v",
         "\u001d\u001c~c$\u0019\u0013\u0000#{^\u001dQM~`.2F\u0003 `\u0017%B%;p29D\u000f3c'2\u0000\\\u0011f9\u0015F,(z\u001c\u0019\u001c\b\"}8\u0012\u001c\u0002\u0003!\u0018\"0\u0001\u000f+$;A\b9u\u00102\u001d\u001b\u0006_\u0000\u001e,!!`%I\u000f\n\u0005}\"B'3(B\u0005\u001a\u0002&,F\u0017 ,\u0019\n^5D\u001c\u0007\u0000\u001ag\u0016F\u001f-f`A\u001dQC&o\u0007B\u001b*t5\b\u0003a",
         "XHO/wr_IOjJz_U\u00162&H\r\u0012Oe{\u001f[M\n81#_\u0019IiJ",
         "4\u0005de[~m\u0016:z!r&S nFkF'\u001fmcOp\"\u001cA\u001b*S%%v\u007ffS\u0013%^~x`\u0013\u0006]_+f5;VkGq\u001faNY|e15{]iH\u001f?f\u001cmL\u0003g$\\-v'`@YZr\u0004`Pel`\u0003?rO]N\u0016\u0007%dF7@7dLy{2\b\u001fNlp\u001f?`MjsOZsA/x\u0013<bF/i\u007f",
         "IJ\fJ\u0018\u001fW\n]\u0011&DG\r\u0003MJv\u0013L]\u0013&BT\b\u001eDTP\u0014\u001d]*",
         "\u000e</t\u001as\u0004l\"zxyR~!b\u0014K\u0006<}>I\u001c\u000er~9\u0000~P33hx-O=}}\u001as\u000ep,\u0005Il\u0000>9g\u0017-MoA4\b#\u0003z#jInR\u0002",
         "\u0006k\u0003z:[\u0002?@+A\u0002\u0002s\u001fp-0T2B&yg\u0006k\u0003z:[\u0002?@+A\\\u0005f\u001bs0\u0001\u0000e\u0011\u0017(\u0003\u0013b\u0004+,WP3\u007f",
         "Em\u0006B\u0011O[\u007f\u0019\u0004(OAo5\\TU{t1YOG[\u0013FS\u0013PIoA\u0004H\u001e'\"\u000f\u0002\u0014VE|NOE.",
         "L,GBAB\u00183^\u001d*FY\u0002FLECO2!\u001f\u001bX\u001d$HMAW\\^",
         ":M^65\u0018+\u0018\u0005aQ\u001b1_d6;\u001b?@\u0015k>\u00185$_g8\u0016?U\u0002b;\u001c[",
         "Y-mCNJY)g(gvO\u0000\u0007I^]Tl\f\u0015\fLw\u000e\u0012\u0017lkP5-M\r\u000fw6$Y\rkwk6anCi\u0001kWl{z8=UQp\t;jfX|P\u001e,dOkX\f\npNmg`\u001clPr\b3,Z[\u000et6\u000bxs\\\u000e\u0000\rh^xp!ohER{\u0011VW^\u000b\u000f,lCJ\\7h8\u0013K\\KooH\u00052",
         "\u0002\u007f\u0006YT/\u0006+E\b/v\u0006g\u001aSCDR#A\r/(\u0001r\u001eP^u\u0004q\u00144\u0014y\u0002\u007f\u001eEI|\u0001uz\u000fEz\u000f\u007f\u000bR@y\u0005\u001b\u0013PS~\u0010'\u0017\u0004\u0010/k",
         "\u000f\f\u0005,L\u0011CZD6rD\u001f\u001a@\u001a3GrrA\b\u001f\u007fBhO\u001a2CB\t#\u0014\u0012A_iF\u0016Kstm:\r?bSD3)7F\\FA\u0014\bb\u007fk\u000e:\u0013FV|\u001c*\"K\nS\u0002d\u0003y~S\u001ah\u0017c^Z<\u0011 aAH\u000e\f\u0011\u001fm[\u0014\u0012\u000b\u001eSd/\u00153\u001ft\r\rUKO\bH\u0011)L\u0018S\u0006\u007fiC^\fL\u0016;\u0019QM6",
         "AR\u0005k1\u0001FS\u0005.\f\tFO\\v`;\u0010\n\u0001-=l@\bN(3\u0011\u0011\bC}\f",
         "OYg\u0019u\u0017\u0014\r4_\u0015\u001f\u001c\u001e4\u001cn\bqY7]k\u000b\r^`\u0006%eH\u000eb\u0018{\u0019OY9V\u0015",
         "bJ^ToDr\u0014\u0010O\u001f\u0011#^\u0001\u0015_\n~.RW]\u001aoK\u001eIC=v\u001b\u0016n/\tJ>\u0004PF7A\u001e#\u0015@JM\u000f\u0004U$8_MQQ!/t/\rnY\u0016S1%I^,4\u0012\nf%5U)\u0016\u0014'?724G@\u0015C.\u000bVRJO\u00180S}\u0017w\f\rjA\u001f>\u0010\u000e(v\u0010s\u001f\u0014\u0014rD0NoD\u007fL}\u001e\tUxLlr",
         "\f/A6+.N%\u0013?E/M\fB\u0013Eu\\#O14(Y EUy\u007fIuQ<+%F4+",
         "=G~6wt-\u00190-\u0007!|S2\u0013cz\u001bN$\rW#)C!#L'43r\u000fM\b %0'=9\u0012\u001d*qz9\n%~1?8h\u0013\u0012\u000be\u001b5\u0011~w@$\u0011\u00026\u0006n\u0000\u000fA5$m\u0018\b?\u0001uH\u00042/\u0002\u0013Hu\u000f\u0013\u007f)_:0@\u0006+l|\u0002\u0006\fum/=A(J64oC7(hu\"\u0012O",
         "\u000e\u0000x}!#BV9g\u001fv\u001e\u0016kb\"tL\niO%xsks^f*`P_a~N]p29q)njl}gP\u000bJXOF,vh\\fOrU\u0003lu[hsKNEAn\u000f^b^\u007fMyxZZuM\u0003wrt'\u007f|QrC|RQ\u000bXJUj}FSGP]\u000be9\u0004&}\tDlx!*R\n\u00028.l\r@kjtcL:",
         "9]%i\u001eI+\u001d0*p^7_<s\u001cla\u0012a/p_'Xg.\u0012Uf_=\u0014\u0015\u000b*D;r\u000f\u0007%\u0019\\",
         "d\u0004\u0016{[Y=\u0017Hd!_7\u0002vhEM7~\u0017j\u001c_8\u001dU?\u001dZZ",
         "T9BZJ\u0007\u000e!\u000bLr\u0013\u0006;ZW\u001e!P~\u0002\fNv[>\u0006[\u001e\u001a\u00055Q\u000fr",
         "oy_7\u000fL~,\u0004`kCove7\u0001Ojt\u0014j\u0004L`\u0010^f\u0002Bja\u0003c\u0001H\u000e+\u000fe\u000fB\u007fv\nf\u0005&",
         ">:NI+rrl\u000fS\u0015'.,VVD\u001fZe^ke\u001d^irh.\u0012F@RKr,xLJU(0gaKZd\u0007aXjVk\u00073oe\u000by\u0010{:m\rw8l;U}g<CKzU\\\u001e@]\bkn,|{\fA[\u0012L9P\u000bJ\u00049M\u000bJ,;2i]je%knz0,,9~ZL+{b04\f$==z]^~2|\u0000",
         "-lB|;5,:\u0000-\u000b?w3Zpb3N=Z`fU,eA\"q<~?Nc\u000b",
         "_$siI\u001cUt~g+\u0016\u0003f}\u007fG$W$!#\u0015sUpt|O\u0002\buwv+H\u0004sy|Z\u0015\u0001ps\u0018\u0010\u0019\u0007~yiM\u001c\u0004t\u001d#A\u001a\n~l~D\u0019\u0000\u001a",
         "\u0007&O\u000b\u0004\u0013Kp\u000e\u0011:F\u00170i2kHi!S.\\B[\u007f\\\u0012[^uMl\u0017vYgr\t\u001fG\u0019wWl\u000evECuM\rshTYLI[_FN\r\u000f\u0003\\PN\u0004-_fpMwJa_\u0004aT-PN|GD+jzays\u0019Yq@YR+FxUbNM\u0005eq}pr\u0006\u0012D#O\u001bTHKb5IPJ_xD\u0014UIU\u001c\u000e\u0018SG_mS\u001dPM; \u0004\r\u0005YRr^\u0002D#",
         "\u0007\u0018\u001asI+\u000f\u0017Yvp!JEO\\\u000b\u007f;4GR96-\u0016[~@\u0001\u0007\u0016zL\n\u000f\u00197Zx\u0014#W$dE\n\u0001\u0001W\u0017#1!;\u000eD[K\u001f>4[xO\u0015\u0002\u0014Fn?<[Yb&\u000f\r\u001a\u0012\\\\;\u000bZ2^c><\b\u0003C~>\u0006\"*j@\u0012\nW\u0015~,\u0013673\u0016\u001c\u0019 \u001a\u0004] \u001dtYU&u\u00148\u000b\u0012\u001aq@{Zi\u001frK:\b\u0015\u0018%\u0010tfXV#L<\u0004\u0006\u0017n\u001dD",
         "\u0013\u001c}(\u0003@\r\u000ebn:O\u0015\u0005m+dH\u0015\u001fiW\u000bQN^|5U\u0010\u0003\u000f\u0004",
         "\u001cg}FY)P1<\\g|\fqj@\\accID+k\u0018\u0007Hb5vl\u0002:CYwd1Ag$^~\u000fK{\fa_\u0013@^\u001eri1Ht\"P}\rVVX~C\u001dUm\u0007]^/UUWK[\u0012d^\u0015wG\u0016aF%wY?yF\u0000k\u00112HU\u0015rclNa]rF2^?^w\u001b#iCY @m\u0007\u0003Vf\u001f'nQ\fi^]",
         "YMq[7]U\u0010x]V\u0005\u001e\u0004O\u001cj\u001alTC\u007fi2\tcsH.\u0006hs2~\t#le0x\u0011<\u007f\u0011Pc3\u001e_UF~1*NzEO&!b\u00127vm&xCaH<<\rthhl:\fQL\u0017\u0010.hUvx\f:OFFg+ZT\u0018OV7]LYN\u001a&>`VM&:\u0000\nZf@+\u0007\nK\n",
         "\u001b7\u001e\u001c}|\u001b3\u0014w`\u007f\u0010\u0016X(@yI\u0013o+_G\u001c,h\u0019ZU\b%\\+JX)*y\u0005_m2\u0011}4^=:.\u0014\u001beI\u001f2{\u0015f;\u0012pd(Y<2to*e`M c\u0019V_\u0019w}J}N\u000b5WN:J\u001e\u000fh\u0013I~\b\u0014W\u001blE.\u0005h\r|\u007f\u00119%Hm9\u001a)F\n88\u001fKI\u0017>v\u0019-X\u0010>gu",
         "hv_)!A$ \u001e3\u001f\u0014x`dno#n\u0016`\u001ft\u0010d*\u001a.D\u0017l\u0013\u001d,q)l(l6z\u000305X(^\u00008\t\u001b-NN4\u0005`6.)\u001f\u000fW)tJ%>\u007f,fK+\u001cy*q\u0011jrD\u001e\\>2\u0017J)t*\u00051d\u0012g,\u0013v\u001emb\n.#l\tU,+\u001czPs\u0011l>I6b\u0016l/%",
         "8nJ-Sz>iOe.t8i\u0012;BFl$Ne\u001e\u0011;y\u001e,\u0013,hh\b$.",
         "D:@\u0013JX\u00060\u0012\u001a$\\\u00199E:ED\u0005\u0003M<CE\u0014;Gp[SGgWJOG\u0010_\u0011\u001aM\\\u001a.L\u001fNV~",
         "}\u0004,Tit#\u000f{\u0000\u0005} \u0001pXiOvD(\u00049\u0018qLo\u0000\u007fq#\u0016`A\u0005",
         "f6V\"\u0010\u0010*`\u00178.Ev \u00120WK0o\u001c\u0016r{\u0002wI\u0015a[kCI:^]\u0011Kk&JP\u0005mp+O]e\\b\u0014JA<NT\u0004|[$po\u0019Ag%6G#\u001f|?6u*bX8sneIJ\u0017iub\u007f\u001c!aL#S\u001a\n|\u0013\u0010ODjP\u001c \u001f\u001b\u0015\\U[\u0017NarB'\u0010\u0019:<,g\u001f_evE5EP$\f"
      };
      m = var6;
      String[] var7 = new String[69];
      var7[1] = "java/lang/Long";
      var7[2] = "java/lang/Integer";
      var7[4] = "java/lang/Double";
      var7[6] = "java/lang/Boolean";
      var7[14] = "java/lang/Float";
      var7[19] = "java/lang/Void";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Animations";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Modifies entity animations.";
   }
}

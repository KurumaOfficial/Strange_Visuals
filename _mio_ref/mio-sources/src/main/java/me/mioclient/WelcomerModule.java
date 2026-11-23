package me.mioclient;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.MathHelper;

public class WelcomerModule extends MioType1768 {
   public final MioType0042 m$$6hDzbIiMZecLW1goAaDMdTS0UDvmy9IgRVKASsqrSgsZTNxRovoUFwDgeICZ4uMDosfr1wySN6UOGbRowuJN4kT32Q0ViqomP;
   public final MioType0042 m$$H0jxoBmvnCjwQQLq41YvdiHdfd3LDIBy9edaDQlHo2DKwJyxyz5wjzD0s8lt5beoGzvoUKJtPW1QdHktLJ6DCTzQCmHPNGR1B;
   public final MioType0042 m$$I22DQj3MQWSCRmkCIaoyW5GYUrCc6BIfAyy1oZOVHppFWHQB1V4EVqtFlCiHDvFL6OZLtQ2iFGD9iya8dMkkpfZvamuK4sV3M;
   private final List m$$jVDN3DkpCK5KenIipP8QVSixraHschGv21JE4h9sLPHRn0JgcdDBpdu1SjdGvkCWTq26EOkPqbj0frXnFwoDdJOSlOym9Svrt;
   private final MioType0557 m$$146vjRmTTNgaulGCjW4vnmhnnwYIKhGgZKQzH5aYYpbcab0y3aXvFTdaFSfRlSybDm8FWo5wTgO1hnSUBLXVaQIXeXDX5wAs2;
   private String m$$kNK4u3xG9XM0oCc8VNgCf7S1K3bQToT59QIstnkMfC1fWTol4T6MhGnESpAxwFTcsDtWxLXHqks6lyTt4r3IKvWymYQEH99QY;
   private boolean m$$NjRjH99Py0NvNSV1AFTMZOGybyOxHxJ0bt3mL910PGv5tlF6rXTcUGd2cROR0AsFg6gdm0lfsfAylCZrEwaqu91DNdHgQWLIv;
   private static int protectionSeed = 1986963714;
   private static final String[] g;
   private static final String[] h;
   private static final long[] m;
   private static final Integer[] n;
   private static final long[] q;
   private static final Long[] r;
   private static final Object[] w;
   private static final String[] x;

   public WelcomerModule() {
      super(recoveredText$0());
      MioType0394 var3 = new MioType0394(recoveredText$1(), MioEnum1113.NAME);
      WelcomerModule var2 = this;
      this.m$$6hDzbIiMZecLW1goAaDMdTS0UDvmy9IgRVKASsqrSgsZTNxRovoUFwDgeICZ4uMDosfr1wySN6UOGbRowuJN4kT32Q0ViqomP = var2.add(var3);
      MioType0231 var5 = new MioType0231(recoveredText$2(), recoveredText$3(), var1x -> {
         MioType0042 var2x = this.m$$6hDzbIiMZecLW1goAaDMdTS0UDvmy9IgRVKASsqrSgsZTNxRovoUFwDgeICZ4uMDosfr1wySN6UOGbRowuJN4kT32Q0ViqomP;
         return var2x.getValue() == MioEnum1113.CUSTOM;
      });
      WelcomerModule var4 = this;
      this.m$$H0jxoBmvnCjwQQLq41YvdiHdfd3LDIBy9edaDQlHo2DKwJyxyz5wjzD0s8lt5beoGzvoUKJtPW1QdHktLJ6DCTzQCmHPNGR1B = var4.add(var5);
      String var10004 = recoveredText$4();
      boolean var6 = true;
      MioType1316 var8 = new MioType1316(var10004, var6);
      WelcomerModule var7 = this;
      this.m$$I22DQj3MQWSCRmkCIaoyW5GYUrCc6BIfAyy1oZOVHppFWHQB1V4EVqtFlCiHDvFL6OZLtQ2iFGD9iya8dMkkpfZvamuK4sV3M = var7.add(var8);
      this.m$$jVDN3DkpCK5KenIipP8QVSixraHschGv21JE4h9sLPHRn0JgcdDBpdu1SjdGvkCWTq26EOkPqbj0frXnFwoDdJOSlOym9Svrt = new ArrayList();
      this.m$$146vjRmTTNgaulGCjW4vnmhnnwYIKhGgZKQzH5aYYpbcab0y3aXvFTdaFSfRlSybDm8FWo5wTgO1hnSUBLXVaQIXeXDX5wAs2 = new MioType0557();
      MioType1372 var1 = new MioType1372(this);
      this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1);
      List var10000 = this.m$$jVDN3DkpCK5KenIipP8QVSixraHschGv21JE4h9sLPHRn0JgcdDBpdu1SjdGvkCWTq26EOkPqbj0frXnFwoDdJOSlOym9Svrt;
      MioType0526 var10 = new MioType0526(this);
      List var9 = var10000;
      var9.add(var10);
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MatrixStack var1) {
      int var14 = 211947169;
      WelcomerModule var13 = this;
      var13.m$$lHBo3kfMrFEji6yuAFt1tD9n95jSqzs6PZ9GWcbq8DlclNYBiJVskN00h0uiFdzch5EHoQlwVKkAkxkNEOgDiWb0DDG9fuWoU(var14);
      List var10000 = this.m$$jVDN3DkpCK5KenIipP8QVSixraHschGv21JE4h9sLPHRn0JgcdDBpdu1SjdGvkCWTq26EOkPqbj0frXnFwoDdJOSlOym9Svrt;
      Predicate<MioType1027> lambdaLocal16 = var1x -> {
         long var10000x = System.currentTimeMillis();
         int var3x = 1596613933;
         MioType1027 var2x = var1x;
         if (var10000x < var2x.m$$4JT1hNrnkS1f3w6V9uAMtr4yyuZiygn5M4QwHJqGOQYAKkx6b7HcvDxO56gRilcYKkqA8Q89LaTKFROO4Ur0tVLqSCr1ktr1p(var3x)) {
            MioType0042 var4x = this.m$$I22DQj3MQWSCRmkCIaoyW5GYUrCc6BIfAyy1oZOVHppFWHQB1V4EVqtFlCiHDvFL6OZLtQ2iFGD9iya8dMkkpfZvamuK4sV3M;
            Boolean var5x = (Boolean)var4x.getValue();
            if (var5x || var1x instanceof MioType0526) {
               return false;
            }
         }

         return true;
      };
      List var15 = var10000;
      var15.removeIf(lambdaLocal16);
      WelcomerModule var17 = this;
      float[] var2 = var17.m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW();
      int var19 = 2046736569;
      HUDModule var18 = hud;
      float var3 = var18.m$$Y2Ci9YjzHLiOT6xJIHBy2XluTe7Ma1hE7EbTY5VPRjEarhFjtxDO78IdyuculUiLVxSXTXxKRmEZHZpUH8dLF9eSdxHaaNdV0(var19);
      float var4 = 0.0F;
      List var20 = this.m$$jVDN3DkpCK5KenIipP8QVSixraHschGv21JE4h9sLPHRn0JgcdDBpdu1SjdGvkCWTq26EOkPqbj0frXnFwoDdJOSlOym9Svrt;

      for (int var5 = var20.size() - 1; var5 >= 0; var5--) {
         int var22 = var5;
         List var21 = this.m$$jVDN3DkpCK5KenIipP8QVSixraHschGv21JE4h9sLPHRn0JgcdDBpdu1SjdGvkCWTq26EOkPqbj0frXnFwoDdJOSlOym9Svrt;
         MioType1027 var6 = (MioType1027)var21.get(var22);
         MioType1027 var23 = var6;
         var23.m$$NwCasRiFSHiauOh6hDuYtai5Fid8IYB1VIh87MiqCDYdnJv9kMTXNtYkBgOuDOv6Pj3VgZHKgFOVzYXOSWCHWikBsIQfyw2WU();
         int var24 = 1132068864;
         float var28 = var4;
         float var27 = 250.0F;
         MioType1027 var26 = var6;
         WelcomerModule var25 = this;
         float var7 = var25.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var26, var27, var28);
         int var29 = 1140457472;
         float var33 = 0.0F;
         float var32 = 500.0F;
         MioType1027 var31 = var6;
         WelcomerModule var30 = this;
         float var8 = var30.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var31, var32, var33);
         MioType1027 var35 = var6;
         WelcomerModule var34 = this;
         boolean var9 = var34.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var35);
         double var56 = var7;
         long var36 = 4591870180066957722L;
         if (var56 > 0.1) {
            float var10 = 0.0F;
            if (this.m$$XGRpdJ4oObUNJZTjDuozDm6tpwTMwMqUX4XO7j4fGq1mJX9hLKASOU6Xp1dyRVhGTup0RSXIBOvyPB8f8A7NnQfFQDkdWQUNB
                  .m$$CTDchprrFZIYG0tTvGJSMerKQf2ww5nVmG8e8Deg6DoKz66owa7e5zJ83OiBamjAtnGXTJwz1CHHPtZD0rXPZWhpxDESJE5y9()
               == MioEnum0112.CENTER) {
               float var57 = var2[0];
               int var39 = 161086169;
               MioType1027 var38 = var6;
               float var58 = var57
                  - MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
                        .m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(
                           var38.m$$4uHcaIxEy12EKLDwWlr8oMGz9MgElxqPeFp4FFbPeVwg8Ijxh7lBQQH9uAdoIAHxtIk7ux0jhcK9VYScNtShvr1wZYT9HaalF(var39)
                        )
                     * var3;
               int var40 = 1073741824;
               var10 = var58 / 2.0F;
            }

            long var41 = 4607182418800017408L;
            int var43 = 1065353216;
            double var10001 = 1.0F - var8;
            long var44 = 4617315517961601024L;
            double var48 = 5.0;
            double var46 = var10001;
            float var11 = (float)(1.0 - Math.pow(var46, var48));
            float var59 = (var9 ? -1 : 1) * -5;
            int var50 = 1065353216;
            float var12 = var59 * (1.0F - var11);
            var12 *= var3;
            MioType0674 var60 = MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td;
            int var52 = 161086169;
            MioType1027 var51 = var6;
            String var10002 = var51.m$$4uHcaIxEy12EKLDwWlr8oMGz9MgElxqPeFp4FFbPeVwg8Ijxh7lBQQH9uAdoIAHxtIk7ux0jhcK9VYScNtShvr1wZYT9HaalF(var52);
            float var10003 = var10 / var3;
            MioType1027 var53 = var6;
            var60.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var1,
               var10002,
               var10003,
               var12,
               var3,
               MioType1030.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var53.color(), var7)
            );
         }

         var4 += var7;
         int var54 = 1065353216;
         if (var4 >= 1.0F) {
            break;
         }
      }
   }

   @Override
   public float[] m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW() {
      float var1 = 0.0F;
      float var2 = 0.0F;
      int var8 = 2046736569;
      HUDModule var7 = hud;
      float var3 = var7.m$$Y2Ci9YjzHLiOT6xJIHBy2XluTe7Ma1hE7EbTY5VPRjEarhFjtxDO78IdyuculUiLVxSXTXxKRmEZHZpUH8dLF9eSdxHaaNdV0(var8);
      List var9 = this.m$$jVDN3DkpCK5KenIipP8QVSixraHschGv21JE4h9sLPHRn0JgcdDBpdu1SjdGvkCWTq26EOkPqbj0frXnFwoDdJOSlOym9Svrt;

      for (int var4 = var9.size() - 1; var4 >= 0; var4--) {
         int var11 = var4;
         List var10 = this.m$$jVDN3DkpCK5KenIipP8QVSixraHschGv21JE4h9sLPHRn0JgcdDBpdu1SjdGvkCWTq26EOkPqbj0frXnFwoDdJOSlOym9Svrt;
         MioType1027 var5 = (MioType1027)var10.get(var11);
         int var12 = 1132068864;
         float var16 = 0.0F;
         float var15 = 250.0F;
         MioType1027 var14 = var5;
         WelcomerModule var13 = this;
         float var6 = var13.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var14, var15, var16);
         int var17 = 1092616192;
         float var10000 = var6 * 10.0F;
         int var18 = 1065353216;
         float var20 = 1.0F;
         float var19 = var10000;
         var6 = Math.min(var19, var20);
         int var21 = 1065353216;
         int var22 = 1065353216;
         float var10001 = 1.0F - var6;
         int var23 = 1065353216;
         var6 = 1.0F - var10001 * (1.0F - var6);
         int var25 = 161086169;
         MioType1027 var24 = var5;
         var10000 = MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
               .m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(
                  var24.m$$4uHcaIxEy12EKLDwWlr8oMGz9MgElxqPeFp4FFbPeVwg8Ijxh7lBQQH9uAdoIAHxtIk7ux0jhcK9VYScNtShvr1wZYT9HaalF(var25)
               )
            * var6;
         float var27 = var1;
         float var26 = var10000;
         var1 = Math.max(var26, var27);
         var2 += var6;
         int var28 = 1065353216;
         if (var2 > 1.0F) {
            break;
         }
      }

      return new float[]{
         var1 * var3,
         (
               MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
                     .m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt()
                  + 1
            )
            * var3
      };
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1544.MioType1546 var1) {
      MioType1544.MioType1546 var2 = var1;
      if (var2.m$$zbrQxMjQU9dQSKKG5P3SRmDqxa4QcXHEH08MLyr5wP8TM9TqEmNJMvKVwhCGLLGRTdtjH51wcSFozG3ji7h8nAXnBrxJWCesX() == null
         && this.m$$NjRjH99Py0NvNSV1AFTMZOGybyOxHxJ0bt3mL910PGv5tlF6rXTcUGd2cROR0AsFg6gdm0lfsfAylCZrEwaqu91DNdHgQWLIv) {
         this.m$$NjRjH99Py0NvNSV1AFTMZOGybyOxHxJ0bt3mL910PGv5tlF6rXTcUGd2cROR0AsFg6gdm0lfsfAylCZrEwaqu91DNdHgQWLIv = false;
         int var4 = -1036018400;
         MioType0557 var3 = this.m$$146vjRmTTNgaulGCjW4vnmhnnwYIKhGgZKQzH5aYYpbcab0y3aXvFTdaFSfRlSybDm8FWo5wTgO1hnSUBLXVaQIXeXDX5wAs2;
         var3.reset(var4);
      }
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1574 var1) {
      this.m$$NjRjH99Py0NvNSV1AFTMZOGybyOxHxJ0bt3mL910PGv5tlF6rXTcUGd2cROR0AsFg6gdm0lfsfAylCZrEwaqu91DNdHgQWLIv = true;
   }

   private boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1768 var1) {
      MioType1768 var4 = var1;
      if (var4.isToggled() && !this.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA()) {
         if (this.m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(-174753654) != MioEnum1753.NONE) {
            return var1.m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(-174753654)
               == this.m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(-174753654);
         } else if (this.m$$XGRpdJ4oObUNJZTjDuozDm6tpwTMwMqUX4XO7j4fGq1mJX9hLKASOU6Xp1dyRVhGTup0RSXIBOvyPB8f8A7NnQfFQDkdWQUNB
                  .m$$28CpJ1c1xQM1V3BjvJQAwCpxrYQOiaFiaUMG00eAF9oH9ur2AuSRzXOcsIEpuoVnZG8BVtwciZBEaAw1TL33woAWPEdBjJnoo()
               != null
            && var1.m$$8SFx6eTlsEukZTDsiKLSylWQyXq8Fr6cZKEMr6hL17zh8cMvK2Mj3Sfr0cx8zcEiD2jR8DZ9ov8gryqaPkqWD8LpW9Awm3Y4e(-485518890)
                  .m$$28CpJ1c1xQM1V3BjvJQAwCpxrYQOiaFiaUMG00eAF9oH9ur2AuSRzXOcsIEpuoVnZG8BVtwciZBEaAw1TL33woAWPEdBjJnoo()
               != null) {
            MioType1516 var2 = new MioType1516(
               (int)this.m$$XGRpdJ4oObUNJZTjDuozDm6tpwTMwMqUX4XO7j4fGq1mJX9hLKASOU6Xp1dyRVhGTup0RSXIBOvyPB8f8A7NnQfFQDkdWQUNB
                  .m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd(),
               (int)this.m$$XGRpdJ4oObUNJZTjDuozDm6tpwTMwMqUX4XO7j4fGq1mJX9hLKASOU6Xp1dyRVhGTup0RSXIBOvyPB8f8A7NnQfFQDkdWQUNB
                  .m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK()
            );
            MioType1516 var3 = new MioType1516(
               (int)var1.m$$8SFx6eTlsEukZTDsiKLSylWQyXq8Fr6cZKEMr6hL17zh8cMvK2Mj3Sfr0cx8zcEiD2jR8DZ9ov8gryqaPkqWD8LpW9Awm3Y4e(-485518890)
                  .m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd(),
               (int)var1.m$$8SFx6eTlsEukZTDsiKLSylWQyXq8Fr6cZKEMr6hL17zh8cMvK2Mj3Sfr0cx8zcEiD2jR8DZ9ov8gryqaPkqWD8LpW9Awm3Y4e(-485518890)
                  .m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK()
            );
            MioType1516 var6 = var3;
            MioType1516 var5 = var2;
            double var10000 = var5.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var6);
            long var7 = 4636737291354636288L;
            return var10000 <= 100.0;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public boolean m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1768 var1) {
      WelcomerModule var2 = this;
      if (var2.isToggled()) {
         MioType0042 var3 = this.m$$I22DQj3MQWSCRmkCIaoyW5GYUrCc6BIfAyy1oZOVHppFWHQB1V4EVqtFlCiHDvFL6OZLtQ2iFGD9iya8dMkkpfZvamuK4sV3M;
         Boolean var4 = (Boolean)var3.getValue();
         if (var4) {
            MioType1768 var6 = var1;
            WelcomerModule var5 = this;
            if (var5.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6)
               && !this.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA()) {
               return true;
            }
         }
      }

      return false;
   }

   private boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1027 var1) {
      int var4 = -876057550;
      MioType1027 var3 = var1;
      boolean var2 = var3.m$$gJspQF4Er2h8lHAJQXVyqHUe3Ofd0sFoEuA5fgsv0wlEJimzw2ElRGpIiN9StFWvf9wQpzPMHzOI2B3V78W3rBKbNTxjF2PPO(var4) % 2L == 0L;
      long var10000 = System.currentTimeMillis();
      int var6 = -876057550;
      MioType1027 var5 = var1;
      return var10000 - var5.m$$gJspQF4Er2h8lHAJQXVyqHUe3Ofd0sFoEuA5fgsv0wlEJimzw2ElRGpIiN9StFWvf9wQpzPMHzOI2B3V78W3rBKbNTxjF2PPO(var6) <= 500L ? !var2 : var2;
   }

   private float m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1027 var1, float var2, float var3) {
      int var10 = 1596613933;
      MioType1027 var9 = var1;
      long var10000 = var9.m$$4JT1hNrnkS1f3w6V9uAMtr4yyuZiygn5M4QwHJqGOQYAKkx6b7HcvDxO56gRilcYKkqA8Q89LaTKFROO4Ur0tVLqSCr1ktr1p(var10);
      int var12 = -876057550;
      MioType1027 var11 = var1;
      long var4 = var10000 - var11.m$$gJspQF4Er2h8lHAJQXVyqHUe3Ofd0sFoEuA5fgsv0wlEJimzw2ElRGpIiN9StFWvf9wQpzPMHzOI2B3V78W3rBKbNTxjF2PPO(var12);
      var10000 = System.currentTimeMillis();
      int var14 = -876057550;
      MioType1027 var13 = var1;
      long var6 = var10000 - var13.m$$gJspQF4Er2h8lHAJQXVyqHUe3Ofd0sFoEuA5fgsv0wlEJimzw2ElRGpIiN9StFWvf9wQpzPMHzOI2B3V78W3rBKbNTxjF2PPO(var14);
      int var15 = 1065353216;
      float var8 = 1.0F;
      if ((float)var6 <= var2) {
         var8 = (float)var6 / var2;
      } else if ((float)var6 >= (float)var4 - var2) {
         float var23 = (float)(var4 - var6) / var2;
         float var17 = 0.0F;
         float var16 = var23;
         var8 = Math.max(var16, var17);
      }

      float var24 = var8 - var3;
      int var18 = 1065353216;
      float var21 = 1.0F;
      float var20 = 0.0F;
      float var19 = var24;
      return MathHelper.clamp(var19, var20, var21);
   }

   private void m$$lHBo3kfMrFEji6yuAFt1tD9n95jSqzs6PZ9GWcbq8DlclNYBiJVskN00h0uiFdzch5EHoQlwVKkAkxkNEOgDiWb0DDG9fuWoU(int var1) {
      MioType0042 var5 = this.m$$I22DQj3MQWSCRmkCIaoyW5GYUrCc6BIfAyy1oZOVHppFWHQB1V4EVqtFlCiHDvFL6OZLtQ2iFGD9iya8dMkkpfZvamuK4sV3M;
      Boolean var6 = (Boolean)var5.getValue();
      if (var6 && !this.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA()) {
         int var10 = ((-1675083646 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
            - ((protectionSeed ^ var1) & 0xFF);
         WelcomerModule var9 = this;
         if (!var9.m$$GKoPYPh4PNJ4ktov4kYYQH7T6OioqfW7BQdmuRNk6SGLU43FvkpSmdEYvjG0zldcLL7YHuDeRHatupr3hU95QA4HM4hKQwhOF(var10)) {
            int var11 = 936311826;
            int var10001 = (Integer.reverseBytes(var11) ^ var1 - 37) + 43 << 16;
            int var12 = 936311826;
            int var13 = (var10001 | (Integer.reverseBytes(var12) ^ var1 - 37) + 43 >>> 16) ^ 1986963755;
            int var15 = Integer.reverse(var13) - 37;
            WelcomerModule var14 = this;
            var14.m$$L1HK1vVEfCu1NQDnhzqVC7tV5z2A4ZTNB5xvCYyHuv5IaTaxJro5hQUOu1RZiDP5f7VMUPlxBqEGyEzTBRMOtZzvJ8uyKVtj5(var15);
            List var16 = this.m$$jVDN3DkpCK5KenIipP8QVSixraHschGv21JE4h9sLPHRn0JgcdDBpdu1SjdGvkCWTq26EOkPqbj0frXnFwoDdJOSlOym9Svrt;
            Iterator var2 = var16.iterator();

            MioType1027 var3;
            do {
               Iterator var17 = var2;
               if (!var17.hasNext()) {
                  long var10000 = System.currentTimeMillis();
                  int var20 = ((-1992383250 + (protectionSeed ^ var1) ^ 36) >>> 10 | (-1992383250 + (protectionSeed ^ var1) ^ 36) << 22) - (var1 << 18) ^ 7579;
                  MioType0431 var19 = MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz;
                  var10000 -= var19.m$$pRoeA7lZZzGM8VB7r6nwSfGdQEdR4Z48OBfChskt6774sp1VAinURoofHWlvHennG42eF9C5CvX23l7751fNSAe9QK44AeQZY(var20);
                  long var23 = 0L;
                  long var21 = var10000;
                  long var38 = Math.max(var21, var23);
                  Class<LagOMeterModule> var26 = LagOMeterModule.class;
                  ModuleManager var25 = MioClient.m$$jGwXBdHl4gLNXMUb90RBTous4z7OlksYscG5OL7cbsED5Y0CuAC67xqyJSAmVW5kWR0SarvvriQE8w5fw2s70TRSk8i7N30zf;
                  LagOMeterModule var4 = (LagOMeterModule)var25.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(
                     var26
                  );
                  LagOMeterModule var28 = var4;
                  WelcomerModule var27 = this;
                  if (var27.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var28)
                     && !this.m$$NjRjH99Py0NvNSV1AFTMZOGybyOxHxJ0bt3mL910PGv5tlF6rXTcUGd2cROR0AsFg6gdm0lfsfAylCZrEwaqu91DNdHgQWLIv
                     && var38 > 1000L) {
                     MinecraftClient var29 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
                     if (!var29.isInSingleplayer()
                        && m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.age
                           >= ((-1080076819 + var1 >>> 5 | -1080076819 + var1 << 27) ^ var1 >>> 8) - protectionSeed) {
                        int var33 = 637447747 - (-1986963715 | var1) ^ var1 >>> 1;
                        long var31 = 500L;
                        MioType0557 var30 = this.m$$146vjRmTTNgaulGCjW4vnmhnnwYIKhGgZKQzH5aYYpbcab0y3aXvFTdaFSfRlSybDm8FWo5wTgO1hnSUBLXVaQIXeXDX5wAs2;
                        if (var30.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var31, var33)) {
                           List var40 = this.m$$jVDN3DkpCK5KenIipP8QVSixraHschGv21JE4h9sLPHRn0JgcdDBpdu1SjdGvkCWTq26EOkPqbj0frXnFwoDdJOSlOym9Svrt;
                           MioType1192 var37 = new MioType1192();
                           List var36 = var40;
                           var36.add(var37);
                           return;
                        }
                     }
                  }

                  int var35 = (int)(-2147221940L ^ var1 >>> 8);
                  WelcomerModule var34 = this;
                  var34.m$$y45KEWqFYzeAhHRR1hMf73TOIyZF0aWtP9JBVpJxPo7B8wJYPCBMhDXnoMwuEx5SKLA71JP2YAMErhp2Hc6aOGa4QSSi5eOFb(var35);
                  return;
               }

               Iterator var18 = var2;
               var3 = (MioType1027)var18.next();
            } while (!(var3 instanceof MioType1192) && !(var3 instanceof MioType1683));
         }
      } else {
         int var8 = (-1430744868 ^ var1 >>> 4) - 642079732 ^ protectionSeed & var1;
         WelcomerModule var7 = this;
         var7.m$$y45KEWqFYzeAhHRR1hMf73TOIyZF0aWtP9JBVpJxPo7B8wJYPCBMhDXnoMwuEx5SKLA71JP2YAMErhp2Hc6aOGa4QSSi5eOFb(var8);
      }
   }

   private void m$$L1HK1vVEfCu1NQDnhzqVC7tV5z2A4ZTNB5xvCYyHuv5IaTaxJro5hQUOu1RZiDP5f7VMUPlxBqEGyEzTBRMOtZzvJ8uyKVtj5(int var1) {
      Class<MusicModule> var5 = MusicModule.class;
      ModuleManager var4 = MioClient.m$$jGwXBdHl4gLNXMUb90RBTous4z7OlksYscG5OL7cbsED5Y0CuAC67xqyJSAmVW5kWR0SarvvriQE8w5fw2s70TRSk8i7N30zf;
      MusicModule var2 = (MusicModule)var4.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var5);
      if (!this.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA()) {
         if (MioType0810.m$$0UDDQHj3o2X9kuX6IOpmZrNhaJZ4rkAfUWOiNHx70D8kynUJROMt5RnCJ10wT3ao9jxmlsLdWz1G2B6ezHeY7F9fieM26rZjJ
            == (125037341 - (-1986963715 | var1) ^ var1 >>> 1)) {
            MusicModule var7 = var2;
            WelcomerModule var6 = this;
            if (var6.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7)) {
               String var8 = MioType0810.m$$Mqa3Z5TYhOxGHHGJ35qUIYxhI2D4K1MyCjqIkTTUtn4FhSWm4kaGqvHT84jQzH28yXwnEBLXa6Cu7UhKgGk3WN9S3i44K0afc();
               String var3 = var8.trim();
               String var9 = var3;
               if (var9.length()
                  < ((-662457645 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
                     - ((protectionSeed ^ var1) & 0xFF)) {
                  this.m$$kNK4u3xG9XM0oCc8VNgCf7S1K3bQToT59QIstnkMfC1fWTol4T6MhGnESpAxwFTcsDtWxLXHqks6lyTt4r3IKvWymYQEH99QY = null;
                  return;
               }

               if (var3.equals(this.m$$kNK4u3xG9XM0oCc8VNgCf7S1K3bQToT59QIstnkMfC1fWTol4T6MhGnESpAxwFTcsDtWxLXHqks6lyTt4r3IKvWymYQEH99QY)) {
                  return;
               }

               List var10000 = this.m$$jVDN3DkpCK5KenIipP8QVSixraHschGv21JE4h9sLPHRn0JgcdDBpdu1SjdGvkCWTq26EOkPqbj0frXnFwoDdJOSlOym9Svrt;
               MioType1683 var11 = new MioType1683(
                  new MioType1511()
                     .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3)
                     .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$5()),
                  3000L,
                  this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
                     this.m$$XGRpdJ4oObUNJZTjDuozDm6tpwTMwMqUX4XO7j4fGq1mJX9hLKASOU6Xp1dyRVhGTup0RSXIBOvyPB8f8A7NnQfFQDkdWQUNB
                        .m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK()
                  )
               );
               List var10 = var10000;
               var10.add(var11);
               this.m$$kNK4u3xG9XM0oCc8VNgCf7S1K3bQToT59QIstnkMfC1fWTol4T6MhGnESpAxwFTcsDtWxLXHqks6lyTt4r3IKvWymYQEH99QY = var3;
               return;
            }
         }

         this.m$$kNK4u3xG9XM0oCc8VNgCf7S1K3bQToT59QIstnkMfC1fWTol4T6MhGnESpAxwFTcsDtWxLXHqks6lyTt4r3IKvWymYQEH99QY = null;
      }
   }

   private boolean m$$GKoPYPh4PNJ4ktov4kYYQH7T6OioqfW7BQdmuRNk6SGLU43FvkpSmdEYvjG0zldcLL7YHuDeRHatupr3hU95QA4HM4hKQwhOF(int var1) {
      int var6 = ((244349414 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
         - ((protectionSeed ^ var1) & 0xFF);
      long var4 = 50L;
      MioType0557 var3 = this.m$$146vjRmTTNgaulGCjW4vnmhnnwYIKhGgZKQzH5aYYpbcab0y3aXvFTdaFSfRlSybDm8FWo5wTgO1hnSUBLXVaQIXeXDX5wAs2;
      if (!var3.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var4, var6)) {
         MinecraftClient var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
         if (!var7.isInSingleplayer()) {
            ClientPlayNetworkHandler var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.networkHandler;
            ServerInfo var2 = var8.getServerInfo();
            if (var2 != null) {
               List var10000 = this.m$$jVDN3DkpCK5KenIipP8QVSixraHschGv21JE4h9sLPHRn0JgcdDBpdu1SjdGvkCWTq26EOkPqbj0frXnFwoDdJOSlOym9Svrt;
               String var10003 = recoveredText$6();
               Object[] var10 = new Object[]{var2.address};
               String var9 = var10003;
               MioType1027 var12 = new MioType1027(
                  var9.formatted(var10),
                  3000L,
                  this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
                     this.m$$XGRpdJ4oObUNJZTjDuozDm6tpwTMwMqUX4XO7j4fGq1mJX9hLKASOU6Xp1dyRVhGTup0RSXIBOvyPB8f8A7NnQfFQDkdWQUNB
                        .m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK()
                  )
               );
               List var11 = var10000;
               var11.add(var12);
               return true;
            }
         }
      }

      return false;
   }

   private void m$$y45KEWqFYzeAhHRR1hMf73TOIyZF0aWtP9JBVpJxPo7B8wJYPCBMhDXnoMwuEx5SKLA71JP2YAMErhp2Hc6aOGa4QSSi5eOFb(int var1) {
      List var5 = this.m$$jVDN3DkpCK5KenIipP8QVSixraHschGv21JE4h9sLPHRn0JgcdDBpdu1SjdGvkCWTq26EOkPqbj0frXnFwoDdJOSlOym9Svrt;
      Iterator var2 = var5.iterator();

      while (true) {
         Iterator var6 = var2;
         if (!var6.hasNext()) {
            break;
         }

         Iterator var7 = var2;
         MioType1027 var3 = (MioType1027)var7.next();
         if (var3 instanceof MioType1192 var4) {
            int var8 = -605810591;
            int var10001 = (Integer.reverseBytes(var8) ^ var1 - 37) + 43 << 16;
            int var9 = -605810591;
            int var10 = (var10001 | (Integer.reverseBytes(var9) ^ var1 - 37) + 43 >>> 16) ^ 1986963755;
            int var12 = Integer.reverse(var10) - 37;
            MioType1192 var11 = var4;
            var11.m$$RIoc91iBv7FOwWF8ZpYesx8mjPRAJXA1q3AtJBmyTzNMDSz6QzYKuMsROpxadPOVMOEPn0mEzhTYGqUuCRvHmQuLtxUkUsdzI(var12);
            break;
         }
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u00d7E+\u0002\u00eb\"\u009a\u00a4\u00ee\u00df\u00074\u00ad\r\u00df",
         "\u0012\u00a7\u00c2\u0013",
         "\u0093.\u00a3o\u00fa\u008f\u00b8\u0011\u00aai\u008f\u008a\u00a6",
         "\u0018*\u00a5\u00f8",
         "\u00cc\u00c5\u00c1\n\u0001",
         "\u00daw\u008aD\u00df\u00ea\u001c\u00ef",
         "\u269eK\u00f5"
      };
      g = var0;
      String[] var1 = new String[7];
      h = var1;
      long[] var2 = new long[]{
         7823245683983155465L,
         -2465962566200455215L,
         6486669283623378457L,
         184791046784431073L,
         -3352811874740445184L,
         3697390082895007862L,
         -7215655678742111534L,
         -5796840009724748490L,
         3205240318465259377L,
         5302892854888953448L,
         7215809207494255061L,
         -5173754115118997556L,
         9140718378018432066L,
         1176081566394929307L,
         7900413583432470465L,
         2735045577448661881L,
         -3646853845949107492L,
         5888995233154355943L,
         4955111465347091532L,
         -8832883806930474159L,
         7039653714210986460L,
         -8094720898053533457L,
         3149110050848455154L,
         3461915026610541745L,
         6921221681819105949L,
         -7354638745259950063L,
         7902456800153030491L,
         -8013569138063523023L,
         -3774039741183986515L,
         3256650756823623359L,
         -2729208395270234573L,
         -3811905807968166644L,
         -2305993892482746651L,
         5827476399744659049L,
         -6096069487197680701L,
         -6424374428010454759L,
         7143729176231817470L,
         -7470005945003108957L,
         -9044773687152805677L,
         -6380218464167899228L,
         -2010593823446873837L,
         -4932264540636556619L,
         -574062821229637674L,
         3526249107950592000L,
         -5442424150880175159L,
         6274303392985517453L,
         -1149891817226693540L,
         -8475813040713135799L,
         -1516018872208066675L,
         467244213790573806L,
         7853629884734835937L,
         -7596061116249991336L,
         7961683375853281199L,
         -7139730072997080074L,
         5335611686505354233L,
         -6572821920270034766L,
         -5206773449123367512L,
         1221978901587179637L,
         8640142236985049583L,
         -3883658712982514365L,
         635085902470271264L,
         8065808534119841828L,
         2419471891364827713L,
         4983558097923052128L,
         8168340911487276187L,
         -8101071663140960792L,
         4313207161258458007L,
         3589886178594923170L,
         2528992950538524227L,
         -8144054801890860673L,
         -1043913799245872114L,
         -7084948871575707527L,
         -7987308088327502929L,
         -2596298148795310162L,
         -768025251613326838L,
         -4031826757158565606L,
         4657896224121369074L,
         9087460406567081860L,
         5374057390349076786L,
         7965046661631757772L,
         5247898768274151404L,
         2975084874552304390L,
         497509844904568750L,
         -2030433464521954057L,
         4672933722116106079L,
         -8661416816332318555L,
         -2091158309677607303L,
         3073481385768538953L,
         -6178574309556265543L,
         778415622892893286L,
         -3567978401118533320L,
         -7757490845821817956L,
         -5516121014713978745L,
         -1926305091504360557L,
         -8161619057849868277L,
         -6442675691123014270L,
         2305400886546493450L,
         5951049903361789160L,
         -3409477521176520525L,
         -8086414727605265730L,
         -8110720085197324873L,
         -7230156758465314998L,
         -4976468373791665386L,
         342539875004953888L,
         8844116446504024708L,
         -1592891218789427130L,
         -5563912066285337903L,
         -4203914976754832815L,
         2896166391529656221L,
         3141635153278926634L,
         5907830384561405310L,
         -7830136918109367488L,
         2049605149498314265L,
         5973633827000332589L,
         8465512306818655402L,
         -6027192987845230065L,
         -3659943212188542648L,
         1169929047629389059L
      };
      m = var2;
      Integer[] var3 = new Integer[118];
      n = var3;
      long[] var4 = new long[]{
         1005543091050797115L,
         2208098155975926197L,
         176529778437750991L,
         8925693278559641164L,
         3115571618766630117L,
         8120064597704680509L,
         5491797903767699796L,
         -3375642150120081036L,
         8120593892215213046L,
         2992331726200979677L,
         7602340737826420570L,
         7395810718712037994L,
         2365933372811642388L,
         2186941639141083448L,
         8292004791999502566L,
         7235248529219075172L,
         4278975312739648516L,
         9197250535875718177L,
         640163425467579616L
      };
      q = var4;
      Long[] var5 = new Long[19];
      r = var5;
      Object[] var6 = new Object[]{
         "\u0006Uq(<\u0003\u0018]kg^\u001f\u001f@",
         "o\\mcA\u0017dS|, \u0019oXxv",
         boolean.class,
         "?& 2\n=1/g:\r&|.*{1g\u0002\u0007z\fR\u0016\u001c;]5/j\u0018{yoP\u001a(\u0010=\u000b\f\u0006\u00147=k(\u001c7!A+P&12^8\u0011('.O\u0007+\u0018\u0013\u0010A:\u0002?\u0011\u000b?\fZ?:%V\u0006.>&\u0015i\u0007\u0001e06c(2#6\u0014L\u0013\u0006\u00013\u0011a2 a+\u0010>\u00169",
         "\\\u0018)HQ\u0016W\u00178\u0007<\u0016W\n,",
         "y\n\u001b\u00187#w\u0003\\\u001008:\u0002\u0011Q\u001f\u001c'^w36.FW{0n/z8L\u001d0\u007faVA9\t/X\u0003W': !\u0007~C$\u0002z\u0003Q\rj\u0018W\u0000W\u0007kz_\u0000M\u00110'\\\"{'09,ZD\u0012\u0014yw$\u0002%k|e<\u0002?\u001d<,.Z4\f?L\u001bX6;x#\u0003\r#\u0006",
         "3\u0016wdr\u00078\u0019f+\u000f\u001f+\u001eob",
         int.class,
         "y=R\u000f(\u0000w4\u0015\u0007/\u001b:5XF\u0012$f\"\u0006\u000e\"\u000bs?\t'$Wr-(,q\u0003G\u0000\u001e \u0011\u0007[.\u001d\f;'s\u000f\u0014*5:,(\u0018\t3\u0004b2\u0010*\u0018\u001bzi\b%3# +-\u001b\u000e\u001da:K\u0015\u0016+fl\u000e+r\u0005A2\u00140\u000e-q\u000b\u0013\u0018\f-n(:#\u0002\u001dy>\u001a\u0014\"",
         "=\u000f:XF\u00153\u0006}PA\u000e~\u00070\u0011f6(\u0003Nc~ $\u0003VE]\u0003\u0011\u0006~lM\t\u0016\u0010-PN\u000f\t\u0007uEN\n\u0017S}qg\u0018a\u0003mEe#b\u001e@\u0005Z0d3V[\u001e?\u001d\u0003@Ql>=\bbma\u0002\u0019]\"q@\u00154) De5:\u0001G\u0005d\u0003bScdG-=\u0002#\u0007\u0016",
         "bU~_q*l\\9Wv1!]t\u0016a<Ve\u001c\u0002}(C\u0001#t.2yW<j~&\\B\u0013\u0007]$7c\u001aHQ\u001faHi\u0007jpW\u00032Ql!^b\u001aU}\u001ciQ5CR3;_<Vk\u0011wu\u0016\u0006+\u0010h\b\u001eT}7J|\u0019G\\\u0010zi\u001d[*\u000bmS'tM\u0000>r\u0004AZ",
         "\"K=eXe,Bzm_~aC7,P]xhaRC\\\bwZRwO\u001d@tci;?xaMKK-CIA\u0004Z\u0018jV|\u0003GxVwCr3}yF9G2&O&xb<=]*A@39x#``Z\u001c\u0019IXD\u007f7w&P]C7fuAtp\fYD<\u0002|*~_fa",
         long.class,
         "TN\u0002(u\u0014_A\u0013g\b\u0001M[\u0011$",
         "\"j^So\u0004)eO\u001c\f\t<c",
         float.class,
         "#\u0013O\u0014\u001e\u001d(\u001c^[v\u001d&\u0013M",
         "[N\u0019P\u0005?[N\u000e\f\t0A\u0005\u000e\u0012\t%Ft^K[d",
         "c{IjGGhtX%+DfvZj\u0007",
         "\u0017G\u0018j\u001e%\u0019N_b\u0019>TO\u0012#G\u001d4xB]D+?H\u000fpDsH\u0010^l;0\u0010RbI!%Ig~@?:\bEEI\u0004#\u0003ozd\u001e\u0007 R]r-$BJ\u0006tC\">N\u0004V\u0016\u001f\u000evp36!5ARw1x qnB/\u001a3z\u000fA>\u00015\u001a\u0000`\u00062\u0017MQN\u0013",
         "7N\u0016H\u0011O9GQ@\u0016TtF\u001c\u0001\u000b\u0013\u0018DU\u0011\u0014N\u001e\u0019{G h;lIF\u0002g2LR\u0010\u0014Jm~\u007fH\fX>D@m7\u00133_\nR*O=LaS!G9c\u0000u\u001al<bn@\u0016\u0018>^Wh1t\u000e\u0013w\u001d6d\u0012dJh\u001fdcQbF-H\u0015Gn]@\u0015\u000estq?",
         double.class,
         "Q\u000b:\u0004,(Z\u0004+KF+N\b \u0000",
         "\u000bf*.p\u0019\u0005om&w\u0002Hn gS.+DV\u0007M;\u0007J`\u0014-\u0001\u0010Wq\u0019C\u0005RRa\u0014!'2dN4R\u0003\u0004ssrA\u0000\u0005ps\u001a+5\u000e1B\u0005o7\u0000{C\u0002j\u0010't2u[4?Jp1*N\u0012I]*x?-VQ\u0007[9\"ZE-L\u001c,gs\u0016/5\"163W",
         void.class,
         "*nF\u001d?\u000f$g\u0001\u00158\u0014ifLT%90;[&?\u0016\u000f@\u00063\u001d\u0016\u0010Z<\td,,@8\u0016c1\u0015;\"'.\u001awO$\u00033\u0011\u0010>=E\u00057v_\u0004?\u0018\u0007\u0014I\t9\"(\u000bR1\u0006\u001b4)3\u001b;\u0010Y/~2473qM'\u001d\u0007\u000e,g;$\u001eYwS\t\t7\u00194N?!\u0000",
         "0bc)CJ0btuOE*)tkOP-X#4\u0019",
         "^D/\u0010l'@L5_$'ZF-\u0018-<\u001au+\u0014&;WD-\u0014",
         "ov,B\u00140a\u007fkJ\u0013+,~&\u000b;m:ej]>f7IZa\u001a55'Of\u0018>GplZ(9hqqI\u0017.T#mV\u000bm7VWE6\u000eX$I{J.v_l\u0017NnMprc1nV{L{-0vpEG\u0012\u0010[raD*>DpXu\u0011\u0006WDEX/nHQQw.",
         "wgQ&M\u0006jr\t\u0004\f\u000brt",
         "YA",
         "}r\u001cQQ7}r\u000b\r]8g9\u000b\u0013]-`H[N\f",
         "\r\u0019\u001b69!x9\u00109(n\u00197\u001b2,4m",
         "Qq{9||QqlepsK:l{pfLK9$%",
         "xk8\u0011[\u0001xk/MW\u000eb /SW\u001beQz\u000b\u0004",
         "UckZ=_Kkq\u0015Z^Zp|O|X",
         "kb\u000e3?9`m\u001f|X;uf\u001f7c",
         "Y\t\u001f\\\u0006\u001aW\u0000XT\u0001\u0001\u001a\u0001\u0015\u0015\b#c:X\u0005\u0003\u0003N8\u0004\u0004\\%B\u001e~[+'B\u0003X\b:\u001aQ\u001a@B\u001a3\u00049sg,:w'f\u007f\\\u0011M[\u0000a\fGb\u0000E\u0006\u001e$_\u0006s}X\u0005D4Uf+\u0000q\u001cpD(-C_Y\u00056@{$\u0003`\u001e?V\"]F\"\u0007[!|\u0000)",
         "8)Ld\n<6 \u000bl\r'{!F-&\u0010\"\t\u0007e(e\u001a!':\u000f\u0014:(3o-kc\u000b\u0006b\u001a\u0002'{\u0015}V=7?\n_*\u0016\u001b*\u0004N!\u001c\u0017{\u0017c!\u001c\r\b\u0005c\u0002\u0000&-6N\"\u0004\u0010;\u000b1.\u001a\u0004.\tH)dg+\n_U\n!\u001c(e\u00045a\u0019UD/6\u0001u'D\"",
         "E\u0012}\"Y(K\u001b:*^3\u0006\u001awkv/m\u0000\u001f)y\nE\u00146}]r@A\u0001?f\b^Ob\u0006Q\u000b@<1%t\bI\u000ea\u007f\t\u0005M@\u0002\rg\u0004GE'wf3F$0\u0019},]$\u0019\u0002C\u001fF!8;@\ty\u0019\u000b\u0002H?\u00182\u0001>\u0003\u0005\u0010\r8\tevm g7zw\u001b\u000e$8G",
         "\u001d0G]>'\u001c \u0000J\u0007.Q'\u0007Ia9p<\u0018IB$H9\u001c_\u0007uP%\u001f\u0019?{R2\u0019$",
         "~\u0001$c\u000fZ,\u00057/rDlB\u0017\u001d#J\u0012S-\u0001\u0014@ \r\"=\u0013\\\u000e?\u00128>[\u001c\u0000w0\u000f\u001b\f%\u0012!>G8\u00073\";j/+2f\u0013]=<s K^+<z\u0002\u0017d\u000b?\te)]\u007f\u0013*\u0002\u0018L\u00075:\u0004\"x\u001a\u000b\r6\u0011s;+,\u0004\u000ez.\u00100bMg\n\u000f\u000e]B\u001f&Ps-\u0018F)\u000fKd\r\u0010$\u0013q%M\u001f9n",
         "\u001f$(t\r*L\u007f%o\u007f?Op\u0015`\u001d$\u001fm|v\u0019nS\u001cyn\rjRuojG&#",
         "\u0007l/d+\t\nh|<G\u0016\r}b_>\u0017\u001f|!$yIY\r",
         "'?2\fNY#prnN\u0004/@u\tX\u0019|;2W\u001ehz?=\nZR;\u007f2\u0017'",
         "|})\u0016I0f-g\u00015lpn\u0013\u000fIvJu\u0017\nRdj\u0012d\u000fE1u# \u0005Va\u0016{+U[}&j!\u0017J\r",
         "\fyP)\u0017a\u000f?D?j;\u001a-D\u0007&&\b?N2\u001b\u0007jmm\u001c\f.xQP!\u0013\u001a\rpz +\u0007ohi%\u000easbf+V\u0013\t]\u0017{\u0005\u0002n\\\u0010\t6\u0017pdg;\u000bcU]\u0011\f!/\bEe/+\u0018Tq\u0015z\b\u0013szP)4\u0002\u007fO\u0016{-,\u000e9W}#\u0018zfvBP%Ny@%V5\u0007m*~RcNsV-\tnU\u0001",
         "Y'`A$I\\+<DNcd=W)/ZO&;\"s\b^\u0005Y<qhy\"b\u0003+\t\u001d\u0005a\n?\ty\u0005<\u0018\u0007jQ\u001bVE1hi\bo\u00133Ub{lD\u0000\\n\"I\u0002\u0002Ky*[$\u0016J\u007f\u001572\nT`zd\u0002<_\u001c\u0006a%\u001ewN|W#\u000eZj\u0002vA\u000eA@\tFx~MX';@pOO!\u0006E/A\u001c&7\u0001%RLE",
         "\t:mw_W\u0010jtr9\t_*sB^\u0001:9oJk\u001e<C;FsS\t8mgb\u0002<jRUU6OT7(~&\u001dMkcZ\u0010M94$B\u0014JXBy_1)alvy3\u0017xKu_\n<:1uw]8;@fiVHb4'\u0004U\u001d@PQT]*E7$p\u0001*TZ\u0018\u0004\r\u0003:h)@\u0007\u0010j\u000b(E\u0014\u0011;3&G\u0003\u0017\u0006",
         "\u0004$r\u007fJ\u001fS4?o{\u0014\\+\u000e3\u0007\tWf6=\u0005\u001eQ[>\u007f\u0003\u0013\bc0}\u0014\u00155kr{\u0019L\repl\u001fq",
         "Vht)|s\u0006~!$\u001cbTyv)\u001c%Xr'6-aRawUs\u007fGbw%g)]~\u001b",
         "\u001ax=\b\u0019XMhp\u0018(NLxA\u0019QLNm|\tP\fF\u0007,\rRSA:<\f\u0012[+j8\u000eM\\\u0016z9NE6",
         "\u0017+F}\u001b\u000bE/U1f\u0015\u0005hu\u00037\u001b{yO\u001f\u0000\u0011I'@#\u0007\rg\u0015p&*\nu*\u0015.\u001bJe\u000fp?*\u0016Q-Q</;F\u0001Px\u0007\fT\u0016\u0011>_\u000fB\u0016\u0018\u001c\u00035b\u0015k{=\f\u00169H\u001c\f\u001dn\u001fX\u001a6)s!o(\u0005\"R\u0001N\u001a\u001a+G:R|Y6c%lCVNOz\u00113\f\u0017@%)*\u0014KG4\u0019;\u001e\tVD@1]\u001eYtQ;\u001f\u000f)-[x\b\u0000\u0019<Q:\u0019p",
         "Kj\u0012R+4\faNWP)\u001f=$y7'\u0002(\u001fr.s}V\u0001g\u001e|ai/U+<\u0003t\u001c`\n\u0005qA7\u0001)wzm<r5=oc8}\u001c\u0017A/'J\u0001\u000fNT\u0005b\u00174Cx\u0012`\u0017\u0012vV3`6tV\\\fX\f\u001d|h#E\u001b\u0016MQ\u001ba-\bOa#[\r7_c?8m-C-\u001d\t)'P}~W72S}\u000eCa(O\u0011",
         "\t\u0018\u0006^B;SA\t\u0001z ^B\u0007\u001az(]GPQ\u001cv\u0001\u0017\u0006`",
         "<\u00047\u001b\u0012\u00028Kwy\u001aO5\u0001`\u0005\u001cIX\u001chH@_!\u0011l\u001b\u00183",
         "0\fKl}r`\u001a\u001ea\u001d|sJMPf\"\u0002;E^Tk\u0014\u0019Yr-\\>\u0019x@gR 8Xty~n+fIg\\8X\u0015/\\|\u0002\u0001FW&B\u0007;Yt\"H;\u001bDbRabV`*bP#\u001d^PVVc=\\oSa1\fArS[\u001b%hL\u007fWn\u001a| ~k\u000e<\u0014\u0010-e'\u0004\u0019(#g0\u0002$-|ic\u0005\u0015ivz3f\u001do,}\"\\\\/#`_",
         "|\u0015<3\u0001Rj\u0011v\u007fpT}\u000b\u0010f\u0014F}w7h\u000fJ/\fp6I;",
         "\u001e9\n\u000f\u00024D`\u0005P:!\u0002+Psf}NA\u0016WY\u001f\u0017iWN\u0004\u001a\u001fz%tF>\u0012v\u001dLh%_h\n\f\u007fxwx,sC\u000bi^=xy'^9\u0006\u000ez/PK\u001cv\u0007zA]\rUQ\u0015md\u0015x\n\u001d\u001e6(Xf\u0007`]+v\u0006\u0019T?\u0010o~=uL\u0016\bY8T>\u00141\u0007%^;\u000f\u0000C/Mkl\u0001F<L:T\u000fD+J\u0007",
         "\fjcV>uZc\u007f\u0016\u0001`\u000e\u007fs\u0005Fpg\"qYec]c1Vx\u001e\fjcV>uZc\u007f\u0016\u0001",
         "\u0001T[Ob}\b\u001c[]\u0006qA\bQWah!|nTDL\u0017ymx<)4~TOXe4HTgY{\u0007Hwdx(\u0001nJoLD\u0016D\u0010w~\u007f\u0002jDBzj/DN_;n+X\u0016\u001d{.\u0011|\u0011y~Y\u0015_\u0011iBo\u0007XNKh^)Mv\u001cCEP\u001bF]kz\u001ciy&jd\u001dMOOc,\u001d_+K\u007fn\bN\u0016[~.\u0000$",
         "\\\u0014@%\t4\u0006MOz1!@\u0006\u001afq/\u0005kVV@}Vge_};3N\\+V\u0001#X\u0017^^\t\bZ_C\\\n\u0014\u0016hU[\u001c\u0001tYt\u0001\u0005\u000eZF$U\u000e5sf*L\r\u0000MgRq4\u0010kE$L4THFpru2{}pw87JXa\b;>{z*q-\u0005Nh\u001b\f%\u001c\u0016E*H/\u000fF&']<\u0000VFbX-\u0011*",
         "<m%.Ns}{>}<t-;\u001bmU*S*\u0002E\\VqX\u001eTsS:*'I}@qw\u001f.p-B.\u001bewsxV=H`L}qbZ\\J^rbwU^xi\u001eH\f-cN,T\u0006!pG!rq[EG7*wl>J>WS^b,\u0001R\rJ:vb(\u007f)hy5\u0014\u0000}y{\"tExhj^",
         "U3\u001e\u0012\"\u0002SrFF]\u0019R3OJ1+\u0006r\u0014\u0013f|V=\u0014C-LG7VR]\u0015MtA]m\u0004G6P-4\u000e\u0004!_\u001d%\u0004F0/D/GQ?\u001fU%\u0005@O",
         "\u000434S4c\u0000|t12?\u001cL7P-n\u0003}sZ>>`5mN,m\u001br3\b]",
         "TWHV\u0000\u0013YS\u001b\u000el\nZM?\u0000\u001c\u00163\u000f\u0006\\\b\u0017\tNFS\u0015j",
         "9@k~<\u000e|Ezo@\u0012\u007fMv\u0012|\u0002}@or9\u0007lQ\u0013",
         "w;\u0000ZnL2>\u0011K\u0012B,-\u001d_nP&;xSu^-nI\nbKrWDZj@77\u0001_{QK",
         "\u001aJQnTs\u0012WN+js\u0013TQ\u001f\u000bk\u000fnY\u0019\rj\u001eVSUZk\fP\u0003mTi\u001bV>8\u0013m\u0011X\u0003(\u0012-\u00192",
         "'\u0019:)p\u0006}@5vH\u0013;\u000b\u001ah\u0003\u001fl}=Y\u00136vN!P(Hwk!F4\u001fv\u001a\u0012v$FVv\u0016.\u00167w\u0017cR)\u000f\\k\r{.4i\u0016?R\u0014&Q[\rt\u0002\u0019PZ\u0010P6HOEgI'$Wd3Y\u000f(ev\fP\u0013)\\g\u0003v+<lf\u0005y9\t-x\u0001\u0017'\u0011iG0g3Gs[\\",
         "]\u0014\u001fZH-\u000f\u0010\f\u001653OW?'R\u000e2#\u0010Xm\u0010!G\u0013\u0018R(_\u0018!5l\u0016\\'N#T1\u001a\u0015/[\u007f\u000f\u000f\u001e\r>s5] ? hjX5\u000e\u0007M\r\u0006\u0017=5K4,C\u0002\u0000Y='?O5u+/\u0016*$\\*\u001e\u0003\n_U\u000bRF)-\t\u0016&G\u0010'l)\u0003<>d\b7\u0013G\u0013UL=\u0000\u0017p]Jg\u0007\u0006J\u001c\nh\u001a{",
         "9\u0004WsbU=K\u0017\u0011q\t8\u001c\u0017|J\n]\u0019P*m\u001d`\u0004W/tdd\u0004Xuv^%DWh\u000b",
         "t!\u001f\n\u0017?pn_h\u0005ob3!U\u001f~,=\u0010\u0011\u0015m|^",
         "$\f5J$u~U:\u0015\u001c`8\u001e<6g}M|o9f?t\u000274UGMb\r\u0005eEI_h3ri,I\u001d\u0013Qx]\u000f=\u001bg{,M79^dq@,NQaN}+5}C%i/:C{z\u0003,-dwLw\u0013\u0006[D.xh*#5K\t)>_oRn#\u0016R?Lj\u0014t!dd\u000e0Eenw^SD`}v\u000fkJbjp2",
         "0U\u0011:\u007f}c\u000e\u001c!\r`w1K-bea\u0001,{r0h\u0010\u0016:2?um",
         "\nsL^\u0012iXw_\u0012ow\u00180\u007f >yf!E<\tsT\u007fJ\u0000\u000eozMz\u0005#hhr\u001f\r\u0012(xWz\u001c#tLu[\u001f&Y[YZ[\u000enIN\u001b\u001dVm_N\u0012?\nW\u007fMaX4n\u000baB?\u0005\u007fsGR9?Knye\u000b\f@OYD9\u0013IZbX_PT~}f`P\"L}\u0019\u0011\u0000mRz#Y\u0010#Pa\u0019\u0018P,M\u001c",
         "W+W-H\u001a\u0004 \u00079:O\u0019`6mqK\u0004\u001d\u0005%znT\u000b;iJht\f-&\u0000zQ1;:\u0005o\\u\u0007\u001a\u0005g_\u00106jdro.*>@J{.\u001b'vm\n|&;KW^1\u0003\n[nk<<\u0007fzE\u000f=2wxu\u001e\u001f\nz\u001aY\b)fWqY<'>SlY\u0012_W\u0007KEp\u0004fCAV g>H\u0011[<W/BSJL",
         "50Fw(\u0012(nQyG\u0006 tY<<\u0011M7U6{\u001f|s_%+|pkDz$M4aW*G",
         "NtVllFUi_/\u0005[EjF7ii\u0014+\u0019k9>Nl\u001d:g\u0005Gx\u001a0\u0005",
         ")\f%1'\u0003u\u0012piLVe@f<6j9)v\u000f\u0011\u0002%5O\u0015\u000f|t4/\r\u0016V\u0005\u0015d?pj\"<T\u001b\f\u000by)P'6\u000e64$\n\t\u0002\u0015\u0015Y3\nq\f\u0012W\b3S\u0002#P\u0012\u0003i\u0015\u0000h4\f\u000ep\u0013\u007f\r\u0002T;#/4-\f)\\r\u001f\u001cU\u0003\u0016d\u0014\u0013x$\u0017DV-Zv\t*=,Sv\u000e\u0014",
         "O\u0012qd9E\u001d\u0016b(D[]Qofy}<\"g\u0014\u0015L\u001c4~\u001a\u001edH\u001d[4{\u0005-:_+\u0016pI\u0014A&\u001c\u000f37@\"\u0006N)\u001a!\u0010tA3,F\u0011\u000e{\u00111N<#{\u000e\u0000S*ye29We}|)GO\u0013\u0001s\u000b\u001df`\u0004UO\u0014Y\u0015-\u0002(&E;yS63tZy_\u0001A}k=U\u0012\u0011\u001e5#@\u0011\u0011n!uZ\r}",
         "`&_&]k2\"Lj ureTXjwe*^]Z^\u0013+Q&Qm\u0017\u0007L!\\\\o/\u0001%BK';K&xBo\u0006osJin\u0005TsDV\u000f\u0003QZ~k=\u000f\b @(#(~tR{>t}XGI:6n[CY=9S^mW1\u0005QGJ(\u0012\u0005\u007f)Nm\u0001.m\u0018\u001dq.uS)Y{=%0wGn>%@c\u0011t\"I",
         "2\u0001+G\u0003)/_<Il='E4\f\u0017*\u0000J%\u001b\u0017GwZ)J\u000fv3P:\u001alz+Ke\u0015]>!X5v",
         "ftS'oN1d\u001e7^E>{/2,\u001b9{\u001f#&Y(\u000bF)eN';W#'_Wb]`0PgsW\"! ",
         "5tllVs ui/&j<sl3JXh20n&6.>h)\u001cwn1uT",
         "%`jl)\u0014rp'|\u0018\u001fuy\u0016yjAzo&h`\u0003k\u001f\u007fb#\u0014d/nha\u0005\u0014vd+v\n$gnigz",
         "\u0004d0d0\tRm,$\u000f\b\br97f\u00041|9'bbVjl>rX\u0017*c#\u000f",
         "\u00003l\u001dU\u0015R7\u007fQ(\u000b\u0012pG\u001ah-\u0007\"]nF%CeEzd\b^.z}cQB\u0002>Q\u0012'\u0002\u000e_ebSN\"HrY.C\">bA2W,AYOS^\u0005^dUWd\u000ebopSPc]fu6Z,IZe!O\u0011q\u007fb4{\u001b\u007fqZ\u0010|l~Rk0B>>#\u0015\u000fN``\u0012Q\u0005]0\u0003LO\u0010^0sX\u0019\nB\\",
         "j\u0000nDpm/\u0005\u007fU\fi;\nyTl\rk\rf\u0014o</\u0007uD\f",
         "\"\u0003WC=:p\u0007D\u000f@$0@I\u0014\u0002;DTx8\u0011\u001e[\ng\f\u0012\u001ez+H=q1N\u0002i\u0019\u0010;-\u0005u0\u001c-&\u0005f\u0007zqq\u0016AF\u000b\b\\\u0001};&#C\u0005f\r\u001c!c\u0014Q:}{|=w3\u001f\u0000N!\u0006:\u001a9[T\u007f\r\u00073#4\u0004:1\u001d\"\u0002c\u000f\u007f|u\u0013g}#3&\n\u0003\u0018 y|\u00148"
      };
      w = var6;
      String[] var7 = new String[90];
      var7[2] = "java/lang/Boolean";
      var7[7] = "java/lang/Integer";
      var7[12] = "java/lang/Long";
      var7[15] = "java/lang/Float";
      var7[21] = "java/lang/Double";
      var7[24] = "java/lang/Void";
      x = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Welcomer";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Mode";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "Text";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "Welcome to Mio.";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "Smart";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "\u266a \u0001";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "Welcome to %s";
   }
}

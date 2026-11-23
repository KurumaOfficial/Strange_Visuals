package me.mioclient;

import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.SimpleOption;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.MathHelper;

public class ZoomModule extends Module {
   private MioType0042 m$$9NLjTjNJPg8kx5BgAUopYKQ7aBahmRGe7ebzFXGFeJf1569AupC5BHFq9I6kiVGT4g55DI1243WE7YBjFHtVMayvI7bQUbVHm;
   protected MioType0042 m$$YMrjjSKdN0ffm27N2fxlRsInrQDZYNzxHAP2ybqJbkxRDWnSTC9Bwtq7tIm3uNXo7BquaW5YDw5RCZWtKWOacolfMywXJspDP;
   private MioType0042 m$$ysBIJjKSYXM1yELbS08uqQsyaZo8OMJO2dX9Iz8HAZyfjKM3qIM00rl2LUBCx9RGVEyFJlgJ8y3ddzsOjEpl38UO4IbLJRwUC;
   private MioType0042 m$$8oF66czw3jT0Kb4CXkLzx842rtKIrQq2kDmmtFjkhOG8sxRJwe4VMFDAS6HzoV1Q94VGxcRlTXh1PI57YLb4FXAFZ7sKqjc5N;
   private final MioType0408 m$$6OU2Nidm3ZAKbW9UFQFAdVHnWp1pGULLiGM3FDICexEXx2VebqPhuUNeA48wET4XmQIGacVsMJuWsZvrqqCAcIhvNwSmbba6R;
   protected int m$$B6HAuUh1VADConMwrSeguXlpJNZXLov3csVFiirPf45xYbbqHvPT2MHtfnMdm0dDeD0hE7WFDWE51QSafjgqh8ohj9iELZnXR;
   protected boolean m$$wGvm4vZof95VGM8AFK9REBbeG96m7JSk5MXsRPmCiKEzVM05V87Yr6AFOO51cg6c0gBEtKXpTgHomoODh2Lpih7Gp1hhUI9iA;
   protected boolean m$$6wBLMxIedwf99EK6H4AuINp7g10aM7BxeLfsUHeLKCpCWLhQNrLFDIJfEfmjtXr2NFzUVxfrNSi64mKrCfuvoLFpxPMuFvcfh;
   private final MioType1456 m$$d10XZ1WeAoiOEAQvptCKFo3vxk2CskWyTYWKGW7Bq6lugHUCVmoxU1b1nvWWvxtI1oHpwLUNaCIF8g6jqThjCD7Ks7d0x8o42;
   private final MioType1456 m$$G6LD85EKp9qJDmxjJzfGeuLNsIJkJ5PtK5w61vIbGW3RWAgAaeXtibUacmqCduL2vBtqQ9R0AsyOYYLSniLNv9vhVF5zV2ykI;
   private static int protectionSeed = -1175853471;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public ZoomModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.RENDER);
      ZoomModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$6OU2Nidm3ZAKbW9UFQFAdVHnWp1pGULLiGM3FDICexEXx2VebqPhuUNeA48wET4XmQIGacVsMJuWsZvrqqCAcIhvNwSmbba6R = new MioType0408(this);
      this.m$$d10XZ1WeAoiOEAQvptCKFo3vxk2CskWyTYWKGW7Bq6lugHUCVmoxU1b1nvWWvxtI1oHpwLUNaCIF8g6jqThjCD7Ks7d0x8o42 = new MioType1456();
      this.m$$G6LD85EKp9qJDmxjJzfGeuLNsIJkJ5PtK5w61vIbGW3RWAgAaeXtibUacmqCduL2vBtqQ9R0AsyOYYLSniLNv9vhVF5zV2ykI = new MioType1456();
   }

   @Override
   public void onDisable() {
      MioType1456 var10000 = this.m$$d10XZ1WeAoiOEAQvptCKFo3vxk2CskWyTYWKGW7Bq6lugHUCVmoxU1b1nvWWvxtI1oHpwLUNaCIF8g6jqThjCD7Ks7d0x8o42;
      int var3 = -1385584578;
      byte var2 = 100;
      ZoomModule var1 = this;
      long var6 = var1.m$$yTCyFijNItis1kNXmOnUHSMS7bu8ALOOdFljZSMtAeRcSJfDbFvXv53kYNNwVcFv8x0N9zNTnKX4JuzmZNtk9vEsBTLL19nBt(var2, var3);
      float var5 = 0.0F;
      MioType1456 var4 = var10000;
      var4.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5, var6);
      var10000 = this.m$$G6LD85EKp9qJDmxjJzfGeuLNsIJkJ5PtK5w61vIbGW3RWAgAaeXtibUacmqCduL2vBtqQ9R0AsyOYYLSniLNv9vhVF5zV2ykI;
      int var10 = -1385584578;
      byte var9 = 100;
      ZoomModule var8 = this;
      long var13 = var8.m$$yTCyFijNItis1kNXmOnUHSMS7bu8ALOOdFljZSMtAeRcSJfDbFvXv53kYNNwVcFv8x0N9zNTnKX4JuzmZNtk9vEsBTLL19nBt(var9, var10);
      float var12 = 0.0F;
      MioType1456 var11 = var10000;
      var11.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var12, var13);
      m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options.smoothCameraEnabled = this.m$$wGvm4vZof95VGM8AFK9REBbeG96m7JSk5MXsRPmCiKEzVM05V87Yr6AFOO51cg6c0gBEtKXpTgHomoODh2Lpih7Gp1hhUI9iA;
   }

   @Override
   public void onEnable() {
      ZoomModule var1 = this;
      if (var1.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         ZoomModule var2 = this;
         var2.disable();
      } else {
         MioType0408 var4 = this.m$$6OU2Nidm3ZAKbW9UFQFAdVHnWp1pGULLiGM3FDICexEXx2VebqPhuUNeA48wET4XmQIGacVsMJuWsZvrqqCAcIhvNwSmbba6R;
         MioType0280 var3 = m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
         var3.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var4);
         if (!this.m$$6wBLMxIedwf99EK6H4AuINp7g10aM7BxeLfsUHeLKCpCWLhQNrLFDIJfEfmjtXr2NFzUVxfrNSi64mKrCfuvoLFpxPMuFvcfh) {
            GameOptions var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options;
            SimpleOption var6 = var5.getFov();
            Integer var7 = (Integer)var6.getValue();
            this.m$$B6HAuUh1VADConMwrSeguXlpJNZXLov3csVFiirPf45xYbbqHvPT2MHtfnMdm0dDeD0hE7WFDWE51QSafjgqh8ohj9iELZnXR = var7;
         }

         MioType1456 var10000 = this.m$$d10XZ1WeAoiOEAQvptCKFo3vxk2CskWyTYWKGW7Bq6lugHUCVmoxU1b1nvWWvxtI1oHpwLUNaCIF8g6jqThjCD7Ks7d0x8o42;
         int var8 = 1065353216;
         int var11 = -1385584578;
         short var10 = 200;
         ZoomModule var9 = this;
         long var14 = var9.m$$yTCyFijNItis1kNXmOnUHSMS7bu8ALOOdFljZSMtAeRcSJfDbFvXv53kYNNwVcFv8x0N9zNTnKX4JuzmZNtk9vEsBTLL19nBt(var10, var11);
         float var13 = 1.0F;
         MioType1456 var12 = var10000;
         var12.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var13, var14);
         this.m$$wGvm4vZof95VGM8AFK9REBbeG96m7JSk5MXsRPmCiKEzVM05V87Yr6AFOO51cg6c0gBEtKXpTgHomoODh2Lpih7Gp1hhUI9iA = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options
            .smoothCameraEnabled;
      }
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType0510 var1) {
      ZoomModule var2 = this;
      if (var2.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         ZoomModule var3 = this;
         var3.disable();
      }
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1717 var1) {
      MioType1717 var4 = var1;
      if (var4.m$$IvBg8JxGuLNL7PLoTOoBarkJv7bH8AOExIPfWM8O6fG8WqXJ0pFTUziZ7kbuU2mBtLUOs0ktGYM2kKgaYmmTQSoL9Mbtn6b8M() != 0.0) {
         MioType0042 var5 = this.m$$ysBIJjKSYXM1yELbS08uqQsyaZo8OMJO2dX9Iz8HAZyfjKM3qIM00rl2LUBCx9RGVEyFJlgJ8y3ddzsOjEpl38UO4IbLJRwUC;
         Boolean var6 = (Boolean)var5.getValue();
         if (var6) {
            float var10000 = this.m$$B6HAuUh1VADConMwrSeguXlpJNZXLov3csVFiirPf45xYbbqHvPT2MHtfnMdm0dDeD0hE7WFDWE51QSafjgqh8ohj9iELZnXR;
            MioType0042 var7 = this.m$$8oF66czw3jT0Kb4CXkLzx842rtKIrQq2kDmmtFjkhOG8sxRJwe4VMFDAS6HzoV1Q94VGxcRlTXh1PI57YLb4FXAFZ7sKqjc5N;
            Integer var8 = (Integer)var7.getValue();
            int var9 = 75 / var8 - this.m$$B6HAuUh1VADConMwrSeguXlpJNZXLov3csVFiirPf45xYbbqHvPT2MHtfnMdm0dDeD0hE7WFDWE51QSafjgqh8ohj9iELZnXR;
            float var10001 = Math.abs(var9);
            int var11 = 2051206504;
            ZoomModule var10 = this;
            int var2 = (int)(
               var10000 - var10001 * var10.m$$Mv617Q7EbjM3s6z6q3uFqhkw5ObPK5bv9myaqyhlmmSh1aCZAteIGFuB5TiLP9InPrn154vkIw136k1z1D7TzZkSgpiYVcPPO(var11)
            );
            int var13 = -87863182;
            MioType1456 var12 = this.m$$G6LD85EKp9qJDmxjJzfGeuLNsIJkJ5PtK5w61vIbGW3RWAgAaeXtibUacmqCduL2vBtqQ9R0AsyOYYLSniLNv9vhVF5zV2ykI;
            double var28 = var12.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2(var13);
            MioType1717 var14 = var1;
            double var31 = var14.m$$IvBg8JxGuLNL7PLoTOoBarkJv7bH8AOExIPfWM8O6fG8WqXJ0pFTUziZ7kbuU2mBtLUOs0ktGYM2kKgaYmmTQSoL9Mbtn6b8M();
            long var15 = 4621819117588971520L;
            var10000 = (float)(var28 + var31 * 10.0);
            var10001 = var2 - this.m$$B6HAuUh1VADConMwrSeguXlpJNZXLov3csVFiirPf45xYbbqHvPT2MHtfnMdm0dDeD0hE7WFDWE51QSafjgqh8ohj9iELZnXR;
            float var19 = var2 - 10;
            float var18 = var10001;
            float var17 = var10000;
            int var3 = (int)MathHelper.clamp(var17, var18, var19);
            MioType1456 var30 = this.m$$G6LD85EKp9qJDmxjJzfGeuLNsIJkJ5PtK5w61vIbGW3RWAgAaeXtibUacmqCduL2vBtqQ9R0AsyOYYLSniLNv9vhVF5zV2ykI;
            var10001 = var3;
            int var22 = -1385584578;
            byte var21 = 100;
            ZoomModule var20 = this;
            long var25 = var20.m$$yTCyFijNItis1kNXmOnUHSMS7bu8ALOOdFljZSMtAeRcSJfDbFvXv53kYNNwVcFv8x0N9zNTnKX4JuzmZNtk9vEsBTLL19nBt(var21, var22);
            float var24 = var10001;
            MioType1456 var23 = var30;
            var23.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var24, var25);
            MioType1717 var27 = var1;
            var27.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
            return;
         }
      }
   }

   protected int m$$6IHT05AcfSx9gCY3D9LdEwdkAbC0XpAYQlHk5ScgjZpKkmh32HR7Jtg3YthMoMuheNrfZSZ5MB1zq011I97AnQJZooVvg0n25(int var1) {
      float var10000 = this.m$$B6HAuUh1VADConMwrSeguXlpJNZXLov3csVFiirPf45xYbbqHvPT2MHtfnMdm0dDeD0hE7WFDWE51QSafjgqh8ohj9iELZnXR;
      int var10001 = (16777803 + (var1 & 3) ^ 512) - (var1 & 65536) ^ 16777216;
      MioType0042 var3 = this.m$$8oF66czw3jT0Kb4CXkLzx842rtKIrQq2kDmmtFjkhOG8sxRJwe4VMFDAS6HzoV1Q94VGxcRlTXh1PI57YLb4FXAFZ7sKqjc5N;
      Integer var4 = (Integer)var3.getValue();
      int var5 = var10001 / var4 - this.m$$B6HAuUh1VADConMwrSeguXlpJNZXLov3csVFiirPf45xYbbqHvPT2MHtfnMdm0dDeD0hE7WFDWE51QSafjgqh8ohj9iELZnXR;
      float var21 = Math.abs(var5);
      int var6 = (-310122378 ^ var1 << 3) + 12184038 ^ var1;
      int var8 = Integer.reverse(var6) - protectionSeed;
      ZoomModule var7 = this;
      int var2 = (int)(var10000 - var21 * var7.m$$Mv617Q7EbjM3s6z6q3uFqhkw5ObPK5bv9myaqyhlmmSh1aCZAteIGFuB5TiLP9InPrn154vkIw136k1z1D7TzZkSgpiYVcPPO(var8));
      MioType0042 var9 = this.m$$ysBIJjKSYXM1yELbS08uqQsyaZo8OMJO2dX9Iz8HAZyfjKM3qIM00rl2LUBCx9RGVEyFJlgJ8y3ddzsOjEpl38UO4IbLJRwUC;
      Boolean var10 = (Boolean)var9.getValue();
      if (var10) {
         var10000 = var2;
         int var12 = (((-1671984488 ^ var1 + 16) + 18 >>> 18 | (-1671984488 ^ var1 + 16) + 18 << 14) ^ protectionSeed) - 16;
         MioType1456 var11 = this.m$$G6LD85EKp9qJDmxjJzfGeuLNsIJkJ5PtK5w61vIbGW3RWAgAaeXtibUacmqCduL2vBtqQ9R0AsyOYYLSniLNv9vhVF5zV2ykI;
         var10000 -= var11.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2(var12);
         int var13 = (
               (((-887155823 ^ protectionSeed + var1) >>> 7 | (-887155823 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
                  | (((-887155823 ^ protectionSeed + var1) >>> 7 | (-887155823 ^ protectionSeed + var1) << 25) ^ var1) << 29
            )
            ^ protectionSeed;
         float var22 = Float.intBitsToFloat(var13);
         int var14 = (-2637975 ^ var1 << 3) + 12184038 ^ var1;
         int var15 = Integer.reverse(var14) - protectionSeed;
         float var18 = Float.intBitsToFloat(var15);
         float var17 = var22;
         float var16 = var10000;
         return (int)MathHelper.clamp(var16, var17, var18);
      } else {
         return var2;
      }
   }

   public float m$$Mv617Q7EbjM3s6z6q3uFqhkw5ObPK5bv9myaqyhlmmSh1aCZAteIGFuB5TiLP9InPrn154vkIw136k1z1D7TzZkSgpiYVcPPO(int var1) {
      int var3 = (-57463228 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
      MioType1456 var2 = this.m$$d10XZ1WeAoiOEAQvptCKFo3vxk2CskWyTYWKGW7Bq6lugHUCVmoxU1b1nvWWvxtI1oHpwLUNaCIF8g6jqThjCD7Ks7d0x8o42;
      float var10000 = var2.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2(var3);
      int var4 = ((-8021090 + (protectionSeed - var1) >>> 6 | -8021090 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
      int var6 = Integer.reverseBytes(var4) ^ protectionSeed;
      float var5 = var10000;
      return MioType1663.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(var5, var6);
   }

   private int m$$yTCyFijNItis1kNXmOnUHSMS7bu8ALOOdFljZSMtAeRcSJfDbFvXv53kYNNwVcFv8x0N9zNTnKX4JuzmZNtk9vEsBTLL19nBt(int var1, int var2) {
      MioType0042 var3 = this.m$$9NLjTjNJPg8kx5BgAUopYKQ7aBahmRGe7ebzFXGFeJf1569AupC5BHFq9I6kiVGT4g55DI1243WE7YBjFHtVMayvI7bQUbVHm;
      Boolean var4 = (Boolean)var3.getValue();
      return !var4 ? 0 : var1;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{"\u00c9\u001bG\u008c", "\n\u00bf?\u0018\u0016\u00e3\u00a67\u00f7\u0016\u0005\u009d\u00e5\u00d1\u0094\u0088:\rc\u00eb\u0006"};
      e = var0;
      String[] var1 = new String[2];
      f = var1;
      long[] var2 = new long[]{
         1537593447090930786L,
         -4147344253809717933L,
         7963006749747489508L,
         -8286717235410692335L,
         3608566640787506370L,
         -6739050105916103553L,
         -8728646496979108603L,
         -7411609502909918637L,
         5106512798692673724L,
         -3626489835070513943L,
         -8484215833308815642L,
         1980055579468275080L,
         4522410610196588617L,
         9064608670900191053L,
         -5042910953130040200L,
         7989326547021251258L,
         6915615188410860208L,
         -3724918461161355104L,
         7605140781883423467L,
         -791512107651768367L,
         -7613418763092264738L,
         8037406036832615393L,
         7048649494614490582L,
         6779777892226893190L,
         -2088929579583285876L,
         -7367508702566107271L,
         -435924379383880682L,
         7432910048731521665L,
         8995508448459450419L,
         8028743495835378852L,
         -3004926458433833115L,
         -3846871254133704048L,
         -3640620383716140834L,
         -8508473485916653272L,
         2645626585043949288L,
         -4278620681990344293L,
         -4047550996556947559L,
         -3805031917508272516L,
         -6718002678777102067L,
         -992763574708710891L,
         -3261825925349229657L,
         -9017187345928359462L,
         -3412367085881346265L,
         4293819298840982647L,
         6324627335783524719L,
         -9145116039967064742L,
         6860219342881576116L,
         2714891990889419925L,
         3896282643525586441L,
         6177892218041998059L,
         -5240964373796609018L,
         -1985267584997579026L,
         -9196156081382124247L,
         3353143391105792576L,
         -4362342974026220215L,
         -6812659092026371212L,
         -8793394660518288399L,
         6161289325941783112L,
         -4159000665638556881L,
         -5620919972986590925L,
         -6587343555611491784L,
         932784390906332255L,
         2955932598342347489L
      };
      g = var2;
      Integer[] var3 = new Integer[63];
      h = var3;
      long[] var4 = new long[]{7040969639662608522L, 2863629891564520508L, 4043488424331990281L, 1883352994826046930L};
      i = var4;
      Long[] var5 = new Long[4];
      j = var5;
      Object[] var6 = new Object[]{
         "^x\u0012\u0018n\u0011PqU\u0010i\n\u001dp\u0018Qw\fct\u000e\u0001O=\u0003Xe$k\u0014uW\rCIKY)y\u0003S3IQ\u000f\u001bC\bdl\u0005A`\u001fIjX\u00007\u0018UYs\u0005p\u0018\u0001_l\u0010b\u0004TgD1v\bv-W7PGtI\u0005F3LpO\u000e\u0013iMVq\u007f>CJDK\u000e3i\bp{\t?4",
         float.class,
         long.class,
         void.class,
         "\u001c=5\u001d\"W\u00172$REU\u00029$\u0019~",
         int.class,
         "B=b\u000f/:L4%\u0007(!\u00015hF%mW,\"!\u0010\u0019~\u001fyU\u0011\fk+|(0,wn*\u0017v'\u0016,*Q\u000e;|n 1<\u0004[h$\u0001\u0012\u001aD\u0002{'\u000b<u.$!\u00137\u0018\u0016$)'gDl\u001d\u0017t\u001c}\ry\u001au0z {\u00001=k48+\u000fm[/-\u0014,0}o/\f\u0011",
         "\u001e\u001e\rx-y\u0015\u0011\u001c7Ey\u001b\u001e\u000f",
         "an&~\u00038an1\"\u000f7{%1<\u000f\"|Taa[",
         "'=\\O7+'=K\u0013;$=vK\r;1:\u0007\u001fPmp",
         "_a\u00193!VQh^;&M\u001ci\u0013z'}\u0004J\u0005(\u0018P}6g9\u0003lHiT\u0011;oVfmn\r\u0001PBbm\u0019m\nTp?#THm\u007f\u0007\fr|uxk\fr|~\u0000:,\u000e\u00036u\u000bp]~@X?2ntM[g8\bHq]:\u001av~~u\b<Q\u007fc\u0002\u0004\fm\u000bwd+\u001e",
         boolean.class,
         "l[\"\ra`bRe\u0005f{/S(D1uO\u000b:0@~JL}\u000b@<cn=-Pz@_B%=DwDD\u0014Ih3n[\u0018>74DN\u0013JxE]V\u001aGAoIV5\\dsumWk_tJk/G|`vFYm[3vF\u0005YUR\f~\u0015?9Hz89KVRiU\u0011O",
         "\u001d|k6OS\u0016szy.]\u001dx~#",
         "0\u0011=BC\u0013>\u0018zJD\bs\u00197\u000bk,nEQiB\u001e\u000fL]j\u001a\u001f3#jGDO(Mgc}\u001f\u0011\u0018q}N\u0010h\u001cX\u0019P23\u0018wW\u001e(\u001e\u001bq]\u001fJ\u0016\u001bkKD\u0017\u00159]}D\teAbH`I>?$\u007f\u001fL,'$ei\fe5|nx\u000f\u0005\u0000~lOHj\u0018+yr",
         "ZE0OT\u001bQJ!\u00008\u0018_H#O\u0014",
         "\u001btmC@n\u0015}*KGuX|g\n\u0019V8K7t\u001a`3{zY\u001a8D#+Ee{\u001ca\u0017`\u007fnET\u000biaq\u0004v0`Zh\u000f\\\u000fM@L,a([soNys]\u001di2}q\u007fHT\u0002E\u0005\u001ahj9r'^o3,B\u001bkqQ?Izh`J9)uIXy\u001b~$gM",
         "%D'[09+M`S7\"fL-\u0012.g\u0000dgY\u000f1.x]th?0HSU\u0012\u0006&v0q1d\u000fH@~a7\u0018iB\u000e5\u0000\u000fB@A5:2L_\u007f\u0016;:\u0019x\u0004:o\u001aYel?\u00050@jxj>\u007f\u0018XT\t>\u000fph`# \u0001yq\u007f;\u0006\u0003keL\u001a\u0014>i;N>",
         "\r\u000e\f\u000b\u0013c\u0003\u0007K\u0003\u0014xN\u0006\u0006B\u0002e3\u0006SP;h3)@<\u0002v-\u000f\u0013\u0016\u0012?3%g1\txQ\u000em*5A/9\u00152\fM8\u0002\u00136/C*.u0=DP\u0005z30i29\u0015\u0013\u001d<3\u001eG? D\u0007SW?3V6/@\u001e)J\"*\u0012\"\u000fy8\u001f\u0016/\u0017B.\t[U\u001f",
         double.class,
         "`\u0002Z\u0017gI`\u0002MKkFzIMUkS}8\u001d\f9\u0012",
         "+\u0002$l\u000b1%\u000bcd\f*h\n.%S\u0013\u0010\u00159d(\u0004!?~L44'_^C2h%\u000fHX\u0010&\u0005PK8'$\u0003\u0003\\r\u000f232_D\u00048tSO1\f/*Vir\u000ei7S^MW\u001c4*=i\u0010\t\u000fVnx%*\n\"Zs\u001b\u0019\u0011+xS\u000f:p\u0003gD\r6\u0002_r6\u000b",
         "<Z\u0017~!^7U\u00061K]#Y\rz",
         "ou4@nkdz%\u000f\rfq|",
         "@*0n\u0004jN#wf\u0003q\u0003\":'(FZ\n{o&3b\"[0\u0001BB+Oe#=\u001b\bzh\u0014T_xiwXkO<vU$@c)xD/Joxki/Ju\u000byi\fV^.JD,Rh8w; L|-uB'2\u001f(vU[\\Y\u001fTo\nc\u0019\u001a)N!`yv[N,",
         "\u00066%q\u0019L[\"\"\u000b\u0012\u0010F\u0003_Z\u001cnW9Cm\u0016\\\t6\u007fj\nr;\u0006zG\r`\u0004crvMp!\u0006cG\u0011D\u0003'`B<S/&$j\u000bA8gb2\bW8n@n2w;\u001d'P\u000b\u0003\u0017>@a\u001a{1.F[.f\u000f\u0019th%G/8Fw,R\u0014$ 41v\u000b\u001a\u001f2H\rRg'5\u001e\rV_%1\u000b\u0006[\"p1JGjefw\u0006\u0003\u0018>}g\u0006<",
         "%^Fxv\u0014uN\u001dt\u0015Hb\t>a_B~g\u000fPhi\ba@GQJ\u0012b\u0018U|W-g\u0001 \u007fm~l8Rel\u0016K Z%jpK0/JT\u001egGg[q\u0013W\u001eM*N$X\"%pg2a\"Xn\u0015-Y0NP\u0017-f\u0010vDH+y&Dri\u007f`\u0015cs\u0013$\u0015:\u001fyUwE\u0019mxC/H\u007f",
         "A*A\u0006U\t\u001d*\u0016\b<\u0004\u001coy\u001dX\u0018\u0017\u0013\u001c\u0011W[\u0000sZ\rAZz",
         "1d\u0013t/\u00186:\nvWE!w\u001f\u0016\u001cQC:\f\f\u0016\\l W)\u0011ph\u001c\b\u0017\u0017{H\u0000Q *\u0010D\u001f)\r;ni9<\u0011\u0012\\D64!\fbc\u0017\u0004\u0004)psfU)\u0006fK$0!\u0019^=+V\ffRK\u0007\b\t\u0007\u001cO&\u001c/\u0005fq8_4\u001a[G\u0007*\u000en\u0011k\u0011\u0012JlEfe\u0014**Ypdnq2K3!\u000e7.]2[U/<\u001ew;\u00133*\u001f\r",
         "w^$TM\u000bnV-V0YyV/\u0004YU@X/\u0014]3!J!S\u000eJq\u0000zY0",
         "W^h=|p\u001b\u0000u*B}\f\u001fX.>g6\u0004\\+%u\u0016c)*)\"\u0010\u0003o6?#jZ-~z$R]{~~\u001c",
         "\u0010c\u0019U7kMw\u001e/<7Pw\u001fTf{6p\\i\u0019cEj}n\u001eA:ZEr\u0014E@`\u001et!B\u0006mft9@0NYO?k,FL~fp9U\u007f\u0017&p?1~k\u0001R\u001breR&g\u0007i{v\u0014Q#RHc(\"\u0005LAC8j\u001f{GQ+T6na\u001e;I&0#\u0014<pBpCR fC\n\u001a\u0010h#D2\u001dFh'|",
         "\tH\u0000_dp\u000bYU\u0004\r.YF\u000f\u0001a\u001c\b\u0003_^=K\n_S\fg7H\u0007V\u0014\r",
         "\u001c\u00046H2-\u001c\u0011 EI\u00077\u0002\u0003%(>\u001c\u0019o.tl\r:\r0v\f*\u001d6\u000f,mN:5\u00068m*:h\u0014\u0000\u000e\u0002$\u0002I6\f:7;\u001f411D8H\u00078=\u001d\u001d\u000e\u0005/*\u0015\u000f(\u0011.,*c>\r03E0\u000e;;O95)\u0019\u0013\u001dC\u0003/\t>9=\"M\t%\u00136\u0012tso\u000f@c\t&oN\u0001RO,>M\u00002\t0(Lz",
         "RV\u0001/aB\u0004\nYc\r\u001eAK#\u0003}\u0017W)\u0013'1\u000b\u0010\u00188\u001bG\t\u0016(?;U8\u000f\"8\u0015=*\u0006_Q\u001ec\u001f+WQ>F\u0004.\u001d\u0001\fa#*?<\u0014n?V\u0003\\#WD\u0017.\u0003\u0019v=\u0017^?\u001a}\u0012\r\"\u001df=0*&$fD*?Z_\u000ev8\tZ\b5G\u00152_%^2\u0000\u0007]_'bJ\\Wa",
         ", -5\r>w.#h3ck3*osx6Cy-qh'&53oO>v=\u0014\u0003{\u0002S/*jE\ts\bol8\u0005b//\bJ\u0017 z+\r]<B&\u0014ud\u001b\\\u000e3r^|\u007f!\u001c\tG\u001dD=n\u000bM\u007f_\u001f=lg\u000bC ,~8\u0007u\u001b)Qe?a&\u0010mmv}%R\n9v'|j\rov#DiVmye$/J{x\u001f}m\u0002>\u007f'z;\u0002:G",
         "rXFrDM-@Xr\u007fBn\n\rc\u0000B3trU\u0010_\u0000Wl1#|\u0005E\u0007>>\u0018xhx^\u0013}{hPQ=H\u0010_|1\rx\u0004[xp2{:j[o2i!D\u0007tFX>L\tw\u0001x?i\u000ea#e\u0006WfJ\u0000j3\u001cIS\u0005W$t\\nGw\u0013Fi~>\u001a\u000fi\u000b\u000fNC{F\u000fqO\u0018+^65\u0006[3\u0019Dn\u001dK3&",
         "o\u0007wr\u0006\u0019i\u0002m-~\u0004n\u0004kw\u00126:E0.Ea:G:(FY=\u0011:,~X<I3(F_jI7\u0010G^2@3(@\b2D\u000b)AP;@3.\u0017P?x",
         "sA-n#4x]'g\u001f72\nY$#(@ZUG \u0000%mepg4D}$F@\u0011@k&@X\u000eS\u001fF[z,s[PFx\u0018btSwo\u0013N\u001c!N$\u0014TMwpu\u000e!z~P%\b _Z/Y\u001cD[`@E\bcHP_bhx\u0016Yn~o`WX\"o\fLX[\u001e%+bW#l~0rW\u001c",
         "MnG\u001e\u001e}M{Q\u0013ecYu~_:C_,{h9\\ayDo\u000bYsmM[9I~LB~\u0017\\KWyz&]\u001b_F\u0013\tfozZ|\u0007e\u001dw\u0018c:Z\u001aW\u001ch8fF(Hd\u000bUy|\u001fzX~hn]P\\9l{go\u0001JXm|P\tocKmo\u001f\u007fYtQ\"Ta\u001bp\u001a\\U:Kh#\u0018\u001cyS/QC\u0007iS\u0010",
         "I`\u0006Z\u0014Z\u0015`QT}L\u001f'\rR\u0006[rb\u0005CCL\u0012$\u0019UB6I<\u000b\u0016\u0007V\u000f \u001d\u0017}",
         "cn2`p14~=1Nhjw0G/pvM8A)qgu2\rt6q+np!60j_a65mw-` m`\u0011",
         "X#SS\u001e\u0006\u000b\"Q\u0010n\u0005]</\u0011\u000b\u0007\t=OW\u0017\u0011\bG\u0014O\u0005RM'RS\u0013S7",
         "V>J^C]Q`S\\;\u0000F-r\u001e\u0005\\UX\b-Q\u0007/:L^I[\u0013:J.B\u0005\t~\n'Q=)<]\u001e\n\u0000\u001bhN\u0011[\u0001\u000fdl\u0000\u0002\f!S~\u001cV$%OJ*\u00069\u000bEoQz\u00032{QY\u0006Y\u0014bv\u001f\u0002^Tb\u000e\u0012\u0002)U]E2X>\u0005yV1e\u000e2Yp`\u0000\u0000\u0001?M\u0000F\u001c\u0017>7Y\u0004TR9\u000f^RTV\u0001",
         "-5\u0007 h8`(\tq\u0017o}6_$sn\u001cwO2f<n,T\"f\u0003",
         "^:rV\u001e.\u001cbwNt7\r#.[\u0018\u0005\\fq\u0001ORQ;w\\M,P`'Dt",
         "p'\u001a\u0001'\u0006 8\u0001\u001e_\u0003w5!\u0014;\u0011wIN\u0019f\f#7OB6\u0014\u001a",
         "lf<`)k0fkn@}:!7h;j\u001d.&\u007f;\u0007l:1,:g*&'-@<24dh z.\"e\u0012"
      };
      m = var6;
      String[] var7 = new String[48];
      var7[1] = "java/lang/Float";
      var7[2] = "java/lang/Long";
      var7[3] = "java/lang/Void";
      var7[5] = "java/lang/Integer";
      var7[11] = "java/lang/Boolean";
      var7[19] = "java/lang/Double";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Zoom";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Zooms your camera in.";
   }
}

package me.mioclient;

import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.SimpleOption;
import net.minecraft.util.crash.CrashException;

public class MioType0408 implements MioContract1416 {
   private final ZoomModule m$$KSbZlGwpEpYsjgk6zQV2WjHdaENWRtLrAtZ86Ey3gFRPVfspVUaGaV4cJAxTtXf42oZjZUa96UJtlyMtKHT2xDRQZvATfRGrk;

   public MioType0408(ZoomModule var1) {
      this.m$$KSbZlGwpEpYsjgk6zQV2WjHdaENWRtLrAtZ86Ey3gFRPVfspVUaGaV4cJAxTtXf42oZjZUa96UJtlyMtKHT2xDRQZvATfRGrk = var1;
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType0510 var1) {
      int var2;
      GameOptions var15;
      boolean var10001;
      label23: {
         int var4 = 1205503472;
         ZoomModule var3 = this.m$$KSbZlGwpEpYsjgk6zQV2WjHdaENWRtLrAtZ86Ey3gFRPVfspVUaGaV4cJAxTtXf42oZjZUa96UJtlyMtKHT2xDRQZvATfRGrk;
         var2 = var3.m$$6IHT05AcfSx9gCY3D9LdEwdkAbC0XpAYQlHk5ScgjZpKkmh32HR7Jtg3YthMoMuheNrfZSZ5MB1zq011I97AnQJZooVvg0n25(var4);
         GameOptions var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options;
         SimpleOption var10000 = var5.getFov();
         int var6 = var2;
         Integer var8 = var6;
         SimpleOption var7 = var10000;
         MioType0585.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7, var8);
         var15 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options;
         ZoomModule var9 = this.m$$KSbZlGwpEpYsjgk6zQV2WjHdaENWRtLrAtZ86Ey3gFRPVfspVUaGaV4cJAxTtXf42oZjZUa96UJtlyMtKHT2xDRQZvATfRGrk;
         if (var9.isToggled()) {
            MioType0042 var10 = this.m$$KSbZlGwpEpYsjgk6zQV2WjHdaENWRtLrAtZ86Ey3gFRPVfspVUaGaV4cJAxTtXf42oZjZUa96UJtlyMtKHT2xDRQZvATfRGrk.m$$YMrjjSKdN0ffm27N2fxlRsInrQDZYNzxHAP2ybqJbkxRDWnSTC9Bwtq7tIm3uNXo7BquaW5YDw5RCZWtKWOacolfMywXJspDP;
            Boolean var11 = (Boolean)var10.getValue();
            if (var11) {
               var10001 = true;
               break label23;
            }
         }

         var10001 = false;
      }

      var15.smoothCameraEnabled = var10001;
      if (var2
         >= this.m$$KSbZlGwpEpYsjgk6zQV2WjHdaENWRtLrAtZ86Ey3gFRPVfspVUaGaV4cJAxTtXf42oZjZUa96UJtlyMtKHT2xDRQZvATfRGrk.m$$B6HAuUh1VADConMwrSeguXlpJNZXLov3csVFiirPf45xYbbqHvPT2MHtfnMdm0dDeD0hE7WFDWE51QSafjgqh8ohj9iELZnXR
         )
       {
         ZoomModule var12 = this.m$$KSbZlGwpEpYsjgk6zQV2WjHdaENWRtLrAtZ86Ey3gFRPVfspVUaGaV4cJAxTtXf42oZjZUa96UJtlyMtKHT2xDRQZvATfRGrk;
         if (!var12.isToggled()) {
            MioType0408 var14 = this;
            MioType0280 var13 = m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
            var13.m$$QrVwFi97paDED2BXJsOdKyxhs6rxar8H4XwjzCgtVLjpDp5UR7cVyvlzAo9EQEv4GsDZkpts9shTTqtmrvFkmrFXto87uBngN(var14);
            this.m$$KSbZlGwpEpYsjgk6zQV2WjHdaENWRtLrAtZ86Ey3gFRPVfspVUaGaV4cJAxTtXf42oZjZUa96UJtlyMtKHT2xDRQZvATfRGrk.m$$6wBLMxIedwf99EK6H4AuINp7g10aM7BxeLfsUHeLKCpCWLhQNrLFDIJfEfmjtXr2NFzUVxfrNSi64mKrCfuvoLFpxPMuFvcfh = false;
            return;
         }
      }

      this.m$$KSbZlGwpEpYsjgk6zQV2WjHdaENWRtLrAtZ86Ey3gFRPVfspVUaGaV4cJAxTtXf42oZjZUa96UJtlyMtKHT2xDRQZvATfRGrk.m$$6wBLMxIedwf99EK6H4AuINp7g10aM7BxeLfsUHeLKCpCWLhQNrLFDIJfEfmjtXr2NFzUVxfrNSi64mKrCfuvoLFpxPMuFvcfh = true;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}

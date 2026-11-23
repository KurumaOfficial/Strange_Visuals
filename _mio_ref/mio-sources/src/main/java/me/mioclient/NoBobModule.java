package me.mioclient;

import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.crash.CrashException;

public class NoBobModule extends Module {
   public MioType0042 m$$jLMALrjZcp69m0NVhRT0pN1K9cdSGYUUNqzef1n0mkco65wYeoVkKEWQ3tWVstix2FP0idn7vWrr3UfFrdu5qD94D1FcrFJTp;

   public NoBobModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.RENDER);
      NoBobModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      NoBobModule var2 = this;
      if (!var2.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         MioType0042 var3 = this.m$$jLMALrjZcp69m0NVhRT0pN1K9cdSGYUUNqzef1n0mkco65wYeoVkKEWQ3tWVstix2FP0idn7vWrr3UfFrdu5qD94D1FcrFJTp;
         Float var4 = (Float)var3.getValue();
         if (var4 <= 0.0F) {
            ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            ((AbstractClientPlayerEntity)var5).getState().distanceMoved = 0.0F;
         }
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "NoBob";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Modifies the bobbing animation.";
   }
}

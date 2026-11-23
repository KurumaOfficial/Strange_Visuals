package me.mioclient;

import java.awt.Color;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.Box;

public final class MioType1056 implements MioContract1416 {
   private final FakeLagModule m$$5cO0xwZjHRcNpsvnkUbwZIWtZcpmhyWQx7dpkLp0jG0msj2gl8J6qTU0z9IkS4b1TEnwNbJLFSu1GSneXloTuq92rkmjlkC46;
   private final MioType1557 progress;

   public MioType1056(FakeLagModule var1) {
      int var2 = 1073741824;
      this.progress = new MioType1557(2.0F, true);
      this.m$$5cO0xwZjHRcNpsvnkUbwZIWtZcpmhyWQx7dpkLp0jG0msj2gl8J6qTU0z9IkS4b1TEnwNbJLFSu1GSneXloTuq92rkmjlkC46 = var1;
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1208.MioType1212 var1) {
      MioType0042 var4 = this.m$$5cO0xwZjHRcNpsvnkUbwZIWtZcpmhyWQx7dpkLp0jG0msj2gl8J6qTU0z9IkS4b1TEnwNbJLFSu1GSneXloTuq92rkmjlkC46.m$$6coC2Bv3c6fyXWo3uX2Vn54bIlIaezawm0zEFpxqnML4QVcDT6X99ZsxUv4m3yqTCFt6srOw8bUlxE2gXEWvwYqJrVAq4B3js;
      Boolean var5 = (Boolean)var4.getValue();
      if (var5) {
         MioType1056 var6 = this;
         if (!var6.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
            int var8 = -560597133;
            FakeLagModule var7 = this.m$$5cO0xwZjHRcNpsvnkUbwZIWtZcpmhyWQx7dpkLp0jG0msj2gl8J6qTU0z9IkS4b1TEnwNbJLFSu1GSneXloTuq92rkmjlkC46;
            if (var7.m$$yAJitryRU6qfE9uMpw4vMF4KiEulGLRqij6MyYdzPRSv56YBsd5QFIn8ldQArgMQ8wpMfhgP53ComG9lWGhhzHpxsCIrE91Ut(var8) != null) {
               MioType1557 var10000 = this.progress;
               FakeLagModule var9 = this.m$$5cO0xwZjHRcNpsvnkUbwZIWtZcpmhyWQx7dpkLp0jG0msj2gl8J6qTU0z9IkS4b1TEnwNbJLFSu1GSneXloTuq92rkmjlkC46;
               boolean var10001 = !var9.isToggled();
               int var12 = 612736200;
               boolean var11 = var10001;
               MioType1557 var10 = var10000;
               var10.m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(var11, var12);
               MioType1557 var13 = this.progress;
               var13.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2();
               MioType0042 var14 = this.m$$5cO0xwZjHRcNpsvnkUbwZIWtZcpmhyWQx7dpkLp0jG0msj2gl8J6qTU0z9IkS4b1TEnwNbJLFSu1GSneXloTuq92rkmjlkC46.m$$fEUOreYSxnWi57NPP6EwLVoPm1idfVySbmxcLsvUQEsJrX06XJJrc5N9RlOJ5fNBvTreYOMpBtUDTQLfSKHsk2kx36JiMWe9n;
               Color var41 = (Color)var14.getValue();
               MioType0042 var15 = this.m$$5cO0xwZjHRcNpsvnkUbwZIWtZcpmhyWQx7dpkLp0jG0msj2gl8J6qTU0z9IkS4b1TEnwNbJLFSu1GSneXloTuq92rkmjlkC46.m$$fEUOreYSxnWi57NPP6EwLVoPm1idfVySbmxcLsvUQEsJrX06XJJrc5N9RlOJ5fNBvTreYOMpBtUDTQLfSKHsk2kx36JiMWe9n;
               Color var16 = (Color)var15.getValue();
               int var18 = var16.getAlpha();
               MioType1056 var17 = this;
               Color var2 = MioType1030.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
                  var41, var17.m$$Adtz1J125PDDlvAVLHhEOhj87ReClOarM6v31DYFrq2CHdICDSXqn0YoXVJYAKzEvs5AFH8rKovUKLNdjDsLZYb1suAWFq8eI(var18)
               );
               MioType0042 var19 = this.m$$5cO0xwZjHRcNpsvnkUbwZIWtZcpmhyWQx7dpkLp0jG0msj2gl8J6qTU0z9IkS4b1TEnwNbJLFSu1GSneXloTuq92rkmjlkC46.m$$La6QbMDdLdcR1xrlrKz6fmtnzOPMjpsZsX4Ou6xVfss3KHvYljWHBoVsFn5VIcLJddbk38eLBQKbfRoDBSY3La79wfVaLt20C;
               Color var42 = (Color)var19.getValue();
               MioType0042 var20 = this.m$$5cO0xwZjHRcNpsvnkUbwZIWtZcpmhyWQx7dpkLp0jG0msj2gl8J6qTU0z9IkS4b1TEnwNbJLFSu1GSneXloTuq92rkmjlkC46.m$$La6QbMDdLdcR1xrlrKz6fmtnzOPMjpsZsX4Ou6xVfss3KHvYljWHBoVsFn5VIcLJddbk38eLBQKbfRoDBSY3La79wfVaLt20C;
               Color var21 = (Color)var20.getValue();
               int var23 = var21.getAlpha();
               MioType1056 var22 = this;
               Color var3 = MioType1030.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
                  var42, var22.m$$Adtz1J125PDDlvAVLHhEOhj87ReClOarM6v31DYFrq2CHdICDSXqn0YoXVJYAKzEvs5AFH8rKovUKLNdjDsLZYb1suAWFq8eI(var23)
               );
               MioType0042 var24 = this.m$$5cO0xwZjHRcNpsvnkUbwZIWtZcpmhyWQx7dpkLp0jG0msj2gl8J6qTU0z9IkS4b1TEnwNbJLFSu1GSneXloTuq92rkmjlkC46.m$$9zwkhiYkF7Qa9aANlJQOMJejDiHT7OlucgaX0qySpFBJP20JAUzxMk5JrWoEySaAh6XlhVniqjXzhSwCZttHAXZkPyNX1zp2f;
               Boolean var25 = (Boolean)var24.getValue();
               if (var25) {
                  MioType0318.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3, var2);
                  MioType0042 var26 = this.m$$5cO0xwZjHRcNpsvnkUbwZIWtZcpmhyWQx7dpkLp0jG0msj2gl8J6qTU0z9IkS4b1TEnwNbJLFSu1GSneXloTuq92rkmjlkC46.m$$ri1OyehWz158821SBIcB0fqrgfkMvJuAMayIk73WXEw2GJocZTf9haRZXD4C2IVA7M8SzXrCN0Tzeh7KfqxPwMbztZ6H5Qe0x;
                  Float var27 = (Float)var26.getValue();
                  MioType0318.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var27.floatValue());
                  MioType1208.MioType1212 var28 = var1;
                  MatrixStack var45 = var28.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
                  int var30 = -560597133;
                  FakeLagModule var29 = this.m$$5cO0xwZjHRcNpsvnkUbwZIWtZcpmhyWQx7dpkLp0jG0msj2gl8J6qTU0z9IkS4b1TEnwNbJLFSu1GSneXloTuq92rkmjlkC46;
                  MioType0318.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                     var45, var29.m$$yAJitryRU6qfE9uMpw4vMF4KiEulGLRqij6MyYdzPRSv56YBsd5QFIn8ldQArgMQ8wpMfhgP53ComG9lWGhhzHpxsCIrE91Ut(var30)
                  );
                  return;
               }

               MioType1208.MioType1212 var31 = var1;
               MatrixStack var43 = var31.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
               int var33 = -560597133;
               FakeLagModule var32 = this.m$$5cO0xwZjHRcNpsvnkUbwZIWtZcpmhyWQx7dpkLp0jG0msj2gl8J6qTU0z9IkS4b1TEnwNbJLFSu1GSneXloTuq92rkmjlkC46;
               MioType1699 var34 = var32.m$$yAJitryRU6qfE9uMpw4vMF4KiEulGLRqij6MyYdzPRSv56YBsd5QFIn8ldQArgMQ8wpMfhgP53ComG9lWGhhzHpxsCIrE91Ut(var33);
               MioType1103.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                  var43, ((Entity)var34).getBoundingBox(), var2
               );
               MioType1208.MioType1212 var35 = var1;
               MatrixStack var44 = var35.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
               int var37 = -560597133;
               FakeLagModule var36 = this.m$$5cO0xwZjHRcNpsvnkUbwZIWtZcpmhyWQx7dpkLp0jG0msj2gl8J6qTU0z9IkS4b1TEnwNbJLFSu1GSneXloTuq92rkmjlkC46;
               MioType1699 var38 = var36.m$$yAJitryRU6qfE9uMpw4vMF4KiEulGLRqij6MyYdzPRSv56YBsd5QFIn8ldQArgMQ8wpMfhgP53ComG9lWGhhzHpxsCIrE91Ut(var37);
               Box var46 = ((Entity)var38).getBoundingBox();
               MioType0042 var39 = this.m$$5cO0xwZjHRcNpsvnkUbwZIWtZcpmhyWQx7dpkLp0jG0msj2gl8J6qTU0z9IkS4b1TEnwNbJLFSu1GSneXloTuq92rkmjlkC46.m$$ri1OyehWz158821SBIcB0fqrgfkMvJuAMayIk73WXEw2GJocZTf9haRZXD4C2IVA7M8SzXrCN0Tzeh7KfqxPwMbztZ6H5Qe0x;
               Float var40 = (Float)var39.getValue();
               MioType1103.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var44, var46, var3, var40);
               return;
            }
         }
      }
   }

   private int m$$Adtz1J125PDDlvAVLHhEOhj87ReClOarM6v31DYFrq2CHdICDSXqn0YoXVJYAKzEvs5AFH8rKovUKLNdjDsLZYb1suAWFq8eI(int var1) {
      float var10001 = var1;
      MioType1557 var2 = this.progress;
      int var10000 = var1 - (int)(var10001 * var2.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD());
      byte var4 = 0;
      int var3 = var10000;
      return Math.max(var3, var4);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}

package me.mioclient;

import java.awt.Color;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import me.mioclient.mixin.MioContract1802;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.MobSpawnerBlockEntity;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;

public final class MioType1559 extends MioType0351 {
   private final List m$$VwsfN038gcjARKvz04ENHM2QLqdCQp9cuSCueRdV2b66wgT9ESsFbnYlv41DsWIwFbHOQ0w19TzOKiphaIdTsM4WCuUzjBIhR = new MioType0554(100);

   public MioType1559(NewChunksModule var1) {
      super(var1);
   }

   @Override
   public void m$$zhbSYawxR1cVffGGEYoRQxb9zNs7JfdWkwO5skQ5liXcmWNTCBt20HZjNF00FMKNvygrMnSf1uc1ajiMLrFDMBqu5UQF3J9l1() {
      int var6 = -1464033906;
      MioType0406 var5 = MioClient.m$$FJxmcmkBHpodLdRLCa4VqVbos8mkceZMCATI7nANyaBhe0eiwx8qWP69CybjbkUqevo1gzz1x5Ex01RQ4npWc4ONc1iRWER7b;
      List var7 = var5.m$$4ABRMzXKitflrqG0VngWmqpA4tDvIUy7It76vOabngpShTSTU67u0xFDfMCHtq5DMX6Pwi1KJoc98fYPfDJGq4uuboAyJwkFE(var6);
      Iterator var1 = var7.iterator();

      while (true) {
         Iterator var8 = var1;
         if (!var8.hasNext()) {
            List var30 = this.m$$VwsfN038gcjARKvz04ENHM2QLqdCQp9cuSCueRdV2b66wgT9ESsFbnYlv41DsWIwFbHOQ0w19TzOKiphaIdTsM4WCuUzjBIhR;
            Predicate<BlockPos> lambdaLocal27 = this::m$$5JtxpqSmGVeRLjtXAbMMLWBr0493VIFnbMnXD4Hklu5gaj9n4iCFUb6IvaqADYNbXwyyCNM8erpnLR1Ag6Xb06Fy5sHgnn55l;
            List var26 = var30;
            var26.removeIf(lambdaLocal27);
            return;
         }

         Iterator var9 = var1;
         BlockEntity var2 = (BlockEntity)var9.next();
         if (var2 instanceof MobSpawnerBlockEntity var3) {
            MobSpawnerBlockEntity var10 = var3;
            if (((MioContract1802)var10.getLogic()).getSpawnDelay() != 20) {
               int var11 = 839718121;
               if (MioType1312.m$$wLrtdS8zdYrmSPi2HLli3xT0PW3dfPQHKJlvIxBZZvmjTJCtahB6Hs1OEe2QruubxS2jWuIa1HNkcdAg28nyW0JQZCdBELSZI(var11)
                  != MioEnum1200.THE_NETHER) {
                  List var10000 = this.m$$VwsfN038gcjARKvz04ENHM2QLqdCQp9cuSCueRdV2b66wgT9ESsFbnYlv41DsWIwFbHOQ0w19TzOKiphaIdTsM4WCuUzjBIhR;
                  MobSpawnerBlockEntity var12 = var3;
                  BlockPos var14 = ((BlockEntity)var12).getPos();
                  List var13 = var10000;
                  if (!var13.contains(var14)) {
                     MioType0042 var15 = this.m$$SoXTGR12nqSYCMI6tdU6Wfed0ukFg859btyo3X9ow3HhkJx2g5hrCZTKeTIKhTLqBoRUlSxZKoTCJjM1BYLGwIjvhomHLU8cu.m$$PyENa1XfEz0j1bE7lbA3GReopVJeLvk54k91CRSfNwQtp991YzjGEUsWAiaC5UszIgpXjE3PX0BMvvjHRQVKxBzn5MKFqnV6w;
                     Boolean var16 = (Boolean)var15.getValue();
                     if (var16) {
                        MioType0042 var17 = this.m$$SoXTGR12nqSYCMI6tdU6Wfed0ukFg859btyo3X9ow3HhkJx2g5hrCZTKeTIKhTLqBoRUlSxZKoTCJjM1BYLGwIjvhomHLU8cu.m$$2UzierJPkkCEKbLxK4cKxrORA1wkea05gtE9Xn5CwDWqksjsrA9IEviyc3LdIEhzl4G8MUiyf87ualmzF4TvI1CvZcDHhK2oj;
                        MioType0478 var4 = (MioType0478)var17.getValue();
                        MioType0285 var28 = MioClient.m$$iaM3N1cJOXkxukTaiiTH3NvPeyP29HQKMZST7YPAOOS5UmrJFXta0VQb0KmHNParTUIwtgfHaTpp6l2xGVO7oSxxTCvrqiqsa;
                        MioType0042 var18 = this.m$$SoXTGR12nqSYCMI6tdU6Wfed0ukFg859btyo3X9ow3HhkJx2g5hrCZTKeTIKhTLqBoRUlSxZKoTCJjM1BYLGwIjvhomHLU8cu.m$$sWDif0Rk3TmFArqsCQzChTqpMUbmhVqZGTaMlPJ3LVneIHR8NHO7XCkdL2BRkAlybtP60nrvNr8qAAtNuN6RLKhToOBvQbJ9j;
                        Float var19 = (Float)var18.getValue();
                        float var22 = var19;
                        MioType0478 var21 = var4;
                        MioType0285 var20 = var28;
                        var20.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var21, var22);
                     }
                  }

                  var10000 = this.m$$VwsfN038gcjARKvz04ENHM2QLqdCQp9cuSCueRdV2b66wgT9ESsFbnYlv41DsWIwFbHOQ0w19TzOKiphaIdTsM4WCuUzjBIhR;
                  MobSpawnerBlockEntity var23 = var3;
                  BlockPos var25 = ((BlockEntity)var23).getPos();
                  List var24 = var10000;
                  var24.add(var25);
               }
            }
         }
      }
   }

   @Override
   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1208 var1) {
      List var4 = this.m$$VwsfN038gcjARKvz04ENHM2QLqdCQp9cuSCueRdV2b66wgT9ESsFbnYlv41DsWIwFbHOQ0w19TzOKiphaIdTsM4WCuUzjBIhR;
      Iterator var2 = var4.iterator();

      while (true) {
         Iterator var5 = var2;
         if (!var5.hasNext()) {
            return;
         }

         Iterator var6 = var2;
         BlockPos var3 = (BlockPos)var6.next();
         MioType0042 var7 = this.m$$SoXTGR12nqSYCMI6tdU6Wfed0ukFg859btyo3X9ow3HhkJx2g5hrCZTKeTIKhTLqBoRUlSxZKoTCJjM1BYLGwIjvhomHLU8cu.m$$od8xA0og7ynDdH4sxzAUZVE7Q1TQwa0PRNHXVL2M9PnBmBO6cBo1zlqm8zcAkQsde6DjAWtSTAWFn6KXN4FiUes0fYrkZE5gU;
         Boolean var8 = (Boolean)var7.getValue();
         if (var8) {
            BlockPos var9 = var3;
            Vec3d var10000 = Vec3d.ofCenter((Vec3i)var9);
            MioType0042 var10 = this.m$$SoXTGR12nqSYCMI6tdU6Wfed0ukFg859btyo3X9ow3HhkJx2g5hrCZTKeTIKhTLqBoRUlSxZKoTCJjM1BYLGwIjvhomHLU8cu.m$$jpplORAMu5pBj2bqXEv1wQiEnd8YwQeQfyzOIYSQtalr9ZQDsla86ECR4HYgZEn9jpM4FhFF8YeiX4h1i2OZCwWmRGfsYwCBi;
            MioType0192.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10000, (Color)var10.getValue());
         }

         Box var19 = new Box(var3);
         int var12 = -303994655;
         Box var11 = var19;
         if (MioType0626.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var11, var12)) {
            MioType1208 var13 = var1;
            MatrixStack var20 = var13.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
            MioType0042 var14 = this.m$$SoXTGR12nqSYCMI6tdU6Wfed0ukFg859btyo3X9ow3HhkJx2g5hrCZTKeTIKhTLqBoRUlSxZKoTCJjM1BYLGwIjvhomHLU8cu.m$$lAfeEhcVSNUXARyMQi16QmHFHCOmGUhFzxYcTg8YLan9Or2poPBaExT1cvflSMBIqc2BFUwWJqdKtq8DWZcLgzl5XPIYwCsip;
            MioType1103.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var20, var3, (Color)var14.getValue()
            );
            MioType1208 var15 = var1;
            MatrixStack var21 = var15.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
            MioType0042 var16 = this.m$$SoXTGR12nqSYCMI6tdU6Wfed0ukFg859btyo3X9ow3HhkJx2g5hrCZTKeTIKhTLqBoRUlSxZKoTCJjM1BYLGwIjvhomHLU8cu.m$$jpplORAMu5pBj2bqXEv1wQiEnd8YwQeQfyzOIYSQtalr9ZQDsla86ECR4HYgZEn9jpM4FhFF8YeiX4h1i2OZCwWmRGfsYwCBi;
            Color var10002 = (Color)var16.getValue();
            MioType0042 var17 = this.m$$SoXTGR12nqSYCMI6tdU6Wfed0ukFg859btyo3X9ow3HhkJx2g5hrCZTKeTIKhTLqBoRUlSxZKoTCJjM1BYLGwIjvhomHLU8cu.m$$k3RBz1SiHyUmBRYJf6vLy7mvndSi5e6IV3wBjQ4oUIMSKzeovIr9Z3W6dQKyvGdnkoRFV1oQg1eLD5P9yypLTddFRijQbrXr9;
            Float var18 = (Float)var17.getValue();
            MioType1103.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var21, var3, var10002, var18);
         }
      }
   }

   @Override
   public void m$$n7eJQzT9Tjiv97G8HEqp7XcBFgWcHLhkVRcp5Dvj2LXon24cDvUO1qXi9ynfbfUXb2REr2VGi321Phg88SYx9FgMK2qR5DTdI() {
      List var1 = this.m$$VwsfN038gcjARKvz04ENHM2QLqdCQp9cuSCueRdV2b66wgT9ESsFbnYlv41DsWIwFbHOQ0w19TzOKiphaIdTsM4WCuUzjBIhR;
      var1.clear();
   }

   @Override
   public boolean m$$HyVGf3nMYUvwiuXeuPamad4XDka6e4IOyhm0ptAeNs4nsVbuTRu8JQqfDAIS0IxdzgFaxO9JGL80KqY2poYLQ1zMkex3fUCVB() {
      MioType0042 var1 = this.m$$SoXTGR12nqSYCMI6tdU6Wfed0ukFg859btyo3X9ow3HhkJx2g5hrCZTKeTIKhTLqBoRUlSxZKoTCJjM1BYLGwIjvhomHLU8cu.m$$Siall2JBe35Zui9LykbqOSbZXmkCPDuCN6KQKcwjUuQpWpCEGLvqtdsk6Mwy4la4qCwCdXSuxH5ZvdIDDXEQ4HzUecVwhiqXk;
      Boolean var2 = (Boolean)var1.getValue();
      return var2;
   }

   public List m$$KhvDuLDvhV7dAzyARMx5jMwA1CPy3bVEY65UgXh54ymb8eqfLaDCZCpR2WAiuccxAYsejG6a5RZnDAWnXkPg45ugITrzjh9GC(int var1) {
      return this.m$$VwsfN038gcjARKvz04ENHM2QLqdCQp9cuSCueRdV2b66wgT9ESsFbnYlv41DsWIwFbHOQ0w19TzOKiphaIdTsM4WCuUzjBIhR;
   }

   private boolean m$$5JtxpqSmGVeRLjtXAbMMLWBr0493VIFnbMnXD4Hklu5gaj9n4iCFUb6IvaqADYNbXwyyCNM8erpnLR1Ag6Xb06Fy5sHgnn55l(BlockPos var1) {
      BlockPos var3 = var1;
      if (MioType1312.m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(var3)) {
         return true;
      }

      int var5 = 39566593;
      MioType0406 var4 = MioClient.m$$FJxmcmkBHpodLdRLCa4VqVbos8mkceZMCATI7nANyaBhe0eiwx8qWP69CybjbkUqevo1gzz1x5Ex01RQ4npWc4ONc1iRWER7b;
      int var10000 = var4.m$$nKxL05zRaGhOGWKhqn8gqWeDqacvYSUM5ZY5tNGpVhfR5uEebfEetgrd1VKqN0rJrht1AwP3azmfCeRZHWoOloV6YPcu7FHeu(var5) * 16;
      MioType0042 var6 = this.m$$SoXTGR12nqSYCMI6tdU6Wfed0ukFg859btyo3X9ow3HhkJx2g5hrCZTKeTIKhTLqBoRUlSxZKoTCJjM1BYLGwIjvhomHLU8cu.m$$0cAdG2dC0VyWyFa4DIwOkUnyL71KqIE8ozGLCKxcFssQWmG6VWiawolGlIGI2iZ30jTAWX8YVauS0G6pK92oMfRNrT9lc1Gn8;
      Integer var7 = (Integer)var6.getValue();
      int var2 = var10000 * var7;
      GameRenderer var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
      Camera var9 = var8.getCamera();
      BlockPos var14 = var9.getBlockPos();
      double var12 = var2;
      BlockPos var11 = var1;
      BlockPos var10 = var14;
      return !((Vec3i)var10).isWithinDistance((Vec3i)var11, var12);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}

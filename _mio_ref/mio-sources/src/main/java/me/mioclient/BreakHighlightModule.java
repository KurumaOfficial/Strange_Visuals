package me.mioclient;

import com.mojang.authlib.GameProfile;
import java.awt.Color;
import java.util.Iterator;
import java.util.List;
import net.minecraft.block.BlockState;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

public class BreakHighlightModule extends Module {
   private MioType0042 m$$JkSVQhgf1uLcSxttq7sEcz8H4BWdm2HxHDpOrM5lI4K85SPCb0FiGfGTOwtUvjoubPKWsmVJwM4Ul7frrWadHm6okqty52Nrb;
   private MioType0042 m$$eigASbKAnQRy5TRbfpRccW5diZb9HWxVBBeY0soCuY45mm7XJPfNd5fVKX67KgcZaIMU8TMGZ3wTLK5pNh3PxaS5S6bS3sJAP;
   private MioType0042 m$$0tftaeUTHGh7P8jDedVRyx89dTyc0pRdGgEt6x5xBhQMweVsjKujcEfjm9zbeuZ7lLRThAAAOpRFwKXl9lY5JN27nOgzcPXKB;
   private MioType0042 m$$sTxuyckqWKszwsI38QJoK2qxKJXyk4db1lSoCZDtSPCgThvSHs0eBAnNBGHoid4UWZ1ZpEmspxrD8SDLfBjPHFCE4gLQ5mXjt;
   private MioType0042 m$$8mEplNaDFAUnk9GgQDxZKua9ckCGi4vaV6WIXAYyUclw5y8NdXHF0Mrnu3XnMxVnOlDrPQ2XRB9EbM7lbjjFMXVOkkH8xD40o;

   public BreakHighlightModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.RENDER);
      BreakHighlightModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1208.MioType1212 var1) {
      int var13 = -1596630020;
      MioType1277 var12 = MioClient.m$$RnC9ZVOaz4XbgjLgTbfd4orKswfxFX4mRkAzI6XyvOz01x9lZgdTp3TCEkZBCcHk7PIy1vxmqwDqN1vR4Q9NFCi44VUdqw3hP;
      List var14 = var12.m$$MRSGAPe6FgxC9aofWcnZAArsTwxgj53WTmapXVe9430tD7IHi2eqyg9PO9R1zGYrDzlD7BuDajYBc4Hj0O2tCsUcqUKll29zT(var13);
      Iterator var2 = var14.iterator();

      while (true) {
         Iterator var15 = var2;
         if (!var15.hasNext()) {
            return;
         }

         Iterator var16 = var2;
         MioType1100 var3 = (MioType1100)var16.next();
         int var18 = 1777232618;
         MioType1100 var17 = var3;
         BlockPos var10000 = var17.m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ(var18);
         int var20 = 98389914;
         BlockPos var19 = var10000;
         double var90 = MioType1663.m$$DkoFkB6f560pYkrjzuWA1rnczGfxb5tKOccl1Uu1u7ercrjXvhf87cJz5RTCVun0Q11h4H2xvckzA5UpurwA5aKH2W79Jk4JD(var19, var20);
         MioType0042 var21 = this.m$$JkSVQhgf1uLcSxttq7sEcz8H4BWdm2HxHDpOrM5lI4K85SPCb0FiGfGTOwtUvjoubPKWsmVJwM4Ul7frrWadHm6okqty52Nrb;
         Double var22 = (Double)var21.getValue();
         if (!(var90 > var22)) {
            int var24 = 1777232618;
            MioType1100 var23 = var3;
            Box var91 = new Box(var23.m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ(var24));
            int var26 = -303994655;
            Box var25 = var91;
            if (MioType0626.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var25, var26)) {
               int var28 = 1777232618;
               MioType1100 var27 = var3;
               BlockPos var29 = var27.m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ(var28);
               if (MioType1312.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var29)) {
                  MioType0042 var30 = this.m$$sTxuyckqWKszwsI38QJoK2qxKJXyk4db1lSoCZDtSPCgThvSHs0eBAnNBGHoid4UWZ1ZpEmspxrD8SDLfBjPHFCE4gLQ5mXjt;
                  Color var4 = (Color)var30.getValue();
                  MioType0042 var31 = this.m$$8mEplNaDFAUnk9GgQDxZKua9ckCGi4vaV6WIXAYyUclw5y8NdXHF0Mrnu3XnMxVnOlDrPQ2XRB9EbM7lbjjFMXVOkkH8xD40o;
                  Color var5 = (Color)var31.getValue();
                  ClientWorld var92 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
                  int var33 = 1777232618;
                  MioType1100 var32 = var3;
                  BlockPos var35 = var32.m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ(var33);
                  ClientWorld var34 = var92;
                  BlockState var93 = ((World)var34).getBlockState(var35);
                  ClientWorld var10001 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
                  int var37 = 1777232618;
                  MioType1100 var36 = var3;
                  BlockPos var40 = var36.m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ(var37);
                  ClientWorld var39 = var10001;
                  BlockState var38 = var93;
                  VoxelShape var6 = ((AbstractBlockState)var38).getOutlineShape((BlockView)var39, var40);
                  MioType1208.MioType1212 var41 = var1;
                  float var97 = var41.m$$uQl6C9cOXoq4faCklD5MBDxRwe2uJjm3uuRR9s0t0dUIjWmf95OhIuqDaLW6rfbTPHF7GHjXEQG9Wd8kPvh7Aic0ZqK7bce6o();
                  int var44 = -1662788498;
                  float var43 = var97;
                  MioType1100 var42 = var3;
                  float var7 = var42.m$$lGuulQ6vEza3s83gVqtV7SGSP3ZUVakhu5bJzZV1MYjZUegL6HA8dsQ1X5IA6hLsYMF32lRku8AEHhwmDKzo15BLUdynLAONx(var43, var44);
                  int var46 = 1771821622;
                  MioType1100 var45 = var3;
                  Entity var8 = var45.m$$Z4zBeTtFFvIV9Rn0nFcWlyONqgmYiX2NTelEjlENQCL617BASzMzUQC5ClD9YToXaW38hMKpIiCRfozDvfOx3dAhuPFEni9tl(var46);
                  VoxelShape var47 = var6;
                  Box var98;
                  if (var47.isEmpty()) {
                     long var48 = 4607182418800017408L;
                     long var50 = 4607182418800017408L;
                     long var52 = 4607182418800017408L;
                     var98 = new Box(0.0, 0.0, 0.0, 1.0, 1.0, 1.0);
                  } else {
                     VoxelShape var54 = var6;
                     var98 = var54.getBoundingBox();
                  }

                  float var57 = var7;
                  Box var56 = var98;
                  BreakHighlightModule var55 = this;
                  Box var9 = var55.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var56, var57);
                  int var59 = 1777232618;
                  MioType1100 var58 = var3;
                  BlockPos var61 = var58.m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ(var59);
                  Box var60 = var9;
                  var9 = var60.offset(var61);
                  if (var8 instanceof PlayerEntity var10) {
                     MioType0973 var94 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
                     PlayerEntity var62 = var10;
                     GameProfile var63 = var62.getGameProfile();
                     String var99 = var63.name();
                     Object var66 = null;
                     String var65 = var99;
                     MioType0973 var64 = var94;
                     Color var11 = var64.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                        var65, (Color)var66
                     );
                     MioType0042 var67 = this.m$$eigASbKAnQRy5TRbfpRccW5diZb9HWxVBBeY0soCuY45mm7XJPfNd5fVKX67KgcZaIMU8TMGZ3wTLK5pNh3PxaS5S6bS3sJAP;
                     Boolean var68 = (Boolean)var67.getValue();
                     if (!var68) {
                        PlayerEntity var70 = var10;
                        MioType0973 var69 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
                        if (var69.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var70)) {
                           continue;
                        }
                     }

                     MioType0042 var71 = this.m$$0tftaeUTHGh7P8jDedVRyx89dTyc0pRdGgEt6x5xBhQMweVsjKujcEfjm9zbeuZ7lLRThAAAOpRFwKXl9lY5JN27nOgzcPXKB;
                     Boolean var72 = (Boolean)var71.getValue();
                     if (!var72) {
                        int var75 = -662346780;
                        PlayerEntity var74 = var10;
                        MioType0973 var73 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
                        if (var73.m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(var74, var75)) {
                           continue;
                        }
                     }

                     if (var11 != null) {
                        MioType0042 var76 = this.m$$sTxuyckqWKszwsI38QJoK2qxKJXyk4db1lSoCZDtSPCgThvSHs0eBAnNBGHoid4UWZ1ZpEmspxrD8SDLfBjPHFCE4gLQ5mXjt;
                        Color var77 = (Color)var76.getValue();
                        var4 = MioType1030.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
                           var11, var77.getAlpha()
                        );
                        MioType0042 var78 = this.m$$8mEplNaDFAUnk9GgQDxZKua9ckCGi4vaV6WIXAYyUclw5y8NdXHF0Mrnu3XnMxVnOlDrPQ2XRB9EbM7lbjjFMXVOkkH8xD40o;
                        Color var79 = (Color)var78.getValue();
                        var5 = MioType1030.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
                           var11, var79.getAlpha()
                        );
                     }
                  }

                  MioType1208.MioType1212 var80 = var1;
                  MatrixStack var95 = var80.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
                  float var83 = var7;
                  Box var82 = var9;
                  BreakHighlightModule var81 = this;
                  MioType1103.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                     var95, var81.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var82, var83), var4
                  );
                  MioType1208.MioType1212 var84 = var1;
                  MatrixStack var96 = var84.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
                  float var87 = var7;
                  Box var86 = var9;
                  BreakHighlightModule var85 = this;
                  Box var100 = var85.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var86, var87);
                  int var88 = 1065353216;
                  MioType1103.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var96, var100, var5, 1.0F);
               }
            }
         }
      }
   }

   private Box m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Box var1, float var2) {
      int var11 = 1065353216;
      float var14 = 1.0F;
      float var13 = 0.0F;
      float var12 = var2;
      float var3 = MathHelper.clamp(var12, var13, var14);
      Box var15 = var1;
      double var16 = var15.getLengthX();
      double var4 = Math.abs(var16);
      Box var18 = var1;
      double var19 = var18.getLengthY();
      double var6 = Math.abs(var19);
      Box var21 = var1;
      double var22 = var21.getLengthZ();
      double var8 = Math.abs(var22);
      Box var24 = var1;
      Vec3d var10 = var24.getCenter();
      double var10003 = var3 * var4;
      long var25 = 4611686018427387904L;
      var10003 /= 2.0;
      double var10004 = var3 * var6;
      long var27 = 4611686018427387904L;
      var10004 /= 2.0;
      double var10005 = var3 * var8;
      long var29 = 4611686018427387904L;
      double var36 = var10005 / 2.0;
      double var34 = var10004;
      double var32 = var10003;
      Vec3d var31 = var10;
      Vec3d var10002 = var31.subtract(var32, var34, var36);
      var10004 = var3 * var4;
      long var38 = 4611686018427387904L;
      var10004 /= 2.0;
      var10005 = var3 * var6;
      long var40 = 4611686018427387904L;
      var10005 /= 2.0;
      double var10006 = var3 * var8;
      long var42 = 4611686018427387904L;
      double var49 = var10006 / 2.0;
      double var47 = var10005;
      double var45 = var10004;
      Vec3d var44 = var10;
      return new Box(var10002, var44.add(var45, var47, var49));
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "BreakHighlight";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Highlights the blocks that are being broken.";
   }
}

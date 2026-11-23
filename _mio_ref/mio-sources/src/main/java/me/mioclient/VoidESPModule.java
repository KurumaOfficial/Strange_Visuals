package me.mioclient;

import java.awt.Color;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.network.packet.s2c.play.GameJoinS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerRespawnS2CPacket;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;

public class VoidESPModule extends Module {
   private MioType0042 m$$1xDgNEkkPk1fvVpRUIcWaxSRdeEmEFGqMH7aBAAg2Ktx3LTCCIKtC2DTdswfYL1kPgQHxLGSWiIWGhE99sssIsTIBenXbsoQ2;
   private MioType0042 m$$yz9jfoDNXchow3K64fGYFQVMgWgvr4CKXPFIsEqgve32Wb6NcNrOOhPW2EbgccwBXDOdhESFYCkHQ2UYEqYnAN2dS3sMfI2tB;
   private MioType0042 m$$HSfxA9O9XVu9Y5dE6wPYvYqq0EQxobEVkjG8TxdFALuAdwKN02Zit8OMxJj4rmoL2WzbFTBAaoaICRDtz2XDea4R6O3vGqv4i;
   private MioType0042 m$$WqMePkF7gcThO7EF3mDNspdU0hghL3rMlWeZpqGevx2IJ46bNkQI12suh6fizjZqKb9X84nw3daC5bUDaRqWg9A2H4cpnzpsw;
   private MioType0042 m$$byXQkKoWoDI7aPMYSTD6cVLq0vBTTRvdZOXzqIQ8Zyc4VkNyZ49RG7CyP7TBOQMy7d8IYhnTG6L5CoCHwoOhARBYpc0IMfbu3;
   private MioType0042 m$$9az0cHQWLN8uGppTs8bJt2xI4WkQjVA93bLcbdPX0CFk6LjnkZAGIcVwqFU4bVPNK7COSgSVixZxRGLrLEAN0xhfslehpikU1;
   private MioType0042 m$$2W1urfg4Eve6jgcyFQuegLkO7WJr6ARm6s1xDemcmP0dqCUM1ngbFPbl7LBbqGPZ34joejOcuq3BdWqiQNwla8U16q4tE9bLr;
   private MioType0042 m$$onijoIA8A9bzbWwKsbdF6VcB2hKUPN2tMG4KbrYTWHh9GShk1ZqKdwXP4zxufqovHydUoDM5LB2EOt8xkB9y5I798S45YWYYY;
   private final Set m$$O5H3GbM8BgHCDw0kLznyxAcyZyya4BR8CScQmU4cBIJIuhD2hcCmeuCEnUl5e2lJo1B5FGrMoqrktc0pD4m00kBZGMDywlDmt;
   private boolean m$$1hxRyuNoKGFMnbmg3rtXNEjnzPfkFgfLZhaeKpPxKsmddDSgQ7cYmccbr7LNLoYgLmoBaOQsffroKV79cYCImp0HB0bGFr7nC;

   public VoidESPModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.RENDER);
      VoidESPModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$O5H3GbM8BgHCDw0kLznyxAcyZyya4BR8CScQmU4cBIJIuhD2hcCmeuCEnUl5e2lJo1B5FGrMoqrktc0pD4m00kBZGMDywlDmt = new HashSet();
   }

   @Override
   public void onDisable() {
      Set var1 = this.m$$O5H3GbM8BgHCDw0kLznyxAcyZyya4BR8CScQmU4cBIJIuhD2hcCmeuCEnUl5e2lJo1B5FGrMoqrktc0pD4m00kBZGMDywlDmt;
      var1.clear();
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1552.MioType1554 var1) {
      MioType1552.MioType1554 var2 = var1;
      if (!(var2.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerRespawnS2CPacket)) {
         MioType1552.MioType1554 var3 = var1;
         if (!(var3.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof GameJoinS2CPacket)) {
            return;
         }
      }

      this.m$$1hxRyuNoKGFMnbmg3rtXNEjnzPfkFgfLZhaeKpPxKsmddDSgQ7cYmccbr7LNLoYgLmoBaOQsffroKV79cYCImp0HB0bGFr7nC = true;
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      if (this.m$$1hxRyuNoKGFMnbmg3rtXNEjnzPfkFgfLZhaeKpPxKsmddDSgQ7cYmccbr7LNLoYgLmoBaOQsffroKV79cYCImp0HB0bGFr7nC) {
         Set var2 = this.m$$O5H3GbM8BgHCDw0kLznyxAcyZyya4BR8CScQmU4cBIJIuhD2hcCmeuCEnUl5e2lJo1B5FGrMoqrktc0pD4m00kBZGMDywlDmt;
         var2.clear();
         this.m$$1hxRyuNoKGFMnbmg3rtXNEjnzPfkFgfLZhaeKpPxKsmddDSgQ7cYmccbr7LNLoYgLmoBaOQsffroKV79cYCImp0HB0bGFr7nC = false;
      }

      Set var10000 = this.m$$O5H3GbM8BgHCDw0kLznyxAcyZyya4BR8CScQmU4cBIJIuhD2hcCmeuCEnUl5e2lJo1B5FGrMoqrktc0pD4m00kBZGMDywlDmt;
      Predicate<BlockPos> lambdaLocal4 = this::m$$5JtxpqSmGVeRLjtXAbMMLWBr0493VIFnbMnXD4Hklu5gaj9n4iCFUb6IvaqADYNbXwyyCNM8erpnLR1Ag6Xb06Fy5sHgnn55l;
      Set var3 = var10000;
      var3.removeIf(lambdaLocal4);
      GameRenderer var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
      Camera var6 = var5.getCamera();
      Vec3d var16 = var6.getCameraPos();
      MioType0042 var7 = this.m$$HSfxA9O9XVu9Y5dE6wPYvYqq0EQxobEVkjG8TxdFALuAdwKN02Zit8OMxJj4rmoL2WzbFTBAaoaICRDtz2XDea4R6O3vGqv4i;
      Integer var8 = (Integer)var7.getValue();
      float var10 = var8.intValue();
      Vec3d var9 = var16;
      Stream var17 = MioType1312.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var9, var10);
      Predicate<BlockPos> lambdaLocal12 = this::m$$CmNr54TCRXvmRkTf0g2q1yNrR3tI4AkpqtkRYSpQiCZS7FSEpvG4OK84y1Y0CwZHP153WvvqbDNSnj5Y10Dk6X3kd8KP3dqcc;
      Stream var11 = var17;
      Stream var18 = var11.filter(lambdaLocal12);
      Set var13;
      Consumer<BlockPos> lambdaLocal15 = (var13 = this.m$$O5H3GbM8BgHCDw0kLznyxAcyZyya4BR8CScQmU4cBIJIuhD2hcCmeuCEnUl5e2lJo1B5FGrMoqrktc0pD4m00kBZGMDywlDmt)::add;
      Stream var14 = var18;
      var14.forEach(lambdaLocal15);
   }

   @Override
   public String getInfo() {
      Set var1 = this.m$$O5H3GbM8BgHCDw0kLznyxAcyZyya4BR8CScQmU4cBIJIuhD2hcCmeuCEnUl5e2lJo1B5FGrMoqrktc0pD4m00kBZGMDywlDmt;
      int var2 = var1.size();
      return String.valueOf(var2);
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1208.MioType1212 var1) {
      Set var11 = this.m$$O5H3GbM8BgHCDw0kLznyxAcyZyya4BR8CScQmU4cBIJIuhD2hcCmeuCEnUl5e2lJo1B5FGrMoqrktc0pD4m00kBZGMDywlDmt;
      Iterator var2 = var11.iterator();

      while (true) {
         Iterator var12 = var2;
         if (!var12.hasNext()) {
            return;
         }

         Iterator var13 = var2;
         BlockPos var3 = (BlockPos)var13.next();
         Box var10000 = new Box(var3);
         BlockPos var14 = var3;
         int var10001 = ((Vec3i)var14).getY();
         int var17 = -1064425059;
         BlockPos var16 = var3;
         VoidESPModule var15 = this;
         double var19 = var10001 + var15.m$$NaoznRS7xuAPytXTfBuYp2QGWk1labziLB1VPlEyYaVF5AI8z7YBFUy8MyY8aPt6uqEohb6E1bxGSCTZGAWZkxgn4xR3yHv3R(var16, var17);
         Box var18 = var10000;
         Box var4 = var18.withMaxY(var19);
         int var22 = -303994655;
         Box var21 = var4;
         if (MioType0626.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var21, var22)) {
            GameRenderer var23 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
            Camera var24 = var23.getCamera();
            Vec3d var5 = var24.getCameraPos();
            MioType0042 var25 = this.m$$2W1urfg4Eve6jgcyFQuegLkO7WJr6ARm6s1xDemcmP0dqCUM1ngbFPbl7LBbqGPZ34joejOcuq3BdWqiQNwla8U16q4tE9bLr;
            Color var6 = (Color)var25.getValue();
            MioType0042 var26 = this.m$$onijoIA8A9bzbWwKsbdF6VcB2hKUPN2tMG4KbrYTWHh9GShk1ZqKdwXP4zxufqovHydUoDM5LB2EOt8xkB9y5I798S45YWYYY;
            Color var7 = (Color)var26.getValue();
            BlockPos var27 = var3;
            Vec3d var29 = var27.toCenterPos();
            Vec3d var28 = var5;
            double var8 = var28.distanceTo(var29);
            MioType0042 var30 = this.m$$WqMePkF7gcThO7EF3mDNspdU0hghL3rMlWeZpqGevx2IJ46bNkQI12suh6fizjZqKb9X84nw3daC5bUDaRqWg9A2H4cpnzpsw;
            Boolean var31 = (Boolean)var30.getValue();
            if (var31) {
               MioType0042 var32 = this.m$$byXQkKoWoDI7aPMYSTD6cVLq0vBTTRvdZOXzqIQ8Zyc4VkNyZ49RG7CyP7TBOQMy7d8IYhnTG6L5CoCHwoOhARBYpc0IMfbu3;
               Float var33 = (Float)var32.getValue();
               if (var8 >= var33.floatValue()) {
                  int var34 = 1065353216;
                  MioType0042 var35 = this.m$$byXQkKoWoDI7aPMYSTD6cVLq0vBTTRvdZOXzqIQ8Zyc4VkNyZ49RG7CyP7TBOQMy7d8IYhnTG6L5CoCHwoOhARBYpc0IMfbu3;
                  Float var36 = (Float)var35.getValue();
                  double var56 = var8 - var36.floatValue();
                  MioType0042 var37 = this.m$$HSfxA9O9XVu9Y5dE6wPYvYqq0EQxobEVkjG8TxdFALuAdwKN02Zit8OMxJj4rmoL2WzbFTBAaoaICRDtz2XDea4R6O3vGqv4i;
                  Integer var38 = (Integer)var37.getValue();
                  float var10002 = var38.intValue();
                  MioType0042 var39 = this.m$$byXQkKoWoDI7aPMYSTD6cVLq0vBTTRvdZOXzqIQ8Zyc4VkNyZ49RG7CyP7TBOQMy7d8IYhnTG6L5CoCHwoOhARBYpc0IMfbu3;
                  Float var40 = (Float)var39.getValue();
                  double var57 = var56 / (var10002 - var40);
                  long var41 = 4607182418800017408L;
                  double var47 = 1.0;
                  double var45 = 0.0;
                  double var43 = var57;
                  float var10 = 1.0F - (float)MathHelper.clamp(var43, var45, var47);
                  Color var49 = var6;
                  var6 = MioType1030.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
                     var6, (int)(var10 * var49.getAlpha())
                  );
                  Color var50 = var7;
                  var7 = MioType1030.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
                     var7, (int)(var10 * var50.getAlpha())
                  );
               }
            }

            MioType1208.MioType1212 var51 = var1;
            MioType1103.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var51.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7(), var4, var6
            );
            MioType1208.MioType1212 var52 = var1;
            MatrixStack var55 = var52.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
            MioType0042 var53 = this.m$$1xDgNEkkPk1fvVpRUIcWaxSRdeEmEFGqMH7aBAAg2Ktx3LTCCIKtC2DTdswfYL1kPgQHxLGSWiIWGhE99sssIsTIBenXbsoQ2;
            Float var54 = (Float)var53.getValue();
            MioType1103.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var55, var4, var7, var54);
         }
      }
   }

   private boolean m$$CmNr54TCRXvmRkTf0g2q1yNrR3tI4AkpqtkRYSpQiCZS7FSEpvG4OK84y1Y0CwZHP153WvvqbDNSnj5Y10Dk6X3kd8KP3dqcc(BlockPos var1) {
      BlockPos var2 = var1;
      int var10000 = ((Vec3i)var2).getY();
      ClientWorld var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      if (var10000 == ((WorldView)var3).getBottomY()) {
         int var5 = 1526234814;
         BlockPos var4 = var1;
         if (MioType1312.m$$qiVrG1ODQa89y9Ve7q8zfW5AzB43decCD9lWi7Gj1RRzbNHIiwZXTdlhk61o7B2aYPIi7MkA7LDFVY7WW76bAnzjuQlrMZUad(var4, var5) != Blocks.BEDROCK) {
            return true;
         }
      }

      return false;
   }

   private boolean m$$5JtxpqSmGVeRLjtXAbMMLWBr0493VIFnbMnXD4Hklu5gaj9n4iCFUb6IvaqADYNbXwyyCNM8erpnLR1Ag6Xb06Fy5sHgnn55l(BlockPos var1) {
      GameRenderer var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
      Camera var3 = var2.getCamera();
      Vec3d var10001 = var3.getCameraPos();
      MioType0042 var4 = this.m$$HSfxA9O9XVu9Y5dE6wPYvYqq0EQxobEVkjG8TxdFALuAdwKN02Zit8OMxJj4rmoL2WzbFTBAaoaICRDtz2XDea4R6O3vGqv4i;
      Integer var5 = (Integer)var4.getValue();
      double var8 = var5.intValue();
      Vec3d var7 = var10001;
      BlockPos var6 = var1;
      if (!((Vec3i)var6).isWithinDistance((Position)var7, var8)) {
         return true;
      }

      int var11 = 1526234814;
      BlockPos var10 = var1;
      return MioType1312.m$$qiVrG1ODQa89y9Ve7q8zfW5AzB43decCD9lWi7Gj1RRzbNHIiwZXTdlhk61o7B2aYPIi7MkA7LDFVY7WW76bAnzjuQlrMZUad(var10, var11) == Blocks.BEDROCK;
   }

   private int m$$NaoznRS7xuAPytXTfBuYp2QGWk1labziLB1VPlEyYaVF5AI8z7YBFUy8MyY8aPt6uqEohb6E1bxGSCTZGAWZkxgn4xR3yHv3R(BlockPos var1, int var2) {
      MioType0042 var5 = this.m$$yz9jfoDNXchow3K64fGYFQVMgWgvr4CKXPFIsEqgve32Wb6NcNrOOhPW2EbgccwBXDOdhESFYCkHQ2UYEqYnAN2dS3sMfI2tB;
      Integer var6 = (Integer)var5.getValue();
      int var3 = var6;
      if (var3 <= 1) {
         return var3;
      }

      for (int var4 = 0; var4 <= var3; var4++) {
         ClientWorld var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         int var8 = var4;
         BlockPos var7 = var1;
         BlockPos var10 = var7.up(var8);
         ClientWorld var9 = var10000;
         BlockState var11 = ((World)var9).getBlockState(var10);
         if (!((AbstractBlockState)var11).isReplaceable()) {
            var3 -= var3 - var4;
         }
      }

      byte var13 = 1;
      int var12 = var3;
      return Math.max(var12, var13);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "VoidESP";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Highlights void blocks.";
   }

   public static class VisibilityRule01 implements Predicate {
      private VoidESPModule m$$1ka01DteySwWma8BlxZ8Y2OItpC6RrojGSkVG14FFs7f4G7Y0xBHz0yZu4VLkIE3OK961XDhVDh6yfHiIl2ofCRYXO7zUeV6f;

      public VisibilityRule01(VoidESPModule var1) {
         this.m$$1ka01DteySwWma8BlxZ8Y2OItpC6RrojGSkVG14FFs7f4G7Y0xBHz0yZu4VLkIE3OK961XDhVDh6yfHiIl2ofCRYXO7zUeV6f = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$1ka01DteySwWma8BlxZ8Y2OItpC6RrojGSkVG14FFs7f4G7Y0xBHz0yZu4VLkIE3OK961XDhVDh6yfHiIl2ofCRYXO7zUeV6f.m$$WqMePkF7gcThO7EF3mDNspdU0hghL3rMlWeZpqGevx2IJ46bNkQI12suh6fizjZqKb9X84nw3daC5bUDaRqWg9A2H4cpnzpsw;
         Boolean var3 = (Boolean)var2.getValue();
         return var3;
      }
   }

   public static class VisibilityRule02 implements Predicate {
      private VoidESPModule m$$I1fqaHQR0vVWepYlpWDIcZFZilOpFqncDAbw5ulS3J8FdvPgKqHBXYyWjw06Azp5NdXmTeEodGGCsaNCsEJS7ZooDwxK57BG1;

      public VisibilityRule02(VoidESPModule var1) {
         this.m$$I1fqaHQR0vVWepYlpWDIcZFZilOpFqncDAbw5ulS3J8FdvPgKqHBXYyWjw06Azp5NdXmTeEodGGCsaNCsEJS7ZooDwxK57BG1 = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$I1fqaHQR0vVWepYlpWDIcZFZilOpFqncDAbw5ulS3J8FdvPgKqHBXYyWjw06Azp5NdXmTeEodGGCsaNCsEJS7ZooDwxK57BG1.m$$9az0cHQWLN8uGppTs8bJt2xI4WkQjVA93bLcbdPX0CFk6LjnkZAGIcVwqFU4bVPNK7COSgSVixZxRGLrLEAN0xhfslehpikU1;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule03 implements Predicate {
      private VoidESPModule m$$nUFRTS9jq0hzFKpK3PCM70ypHsg59QC8W2StxfpVNPZ9PBcst481S17mQmfe5DOypLPmKlAN6iLmYFCJOmRgMlCRFf3Vdw1Wv;

      public VisibilityRule03(VoidESPModule var1) {
         this.m$$nUFRTS9jq0hzFKpK3PCM70ypHsg59QC8W2StxfpVNPZ9PBcst481S17mQmfe5DOypLPmKlAN6iLmYFCJOmRgMlCRFf3Vdw1Wv = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$nUFRTS9jq0hzFKpK3PCM70ypHsg59QC8W2StxfpVNPZ9PBcst481S17mQmfe5DOypLPmKlAN6iLmYFCJOmRgMlCRFf3Vdw1Wv.m$$9az0cHQWLN8uGppTs8bJt2xI4WkQjVA93bLcbdPX0CFk6LjnkZAGIcVwqFU4bVPNK7COSgSVixZxRGLrLEAN0xhfslehpikU1;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }
}

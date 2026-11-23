package me.mioclient;

import java.awt.Color;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

public class PhaseESPModule extends Module {
   private MioType0042 m$$lLmeSnt2qN3136bNclFynz490QmX8puqi15tN1ckIFzq3HKtj1DpnQjQMh0mz4lRGWOjeWVHkNRcUkmjQnWqje3hWA5yt1KIK;
   private MioType0042 m$$mwKWCsk0FZ8Iyr3J9MbJF2Yk1RyQ96W4QtdkpO8gJGk3QEye9msKWyMx9B0rhRsFVfkGeYzAZONeFYacWUc2AMz5LuND6ym3k;
   private MioType0042 m$$iF7iVI9GlC0zabyjjI3uitLa57DELj69nS97wKzwVs8B0vsj8S5JjVkRDDkAAi8XlbmpDWYLozb4eI2JqH4nJWC3B9W33agH2;
   private MioType0042 m$$dEgGVNlURziHqCOs9Jx4RKKQa18QPNHaBosLXCgD4nvOFBSqD7O3utSb7UpoT0urxrexpCIf4toboritU4eQxE4a25YvPCFKP;
   private MioType0042 m$$wMelMI5MmlVNSiONFfc77NLbDDfXsXOVm5PAHnA2Iow31ShVhNTXJFmPN4CTpXOaepvyuFyfUJUeDniZl2I8CkPxs2KfIBG6a;
   private MioType0042 m$$6NFkRLHIwLZFKp0Nki3Qk1wzB7xvRy4px15hAOp9hv90JiB2yZ9nc79Z5vBnyroE6GT953QlEZ13nudkNFu7jzyBDSQyuYJXQ;
   private MioType0042 m$$UTBiBzLKI0AcfDb1lZalR2kVGcrVbcK30GVh4Hg9yR867TESZXMYI75X5gqy45ZlIjyIv5F50GYPsOg9aBS35Gn7dG8KgDIq2;
   private MioType0042 m$$bxU5RBailMAtevgyhmOmh1Fh9BGWtsrG53wktllOGoHf5yWMuetCA0TnloyjmF1JvAsJwXrWBN6iAFDeyQDfvmBzWy1FwNfnW;
   private final Map m$$acbxQlMHno9a1yYKm6oAW6gMf1qoB8Rb7ZDl5oF2SpUAXuonfE5jR0I1EP79EfJoFK6iRQJP1E4Iz0UJS0HwhC86oVrHPbEhg;
   private static int protectionSeed = -676544274;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public PhaseESPModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.RENDER);
      PhaseESPModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$acbxQlMHno9a1yYKm6oAW6gMf1qoB8Rb7ZDl5oF2SpUAXuonfE5jR0I1EP79EfJoFK6iRQJP1E4Iz0UJS0HwhC86oVrHPbEhg = new HashMap();
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1208.MioType1212 var1) {
      Box var3;
      boolean var87;
      label40: {
         int var15 = 1025074157;
         PhaseESPModule var14 = this;
         var14.m$$p516EhyVyF68luWVp4SvFwBPS9V2ps7HCtD7r91KPymYAgIvTDU9ulMUA7QkHuvgkDmMmXfLlXKLgcSoO8JsnZDwh59VZUejE(var15);
         ClientPlayerEntity var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         double var17 = ((Entity)var16).getBoundingBox().minY;
         float var2 = (float)Math.round(var17);
         ClientPlayerEntity var19 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         Box var10000 = ((Entity)var19).getBoundingBox();
         double var21 = var2;
         Box var20 = var10000;
         Box var85 = var20.withMinY(var21);
         double var24 = var2;
         Box var23 = var85;
         Box var86 = var23.withMaxY(var24);
         long var26 = 4576918229304087675L;
         long var28 = 4576918229304087675L;
         double var35 = 0.01;
         double var33 = 0.0;
         double var31 = 0.01;
         Box var30 = var86;
         var3 = var30.expand(var31, var33, var35);
         int var37 = 1337892051;
         if (MioType0342.m$$5F0vhbBTo3QynEeP6VYDZxHtv57C56JJ5L3gDWpesybHqLZQPgEnW4BceBZnndgeezJ6LYPL9zEOuM2qJprcuPjMqJqaDAEpa(var37)) {
            MioType0042 var38 = this.m$$lLmeSnt2qN3136bNclFynz490QmX8puqi15tN1ckIFzq3HKtj1DpnQjQMh0mz4lRGWOjeWVHkNRcUkmjQnWqje3hWA5yt1KIK;
            Boolean var39 = (Boolean)var38.getValue();
            if (!var39) {
               var87 = true;
               break label40;
            }
         }

         var87 = false;
      }

      boolean var4;
      label35: {
         var4 = var87;
         int var40 = 1396976350;
         BlockPos var88 = MioType0342.m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(var40);
         int var42 = -711668118;
         BlockPos var41 = var88;
         if (MioType1431.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(var41, var42)) {
            MioType0042 var43 = this.m$$mwKWCsk0FZ8Iyr3J9MbJF2Yk1RyQ96W4QtdkpO8gJGk3QEye9msKWyMx9B0rhRsFVfkGeYzAZONeFYacWUc2AMz5LuND6ym3k;
            Boolean var44 = (Boolean)var43.getValue();
            if (!var44) {
               var87 = true;
               break label35;
            }
         }

         var87 = false;
      }

      boolean var5 = var87;
      if (!var5 && !var4) {
         Box var45 = var3;
         Stream var90 = BlockPos.stream(var45);
         Function<BlockPos, BlockPos> lambdaLocal47 = BlockPos::toImmutable;
         Stream var46 = var90;
         Stream var91 = var46.map(lambdaLocal47);
         Predicate<BlockPos> lambdaLocal49 = this::m$$eMs2IYHBvaKpyHECZT4cyY3xusu3yWVZDnaLdN76oyvYPOPdzvffbxZ3JXG08rx4k5WuNFA7nWWBNe5432ijwdNx6hj1ncJeH;
         Stream var48 = var91;
         Stream var92 = var48.filter(lambdaLocal49);
         Predicate<BlockPos> lambdaLocal51 = this::m$$fmWrsihhptY4wDb2lgJYNPA4E6QRTtKjvUkrqQdfU7N9xpe3hLfskCcBbRdNYgPeb7tL0vMnH5wcRIiO3gONDHFkncQZVJQ7e;
         Stream var50 = var92;
         Stream var93 = var50.filter(lambdaLocal51);
         Consumer<BlockPos> lambdaLocal53 = this::m$$Q0ZlnU9ET4BYXwCuPYJSeSphQ9jbXisulgRcCg0kvy7WAcn1F6bFHFleMNyGgxUcjAsRJvZAchcPjRhmayhqIWQWzvNs9IXSO;
         Stream var52 = var93;
         var52.forEach(lambdaLocal53);
      }

      Map var54 = this.m$$acbxQlMHno9a1yYKm6oAW6gMf1qoB8Rb7ZDl5oF2SpUAXuonfE5jR0I1EP79EfJoFK6iRQJP1E4Iz0UJS0HwhC86oVrHPbEhg;
      Set var55 = var54.entrySet();
      Iterator var6 = var55.iterator();

      while (true) {
         Iterator var56 = var6;
         if (!var56.hasNext()) {
            return;
         }

         Iterator var57 = var6;
         Entry var7 = (Entry)var57.next();
         Entry var58 = var7;
         BlockPos var8 = (BlockPos)var58.getKey();
         Entry var59 = var7;
         PhaseESPModule.MioType1761 var9 = (PhaseESPModule.MioType1761)var59.getValue();
         int var62 = -122964717;
         BlockPos var61 = var8;
         PhaseESPModule var60 = this;
         PhaseESPModule.MioType1760 var10 = new PhaseESPModule.MioType1760(
            var8, var60.m$$DY5po8t7kDHWz3ed5WkzfZIIWIE46e70p5qgOYmigVAM5uikpHGjIcVN0n4lSyIWJ8PmZMvhSV1sGymIawnslE56MRK2OaZWO(var61, var62)
         );
         PhaseESPModule.MioType1761 var65 = var9;
         PhaseESPModule var64 = this;
         PhaseESPModule.MioEnum1762 var63 = var10.b;
         Color var11 = var63.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var64, var65);
         int var68 = 515704922;
         BlockPos var67 = var8;
         PhaseESPModule var66 = this;
         Box var12 = var66.m$$wLrtdS8zdYrmSPi2HLli3xT0PW3dfPQHKJlvIxBZZvmjTJCtahB6Hs1OEe2QruubxS2jWuIa1HNkcdAg28nyW0JQZCdBELSZI(var67, var68);
         MioType1208.MioType1212 var69 = var1;
         MatrixStack var94 = var69.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
         BlockPos var70 = var10.a;
         double var72 = ((Vec3i)var70).getY();
         Box var71 = var12;
         MioType1103.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var94, var71.withMaxY(var72), var11);
         MioType0042 var74 = this.m$$UTBiBzLKI0AcfDb1lZalR2kVGcrVbcK30GVh4Hg9yR867TESZXMYI75X5gqy45ZlIjyIv5F50GYPsOg9aBS35Gn7dG8KgDIq2;
         Boolean var75 = (Boolean)var74.getValue();
         if (var75) {
            PhaseESPModule.MioType1761 var76 = var9;
            float var95 = var76.m$$sYrWZGkNLs1JUgSaY24hhpaeOrOwtSp5HIZVoO7EtKGTUj3bwmw0lV5wlw5gKjSgWnEdoFEwXOB2wzD1BUQLMmOY4ig4z7Lsf();
            MioType0042 var77 = this.m$$bxU5RBailMAtevgyhmOmh1Fh9BGWtsrG53wktllOGoHf5yWMuetCA0TnloyjmF1JvAsJwXrWBN6iAFDeyQDfvmBzWy1FwNfnW;
            Float var78 = (Float)var77.getValue();
            float var13 = var95 * var78;
            MioType1208.MioType1212 var79 = var1;
            MatrixStack var96 = var79.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
            BlockPos var80 = var10.a;
            double var82 = ((Vec3i)var80).getY();
            Box var81 = var12;
            Box var10001 = var81.withMaxY(var82);
            Color var10002 = MioType1030.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var11, var13);
            int var84 = 1065353216;
            MioType1103.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var96, var10001, var10002, 1.0F);
         }
      }
   }

   private Box m$$wLrtdS8zdYrmSPi2HLli3xT0PW3dfPQHKJlvIxBZZvmjTJCtahB6Hs1OEe2QruubxS2jWuIa1HNkcdAg28nyW0JQZCdBELSZI(BlockPos var1, int var2) {
      BlockPos var5 = var1;
      ClientWorld var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockState var10000 = ((World)var4).getBlockState(var5);
      BlockPos var8 = var1;
      ClientWorld var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockState var6 = var10000;
      VoxelShape var3 = ((AbstractBlockState)var6).getOutlineShape((BlockView)var7, var8);
      VoxelShape var9 = var3;
      if (var9.isEmpty()) {
         long var10 = 4607182418800017408L;
         long var12 = 4607182418800017408L;
         long var14 = 4607182418800017408L;
         double var26 = 1.0;
         double var24 = 1.0;
         double var22 = 1.0;
         double var20 = 0.0;
         double var18 = 0.0;
         double var16 = 0.0;
         var3 = VoxelShapes.cuboid(var16, var18, var20, var22, var24, var26);
      }

      VoxelShape var28 = var3;
      Box var31 = var28.getBoundingBox();
      BlockPos var30 = var1;
      Box var29 = var31;
      return var29.offset(var30);
   }

   private void m$$p516EhyVyF68luWVp4SvFwBPS9V2ps7HCtD7r91KPymYAgIvTDU9ulMUA7QkHuvgkDmMmXfLlXKLgcSoO8JsnZDwh59VZUejE(int var1) {
      Map var2 = this.m$$acbxQlMHno9a1yYKm6oAW6gMf1qoB8Rb7ZDl5oF2SpUAXuonfE5jR0I1EP79EfJoFK6iRQJP1E4Iz0UJS0HwhC86oVrHPbEhg;
      Set var10000 = var2.entrySet();
      Predicate<Entry> lambdaLocal4 = var0 -> {
         long var10000x = System.currentTimeMillis();
         Entry var1x = var0;
         PhaseESPModule.MioType1761 var2x = (PhaseESPModule.MioType1761)var1x.getValue();
         return var10000x > var2x.b();
      };
      Set var3 = var10000;
      var3.removeIf(lambdaLocal4);
   }

   private void m$$Q0ZlnU9ET4BYXwCuPYJSeSphQ9jbXisulgRcCg0kvy7WAcn1F6bFHFleMNyGgxUcjAsRJvZAchcPjRhmayhqIWQWzvNs9IXSO(BlockPos var1) {
      Map var10000 = this.m$$acbxQlMHno9a1yYKm6oAW6gMf1qoB8Rb7ZDl5oF2SpUAXuonfE5jR0I1EP79EfJoFK6iRQJP1E4Iz0UJS0HwhC86oVrHPbEhg;
      PhaseESPModule.MioType1761 var5 = PhaseESPModule.MioType1761.m$$Zgy5HOOYJ5D3LLvJyjyfuA2cHiOcJ7T5OOQxe76037mZb7DSJWlFWnxhXQELpIRTMWGNHJMiZfyCI1ygdCZsrQWAoPp2irUqK();
      BlockPos var4 = var1;
      Map var3 = var10000;
      PhaseESPModule.MioType1761 var2 = ((me.mioclient.PhaseESPModule.MioType1761) (java.lang.Object) (var3.getOrDefault(var4, var5)));
      var10000 = this.m$$acbxQlMHno9a1yYKm6oAW6gMf1qoB8Rb7ZDl5oF2SpUAXuonfE5jR0I1EP79EfJoFK6iRQJP1E4Iz0UJS0HwhC86oVrHPbEhg;
      PhaseESPModule.MioType1761 var6 = var2;
      PhaseESPModule.MioType1761 var9 = var6.m$$767v7Epv7SsSh6WPjjDdRmlAOCN45wvZGkBTUCeTxJtVrquxrOz14U8n84Fm28SgYQ3KrMW4DSlhL3QAALuWEtNd0NGA8g1c0();
      BlockPos var8 = var1;
      Map var7 = var10000;
      var7.put(var8, var9);
   }

   private PhaseESPModule.MioEnum1762 m$$DY5po8t7kDHWz3ed5WkzfZIIWIE46e70p5qgOYmigVAM5uikpHGjIcVN0n4lSyIWJ8PmZMvhSV1sGymIawnslE56MRK2OaZWO(
      BlockPos var1, int var2
   ) {
      int var5 = (
            (((-679756344 ^ protectionSeed + var2) >>> 7 | (-679756344 ^ protectionSeed + var2) << 25) ^ var2) >>> 3
               | (((-679756344 ^ protectionSeed + var2) >>> 7 | (-679756344 ^ protectionSeed + var2) << 25) ^ var2) << 29
         )
         ^ protectionSeed;
      BlockPos var4 = var1;
      Block var6 = MioType1312.m$$qiVrG1ODQa89y9Ve7q8zfW5AzB43decCD9lWi7Gj1RRzbNHIiwZXTdlhk61o7B2aYPIi7MkA7LDFVY7WW76bAnzjuQlrMZUad(var4, var5);
      float var10000 = var6.getBlastResistance();
      int var7 = ((1161024785 + var2 >>> 15 | 1161024785 + var2 << 17) ^ var2 >>> 4) - protectionSeed;
      boolean var3 = var10000 >= Float.intBitsToFloat(var7);
      BlockPos var8 = var1;
      BlockPos var23 = var8.down();
      int var10 = (-1459359235 ^ var2 >>> 4) - -1588790204 ^ protectionSeed & var2;
      BlockPos var9 = var23;
      if (MioType1431.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(var9, var10) && var3) {
         BlockPos var11 = var1;
         BlockPos var24 = var11.down();
         int var13 = (-1615154200 + (~var2 & protectionSeed) ^ var2 >>> 3) - 1588790200;
         BlockPos var12 = var24;
         Block var14 = MioType1312.m$$qiVrG1ODQa89y9Ve7q8zfW5AzB43decCD9lWi7Gj1RRzbNHIiwZXTdlhk61o7B2aYPIi7MkA7LDFVY7WW76bAnzjuQlrMZUad(var12, var13);
         var10000 = var14.getBlastResistance();
         int var15 = (980020222 ^ protectionSeed & var2) - (protectionSeed ^ var2) ^ (protectionSeed | var2);
         if (!(var10000 < Float.intBitsToFloat(var15))) {
            int var18 = (-1523139524 ^ var2 >>> 4) - -1588790204 ^ protectionSeed & var2;
            BlockPos var17 = var1;
            PhaseESPModule var16 = this;
            if (!var16.m$$IY9JKra6rG3tSaS9bXmScBfZgU8QVwLHC6tKRCwWLpf1QQO5NMT6OJTxePy9FNu2Ql6U5B3JqAxsCFjfVfrInaDJmX5LPStMx(var17, var18)) {
               BlockPos var19 = var1;
               BlockPos var10001 = var19.down();
               int var22 = (-1272413523 - (protectionSeed & ~var2) ^ ~var2) - (protectionSeed & var2);
               BlockPos var21 = var10001;
               PhaseESPModule var20 = this;
               if (!var20.m$$IY9JKra6rG3tSaS9bXmScBfZgU8QVwLHC6tKRCwWLpf1QQO5NMT6OJTxePy9FNu2Ql6U5B3JqAxsCFjfVfrInaDJmX5LPStMx(var21, var22)) {
                  return PhaseESPModule.MioEnum1762.SAFE;
               }
            }

            return PhaseESPModule.MioEnum1762.SEMI;
         }
      }

      return PhaseESPModule.MioEnum1762.UNSAFE;
   }

   private boolean m$$IY9JKra6rG3tSaS9bXmScBfZgU8QVwLHC6tKRCwWLpf1QQO5NMT6OJTxePy9FNu2Ql6U5B3JqAxsCFjfVfrInaDJmX5LPStMx(BlockPos var1, int var2) {
      int var4 = ((1784235603 + var2 >>> 15 | 1784235603 + var2 << 17) ^ var2 >>> 4) - protectionSeed;
      BlockPos var3 = var1;
      return MioType1431.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var3, var4) != Blocks.BEDROCK;
   }

   private boolean m$$eMs2IYHBvaKpyHECZT4cyY3xusu3yWVZDnaLdN76oyvYPOPdzvffbxZ3JXG08rx4k5WuNFA7nWWBNe5432ijwdNx6hj1ncJeH(BlockPos var1) {
      BlockPos var4 = var1;
      ClientWorld var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockState var2 = ((World)var3).getBlockState(var4);
      BlockState var5 = var2;
      Block var6 = ((AbstractBlockState)var5).getBlock();
      float var10000 = var6.getBlastResistance();
      int var7 = 1142292480;
      if (var10000 >= 600.0F) {
         int var9 = -711668118;
         BlockPos var8 = var1;
         if (MioType1431.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(var8, var9)) {
            BlockState var10 = var2;
            if (!((AbstractBlockState)var10).isReplaceable()) {
               return true;
            }
         }
      }

      return false;
   }

   private boolean m$$fmWrsihhptY4wDb2lgJYNPA4E6QRTtKjvUkrqQdfU7N9xpe3hLfskCcBbRdNYgPeb7tL0vMnH5wcRIiO3gONDHFkncQZVJQ7e(BlockPos var1) {
      MioType0042 var4 = this.m$$mwKWCsk0FZ8Iyr3J9MbJF2Yk1RyQ96W4QtdkpO8gJGk3QEye9msKWyMx9B0rhRsFVfkGeYzAZONeFYacWUc2AMz5LuND6ym3k;
      Boolean var5 = (Boolean)var4.getValue();
      if (var5) {
         MioType0042 var6 = this.m$$iF7iVI9GlC0zabyjjI3uitLa57DELj69nS97wKzwVs8B0vsj8S5JjVkRDDkAAi8XlbmpDWYLozb4eI2JqH4nJWC3B9W33agH2;
         Boolean var7 = (Boolean)var6.getValue();
         if (var7) {
            return true;
         }
      }

      Box var2 = new Box(var1);
      BlockPos var9 = var1;
      ClientWorld var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockState var10000 = ((World)var8).getBlockState(var9);
      BlockPos var12 = var1;
      ClientWorld var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockState var10 = var10000;
      VoxelShape var3 = ((AbstractBlockState)var10).getCollisionShape((BlockView)var11, var12);
      VoxelShape var13 = var3;
      if (!var13.isEmpty()) {
         VoxelShape var14 = var3;
         Box var25 = var14.getBoundingBox();
         BlockPos var16 = var1;
         Box var15 = var25;
         var2 = var15.offset(var16);
      }

      ClientPlayerEntity var17 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Box var26 = ((Entity)var17).getBoundingBox();
      long var18 = -4636005456415188582L;
      double var21 = -0.05;
      Box var20 = var2;
      Box var24 = var20.expand(var21);
      Box var23 = var26;
      return !var23.intersects(var24);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u0085C\u0096D5\u0084 \u00bc\u00fb\u0081\u00a5^\u00f1\u00b0\u0016\u009ci\u00dbl\u00f9dC\u00aa\u0001\u001e\u00fa1\u00139t\u000f\u00b3A<\u0018K\u00d7",
         "\u0093\u00e1I*\u0001\u001d\u00ba\u001e"
      };
      e = var0;
      String[] var1 = new String[2];
      f = var1;
      long[] var2 = new long[]{
         3668920567725189688L,
         -5647751483674530881L,
         3234570842964609224L,
         -6005403646730150567L,
         -4270101504085619816L,
         769938094586837004L,
         7681980920343848010L,
         5402125492992686587L,
         2710955841210791346L,
         -6099874941332028413L,
         -2444666565743045955L,
         4191499184183865006L,
         -1253479935404587316L,
         -55673706024189892L,
         2690824326650445534L,
         8607534557069145627L,
         -7785513108247901605L,
         5729008441313618141L,
         2346465603524085167L,
         7364974854370977895L,
         5978783488979521803L,
         -1863772256835175042L,
         1721167793276343000L,
         2561255360431483451L,
         1192887176981541697L,
         -7517494422990582820L,
         -1842643739128420771L,
         -5282378815153964222L,
         -3338375322283567159L,
         -3376149322564373515L,
         -8637652703434992260L,
         -172520972533157949L,
         3910285145991132838L,
         -3185371164884853475L,
         8789692909514063223L,
         -5850891133181983548L,
         -1953560139143763800L,
         -6265900856997199261L,
         -5573061794678836155L,
         -2546597864283694118L,
         -8632512439286233086L,
         -3048030925952637339L,
         -8737453049463823436L,
         -6364702781884936489L,
         4041895668118861080L,
         -5942024968938326039L
      };
      g = var2;
      Integer[] var3 = new Integer[46];
      h = var3;
      long[] var4 = new long[]{
         173139454254093096L,
         6039916998322870223L,
         -3408766316178889805L,
         6158955376251721299L,
         8421537814742486693L,
         8930166865873639010L,
         8347189295227444836L,
         6641880362383373815L,
         362667817880229121L,
         3618912370084946262L,
         8014114319082584576L,
         850690102322011324L
      };
      i = var4;
      Long[] var5 = new Long[12];
      j = var5;
      Object[] var6 = new Object[]{
         "R6r[$rY9c\u0014YgK#aW",
         long.class,
         "+yz\u0016$$%p=\u001e#?hqp_4\"%n22*\u0001)s\u0005\u001c%\u00117r\u001f\b!\u0012r+'\u0011\u000b&4_\u0004\u0014x\u0005wK2\f'\u001a5K=\"\u0000(\u007fF\u0016\u0019!\u0005>x=1+=3}l\u001c\u000b\u001b ^b(\u0003-\u0005R6?uz,Ob*\u007f\f\u001fWg\u0001(9 RfO\u0014\b~)1,:o+8p\t4$2X\u000467\u0001\u0016n\u00015\u001bysM\u0006\f,\u001d?M0\f\u0004\u001c!~0/\u0007=rx\u0016\u0012\f\t\u001eo<H\u0014;%{\u0012\u001c!?0V<\u0016<~4R N~>th\u0004I\u001a;\u0003l'I\n\u00075~ \u0016(-\u0004P5.\u007f\u0006\u001f)c\u001e>. e\u0011!",
         "\"2Tsm!<:N<\u000e58wg|7&1",
         "V\u0010d;~F]\u001fut\u001fHV\u0014q.",
         "Sc\u0019\u0012RJSc\u000eN^EI(\u000eP^PNY_\u000f\u0007",
         "t\u000b)J\u0007\u000ft\u000b>\u0016\u000b\u0000n@>\b\u000b\u0015i1oWY^",
         "|?]\u001aE\u0019|?JFI\u0016ftJXI\u0003a\u0005\u001f\u0007\u0010",
         "&\u0016)*\u0013r&\u0016>v\u001f}<]>h\u001fh;,o2F+",
         "Q-\u001e\bL3Q-\tT@<Kf\tJ@)L\u0017X\u0010\u0014",
         boolean.class,
         "\u00139_\u0001ax\u00139H]mw\trHCmb\u000e\u0003\u0019\u001a5",
         double.class,
         "g$Bo ng$U3,a}oU-,tz\u001e\u0007x\u007f5",
         "PJ)q[a[E8>1bOI3u",
         "\\'\u0006Dm\u001cB/\u001c\u000b\u000e\bF",
         "t\u001f\u001d\u001f]r\u007f\u0010\fP1qq\u0012\u000e\u001f\u001d",
         "g}SwXsg}D+T|}6D5TizG\u0010m\u0003",
         "90vbZ#791j]8z8|+\u0003\u001b\u001a\u000f,U\u0000-\u0011?ax\u0000ufg0d\u007f6>%\fAe#g\u0010\u0010H{<&2+A@%-\u0018\u0014lZ\u0001\u000e%3zi\"l=h|\u0007$\u00109j^R\u0019 \u0001\u001e;r'\u001b6<\u007fu~\u000e\u0006\u0000Jk\u001c\u001d\raIz\u0007\u001bmnhB49:?FW",
         "#za\u0011\u007fK-s&\u0019xP`rkXoM-m)5qn!p\u001e\u001b~~?q\u0004\u000fz}z(<\u0016PI<\\\u001f\u0013#j\u007fH)\u000b|u=H&%[GwE\r\u001ezj6{&6pR;~w\u001bPt(]y/XB\rQ-8.\u0015$Ly-$c\u0017T|\u0006sV(Q}HOgv**+a",
         int.class,
         "Bfi\u001ct\nBf~@x\u0005X-~^x\u0010_\\/\u0000-[",
         float.class,
         "\u001cCEi)|\u0012J\u0002a.g_KO /d\tQS4rI\u001an\u0018j\u0005c\tJ\u001d|ta\u0005\u001e\bG\u000e\\\u000bg.M4V\u0012J\r}9q3D33)\"\u0012I\u0004n#}\u0000\u0016\u0006A\u0002\"CK*h\u0004}@M-0\u000br!H\u001ew2d>n)F+Y\u0010s[pr[@\u001f\u0019a:D\t\\\u0000H3",
         "\u0001o458:\n`%zP:\u0004o6",
         "\u0003 \u001a{1]\r)]s6F@(\u001023Y)v\u0005c\u0012]\\*\u0006e\u0011^\n\fZz6T#*yC\u0010fV)\u007f^`t\u0019$e]4qV5| \u0013^\u0014\f~U\u001aY#\u0003G/\fC\u001b6zp\u001e[\bs]|\u000fhX3Y`/\\\u0016,u{)\\44Z^\u000b|\fqEo+e<-UE\u001f",
         "fo\u000f\u0013\nMhfH\u001b\rV%g\u0005Z&a|OD\u0012(\u0014DgdM\u000fednp\u0018-\u001a=ME\u0015\u001asy=V\nVLiyI(*gElG9!mI=T\u0014!mSNF\u0014\u0002qxku9\"uN}HF.kZhJ?)\u00159mI(U{\u007fZk\u0012\u0004D?_\u00163/G_3d3\"",
         void.class,
         "\u0012Lz>\u0013q\u0019Ckqp|\fE",
         "r\u0005@h\u001dLl\rZ'zM}\u0016W}\\K",
         "rJ1\u001a\"}lB+U\u007f|jN&\u0016\"[lY\"\u001aa",
         "u\u001d\\U\u0013\u000b{\u0014\u001b]\u0014\u00106\u0015V\u001c9(L>\u0003\fB3z2\u001aMI\u0007P(0h\"\"i>\u000b\n\b2/\b\u0015s0U~-\no4\baI\u001fT.1I;5t\u0016=B\u0000F[\tT~\u0001\u000bn\u001e/N.\u0006KI#a\r4r3\u0013n\u001c\u0019h-\u0017V2\u0016\\\t-T\u0019\u0006\u000b\"\b}-\n\bK",
         "?b}\u000e\u0007a1k:\u0006\u0000z|jwG\u0017g1u5*\tD=h\u0002\u0004\u0006T#i\u0018\u0010\u0002Wf0 \t(c D\u0003\f[@cP5\u0014\u0004_!P::#mk]\u0011\u0001\u0002@*c:)\bx'fk\u0004(^4Ee0 h\u0011I1'V?8Te2\\I\u000bL`\u0019\u000b|4IaW7Mj264\u0019*?#w\u001b[_\u001a3\u001fP\u0006`7~j\u0012\u000b_5S!\t9A+c\u0019-%y\u0019D\u0003)'i\u0007~k3'@\u001aC#\t_W\u001e7\u0001T?w\u0000n'&4o`^\".=7\u0018S`[\u0002>;j'W\u0018|?5a'\u0002A0S*Z\u0000O\u0006Rb\t\u001dkfC\u0014\u0010",
         "\u0001\u0006\u007f|:E\u001f\u000ee3rE\u0005\u0004}t{^E!|swD\u0002\bg",
         "\t|F=PL\u0017t\\r-\\\u0017",
         "\u0018x^<OA\u0006pDs\u0007A\u001cz\\4\u000eZ\\ZG3\u0012A\u001f|Z",
         "Y\u001dq\u0014_\u001cW\u00146\u001cX\u0007\u001a\u0015{]^1mM\u00075P\u000bL\u0019\t\u001a~\u001dM\u001b5Hp&];8\u000b]%gH\nAAEn\u001e\u00052RFN\u000e:\u0015_'P\u0016.\u000eT?@!<\u0003UGz\u0010\u0018M\u00005s7f1G\na\u001c\u00112O\u001bN\u001c\u0018\tZ%\u0004/g\u0016R\u0000e+\u0016,tBd=i\u001a_",
         "an\"U$@an5\t(O{%5\u0017(Z|TbNq\u001e",
         "\u001b\u001d`qGk\u0005\u0015z>\u000fk\u001f\u001fby\u0006p_,du\rw\u0012\u001dbu",
         "A]o\f%?\\H7.d2DN",
         "\u0015!\u0012?\u0000Y\u001b2\u0005B\u0004A\n!\u0002$\u0013`\u0011>\u0002\u0007\u000eX\u0014:\u0014BV\u0000N$\u0005yWUN:o",
         "\u001c\u0004N_\u0018w\u001a\u0004\u0013\u001ewyL\u001eHI\u001bK\u001d_\u0014\u0011K\u001c\u001e\u0001QA\u001ecC\u001c\u0018Ow",
         "\u0001q\\qR\u0017\u0005t\u0005c2\u0017\u000ff@\u0000\t\u0018_(\u0003k\\\u0012S{<",
         "c\fF8}=7QF>\u001e8j\u0016}!b\"P\ry$y0pjZ!s8}\u0006\t-/d\f\u0004Z1q0u\u0018\u0006|.Y",
         "\u0011-\bj?\\\u0016.\u001bl\u0004@\u0004sVCX\u001cH\u0019\u0010gg~\u00111Q~:{\u0019\"#Dx_\u0014.\u001b|VDY0\f<A\u0019q *C}jo\u0006;HGFXa\u0000>DNV\u0013\u001aF9\u001bG\u0005\u000beotk<\u0013H4|\u0018n.hXff\u0005-F8xRg\u0016_@\\s\u0014\u00108gYRf\u0012\u0001=\u0019\u0016 \u0000:<L\u0016>j",
         ")\u0001g'l*p\u001e`-\u0014\u0002\f\u0017ZLu;'\f6G)i6/TY+\t\u0011\bofqhu/loeh\u0011/1}]\u000b91[ k\t\u0001\"bvi4\nQa!Z=\u0006\bDgX*\u0011\u0000VAL+\u0017?:WP5\bPigf>t,l@D\u0016&VZFT;\u0002({$T (#K\u001d-lv\u0010a&,9v\u000e\u000bpu=)\u001eg#yauo",
         ">6?TP/|1!F1.o6:J]\u001c;rb\u0012\rK>6?TP/|1!F1",
         "\u0002\r|\u001eF+TPx_)._Od\u0005E\u001c\u000b\u000b4[){\\P{\u001bG%\u0002]`b\u0019%QL}\fG{\\W\u0004RG(MJj\f\u0019%V34\fJ4K]jRG/2\u0003j\u0001V2\\]4\fMK\u0002]g\u001dP%\\\u0003j\u0006)u_Pe\u0000J'__|b",
         "o?\u0003G-Si?^\u0006B]?%\u0005Q.ohg_\u000fr8cb\u0001\n8F>'[\bB\u0004.<\u001cW&F)\"\u000e6|U18\u0007U.U>!e",
         "\u0018(b](E\u0017'p\u0005KFPuv<\u0005_$b&\u0007&_.\u001fu\u0000\u0013\\\u0001\u0014R'\u0000E8i!\u000f\tN1\u0001D\u0014\u001bJ\u0006:x5zNF7e\u00000\u0019!\u0019A99bC5]\u0004tn;i(+.r#&e&\u000bn\u0003>!\u0018\u001aHB\u001a\u007f?\u0019m\u0015\u0014\\\u0006\u001be\u0017\u0007!\u0016\u0011LF\u0003^d&B\u00118h\buNMd\u0019X7F\u00058}\u001a0X\u0017Y",
         "_4\u000e\u001bC\u0005\\&\u0015H!\u0018\u001fr!v\u001c\u0005Tn\u0011\u0018B1s\u0001\u001f\u001cL\u0011\u000e\u0001\u000eUO/r\u001f2flA\r3R\u001fY@J1*vD\u001c\\\u0000$b\u001c\u0000R=\u0015gn\u001fr53a\u0019\u001b\u000f:6V`\"qn5Bs8M>6y\u0018\u0006|/\bfH\u0002U%\tj\u001cCv\u0004.\u001df\u0014a\u0001*'\u001d\u0001V'\fC_\u0006H5mJ@\u0010R/\u0001\u0019LL\u000e^\b\u0018\u001e\u001dJ!\u000f\u001b^\u00133",
         "`\fT8\u0014Lo\u0003F`wO(Q\u0012OOTd\u0017e]\u0010\u0011]\fIL\u001ar:#~M%ZD\u0001Q<Ha9CmCJn?\u0012c^\u000fG\u007f\fEA\u000enV$wn:L[Aej\u001a`V\u001bIm\u0018Gi\u000fm?3{\\9\u001es:my8\u0015x5R~\u0016RY\u0015o}?Vh;cI\u0005F\u0001\u001aKi\u001c^mIG5@/>\u0014Sk\u0014Pc\t\u001ae}",
         "P\u0000UP|1\u0012\u0007KB\u001d0\u0001\u0000PNq\u0002UD\n\u0017!U\u0001\u001d]Hl9R\u0011\u0001\u0014\u001d",
         "dl\u0017\u0000iSco\u0004\u0006ROq2'\u0004#\u0017\u001dY2:\u0010\u0017\u0011%1/,h,|\u0004\u0005/cgu5\n\u0015A\u001f!)V\u0015m\u0004n\u0018Tl\u0012f!\u001098\u0015\u0011E746d\u0002x\u0005\u000b\u0002s\u0010Z\r*\bv\u0018A:-\u0012h\u0018\u007f'\u0005#a\u001c'\u0004\u0004>a\u000fe\u000f2\rc:F\rQ3P\u0000g6kkX?uN\u0012l[,su",
         "*\u0005L)\u0012\u0018*\u0002\u0014<m\u0015,\u0003u<\t\u0007,\u007f\u0010<PD~\u0014E6\\\u0017A",
         "\u0001eMpv\u0018\u0002wV#\u0014\u0005A#o\u001d%\".uGrn/Vsu%OQ\u0007_K\u0017\u007f*\u0003]A\u0011$93pj\f_^\u0011Lt\u0007k?)w@uM9*2h\tH^*Mr<y8\u001c>`\niZ4k\u0010\u0011)*VMW\u0005d\u001b&AL\"J\u000e\u0017NH%X\"\b_\u0013\bL;\u0011J^L(\u001c\bvO(j\u001b\u0016d.!u\r\f~BryQP\u000f\u0011/m\u000f\u0004pL2$\u0001m",
         "2^k%Jh8Lry#|dY{.ON8\u0014%I\u001fel\\z-]brN\u001brXieLjxJp9%",
         "mJ@:i\u0014:V\u0013zV\u001cmPCd:.1\u0011\u0019;V\u0017m]Lj/\u000b1\u0010\u0013\u0003",
         "q9\t\u007fv-%d\ty\u0015'z8\u0011{K z\"\u0015\u0007{$o0\u0011~gx\"ox",
         "3\u001e49(]5\u001eixGSc\u00042/+a4Fhp{6c\u001e1qx[4\u0002b1G",
         ";Nq(\u001b?1\\htr+mIa#\u001e\u00191\u0004=DI5pYh5C'i\u0005\u0001{\u00117o\\~&\f~a5",
         "'\u000eo\u001f)Iu\u000e`\u0006KOt\u001fl\u0019'} Z5FK\u0015z\u001ac\u00174HgSm~",
         "g=\u0018GxYc8AU\u0018_m!>[hC\u0004e\u001bOwV{8\u0006\u0006y?",
         "O\u0014o\u0018\u0000b\u0016\u000bh\u0012x~U\u001f^_'^SF[h$Am\u0013do\u0016D\u007f\u0007m[$Tr&b~\nAG=Yz;@\u00175f\u0013\u0014{c\u0010z|\u001ax\u0011\u001d8c'G\u0016=<h%{JBhd\u0016Hu\u0016?zEcd\u0004}PA$`\u0011Go\u001cWT\u0007\\P\u0014ro!Mo\u0002bU\u001eq\"Cq\u0013D<I\u0016{\u001f\u0017\u0003C\u0003}^\u001ao\u001eBu\u0017z",
         "\fMM$Z\u0003\fE\u0016, \u0016ZRC\u0002A\u000eFhK\u0004G\u000fWPAH\u0019N\u0003KFs\u0018\u001b\u0003U,xN\u0011BMB&\u0010\u001cY4",
         "n~\\]0\ni`Q[ZZleNW 4tf\r\u0000gVd:^GZWroUPdPlbS:",
         "HLsq4|OO3\u007fMf\u0001_\u0010Q\u001ch\u007fN*M+bM\u0010%q,~c\"\u0015t\u0001yq\u001dp|09a8\u0015m\u0001eU\u001a4n\u0004HB65*,\u007fP!tlt|F!}N(Ff\"\u000e)\u0016\u007f\u0012\u000e-N'nj(=H\u001dZw\u0016\nz.QV6+H1XC\r7.rEg\u0012\t\u0011!iNO.i\"{U\u001cL(?aFH5/<r@s6p/sH\fu+vd-",
         "^/:drh\f7-z\fl\u001dj\u001bVVk_><@meO\u0002*BIFV\u0003,vbd\u000f)\u001a =j]+\"@gp\b6nof`J}=oSkr\u0014=A}M\n\u001djg@K_(( \\Kw~\u0010T]0u\u0001?BMN\u000b\n)Mpi\b 4}QNV-lYEeW%m\u001f0uT?1{rrJ-PrmdP7<!a8\fF=yo0\u000e+je<p1",
         "`?\u001bo\u0007W{oAo=Be\"\u001e9=\bl<\u0007,SV21\u001cU\u0004\u0004< \u0012n\u0005Q<>x",
         "\u0004[r.Ab\u0007Ii}#\u007fD\u001dnVYf\u0004j!`OK\u0012TJJB (uus\u0018j4\tIM\u0018v\u0006iHR`X\fOPbiH:Otp\u007fX#Mxri$(J(UnwRhko^p\u0018j+p|g)X(Rey\u0003]X}\u0019*\u000e@N*aC:z}Xn^3cP\u0012\u001ff\rHpv]a\u0013Z\u0011\u007fBw\t@},N+U1*iSv\u0001@ {J*h",
         "Kb*hoE\u0019z=v\u0011A\b'..QZUW}lSJD21rMm]b9U!YaG+kHgjg\f.N\u001afv+n*ht4~j/\u007f_V\"UWFxH\nrP|\u001fk%]+e~P9/)o\u001cK\u001b|NEhW$m\\\u001ada\u001fhsG\\u\"QOO\u0015i!\u0013-XAr!wo__`@~pIEz,-|\u0015\u0019\u000b\u007fphKMt\"m!E$",
         "\b\u0014\t}\u000f\u0018J\u0013\u0017on\u0019Y\u0014\fc\u0002+\u000eYS=S|\u000f\u0013\u001ch\u0007\r\u0005\u0001\u00054n\u001fK\u0006\u000bnP\u0018U\u000b\r\u0004",
         "@bpo\u001b#Fep: zGb`mLH\u0017.:; $QnlcQ.Cw0\n",
         "+w\u0018\t?p+w\u0000AXh h\u0000\u000f5S#\r\u001e\u0016g(po\u000eJ4oM2\u0004\b7{2o\u0019A9\u0012",
         "k/n\bm*=\u007f8\u001c\u000e=;b7\u0006b\u000ff%mY\u000ed*{.\u0000j&-e<a3>0o8\n5>m.W",
         "\u0016OI%L\u0006\u0007Y\u0010y'\u0005\u0002Aw{N@A\u0002\u001c.DL\u0012=L)\u001aC@V\u0019#\u0016\u0010\u007f\u0006\u001e}\u0019B\u0014S\u0014qJ}",
         "2^|t-@8Le(DTdYl\u007f(f0\u001d5$D\u0001gFsa*_9Kh\u0018\u007fJyIeiuX`\u0015\f",
         "A\u0011\bf$l\u0012R\u0000$Eo\u0016P174\u0000@EOdzk\u0015OC7E",
         "j\u0016Z\u0012ZDm\u0015I\u0014aX\u007fHC(\u001bb\u0001+[?%Fj&e\u0016:T\u0002^\u0004\u0019\u0001E:\t\u007f\u0003&B/?@D!|\u0001:_>^p/'w%<_h\u000eG\u001c\u001e\u00057:\u0005\u0006\u0005Bn\u000b{\u001b:R\f\u0002u\u0015\u0006s\u001e\u001bh>+\u0007,\u0016t@+`\n }\u001c&lo\u0005WE\u0013\u0002\u0017\u001fVy\u000fP\"\u000bQ\u0000\u0013\foT8",
         "\u0005(4Sl\u0000\u000f:-\u000f\u0005\u0014S/$Xi&\u0005ny\u00005q\u000e='@|\u001fPc*[\u0005JE#(Vt@W:t?",
         " <\nk\u007fU'\"\u0007m\u0015\u000e*;dj+\u0000#<\u000b=hVrC\u0007s{\f)}\u0000mv\nC",
         "\u001f\f5q|\u001f\u001c\u001e.\"\u001e\u0002_J.p'Y>\u0006'\u0013o)MV20A9\u000bZ\r3P\u00189>\r|@]\u000b\u001di\rU\u001b?Y,|'$+\u00173\u001cW\b2\u0018\n\u0001CV\u000e\u0002\u0013\u0010WX*\u0005\u00160`\b\u0010*3\b{7\u001d\"2\u001d]#\u001c\r\r*YW1\u001d0\u001fR\u0018\u0013[g\u0013L:\u001e\u0004\u001bMs\u0006\u001e\u0007'! \nB[V,e\u0002\u0003\u0006:q$\nJf",
         "6*3eb\u0019<8*9\u000b\r`-#ng?6l~66h=? vr\u0006ca-m\u000bSv!/`zYd8s\t",
         "@\u0000\u0004s}\u0003\u001aVG8CPM\fX/*\\t\u0002X?.:\u0015\bE-*EH\u0015\f#C",
         "\u0004qm}8p\u0004qu5_s\u001efhl#u\u0018\u000bqb?c\u0002mugfqb",
         "\u0002\u0005\u0017;J\u0018\u0004\u0005Jz%\u0016R\u001f\u0011-I$\u0005]Kp\u001ds\u000eX\u0015v_\rS\u001dOt%OC\u0006\b+A\rD\u0018\u001aJ\u001b\u001e\\\u0002\u0013)I\u001eS\u001bq",
         "c\u001bWDP1d\u0005ZB:ag\u001etJQo\u0000\u0003V]J}p\u0000TFT\u000fa\u001f\\SZc<^T\u001a:",
         "sL<\u0015f\u0006tCw\u0015\u000f\u0007'\u000fi4I eBG.WSr\u00135\u0003T\u000e`jP\"L\u0006M\u0018M\u001fl0@]BSD\u0012U}b)v\u0018yrN(l(BJ2TA.rLV%J\"L\u007fg l\u0002e\u0018v\u0002M\u0010T\u001ewW?\u001eTgl\"B$pyR+e\u0019yF65n<3]3ow\u001cnD0\u0002q\re\u0012\f",
         "MfT3\nZJeG51FX8\tf\u000e]KYN&\u000ex\u000fOVfn{\u0016vz4kF\u0010]q\u0013w\u001fIkH\n~@>Hk\u0013\\\u007f\u0004VJ\u0006KZ\tdL\u001fC\u001aHI\u0006>\u0001\u001f:q\fhjL%M\r\u001bKf+(z\u0003UC0/o\u0011xg\tK{$wOLRy\u0011\u0001LM\u007f\u000eX\bQ\u0016\u007f\r!\u000fR\u0005y6",
         " \ni\"+3*\u0018p~B'v\ry).\u0015\"I!\u007fBru\u0012f7,,+\u001f}Nr,x\u000e` ,ru\u0015\u0019~,!d\bw r,\u007fq\"52.r\u0000('+r\u001b",
         "h7@w\u0011my!\u0019+zyl99h6{o,\u0003v\u0006\u0016:,C,E}o&O\u007fz-hx@-\u0011xbt\u0013\u0012A\u007f<{Ay\u0014u0(~",
         "?y\u0013\u001e,\u0011l:\u001b\\M\u0012h87K)\u0000hDRKpC:/\u0007A|\u0010\u0005",
         "\u0006\u0018 a\u0000#\u0017\u000ey=k5\t\u0016du05\u0013jx~\u0014 \b\bx~\fho",
         "\u001b\u001fl\f\f|I\u001fc\u0015nzH\u000eo\n\u0002H\u001cK7Rn$^\u0002c\u0004\u001f.L\u001b?m",
         "D\u001f6oAtCKxo?q\bXsmankMM@f}\u0014E{=ay\u001b\r:~QK\u0019=xF\u0003/H\u0019aGs%@+k3pv\u001d.P~URd5ksmDx\u0018nl\\*\u001d\u00135F\u0005}u,Km\u0000QG=5HsZz%5S`+\u001a\u001eCjMvY-nvzFy\u001df\f\u0003hA\rkhAo_\u001f\na^yE\u0005f2R%\u0019tgj\\-\u001b\u00190v\u000fm$"
      };
      m = var6;
      String[] var7 = new String[95];
      var7[1] = "java/lang/Long";
      var7[10] = "java/lang/Boolean";
      var7[12] = "java/lang/Double";
      var7[20] = "java/lang/Integer";
      var7[22] = "java/lang/Float";
      var7[27] = "java/lang/Void";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "PhaseESP";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Highlights safe blocks to phase into.";
   }

   enum MioEnum1762 {
      SAFE(var0 -> {
         MioType0042 var1 = var0.m$$dEgGVNlURziHqCOs9Jx4RKKQa18QPNHaBosLXCgD4nvOFBSqD7O3utSb7UpoT0urxrexpCIf4toboritU4eQxE4a25YvPCFKP;
         return (Color)var1.getValue();
      }),
      SEMI(var0 -> {
         MioType0042 var1 = var0.m$$wMelMI5MmlVNSiONFfc77NLbDDfXsXOVm5PAHnA2Iow31ShVhNTXJFmPN4CTpXOaepvyuFyfUJUeDniZl2I8CkPxs2KfIBG6a;
         return (Color)var1.getValue();
      }),
      UNSAFE(var0 -> {
         MioType0042 var1 = var0.m$$6NFkRLHIwLZFKp0Nki3Qk1wzB7xvRy4px15hAOp9hv90JiB2yZ9nc79Z5vBnyroE6GT953QlEZ13nudkNFu7jzyBDSQyuYJXQ;
         return (Color)var1.getValue();
      });

      private final Function<PhaseESPModule, Color> m$$mtibbSCLlabs9k1Hl0nD8i7NlsMSWG6ltL9UX1hg4BSeNbWVEFjhyBgESgzzTBNRGyOWFN9sgqwoDXG8UCcM8wEMek4WWxhHN;

      MioEnum1762(Function<PhaseESPModule, Color> var3) {
         this.m$$mtibbSCLlabs9k1Hl0nD8i7NlsMSWG6ltL9UX1hg4BSeNbWVEFjhyBgESgzzTBNRGyOWFN9sgqwoDXG8UCcM8wEMek4WWxhHN = var3;
      }

      Color m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(PhaseESPModule var1) {
         PhaseESPModule var3 = var1;
         Function var2 = this.m$$mtibbSCLlabs9k1Hl0nD8i7NlsMSWG6ltL9UX1hg4BSeNbWVEFjhyBgESgzzTBNRGyOWFN9sgqwoDXG8UCcM8wEMek4WWxhHN;
         return (Color)var2.apply(var3);
      }

      Color m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         PhaseESPModule var1, PhaseESPModule.MioType1761 var2
      ) {
         PhaseESPModule var5 = var1;
         PhaseESPModule.MioEnum1762 var4 = this;
         Color var3 = var4.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5);
         Color var6 = var3;
         float var10001 = var6.getAlpha();
         PhaseESPModule.MioType1761 var7 = var2;
         return MioType1030.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
            var3, (int)(var10001 * var7.m$$sYrWZGkNLs1JUgSaY24hhpaeOrOwtSp5HIZVoO7EtKGTUj3bwmw0lV5wlw5gKjSgWnEdoFEwXOB2wzD1BUQLMmOY4ig4z7Lsf())
         );
      }

      // $VF: synthetic method
      private static PhaseESPModule.MioEnum1762[] m$$hNsPgvRCs39Yn3Ud3cZ1nY92Qiut5cLJOGKh8UaK1jGjI4oQTJJEcR58C8ry9fXxKQvPEN47zFIVEkR3eITtmCGewvnrZ4Q0s() {
         return new PhaseESPModule.MioEnum1762[]{SAFE, SEMI, UNSAFE};
      }
   }

   private record MioType1760(BlockPos a, PhaseESPModule.MioEnum1762 b) {
   }

   private record MioType1761(long a, long b) {
      static final float m$$LVHcvAWVJWbLm5RFzhoxpZu2QCqvQgSQqSNN3tDFXZOupP5PsQHoxodXQhwnv50Qa8ycL8JvLTnIC2FqXQaaz3IrM9OiQnbYM;
      private static int protectionSeed = 654209;
      private static final long[] recordAuxiliary_a;
      private static final Integer[] recordAuxiliary_b;
      private static final long[] c;
      private static final Long[] d;
      private static final Object[] e;
      private static final String[] f;

      public static PhaseESPModule.MioType1761 m$$Zgy5HOOYJ5D3LLvJyjyfuA2cHiOcJ7T5OOQxe76037mZb7DSJWlFWnxhXQELpIRTMWGNHJMiZfyCI1ygdCZsrQWAoPp2irUqK() {
         PhaseESPModule.MioType1761 var0 = new PhaseESPModule.MioType1761(System.currentTimeMillis(), 0L);
         return var0.m$$767v7Epv7SsSh6WPjjDdRmlAOCN45wvZGkBTUCeTxJtVrquxrOz14U8n84Fm28SgYQ3KrMW4DSlhL3QAALuWEtNd0NGA8g1c0();
      }

      public PhaseESPModule.MioType1761 m$$767v7Epv7SsSh6WPjjDdRmlAOCN45wvZGkBTUCeTxJtVrquxrOz14U8n84Fm28SgYQ3KrMW4DSlhL3QAALuWEtNd0NGA8g1c0() {
         return new PhaseESPModule.MioType1761(this.a, System.currentTimeMillis() + b(10238, 2657837846876344540L));
      }

      public float m$$sYrWZGkNLs1JUgSaY24hhpaeOrOwtSp5HIZVoO7EtKGTUj3bwmw0lV5wlw5gKjSgWnEdoFEwXOB2wzD1BUQLMmOY4ig4z7Lsf() {
         long var1 = System.currentTimeMillis() - this.a;
         float var10000 = (float)var1;
         int var3 = (86 ^ protectionSeed & 0xFF) << 24
            | (207 ^ protectionSeed >>> 8 & 0xFF) << 16
            | (165 ^ protectionSeed >>> 16 & 0xFF) << 8
            | 47 ^ protectionSeed >>> 24 & 0xFF;
         if (var10000 <= Float.intBitsToFloat(var3)) {
            var10000 = (float)var1;
            int var4 = (
                  (1674643752 ^ protectionSeed << 7) - (protectionSeed & 65535) >>> 11 | (1674643752 ^ protectionSeed << 7) - (protectionSeed & 65535) << 21
               )
               ^ protectionSeed >>> 16;
            float var5 = var10000 / Float.intBitsToFloat(var4);
            return MioType1663.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var5);
         } else {
            var10000 = (float)var1;
            float var10001 = (float)(this.b - this.a);
            int var6 = (1117157041 ^ protectionSeed & 65535) - (protectionSeed >> 16 & 65535);
            if (var10000 >= var10001 - Float.intBitsToFloat(var6)) {
               var10000 = (float)(this.b - this.a - var1);
               int var7 = -1264878862 ^ protectionSeed << 2 ^ protectionSeed >>> 1 ^ protectionSeed << 1;
               float var8 = var10000 / Float.intBitsToFloat(var7);
               return MioType1663.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var8);
            } else {
               int var9 = (4133 ^ protectionSeed >>> 16 & 65535) << 16 | 22804 - (protectionSeed & 65535) & 65535;
               return Float.intBitsToFloat(var9);
            }
         }
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }

      private static long b(int var0, long var1) {
         int var3 = (var0 ^ (int)var1 ^ 30498) & 32767;
         if (d[var3] == null) {
            d[var3] = c[var3] ^ var1;
         }

         return d[var3];
      }

      private static void recordAuxiliaryMethod_a() {
         e[0] = "T\u0011&N:5_\u001e7\u0001G M\u00045B";
         e[1] = long.class;
         f[1] = "java/lang/Long";
         e[2] = "I8\u001a?]\u001dG1]7Z\u0006\n0\u0010vM\u001bG/R\u001bS8K2e5\\(U3\u007f!X+\u0010jG8r\u001fV\u001ed=\u0001<\u0015\nR%^#W\n]\u000by\u0011\u001d\u0007v0X<\\9]\u0018R\u0004Q<\f5r\"B\u001f\u0002\u0001z\u0014g\u0013V\u0016\fCN\u000e\u0002\u0003\u00065}\u0016\u0007(Q\u0000B\u0013\u0006fm1\u001chQ\u0005CVIy\u0010 M\u001dP\u0019d\u001fN8t/a\u001cb@\u0011\ff%U$]\fP%}%C?P\u0006~\u0004\u00109v;u0|.\\am\u0002G:r5X\u0006R\u0017\\?EGV\u0013@g\u0007\u0007\u0016)d`c\u0002a-G`s>W?@?Q\u0014f\u0011U\u0007\u0006?}h\u00037G\u0017B$q\b";
         e[3] = "c\u0017\u001f_\u0016oh\u0018\u000e\u0010~of\u0017\u001d";
         e[4] = int.class;
         f[4] = "java/lang/Integer";
         e[5] = float.class;
         f[5] = "java/lang/Float";
         e[6] = "\u001f\u0005b.@C\u0011\f%&GX\\\rhglo\u0005%)/b\u001a=\r\tpEk\u001d\u0004\u001d%g\u0014D'((P}\u0000W;7\u001cB\u0010\u0013$\u0015`i<\u0006*\u0004kc0W9)kc*$+)H\u007f\u0001\u0001\u0018\u0004h{7\u0017%{de#\u0002'\u0002c\u001b@\u0007$\u0015\u001fu\u00060\u0006/NJF5{\u000eeI&Y\t\u000eh";
         e[7] = "\u00014}HJ=\u000f=:@M&B<w\u0001Tc$\u0014=Ju5\n\b\u0007g\u0012;\u00148\tFh\u0002\u0002\u0006jbK`+8\u001am\u001b3<\u0019\u0018\u001dO\u0004+2\u001aRO>\u0016<\u0005ll?\u001ei\"\u0017@k>)?\u007fE\u0001\u001400k\u0010:[h\u0002Gs:+\u00002sY$%\t+lA\u0002'\u001b?_`\u0010\u001a\u0019a]D";
         e[8] = "xA\fP}XsN\u001d\u001f\u001cVxE\u0019E";
         e[9] = "rrgH)\u0016>!(&:Z45x@-{/*xc0C*.n&(H<qdZ1@5O";
         e[10] = "g$/zmd*`&e\u0012:v7\u0000TH=4c'Bs3$_1@W\u0010=^7t|2dt\u0001\"#<6v9By&ckumx6! &mM=\u0019I&Cc\u001ba@qe^\u001d4u3\"B\u001d\u001c#\u000bVCf\u001e\\$@S\u0018`W2On?c}/\u007fO\u0018=pw[[3<xv\u001d)&?e4f\"!!jK&k:$d0-l$+\u001b";
         e[11] = "M\u000eL\r\r\u0005L\u0000S\u000e\u007f\u0016\u0011\u0019x\u0006\u0003\f+\u0002|\u0003\u0018\u001e\u000be\b\u001b\u0007\r\u0010U_X\u0015\u000fw^K\u0002\u0001\b\fUL\u001c\u000ew";
         e[12] = "{XhTA-9B;_-G\u0003DV?L~(_:4\u0010,9|X*\u0012L\u001e[c\u0015H-z|`\u001c\\-\u001e|=\u000edN6bWSRL\u000eqn\u0005Pq\u0005\u0002mRcx\t[H\u0014ao\u001eSZ2un\u0018l6$ip\u0007\u0003e\u0014_{{\u007f`3}S)\u0005V5m~\r{wWme'pGnTz5\u0002v\u0012Mr<<=\u0012Uo \fjQGmG";
         e[13] = "\u001eg\u0018l)JJs\u0019|\u0012\u001f\u000b5\\--\u0004\u0018T\u001bm-!\\B\u0003-M\"E{/\u007fH\u001fCP$XTF\u001af\u001dA]\u0019mE>X\u007f&W[\u001fMh\u0003Zi\u0019T`C\u001bDSu\"Fi|Y#I\u0015v@XPh?x%/Hv\u001ac\":Z[>ZF.oT\u0016\u001f_,Z\"\u0015\u001er[\u0013+\u0004\\fX#\u007f\u0010]vc";
      }

      static {
         long[] var19 = new long[]{
            8297477917744072665L,
            -7918772225758962802L,
            -2445848196463489734L,
            -3078156384315127915L,
            7210767522027613205L,
            -6736403429803003440L,
            7894357779282775861L,
            8113633241653477637L,
            -1904725165414653231L,
            -3417554490649089759L,
            -4702231382572972620L,
            -4447498759418830084L,
            -7478575471107915385L,
            -19826423446624564L,
            6386321964580644293L,
            5141391490184153647L,
            -2737701988714316756L,
            8761999713489133123L,
            -961233597845674049L,
            9129932519699767827L,
            4443162536355559464L,
            -6058663927885383768L,
            6027372276962438991L,
            132712882928727541L,
            -7725036850005274522L
         };
         recordAuxiliary_a = var19;
         Integer[] var20 = new Integer[25];
         recordAuxiliary_b = var20;
         long[] var21 = new long[]{2657837846876344340L, 3341201023219870046L, 4712199550555539008L, 732001647275615047L};
         c = var21;
         Long[] var22 = new Long[4];
         d = var22;
         Object[] var23 = new Object[]{
            "T\u0011&N:5_\u001e7\u0001G M\u00045B",
            long.class,
            "I8\u001a?]\u001dG1]7Z\u0006\n0\u0010vM\u001bG/R\u001bS8K2e5\\(U3\u007f!X+\u0010jG8r\u001fV\u001ed=\u0001<\u0015\nR%^#W\n]\u000by\u0011\u001d\u0007v0X<\\9]\u0018R\u0004Q<\f5r\"B\u001f\u0002\u0001z\u0014g\u0013V\u0016\fCN\u000e\u0002\u0003\u00065}\u0016\u0007(Q\u0000B\u0013\u0006fm1\u001chQ\u0005CVIy\u0010 M\u001dP\u0019d\u001fN8t/a\u001cb@\u0011\ff%U$]\fP%}%C?P\u0006~\u0004\u00109v;u0|.\\am\u0002G:r5X\u0006R\u0017\\?EGV\u0013@g\u0007\u0007\u0016)d`c\u0002a-G`s>W?@?Q\u0014f\u0011U\u0007\u0006?}h\u00037G\u0017B$q\b",
            "c\u0017\u001f_\u0016oh\u0018\u000e\u0010~of\u0017\u001d",
            int.class,
            float.class,
            "\u001f\u0005b.@C\u0011\f%&GX\\\rhglo\u0005%)/b\u001a=\r\tpEk\u001d\u0004\u001d%g\u0014D'((P}\u0000W;7\u001cB\u0010\u0013$\u0015`i<\u0006*\u0004kc0W9)kc*$+)H\u007f\u0001\u0001\u0018\u0004h{7\u0017%{de#\u0002'\u0002c\u001b@\u0007$\u0015\u001fu\u00060\u0006/NJF5{\u000eeI&Y\t\u000eh",
            "\u00014}HJ=\u000f=:@M&B<w\u0001Tc$\u0014=Ju5\n\b\u0007g\u0012;\u00148\tFh\u0002\u0002\u0006jbK`+8\u001am\u001b3<\u0019\u0018\u001dO\u0004+2\u001aRO>\u0016<\u0005ll?\u001ei\"\u0017@k>)?\u007fE\u0001\u001400k\u0010:[h\u0002Gs:+\u00002sY$%\t+lA\u0002'\u001b?_`\u0010\u001a\u0019a]D",
            "xA\fP}XsN\u001d\u001f\u001cVxE\u0019E",
            "rrgH)\u0016>!(&:Z45x@-{/*xc0C*.n&(H<qdZ1@5O",
            "g$/zmd*`&e\u0012:v7\u0000TH=4c'Bs3$_1@W\u0010=^7t|2dt\u0001\"#<6v9By&ckumx6! &mM=\u0019I&Cc\u001ba@qe^\u001d4u3\"B\u001d\u001c#\u000bVCf\u001e\\$@S\u0018`W2On?c}/\u007fO\u0018=pw[[3<xv\u001d)&?e4f\"!!jK&k:$d0-l$+\u001b",
            "M\u000eL\r\r\u0005L\u0000S\u000e\u007f\u0016\u0011\u0019x\u0006\u0003\f+\u0002|\u0003\u0018\u001e\u000be\b\u001b\u0007\r\u0010U_X\u0015\u000fw^K\u0002\u0001\b\fUL\u001c\u000ew",
            "{XhTA-9B;_-G\u0003DV?L~(_:4\u0010,9|X*\u0012L\u001e[c\u0015H-z|`\u001c\\-\u001e|=\u000edN6bWSRL\u000eqn\u0005Pq\u0005\u0002mRcx\t[H\u0014ao\u001eSZ2un\u0018l6$ip\u0007\u0003e\u0014_{{\u007f`3}S)\u0005V5m~\r{wWme'pGnTz5\u0002v\u0012Mr<<=\u0012Uo \fjQGmG",
            "\u001eg\u0018l)JJs\u0019|\u0012\u001f\u000b5\\--\u0004\u0018T\u001bm-!\\B\u0003-M\"E{/\u007fH\u001fCP$XTF\u001af\u001dA]\u0019mE>X\u007f&W[\u001fMh\u0003Zi\u0019T`C\u001bDSu\"Fi|Y#I\u0015v@XPh?x%/Hv\u001ac\":Z[>ZF.oT\u0016\u001f_,Z\"\u0015\u001er[\u0013+\u0004\\fX#\u007f\u0010]vc"
         };
         e = var23;
         String[] var24 = new String[14];
         var24[1] = "java/lang/Long";
         var24[4] = "java/lang/Integer";
         var24[5] = "java/lang/Float";
         f = var24;
         long var16 = b(18148, 3579560573067669959L);
         protectionSeed = NativeRuntime.ZLpYYicgk5R51vHWL7QQolsm05Hozy0QH2hASyVX5wQAEaculJ6b4FeFoGrDrQgUTPsWX9BLmH7jrzf4KoUXNf1YSHcBOx1HxhDH(var16);
         int var18 = ((int)(b(4641, 732001647275664640L) - (protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535 & 65535) << 16
            | (int)(b(14809, 4712199550555574009L) - (protectionSeed >>> 16 & 65535)) ^ protectionSeed & 65535 & 65535;
         m$$LVHcvAWVJWbLm5RFzhoxpZu2QCqvQgSQqSNN3tDFXZOupP5PsQHoxodXQhwnv50Qa8ycL8JvLTnIC2FqXQaaz3IrM9OiQnbYM = Float.intBitsToFloat(var18);
      }
   }
}

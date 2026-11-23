package me.mioclient;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import me.mioclient.portable.NativeBridge;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.world.World;

public class FastWebModule extends Module {
   private static AntiCheatModule m$$umUQ4DlFvvj7kZfkumALWetXHx861L0yV4MyrLL24EAu3k9HzgFnSW6msPg0WJMnkAp5veuHZKOLj5i7VIRRPfcH30ndc9jPg;
   private MioType0042 m$$BpDTsD3iHhDP5TUcE8EErvCu06uZgz77oKeIBANutCTS6OnOpBiDwX6O6Jc77UPvxPH50GDYAjZXwEqu8hnmscR5vwkL9VghA;
   private MioType0042 m$$iAD0ECZMcDM1gyTn2yNfj5QzAWSe13jVv1YhhG3FU8sTiQNtArFTK6gHNs3bj3F2KUxnLuXraC4ZXhjc8SotDg1UH6wXqWZFn;
   private MioType0042 m$$AgYW6qLLiJoSmk8EJXRS57XRDu0NDo3od2aBDyrmKmn2DfNxyqYzHpj8pT2ktdodm3LXJzYZvSM5NhgyrNnYPnoD3EPOWgjYz;
   private MioType0042 m$$Olk14eS7UL9Mzpm7cv1CuAUUpBoFDiVl0imhLTgMm1hyyLt4ZwF5rte1zbkpCXgXXzWeASG2ntKSgku99HlvRAuYxmfwF8tcn;
   private MioType0042 m$$IdWOU4CThwoncHFVull4J87B98ah1lTCn6NtGkLYUu4G2bEeaX6SEEcX7gvst6bhcxkVINLYqwu3PKGKrUK6qpYDs7mUURMiU;
   private MioType0042 m$$5vvtatBTVl0AqGrQEhyuNJzAYmsA1Rs3k1lCnAcHDEMDziTlOIRS61YsGNiY98wWKVIkAXOkw36G3y3Mm9WnHnbjqKCrVUIeJ;
   private boolean m$$N9YvRPw7kzlBhKOpJqH5MkjCt9Fn8r0zNh8NqUfUALtbbjMJCPTkfX09eLPxKrVzR5C0XbrKmd9nGU0g32yCEkvOUZ57xqKt6;

   public FastWebModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.MOVEMENT);
      FastWebModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$N9YvRPw7kzlBhKOpJqH5MkjCt9Fn8r0zNh8NqUfUALtbbjMJCPTkfX09eLPxKrVzR5C0XbrKmd9nGU0g32yCEkvOUZ57xqKt6 = false;
      int var4 = 11325847;
      boolean var3 = false;
      FastWebModule var2 = this;
      var2.setDrawn(var3, var4);
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType0515 var1) {
      MioType0515 var3 = var1;
      if (var3.m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ() == MioEnum0880.Pre) {
         ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         double var10002 = ((Entity)var4).getX()
            - m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastX;
         ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         double var10003 = ((Entity)var5).getY()
            - m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastY;
         ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         Vec3d var2 = new Vec3d(
            var10002,
            var10003,
            ((Entity)var6).getZ() - m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastZ
         );
         int var8 = -2145415114;
         FastWebModule var7 = this;
         if (var7.m$$S8enavFDIWJzBTKD5eU9wQjr5COD968C9kq3WTh6wiis4MKjYqHPrmHMjh9ilNgdH6IdYGqT6hDmmucjOzCwVuNs6tiwdMnPk(var8)) {
            Vec3d var9 = var2;
            if (var9.lengthSquared() > 0.0) {
               ClientPlayerEntity var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               Box var11 = ((Entity)var10).getBoundingBox();
               Stream var10000 = BlockPos.stream(var11);
               Function<BlockPos, BlockPos> lambdaLocal13 = BlockPos::toImmutable;
               Stream var12 = var10000;
               var10000 = var12.map(lambdaLocal13);
               Predicate<BlockPos> lambdaLocal15 = var0 -> {
                  BlockPos var2x = var0;
                  ClientWorld var1x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
                  BlockState var10000x = ((World)var1x).getBlockState(var2x);
                  Block var4x = Blocks.COBWEB;
                  BlockState var3x = var10000x;
                  return ((AbstractBlockState)var3x).isOf(var4x);
               };
               Stream var14 = var10000;
               var10000 = var14.filter(lambdaLocal15);
               Consumer<BlockPos> lambdaLocal17 = var0 -> {
                  AntiCheatModule var10000x = (AntiCheatModule)NativeBridge.module(AntiCheatModule.class);
                  int var2x = -780296236;
                  AntiCheatModule var1x = var10000x;
                  if (!var1x.m$$ChrnjTEzNG9415EldTBjV1bblLHCb8rl3cr1B0xvFhThigK4iGQmHK8Tf7eQRZDifRrJtNEyyW3j8TSOiiuHiXTq7OGEPndVD(var2x)) {
                     Direction var5x = Direction.UP;
                     BlockPos var4x = var0;
                     Action var3x = Action.ABORT_DESTROY_BLOCK;
                     MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3x, var4x, var5x);
                  }

                  Direction var8x = Direction.UP;
                  BlockPos var7x = var0;
                  Action var6x = Action.STOP_DESTROY_BLOCK;
                  MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6x, var7x, var8x);
               };
               Stream var16 = var10000;
               var16.forEach(lambdaLocal17);
            }
         }

         MioType0042 var18 = this.m$$BpDTsD3iHhDP5TUcE8EErvCu06uZgz77oKeIBANutCTS6OnOpBiDwX6O6Jc77UPvxPH50GDYAjZXwEqu8hnmscR5vwkL9VghA;
         if (var18.getValue() == FastWebModule.MioEnum0954.GRIM) {
            PlayerInput var19 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input.playerInput;
            if (var19.sneak()) {
               ClientPlayerEntity var20 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               if (!((Entity)var20).isOnGround()) {
                  int var22 = -1080472425;
                  ClientPlayerEntity var21 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  if (MioType0342.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
                     (PlayerEntity)var21, var22
                  )) {
                     ClientPlayerEntity var23 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     double var10001 = ((Entity)var23).getY() + Math.random();
                     long var24 = 4607182418800017408L;
                     double var27 = var10001 + 1.0;
                     MioType0515 var26 = var1;
                     var26.setY(var27);
                  }
               }
            }
         }
      }
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = -100)
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0855 var1) {
      int var3 = -2145415114;
      FastWebModule var2 = this;
      if (var2.m$$S8enavFDIWJzBTKD5eU9wQjr5COD968C9kq3WTh6wiis4MKjYqHPrmHMjh9ilNgdH6IdYGqT6hDmmucjOzCwVuNs6tiwdMnPk(var3)) {
         PlayerInput var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input.playerInput;
         if (var4.jump()) {
            int var6 = -1080472425;
            ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (MioType0342.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8((PlayerEntity)var5, var6)) {
               boolean var8 = false;
               ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               ((LivingEntity)var7).setSprinting(var8);
            }
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1362 var1) {
      int var5 = -1272949615;
      MioType0431 var4 = MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz;
      MioType0557 var10000 = var4.m$$d88UdpROGTMELIZK4CJI0QWXOTuRWSKDoDEEexxjzXCNQ3awD4YR9JhYuMj1znqXFLSk8Nkn0hLjER7OW6Zw80rYlOK1fpIaQ(var5);
      int var9 = -1642444778;
      long var7 = 500L;
      MioType0557 var6 = var10000;
      if (var6.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var7, var9)) {
         int var11 = -1080472425;
         ClientPlayerEntity var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (MioType0342.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8((PlayerEntity)var10, var11)) {
            MioType0042 var12 = this.m$$BpDTsD3iHhDP5TUcE8EErvCu06uZgz77oKeIBANutCTS6OnOpBiDwX6O6Jc77UPvxPH50GDYAjZXwEqu8hnmscR5vwkL9VghA;
            if (var12.getValue() != FastWebModule.MioEnum0954.GRIM) {
               MioType0042 var15 = this.m$$AgYW6qLLiJoSmk8EJXRS57XRDu0NDo3od2aBDyrmKmn2DfNxyqYzHpj8pT2ktdodm3LXJzYZvSM5NhgyrNnYPnoD3EPOWgjYz;
               Float var16 = (Float)var15.getValue();
               float var2 = var16;
               MioType0042 var17 = this.m$$Olk14eS7UL9Mzpm7cv1CuAUUpBoFDiVl0imhLTgMm1hyyLt4ZwF5rte1zbkpCXgXXzWeASG2ntKSgku99HlvRAuYxmfwF8tcn;
               Boolean var18 = (Boolean)var17.getValue();
               if (var18) {
                  label41: {
                     PlayerInput var19 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input.playerInput;
                     if (var19.sneak()) {
                        ClientPlayerEntity var20 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                        if (!((Entity)var20).isOnGround()) {
                           int var22 = -959269517;
                           FastWebModule var21 = this;
                           if (var21.m$$MiGVIUrNkl2vZv4ATB3XODuMsxk6VIk9WwBmiVteqAcf5pssg0WBbRlr82F2zSw1ceUJxZ0iIq5P3N8OQQK4P2PbIYgwbpxIt(var22)) {
                              this.m$$N9YvRPw7kzlBhKOpJqH5MkjCt9Fn8r0zNh8NqUfUALtbbjMJCPTkfX09eLPxKrVzR5C0XbrKmd9nGU0g32yCEkvOUZ57xqKt6 = true;
                              MioType1530.MioType1531 var85 = MioClient.m$$Qkt3F2HW9lHpGyztIkA1JOM7SqwJ6vTDPxoZMjEcwNR8xGdwefJwxXDO8m8tp1wUimgD2JwIQynyJYIhLqrlWHUzOvtu5uRmr;
                              MioType0042 var23 = this.m$$IdWOU4CThwoncHFVull4J87B98ah1lTCn6NtGkLYUu4G2bEeaX6SEEcX7gvst6bhcxkVINLYqwu3PKGKrUK6qpYDs7mUURMiU;
                              Float var24 = (Float)var23.getValue();
                              float var10002 = var24;
                              int var25 = 1086324736;
                              float var28 = var10002 * 6.0F;
                              FastWebModule var27 = this;
                              MioType1530.MioType1531 var26 = var85;
                              var26.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var27, var28);
                           } else {
                              int var30 = 867294698;
                              FastWebModule var29 = this;
                              var29.reset(var30);
                              ClientPlayerEntity var31;
                              ClientPlayerEntity var86 = var31 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                              Vec3d var10001 = ((Entity)var31).getVelocity();
                              Axis var91 = Axis.Y;
                              MioType0042 var32 = this.m$$IdWOU4CThwoncHFVull4J87B98ah1lTCn6NtGkLYUu4G2bEeaX6SEEcX7gvst6bhcxkVINLYqwu3PKGKrUK6qpYDs7mUURMiU;
                              Float var33 = (Float)var32.getValue();
                              double var36 = -var33;
                              Axis var35 = var91;
                              Vec3d var34 = var10001;
                              Vec3d var39 = var34.withAxis(var35, var36);
                              ClientPlayerEntity var38 = var86;
                              ((Entity)var38).setVelocity(var39);
                              MioType0042 var40 = this.m$$IdWOU4CThwoncHFVull4J87B98ah1lTCn6NtGkLYUu4G2bEeaX6SEEcX7gvst6bhcxkVINLYqwu3PKGKrUK6qpYDs7mUURMiU;
                              Float var41 = (Float)var40.getValue();
                              double var43 = -var41;
                              MioType1362 var42 = var1;
                              var42.setY(var43);
                              int var45 = 1067030938;
                              float var47 = 1.2F;
                              float var46 = var2;
                              var2 = Math.min(var46, var47);
                           }
                           break label41;
                        }
                     }

                     int var49 = 867294698;
                     FastWebModule var48 = this;
                     var48.reset(var49);
                  }

                  MioType0042 var50 = this.m$$5vvtatBTVl0AqGrQEhyuNJzAYmsA1Rs3k1lCnAcHDEMDziTlOIRS61YsGNiY98wWKVIkAXOkw36G3y3Mm9WnHnbjqKCrVUIeJ;
                  Boolean var51 = (Boolean)var50.getValue();
                  if (var51) {
                     PlayerInput var52 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input.playerInput;
                     if (var52.jump()) {
                        int var54 = -959269517;
                        FastWebModule var53 = this;
                        if (!var53.m$$MiGVIUrNkl2vZv4ATB3XODuMsxk6VIk9WwBmiVteqAcf5pssg0WBbRlr82F2zSw1ceUJxZ0iIq5P3N8OQQK4P2PbIYgwbpxIt(var54)) {
                           ClientPlayerEntity var55;
                           ClientPlayerEntity var87 = var55 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                           Vec3d var89 = ((Entity)var55).getVelocity();
                           Axis var92 = Axis.Y;
                           MioType0042 var56 = this.m$$IdWOU4CThwoncHFVull4J87B98ah1lTCn6NtGkLYUu4G2bEeaX6SEEcX7gvst6bhcxkVINLYqwu3PKGKrUK6qpYDs7mUURMiU;
                           Float var57 = (Float)var56.getValue();
                           double var60 = var57.floatValue();
                           Axis var59 = var92;
                           Vec3d var58 = var89;
                           Vec3d var63 = var58.withAxis(var59, var60);
                           ClientPlayerEntity var62 = var87;
                           ((Entity)var62).setVelocity(var63);
                           MioType0042 var64 = this.m$$IdWOU4CThwoncHFVull4J87B98ah1lTCn6NtGkLYUu4G2bEeaX6SEEcX7gvst6bhcxkVINLYqwu3PKGKrUK6qpYDs7mUURMiU;
                           Float var65 = (Float)var64.getValue();
                           double var67 = var65.floatValue();
                           MioType1362 var66 = var1;
                           var66.setY(var67);
                        }
                     }
                  }
               }

               int var69 = -1661869041;
               if (MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var69)) {
                  MioType0042 var70 = this.m$$iAD0ECZMcDM1gyTn2yNfj5QzAWSe13jVv1YhhG3FU8sTiQNtArFTK6gHNs3bj3F2KUxnLuXraC4ZXhjc8SotDg1UH6wXqWZFn;
                  Boolean var71 = (Boolean)var70.getValue();
                  if (var71) {
                     int var73 = -389614214;
                     boolean var72 = true;
                     double var75 = MioType0993.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
                           var72, var73
                        )
                        * var2;
                     MioType1362 var74 = var1;
                     double[] var3 = MioType0993.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                        var74, var75
                     );
                     ClientPlayerEntity var88 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     double var90 = var3[0];
                     ClientPlayerEntity var77 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     double var83 = var3[1];
                     double var81 = ((Entity)var77).getVelocity().y;
                     double var79 = var90;
                     ClientPlayerEntity var78 = var88;
                     ((Entity)var78).setVelocity(var79, var81, var83);
                  }
               }

               return;
            }
         }
      }

      int var14 = 867294698;
      FastWebModule var13 = this;
      var13.reset(var14);
   }

   private boolean m$$MiGVIUrNkl2vZv4ATB3XODuMsxk6VIk9WwBmiVteqAcf5pssg0WBbRlr82F2zSw1ceUJxZ0iIq5P3N8OQQK4P2PbIYgwbpxIt(int var1) {
      MioType0042 var2 = this.m$$BpDTsD3iHhDP5TUcE8EErvCu06uZgz77oKeIBANutCTS6OnOpBiDwX6O6Jc77UPvxPH50GDYAjZXwEqu8hnmscR5vwkL9VghA;
      return var2.getValue() == FastWebModule.MioEnum0954.STRICT;
   }

   public boolean m$$ZW0jGiF8Kkke4mh8NtW0DJNAXablDZU797JLkARfa0AfuW87yidgMcLHI30zHG1oCvK7DuWiu32Oal7p6Bzvp5yHUY3lBhbFo(int var1) {
      return this.m$$N9YvRPw7kzlBhKOpJqH5MkjCt9Fn8r0zNh8NqUfUALtbbjMJCPTkfX09eLPxKrVzR5C0XbrKmd9nGU0g32yCEkvOUZ57xqKt6;
   }

   public void reset(int var1) {
      FastWebModule var3 = this;
      MioType1530.MioType1531 var2 = MioClient.m$$Qkt3F2HW9lHpGyztIkA1JOM7SqwJ6vTDPxoZMjEcwNR8xGdwefJwxXDO8m8tp1wUimgD2JwIQynyJYIhLqrlWHUzOvtu5uRmr;
      var2.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var3);
      this.m$$N9YvRPw7kzlBhKOpJqH5MkjCt9Fn8r0zNh8NqUfUALtbbjMJCPTkfX09eLPxKrVzR5C0XbrKmd9nGU0g32yCEkvOUZ57xqKt6 = false;
   }

   public boolean m$$S8enavFDIWJzBTKD5eU9wQjr5COD968C9kq3WTh6wiis4MKjYqHPrmHMjh9ilNgdH6IdYGqT6hDmmucjOzCwVuNs6tiwdMnPk(int var1) {
      FastWebModule var2 = this;
      if (var2.isToggled()) {
         MioType0042 var3 = this.m$$BpDTsD3iHhDP5TUcE8EErvCu06uZgz77oKeIBANutCTS6OnOpBiDwX6O6Jc77UPvxPH50GDYAjZXwEqu8hnmscR5vwkL9VghA;
         if (var3.getValue() == FastWebModule.MioEnum0954.GRIM) {
            return true;
         }
      }

      return false;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "FastWeb";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Makes you faster in cobwebs.";
   }

   public enum MioEnum0954 implements MioContract1193 {
      PLAIN("Plain"),
      STRICT("Strict"),
      LAGBACK("LagBack"),
      GRIM("Grim");

      private final String m$$iXzAWiv5I6jOFZJtLtXYbxbbq3MGzeEjh4o2oomPlLS0L8fQq5WaKQMeg3Er5wOfVrnYL8HZJgEkyrrmfzjatJHHVpfzc3jGr;

      MioEnum0954(String var3) {
         this.m$$iXzAWiv5I6jOFZJtLtXYbxbbq3MGzeEjh4o2oomPlLS0L8fQq5WaKQMeg3Er5wOfVrnYL8HZJgEkyrrmfzjatJHHVpfzc3jGr = var3;
      }

      @Override
      public String getName() {
         return this.m$$iXzAWiv5I6jOFZJtLtXYbxbbq3MGzeEjh4o2oomPlLS0L8fQq5WaKQMeg3Er5wOfVrnYL8HZJgEkyrrmfzjatJHHVpfzc3jGr;
      }

      // $VF: synthetic method
      private static FastWebModule.MioEnum0954[] m$$CyU3JDUY6leM2oipC2s2wco6wrhnoroKrl2NoHUOiFQxyEpirzgUOKTW3jKBNswOX4umxL5sbiFNnD9AUA8oVPL9ovXFPhOA9() {
         return new FastWebModule.MioEnum0954[]{PLAIN, STRICT, LAGBACK, GRIM};
      }
   }

   public static class VisibilityRule01 implements Predicate {
      private FastWebModule m$$kF0vr3pQnlfgZQaLwYFLXHWmLktAcSOXOQHnzoTNEx1vQ3JHyoH05YUyG4JGzMiPFiAgR94Klc30a414A8iTJfvlzRNHj0ECv;

      public VisibilityRule01(FastWebModule var1) {
         this.m$$kF0vr3pQnlfgZQaLwYFLXHWmLktAcSOXOQHnzoTNEx1vQ3JHyoH05YUyG4JGzMiPFiAgR94Klc30a414A8iTJfvlzRNHj0ECv = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$kF0vr3pQnlfgZQaLwYFLXHWmLktAcSOXOQHnzoTNEx1vQ3JHyoH05YUyG4JGzMiPFiAgR94Klc30a414A8iTJfvlzRNHj0ECv.m$$BpDTsD3iHhDP5TUcE8EErvCu06uZgz77oKeIBANutCTS6OnOpBiDwX6O6Jc77UPvxPH50GDYAjZXwEqu8hnmscR5vwkL9VghA;
         return var2.getValue() != FastWebModule.MioEnum0954.GRIM;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule02 implements Predicate {
      private FastWebModule m$$n6v1avixpQjS0ZG866RNJ1gYfzLJv8TVq9s7cfIuFUsSPiIkqpgO2r8puFShsxN4BwtBj66rZ3TMMVbH1c828e2jED5AAEumM;

      public VisibilityRule02(FastWebModule var1) {
         this.m$$n6v1avixpQjS0ZG866RNJ1gYfzLJv8TVq9s7cfIuFUsSPiIkqpgO2r8puFShsxN4BwtBj66rZ3TMMVbH1c828e2jED5AAEumM = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$n6v1avixpQjS0ZG866RNJ1gYfzLJv8TVq9s7cfIuFUsSPiIkqpgO2r8puFShsxN4BwtBj66rZ3TMMVbH1c828e2jED5AAEumM.m$$BpDTsD3iHhDP5TUcE8EErvCu06uZgz77oKeIBANutCTS6OnOpBiDwX6O6Jc77UPvxPH50GDYAjZXwEqu8hnmscR5vwkL9VghA;
         return var2.getValue() != FastWebModule.MioEnum0954.GRIM;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule03 implements Predicate {
      private FastWebModule m$$zlQzpmFhtf2B3oTl6ZI47PppEifKKLY9Qmt1NKUbq5Erbiu68dDLiS45XptgqIYNkMBQEnR3mNPiaycrwOceD82am64cEHnt0;

      public VisibilityRule03(FastWebModule var1) {
         this.m$$zlQzpmFhtf2B3oTl6ZI47PppEifKKLY9Qmt1NKUbq5Erbiu68dDLiS45XptgqIYNkMBQEnR3mNPiaycrwOceD82am64cEHnt0 = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$zlQzpmFhtf2B3oTl6ZI47PppEifKKLY9Qmt1NKUbq5Erbiu68dDLiS45XptgqIYNkMBQEnR3mNPiaycrwOceD82am64cEHnt0.m$$BpDTsD3iHhDP5TUcE8EErvCu06uZgz77oKeIBANutCTS6OnOpBiDwX6O6Jc77UPvxPH50GDYAjZXwEqu8hnmscR5vwkL9VghA;
         return var2.getValue() != FastWebModule.MioEnum0954.GRIM;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule04 implements Predicate {
      private FastWebModule m$$7qFIamM4Nmguref6r8HJVSQPVM3bUJYIwE3sqiy6bR9iczFUp5Z65F4pU13tbyFNunjrBPkFXRgTwnJKs6AGmtibDOM68uDAt;

      public VisibilityRule04(FastWebModule var1) {
         this.m$$7qFIamM4Nmguref6r8HJVSQPVM3bUJYIwE3sqiy6bR9iczFUp5Z65F4pU13tbyFNunjrBPkFXRgTwnJKs6AGmtibDOM68uDAt = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$7qFIamM4Nmguref6r8HJVSQPVM3bUJYIwE3sqiy6bR9iczFUp5Z65F4pU13tbyFNunjrBPkFXRgTwnJKs6AGmtibDOM68uDAt.m$$BpDTsD3iHhDP5TUcE8EErvCu06uZgz77oKeIBANutCTS6OnOpBiDwX6O6Jc77UPvxPH50GDYAjZXwEqu8hnmscR5vwkL9VghA;
         return var2.getValue() != FastWebModule.MioEnum0954.GRIM;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule05 implements Predicate {
      private FastWebModule m$$Qesxz05DNHQCXRqrL0dQ5ws3PuT6QTTC3Rj0gDG47GqftpdFMDkjQLr6CDnoQrk9me2Ubczun8pYBxaSSwb8g74a9w7ZgNASp;

      public VisibilityRule05(FastWebModule var1) {
         this.m$$Qesxz05DNHQCXRqrL0dQ5ws3PuT6QTTC3Rj0gDG47GqftpdFMDkjQLr6CDnoQrk9me2Ubczun8pYBxaSSwb8g74a9w7ZgNASp = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$Qesxz05DNHQCXRqrL0dQ5ws3PuT6QTTC3Rj0gDG47GqftpdFMDkjQLr6CDnoQrk9me2Ubczun8pYBxaSSwb8g74a9w7ZgNASp.m$$BpDTsD3iHhDP5TUcE8EErvCu06uZgz77oKeIBANutCTS6OnOpBiDwX6O6Jc77UPvxPH50GDYAjZXwEqu8hnmscR5vwkL9VghA;
         return var2.getValue() == FastWebModule.MioEnum0954.PLAIN;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}

package me.mioclient;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Stream;
import me.mioclient.mixin.MioContract1964;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPosition;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.EntityView;
import net.minecraft.world.World;

public class SelfFillModule extends Module {
   protected MioType0042 m$$9jpDwi9eRROP4wRLQlUoT8qE4x098VxWM6TWAdupC1S4qqNdXGy34CTyMsNzIIZEIUo1qkyzbfPsmTbqFyhZBxq010rqTZSDR;
   private MioType0042 m$$ezTHtMeBJASqvzB0wPKcgRgzSDVX0TSJyo4TxGQByd2ZzfHrHSmHAipqhBXCMl7sVOfdLNLis5hV1QBEOe0ZpZbo1Bimj62sI;
   private MioType0042 m$$WZ2c5yQU1V1EjOhPIADGP5voPAZbPbrYuLMGRzRL8WMkSjARcn22WJrDAXNkY3YRLJiQVowpJmfrFoPW68yHCXTCVuKzSqk0T;
   private MioType0042 m$$fdkrgqT61ROS96NXUxklpeI0PeU2hSfgnIz1D46rQ821lHSN5X2PHDQ8NkwRKlxsaC0mlLU50tgfNMX7BOhh9vheU5nIAAlIr;
   private MioType0042 m$$BiFp7PxaSZ2rrNiLIgzWL62kaEFFW2jzXbFAxraW4wW9tSsnZlRoUektabH6JVGQB6hQHzUadBUkTasWGkLfM7jc5UMncnkLw;
   protected MioType0042 m$$aPke4rVTWPAQMEw8EjixpgONZtEjYBSBDAheVReOPzkZ11MYr7kNj3td7a4XJIQoxQevGJSqleD2yA5Y66N0NrN7deq1O795E;
   protected MioType0042 m$$klti2VjrxF1DYoXROQaVRMq13Z6EIYAPciyqftFrx3wEeS62M9hTUKcFKU0nJOSpkypwVttsxcFEBn1YZ49veRGNEyRet9jE3;
   protected MioType0042 m$$FGXekyqKEMxPNffTK4GSP4ASTfxhTba8EawdSosaRfpzEvDckojCKXomFBSWLJffUlcjvLzgx2edSNvMMZG55RD9Rj4iMZc1B;
   protected MioType0042 m$$nhumeVWsNDIg7AAYQiQeVJEeHBwvsJ16nc8FB0LSoaX846KlMK0aAvhwHYkgzn3Cuv3yIQ7lZ0wiALuTCd3f1DPN0fMB2O2RV;
   private MioType0042 m$$nRdYUMQPOaTjAZ46g8xBzf8HZlP44VVpUJIkzCHNSpoIYwQgw3uxLrGDLmwLuueRIexdio7JpV6mmW6oqI4nOpyVRl7J7hZGr;
   private MioType0042 m$$jkniPXe7sWk60LfduP0mWX83aO2whtRH0lTVAgjmKUOhpMss7MrknphcOELBgSZPflP27JBAUvZON4D1V9piR05lpGTgyfmlO;
   private BlockPos m$$PGoRJdTlTXBZEoD1rXFTa6Z4hN3vPVA9IYnqwrW7viBu5FgtMZ7t1FKkYJN7NpGuYZ7kk1F1MvYZUD8jEV8Z0uRdMAa3MLgUA;
   private boolean m$$fQ6PnOqPht6ErlZARhjATOb4aCgANwA2vY11yVMDSkr2kMs4tUVEDvAkJBABEFGjmaWtX3u3j8SuxMoIlmdaUx7opnDMh6VZ6;
   private boolean m$$tJ6MCZIGh22fpQBJufjUmTEDwMkqWRJQgipPgZFhryVpzp3URq9w9Tl9rejsLT2FupKaMGGPa3E1h4G97kxvi8mLsh2kDVOLW;
   public double m$$tXOgRoSiXMaSct4ggY3KWLy5ljXpJ6dCt321Qa9zgR6gzdxiJ2b5yQRvbeDjVbESskKjFyMxinR93xSHPicZ5mVeXRlBRqw9n;
   private static int protectionSeed = -1577017651;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public SelfFillModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.COMBAT, recoveredText$2());
      SelfFillModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      MioType0042 var10000 = this.m$$nRdYUMQPOaTjAZ46g8xBzf8HZlP44VVpUJIkzCHNSpoIYwQgw3uxLrGDLmwLuueRIexdio7JpV6mmW6oqI4nOpyVRl7J7hZGr;
      java.util.function.Predicate<java.lang.Boolean> var10001 = var1x -> {
         MioType0042 var2x = this.m$$WZ2c5yQU1V1EjOhPIADGP5voPAZbPbrYuLMGRzRL8WMkSjARcn22WJrDAXNkY3YRLJiQVowpJmfrFoPW68yHCXTCVuKzSqk0T;
         return var2x.getValue() != SelfFillModule.MioEnum1207.NO_LAG;
      };
      int var4 = 462569197;
      Predicate<Boolean> lambdaLocal3 = var10001;
      MioType0042 var2 = var10000;
      var2.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(lambdaLocal3, var4);
      var10000 = this.m$$jkniPXe7sWk60LfduP0mWX83aO2whtRH0lTVAgjmKUOhpMss7MrknphcOELBgSZPflP27JBAUvZON4D1V9piR05lpGTgyfmlO;
      var10001 = var1x -> {
         MioType0042 var2x = this.m$$WZ2c5yQU1V1EjOhPIADGP5voPAZbPbrYuLMGRzRL8WMkSjARcn22WJrDAXNkY3YRLJiQVowpJmfrFoPW68yHCXTCVuKzSqk0T;
         return var2x.getValue() != SelfFillModule.MioEnum1207.NO_LAG;
      };
      int var7 = 462569197;
      Predicate<Boolean> lambdaLocal6 = var10001;
      MioType0042 var5 = var10000;
      var5.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(lambdaLocal6, var7);
      var10000 = this.m$$FGXekyqKEMxPNffTK4GSP4ASTfxhTba8EawdSosaRfpzEvDckojCKXomFBSWLJffUlcjvLzgx2edSNvMMZG55RD9Rj4iMZc1B;
      var10001 = var1x -> {
         int var3x = 1435007571;
         SelfFillModule var2x = this;
         return var2x.m$$ldRILZm6Ztco16WsU8DZLLM68cpShKoVIMF0xaRrQnTWyQLKkjVMx4euuN64kdfv6VTz25YrrLz3fMUSK6lzQRBx8oHJiMfBJ(var3x);
      };
      int var10 = 462569197;
      Predicate<Boolean> lambdaLocal9 = var10001;
      MioType0042 var8 = var10000;
      var8.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(lambdaLocal9, var10);
   }

   @Override
   public void onEnable() {
      SelfFillModule var1 = this;
      if (var1.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         SelfFillModule var2 = this;
         var2.disable();
      } else {
         MioType0042 var3 = this.m$$klti2VjrxF1DYoXROQaVRMq13Z6EIYAPciyqftFrx3wEeS62M9hTUKcFKU0nJOSpkypwVttsxcFEBn1YZ49veRGNEyRet9jE3;
         Boolean var4 = (Boolean)var3.getValue();
         if (var4) {
            int var5 = 73638107;
            FeetPlaceModule.m$$oHbqQAiCX9e4SzJ3b8rZc4FkWcs4MrbUSRz4xmWuIpcFkTsdo7QMF5fOn7r9YLLMk9meSqCmkXa5eCteabh1xmi3Z81CTjX4w(var5);
            this.m$$tJ6MCZIGh22fpQBJufjUmTEDwMkqWRJQgipPgZFhryVpzp3URq9w9Tl9rejsLT2FupKaMGGPa3E1h4G97kxvi8mLsh2kDVOLW = true;
         }

         ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         this.m$$tXOgRoSiXMaSct4ggY3KWLy5ljXpJ6dCt321Qa9zgR6gzdxiJ2b5yQRvbeDjVbESskKjFyMxinR93xSHPicZ5mVeXRlBRqw9n = ((Entity)var6).getY();
         this.m$$fQ6PnOqPht6ErlZARhjATOb4aCgANwA2vY11yVMDSkr2kMs4tUVEDvAkJBABEFGjmaWtX3u3j8SuxMoIlmdaUx7opnDMh6VZ6 = false;
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (((Entity)var2).getY() > this.m$$tXOgRoSiXMaSct4ggY3KWLy5ljXpJ6dCt321Qa9zgR6gzdxiJ2b5yQRvbeDjVbESskKjFyMxinR93xSHPicZ5mVeXRlBRqw9n) {
         MioType0042 var3 = this.m$$nRdYUMQPOaTjAZ46g8xBzf8HZlP44VVpUJIkzCHNSpoIYwQgw3uxLrGDLmwLuueRIexdio7JpV6mmW6oqI4nOpyVRl7J7hZGr;
         Boolean var4 = (Boolean)var3.getValue();
         if (var4) {
            MioType0042 var5 = this.m$$jkniPXe7sWk60LfduP0mWX83aO2whtRH0lTVAgjmKUOhpMss7MrknphcOELBgSZPflP27JBAUvZON4D1V9piR05lpGTgyfmlO;
            Boolean var6 = (Boolean)var5.getValue();
            if (var6) {
               MioType0042 var7 = this.m$$WZ2c5yQU1V1EjOhPIADGP5voPAZbPbrYuLMGRzRL8WMkSjARcn22WJrDAXNkY3YRLJiQVowpJmfrFoPW68yHCXTCVuKzSqk0T;
               if (var7.getValue() != SelfFillModule.MioEnum1207.NO_LAG) {
                  SelfFillModule var8 = this;
                  var8.m$$4o9Fu4gBowLJhKKWTeJo2GJ4uke6u8omIBSJKgnESYuxNywydEbI5mjFuhiFCVcszRcqOX9ViHQG9mG9ULgtePBPj6LfwAPAq();
               }
            }
         }
      }
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1552.MioType1554 var1) {
      MioType1552.MioType1554 var4 = var1;
      if (var4.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerPositionLookS2CPacket var2
         )
       {
         ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         Vec3d var10000 = ((Entity)var5).getEntityPos();
         PlayerPositionLookS2CPacket var6 = var2;
         EntityPosition var7 = var6.change();
         Vec3d var9 = var7.position();
         Vec3d var8 = var10000;
         double var15 = var8.squaredDistanceTo(var9);
         long var10 = 4621256167635550208L;
         if (var15 > 9.0) {
            PlayerPositionLookS2CPacket var12 = var2;
            EntityPosition var13 = var12.change();
            Vec3d var14 = var13.position();
            this.m$$tXOgRoSiXMaSct4ggY3KWLy5ljXpJ6dCt321Qa9zgR6gzdxiJ2b5yQRvbeDjVbESskKjFyMxinR93xSHPicZ5mVeXRlBRqw9n = var14.getY();
         }
      }
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1257 var1) {
      ClientPlayerEntity var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (!((Entity)var10).hasVehicle()) {
         if (this.m$$tJ6MCZIGh22fpQBJufjUmTEDwMkqWRJQgipPgZFhryVpzp3URq9w9Tl9rejsLT2FupKaMGGPa3E1h4G97kxvi8mLsh2kDVOLW) {
            this.m$$tJ6MCZIGh22fpQBJufjUmTEDwMkqWRJQgipPgZFhryVpzp3URq9w9Tl9rejsLT2FupKaMGGPa3E1h4G97kxvi8mLsh2kDVOLW = false;
         } else {
            ClientPlayerEntity var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            Box var10000 = ((Entity)var11).getBoundingBox();
            double var13 = -MioType0725.m$$xKPTRfnvQ8e4cz8ltPsNjeMSRqX6qYDZAym2ckjvL1SuMNERu9ZP8Q9kJlUWkVk0WDxEd58tlgc3NilDUuOsy2cFNjylvGtAb;
            Box var12 = var10000;
            Box var2 = var12.expand(var13);
            double var16 = var2.minY;
            Box var15 = var2;
            Box var18 = var15.withMaxY(var16);
            Stream var19 = BlockPos.stream(var18);
            boolean var3 = var19.count() != 1L;
            if (var3) {
               int var20 = -1661869041;
               if (MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var20)) {
                  return;
               }
            }

            int var22 = -329506654;
            SelfFillModule var21 = this;
            int var4 = var21.m$$WJo1vFFRvBQTIDoD76lwq8JRi5CHAWFdHVJvIvHeGOKP5Yfm4h4pNyd27yRnYaVNWBEE3Eqo5LqmVdrtouUBe65tMLW7j0WMQ(var22);
            if (var4 != 999) {
               int var23 = 1517428458;
               int var5 = MioType1253.m$$iJ3keIJPFMSwQY3nHndeUnfkrB0lyN1xkQCzF23cDor7WVazbedxUdP2f0JCNFz6BiuVeRFJz2EMQU10MeSs3AQvrhT7h0ruX(var23);
               int var25 = -1512099120;
               SelfFillModule var24 = this;
               MioType1253.MioType1254 var6 = var24.m$$j35BCGx0n9z1zfwMPxtSIXyBKGMzWVqehts7hnixhakgOWNgxkcDo5dzGLI4P1fk7XHULOXTmO5dsw1d2soKKQSWzvGqGjEYq(var25);
               MioType1253.MioType1254 var26 = var6;
               if (!var26.m$$ZH20gWjdxubCOv4I14QKY2SugEl4bm03pL8PbmjNVjAxnaQKDz6gkaQKRFU8ktNJA3LrnDogJGXFyKhDsjNqxBuOokHCdI95S()) {
                  SelfFillModule var27 = this;
                  String var28 = var27.getName();
                  MutableText var67 = Text.literal(var28);
                  String var30 = recoveredText$3();
                  MutableText var29 = var67;
                  MutableText var68 = var29.append(var30);
                  int var32 = -627233106;
                  byte var31 = -2;
                  MessageSignatureData var10001 = MioType0941.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
                     var31, var32
                  );
                  MioType0941.MioEnum0942 var35 = MioType0941.MioEnum0942.HIGH;
                  MessageSignatureData var34 = var10001;
                  MutableText var33 = var68;
                  MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var33, var34, var35);
                  SelfFillModule var36 = this;
                  var36.disable();
               } else {
                  ClientPlayerEntity var37 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  Set var7 = MioType0342.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(
                     (LivingEntity)var37
                  );
                  Predicate<BlockPos> lambdaLocal39 = var1x -> {
                     int var4x = 1711104928;
                     BlockPos var3x = var1x;
                     SelfFillModule var2x = this;
                     return !var2x.m$$cu58nUKM9VceGQB7nT6dSEOjV66ky9rBp3zsl8fIqose9C6Cjd9CGefjvyWLeZIjSWTGv91uX9C9kv51Q3C1tU1WAkPuDt8oB(var3x, var4x);
                  };
                  Set var38 = var7;
                  var38.removeIf(lambdaLocal39);
                  Set var40 = var7;
                  if (!var40.isEmpty()) {
                     Set var41 = var7;
                     Iterator var8 = var41.iterator();

                     SelfFillModule var44;
                     BlockPos var45;
                     int var46;
                     do {
                        Iterator var42 = var8;
                        if (!var42.hasNext()) {
                           float[] var64 = new float[2];
                           ClientPlayerEntity var47 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                           var64[0] = ((Entity)var47).getYaw();
                           var64[1] = MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl;
                           float[] var63 = var64;
                           if (this.m$$PGoRJdTlTXBZEoD1rXFTa6Z4hN3vPVA9IYnqwrW7viBu5FgtMZ7t1FKkYJN7NpGuYZ7kk1F1MvYZUD8jEV8Z0uRdMAa3MLgUA != null) {
                              MioType0042 var48 = this.m$$fdkrgqT61ROS96NXUxklpeI0PeU2hSfgnIz1D46rQ821lHSN5X2PHDQ8NkwRKlxsaC0mlLU50tgfNMX7BOhh9vheU5nIAAlIr;
                              Boolean var49 = (Boolean)var48.getValue();
                              if (var49) {
                                 BlockPos var50 = this.m$$PGoRJdTlTXBZEoD1rXFTa6Z4hN3vPVA9IYnqwrW7viBu5FgtMZ7t1FKkYJN7NpGuYZ7kk1F1MvYZUD8jEV8Z0uRdMAa3MLgUA;
                                 Vec3d var65 = var50.toCenterPos();
                                 int var52 = 628622988;
                                 Vec3d var51 = var65;
                                 var63 = MioType0626.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(
                                    var51, var52
                                 );
                              }
                           }

                           Runnable var66 = () -> {
                              int var7x = 411913238;
                              Set var6x = var7;
                              SelfFillModule var5x = this;
                              Iterable var10001x = var5x.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
                                 var6x, var7x
                              );
                              MioType1253.MioType1254 var12x = var6;
                              int var11x = var5;
                              int var10x = var4;
                              Iterable var9x = var10001x;
                              SelfFillModule var8x = this;
                              var8x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                                 var9x, var10x, var11x, var12x
                              );
                           };
                           int var54 = -736817464;
                           Runnable var53 = var66;
                           MioType0609.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var53, var54);
                           MioType0042 var55 = this.m$$fdkrgqT61ROS96NXUxklpeI0PeU2hSfgnIz1D46rQ821lHSN5X2PHDQ8NkwRKlxsaC0mlLU50tgfNMX7BOhh9vheU5nIAAlIr;
                           Boolean var56 = (Boolean)var55.getValue();
                           if (var56) {
                              byte var59 = 101;
                              float[] var58 = var63;
                              MioType0626 var57 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
                              var57.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var58, var59);
                           }

                           if (this.m$$fQ6PnOqPht6ErlZARhjATOb4aCgANwA2vY11yVMDSkr2kMs4tUVEDvAkJBABEFGjmaWtX3u3j8SuxMoIlmdaUx7opnDMh6VZ6) {
                              MioType0042 var60 = this.m$$nRdYUMQPOaTjAZ46g8xBzf8HZlP44VVpUJIkzCHNSpoIYwQgw3uxLrGDLmwLuueRIexdio7JpV6mmW6oqI4nOpyVRl7J7hZGr;
                              Boolean var61 = (Boolean)var60.getValue();
                              if (!var61) {
                                 this.m$$fQ6PnOqPht6ErlZARhjATOb4aCgANwA2vY11yVMDSkr2kMs4tUVEDvAkJBABEFGjmaWtX3u3j8SuxMoIlmdaUx7opnDMh6VZ6 = false;
                                 SelfFillModule var62 = this;
                                 var62.disable();
                              }
                           }

                           return;
                        }

                        Iterator var43 = var8;
                        BlockPos var9 = (BlockPos)var43.next();
                        var46 = 514025576;
                        var45 = var9;
                        var44 = this;
                     } while (!var44.m$$6D2cpufuyZd8bq3MdYyEeEUPfz5UkdGF1EEKNltk96gQaoz9FoZ8oKHdn0HKp2dPssoEtxkhJf9qDbBfrB3TJpYw0aJaRlY3f(var45, var46));
                  }
               }
            }
         }
      }
   }

   private MioType1253.MioType1254 m$$j35BCGx0n9z1zfwMPxtSIXyBKGMzWVqehts7hnixhakgOWNgxkcDo5dzGLI4P1fk7XHULOXTmO5dsw1d2soKKQSWzvGqGjEYq(int var1) {
      Predicate<ItemStack> var10000 = var1x -> {
         ItemStack var4x = var1x;
         if (var4x.getItem() instanceof BlockItem var2x) {
            MioType0042 var5x = this.m$$ezTHtMeBJASqvzB0wPKcgRgzSDVX0TSJyo4TxGQByd2ZzfHrHSmHAipqhBXCMl7sVOfdLNLis5hV1QBEOe0ZpZbo1Bimj62sI;
            MioEnum1089 var10000x = (MioEnum1089)var5x.getValue();
            BlockItem var6 = var2x;
            Block var10001 = var6.getBlock();
            MioType0042 var9 = this.m$$9jpDwi9eRROP4wRLQlUoT8qE4x098VxWM6TWAdupC1S4qqNdXGy34CTyMsNzIIZEIUo1qkyzbfPsmTbqFyhZBxq010rqTZSDR;
            Block var8 = var10001;
            MioEnum1089 var7 = var10000x;
            if (var7.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var8, var9)) {
               return true;
            }
         }

         return false;
      };
      MioType0042 var2 = this.m$$BiFp7PxaSZ2rrNiLIgzWL62kaEFFW2jzXbFAxraW4wW9tSsnZlRoUektabH6JVGQB6hQHzUadBUkTasWGkLfM7jc5UMncnkLw;
      Boolean var3 = (Boolean)var2.getValue();
      boolean var5 = var3;
      Predicate<ItemStack> lambdaLocal4 = var10000;
      return MioType1253.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(lambdaLocal4, var5);
   }

   private int m$$WJo1vFFRvBQTIDoD76lwq8JRi5CHAWFdHVJvIvHeGOKP5Yfm4h4pNyd27yRnYaVNWBEE3Eqo5LqmVdrtouUBe65tMLW7j0WMQ(int var1) {
      for (int var2 = (int)(-15490088L ^ var1 >>> 8); var2 < (-1819713317 + (~var1 & protectionSeed) ^ var1 >>> 3) - -2013103308; var2++) {
         if (var2 != 0 && var2 != 1) {
            ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            Vec3d var5 = ((Entity)var4).getEntityPos();
            BlockPos var10000 = BlockPos.ofFloored((Position)var5);
            byte var9 = 0;
            int var8 = var2;
            byte var7 = 0;
            BlockPos var6 = var10000;
            BlockPos var3 = var6.add(var7, var8, var9);
            BlockPos var11 = var3;
            ClientWorld var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            BlockState var16 = ((World)var10).getBlockState(var11);
            BlockPos var14 = var3;
            ClientWorld var13 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            BlockState var12 = var16;
            VoxelShape var15 = ((AbstractBlockState)var12).getCollisionShape((BlockView)var13, var14);
            if (var15.isEmpty()) {
               return var2;
            }
         }
      }

      return 1949136232 - (1577017650 | var1) ^ var1 >>> 1;
   }

   private boolean m$$6D2cpufuyZd8bq3MdYyEeEUPfz5UkdGF1EEKNltk96gQaoz9FoZ8oKHdn0HKp2dPssoEtxkhJf9qDbBfrB3TJpYw0aJaRlY3f(BlockPos var1, int var2) {
      MioType0042 var6 = this.m$$aPke4rVTWPAQMEw8EjixpgONZtEjYBSBDAheVReOPzkZ11MYr7kNj3td7a4XJIQoxQevGJSqleD2yA5Y66N0NrN7deq1O795E;
      Boolean var7 = (Boolean)var6.getValue();
      if (!var7) {
         return false;
      }

      this.m$$PGoRJdTlTXBZEoD1rXFTa6Z4hN3vPVA9IYnqwrW7viBu5FgtMZ7t1FKkYJN7NpGuYZ7kk1F1MvYZUD8jEV8Z0uRdMAa3MLgUA = null;
      byte var9 = 0;
      BlockPos var8 = var1;
      Entity var3 = MioType1431.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var8, var9);
      ClientPlayerEntity var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ItemStack var4 = ((LivingEntity)var10).getMainHandStack();
      BlockPos var12 = var1;
      ClientWorld var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockState var5 = ((World)var11).getBlockState(var12);
      BlockState var13 = var5;
      if (!((AbstractBlockState)var13).isReplaceable()) {
         boolean var16 = true;
         BlockState var15 = var5;
         ItemStack var14 = var4;
         double var10000 = MioType1312.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var14, var15, var16);
         long var17 = 4607182418800017408L;
         if (var10000 >= 1.0) {
            Direction var21 = Direction.UP;
            BlockPos var20 = var1;
            Action var19 = Action.START_DESTROY_BLOCK;
            MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var19, var20, var21);
            Direction var24 = Direction.UP;
            BlockPos var23 = var1;
            Action var22 = Action.STOP_DESTROY_BLOCK;
            MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var22, var23, var24);
            int var27 = (823566156 + (var2 & 3) ^ 512) - (var2 & 65536) ^ 0;
            BlockPos var26 = var1;
            MioType0406 var25 = MioClient.m$$FJxmcmkBHpodLdRLCa4VqVbos8mkceZMCATI7nANyaBhe0eiwx8qWP69CybjbkUqevo1gzz1x5Ex01RQ4npWc4ONc1iRWER7b;
            var25.m$$kfRAF9Ou0CAfZton5JWmLOyhJeKUK5IDJ2mvYR4SJsbk9b27WyVNTIYiXU0T9KOy75lz8KaF0cRqVuv3ZHyawIM3e5g28AP06(var26, var27);
            this.m$$PGoRJdTlTXBZEoD1rXFTa6Z4hN3vPVA9IYnqwrW7viBu5FgtMZ7t1FKkYJN7NpGuYZ7kk1F1MvYZUD8jEV8Z0uRdMAa3MLgUA = var1;
            return this.m$$PGoRJdTlTXBZEoD1rXFTa6Z4hN3vPVA9IYnqwrW7viBu5FgtMZ7t1FKkYJN7NpGuYZ7kk1F1MvYZUD8jEV8Z0uRdMAa3MLgUA != null;
         }
      }

      if (var3 != null) {
         Entity var28 = var3;
         this.m$$PGoRJdTlTXBZEoD1rXFTa6Z4hN3vPVA9IYnqwrW7viBu5FgtMZ7t1FKkYJN7NpGuYZ7kk1F1MvYZUD8jEV8Z0uRdMAa3MLgUA = var28.getBlockPos();
      }

      return this.m$$PGoRJdTlTXBZEoD1rXFTa6Z4hN3vPVA9IYnqwrW7viBu5FgtMZ7t1FKkYJN7NpGuYZ7kk1F1MvYZUD8jEV8Z0uRdMAa3MLgUA != null;
   }

   private boolean m$$cu58nUKM9VceGQB7nT6dSEOjV66ky9rBp3zsl8fIqose9C6Cjd9CGefjvyWLeZIjSWTGv91uX9C9kv51Q3C1tU1WAkPuDt8oB(BlockPos var1, int var2) {
      ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ItemStack var3 = ((LivingEntity)var6).getMainHandStack();
      ClientWorld var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      Box var10002 = new Box(var1);
      Predicate<PlayerEntity> lambdaLocal10 = var0 -> var0
         != m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Box var9 = var10002;
      Class<PlayerEntity> var8 = PlayerEntity.class;
      ClientWorld var7 = var10000;
      List var11 = ((EntityView)var7).getEntitiesByClass(var8, var9, lambdaLocal10);
      if (!var11.isEmpty()) {
         return false;
      }

      ClientPlayerEntity var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (!((Entity)var12).isOnGround()) {
         return false;
      }

      BlockPos var14 = var1;
      ClientWorld var13 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockState var4 = ((World)var13).getBlockState(var14);
      BlockState var15 = var4;
      boolean var5 = ((AbstractBlockState)var15).isReplaceable();
      MioType0042 var16 = this.m$$aPke4rVTWPAQMEw8EjixpgONZtEjYBSBDAheVReOPzkZ11MYr7kNj3td7a4XJIQoxQevGJSqleD2yA5Y66N0NrN7deq1O795E;
      Boolean var17 = (Boolean)var16.getValue();
      if (var17) {
         boolean var20 = true;
         BlockState var19 = var4;
         ItemStack var18 = var3;
         double var26 = MioType1312.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var18, var19, var20);
         long var21 = 4607182418800017408L;
         if (var26 >= 1.0) {
            var5 = true;
         }
      }

      if (var5) {
         BlockState var23 = var4;
         if (!((AbstractBlockState)var23).isLiquid()) {
            int var25 = (int)(-383887059L ^ var2 >>> 8);
            BlockPos var24 = var1;
            return MioType1431.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(var24, var25) != null;
         }
      }

      return false;
   }

   private Iterable m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(Collection var1, int var2) {
      ArrayList var3;
      label43: {
         var3 = new ArrayList(var1);
         MioType0042 var11 = this.m$$nhumeVWsNDIg7AAYQiQeVJEeHBwvsJ16nc8FB0LSoaX846KlMK0aAvhwHYkgzn3Cuv3yIQ7lZ0wiALuTCd3f1DPN0fMB2O2RV;
         Boolean var12 = (Boolean)var11.getValue();
         if (var12) {
            MioType0042 var13 = this.m$$klti2VjrxF1DYoXROQaVRMq13Z6EIYAPciyqftFrx3wEeS62M9hTUKcFKU0nJOSpkypwVttsxcFEBn1YZ49veRGNEyRet9jE3;
            Boolean var14 = (Boolean)var13.getValue();
            if (!var14) {
               break label43;
            }
         }

         BlockPos var4 = null;
         long var15 = 4651998512748167168L;
         double var5 = 999.0;
         Collection var17 = var1;
         Iterator var7 = var17.iterator();

         while (true) {
            Iterator var18 = var7;
            if (!var18.hasNext()) {
               ArrayList var24 = var3;
               var24.clear();
               BlockPos var26 = var4;
               ArrayList var25 = var3;
               var25.add(var26);
               break;
            }

            Iterator var19 = var7;
            BlockPos var8 = (BlockPos)var19.next();
            ClientPlayerEntity var20 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            Vec3d var10000 = ((Entity)var20).getEntityPos();
            BlockPos var21 = var8;
            Vec3d var23 = var21.toCenterPos();
            Vec3d var22 = var10000;
            double var9 = var22.squaredDistanceTo(var23);
            if (var9 < var5) {
               var4 = var8;
               var5 = var9;
            }
         }
      }

      MioType0042 var27 = this.m$$FGXekyqKEMxPNffTK4GSP4ASTfxhTba8EawdSosaRfpzEvDckojCKXomFBSWLJffUlcjvLzgx2edSNvMMZG55RD9Rj4iMZc1B;
      Boolean var28 = (Boolean)var27.getValue();
      if (var28) {
         int var30 = ((-1947304000 + var2 >>> 15 | -1947304000 + var2 << 17) ^ var2 >>> 4) - protectionSeed;
         MioType0042 var29 = this.m$$FGXekyqKEMxPNffTK4GSP4ASTfxhTba8EawdSosaRfpzEvDckojCKXomFBSWLJffUlcjvLzgx2edSNvMMZG55RD9Rj4iMZc1B;
         if (var29.m$$rrTPq1eGmebRz98bzMCPuSQhegHU6GLBJiQMRWHT5yBQdYezkuIfrCOgxhUVrAEIiYIlNLzOLYUNngRE4YbegmllGwEGofX4J(var30)) {
            ArrayList var39 = new ArrayList();
            ArrayList var31 = var3;
            Iterator var40 = var31.iterator();

            while (true) {
               Iterator var32 = var40;
               if (!var32.hasNext()) {
                  ArrayList var38 = var39;
                  ArrayList var37 = var3;
                  var37.addAll(var38);
                  break;
               }

               Iterator var33 = var40;
               BlockPos var6 = (BlockPos)var33.next();
               BlockPos var34 = var6;
               BlockPos var36 = var34.up();
               ArrayList var35 = var39;
               var35.add(var36);
            }
         }
      }

      return var3;
   }

   private boolean m$$ldRILZm6Ztco16WsU8DZLLM68cpShKoVIMF0xaRrQnTWyQLKkjVMx4euuN64kdfv6VTz25YrrLz3fMUSK6lzQRBx8oHJiMfBJ(int var1) {
      MioType0042 var2 = this.m$$9jpDwi9eRROP4wRLQlUoT8qE4x098VxWM6TWAdupC1S4qqNdXGy34CTyMsNzIIZEIUo1qkyzbfPsmTbqFyhZBxq010rqTZSDR;
      Set var10000 = (Set)var2.getValue();
      Block var4 = Blocks.COBWEB;
      Set var3 = var10000;
      if (var3.contains(var4)) {
         MioType0042 var5 = this.m$$ezTHtMeBJASqvzB0wPKcgRgzSDVX0TSJyo4TxGQByd2ZzfHrHSmHAipqhBXCMl7sVOfdLNLis5hV1QBEOe0ZpZbo1Bimj62sI;
         if (var5.getValue() == MioEnum1089.WHITELIST) {
            return true;
         }
      }

      return false;
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      Iterable var1, int var2, int var3, MioType1253.MioType1254 var4
   ) {
      MioType1253.MioType1254 var18 = var4;
      ItemStack var10001 = var18.m$$KN3KLxV2FoDnDIC0sgcn6chnVfM0OhazlrsBRb4hrvOL1EPFXtafmL6qnVXJ912ha73U313lmrA0HwUX8DHXx9AIM1UDvLNxV();
      int var21 = 2051518978;
      ItemStack var20 = var10001;
      SelfFillModule var19 = this;
      boolean var5 = var19.m$$jtBtLsnn1ifZ2fpjP6N0dVazrQT5w4mZffHQFmSVlkyKl8SiDG2tPYVxSGs2yyIyWrCkxxu4yETlADJnQikRqVOn1WIEMIpjb(var20, var21);
      boolean var6 = true;
      Iterable var22 = var1;
      Iterator var7 = var22.iterator();

      while (true) {
         Iterator var23 = var7;
         if (!var23.hasNext()) {
            if (!var5) {
               var6 = true;
            }

            if (!var6) {
               return;
            }

            MioType1253.MioType1254 var30 = var4;
            MioType1253.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var30);
            ClientPlayerEntity var31 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            Vec3d var83 = ((Entity)var31).getEntityPos();
            if (var5) {
               MioType0042 var32 = this.m$$WZ2c5yQU1V1EjOhPIADGP5voPAZbPbrYuLMGRzRL8WMkSjARcn22WJrDAXNkY3YRLJiQVowpJmfrFoPW68yHCXTCVuKzSqk0T;

               for (double var11 : ((SelfFillModule.MioEnum1207)var32.getValue()).m$$j4r5XSHF3FBLs2N3u8U6B7oBgXPEbAGpu2q8xZZTN7Wyab3c6qtH6G0fASbJ0Bd6uCsym6ThPc7B9DcKLeirS4WsAW9MVSru7) {
                  ClientPlayerEntity var33 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  double var10002 = ((Entity)var33).getX();
                  ClientPlayerEntity var34 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  double var10003 = ((Entity)var34).getY() + var11;
                  ClientPlayerEntity var35 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  var83 = new Vec3d(var10002, var10003, ((Entity)var35).getZ());
                  double var89 = var83.x;
                  double var91 = var83.y;
                  var10002 = var83.z;
                  ClientPlayerEntity var36 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  float var95 = ((Entity)var36).getYaw();
                  float var10004 = MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl;
                  boolean var45 = false;
                  float var44 = var10004;
                  float var43 = var95;
                  double var41 = var10002;
                  double var39 = var91;
                  double var37 = var89;
                  MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                     var37, var39, var41, var43, var44, var45
                  );
               }
            }

            ClientPlayerEntity var46 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            Box var85 = ((Entity)var46).getBoundingBox();
            Box var47 = var85;
            double var87 = var47.getLengthX();
            Box var48 = var85;
            double var88 = var48.getLengthY();
            Box var49 = var85;
            double var13 = var49.getLengthZ();
            ClientPlayerEntity var90 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            double var96 = -var87;
            long var50 = 4611686018427387904L;
            var96 /= 2.0;
            double var10005 = -var88;
            long var52 = 4611686018427387904L;
            double var10006 = var87 / 2.0;
            long var54 = 4611686018427387904L;
            Box var92 = new Box(var96, 0.0, var10005, var10006, var88, var13 / 2.0);
            Vec3d var57 = var83;
            Box var56 = var92;
            Box var59 = var56.offset(var57);
            ClientPlayerEntity var58 = var90;
            ((Entity)var58).setBoundingBox(var59);
            Iterable var60 = var1;
            Iterator var15 = var60.iterator();

            while (true) {
               Iterator var61 = var15;
               if (!var61.hasNext()) {
                  Box var76 = var85;
                  ClientPlayerEntity var75 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  ((Entity)var75).setBoundingBox(var76);
                  if (var5) {
                     double var93 = var2;
                     int var80 = -647153900;
                     double var78 = var93;
                     SelfFillModule var77 = this;
                     var77.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(var78, var80);
                  }

                  MioType1253.MioType1254 var82 = var4;
                  int var81 = var3;
                  MioType1253.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var81, var82);
                  this.m$$fQ6PnOqPht6ErlZARhjATOb4aCgANwA2vY11yVMDSkr2kMs4tUVEDvAkJBABEFGjmaWtX3u3j8SuxMoIlmdaUx7opnDMh6VZ6 = true;
                  return;
               }

               Iterator var62 = var15;
               BlockPos var16 = (BlockPos)var62.next();
               int var64 = -377772978;
               BlockPos var63 = var16;
               Direction var17 = MioType1431.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(var63, var64);
               MioType0042 var65 = this.m$$WZ2c5yQU1V1EjOhPIADGP5voPAZbPbrYuLMGRzRL8WMkSjARcn22WJrDAXNkY3YRLJiQVowpJmfrFoPW68yHCXTCVuKzSqk0T;
               if (var65.getValue() == SelfFillModule.MioEnum1207.NO_LAG) {
                  Hand var70 = Hand.MAIN_HAND;
                  boolean var69 = false;
                  Direction var68 = var17;
                  Object var67 = null;
                  BlockPos var66 = var16;
                  MioType1431.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                     var66, (Vec3d)var67, var68, var69, var70
                  );
               } else {
                  Hand var74 = Hand.MAIN_HAND;
                  boolean var73 = false;
                  Direction var72 = var17;
                  BlockPos var71 = var16;
                  MioType1431.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var71, var72, var73, var74);
               }
            }
         }

         Iterator var24 = var7;
         BlockPos var8 = (BlockPos)var24.next();

         for (int var9 = 1; var9 < 3; var9++) {
            ClientWorld var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            int var26 = var9;
            BlockPos var25 = var8;
            BlockPos var28 = var25.up(var26);
            ClientWorld var27 = var10000;
            BlockState var29 = ((World)var27).getBlockState(var28);
            if (!((AbstractBlockState)var29).isReplaceable()) {
               var6 = false;
               break;
            }
         }
      }
   }

   private boolean m$$jtBtLsnn1ifZ2fpjP6N0dVazrQT5w4mZffHQFmSVlkyKl8SiDG2tPYVxSGs2yyIyWrCkxxu4yETlADJnQikRqVOn1WIEMIpjb(ItemStack var1, int var2) {
      ItemStack var5 = var1;
      if (var5.getItem() instanceof BlockItem var3) {
         BlockItem var6 = var3;
         if (((MioContract1964)var6.getBlock()).isCollidable()) {
            return true;
         }
      }

      return false;
   }

   private void m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(double var1, int var3) {
      MioType0042 var4 = this.m$$WZ2c5yQU1V1EjOhPIADGP5voPAZbPbrYuLMGRzRL8WMkSjARcn22WJrDAXNkY3YRLJiQVowpJmfrFoPW68yHCXTCVuKzSqk0T;
      if (var4.getValue() == SelfFillModule.MioEnum1207.NO_LAG) {
         ClientPlayerEntity var5;
         ClientPlayerEntity var63 = var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         double var67 = ((Entity)var5).getX();
         ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         double var70 = ((Entity)var6).getY();
         long var7 = 4607182418800017408L;
         var70 += 1.0;
         ClientPlayerEntity var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         double var15 = ((Entity)var9).getZ();
         double var13 = var70;
         double var11 = var67;
         ClientPlayerEntity var10 = var63;
         ((Entity)var10).setPosition(var11, var13, var15);
         boolean var18 = true;
         ClientPlayerEntity var17 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         ((Entity)var17).setOnGround(var18);
      } else {
         MioType0042 var19 = this.m$$WZ2c5yQU1V1EjOhPIADGP5voPAZbPbrYuLMGRzRL8WMkSjARcn22WJrDAXNkY3YRLJiQVowpJmfrFoPW68yHCXTCVuKzSqk0T;
         if (var19.getValue() == SelfFillModule.MioEnum1207.PACKET_SHIFT) {
            ClientPlayerEntity var20 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            double var61 = ((Entity)var20).getX();
            ClientPlayerEntity var21 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            double var64 = ((Entity)var21).getY();
            long var22 = 4607857958744122982L;
            var64 += 1.15;
            ClientPlayerEntity var24 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            double var68 = ((Entity)var24).getZ();
            ClientPlayerEntity var25 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            float var72 = ((Entity)var25).getYaw();
            float var74 = MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl;
            boolean var34 = false;
            float var33 = var74;
            float var32 = var72;
            double var30 = var68;
            double var28 = var64;
            double var26 = var61;
            MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var26, var28, var30, var32, var33, var34
            );
            ClientPlayerEntity var35 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            var61 = ((Entity)var35).getX();
            ClientPlayerEntity var36 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            var64 = ((Entity)var36).getY();
            ClientPlayerEntity var37 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            var68 = ((Entity)var37).getZ();
            ClientPlayerEntity var38 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            var72 = ((Entity)var38).getYaw();
            var74 = MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl;
            boolean var47 = false;
            float var46 = var74;
            float var45 = var72;
            double var43 = var68;
            double var41 = var64;
            double var39 = var61;
            MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var39, var41, var43, var45, var46, var47
            );
         } else {
            ClientPlayerEntity var48 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            double var10000 = ((Entity)var48).getX();
            ClientPlayerEntity var49 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            double var10001 = ((Entity)var49).getY() + var1;
            ClientPlayerEntity var50 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            double var10002 = ((Entity)var50).getZ();
            ClientPlayerEntity var51 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            float var10003 = ((Entity)var51).getYaw();
            float var10004 = MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl;
            boolean var60 = false;
            float var59 = var10004;
            float var58 = var10003;
            double var56 = var10002;
            double var54 = var10001;
            double var52 = var10000;
            MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var52, var54, var56, var58, var59, var60
            );
         }
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u00cc\u00f3\u00cc\u00d1>\u00f9%\u0017",
         "\u00c2z\u0004\u00e6\u00d3\u0097",
         "\u00e9\rj\u00c5?\u00e9\u0011\u00c6\u00b7\u009aT\u009b\u00c22\u00da\u00af'\u00d2",
         "\u00c1W\u0003hHq\u00e0@Wy\u0001\u00aaD\u00df\u00c0\u00ba\u009a\u00be/\u00f1\u0091t\u0005D\u00d9\u00a9\u00f3\u00855\u0093\u0004\u00cb\u00c88\u009b\u00ee\u0015\u00b5\u00815\u00c2\u00ed{M\u0094\u00f9\u00d9\u00a9\u00dc\u00der\u008f\u0003\u00e0F\u0089\u009e\u009d"
      };
      e = var0;
      String[] var1 = new String[4];
      f = var1;
      long[] var2 = new long[]{
         -1193705461052689758L,
         5041582248561464660L,
         -267916531810442447L,
         8938402998334811418L,
         -7531512475172270021L,
         3139166286397719243L,
         6297656025539890588L,
         -4088065206999200822L,
         8872853682725054185L,
         2996726126557425549L,
         7622199577819123630L,
         -4111953896444003343L,
         -2700114620314897085L,
         -6084714759522439369L,
         4228264950407269855L,
         -3542463011042536166L,
         -4724759177221721688L,
         -9126576898097617702L,
         -6023103379331750803L,
         456441254208338925L,
         -7478777490780862190L,
         5450353320222025174L,
         6180272060137736499L,
         5729884432789122820L,
         6377201521010986439L,
         -4140510052662284974L,
         -4650105621049348552L,
         7047257630715494974L,
         -7036869560953139265L,
         1508769462968239015L,
         -4314801756023783411L,
         8279595826738810307L,
         -2365802578547255440L,
         -5180753317542000460L,
         818697007603355188L,
         -339758413316064400L,
         -2650623297109314085L,
         1296145666063287761L,
         -8614216873661909707L,
         2927852425783074079L,
         8817468700427201251L,
         2094742867037713214L,
         3289597309291553744L,
         -1193895926963301930L,
         7320775278928070219L,
         -7850097678821808252L,
         -3905613169334031185L,
         -8647483451860366571L,
         6989580596669117580L,
         -6334665175609657001L,
         -2820281129385446281L,
         -7096297209087677302L,
         -590752236343982781L,
         -2289297509871115835L,
         -8075542857732124782L,
         5369372958431596293L,
         5975592388148561356L,
         -602577759976042874L,
         4366833033651588770L,
         -7227547215007311978L,
         6948028193317291119L,
         4352308147632546552L,
         -9148872188190834904L
      };
      g = var2;
      Integer[] var3 = new Integer[63];
      h = var3;
      long[] var4 = new long[]{
         6544602105246390971L,
         4103391264184019481L,
         4975062343319232021L,
         2363257058828074251L,
         4041098277553131495L,
         3307291375195531485L,
         6230270306742096183L,
         6081547544703633943L,
         -6040652859282203321L,
         1194691395225402444L,
         7513013449329060464L,
         -3430593916790077380L,
         7143564053912954107L,
         467376607157959746L,
         189692652056958200L,
         5358613044955767255L,
         7885999406613089417L,
         2317788936550883195L,
         3120443963813227382L,
         1528623696523546886L,
         4557165605367326583L,
         6502521427079402185L
      };
      i = var4;
      Long[] var5 = new Long[22];
      j = var5;
      Object[] var6 = new Object[]{
         "3+Y\u0003Mc3+N_Al)`NAAy.\u0011\u001a\u0019\u0016",
         "8tRR.P8tE\u000e\"_\"?E\u0010\"J%N\u0014Hp",
         "aX\u001d(XzaX\ntTu{\u0013\njT`|bX6\u0004+=",
         "aY*LQ5aY=\u0010]:{\u0012=\u000e]/|clU\fd",
         "@\u0012\u001b\u0017\u000euN\u001b\\\u001f\tn\u0003\u001a\u0011^\u0014uz\u0016B\u001f\u0004\"\u001c\u001fC-1-C'a\u000e\u0012[oGQ\u0003\u0010V\u0015\u0005F\f\u000b\u007fD?\u0004\n\u000e)a5b\u0018.t\u001cNSIVPD\u0004e;0v~\u000eo\t\u0017HC\u0015x\u001d\n{tF\u0006B?-\u001b9sK?+t\u0006`6\u001dhE:@\u000e\u0012N\u0019\u0015\u0007\u001c_",
         "iF\u0003KhHiF\u0014\u0017dGs\r\u0014\tdRt|EP<\u0017",
         "n[uC\u001b6eTd\fq5qXoG",
         long.class,
         double.class,
         "_\fP\u0005r\u0019T\u0003AJ\u001e\u001aZ\u0001C\u00052",
         boolean.class,
         "\u000b\u0007!+.|\u0005\u000ef#)gH\u000f+b/^3(7\u0007\u0011[27uu\u000e+<\nE*\r_\f\n`r#YV/C\b\"'R\nG\f\u007fF\u0001\u0012[?v^<,= #\"<P]5\r[P\u000b7t\u001eI\"/e22v\u000e5U\u0012)c2\u0003Gu=`\u0004Va+\u000bF\u0013Vz\u000f\u000f[\r\u0000H/&",
         int.class,
         "q\u0001\u001c*\u000f]\u007f\b[\"\bF2\t\u0016c\tv**\u000016[SVb -gf\tQ\b\u0015dx\u0006hw#\n~\"gt7f$4u&\r_f\rz\u001e\"yR\u0015}r\"yR\u001e\u0005#\u0002\u0005-Vp\u0012^VP ]&\u001ceZ-^~\u0016\u0003f\u0011X#4}P\u001ep\u0011\u0012ZQ\u0003\u0007\u001d\"f%\u0017a20",
         "6_$^V!8VcVQ:uW.\u0017~\u001eh\u000bHuW,\t\u0002Dv\u000f-5ms[Q}.\u0003~\u007fh-\u0017Vha[\"nRA\u0005E\u00005VnK\u000b\u001a\u0018UhA\nx\u0010UrWQ%\u0013wDaQ;c\u000f{Tu{8q=c\n~*i=y|>c{erm=\u0003NgpZzlV2eg",
         void.class,
         "\u001dP6(K<\u0013Yq L'^X<a\u0012\u0004>ol\u001f\u001125_!2\u0011jB\u0007p.n)\u001aEL\u000bt<CpP\u0002j#\u0002Rk\u000bQ:\txT&K\u001e*Es0x=H](6\u0016;4Y*\u0014C\u0006\u0004a^qc8?V|5da*f@\u0000z\u00039m!\u0003k\u0018?\r.\"S+\u001dZ\u007f\fF",
         "s\r+eW\u001bx\u0002:*6\u0015s\t>p",
         "T=\f?\u007f>T=\u001bcs1Nv\u001b}s$I\u0007I&&`",
         ".z\u0005U6P.z\u0012\t:_41\u0012\u0017:J3@CIo\u0001",
         "jgZU%\u001adn\u001d]\"\u0001)oP\u001c(D2`&S{7~W\u0013O\u001d9lJ\u0010\\;/5D\u001eY-:kv\u0013`8\u0007Wz\"\u000b><ux9@(\u0004cqGu=%?OEy.\u0001VT\rT|CTVA^\u001d\u0019qj L&\u00021h\u0005\t\u0014A0H\u0001{\u0019-e{\u0011K\u00199AL6P\u0014",
         "\u001a\u001b\u0013lPa\u001a\u001b\u00040\\n\u0000P\u0004.\\{\u0007!Vu\u00041",
         ":lo3>`:lxo2o 'xq2z'V**j;",
         "}j0\u0019\"1}j'E.>g!'[.+`Pv\u0001wh",
         "6R9C@06R.\u001fL?,\u0019.\u0001L*+h|T\u001fk",
         "\u001f7&\f\u0012k\u001f71P\u001ed\u0005|1N\u001eq\u0002\r`\u0011L:",
         "FM-Mv6FM:\u0011z9\\\u0006:\u000fz,[wkU.",
         "\tX,\u00116d\tX;M:k\u0013\u0013;S:~\u0014bn\fc",
         "JLxO?/JLo\u00133 P\u0007o\r35Wv>Rer",
         "%2y(\u0019\u0015+;> \u001e\u000ef:sa59?\u00122);L\u0007:\u0012v\u001c='3\u0006#>B~\u00103.\t+:` 1E\u0014*$?\u00139?\u000611\u000225\n`\"/25\u0010\u00130/\u0011);6\u0003\u00021-\r >}=3\u00195<\u0004:Mz0?\u0013F#<\u0007\u001d)\u0017\u001c|\u0002`\b<\u001f\u001cn\u0012\b1",
         "\u00145\u001cC\"W\u001a<[K%LW=\u0016\n\u0011`1\u0003g]9\r5\u001c@\u0018\u0011T(\u0002\\\u0019\u001e|#\u0011D\u001d=P#)s]{\u007f3dvW\f[\u001f'uW/h\f\u001c\nt\u001ab#\u001e\nhxnA\u0019b\u001dxz\u0003&\u000bE\b`>\u0004cMyb\u000b\u001ejG(H\u0000\nuJ/O4 S_!H7\u0016^C\u0012",
         float.class,
         "qPKY?~\u007fY\fQ8e2XA\u0010?[/^\u0000}\u001cAZx6C\u0007H/[-Z2tI[\u0003_$S,Y\u001czgiwd&N\u0010#/V![$&Kc\u0004N4txM0P\u0006#z\u0005/w\u0018Wf\u0003']#Gyg#~,#Yx4ag!QP6GePMC\u0017\\\u0002&t\u0005\u0017A\u000e",
         "wh/h\u0015,i`5'],sj-`T73Y+l_0~h-l",
         "s\bA\u001d\f\u0016}\u0001\u0006\u0015\u000b\r0\u0000KT\f3-\u0006\n9/)X <\u00074 -\u0003'\u001e\u0001\u001cK\u0003\t\u001b\u0017;.\u0001\u0016>T\u0001u<,\n#K-\u000e+\u001f\u0017NI;\u000e\n\u0007\u001cz\u0015:\u00145Kx]%3+?d[-\u0019\u0010/{?):\u001fK[ >%TIS\b<\u0003V8O\u001b\u001d\u00181Nv]\u001d\u0005=]sIK$- }7Z\u001e1\u0017w\u0005\u0004\u0011\r\u0010k+6!\b=l9\tD\u0000\f,),!\u0011=p\u001d\u000e\u0000\u00128]\n\"\u0001V\u0010j\u00185@\u0010Hi\u000e5I2\u0014S.6:U*jZ\u001a\u00192\u001b{\"<\t4!O?\u0002>\u0006\u0012D\u001e\"\u001f4\rM\u000b\u0019\u0003RNP/\u0006=",
         "_\u0004sgn Q\r4oi;\u001c\fy.o\rs%?G~~\u0002Q\u001b[m6t\f\u0004@M\u001cCXh`c*pYiAL6G\n\r_1yV\u000b4:_5}\u0000\u0007GA5gW'Hm>y3*z??\u0000*%>^yD+;xT?\u0003\u0010.y}\u0007x6o]bw]Y:OD AX8FW",
         "\b=\u0013|\u0014>\u00165\t3y$\u000e0\u0000~N\"\r2",
         "|u\u0014/h\u000fwz\u0005`\u000f\u0017sf\u0003,*\u0006",
         "|g^N6ZwhO\u0001[Zwu[",
         "\b^{O);\b^l\u0013%4\u0012\u0015l\r%!\u0015d=R|",
         "4\r:\u001c\f\u0019*\u0005 Sn\u0005-\u0018",
         "=\u0019\u0015UF\u001f3\u0010R]A\u0004~\u0011\u001f\u001c@\u0007(\u000b\u0003\b\u001d*;4HVj\u0000(\u0010M@\u001b\u0002$DX{a?*=~q[53\u0010]AV\u0012\u0012\u001ec\u000fFA3\u0013TRL\u001e!LV}mAb\u0011zTk\u001ea\u0017}\fd\u0011\u0000\u0012NK]\u0007\u001f4yzD:1)\u000bL\u001d8aEI]U'(\u0006Pt\\",
         "5\ta)b\u00105\tvun\u001f/Bvkn\n(3'4:I",
         "A6S21RO?\u0014:6I\u0002>Y{3Vk`L*\u0012R\u001e<O,\u0011QH\u001a\u001336[a<0\n\u0010i\u0014?6\u0017`{[2,\u00144~\u0014#5i\u0013QV\u001a7\u001c\u001aVa\u0015\u000ef\fLY 39\u001eTJe\u00145\u000fg\u001a%\u0010)/ST:<2)Sv\"\u0013\u0017\u000bsNg\f&+j~;\u001c\f\u001f",
         "V\u0014\u000bO0FX\u001dLG7]\u0015\u001c\u0001\u0006\u001c]v>Cf\u001a~x!wQ\u0011jX%\u007f\u0016\u0017Yl\u0014\u001ci\u001ak_BAZ\rFm\u0002Ok\u001f\\~)TW#Di\u001cWt\u0010x]BOTi\u0011z tl\u0015j\u007f#re \u001fm@M{\u0014}U\u0002\u0016E*Bv\u0007u\u00153\u0010wB\u001cI;x\u007f\u001dDD-",
         "L\u0002\u007fa&mL\u0002h=*bVIh#*wQ8:}r3",
         "FR<l\"#FR+0.,\\\u0019+..9[hzz{|\fT$#<9w\u0005pvx",
         "R\u0002\u001bYGeL\n\u0001\u0016:uL",
         " rfqO;>z|>(:/aqd\u000e<",
         "dX7#esdX \u007fi|~\u0013 aiiybr?>\"",
         "\u0007'm#\u0005\f\t.*+\u0002\u0017D/gj\u001e5\u0010.r68&\u001d%w _\u0001$ts;4:\u001c3w!-SYz3\u0004+\u0012&4\u0007~[4\u001d\u0003\u0006\"\u001d*(\bz<\u001b\u0006\u0003\u001a; '\t\u00033{\u001f8P\u00071t+&\u000f'v$\u0019\u0007\f\u0000\u0010')\u001a\u0007[)\u0012\u000b<1\\p\u0007~5Z\u001d\r*\u0018\u0018",
         "J\u0006%1>4T\u000e?~c5R\u00022=>\u0012T\u001561}",
         "a4\rdX%a4\u001a8T*{\u007f\u001a&T?|\u000eK\u007f\u0003}",
         "\u001clJ\u000f+y\u0017c[@Va\u0004dR\t",
         "*'\u0004\u00181 *'\u0013D=/0l\u0013Z=:7\u001dE\u0004iy",
         "\u00167=-^l\u0018>z%YwU?7do5\u0012%b\u0017`[\u0015ap\f\u0006Y*`k+m0\"\u001a!\u0016\u0003Z,bW0\u007fL\u0017fy.@T<\u0000e2QU\u0017\u001af\baAB\u001c')av9\u0004#\nx7\u00175b\u0007X1!! &OLI! 5Od\u0002f_1[K\t\u001dx\u0017qkJ<_$z",
         "S/\u0014vfGS/\u0003*jHId\u00034j]N\u0015Wl=\u0017",
         "c\u0007\u001d,qJm\u000eZ$vQ \u000f\u0017e@\u0013g\u0015B\u0016O}`QP\r)\u007f_PK*B\u0016W*\u0001\u0017,|YRw1PjbVY/orI0E3~sb*F\tNg7,\u0007(NPL4\u0003\u000bW\u0011b\u0005B\u0006w\u0017T\u0011\u0000'`j<\u0011\u00004`BwV\u007f0tm|-X\u0016^M?\f\u007f%U\u0001cF\u0017\u0015P|m8\u0006/LKg\nX pL{$j\u0010ua|6Uu}P<&p\u0010la`\u0012R1odM\u0005~0+Lz\u0017iqm\u0014y\u0001ixOHC!j\u000b(vzUF(OGk-`8I}_0^\u000f{NT\u0011~.IQ]\u0004E2/\u0012@ Z\f",
         "8K\u001fK\u0015\\6BXC\u0012G{C\u0015\u0002&{g\u001eVq\u0016W-[Se3Eag\u0000\u0012-x\f\u001cbS\u001bv9\u001aSKL\u0000%b\tv\u001e^?`gL=K;O`m8IcIZG-x\u0007hd\u001e\u0017G\u001bdp\u00150A;j^A6t\rhHm\u0014w&D\u007fW\u0004q a^M4p1g\b\u0013/",
         "YJs`KDWC4hL_\u001aBy)o\u001eNi\u0015Z\u0012yc`*kfgZ\u001addml{\u001b\u001fTZ~w\u00183im\u0018L\u001a-jFL\rB\u0019Eoo\\L\u001f|r\u0019|A.|XMQzie\u0015avX\nkJq\u0007N\u0012?vh\u0001L<NgFyZ\u0019Nl\u0012^A\u0015aTbeg\u000bfg",
         "XR",
         "\u001dkOsQb\u0013b\b{Vy^cE:@8!FUR\u000be\u001ek\u0018'Ih!i5lRZ?w\u0005TvF\u0007E\"NrD\u0017[\u0018&hD>F%nR<)BQL\u000f\\\t\\\bj}W\u0011<8ou^ID5-\u0000a@g\fj\f{\u0002cS,|a?l5g\u0001c1Z4/R~\u0015:%YK",
         "S#",
         "\"Do0\u0001R,M(8\u0006IaLey$y<n1\u0019\u000fJ;U\r\u000bPz\u0006{2\u0017'{\u007f[1\u0005)\n<d\u0011\r[R'p':\u0005\u000b\nv93=Y\u001am\u00194!L\u001dB-\n\u0019v9B5%\u0011J|\u0015,:\\_v\u00127\u0019\u001fH9h\nn\u0019n;C/5^n\u001aG\u0019\u001a\f^>\u0014\u0002n'",
         "EOIv4WN@X9HNA@^uv^",
         "[zsir0Us4au+\u0018ry X\u0013bY,0#\bTU5q(<~O\u001fTC\u0019GY$6i\t\u0001o:OQnPJ%SU3O.0hO\ng\\\u001aHw\u0006lgighoPf$R\u007f\u0014`I)w(\u0018Oj\u001bNR(@{6TL,xU9`h\u0016z~)7C3SJ%4*",
         ":FKo:\":F\\36- \r\\-68'|\u000ergr",
         "Tk; dlMj<$U`\u001d,$^nf\\A\u0007D\u001b@j\u007f\u001cMncqf)q\bc_c?Vma@F|l6\\zr\u000b&nn}g?#\n[Xr/q9ull\u001d&;=sK\u0003R';{a8B8_\u007fB7&\u0018@h]|$\u0010hj{~U\f{K`\u0019#5=K}\u0015\u001cet\n<5e)\u007fRfE,$>\rp<`/fW\u0000",
         "Ql@\u000e/e\u001az\u000e\u0010NdL{Nk%oKu\u0002\u001b4h\u001em2",
         "2?\u0019\u0001]\u001a$8\n\u0005 \u000f$-dPM\f6q\u0014AJY.A[\u0001\u001d\u0002(0\u0006E_\u0016H",
         ">*\u0002#sQ-}C-\u001e\f`<G./'1,\u0014\u0003y\u0016\bR\u001b\n]6\u0010}9.$&\u000e,\u0006*sW1 \u001c,_#\u0017R8&x$\u0017A\u00069X\u00183a\u0017\u0004t(qu\u0019\u0007c\t-^0\u0017u\u0012>J\u00100Y9}N\u001a\tG&}u4xC-#l\u0016\u0011T1..?'a \u0014Y\u0002ItS.*\u0016ygX3,{",
         "\u001daZ;\u0005H\u001a:Lw}]V(lf6Z?Y\u007fY\u001de\u0019Y\\x\u0006\u007fDX\u0005B\u001e]\u001b^Ee:JCZlJMv:zhb\u001eR;TndBQ7@YM2\u00057>\u000ej\u001bq\u001euS}\u0018v5C\r6\u0016f\u001ecD?Ah\u0013\u007fq>,y6[gA\"H%9lBG\u007f'e\u0005\u0006\u001aJ\u0017aGo\u001a_K}56\f\u0003FtLz\u0007[\u001c\u0004L8@U\u0015hY8L[z",
         "iY\u0007h$\u000e\u007f^\u0014lY\u0019wJ\u0013(Y\u0018)E@?i\u000b\"XFR",
         "Y\rX\n\u0010'YQ_5JqC\tUYx'\u0001U\u000f\t/xO\u0002[\u000fIc\u0006\u0011S5",
         " \u0005I\r\f\u00195\u0005E\u0003c\u0014%V\u000e\t\u001f\u0012#;\u0004\u0007\u0011\u00108\\O\u0011_\u000eY",
         "\u0010~\\^@\u0014\u0006yOZ=\u0001\u0006lh\u0000Yh\rrL\u0001O\u0001\rg\u0010\u001d=WP=E\u0004L\n\u0014\u007fQd",
         "\u0004\u001cW/\bh]LR6\t\u0001XHU)\u0011mj\u001f\u0016wG:=\u001c\u0010p\u0018`AHP5\u0004j=\u001c\u00107\u0010\u007fTE@2\t~=",
         "Pi\u0000\u0011V^\u0016`SL6\nG%\u0002JZ8\u0013fS\u0011\u000eo\u0017 \u001c\u0014K\rW#\u0002L6",
         "\u001b\u0018#\u001cB,\r\u00074F9\u007f\u001c\u0007\u0007\u0012]m\u001c{2\u0016SnA\u000b#\u0011\u0006vq",
         "\u00156\u0011wQq[nUO\by\u00185I#:-\\o\u0017sm)\u001d+\u00172\u000fi\u001e5OO",
         "#\u001eBQVmdG@L]\u0000\u007f\u000f\u0000\\\\GkE@PhRY\u001eqn_;'a\u0015MCee\u001aV\fH^U\u0013IQf=_]\u0016bbBPq`|\u007f8^rrw\u0004n ]\u0015\fQYtN\u0013\u0007RR|J\u0014q\u0003O]DTCt9HzTaAkWn\u0011rUqxCH@I@afk\u00028qy\u001c\u0014\u0000]?!X,\fI;&SU@Bc|#\u0015\u0003Q?*\u001e\u0011\u0000G>a#",
         "h\f\u000b\u0017\"oq\r\f\u0013\u0013c!K)kBm_Z\u0013wugm\u0004\u001cKr{C6,N_|Q\tIFn<A,,W_`u\u000e\rTZMb\"\f\u0010rzp5MV*yf5DtvCF67\u0013Hz2\u001a\u0014tykJ<\u0004rC_W\u00023@pTv\"\u0012ro]c\u0019\u000e\u0014,@G\u00060+#w6[\u0005Ro|n\u0001uL#k<\u0015O@x|wg\u001f\u0011q<`W\f\u001al:\r",
         "sv\u0000\u0006rbs*\u00079(4ir\rU\u001ac)\"Q\u0001Mf//\u000eY<;km\u001a9'cw(\u0007\t4hj.j",
         "9|f-\u00021~of(25n!HUc;\u00100rIT1\"n}uS-\f\\Mp~*\u001ec(xOj\u000eFMi~6:dlj{\u001b-Hm.S,?_,h\u000b/)_%JW\u0015\t\\V-i,}puJX=\u0005VeLb\t\u0018hR~Q\u00029HsLN\u000b,so*\r\u0016\blQ\u0015R-}6eqK,{n\u0014iJ:scw$\u00026'\r+/\u000f4\"|vkM B|v%\\=$n,(TP}7)qR! ske2",
         "\u0000%i2\u001b\u0018Wcx0zF\u0002dr7\u0016tR!+oD#P\"/4\u001aR\rfm z",
         "\u000f#9\"|O\u000f6e>\u000eG\u0014<..rA\u0012Q$ |C\t6o62]h",
         "\r\u0016 I\u0001\u0015^\u0011w\u0012o\u0019\u0015M\u0016P09\u0013\u0014\u0013g3&-A,`\u0001#?U%T332t*q\u001d&\u0007o\u0011u,'Wg.\u001c\u0003\u001c#B2s\r\u001fQOpl0 Votg2\u001c\n\u0010 k\u0001/5DwuR\u0004$V5_VC C\u000f`\u000b0\u0014U\u0014_\u0003\u0015/s\u0005`\u0015\u0005\u0015L9-\u0004\u0012\u0004V{]\u0015\u0015QNKGU\u001dTE{T^\u0000R(",
         "L&(1r\u0003@}?z\u0000\\\u0007:\u0017@:\u0001DI'lpDA]\u0002~<x\u0012*\u001cCQ\u0003pk*Md\u0005As};x}\u001bN/eb\u007fut\fpfPrU\tr>VH\u007f\u001cCZwv&&|F{b-\u0001zfuLy\u0007OPwZU%L{[mo5J}~Lu\u0005Klx\u001a+\u001e\u0000?\u0003\u0016r%qbGTfE",
         "@\b]j\n$\u001f_N52!\u001bP_\u001bS9\u0007jW\u001dU8\u0016R]Q\u000e;\u000eN\u000b#L\u007f\f\u00070lK;EKR,H%\u001d6",
         "D \u001f\\/jDu\u0014L*\t\u0018<\u0003R/P=,k\u0019ro\u0010a\u001e[\u007fP\u0012LU@MN\f|mdQv>[w`Sf a\u001fzSO=\\W@+X9(u\u001dKx'qSo@`GAVgI8?L\u0014\u0012v1\u001cuS\u001els\u0018*\u0015nvN\u0017L^\u0013t@!M\u0016@idA\\`Y\u00120MmS]-wF*NN\u00129\f+\u0013Rku\u0007sI\"x3\u001f*B\u0012k8\u0002,/",
         "\u0018'\u0013I`\u001e\u001ai\u001f\u000e\u0005\u001b\u0000>\u0006Zd\u0016\u001cX\u0011^o\u000eW(\u0000Y:\u0016gg@\u000ea\u0010\u0016:\u0004Lup",
         "+\u00101W\u007f\n=N\"U\r\t#T;^i\bBEhV7\brVcK1e",
         "-\u007f\"\u0013<1p!'\u0012\u0007h,>'\u0005kZ~}~[\u0007a<:$^{=,})b",
         "c\u0001\u001a\u0010fOw\u001e\bL[\u001a2I\u0015N\u00016PT1]c4W\u000b$\\<\u0019#')E\u001f8o\u00054M\u0018\"]X7l\u0019E{\u001b'zg$\\\u001e\u001cCj\u0015$Z)Q\u00059B$'A\u000b\"&9Gc\u001c\u000e!X\u0012Rk<w+NK\u0001\u0006@\u0018\b\u001b\t?o\f\ta\u001eDsX\u0019\u001ak6F]H ;\u0002!^\u0007D\"\u0003'\u0006v\u0010*D\"\u0015\u000f\\!\u001cxe\u001c\u001a9EsU\u000f\u0011$C\u001e",
         "P\u0006\u000bq\u0005\u0003I\u0007\r)t\u0002]\u0007T-\u00180\nJ\u000bsIgJKVv\u0014V\fB\u0005+t\u0015P\u001a^3\u0016\bSDJJ",
         "\fXk<Y\fG\u001eqx\u0017pP\r| \u0000\u001cb\\;|XH5Y9y\t\u0011I\ry<\u0015\u001b5Y9>\u0001\u000e\\\u0000i;\u0018\u000f5",
         "I5\u0015\ryMIi\u00122#\u001bS1\u0018^\u0011K\u001fkN2<FMm\u001f\u0003zO\u001e0\u007f",
         "\u0004*pnx\u001aC9pkH\u001eSw`+p>5\u0012f\u000e1+2\u001f]9\u000fD;!}(p$%$39+CF\u0015Yo\u0006\u0001\u0016)_i\u0013\u000b4\u0005I\u001c\u0016'D\"m?q!4\u0004p+(\u001a\u0000\u0004:\u000f'B!\u001fd9\u000eE\u0016$~;y$&'s4/*\u0011 |\u001f\u0018G/ l\u001a/E#\"dV(\u0006@`s21\u0007F8\u0002f9@C+{*2\u0018\u0019[~.\"J\u001183f.\u001e\u007f",
         "{CzG\u0018D%\u00144\u0003B\"'Ufj\u0003z+4\u0004z2\u001d&\u0017.`\b`/\u00153\u000b\rg\u0004?\u0016J\u0015`,<)Y2G\u007f\u001c\t\\J\u001d}=\fvLxs6{\u007f*x\u0004$wJ\u001e{{:\u0017E\u001cn~#6x,n3\u0019\u0012D3\u001b(#\u0015\u00038a92,\u0004\fK2\u0019)Q\u0001E\u000b?(@s\u00123BvJ\n^8\u001a,:CSyE:C\u000fX!\u001fJ\u0003H\u001b0Fz\nBC\"\u0000J",
         "\u0013oC\u001f gM8\r[z\u0001Oy_>\u000bPA\u0007N\u0004\u0017gK5\u0010\u000b+`W\u001b\";.MP\t\u001d^&|\u0010\u00198;7ML-\u001a\u001a4Ha:6\u001bp`V(!Z68U>!S\u0014do\u001e\" sZVj\u000e\u0003\u0014kG\u0012(\u0013\u0012Qs\u000f\u0016$ bx.6\u0005\u0012}q;\r\u0019t>l\u001f\u0012'K8\u0012>\u000f\\7sT$K\u0012K8\u0011l\u0001]{1\u001b4\u0013\u001bK8\u0011.I\u0013.dHi\u0010\u0001Kk\u00107I\u000f{x\u001b*Ob",
         "\u0014Z7fM\u0007RSd;-S\u0003\u00165=AaWUda\u001c6S\u0013+cPT\u0013\u00105;-",
         "\u0015\u0018\u0018\u0005*_\u0015D\u001f:p\t\u000f\u001c\u0015VBYCAM:oT\u0011@\u0012\u000b)]B\u001drP/\u0006I\u0011BC$\u001bO|",
         "0[p1!rg_~ka\u000elK0r\u0014\u007f05gPe?9\u0002LJ&j[<`250k(|84Rm\nz0\"Rs)Ym2>F9Gc$wC<Mx\u001b|H\u0016Rlo^x5dg\u001clR\u0007wb<iI9dl%OG\"ek0`1_By%TP\u0017~9dgX*xO_>x\\ y&rs\u0004z\t`44\u0003|x=pv\u0017\u001c",
         "\u00003vbk1\u0007h`.\u0013$Kz{#Y=#-\u007f9* \t\u0004#1k#?h_g\u007f\u001f\u000e$c\u0006O|\u0018j|\r}/'\u000fW:H\u001f\u00035h\u001cwq<7U\u0010)=?\u0007G/H\u000e\u001clh.R08,R<c1\u001ajh\u0012O%.\u001a[9J \u0004\f`\u0001T'^\tX\u0012V\u0000\u001f4s_}}\u0005:{/(!\u000eo\u0019obz[&`#i\"\u0001V&e.%\u0007'{!l1g",
         "\u0016\u000b>\r\u0019H\u0015\u00009\twR\u0005\u0017fQ\u001b`RW;\u000fJ7\b\u00169\r\u0006S\u0011\u0017?Uw",
         "?SJ)/\u007f?\u000fM\u0016u)%WGzGza\u000b\u001f\u0016~x;[Bf+$0\u000e ",
         "i=&F\"\u001ei/u\u000e\u001d\u001e4 o)&Oiu\u0017Gb\th.+\u001fmMnE",
         "\u00196\u0017N.Y\u001em\u0001\u0002VLR\u007f\u0013\u000ek\u0019\u0018\u000e;6gw\u0015>7*\u001c\u0016\u0018\u000fF\u001f\rd91&MhJ\u000fb\u00029.\u0012\f(\u001cC8h\u00074\u0003\u001egb@\u0018\u001a\u001fgb1>\u0016\u0011(X!\u0017\u0015!\u0017K%\f$<(\u0018G.(B\u001d\u0018\u001d-EJ\u000f\u00125j\u0004.ov70 \u000e\u001aUN42s6TAh\t\u0017/UG0xC'\u0012B#\u0001\u000f,J\u0018SGIkM\u001e\"\u001a\r)Y~",
         "\u001f_FI`Z\u001f\u0003Av:\f\u0005[K\u001a\b[B\u0000\u0015F_\\\u0000E\u0015\u000b=\u001c\u0003[Mv",
         "3\t_!EGu\u0000\f|%\u0013$E]zI!x\b\u0002\u001dT\u0015v\u0001\u0001x\u001aM29G-GJ)\b\u0001$\u0014\u0017I",
         "\u0017\u0016}KV\u0014\u000e\u0017{\u0013'\u0015\u001a\u0017\"\u0017K'NSz@\u001bp\u0017\u0016}KV\u0014\u000e\u0017{\u0013'",
         "\u00002]\u001fFF\u0000nZ \u001c\u0010\u001a6PL.@Vo\u000b D\u0004\u0018oJB\u0004\u0007\u000677\u001d\u0000\u0003_+U]\u0003\u001d\u0007V\nY\u0007D\u001b4JZ\u0019\u001cf<\rBC\u0010V/\u0006_E}",
         "2h\u0014[\u001aN2:L\u0005\u00020d;\b,\u000eUfVMS^^j*\u0019\u0013\u001bB`V",
         "\u0002wd|\u00112L/ DH:\u000ft<(znK.fD\\4L,g!\u0012l\b\u0014f=Sn\u000ev&>M6s",
         "I>xma)Ib\u007fR;\u007fS:u>\t(\u0013j(b^-\u0015gv2/pQ%bR",
         "_Z\r~H\u001c_\u0006\nA\u0012JE^\u0000- \u0018\u0002\u0007WpwVZ\u0001_}\u0012\u0018\u0002Eg",
         "5U`]\u001ay,Tf\u0005kx8T?\u0001\u0007Jl\u0010gVU\u001deYdZ\u001bd)R<\u0000k}(\u0017d\u0017\u000fd)\u0011<f",
         "j\u0017\u0002`\u001eK=Q\u0013b\u007f\u0015hV\u0019e\u0013'9\u0017E=Cp:\u0010Df\u001f\u0001gT\u0006r\u007f",
         "%4\u000b +)<5\f$\u001a%ls\u000fm}<\f\u00070nX\u0018:\u00023B }\u0019\u0005\nuD1\u00193\n]E/*3)^d|,\u0015\u0014UP\u0010;?NMb+/\u0011\u001axf>\u0002?\u0010e':\u0006#H'gz<\u0007OCb\r8$OS^;*#\u0010qt\n\u00046(&_\u0011}`\u0018gw.1\u0012'\u001c}p-n\u0007&q+:%uv \"z2Ee+?|_",
         "s5\u0006y\n\u0015 2Q\"d-Ts<L\u0005\u0014\u007fhPGYFnK2Y[&Il\tf\u0001G-K\no\u0015GIKW}-$aU= \u001b&YF\u0004v\u0019\u001bR5\u0007!*\u0012^l\"g(\u0005Id0A<\u0004O[\\W \u001aP4\u000fg\u0016\u0011,H\n@49~2<F$\u0014ZL\u001d$$\u000fpG-\u001dX\u0001bsVo\u001aE`:m-\u0015D,{\u0014a\u001e\u001cv\u000b",
         "t\u0004\u0005%\\q/\u0010E%0~bXy:n '\u0014X\u007f\t&!\u0013P \u007fZ4\u0017u2b\u007f\u00126V\u000enx\u0016\u001eV\u001c\u0001c<\u0005U\u0012j\"v\nv=\u0000!'0^\u0000ipvI\u000e-w_\u00177]\u0006LB'.~<\u0001C\u0005LU\u0005J\\-\u0017H(VV\u0016\u001e\u007fxHU<\u0011n&Q\"<%xB\f'3\u000e\n)Q}?\n4",
         "\u0018O\u0014UWc\u001f\u0014\u0002\u0019/vS\u0006\u0015Uom\u000evF\u0017m}\u001f\u0013\n\tsZ\u0006C\u0002.\u001fn:f\u0010\u0010vP1F7Up-=W\u0010\u0015\u0014_/\u0015E\u0011\u0011H\u0004w\u0019.iq#i1\tnKDJ\u001e&\u0015R%q\u0002T\u0017XGj \u0007pr3v\u001f\u0016b-?@$\u0013Mp\u0007T\u0019*qxNH\u001ah\u0012j\u0001\u0013\u0006\nRi\u001fK{X^(CZ\u0002\u0014Up\u0019*\u0011RM)\u0012\u001a\u0002YP/\u007f",
         "@Pn!}.YQhy\f/MQ1}`\u001d\u0019\u0015i$=J\u0010\\j&|3\\W2|\fzQ\u0016mju6ZN7\u001a<;\u001b\u0011!cp0CKQzqu\u001b\\5cpsC-",
         "#\u001d\b.eI$F\u001eb\u001d\\hT8Qz\u0000:6)Ics\u001d$&_zu{F\u0003ld\t\u0006\"\u0006.Vy\r')\u007f]g\u0006\u0006&m]T\u000b?$K h*\u001d[s!A\u0002\t\u000b)\"H\u001e\u001e6zC\u007f\u001b2*^&t=\u001fZWd\\\u001a\u0014\u001dozD\u00192\n- E\u0001<8,\u007f\u0001\u001b=>\u0013-H\u007fD\u0017jaC'\u001eg#l\u0002x\b\u001eogZ\"x",
         "\u0002Z\u0010\n\u001c5\u0004\u0006ARb9JN,#374_\u0016?\u0004=\u0006\u0001\u0019\u0003\u0003!(3)\u0006.&:\fL\u000e\u001ff*))\u001f.:\u001e\u000b\b\u001c+\u0017\t'\tX\u0003 \u001b0H\u001e[#\r0A<\u0007\u0019-32[9 Y\u001f\u0011<\b1!9\u0001:2\u0005<\u00076\b\u0001\u000e\u001d'\u0017:\u001e\u0007\b\u001c\u000b\\]\u001a,\u00035c\u001d`[\t\u0001\u0005\u001b6V\u001cp\u0003\u001fc]\u0013\u0014\u001a\u001ee\u0005b\f\u001b\bm\b\u0001AS\u00049f\bJ\u0001X1V\u001bA\u001c^\\",
         "\u001cQ;`Ev\u001b\n-,=cW\u001801gG?f1coz\u0010Smcb}&\u0004\u0018\u000fyB>\nd6E]\u001bw3\u0003|C5\f$4g|\"R\b\u0002L_?w7?cC\u000b\b9 @@E\b71SxEj\b/\u0007;*N.\u0019O=\u0015q\t\u0006~8\u001fF\r\u0007wvKS\u0014\u001f\\C\u0015~\u0016]\rw@\b$$A|\u0018RTb\u0007;\u001fT%?Cy\u000b4",
         "\u0018sw\u0015?\u001f\u001f(aYG\nS:Dh\u0016\u0004-+~t!\u000e\u001fuqH&\u00121GAM\u000b\u0015#x$E:U3]AT\u000b\t\u0007\u007f`W\u000e$\u0010Sa\u0013&\u0013\u0002D U~\u0010\u0014D)w\"*4GZ\u0010\u001c\u0013@kyw-\u00028Miq\u00176%s^C$=\u0004S\u007fq;4\u0011hc\u0017x)5w](>QB{wD+QNu\u0018\u00186TCfaT=\f\u0019\u0016(Y|S\u000fodR$\t\u007fq(Ev\u001dE}sR=o\u0015,z\u0012*_\u0006'g\u0014G",
         "s\u001d]\u000fELe\u001aN\u000b8Qu\u000eZ\\DWscPRJUh\u0004\u001bD\u0004K\t",
         "jDv.dJj\u0018q\u0011>\u001cp@{}\fL3\u001e!\u0011dK1D|`9\u000fsP\u001c",
         "ha+DHPq`,@y\\!&/\t\u001eEAR\u0010\n;awW\u0013&C\u0004TP*\u0011'HTf*9&Vgf\t:\u0007\u0005a@413ivjn)\u0001RbD:\u001c\u0005GOj0\u0001DCKvhC\u0004\u0003qRo'\u0001tuqo7=Bgv0\u0015\u0017sIc\bB<h058\u0003\u0014W|G\u0007x\u001f\u0000p;9\u001c\u001cX}wUGC\u0004ij$\u001a\u0007F}\n2H\u0014\b\u007f0>\u0013\u0003C\r",
         "8Nx\u0017%N`A<\u0011N\u0019fT|{uK=\u0001\u0004]-M9\ra\u0013u\t\u0001",
         "\u0001N\u001b#\u001e\u000f\u0018O\u001d{o\u000e\fOD\u007f\u0003<]\r\u0019%_k\u0010P\u001b S\u000e^\b_\u0018",
         "\u00182$\u000eAz\u00051z\u001a8s\r/#\u00188$\u0014 =_JfP\"td",
         ".9W*6b5e\r=[g\"{\u000747Uv>^k[=u:\u00033*`1x\u0017S",
         "2\u0007m\u000fBRy\u0011#\u0011#U+\u001bY\u0007SIB_%WGU3\u0002a\u0015S5",
         "O\fF\u0000}.\bUD\u001dvC\u0013\u001d\u00041S\u0012\u001dc\u0015\u000bO%\u0017QK\u0004s\"\u000b\u007fy4v\u000f\fmFQ~>L}c4o\u000f\u0010IA\u0015l\n=^m\u0014(\"\nLzUnz\tZz\\L&3zy/+\u0018\n\u000eU\fL)\u001bvs\u001cJ\u0013/kM+x $Jm\nJ?-_V\u0016,|0{I(\u0013zIX\u0017].~JN\u0016\u0016\u0013s\u0007\n\u0014\u001dj?\fRNmyy\u0014\u000bE]jr\t\r(",
         "\u0019umRUH\u001e.{\u001e-]R<<#\u0017S\u0006ml\u0012\\j\u0012 h\u0016\u0016}\u0012As\"@u#Hl\u001d\u0010e\u001d|M!\u0014u3SD\u000bQ[O.m6D_\f!L\b\u007f\b\u0019SB\u0003K\u0000>SzUA`\u0005ke\"QH\u001dp@\u0001\u001cA2zH\u0001WrEL@\u0017|GFy@\u0006w\\/+loMEA+s\u000bTDGs\u0002_\\\u0003B`{\u0013W[\u0018\u0010=U\u0010\\\u001ea`\u0011RH~",
         "=\u000e=~G^hR6+%K>N?uIyl\u0003g#%@.Y!|N\u00154^2\u0012",
         "Eim\u0017\u001cIE5j(F\u001f_m`DtH\u00186=\u0011#OZs>UA\u000fYmf(",
         "\u0007p\u0001\"\tn\u0011o\u0016xr7A?\u0001?.\n\u0014*\u0016\n\u0017?\u0007I\ttB8\u001fV0\u001d\u000f\t4s\u0016*2\u000fS\\?\u000f034V!\u001a2\u000ePb1\u001c\u001e\u0003\u0000a\u001883<\u0017X<*\u000220M\u0001\f?\u0013\fB:!4\u0016\u001fT?\u0014/\u0014\u000b|!\bN\u0003\u0007~\u0014 \u00166\"l6\n\u0015<=/9EB#V/\u000b<\u000e(\u000eu{zHo\ts\n'\f-\u001d\u0013",
         "4\u0005\u007f\u001a us\u0016\u007f\u001f\u0010qcXQbA\u007f\u001dIk~vu/\u0017dBqi\u0001%TG\\n\u0013\u001a1Om.\u0003?T^\\r7\u001du]Y_ 1t\u0019qh2&5_)k$&<}uQ\u0004%O\u001aKhp\tl}zy\b/|{@M\u0015\u0011KIsF41j{lO!\nv\u001d/R\u0005\u0015H\"pipO|Fihv\u0017\r\u0012a/s\u0004t^jw)tsB(/!\u000bpI/+O",
         "9a 'ue;/,`\u0010q+{.#}J(\u001e/dm:*z,<`vF!s`tk7|7\"`\u000b",
         "ew\u001e5\u001e+&5\u0014=u4v%\u0019\u0016\u001f(\u0003@\u001f\u001d%`75%$7j09\u0004\u0004\u001em\u0014j!=\u000em\u001fs\u0014\u000b.\u000b(5\u000e3*,\u001bq\u0015\u0018\u0016\r!e\u0019i,\u0014\u00144\u0010\u0011\u0013n 8/\u00121\u001498\u001b;.(\u0011l\u001d\u0006\u001cl7B\u0002;\u001c;:0\u000e3\u0014j\b9G\u001d)3\n5\u0001VE a5\u000e/\t+9o~iOl>i\u000f4\u000b.*\t",
         "3=\u0012]r%:o\u001eZ\t.<x\u0000Ve\u001ca?Z\t\t+,;[@m2-=\u00031fv*f\u0001\n10;d`",
         "I2\u0003e qD~\u0018g\u001ed\u0018.&\u001dOjf?\u001c\u0001x`Ta\u0013=\u007f|zS#8R{hlF0c;xI#!RgLk\u0002\"WJ[G\u0003f\u007f}IPB '~_PK\u0002{D\u007fS8eE}\u000b\u007f\u001b\u0002tlsY\u000b\u0004NXng<6}SOG\u001d\u0004bZZ|\u0001b!G~c?]p=Vn\u0018-%a];z2#zVcAeekT\u0002Eg#eTs\u0018#aq4?\u0003#'|V\u007f\u0000=\u007f\u0001",
         "h\u001f*C/*.\u0016y\u001eO~\u007fS(\u0018#L+\u0017qCO&kQq\u0002-fhO)\u007f5+p\u0013(Ns\"#NH",
         "\u0019>C5ZL_7\u0010h:\u0018\u000erAnV*X3\u001c6\n}^w_0G\u001f\u001etAh:\u0007Sl\u001di\u000bAZ?@\t",
         "/X\u0013%\u0013?#\u0003\u0004na`dD=RZF\f\u0018 ./b\u0004\u000e2U*=3\u0007\u0015r_n(\u000e z$=\u000f\b\u0017f\u0005\u007f3\"$~]e2\u00169PXH\u0010&.h\bk-,@m\u0007[\u0018*O-[e!WEIZ<s\f\u001bn(=\b\u0017#DQI\b8\u000e%(D\rQ#X\u001fA\u000e\u0018 \u0014\u000f9*\u0004\u001cdZe!Q~",
         "q\u0011t%b/!\u0012{$\u0001>(\u0018p4h2\u0011\u0016p$lTpE)=a%-\u0001k)\u0001",
         "\u000b\u0011=:\u0002vL\u0002=?2r\\L\u0013Bc|\"])^Tv\u0010\u0003&bSj>1\u0016g~m,\u000esoO-<+\u0016~~q\b\t7}{\\\u001f%69Sk\r2w\u007f\u000bh\u001b2~]WR;1\r:ikO\u001d.]Xz7;>[bN*\u0005\tiQE\u000b%([NL\u001e\u001e4=\rQ:\u0001\n\u0002RjO[>fKkI\u0003OsQ(H\\*=\tlp\u001c7h\u0003y\u0013Q\u007fdW\u0017OZrfRf\u0012\u001e0r2f\u0012P!oTtH])\u0002\r-M\u0004/sPi\u000f\u0010O",
         "rx/7d7p6#p\u00018qj<$}>w\u00076*s<l`}<=\"\r",
         "s0zJ>\t$vkH_WqqaO3e&3;\u0012g2s\u007f<X.\tga8G_Ra2:Y;K`4b(>\f,tlH%Pvc\u0001",
         "\u001fu\u0015*aS\tj\u0002p\u001a\nY:\u001fpC/IRT-|\u0002\u0004'\u0016 C\u0000)l\r\u0012]\u001e\u0019T)\u000ee,>N-\fu2\u0004&7\f\\/9n\rtK+MLP\u0014k5\u0014j\"\u001fsU$o*\u0016+-)-_)\"\u000e\u0010jS3`\nO,#)]\u0005)g^+S3(/\r6wS9Y\u0014M|V\b'\u0003)\u007f\u000e\u0005ko}kTIf\u00161`\f\u0013\u0016\u0005wxU\u0018&\u0016|eSu",
         "z#x]dt|\u007f)\u0005\u001ax27DtKvL&~h||~xqT{`PJAQVgBu$Yg'RPAHV{fr`KSVq^a\u000f{acI I#buI)k\u007fXUJZ\fAa!fykppY@imJDD~^_yOe^\u007fmfFpec\u000b%[Tz]4'd`\"eVgg~z\u0018\tcc'fzI`}\u007f\u001b%Md$cyeNz|\u001e\u007fh_s'xd!L{\u001dzks] {a\"`U\u001a\"$&|Tk\u007f`dh4p'|!u\u0004c,a'\u0018",
         "(; R5S!i,UNX'~2Y\"jz9c\u0006ND,{l\u000f*\u00002h3>4\r(>2\u000fr\u0004{cRXw@{n6[/M7\u0002(@3\u00077~>G \u0003J",
         "{f_\u00004\u0002}2H\u000e^\u0001:!\u007f \u000f\u000fD0E<8\u0005vnJ\u0000?\u0019X\\z\u0005\u0012\u001eJc\u001f\r#^ZFz\u001c\u0012\u0002nd[\u001f\u0017/yHZ[?\u0018k_\u001b\u001dg\u001b}_\u0012?;!]\\aX\u0005\u0018)pB?4\tQVR9\u000e=Lhe\u000b=6mHD9\"?xsX_a\"\\lf`5\t|s\u0013\u0010$\u000e)k#\n=\u001eqv\u001f\u001c\"\t+\r\u001cZc\u0000v|A\u001e!\u0014\u0016",
         "z_\u000f'Cwr]\u000fn?vgN4\u000bO\u007fq,\u0004/\u0003c6\u001d/\u0013ua0-(3gP)'/\u001d\u000fB ZF\u0016Qw\rRF6tl\b\u0018\u0016\u0004SK\f:+\u001c\\Wp\u0006K+e,1+\u0014\u0011DU1[(\u0012Oz+'\nn\u000fX\f#3nvB\u0019_H\u0006DP/_\u001f=u}\u0014Z2V\u0000)v\u0006\u0016']m4\u0012v",
         "J5\"+sj\\21/\u000ewK\u0006:irg0te,jvA)!n~\u0016",
         "1\u007fs\u001d?731\u007fZZ85M\u007f\u001f&(N? Z>9?bd\u0018*Y",
         "Mec6m\u0007Tden\u001c\u0006@d<jp4\u0011)b6,cO\u007f86l\b\u0014&%v\u001c\u0003P'g|x\u001aQ!?\r",
         "\u0018nf$W(\u00182a\u001b\r~\u0002jkw?)E15$h.\u0007t5f\nn\u0004jm\u001b",
         "f H\u0013\u00072 )\u001bNgfqlJH\u000bT%/\u001b\u0013^\u0003!iT\u0016\u001aaajJNg",
         "G&&,*ECm&60.\u001b;l\u0018\u0011N<x\"\u00175\u0014\u001eFp\u0004`M,s\u0007?!\u0012\u0018-|6\u001db9M\u001f\u0011\u0007R2'\rafMG''\u0012\u001aI=kx\u00001Q\u0011hx\u0007>i\u0004S\u000b` d\u001f)%1fP:O>;8T%[}0\u0003B;&$\u000f\u0003n\"M\u001b\u0019\u0001i:Q+\u0019Z\u0017Oj1$g\\\u0001)?;ZQ\u0001~:84SOr}]",
         "\u0003e.l?o\u0004>8 GzH,#jzU/O1i!.\u001693?8Z<p=\n\u0006O\u0015J\u0002\u001e\u0002m;^8<'c\u001f?!7&o\u0004i\">\u0000@\"o12,S\u0003=-#\b[%<\u0019h)|[P\u0001\f\u0003X4\\$\u0016zs\u001f\u007fx=}d\u0003C\u0002\b\u001c@\u0016~\u000e(\b})Q8Qwn_<1(;e\u0007fA6wrUr{:,e\u001e\u0000"
      };
      m = var6;
      String[] var7 = new String[164];
      var7[7] = "java/lang/Long";
      var7[8] = "java/lang/Double";
      var7[10] = "java/lang/Boolean";
      var7[12] = "java/lang/Integer";
      var7[15] = "java/lang/Void";
      var7[31] = "java/lang/Float";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "SelfFill";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Places solid blocks inside you blocking your lower hitbox.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "burrow";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return " is out of blocks!";
   }

   public enum MioEnum1207 implements MioContract1193 {
      PLAIN("Plain", 0.4, 0.75, 1.01, 1.15),
      PACKET_SHIFT("Shift", 0.4, 0.75, 1.01, 0.99999999),
      NO_LAG("NoLagBack", 0.42, 0.75, 1.0);

      private final String m$$FMlqERETfThrxixJZHVET8WA09usKOa1XrIcT4WgWM1jT19CCHieR4pAP9eSFcsu95WTGmkcrdYLIx6wNBAYLzF7liei8jUKh;
      private final double[] m$$j4r5XSHF3FBLs2N3u8U6B7oBgXPEbAGpu2q8xZZTN7Wyab3c6qtH6G0fASbJ0Bd6uCsym6ThPc7B9DcKLeirS4WsAW9MVSru7;

      MioEnum1207(String var3, double... var4) {
         this.m$$FMlqERETfThrxixJZHVET8WA09usKOa1XrIcT4WgWM1jT19CCHieR4pAP9eSFcsu95WTGmkcrdYLIx6wNBAYLzF7liei8jUKh = var3;
         this.m$$j4r5XSHF3FBLs2N3u8U6B7oBgXPEbAGpu2q8xZZTN7Wyab3c6qtH6G0fASbJ0Bd6uCsym6ThPc7B9DcKLeirS4WsAW9MVSru7 = var4;
      }

      @Override
      public String getName() {
         return this.m$$FMlqERETfThrxixJZHVET8WA09usKOa1XrIcT4WgWM1jT19CCHieR4pAP9eSFcsu95WTGmkcrdYLIx6wNBAYLzF7liei8jUKh;
      }

      // $VF: synthetic method
      private static SelfFillModule.MioEnum1207[] m$$VKUTza5l0btDmNBMFbyaAjcZ4EWWbHZzTNCLoGLlmHRMrYZZ6D082jMvXOJsZnKvi7mbbqn8lhGVdIsB0PYOE8QkCkJHCK203() {
         return new SelfFillModule.MioEnum1207[]{PLAIN, PACKET_SHIFT, NO_LAG};
      }
   }

   public static class VisibilityRule01 implements Predicate {
      private SelfFillModule m$$gFN8cg31k2rSdw1wAdsUIk5OvyuiSAcPSRoIcW0HlG6ZdU3b01YMIFxmexHHTGzEFtA6RNc1by7jBDMhxRN8bnHwWeAg0tuNe;

      public VisibilityRule01(SelfFillModule var1) {
         this.m$$gFN8cg31k2rSdw1wAdsUIk5OvyuiSAcPSRoIcW0HlG6ZdU3b01YMIFxmexHHTGzEFtA6RNc1by7jBDMhxRN8bnHwWeAg0tuNe = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$gFN8cg31k2rSdw1wAdsUIk5OvyuiSAcPSRoIcW0HlG6ZdU3b01YMIFxmexHHTGzEFtA6RNc1by7jBDMhxRN8bnHwWeAg0tuNe.m$$klti2VjrxF1DYoXROQaVRMq13Z6EIYAPciyqftFrx3wEeS62M9hTUKcFKU0nJOSpkypwVttsxcFEBn1YZ49veRGNEyRet9jE3;
         Boolean var3 = (Boolean)var2.getValue();
         return !var3;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}

package me.mioclient;

import me.mioclient.portable.NativeBridge;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Direction.Axis;

public class FastSwimModule extends Module {
   private static SpeedMineModule m$$6up3hoZAfDlKl0kTy9UtyDcUUSYQhhBPUBF7G82vp0MqwYFK2c3JFSLHFpZIT0TkIRNGT6gnheHP8KlmBvfHdnR5nCiks2NIB;
   private MioType0042 m$$TYUzTqqHdNwqrqdeHKbMQ0aTHrJfwD2y397woiMdtmPu47rXpUe1Sk7wycfVjbSrQjGfbhEjuiJMjvPPc0kDHjkGM2SDZUE3d;
   private MioType0042 m$$jShPCQvWENfRMxFSqUBCryBbQc0t1P3e37jtswX89yq7flBEzxDuxYX8Wea1wTdJdqZqFj16YDROVocA8gZYKvDl8K5lxdBEU;
   private MioType0042 m$$EvsD4a6OkN6mGqLdmLgJb2n3IpWW3ku3L7oyOprgefEvwXi4Cj6CBx5LClqQ5h729nTdhQGOmUWQQ2vrw9BpjeurjxzXZhEKH;
   private MioType0042 m$$6mALAoavgSDcvhM6fvQE6gA4J6zGt06QIyerMKTzrOmWlQdOX6GNgQqYQ4h4LjuX5tEddvlHC3gJJ7cCBt4sRquh60GHEEnRJ;
   private MioType0042 m$$rEtNlQ5htQfTRdfNvHvqqYOpclLG9hJLWdoZBdUsOGkp9nhzR9THgo4kyHYmYU0scZn8FWGT4RMZWwZB4mI8vbYq2ajkggphM;
   private MioType0042 m$$Izwg4RxSPQ3PLBFHgM2PwU5L966GxYGhScis2TxUPIM93gyYkRLGpapgM05cGykQ42Bx9bBUfKcBeyEtwWVEHYslVMGMODZDL;
   private MioType0042 m$$m9PvOV7f06rMyUcSAeyxXkiKAinOXkzHcxVmKfpQoNsheZihQv7AgRhMLMNCLCkIVX6VTZCDa8t7mKzFxtjrJKGsz2wcXNngA;
   public MioType0042 m$$1FfflE0k66Uuxwfha5x7lTyTdpmZnbWRLx2iXkFgnudqFpVArQZjFs8E65cvMdRKT2Vw2CU6QOyNHilavzIRqBTWBeCFd7Ldd;
   public MioType0042 m$$GnKcbtWjMG4BJHv66htZ3t853kqlzNsE3NF5niLZwuCdG7ucW7ftFAbpVY1bg2XG4pR6i3kxANZnlYu8BEUHI6mR8rhxdRPkb;
   public MioType0042 m$$YKrCT8KEDZHX1vWu1PqcU68UMtKtSXizVYvwyD3C11dLqIrktKQeliBMaGg8aDKPTZ1WrViK1XJshDcCeFcH83uoeYjES2EQX;
   private long m$$VE6LfKz51vqwq9EEeQ0f5ypmWPoTyWfTz6cZ1RBRm2GQp1nHcP8JV9FYo1zTpF99YsMFUHPqOvlQClrftPeYXvNBiFX8ZUp2i;
   private static int protectionSeed = 500213370;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public FastSwimModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.MOVEMENT);
      FastSwimModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      MioType0042 var10000 = this.m$$EvsD4a6OkN6mGqLdmLgJb2n3IpWW3ku3L7oyOprgefEvwXi4Cj6CBx5LClqQ5h729nTdhQGOmUWQQ2vrw9BpjeurjxzXZhEKH;
      String var10001 = recoveredText$2();
      int var4 = 1473752668;
      String var3 = var10001;
      MioType0042 var2 = var10000;
      var2.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var3, var4);
      var10000 = this.m$$rEtNlQ5htQfTRdfNvHvqqYOpclLG9hJLWdoZBdUsOGkp9nhzR9THgo4kyHYmYU0scZn8FWGT4RMZWwZB4mI8vbYq2ajkggphM;
      var10001 = recoveredText$3();
      int var7 = 1473752668;
      String var6 = var10001;
      MioType0042 var5 = var10000;
      var5.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var6, var7);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      int var3 = 652970969;
      FastSwimModule var2 = this;
      if (!var2.m$$NNQMUKHGam3GXC1pv6uFm2rUwxa18bZxY0m0B8e2Nvo2zLcgNtIwGXFMNLxOTfZQ1Qmy00ow5QUhwHC4cSmEci1MJuTuewXT6(var3)) {
         ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         ((AbstractClientPlayerEntity)var4).getState().distanceMoved = 0.0F;
      }
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1362 var1) {
      int var11 = 652970969;
      FastSwimModule var10 = this;
      if (var10.m$$NNQMUKHGam3GXC1pv6uFm2rUwxa18bZxY0m0B8e2Nvo2zLcgNtIwGXFMNLxOTfZQ1Qmy00ow5QUhwHC4cSmEci1MJuTuewXT6(var11)) {
         this.m$$VE6LfKz51vqwq9EEeQ0f5ypmWPoTyWfTz6cZ1RBRm2GQp1nHcP8JV9FYo1zTpF99YsMFUHPqOvlQClrftPeYXvNBiFX8ZUp2i = System.currentTimeMillis();
      } else {
         int var12 = -1661869041;
         if (!MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var12)) {
            this.m$$VE6LfKz51vqwq9EEeQ0f5ypmWPoTyWfTz6cZ1RBRm2GQp1nHcP8JV9FYo1zTpF99YsMFUHPqOvlQClrftPeYXvNBiFX8ZUp2i = System.currentTimeMillis();
         }

         MioType0042 var13 = this.m$$Izwg4RxSPQ3PLBFHgM2PwU5L966GxYGhScis2TxUPIM93gyYkRLGpapgM05cGykQ42Bx9bBUfKcBeyEtwWVEHYslVMGMODZDL;
         Boolean var14 = (Boolean)var13.getValue();
         float var10000;
         if (var14) {
            int var15 = 1039516303;
            MioType0042 var16 = this.m$$m9PvOV7f06rMyUcSAeyxXkiKAinOXkzHcxVmKfpQoNsheZihQv7AgRhMLMNCLCkIVX6VTZCDa8t7mKzFxtjrJKGsz2wcXNngA;
            Float var17 = (Float)var16.getValue();
            var10000 = 0.12F * var17;
         } else {
            var10000 = 0.0F;
         }

         float var2;
         float var3;
         double var4;
         boolean var108;
label46: {
            var2 = var10000;
            int var18 = 1039516303;
            MioType0042 var19 = this.m$$GnKcbtWjMG4BJHv66htZ3t853kqlzNsE3NF5niLZwuCdG7ucW7ftFAbpVY1bg2XG4pR6i3kxANZnlYu8BEUHI6mR8rhxdRPkb;
            Float var20 = (Float)var19.getValue();
            var3 = 0.12F * var20;
            int var21 = 1039516303;
            MioType0042 var22 = this.m$$rEtNlQ5htQfTRdfNvHvqqYOpclLG9hJLWdoZBdUsOGkp9nhzR9THgo4kyHYmYU0scZn8FWGT4RMZWwZB4mI8vbYq2ajkggphM;
            Float var23 = (Float)var22.getValue();
            var4 = 0.12F * var23;
            MioType0042 var24 = this.m$$jShPCQvWENfRMxFSqUBCryBbQc0t1P3e37jtswX89yq7flBEzxDuxYX8Wea1wTdJdqZqFj16YDROVocA8gZYKvDl8K5lxdBEU;
            Boolean var25 = (Boolean)var24.getValue();
            if (var25) {
               int var27 = -1109071891;
               ClientPlayerEntity var26 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               if (MioType0342.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8((PlayerEntity)var26, var27)
                  )
                {
                  var108 = true;
                  break label46;
               }
            }

            var108 = false;
         }

         boolean var6 = var108;
         if (var6) {
            int var28 = 1039516303;
            MioType0042 var29 = this.m$$EvsD4a6OkN6mGqLdmLgJb2n3IpWW3ku3L7oyOprgefEvwXi4Cj6CBx5LClqQ5h729nTdhQGOmUWQQ2vrw9BpjeurjxzXZhEKH;
            Float var30 = (Float)var29.getValue();
            var4 = 0.12F * var30;
         }

         MioType0042 var31 = this.m$$1FfflE0k66Uuxwfha5x7lTyTdpmZnbWRLx2iXkFgnudqFpVArQZjFs8E65cvMdRKT2Vw2CU6QOyNHilavzIRqBTWBeCFd7Ldd;
         Boolean var32 = (Boolean)var31.getValue();
         if (var32 && var3 < var4) {
            var10000 = (float)(
               System.currentTimeMillis() - this.m$$VE6LfKz51vqwq9EEeQ0f5ypmWPoTyWfTz6cZ1RBRm2GQp1nHcP8JV9FYo1zTpF99YsMFUHPqOvlQClrftPeYXvNBiFX8ZUp2i
            );
            MioType0042 var33 = this.m$$YKrCT8KEDZHX1vWu1PqcU68UMtKtSXizVYvwyD3C11dLqIrktKQeliBMaGg8aDKPTZ1WrViK1XJshDcCeFcH83uoeYjES2EQX;
            Float var34 = (Float)var33.getValue();
            float var10001 = var34;
            int var35 = 1148846080;
            var10000 /= var10001 * 1000.0F;
            int var36 = 1065353216;
            float var39 = 1.0F;
            float var38 = 0.0F;
            float var37 = var10000;
            float var7 = MathHelper.clamp(var37, var38, var39);
            double var8 = var3 + (var4 - var3) * var7;
            double var42 = var4;
            double var40 = var8;
            var4 = Math.min(var40, var42);
         }

         PlayerInput var44 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input.playerInput;
         if (var44.jump()) {
            double var46 = var2;
            MioType1362 var45 = var1;
            var45.setY(var46);
            ClientPlayerEntity var48;
            ClientPlayerEntity var111 = var48 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            Vec3d var116 = ((Entity)var48).getVelocity();
            double var51 = var2;
            Axis var50 = Axis.Y;
            Vec3d var49 = var116;
            Vec3d var54 = var49.withAxis(var50, var51);
            ClientPlayerEntity var53 = var111;
            ((Entity)var53).setVelocity(var54);
         } else {
            PlayerInput var55 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input.playerInput;
            if (var55.sneak()) {
               double var57 = -var2;
               MioType1362 var56 = var1;
               var56.setY(var57);
               ClientPlayerEntity var59;
               ClientPlayerEntity var112 = var59 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               Vec3d var117 = ((Entity)var59).getVelocity();
               double var62 = -var2;
               Axis var61 = Axis.Y;
               Vec3d var60 = var117;
               Vec3d var65 = var60.withAxis(var61, var62);
               ClientPlayerEntity var64 = var112;
               ((Entity)var64).setVelocity(var65);
               long var66 = 4611686018427387904L;
               var4 /= 2.0;
            } else {
               double var69 = 0.0;
               MioType1362 var68 = var1;
               var68.setY(var69);
               ClientPlayerEntity var71;
               ClientPlayerEntity var113 = var71 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               Vec3d var118 = ((Entity)var71).getVelocity();
               double var74 = 0.0;
               Axis var73 = Axis.Y;
               Vec3d var72 = var118;
               Vec3d var77 = var72.withAxis(var73, var74);
               ClientPlayerEntity var76 = var113;
               ((Entity)var76).setVelocity(var77);
               if (!m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.verticalCollision) {
                  MioType0042 var78 = this.m$$TYUzTqqHdNwqrqdeHKbMQ0aTHrJfwD2y397woiMdtmPu47rXpUe1Sk7wycfVjbSrQjGfbhEjuiJMjvPPc0kDHjkGM2SDZUE3d;
                  Float var79 = (Float)var78.getValue();
                  if (var79 != 0.0F) {
                     ClientPlayerEntity var80;
                     ClientPlayerEntity var114 = var80 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     var118 = ((Entity)var80).getVelocity();
                     MioType0042 var81 = this.m$$TYUzTqqHdNwqrqdeHKbMQ0aTHrJfwD2y397woiMdtmPu47rXpUe1Sk7wycfVjbSrQjGfbhEjuiJMjvPPc0kDHjkGM2SDZUE3d;
                     Float var82 = (Float)var81.getValue();
                     double var10003 = -var82;
                     double var88 = 0.0;
                     double var86 = var10003;
                     double var84 = 0.0;
                     Vec3d var83 = var118;
                     Vec3d var91 = var83.add(var84, var86, var88);
                     ClientPlayerEntity var90 = var114;
                     ((Entity)var90).setVelocity(var91);
                     ClientPlayerEntity var92 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     double var94 = ((Entity)var92).getVelocity().y;
                     MioType1362 var93 = var1;
                     var93.setY(var94);
                  }
               }
            }
         }

         double var97 = var4;
         MioType1362 var96 = var1;
         double[] var107 = MioType0993.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var96, var97);
         ClientPlayerEntity var115 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         double var120 = var107[0];
         ClientPlayerEntity var99 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         double var105 = var107[1];
         double var103 = ((Entity)var99).getVelocity().y;
         double var101 = var120;
         ClientPlayerEntity var100 = var115;
         ((Entity)var100).setVelocity(var101, var103, var105);
      }
   }

   private boolean m$$NNQMUKHGam3GXC1pv6uFm2rUwxa18bZxY0m0B8e2Nvo2zLcgNtIwGXFMNLxOTfZQ1Qmy00ow5QUhwHC4cSmEci1MJuTuewXT6(int var1) {
      ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (!((Entity)var3).isInLava()) {
         int var5 = (418040972 + (~var1 & protectionSeed) ^ var1 >>> 3) - 2000853480;
         ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (!MioType0342.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8((PlayerEntity)var4, var5)) {
            return true;
         }
      }

      ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (((Entity)var6).isInLava()) {
         MioType0042 var7 = this.m$$6mALAoavgSDcvhM6fvQE6gA4J6zGt06QIyerMKTzrOmWlQdOX6GNgQqYQ4h4LjuX5tEddvlHC3gJJ7cCBt4sRquh60GHEEnRJ;
         Boolean var8 = (Boolean)var7.getValue();
         if (!var8) {
            return true;
         }
      }

      ClientPlayerEntity var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      int var9 = 685700519;
      int var10001 = (Integer.reverseBytes(var9) ^ var1 - 37) + 43 << 16;
      int var10 = 685700519;
      int var11 = (var10001 | (Integer.reverseBytes(var10) ^ var1 - 37) + 43 >>> 16) ^ 500213411;
      int var13 = Integer.reverse(var11) - 37;
      ClientPlayerEntity var12 = var10000;
      if (MioType0342.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8((PlayerEntity)var12, var13)) {
         MioType0042 var14 = this.m$$jShPCQvWENfRMxFSqUBCryBbQc0t1P3e37jtswX89yq7flBEzxDuxYX8Wea1wTdJdqZqFj16YDROVocA8gZYKvDl8K5lxdBEU;
         Boolean var15 = (Boolean)var14.getValue();
         if (!var15) {
            return true;
         }
      }

      ClientPlayerEntity var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (!((LivingEntity)var16).isGliding()) {
         int var18 = -1908052646 - (-500213371 | var1) ^ var1 >>> 1;
         MioType0431 var17 = MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz;
         MioType0557 var39 = var17.m$$d88UdpROGTMELIZK4CJI0QWXOTuRWSKDoDEEexxjzXCNQ3awD4YR9JhYuMj1znqXFLSk8Nkn0hLjER7OW6Zw80rYlOK1fpIaQ(var18);
         int var22 = ((-1233950428 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (-1233950428 - (protectionSeed ^ var1) ^ var1 + 31) << 19) ^ 500213387;
         long var20 = 500L;
         MioType0557 var19 = var39;
         if (var19.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var20, var22)) {
            boolean var45;
label48: {
               SpeedMineModule var23 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
               if (var23.isToggled()) {
                  SpeedMineModule var40 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
                  int var25 = -1230658235 - (-500213371 | var1) ^ var1 >>> 1;
                  SpeedMineModule var24 = var40;
                  double var41 = var24.m$$VYaI0CQbtllTBalatniyf17kYALDbb7G681DSsxj0F85P6TvdZvIJFEhNemLZYW5hqO7XMxQeQxsk6fhds1CDbrhQmle0p2qN(var25);
                  SpeedMineModule var46 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
                  int var27 = (
                        (((300636151 ^ protectionSeed + var1) >>> 7 | (300636151 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
                           | (((300636151 ^ protectionSeed + var1) >>> 7 | (300636151 ^ protectionSeed + var1) << 25) ^ var1) << 29
                     )
                     ^ protectionSeed;
                  SpeedMineModule var26 = var46;
                  double var42 = var41 + var26.m$$4gpcZST4YOQmsTWR9gV1n81hgbYk6gKWnL1Regl9eKR9KTMxHRBmsqDnIa87Bw6kXJMSNXWQNin9emGEsXcvUkxRyD0ceWN4k(var27);
                  MioType0042 var28 = ((SpeedMineModule)NativeBridge.module(SpeedMineModule.class)).m$$YJcUwwZy2Q7zrjW7kQ8j3G8F2FMLXwFF7lSUTOdh1Dthi04MbqSU5gQzwCDHpPKouR5jwgv7MQNmhhy05hs6SoV7jP05qXaDq;
                  Float var29 = (Float)var28.getValue();
                  double var47 = var29.floatValue();
                  long var30 = 4591870180066957722L;
                  if (var42 >= var47 - 0.1) {
                     SpeedMineModule var43 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
                     int var32 = (331957461 ^ var1 << 3) + 1953958 ^ var1;
                     int var34 = Integer.reverse(var32) - protectionSeed;
                     SpeedMineModule var33 = var43;
                     if (var33.m$$ZYRL5c4Rj2p6R6b0oWggMJokOph9Y0RrbOQsKIDGWY3ZUZ9DsNQ4un2qHrSfBH18psd3zFt9sY7hG2LCPK6TlvwNJ44TIvsCi(var34) != null) {
                        SpeedMineModule var44 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
                        int var36 = (-9296294 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1);
                        SpeedMineModule var35 = var44;
                        BlockPos var37 = var35.m$$ZYRL5c4Rj2p6R6b0oWggMJokOph9Y0RrbOQsKIDGWY3ZUZ9DsNQ4un2qHrSfBH18psd3zFt9sY7hG2LCPK6TlvwNJ44TIvsCi(var36);
                        if (MioType1312.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var37)) {
                           var45 = true;
                           break label48;
                        }
                     }
                  }
               }

               var45 = false;
            }

            boolean var2 = var45;
            if (var2) {
               return true;
            }

            MioContract0829 var38 = MioClient.m$$ldRILZm6Ztco16WsU8DZLLM68cpShKoVIMF0xaRrQnTWyQLKkjVMx4euuN64kdfv6VTz25YrrLz3fMUSK6lzQRBx8oHJiMfBJ;
            if (var38.m$$WHF2NeNNdDAKVpggxN1fDLpGKQy36bOqkXNwWa2UbnN7A4u3ZEuze9Yo0UTOOkUMZY4ptbsUEpKSlaF57MK1YIHs08rO1rvyA()) {
               return true;
            }

            return false;
         }
      }

      return true;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u0014\u00001,\u00cd\u00b8\u00e5\f\u0011",
         "\u0080X\u00d9#\u00b3\u00fe:\u0083\\\u00dd",
         "\u0087\u0090\u007f:\u009a\u00ae7\u009e\u00c5q\u000eewKv\u00c6\u008b\u0001HX\u0081\u00e2{\u0010\u009f\u000b\u00d2\u00a0\u00fa^;\u0004*\u0010t41\u00b1\u00e0",
         "\u00b4\"k}#\"4\u00b0"
      };
      e = var0;
      String[] var1 = new String[4];
      f = var1;
      long[] var2 = new long[]{
         -3076199269430968294L,
         -5539940874373561955L,
         -6874162852574448043L,
         7068373178095582313L,
         7735547654030115854L,
         -5393751179344499132L,
         4159096287907158863L,
         -2342729702664151529L,
         -452376201962848968L,
         -5871176130531507762L,
         -1130859521466488665L,
         -7909690237784830635L,
         -5660419269514180027L,
         -3850325643875656109L,
         8363591197551844295L,
         2531272918684501894L,
         2474410150381003370L,
         -3804079024913418202L,
         8555306767017379737L,
         555285850960427155L,
         9112314416516814567L,
         5809253732422313572L,
         4344804642643150221L,
         3341813252933415335L,
         -3125629594844333341L,
         3000493031470502296L,
         -2985099444862006070L,
         -5813733617537207872L,
         -3235883843320132471L,
         6123950710895812846L,
         -5644389493056658680L,
         8696780198184588156L,
         -519091907156283365L,
         3172026946926363243L,
         -5545070528449469198L,
         -5215681323479047739L,
         2047337085595019243L,
         8376904139763546026L,
         -9060594236507081686L,
         -6814159979527935325L,
         -765396108285775194L,
         4252713446813556602L,
         3196663186545872486L,
         6313152228556425166L,
         8815009226764784183L,
         -2722972343722947127L,
         2433823782439362221L,
         8794234024614374327L,
         3255966686096759527L,
         -5664907589201958445L,
         8852168092758954170L,
         8561693593062737173L,
         -7112750160739280091L,
         3228481751850467611L,
         4430086164557541381L,
         -6397309981022081807L,
         -1619390715187577361L,
         -1214394373400094887L,
         -3669665128191105750L,
         -7891633738036061097L,
         8947517295360289777L,
         -1531410382384149184L,
         -6022552222849991779L,
         -3686083352918539703L,
         4816365211555513582L,
         6171396660861853686L
      };
      g = var2;
      Integer[] var3 = new Integer[66];
      h = var3;
      long[] var4 = new long[]{
         8354537943603509046L,
         6969634751036641596L,
         1342662121735058664L,
         9089162819909631619L,
         3826947774995687857L,
         2626434466482413635L,
         3960172650536284933L,
         8187591172109202826L,
         8408495077939208803L,
         6759231662988876160L
      };
      i = var4;
      Long[] var5 = new Long[10];
      j = var5;
      Object[] var6 = new Object[]{
         "\u001f&&\u0018<\u0015\u001f&1D0\u001a\u0005m1Z0\u000f\u0002\u001ce\u0002g",
         double.class,
         void.class,
         "of+X\\Oof<\u0004P@u-<\u001aPUr\\mB\u0002",
         ">\u00011\fUf5\u000e C(s'\u0014\"\u0000",
         long.class,
         "s+\u0007)Y\u0018}\"@!^\u00030#\r`]0P\u000bK\u0012j3,\u000b@qv6z\u0006qsr\u0003R/~\u0002\u0006\u0004V4|4QE/6\u001f\u0006ECR7C\u0007\b;Y\u0004\u001c\u0017zO\\-e&v\u000f\u007f~\u001etQ&m\bd)V8f{\u0018\"_CZ|Z2[\u0013s\u007fl>v\u0007.\u007fZ\u0002~\u0000q\tbpw",
         "Dm\u001dC~<Ob\f\f\u001d1Zd",
         "`Bj\u001e\u00004kM{Ql7eOy\u001e@",
         boolean.class,
         "7tkjb5<{z%\n52ti",
         int.class,
         float.class,
         "V<\u0016J=sX5QB:h\u00154\u001c\u0003\u000eT\ti_p>xC,Zd\u001bj\u000f\u0010\t\u0013\u0005WbkkR3YWmZJd/K\u0015\u0000w6qQ\u0017nM\u0015dU8il\u0010f\r>SF\u0005Wi\u001fm\u001f?hu\u0013y\u0014\u0018nU\u001dW@\u001e[c\u001fAl<XH3vV,^N\u0016WL\u001c__\u0010\u0001\u0012\u0007",
         "6\f",
         "tZ,)G.tZ;uK!n\u0011;kK4i`k2\u0019u",
         "V\u0017\f\u001e\u001d~V\u0017\u001bB\u0011qL\\\u001b\\\u0011dK-I\u0000A/\r",
         "j68\u0005rmj6/Y~bp}/G~ww\f~\u0018*4 0 Jlw[a\u007f\u001e.",
         "P~\u000f\u001b$&[q\u001eTN%O}\u0015\u001f",
         "I5US{\u0017G<\u0012[|\f\n=_\u001aQ4p\u0016\n\n*/F\u001a\u0013K!\u001bl\u00009nJ>U\u0016\u0002\f`.\u0013 \u001cuXIB\u0005\u0003i\\\u0014]a\u0016RF-u\u0013<r~!~(O]aHB)\u0002hv3r\u0006\u000fM!?]%=t[\u000fR4\u0010nE\u000bj\u001a\u001fZa1h1\u000f\rJ\u0014A\u0005\u0003\u000e#",
         ".\u0003L%\u0013V.\u0003[y\u001fY4H[g\u001fL39\t=K\b",
         "6brq?-8k5y86ujx8n&\r\u007fmrd\u0016bKd.\u0015+:@=t\u001f3c]\u000ePcs8Nj%\u0007\u0013bh\u0004u:\u001b\u0016j\u000fKg!\u000b5\u0019V3 >r*of\u0003\u0016A\u0015Wf\u0005\u000e\u007f:x\u000489V5}\u0007!\u0011V5u!\u0016\u00186\u0013f7{:7\u0006V.\u0015nJej\u0002",
         "\u007f_F\"b3qV\u0001*e(<WLk;\u000b\\`\u001c\u00158=WPQ88e \b\u0000$G&xJ<\u0001]3!\u007f \bC,`]\u001b\u0001x5kw$,b\u0011HJ\u0003:Q2*RX<?4VVZ\u001ej\tfn.{J7]Y\f?MnHi0\nS\f[bQ\tB\u0017]\u0002^(z$\u007fU\u000f\u0006o",
         "?9M\u0014\u0010&46\\[q(?=X\u0001",
         "\u0010\u000b\u0003-\u007f,\u001b\u0004\u0012b\u00024\b\u0003\u001b+",
         "xN-Jg0vGjB`+;F'\u0003K\u001cbnfKEiZFF\u0014b\u0018zORA@g#lgLw\u000eg\u001ctS;1wXkqG\u001a[Me`L\u0010W\u001cvML\u0010ModMo\ffJW`O\bP\\j\u001fC\u0016DIhfDh'Lkq8\u0006a{IKi9!~4jB:A\u0012FjO",
         "e.ek!\u001be.r7-\u0014\u007fer)-\u0001x\u0014 tuB9",
         "\u0015$L;N9\u001b-\u000b3I\"V,FrrbM\u000e\u0014\u0004f\u0004>7&4]`\u001a\u001b+\u0011P\u000f\f\u000527L\u0012K \u000f,u8O)V\u0017Fc\u001b3\u0006\u0014M\u0002/\u0011T=W0\u0015w\u000e5E:Ls\u001ag\u007f\u000f4p\u0016\u001fc;J\u0006)\u0003\u0010\u000e*\u0007S2_>\u0001\u000b%\u001b\u0012\"\u0017 &gh\u000f\r\r\f\u0011w",
         "\u0001ChMSk\u000fJ/ETpBKb\u0004Qo+\u0015wUpk^ItSsh\bo(LTb!I\u000burPTJ\rh\u0002B\u001bG\u0017kVGTV\u000e\u0016qh\u0016o\fcxo!`5\u0019nu\u0019U\bF|m\n\u0010/Jm^ZP+VMj\u0014O\u0007MKj6W(hiJ\u000e\u00127YIS>N's}",
         "I\f(F\r\u0015I\f?\u001a\u0001\u001aSG?\u0004\u0001\u000fT6n[SD",
         ".Tw\u001a\n: ]0\u0012\r!m\\}S\"\u0005p\u0000\u001b1\u000b7\u0011\t\u00172S6-f \u001f\rf6\b-;46\u000f];%\u00079vY\u0012A\u0019\u001b-]=\u000fW\u0001\u0000^;\u0005Vc\b^!\u0013\r>\u000b|\u0017%\r {\u0004(\u0010)` zn'Ve2bn= %{p661&\u001bE44\u0006at]a!;",
         "5\u0003\u0017*b|>\f\u0006e\u0005~+\u0007\u0006.>",
         "Ly\t!@\\BpN)GG\u000fq\u0003h}\u0007rR\u0017*\u0011EeM@5j\u000b\u0012)N|G|HwA<Gjyd~\u001dyQ\u0015lkz~YIps(xjG]`&hK\u0019zf-C\u0000hKW\u0002dZrk\u0010{\u0011\u0004jxv#N^SQM/Gdwnr\"@ttLl(\u0010Cd)W\u001e@",
         "W'YFz}Y.\u001eN}f\u0014/S\u000fYJw\u0005%oG_[\u000b\u0013|'eL\u0016\u0002qIa\u000e\u0013\u0012|+Cn%=\\XgX2\u0000\u001aKdY1\u0000r!QRp1meS\\:0j`t{5A\u001dQPc\u000b\u0003Y *N\b.Br[q\u0017\"oQ]~\u001b6EFxp&\u0000~%Q~pE[]",
         "\u0010U0\u0003QC\u001e\\w\u000bVXS]:J~D8GR\bqa\u0010S{\\U\u0019\u0015\u0006L\u001enc\u000b\b/'Y`\u0015{|\u0004|c\u001cI,^\u0001n\u0018\u0007O,oo\u0012\u0002jVnX\u0013c}8uG\bcT#Kt\u0013fu\u001aHb,^F#@TMuL\u001f\u000bnEJu(m\u001d8g*\u0016r\u001cNIi\u0019O",
         "+\u0014\u007f\u007f`K*Cj,\u001b\u0010i_nw\\\u0004#\u001fbCI6x.\\t H\u0007J\u007fh~\n|\t>cE:u\u0016cM&0;IPIY?\u0017?NT#1\u0014-E/uO;J>zB\u001b(L5yI\u0013,KC(T2\"\u000bq_\"'\u001c\u000bSjp8\bN@~j\u0017%\u0017rb[\u000e\u000040\u0013{K}\u0017>s'O&\u0018\u000e,}\u0018~K4scM?s7jx\b=J>~v\u0017E",
         "TD|\n\u001ft\u0006\u0018}\n!n\u0012\u000e}\tGy3\u0015b\tdd\u000b\u0010f\u001f!>\n\rb^Mg\u0005\u0014kd",
         "K\u001bdV\u001c:I\u001ee2H8\\\u001e`^zl\u0010A6\u0003-oI\u0007=TD%JG\u007f2\u0014,C\u0003\u007f\u000b\u001d8M\u001c\u0007",
         "\u001b\u001d\u0012\u0017.\b\u0012\u000f\u0019\u0014\u0014\u0011U@\u0007+Z(\u0015\u0000!J{+0\f!@$6<55-V=\u001e\t\b\tp\u0005\u0016%X8k,A\u001c6.s7\u001e6T\u0000-\u000e\u0003R\"\u001bN\u000b:\u0007\u0013\frN\u001d3\u0016\u000f-\u0016+=P\u0010-\u00053\u0014#:VO\u0019\u0017'\nT?$\u0014%-K7IW0J\u007f\tC!!qw\u0015A\bX\u0012fM\u0012ShOhJ\u0000\\\u0012\u0000iE\u0010l",
         "cD]Q\fv1V[\\ke:Z+Z\u0017\u007f\u0000A/_\fm &^]\u0006?d\u001c\u0001CS~\\\u0016\u001c\u0006\u0019|>\u001ePW\u0017\u0004",
         " \u0001NXud-U\u0005\t\u0018}=Ic%IsCXY9~yq\u0006V\u0005ye_4f\u0000TbM\u000b\u0003\be\"].f\u0019T~i\fG\u001aQS~ F^ydl7\u0007\u0018!gz7\u000e:}]Z4}]Cd.\u0018^:ruV>N<HAK\u0000y\u000e{Jj X<dC\u007f\u001bDZ'^[\u0004ze${!^Y\u0001#%x\u000e?\\t}r\u0007Y\u0018#rce\u000e\u0014}em\tO\t~x\u0011",
         "xZ\b\u0011A\u0013xP\u001dI;\u0011g<\u0014FT\u0014q\fs\u0017GNeP\tXFAu`",
         "\u001fH>V\nCUK~\u0014lOH]'\u000b\u0000}\u001c\u0019|Ul\u0013ID$\u000e\nW\u001eK5lUF@B%\n\u0011\u0011OSGU\u0000OFC!\u0011W@W!}\u0005\u0015\u0010CH7\u0006UR%",
         "\u001bo*\u0011{)\u0016n1\u0012@@?m\u0006x!y\u0014vjs}+\u0005U\bm\u007fK\"r3R%*FU0[1*\"UmI\tI\nK\u0007\u0014?K2X>B=v9+=\u0015\u000e\u007f5r\u0018S\fh\"z\nu\u0018i$Efc\u0004w;*5S2|GV0t\u0010T\u0015,\u0006r\u0000y1R'\u0010\u0000b\u001bY\u0017){w\u0002pmE\"x\u001byW\u0016&\u007f@-mI8*\u0001\u0015",
         ".}\u000bK\u0003`,x\n/Wb9x\u000fCe0y!Y\u00152n!(SF\n78r\u0014/",
         "v\u000f\u0003j\u001e\u001cf\n\t9u\u0005{\u0006\u0017\u0003NW\"_oj\tPeS\u0015%\b_uc",
         "+f\u00014C\f04\u000262N#$\u0014*IYNe\u001f=\t\ft:\u0001hH4q<\u0014k\n\u000e.\"A*2",
         "\u000b\u0001C(\u001a&\n\u0018D*f.F_{\u0017<\u000fW\u0018\u0015\u001c\u0004q\u0012Msx\fs\r,F)#\t\r\u0010n>\u0006z;Ks<\f\f3\bj\u0007*\u00045\"\u0012\u0014;\u0019[?R\u0000?w\u0017\u0015\u0013?&11\u001dc\u0006_{\u0012\bE}\u0014\u0005\u0016BR\u0017Y+%Im\r>\bT/M8\u0019\r(O\u0015\u001a'5\u00118HFY-\u0007H\u0011|\u00063R\t)%\u0007s\u000eCJ4_ Us",
         "?\u0010\u0003\u000eF6(\u0018\u0002\u0005!(vEe+ow\u001c\u0004|-M\u0001\u0013*d\u0013N\"*/\u0003\u0005m\t\"&y2Pvd\u0003}\u0012B\u001d\u001c\u0016e\u0002\u001b\u00100\u000f|Thq'Rh&\\?7Xk\f\u0019\u0010\u0006.}\b|\b\b8\u0006\u0013]'!4w\u0013b\u0016>\u0000tV\u001e\b\u0019Pk*a6bY@,\u00187$\u0018sk\u001f1d\u0010\n\u0011P0k\u0000:",
         "o\rs.bzbY8\u007f\u000fcrEyX~?\f\u0012[)>6;9AjkT\u0005\u00159y1d\u0011\t3xSb3\u000f;nS|\u0010,f~?I\u00002hhvL\u00058sW}G/'g#_w\f\u0011lPm]>\u0002iphF\u0000\u0011giNH\u001b\u0010`|a>f7riU_.\u000b2(fW\u0013\rD\u00130`3R:)o~f\u0013\u0002-s8'Yxbr77i",
         "&\t\u000b7\u001d\u000fz\\\u0010<m\u000bl\u001c\u000b\u0018\u0016U\u001dm\u0003\u0016$\u001c\u000bO\u001f:]+!O>\b\u0017%?n\u001e<\t\tq} \u0001\u0017+'\u000eSg,\u000b\u001dW\u0000\u001fV5\u0018m\u001f<R?$M\u0002*\"\u0016}\u0000&b\u0012'<K\u0018\u0018&!|k\u001a'#\u0016.Z\u0007:#,\u0004s.\u0004\u000f qL:h\u000e\u001c\u0011jRXV\u000b9UX4\u000f\u0004 \\bg\u000b\u0003{\bX8\u0015V:0\\$S\u0017pJ\u0013%\\\u0007@",
         "9Lu\u000f\u0006*8\u001b`\\}{:WZ\n\u0019i:+k\u0003\u0005+&Jd\u001a\u0014qW",
         "p\u00135`R\u0002,I!;k\u0000;\u000105[8{U\u0006B$9R`\u0018D9&+f\u001eDS<H}\u001bY\u0016?Hv\u001fI\f)Z`1u\u001b\u0007e}\u0017C2^~R\u00109:?&o<T\u0016 u\u0014.c\u00125Yi\u0007f[#tKde/\u0007ZwcB4[ERl=\u00114sj\u001f<\u0005\u001dVD\u0005\u0005T\u0003z\u0016d?\u000b\u001d/W\\cR\fx]=?\u0007\u0017s-",
         "DZ<\\^>_\b?^/|L\u0018)BTkk\u00178UT\u0006\u001e\u0000)\u0003\u0017<A\u001e|B/9G\u000b\u007f\u0000\u0015fY^>8",
         "\u001a\u0010K_@ \u001b\tL]<(WN\u007f`U\fC)x[@)\u001f>kXX$\u0007\u0004@@RtD\u0001pxx\u0001\u0011\b\u001e~\u0002}B.zJL/C,\u0011\fds'\u001cMcB\f9,lQz \u001e&s`cp\u001b\u001bf\u000el\b\u000b;LhL6\u0018\\OQP6B)m[F-\"\u0007E\\\u00045A\u001bg1\u0003+\u0016Y\u0019\u000b\\5C\u0018!\u0001Ap\t\u001aC\t\r!\u0007b",
         "\u000bJ4pTZ\tO5\u0014\u0000X\u001cO0x2\fP\u001fo,e\f\fJ4v\u0003H[E%\u0014\\Y\u0005L5r\u0018\u000e\n]W-\tP\u0003M1i^_\u0012/nm\u0006H\u0018\u0016gy\bW`",
         "\u000eVs\u001dl\u0000\fSry8\u0002\u0019Sw\u0015\nVU\f!I]U\fJ*\u001f4\u001f\u000f\nhy",
         "6h<\u00134b16eCR}gw](kjohnN/=`y\f\u0011+ews5\u0018?kh\u000b",
         "|SV#5D-V\u000f VJ \bm{:J\"\f\u000b?mE3nT.3L#\b\u0010y<]AW\u0001'5M'\u0013V($/",
         "[yNFa\u0002\fd\u000f\f\f\u0010\u0001`\u0014Pe\u001c8n\u0014@azX{ND<\u0000\u0017zAT\f",
         "0*\npk\nb8\f}\f\u0016k/_fR\u0011k5[\u001a<\u00052:Nx4Ic46",
         "y#\u0000\r!ox:\u0007\u000f]g4}V\f%iJ\n6_\fEA4\u0011?\u0002X)>4Z;2!1\u0005\t\fa&>)<;F!\u000b\u0007\f93u\u00120R\u001e^]!*9\u0017gc(&\u0005\u001ck(n \u001ccaH\u0013/8\u001bRG\b,\u0002;3u4%.&Rs/7\u0000-Xi\u001dR\b0]^m\tcbdujRY=z +jZ1g{3\f\u001efhjQ",
         "\u0007I\u0000\u001a\u0003O\u0002@\\\u001b8O\u0003Z]\u0004T}W\u001b\u0006]\u0003*^[\u0000\u0011@HV\u0017Q\u001f8\u001a\u0013\u001bO\u001bZ\u0012_JAc\bWSTE\u0001\u0000\u001b\u0002Z=SE\u0017\u001c^_[\tF\u0012&",
         "jP\u001e.A<zU\u0014}*%gY\nG\u0011w>\u0007r.Vpy\f\baW\u007fi<",
         "\u0001~mR{\u0007\u0003{l6/\u0005\u0016{iZ\u001dUU$76t\u0014Tb>L;\u0015[r\u000e",
         "/J!qtO\"K:rO\u00124U\u00014\u001022\f\u0004\u0003\u0013-\fY;\u0004!(\u001eM20\u00138\u0013l=\u0015=-&w\u0006\u0011\f,v\u007f9x#\u0017\u0002Z%\u0017-\u0014pWg\b\u0010+wwc\u0003\u0012\u0017+\b7\u000f!$\u0014\\`\u0011r\u000f\u0005N\";vH\u0001[\u0018\u0004+;5M\u0003;#\u001e\u000ek\u0012\u00045\u000e4T.I \u00147\u000f-(/\r&U\\p6\u00172Hey\"\u0019-0",
         "<sK7TWvp\u000bu2[kfRj^i=*\u000e<\u0003>m#IkK\\i~Oj2\u0007j\u007fQoTC=p@\r\bW\u007f TdBT?b2",
         "&f\u001bMzU6\u007f\u0010\u0007\u001cX*r\u0010}}@6H\u0018{{A'p\u00127'Y4qE[~V-x\u007f\u000epY.v\u0019J'V?\u0014",
         "pqqRb'`y!\u0010_ 0;IL\u0014'YJZs?\u0018\u007fJyR$\u0002\"K h< }M`O\u00187%II`o\u000b\\iMH</]GKN`,QS|g\u0010xQ-+@9\fxfvW:\u000bSP(\u001c4\u001bxpa\u0015c\u0015ulT\u0014\u000e\u0004PHBk\u00005C*Ihe\u0002Av ,2)r~yU3,xj\u0010\u00139('/*L'}f\u0017.Pa<,maQn,\u001c",
         "\u0014\u00030\u001af/\u0000I'C_7UU\u001c`\u0006\u0017$:\u001ai67B6\nmf*\u0007G'h:h\u0003$%V6kI\u0013\bV\u000ej\u001cA\u0010\u00162h?\u0007=\u001c-\u0016\u0012\u0016\u001cZ\u001e-6)\u0014c\u0019\u0016\t>\u0006H\r\u000b@ ?Wgj\u001e\u0006g\u007f\u00022\u00069\u0011\u001a4\t\u001c41Gf\u0017;\u0004\u0006[2-)%d&`4\u0014Bb\u001c?*A\u0003Z\u0018#l\u0000I W\"c\u0010y",
         "j\u001dIaT2h\u0018H\u0005\u00000}\u0018Mi2c8B\u001a\u0005[!?\u0001\u001a\u007f\u0014 0\u0011*"
      };
      m = var6;
      String[] var7 = new String[71];
      var7[1] = "java/lang/Double";
      var7[2] = "java/lang/Void";
      var7[5] = "java/lang/Long";
      var7[9] = "java/lang/Boolean";
      var7[11] = "java/lang/Integer";
      var7[12] = "java/lang/Float";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "FastSwim";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Makes you move faster while in liquids.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "WaterSpeed";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "LavaSpeed";
   }
}

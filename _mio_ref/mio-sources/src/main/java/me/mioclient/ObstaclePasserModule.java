package me.mioclient;

import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import me.mioclient.mixin.MioContract1964;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientChunkManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.Formatting;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.CollisionView;
import net.minecraft.world.chunk.ChunkManager;

public final class ObstaclePasserModule extends Module {
   private static RotationLockModule m$$E2tibnlXGTTshNgQMV1nBw1muqW4S25EpwgpyMCGceuuDOIz1od2y86jbvnGXwekdvhH0FPukbU8nQnEuDTbxRmE3K4Ym361n;
   private static AutoArmorModule m$$mVBNc8sRNPdO3jOgvLCMiZZAAfboJ6yuv1IjIZA3qtQjXALjEFE3ib9dUCpb2dl95tLx7CPT0FAMd0dhGxBvbBtsRlUNDgtS6;
   private static ElytraFlyModule m$$Uj3ibdW0mQv83QNVYIDDYUCrrouwJnE8mZZwOD9IatWwEF8Rsk58dagxaFfNSkQ8VSpz5icrJbmHhZpZPUoBpnCU2bxsT7nx3;
   private final MioType0096 m$$Dc9qlLhFi4N38k6Z6osFiRWCasJV80i5Q9tM4wOvT0iRniMnjGlEKOw65gUE2PTsWAFBuCkgcOrjZidcoZM2zw7E7qGmxr8jw = new MioType0096(3);
   public MioType0042 m$$J74wCgvtBJs7RShhJQV5QmqhD43XdkFF4EJk6mQka6t98P8581rrpZGrRVFvCsL1nxNRCaAP6RSDFcgIojRVQf4hC4J1ekgrJ;
   private MioType0042 m$$rQ6s9rZ62htQRDcicm2FVM22J1banURvVJx3k9pkSML5qZU63i4C2pIZVUw8KSLmkz27K212bWqTAYDlVi7Eg4437ufyCH6nd;
   public MioType0042 m$$2uUwESt3uzht678WvtU2ukMlTECBUQsaWIw9rDsVQqN3LOeoaItEkN0Xefr4AU8IMy9E473lVgnkp8PfmBOSUkTE1twLZk5Jw;
   public MioType0042 m$$CJzGEjA2FztUcp8RSTKHRkUPiGgJXD2jJh45pm4Zd2H7t1ixafKqoc8aFuUlAUCmlD3V1pAubLrXegXqsVN6wgOx8XyslJeTp;
   private final MioType0557 m$$2XnsbOffY4VCwN4x0jXnynRV4339ZtlD2VyCasHoIo2a0nwn3Vy4rnr7H8MyovAQsoHMgRssE29Gq8G7udek4eQRr9qZxW0Xr;
   private float m$$luaKuZRZq39NTdMDk9KwocWDe8Te7GOuDMC1X9RFzkumAeYkvD8DpQcQvnj2TF1menYPBgRhI6c9ZErt5boIx7PCx65hxvI6Q;
   private BlockPos m$$S6dey8t5CnnTQXhyL8yhuTFYL7U8hfaxW4VWXk4GmQSsq2LzR7Dk8V5IVlSXqRIDYQ6eNvT1ePlQntvDjnVaF65Xq2z7S2br7;
   private boolean m$$OI5ZdmAeyCePG483HFmYbO2GTuopJbjNWgiqsa6Jo4nc2I68p5Wrbo1ubrCrDrszYWQCUCjWXgxi16WZ6vKSFbKBB0043wetw;
   private boolean m$$Bu6sGw1Q5bKWxungbzw33mL2iFqj1rWZX76KesYseUXJZPJwqN3SDIpAAtjCcSD5v1LH5QnMTdeGarQx0sY9Ghh8q7uPSi2zZ;
   private int m$$Glukr8qujVPaySBHChCuRdZerNOi68zICRxy7EmaW1fwBtp1YYuzxhMSCexmhMJJ1HkcccJm6taCEvWyKVCjgzR7qquj5iSwb;
   private MioEnum0196 m$$1rFrjA4WbUhV5I2ROSAuzm5JW2uvKnN6f9L528zQ4WvEyPNDLHIfHfXp3tPluzBTwDqtQPPZNaDyfFVUpy0KCoWUpPBDuSOZp;
   private static int protectionSeed = -1503884277;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public ObstaclePasserModule() {
      super(
         recoveredText$0(),
         new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String.valueOf(Formatting.YELLOW))
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$1()),
         MioEnum1311.MOVEMENT
      );
      ObstaclePasserModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$2XnsbOffY4VCwN4x0jXnynRV4339ZtlD2VyCasHoIo2a0nwn3Vy4rnr7H8MyovAQsoHMgRssE29Gq8G7udek4eQRr9qZxW0Xr = new MioType0557();
      MioEnum0731 var4 = MioEnum0731.MIN;
      String var3 = "~";
      MioType0042 var2 = this.m$$2uUwESt3uzht678WvtU2ukMlTECBUQsaWIw9rDsVQqN3LOeoaItEkN0Xefr4AU8IMy9E473lVgnkp8PfmBOSUkTE1twLZk5Jw;
      var2.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3, var4);
      MioType0042 var10000 = this.m$$J74wCgvtBJs7RShhJQV5QmqhD43XdkFF4EJk6mQka6t98P8581rrpZGrRVFvCsL1nxNRCaAP6RSDFcgIojRVQf4hC4J1ekgrJ;
      Runnable var6 = () -> this.m$$1rFrjA4WbUhV5I2ROSAuzm5JW2uvKnN6f9L528zQ4WvEyPNDLHIfHfXp3tPluzBTwDqtQPPZNaDyfFVUpy0KCoWUpPBDuSOZp = null;
      MioType0042 var5 = var10000;
      var5.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var6);
   }

   @Override
   public void onEnable() {
      ObstaclePasserModule var1 = this;
      if (var1.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         ObstaclePasserModule var2 = this;
         var2.m$$4o9Fu4gBowLJhKKWTeJo2GJ4uke6u8omIBSJKgnESYuxNywydEbI5mjFuhiFCVcszRcqOX9ViHQG9mG9ULgtePBPj6LfwAPAq();
      } else {
         this.m$$OI5ZdmAeyCePG483HFmYbO2GTuopJbjNWgiqsa6Jo4nc2I68p5Wrbo1ubrCrDrszYWQCUCjWXgxi16WZ6vKSFbKBB0043wetw = false;
         this.m$$1rFrjA4WbUhV5I2ROSAuzm5JW2uvKnN6f9L528zQ4WvEyPNDLHIfHfXp3tPluzBTwDqtQPPZNaDyfFVUpy0KCoWUpPBDuSOZp = null;
         this.m$$Glukr8qujVPaySBHChCuRdZerNOi68zICRxy7EmaW1fwBtp1YYuzxhMSCexmhMJJ1HkcccJm6taCEvWyKVCjgzR7qquj5iSwb = 0;
         ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         this.m$$S6dey8t5CnnTQXhyL8yhuTFYL7U8hfaxW4VWXk4GmQSsq2LzR7Dk8V5IVlSXqRIDYQ6eNvT1ePlQntvDjnVaF65Xq2z7S2br7 = ((Entity)var3).getBlockPos();
         int var5 = -1662702470;
         MioType0096 var4 = this.m$$Dc9qlLhFi4N38k6Z6osFiRWCasJV80i5Q9tM4wOvT0iRniMnjGlEKOw65gUE2PTsWAFBuCkgcOrjZidcoZM2zw7E7qGmxr8jw;
         var4.m$$ZjnD8LJGoeO306uf3T3ys6KJSQRIo7xjYrEr9K2491fHQSTtUknlSyIPSCTIwx43lqxnww8tKlh6sXzlzRrbk78pEvXukt0P5(var5);
         int var7 = 1176386755;
         ObstaclePasserModule var6 = this;
         var6.m$$nMASJWEv3USy87XG8kYRMj1tcSXgTP4DHp1k2W58Nhrco7JOlqqJ6rwpwJZIIutDnGUDreUii78WiD11mP66CMrD6DzidE6xV(var7);
      }
   }

   @Override
   public void onDisable() {
      MioContract0829 var1 = MioClient.m$$ldRILZm6Ztco16WsU8DZLLM68cpShKoVIMF0xaRrQnTWyQLKkjVMx4euuN64kdfv6VTz25YrrLz3fMUSK6lzQRBx8oHJiMfBJ;
      var1.m$$ClVluPXuCsCdElRfFzoHqvNiCwwppodKnLXFYaGLOgbHFyIyBlCzNeObBk6cSJLboIiy1UPStb1tJ7AMq8L97zkTl8u6eg90f();
      if (this.m$$OI5ZdmAeyCePG483HFmYbO2GTuopJbjNWgiqsa6Jo4nc2I68p5Wrbo1ubrCrDrszYWQCUCjWXgxi16WZ6vKSFbKBB0043wetw) {
         AutoArmorModule var2 = (AutoArmorModule)NativeBridge.module(AutoArmorModule.class);
         if (var2.isToggled()) {
            MioType0042 var10000 = ((AutoArmorModule)NativeBridge.module(AutoArmorModule.class)).m$$zzHaNRmdXtcHiRphz8tsAf2mnKppVelNH2Eex4dNy1jGVKoq70TM4EpCVSxDJYBkGYSo6NT3WsqxbpyMPvZvG19DshEgVolHS;
            boolean var3 = true;
            Boolean var5 = var3;
            MioType0042 var4 = var10000;
            var4.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var5);
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      MioContract0829 var3 = MioClient.m$$ldRILZm6Ztco16WsU8DZLLM68cpShKoVIMF0xaRrQnTWyQLKkjVMx4euuN64kdfv6VTz25YrrLz3fMUSK6lzQRBx8oHJiMfBJ;
      if (!var3.m$$WHF2NeNNdDAKVpggxN1fDLpGKQy36bOqkXNwWa2UbnN7A4u3ZEuze9Yo0UTOOkUMZY4ptbsUEpKSlaF57MK1YIHs08rO1rvyA()) {
         int var5 = -606607473;
         ObstaclePasserModule var4 = this;
         float var2 = var4.m$$eZWHwkmxTcggPhMpqxeq6H5FGvw0XuSK5dFJFTfUO2g3HRRc6cwkU1upRMfPPNLUuZp8luyCkzG9YrnOLUps9S3gwZxDjYqbu(var5);
         int var7 = 463785290;
         ObstaclePasserModule var6 = this;
         if (var6.m$$NY933HvAYozNVTq76GD7clu7jjLrPqvhzKmAW9R8sfJ2EzAVxjvZgfZ7wZi69roT7YPooY2tpuw7C3y7nWBLEZuCF3fSQ6gqC(var7)) {
            int var9 = 1188027682;
            ObstaclePasserModule var8 = this;
            if (!var8.m$$YGndxdYUUl40HsfsAgVoMBrm3khoY8QzOcWn84N4msRgvxYCsvDyV08zqcKBsCv7CWISPVIFXo7w5QZVTMmGbc8a6PxC63n4w(var9)) {
               int var11 = -1801120064;
               ObstaclePasserModule var10 = this;
               var2 += var10.m$$zIUtBi5dzBxpVNBmnpXDSpc4vuUTTTSMKO0JwzlKNZj9mvbZcUycZ3YiwCo4wkEgitYOAg2jKgSJeqOkrO73Wj68hGqEPN2xB(var11);
            }
         }

         float var13 = var2;
         ClientPlayerEntity var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         ((Entity)var12).setYaw(var13);
      }
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = -100)
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1257 var1) {
      int var3 = 1883952086;
      ObstaclePasserModule var2 = this;
      if (var2.m$$LqwNV86Ud8sRnjAw8EAHGZv4gyNdYJwo2kUxaQns7RrqU0RVRKMJdlY5YURNQgxCZCfuEp4WmOOVmgvBomx2CTfmFaARR5LP3(var3)) {
         int var5 = -1036018400;
         MioType0557 var4 = this.m$$2XnsbOffY4VCwN4x0jXnynRV4339ZtlD2VyCasHoIo2a0nwn3Vy4rnr7H8MyovAQsoHMgRssE29Gq8G7udek4eQRr9qZxW0Xr;
         var4.reset(var5);
      }

      int var7 = -1500877184;
      ObstaclePasserModule var6 = this;
      var6.m$$d2YieJw7TmtPxXhRY5KgcP5reDrGePPRpStcUb5ajhsicFJiRAnoWiGoTdJy2tPEvfb6X9mm47nhlTQHEyMoY5Wpe2BZNXq3x(var7);
      if (this.m$$1rFrjA4WbUhV5I2ROSAuzm5JW2uvKnN6f9L528zQ4WvEyPNDLHIfHfXp3tPluzBTwDqtQPPZNaDyfFVUpy0KCoWUpPBDuSOZp == null) {
         int var9 = -606607473;
         ObstaclePasserModule var8 = this;
         float var10 = var8.m$$eZWHwkmxTcggPhMpqxeq6H5FGvw0XuSK5dFJFTfUO2g3HRRc6cwkU1upRMfPPNLUuZp8luyCkzG9YrnOLUps9S3gwZxDjYqbu(var9);
         this.m$$1rFrjA4WbUhV5I2ROSAuzm5JW2uvKnN6f9L528zQ4WvEyPNDLHIfHfXp3tPluzBTwDqtQPPZNaDyfFVUpy0KCoWUpPBDuSOZp = MioEnum0196.m$$Adtz1J125PDDlvAVLHhEOhj87ReClOarM6v31DYFrq2CHdICDSXqn0YoXVJYAKzEvs5AFH8rKovUKLNdjDsLZYb1suAWFq8eI(
            var10
         );
      }

      if (this.m$$Glukr8qujVPaySBHChCuRdZerNOi68zICRxy7EmaW1fwBtp1YYuzxhMSCexmhMJJ1HkcccJm6taCEvWyKVCjgzR7qquj5iSwb > 0) {
         this.m$$Glukr8qujVPaySBHChCuRdZerNOi68zICRxy7EmaW1fwBtp1YYuzxhMSCexmhMJJ1HkcccJm6taCEvWyKVCjgzR7qquj5iSwb--;
      }

      int var12 = -1806014336;
      MioType0096 var11 = this.m$$Dc9qlLhFi4N38k6Z6osFiRWCasJV80i5Q9tM4wOvT0iRniMnjGlEKOw65gUE2PTsWAFBuCkgcOrjZidcoZM2zw7E7qGmxr8jw;
      var11.m$$JmmPsjbToKMJwYshQGtUtJWMPbVrcd6pQLR9Mo7kTLlO2eKF0JZsBZV1r796j6IipXxI5ZYPCv091iZoox0MPVpkVAM1tWs4E(var12);
      int var14 = 2035445464;
      ObstaclePasserModule var13 = this;
      var13.m$$s4Tdcm6Zhe83mWex6VNCIpkrM0jWP3OUzQpsCYrrnusnaUhla2J0D1eDVausF9nlJ0XBmw535Hdm9dpjmivzCmw3D43H5K2wd(var14);
      MioType0042 var15 = this.m$$rQ6s9rZ62htQRDcicm2FVM22J1banURvVJx3k9pkSML5qZU63i4C2pIZVUw8KSLmkz27K212bWqTAYDlVi7Eg4437ufyCH6nd;
      Boolean var16 = (Boolean)var15.getValue();
      if (var16) {
         int var20 = -1642444778;
         long var18 = 750L;
         MioType0557 var17 = this.m$$2XnsbOffY4VCwN4x0jXnynRV4339ZtlD2VyCasHoIo2a0nwn3Vy4rnr7H8MyovAQsoHMgRssE29Gq8G7udek4eQRr9qZxW0Xr;
         if (var17.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var18, var20)) {
            return;
         }
      }

      int var22 = -499253409;
      ObstaclePasserModule var21 = this;
      if (!var21.m$$CZthN0o0Bd30yTCaw0pJ36WrQMVMGyyzNWSrw1ircAebhA6H9Bj7KEYui0FD9WsIKX5wVlxL1C22rbFYBQ1HzqcRW1nce2hUJ(var22)) {
         label31: {
            int var24 = 1768706403;
            ObstaclePasserModule var23 = this;
            if (!var23.m$$Vqs64G6FFwZND0qalTfCrtywXfACVzzlRm03L8upbVgXZeNNvyqL2jNkIGryaf97UzodqAVRone4b0ybtx8DsJPJ2VJTC4Kag(var24)) {
               ClientPlayerEntity var25 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               if (((LivingEntity)var25).isGliding()) {
                  break label31;
               }

               ElytraFlyModule var26 = (ElytraFlyModule)NativeBridge.module(ElytraFlyModule.class);
               if (!var26.isToggled()) {
                  break label31;
               }
            }

            int var29 = -2001240675;
            boolean var28 = true;
            MioType1739 var27 = MioClient.m$$OATx0xcYlfVLeIWCwJ8rJH1m2Pb13zz46nRPqWzs4OQ3tqWW9M4jOYFGLVnUjWbTfiXg5fkoTKia19ma9wwxo2evM8TUStym5;
            var27.m$$kvnhnDhhXPKHipQ2WIa8FW8terZl7HvBGIwKTTODQbeotMYQfX9sXLEMBNlASpOHUJiJi7rhWP19iTNJazvWQBKNj1F7Yq8Tt(var28, var29);
         }

         int var30 = 1065353216;
         int var34 = -1838463298;
         float var33 = 0.0F;
         float var32 = 1.0F;
         MioType1739 var31 = MioClient.m$$OATx0xcYlfVLeIWCwJ8rJH1m2Pb13zz46nRPqWzs4OQ3tqWW9M4jOYFGLVnUjWbTfiXg5fkoTKia19ma9wwxo2evM8TUStym5;
         var31.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(var32, var33, var34);
      }
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1552.MioType1554 var1) {
      MioType1552.MioType1554 var2 = var1;
      if (var2.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerPositionLookS2CPacket) {
         int var4 = -825506261;
         MioType0096 var3 = this.m$$Dc9qlLhFi4N38k6Z6osFiRWCasJV80i5Q9tM4wOvT0iRniMnjGlEKOw65gUE2PTsWAFBuCkgcOrjZidcoZM2zw7E7qGmxr8jw;
         var3.m$$tdY8I8VEXuURv5806kZDbtRyb0mvppDGbJbSQC1zobdxFxS5owIX4VbUQDcRgmcrqoPCgWo5JBs7ONELmzLtCXSy8cLaKWrPH(var4);
      }
   }

   private void m$$s4Tdcm6Zhe83mWex6VNCIpkrM0jWP3OUzQpsCYrrnusnaUhla2J0D1eDVausF9nlJ0XBmw535Hdm9dpjmivzCmw3D43H5K2wd(int var1) {
      MioContract0829 var11 = MioClient.m$$ldRILZm6Ztco16WsU8DZLLM68cpShKoVIMF0xaRrQnTWyQLKkjVMx4euuN64kdfv6VTz25YrrLz3fMUSK6lzQRBx8oHJiMfBJ;
      if (var11.m$$WHF2NeNNdDAKVpggxN1fDLpGKQy36bOqkXNwWa2UbnN7A4u3ZEuze9Yo0UTOOkUMZY4ptbsUEpKSlaF57MK1YIHs08rO1rvyA()) {
         MioContract0829 var12 = MioClient.m$$ldRILZm6Ztco16WsU8DZLLM68cpShKoVIMF0xaRrQnTWyQLKkjVMx4euuN64kdfv6VTz25YrrLz3fMUSK6lzQRBx8oHJiMfBJ;
         BlockPos var2 = var12.m$$EmtytwcvQ9y2tAg7LNPQvEE68rImb6d1IqFn9jEFTzTawOFnCWaAhyGTxPvp3NsCqP7zNRq9CEWDsAup6OGZfMDzRjZ3gvMcg();
         if (var2 != null) {
            BlockPos var13 = var2;
            Vec3d var3 = var13.toBottomCenterPos();
            ClientPlayerEntity var14 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            Vec3d var10000 = ((Entity)var14).getEntityPos();
            Vec3d var16 = var3;
            Vec3d var15 = var10000;
            float var4 = MioType0626.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var15, var16)[0];
            int var17 = (-714698547 ^ var1 << 3) + 10902668 ^ var1;
            int var19 = Integer.reverse(var17) - protectionSeed;
            ObstaclePasserModule var18 = this;
            float var21 = var18.m$$eZWHwkmxTcggPhMpqxeq6H5FGvw0XuSK5dFJFTfUO2g3HRRc6cwkU1upRMfPPNLUuZp8luyCkzG9YrnOLUps9S3gwZxDjYqbu(var19);
            float var20 = var4;
            float var114 = MathHelper.angleBetween(var20, var21);
            int var22 = ((-1301717531 + var1 >>> 5 | -1301717531 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
            if (var114 > Float.intBitsToFloat(var22)) {
               MioContract0829 var23 = MioClient.m$$ldRILZm6Ztco16WsU8DZLLM68cpShKoVIMF0xaRrQnTWyQLKkjVMx4euuN64kdfv6VTz25YrrLz3fMUSK6lzQRBx8oHJiMfBJ;
               var23.m$$ClVluPXuCsCdElRfFzoHqvNiCwwppodKnLXFYaGLOgbHFyIyBlCzNeObBk6cSJLboIiy1UPStb1tJ7AMq8L97zkTl8u6eg90f();
               return;
            }

            ClientPlayerEntity var24 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            var10000 = ((Entity)var24).getEntityPos();
            int var25 = ((2101300672 + (protectionSeed - var1) >>> 6 | 2101300672 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
            int var28 = Integer.reverseBytes(var25) ^ protectionSeed;
            Vec3d var27 = var3;
            Vec3d var26 = var10000;
            float var116 = MioType0527.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var26, var27, var28);
            MioType0042 var29 = this.m$$CJzGEjA2FztUcp8RSTKHRkUPiGgJXD2jJh45pm4Zd2H7t1ixafKqoc8aFuUlAUCmlD3V1pAubLrXegXqsVN6wgOx8XyslJeTp;
            Integer var30 = (Integer)var29.getValue();
            if (var116 > var30 + (((1545462284 + var1 >>> 15 | 1545462284 + var1 << 17) ^ var1 >>> 4) - protectionSeed)) {
               MioContract0829 var31 = MioClient.m$$ldRILZm6Ztco16WsU8DZLLM68cpShKoVIMF0xaRrQnTWyQLKkjVMx4euuN64kdfv6VTz25YrrLz3fMUSK6lzQRBx8oHJiMfBJ;
               var31.m$$ClVluPXuCsCdElRfFzoHqvNiCwwppodKnLXFYaGLOgbHFyIyBlCzNeObBk6cSJLboIiy1UPStb1tJ7AMq8L97zkTl8u6eg90f();
               return;
            }

            ClientPlayerEntity var32 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            var10000 = ((Entity)var32).getEntityPos();
            int var35 = ((1326007244 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (1326007244 - (protectionSeed ^ var1) ^ var1 + 31) << 19) ^ -1503884260;
            Vec3d var34 = var3;
            Vec3d var33 = var10000;
            float var118 = MioType0527.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var33, var34, var35);
            int var36 = ((1545667148 + var1 >>> 15 | 1545667148 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
            if (var118 <= Float.intBitsToFloat(var36)) {
               MioContract0829 var37 = MioClient.m$$ldRILZm6Ztco16WsU8DZLLM68cpShKoVIMF0xaRrQnTWyQLKkjVMx4euuN64kdfv6VTz25YrrLz3fMUSK6lzQRBx8oHJiMfBJ;
               var37.m$$ClVluPXuCsCdElRfFzoHqvNiCwwppodKnLXFYaGLOgbHFyIyBlCzNeObBk6cSJLboIiy1UPStb1tJ7AMq8L97zkTl8u6eg90f();
               this.m$$Glukr8qujVPaySBHChCuRdZerNOi68zICRxy7EmaW1fwBtp1YYuzxhMSCexmhMJJ1HkcccJm6taCEvWyKVCjgzR7qquj5iSwb = (
                     (1265197212 + var1 >>> 5 | 1265197212 + var1 << 27) ^ var1 >>> 8
                  )
                  - protectionSeed;
               ElytraFlyModule var38 = (ElytraFlyModule)NativeBridge.module(ElytraFlyModule.class);
               if (var38.isToggled()) {
                  this.m$$Bu6sGw1Q5bKWxungbzw33mL2iFqj1rWZX76KesYseUXJZPJwqN3SDIpAAtjCcSD5v1LH5QnMTdeGarQx0sY9Ghh8q7uPSi2zZ = true;
               }
            }
         }
      }

      int var40 = (((1935723111 ^ var1 + 17) + 19 >>> 19 | (1935723111 ^ var1 + 17) + 19 << 13) ^ protectionSeed) - 17;
      ObstaclePasserModule var39 = this;
      if (var39.m$$KUGsZLNNwcK2B1Gnw27ixQVDWSBTqeR17269yuC4QzriMkrOx119PXO61GMo9gZX3vNIgTDglOLkyEP1bNbHHGcIsvISInCVR(var40)) {
         MioContract0829 var41 = MioClient.m$$ldRILZm6Ztco16WsU8DZLLM68cpShKoVIMF0xaRrQnTWyQLKkjVMx4euuN64kdfv6VTz25YrrLz3fMUSK6lzQRBx8oHJiMfBJ;
         if (!var41.m$$WHF2NeNNdDAKVpggxN1fDLpGKQy36bOqkXNwWa2UbnN7A4u3ZEuze9Yo0UTOOkUMZY4ptbsUEpKSlaF57MK1YIHs08rO1rvyA()) {
            int var43 = (-1284468358 + (~var1 & protectionSeed) ^ var1 >>> 3) - -1720569812;
            MioType0096 var42 = this.m$$Dc9qlLhFi4N38k6Z6osFiRWCasJV80i5Q9tM4wOvT0iRniMnjGlEKOw65gUE2PTsWAFBuCkgcOrjZidcoZM2zw7E7qGmxr8jw;
            var42.m$$ZjnD8LJGoeO306uf3T3ys6KJSQRIo7xjYrEr9K2491fHQSTtUknlSyIPSCTIwx43lqxnww8tKlh6sXzlzRrbk78pEvXukt0P5(var43);
            MioType0042 var44 = this.m$$2uUwESt3uzht678WvtU2ukMlTECBUQsaWIw9rDsVQqN3LOeoaItEkN0Xefr4AU8IMy9E473lVgnkp8PfmBOSUkTE1twLZk5Jw;
            Integer var45 = (Integer)var44.getValue();
            int var119;
            if (var45 == -1) {
               BlockPos var46 = this.m$$S6dey8t5CnnTQXhyL8yhuTFYL7U8hfaxW4VWXk4GmQSsq2LzR7Dk8V5IVlSXqRIDYQ6eNvT1ePlQntvDjnVaF65Xq2z7S2br7;
               var119 = ((Vec3i)var46).getY();
            } else {
               MioType0042 var47 = this.m$$2uUwESt3uzht678WvtU2ukMlTECBUQsaWIw9rDsVQqN3LOeoaItEkN0Xefr4AU8IMy9E473lVgnkp8PfmBOSUkTE1twLZk5Jw;
               Integer var48 = (Integer)var47.getValue();
               var119 = var48;
            }

            int var109 = var119;
            if (this.m$$1rFrjA4WbUhV5I2ROSAuzm5JW2uvKnN6f9L528zQ4WvEyPNDLHIfHfXp3tPluzBTwDqtQPPZNaDyfFVUpy0KCoWUpPBDuSOZp != null) {
               MioType0042 var49 = this.m$$J74wCgvtBJs7RShhJQV5QmqhD43XdkFF4EJk6mQka6t98P8581rrpZGrRVFvCsL1nxNRCaAP6RSDFcgIojRVQf4hC4J1ekgrJ;
               Boolean var50 = (Boolean)var49.getValue();
               if (var50) {
                  BlockPos var111 = null;
                  int var113 = (273415655 + (~var1 & protectionSeed) ^ var1 >>> 3) - -1720569812;

                  while (true) {
                     MioType0042 var51 = this.m$$CJzGEjA2FztUcp8RSTKHRkUPiGgJXD2jJh45pm4Zd2H7t1ixafKqoc8aFuUlAUCmlD3V1pAubLrXegXqsVN6wgOx8XyslJeTp;
                     Integer var52 = (Integer)var51.getValue();
                     if (var113 >= var52) {
                        break;
                     }

                     Function var123 = this.m$$1rFrjA4WbUhV5I2ROSAuzm5JW2uvKnN6f9L528zQ4WvEyPNDLHIfHfXp3tPluzBTwDqtQPPZNaDyfFVUpy0KCoWUpPBDuSOZp.m$$UfMz0LCfVzoyhto3fkTcZ46cqkANEH39peFIL07z8LwyqSmLABcxlpGr5jFh6ZMTiv03qGAMz0IuDPstqfv5UbyEnyJBIsMLc;
                     int var53 = var113;
                     Integer var55 = var53;
                     Function var54 = var123;
                     BlockPos var124 = (BlockPos)var54.apply(var55);
                     int var57 = var109;
                     BlockPos var56 = var124;
                     var111 = var56.withY(var57);
                     BlockPos var58 = var111;
                     BlockPos var125 = var58.down();
                     int var60 = (int)(1518415056L ^ var1 >>> 8);
                     BlockPos var59 = var125;
                     if (((MioContract1964)MioType1312.m$$qiVrG1ODQa89y9Ve7q8zfW5AzB43decCD9lWi7Gj1RRzbNHIiwZXTdlhk61o7B2aYPIi7MkA7LDFVY7WW76bAnzjuQlrMZUad(
                           var59, var60
                        ))
                        .isCollidable()) {
                        break;
                     }

                     var113++;
                  }

                  BlockPos var62 = var111;
                  MioContract0829 var61 = MioClient.m$$ldRILZm6Ztco16WsU8DZLLM68cpShKoVIMF0xaRrQnTWyQLKkjVMx4euuN64kdfv6VTz25YrrLz3fMUSK6lzQRBx8oHJiMfBJ;
                  var61.m$$TZdLWGqc28JEwLCQyjmI2KZqqFWHG7Yct1O5ilGk15CC5Pzrz0N02lqp3gMxPZu9QIZjqx31WkkqqJJCPjGpAF5JCgXucLCtG(var62);
                  return;
               }
            }

            BlockPos var63 = this.m$$S6dey8t5CnnTQXhyL8yhuTFYL7U8hfaxW4VWXk4GmQSsq2LzR7Dk8V5IVlSXqRIDYQ6eNvT1ePlQntvDjnVaF65Xq2z7S2br7;
            Vec3d var110 = var63.toBottomCenterPos();
            int var65 = 1634881759 - (1503884276 | var1) ^ var1 >>> 1;
            ObstaclePasserModule var64 = this;
            float var10001 = var64.m$$eZWHwkmxTcggPhMpqxeq6H5FGvw0XuSK5dFJFTfUO2g3HRRc6cwkU1upRMfPPNLUuZp8luyCkzG9YrnOLUps9S3gwZxDjYqbu(var65);
            int var66 = 2036807123;
            int var10002 = (Integer.reverseBytes(var66) ^ var1 - 37) + 43 << 16;
            int var67 = 2036807123;
            int var68 = (var10002 | (Integer.reverseBytes(var67) ^ var1 - 37) + 43 >>> 16) ^ -1503884236;
            int var71 = Integer.reverse(var68) - 37;
            float var70 = var10001;
            ObstaclePasserModule var69 = this;
            Vec3d var112 = var69.m$$cu58nUKM9VceGQB7nT6dSEOjV66ky9rBp3zsl8fIqose9C6Cjd9CGefjvyWLeZIjSWTGv91uX9C9kv51Q3C1tU1WAkPuDt8oB(var70, var71);
            ClientPlayerEntity var72 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            Vec3d var5 = ((Entity)var72).getEntityPos();
            int var73 = (306852925 ^ var1 << 3) + 10902668 ^ var1;
            int var77 = Integer.reverse(var73) - protectionSeed;
            Vec3d var76 = var5;
            Vec3d var75 = var110;
            ObstaclePasserModule var74 = this;
            double var6 = var74.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var75, var76, var77);
            double var79 = var6;
            Vec3d var78 = var112;
            Vec3d var82 = var78.multiply(var79);
            Vec3d var81 = var110;
            Vec3d var83 = var81.add(var82);
            BlockPos var8 = BlockPos.ofFloored((Position)var83);
            Vec3d var126 = new Vec3d(var8);
            int var87 = ((-803088459 + var1 >>> 15 | -803088459 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
            Vec3d var86 = var126;
            Vec3d var85 = var5;
            ObstaclePasserModule var84 = this;
            double var120 = var84.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var85, var86, var87);
            long var88 = 4629700416936869888L;
            if (var120 > 32.0) {
               ClientPlayerEntity var90 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               this.m$$S6dey8t5CnnTQXhyL8yhuTFYL7U8hfaxW4VWXk4GmQSsq2LzR7Dk8V5IVlSXqRIDYQ6eNvT1ePlQntvDjnVaF65Xq2z7S2br7 = ((Entity)var90).getBlockPos();
               int var92 = (-884398474 ^ var1 >>> 4) - 1720569808 ^ protectionSeed & var1;
               ObstaclePasserModule var91 = this;
               var91.m$$nMASJWEv3USy87XG8kYRMj1tcSXgTP4DHp1k2W58Nhrco7JOlqqJ6rwpwJZIIutDnGUDreUii78WiD11mP66CMrD6DzidE6xV(var92);
               return;
            }

            BlockPos var9 = null;
            int var93 = ((-285062605 + (protectionSeed - var1) >>> 6 | -285062605 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
            int var10 = Integer.reverseBytes(var93) ^ protectionSeed;

            while (true) {
               MioType0042 var94 = this.m$$CJzGEjA2FztUcp8RSTKHRkUPiGgJXD2jJh45pm4Zd2H7t1ixafKqoc8aFuUlAUCmlD3V1pAubLrXegXqsVN6wgOx8XyslJeTp;
               Integer var95 = (Integer)var94.getValue();
               if (var10 >= var95) {
                  break;
               }

               double var97 = var10;
               Vec3d var96 = var112;
               Vec3d var99 = var96.multiply(var97);
               BlockPos var101 = BlockPos.ofFloored((Position)var99);
               BlockPos var100 = var8;
               var9 = var100.add((Vec3i)var101);
               BlockPos var102 = var9;
               BlockPos var121 = var102.down();
               int var104 = (-2081317916 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1);
               BlockPos var103 = var121;
               if (((MioContract1964)MioType1312.m$$qiVrG1ODQa89y9Ve7q8zfW5AzB43decCD9lWi7Gj1RRzbNHIiwZXTdlhk61o7B2aYPIi7MkA7LDFVY7WW76bAnzjuQlrMZUad(
                     var103, var104
                  ))
                  .isCollidable()) {
                  break;
               }

               var10++;
            }

            MioContract0829 var122 = MioClient.m$$ldRILZm6Ztco16WsU8DZLLM68cpShKoVIMF0xaRrQnTWyQLKkjVMx4euuN64kdfv6VTz25YrrLz3fMUSK6lzQRBx8oHJiMfBJ;
            int var106 = var109;
            BlockPos var105 = var9;
            BlockPos var108 = var105.withY(var106);
            MioContract0829 var107 = var122;
            var107.m$$TZdLWGqc28JEwLCQyjmI2KZqqFWHG7Yct1O5ilGk15CC5Pzrz0N02lqp3gMxPZu9QIZjqx31WkkqqJJCPjGpAF5JCgXucLCtG(var108);
         }
      }
   }

   private double m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(Vec3d var1, Vec3d var2, int var3) {
      long var4 = 4607182418800017408L;
      long var6 = 4607182418800017408L;
      double var13 = 1.0;
      double var11 = 0.0;
      double var9 = 1.0;
      Vec3d var8 = var1;
      Vec3d var10000 = var8.multiply(var9, var11, var13);
      long var15 = 4607182418800017408L;
      long var17 = 4607182418800017408L;
      double var24 = 1.0;
      double var22 = 0.0;
      double var20 = 1.0;
      Vec3d var19 = var2;
      Vec3d var27 = var19.multiply(var20, var22, var24);
      Vec3d var26 = var10000;
      return var26.distanceTo(var27);
   }

   private boolean m$$KUGsZLNNwcK2B1Gnw27ixQVDWSBTqeR17269yuC4QzriMkrOx119PXO61GMo9gZX3vNIgTDglOLkyEP1bNbHHGcIsvISInCVR(int var1) {
      if (this.m$$Glukr8qujVPaySBHChCuRdZerNOi68zICRxy7EmaW1fwBtp1YYuzxhMSCexmhMJJ1HkcccJm6taCEvWyKVCjgzR7qquj5iSwb > 0) {
         return false;
      }

      boolean var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.horizontalCollision;
      int var3 = -738384805;
      int var10001 = (Integer.reverseBytes(var3) ^ var1 - 37) + 43 << 16;
      int var4 = -738384805;
      int var5 = (var10001 | (Integer.reverseBytes(var4) ^ var1 - 37) + 43 >>> 16) ^ -1503884236;
      int var7 = Integer.reverse(var5) - 37;
      ObstaclePasserModule var6 = this;
      if (var6.m$$NY933HvAYozNVTq76GD7clu7jjLrPqvhzKmAW9R8sfJ2EzAVxjvZgfZ7wZi69roT7YPooY2tpuw7C3y7nWBLEZuCF3fSQ6gqC(var7)) {
         MioType0265 var10000 = MioClient.m$$hCvLIiZ09NBL6Zo1Qf2u7ektm3rNGVTQ6upZ4uBYg8FjaANwDpKnYvIH5h1V28yuJTwc7HNZ86jNXANBzDLTynYmWa7MkFymb;
         int var8 = (-413397459 ^ var1 << 3) + 10902668 ^ var1;
         int var10 = Integer.reverse(var8) - protectionSeed;
         MioType0265 var9 = var10000;
         double var26 = var9.m$$BjrKwy8dZu7FyeWmA1w0EC1yfBniTONKRiLu00G4AWIWxP3XaXkp7rHlUwKUrczMVNMAmPRUYkOiPM3guZU3t6LxEweYhpv2x(var10);
         long var11 = 4624633867356078080L;
         if (var26 > 15.0) {
            var2 = false;
         }
      }

      if (!var2) {
         MioType0096 var27 = this.m$$Dc9qlLhFi4N38k6Z6osFiRWCasJV80i5Q9tM4wOvT0iRniMnjGlEKOw65gUE2PTsWAFBuCkgcOrjZidcoZM2zw7E7qGmxr8jw;
         int var13 = -803195794;
         var10001 = (Integer.reverseBytes(var13) ^ var1 - 37) + 43 << 16;
         int var14 = -803195794;
         int var15 = (var10001 | (Integer.reverseBytes(var14) ^ var1 - 37) + 43 >>> 16) ^ -1503884236;
         int var17 = Integer.reverse(var15) - 37;
         MioType0096 var16 = var27;
         if (!var16.m$$b4EgApKwtKDWGVRaNxOCRQgSORKiHUng67i8xxF30aMu5fhoImPcxBJjfeqzkcuhaQw2HU2aQNMZczJlJgomy4j9UUtmAHZCD(var17)) {
            int var18 = (-1639769406 ^ var1 >>> 4) - 1720569808 ^ protectionSeed & var1;
            if (!MioType0342.m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK(var18)) {
               MioType1463 var28 = MioClient.m$$C90DhUSfEvs5qHzNLPNmsCkye88E4rJecGr7UkMvUBW3mQ6Cc3moMWMfdjcjyBuiJyuRGYwr9kVLRKtTfGWNiAsWhz0NFPijP;
               int var19 = 999383000;
               var10001 = (Integer.reverseBytes(var19) ^ var1 - 37) + 43 << 16;
               int var20 = 999383000;
               int var21 = (var10001 | (Integer.reverseBytes(var20) ^ var1 - 37) + 43 >>> 16) ^ -1503884236;
               int var23 = Integer.reverse(var21) - 37;
               MioType1463 var22 = var28;
               if (var22.m$$CtB2XCP27uAeYwtZfMzk9ClURJv5ZcXmVrREUVTnJZZ0TCGrihmTrlDzvCjeDbfqGBZ55w9YRRzu3oeurstbyupG8DxvAKZpO(var23)
                  > ((133878024 ^ var1 >>> 4) - 1720569808 ^ protectionSeed & var1)) {
                  ClientPlayerEntity var24 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  if (((Entity)var24).isOnGround()) {
                     ElytraFlyModule var25 = (ElytraFlyModule)NativeBridge.module(ElytraFlyModule.class);
                     if (var25.isToggled()) {
                        return true;
                     }
                  }
               }
            }

            return false;
         }
      }

      return true;
   }

   private void m$$d2YieJw7TmtPxXhRY5KgcP5reDrGePPRpStcUb5ajhsicFJiRAnoWiGoTdJy2tPEvfb6X9mm47nhlTQHEyMoY5Wpe2BZNXq3x(int var1) {
      MioContract0829 var2 = MioClient.m$$ldRILZm6Ztco16WsU8DZLLM68cpShKoVIMF0xaRrQnTWyQLKkjVMx4euuN64kdfv6VTz25YrrLz3fMUSK6lzQRBx8oHJiMfBJ;
      if (var2.m$$WHF2NeNNdDAKVpggxN1fDLpGKQy36bOqkXNwWa2UbnN7A4u3ZEuze9Yo0UTOOkUMZY4ptbsUEpKSlaF57MK1YIHs08rO1rvyA()) {
         if (!this.m$$OI5ZdmAeyCePG483HFmYbO2GTuopJbjNWgiqsa6Jo4nc2I68p5Wrbo1ubrCrDrszYWQCUCjWXgxi16WZ6vKSFbKBB0043wetw) {
            this.m$$OI5ZdmAeyCePG483HFmYbO2GTuopJbjNWgiqsa6Jo4nc2I68p5Wrbo1ubrCrDrszYWQCUCjWXgxi16WZ6vKSFbKBB0043wetw = true;
            int var5 = (int)(1277334059L ^ var1 >>> 8);
            boolean var4 = true;
            MioType1463 var3 = MioClient.m$$C90DhUSfEvs5qHzNLPNmsCkye88E4rJecGr7UkMvUBW3mQ6Cc3moMWMfdjcjyBuiJyuRGYwr9kVLRKtTfGWNiAsWhz0NFPijP;
            var3.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var4, var5);
            int var8 = ((-1573168802 + var1 >>> 5 | -1573168802 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
            boolean var7 = false;
            MioType1463 var6 = MioClient.m$$C90DhUSfEvs5qHzNLPNmsCkye88E4rJecGr7UkMvUBW3mQ6Cc3moMWMfdjcjyBuiJyuRGYwr9kVLRKtTfGWNiAsWhz0NFPijP;
            var6.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var7, var8);
         }
      } else if (this.m$$OI5ZdmAeyCePG483HFmYbO2GTuopJbjNWgiqsa6Jo4nc2I68p5Wrbo1ubrCrDrszYWQCUCjWXgxi16WZ6vKSFbKBB0043wetw) {
         this.m$$OI5ZdmAeyCePG483HFmYbO2GTuopJbjNWgiqsa6Jo4nc2I68p5Wrbo1ubrCrDrszYWQCUCjWXgxi16WZ6vKSFbKBB0043wetw = false;
      }
   }

   private float m$$eZWHwkmxTcggPhMpqxeq6H5FGvw0XuSK5dFJFTfUO2g3HRRc6cwkU1upRMfPPNLUuZp8luyCkzG9YrnOLUps9S3gwZxDjYqbu(int var1) {
      RotationLockModule var2 = (RotationLockModule)NativeBridge.module(RotationLockModule.class);
      if (var2.isToggled()) {
         MioType0042 var3 = ((RotationLockModule)NativeBridge.module(RotationLockModule.class)).m$$2oKGggoHv9mrMG5u6kEPg9yh3ew57pLmr8xi02tjEBmUNQl2adUhfxSzieV6FUrzwtNVvzpM1P7YhOzua2gUGciCdYjM4vvJS;
         Boolean var4 = (Boolean)var3.getValue();
         if (var4) {
            MioType0042 var5 = ((RotationLockModule)NativeBridge.module(RotationLockModule.class)).m$$9DNO2LCTm9WMQmQkOhuJwygC9qLM3ZbFwgzQH3oPqwfV3JlovX3izWwXJQW4CH6aqY3OCDGMtjtZFZRJjvTPGZKzRuQYHCTpu;
            Boolean var6 = (Boolean)var5.getValue();
            float var10000;
            if (var6) {
               MioType0042 var7 = ((RotationLockModule)NativeBridge.module(RotationLockModule.class)).m$$YBy32G5opocnyRJjZPoTMHAu8P5OF2qLqPGg3ASoSRoPtPeYOQ1ZlMZ0RXS7drtTaf1S74FXPJatU9LckCfM4C4yzzpwD4l7x;
               Float var8 = (Float)var7.getValue();
               var10000 = var8;
            } else {
               RotationLockModule var12 = (RotationLockModule)NativeBridge.module(RotationLockModule.class);
               int var11 = ((-1387351773 + var1 >>> 15 | -1387351773 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
               float var10 = this.m$$luaKuZRZq39NTdMDk9KwocWDe8Te7GOuDMC1X9RFzkumAeYkvD8DpQcQvnj2TF1menYPBgRhI6c9ZErt5boIx7PCx65hxvI6Q;
               RotationLockModule var9 = var12;
               var10000 = var9.m$$GqXNTmOMxryUax87jqv1B4srsK4XOZhzdlKzFtUTXjkJ8fsWrHPsnzdC7VkNMVbCzyPxMfJhMNnRSHBp8qhMq2wVOvHEHuTWH(var10, var11);
            }

            return var10000;
         }
      }

      return this.m$$luaKuZRZq39NTdMDk9KwocWDe8Te7GOuDMC1X9RFzkumAeYkvD8DpQcQvnj2TF1menYPBgRhI6c9ZErt5boIx7PCx65hxvI6Q;
   }

   private boolean m$$LqwNV86Ud8sRnjAw8EAHGZv4gyNdYJwo2kUxaQns7RrqU0RVRKMJdlY5YURNQgxCZCfuEp4WmOOVmgvBomx2CTfmFaARR5LP3(int var1) {
      ClientWorld var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      ClientChunkManager var2 = var3.getChunkManager();
      ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ChunkPos var10000 = ((Entity)var4).getChunkPos();
      int var6 = (0 + (var1 & 3) ^ 0) - (var1 & 65536) ^ 0;
      ChunkPos var5 = var10000;
      Stream var11 = ChunkPos.stream(var5, var6);
      Predicate<ChunkPos> lambdaLocal8 = var1x -> {
         int var4x = var1x.z;
         int var3x = var1x.x;
         ClientChunkManager var2x = var2;
         return ((ChunkManager)var2x).isChunkLoaded(var3x, var4x);
      };
      Stream var7 = var11;
      if (!var7.allMatch(lambdaLocal8)) {
         MioType0042 var9 = this.m$$rQ6s9rZ62htQRDcicm2FVM22J1banURvVJx3k9pkSML5qZU63i4C2pIZVUw8KSLmkz27K212bWqTAYDlVi7Eg4437ufyCH6nd;
         Boolean var10 = (Boolean)var9.getValue();
         if (var10) {
            return false;
         }
      }

      return true;
   }

   public boolean m$$Vqs64G6FFwZND0qalTfCrtywXfACVzzlRm03L8upbVgXZeNNvyqL2jNkIGryaf97UzodqAVRone4b0ybtx8DsJPJ2VJTC4Kag(int var1) {
      if (this.m$$Bu6sGw1Q5bKWxungbzw33mL2iFqj1rWZX76KesYseUXJZPJwqN3SDIpAAtjCcSD5v1LH5QnMTdeGarQx0sY9Ghh8q7uPSi2zZ) {
         ElytraFlyModule var2 = (ElytraFlyModule)NativeBridge.module(ElytraFlyModule.class);
         if (var2.isToggled()) {
            return true;
         }
      }

      return false;
   }

   public boolean m$$CZthN0o0Bd30yTCaw0pJ36WrQMVMGyyzNWSrw1ircAebhA6H9Bj7KEYui0FD9WsIKX5wVlxL1C22rbFYBQ1HzqcRW1nce2hUJ(int var1) {
      MioContract0829 var2 = MioClient.m$$ldRILZm6Ztco16WsU8DZLLM68cpShKoVIMF0xaRrQnTWyQLKkjVMx4euuN64kdfv6VTz25YrrLz3fMUSK6lzQRBx8oHJiMfBJ;
      return var2.m$$WHF2NeNNdDAKVpggxN1fDLpGKQy36bOqkXNwWa2UbnN7A4u3ZEuze9Yo0UTOOkUMZY4ptbsUEpKSlaF57MK1YIHs08rO1rvyA();
   }

   public boolean m$$NNQMUKHGam3GXC1pv6uFm2rUwxa18bZxY0m0B8e2Nvo2zLcgNtIwGXFMNLxOTfZQ1Qmy00ow5QUhwHC4cSmEci1MJuTuewXT6(int var1) {
      ObstaclePasserModule var2 = this;
      if (!var2.isToggled()) {
         return false;
      }

      int var4 = ((-1882780890 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (-1882780890 - (protectionSeed ^ var1) ^ var1 + 31) << 19) ^ -1503884260;
      ObstaclePasserModule var3 = this;
      return var3.m$$CZthN0o0Bd30yTCaw0pJ36WrQMVMGyyzNWSrw1ircAebhA6H9Bj7KEYui0FD9WsIKX5wVlxL1C22rbFYBQ1HzqcRW1nce2hUJ(var4);
   }

   private void m$$nMASJWEv3USy87XG8kYRMj1tcSXgTP4DHp1k2W58Nhrco7JOlqqJ6rwpwJZIIutDnGUDreUii78WiD11mP66CMrD6DzidE6xV(int var1) {
      ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      float var10001 = ((Entity)var2).getYaw();
      int var3 = (-1665249465 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1);
      float var4 = (var10001 + Float.intBitsToFloat(var3))
         / MioType1173.m$$K1ZKT9u1NACzxRYc0h3EcACKkzPKTw7iuhzF3xrGxx43FoEjSSyaW6ZekEILGmxdPSPAjTqskdFfSl4fLg3e90zsTF3kfrR8g;
      this.m$$luaKuZRZq39NTdMDk9KwocWDe8Te7GOuDMC1X9RFzkumAeYkvD8DpQcQvnj2TF1menYPBgRhI6c9ZErt5boIx7PCx65hxvI6Q = Math.round(var4)
         * MioType1173.m$$K1ZKT9u1NACzxRYc0h3EcACKkzPKTw7iuhzF3xrGxx43FoEjSSyaW6ZekEILGmxdPSPAjTqskdFfSl4fLg3e90zsTF3kfrR8g;
   }

   private boolean m$$NY933HvAYozNVTq76GD7clu7jjLrPqvhzKmAW9R8sfJ2EzAVxjvZgfZ7wZi69roT7YPooY2tpuw7C3y7nWBLEZuCF3fSQ6gqC(int var1) {
      if ((int)this.m$$luaKuZRZq39NTdMDk9KwocWDe8Te7GOuDMC1X9RFzkumAeYkvD8DpQcQvnj2TF1menYPBgRhI6c9ZErt5boIx7PCx65hxvI6Q
            % MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl
         != 0) {
         return false;
      }

      ElytraFlyModule var2 = (ElytraFlyModule)NativeBridge.module(ElytraFlyModule.class);
      if (var2.isToggled()) {
         MioType0042 var3 = ((ElytraFlyModule)NativeBridge.module(ElytraFlyModule.class)).m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
         if (var3.getValue() == ElytraFlyModule.MioEnum0824.BOUNCE) {
            MioType0042 var4 = ((ElytraFlyModule)NativeBridge.module(ElytraFlyModule.class)).m$$uda5MRvcqw8Ry2iXqt7BsBQKgxAhxN8kPd586Sv7IIJ6XN1spNJVhCH93io2JbAEkTW2MDmRxxdfFelGoYMUzmtY31qyjAj2N;
            Boolean var5 = (Boolean)var4.getValue();
            if (var5) {
               return true;
            }
         }
      }

      return false;
   }

   private boolean m$$YGndxdYUUl40HsfsAgVoMBrm3khoY8QzOcWn84N4msRgvxYCsvDyV08zqcKBsCv7CWISPVIFXo7w5QZVTMmGbc8a6PxC63n4w(int var1) {
      ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Box var2 = ((Entity)var5).getBoundingBox();
      double var3 = MioType0725.m$$xKPTRfnvQ8e4cz8ltPsNjeMSRqX6qYDZAym2ckjvL1SuMNERu9ZP8Q9kJlUWkVk0WDxEd58tlgc3NilDUuOsy2cFNjylvGtAb;
      double var11 = var3;
      double var9 = 0.0;
      double var7 = var3;
      Box var6 = var2;
      var2 = var6.expand(var7, var9, var11);
      Box var15 = var2;
      ClientPlayerEntity var14 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ClientWorld var13 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      return !((CollisionView)var13).isBlockSpaceEmpty((Entity)var14, var15);
   }

   private float m$$zIUtBi5dzBxpVNBmnpXDSpc4vuUTTTSMKO0JwzlKNZj9mvbZcUycZ3YiwCo4wkEgitYOAg2jKgSJeqOkrO73Wj68hGqEPN2xB(int var1) {
      int var2 = ((945102047 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (945102047 - (protectionSeed ^ var1) ^ var1 + 31) << 19) ^ -1503884260;
      short var10000 = 5954;
      float var3 = 0.0F;
      long var10001 = 4013631188857073828L;
      float var11 = this.m$$luaKuZRZq39NTdMDk9KwocWDe8Te7GOuDMC1X9RFzkumAeYkvD8DpQcQvnj2TF1menYPBgRhI6c9ZErt5boIx7PCx65hxvI6Q
         / MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl;
      float var4 = Math.round(var11) * MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl
         + MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl;
      float var13 = var4;
      float var12 = 0.0F;
      Vec3d var5 = Vec3d.fromPolar(var12, var13);
      ClientPlayerEntity var14 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      BlockPos var6 = ((Entity)var14).getBlockPos();
      double var15 = var5.x;
      double var10002 = Math.ceil(var15);
      double var17 = var5.z;
      double var23 = Math.ceil(var17);
      double var21 = 0.0;
      double var19 = var10002;
      BlockPos var7 = BlockPos.ofFloored(var19, var21, var23);
      int var25 = (-1765448167 ^ var1 << 3) + 10902668 ^ var1;

      for (int var8 = Integer.reverse(var25) - protectionSeed;
         var8 <= (((941612255 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (941612255 - (protectionSeed ^ var1) ^ var1 + 31) << 19) ^ -1503884260);
         var8++
      ) {
         int var26 = var8;
         int var9 = Math.abs(var26);
         int var28 = var8;
         BlockPos var27 = var7;
         BlockPos var30 = var27.multiply(var28);
         BlockPos var29 = var6;
         BlockPos var10 = var29.add((Vec3i)var30);
         BlockPos var31 = var10;
         if (MioType1312.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var31) && var9 < var2) {
            var2 = var9;
            float var35;
            if (var8 > 0) {
               int var32 = ((-1167268325 + (protectionSeed - var1) >>> 6 | -1167268325 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
               int var33 = Integer.reverseBytes(var32) ^ protectionSeed;
               var35 = Float.intBitsToFloat(var33);
            } else {
               int var34 = (-1069481984 + (var1 & 3) ^ 0) - (var1 & 65536) ^ 0;
               var35 = Float.intBitsToFloat(var34);
            }

            var3 = var35;
         }
      }

      return var3;
   }

   private Vec3d m$$cu58nUKM9VceGQB7nT6dSEOjV66ky9rBp3zsl8fIqose9C6Cjd9CGefjvyWLeZIjSWTGv91uX9C9kv51Q3C1tU1WAkPuDt8oB(float var1, int var2) {
      float var6 = var1;
      float var5 = 0.0F;
      ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var3 = ((Entity)var4).getRotationVector(var5, var6);
      double var7 = var3.x;
      double var10000 = Math.abs(var7);
      long var9 = 4576918229304087675L;
      if (var10000 < 0.01) {
         double var16 = var3.z;
         double var14 = var3.y;
         double var12 = 0.0;
         Vec3d var11 = var3;
         MioType0527.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var11, var12, var14, var16);
      }

      double var18 = var3.z;
      var10000 = Math.abs(var18);
      long var20 = 4576918229304087675L;
      if (var10000 < 0.01) {
         double var27 = 0.0;
         double var25 = var3.y;
         double var23 = var3.x;
         Vec3d var22 = var3;
         MioType0527.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var22, var23, var25, var27);
      }

      double var34 = var3.z;
      double var32 = 0.0;
      double var30 = var3.x;
      Vec3d var29 = var3;
      MioType0527.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var29, var30, var32, var34);
      return var3;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u00da\u00d1r\u00046\u00ee/\u00af\u00a3\u0004.\u00fc\\\u00be\u00e1E\u00d5\u00dc\u00f0\u00ff\u00c4\u00b4\u00bbf\u008c\u0087\u00d4\u0010\u00f9t\u00de\u00ab\u00c211\u009a\u0010\u00fa#\u0010\u008dz\u00fc\u00f2\u00b3\u00c1a\u00d1Ur>\u00db\u00e3\u00e0\u0006=7f\u00df\u009aY<\u007f\u00db\u00f4\u00d6wW\u00a4BUi\u00e1\u00a8\u00db",
         "\u008a\u00ea\u0084\u0007\u00ecy\u00bcE&\u0000\u00ed>\u00c5\u00a8"
      };
      e = var0;
      String[] var1 = new String[2];
      f = var1;
      long[] var2 = new long[]{
         -3920184066136989671L,
         6710849214055690402L,
         831444296060976335L,
         -7762069030706697039L,
         4116425268807401151L,
         -4374963489454700155L,
         1612664259774098160L,
         -5539298265473623309L,
         5403014739017786077L,
         5442040811237900459L,
         -1326761024744514874L,
         3039802621791666920L,
         -1315921845396715899L,
         4974874708507050780L,
         4986337034973901329L,
         -6694048449511588962L,
         -6994111273546030470L,
         -5984105148283737900L,
         802555248149542826L,
         -403314906234731804L,
         -8377366756287341947L,
         -5246709525316546699L,
         7670923271969120742L,
         -9017200663393521124L,
         -3188812170390681824L,
         -2006984479803477229L,
         7495259536824659457L,
         1941781035837680370L,
         1671001103907705992L,
         -1526334225136187347L,
         2450801485017347057L,
         -613480385854105821L,
         3584429036803596213L,
         984750213929847629L,
         1876351099103530600L,
         7453875674370501107L,
         7528584374906149139L,
         -7426917409618038938L,
         8136486931500510719L,
         -1549771663990628706L,
         5911663199074178462L,
         8572278791193678514L,
         -2470517072527430041L,
         -7298851263186534133L,
         -4356549329486063939L,
         7554421491434171715L,
         6095213533330302106L,
         6667207838849480594L,
         7330064709623636003L,
         -4352367684686676715L,
         5418500799901621528L,
         -1300390781481669952L,
         1524473780374603976L,
         119683682259675783L,
         -2861023958531387029L,
         -4707732449582328763L,
         -42225471388894199L,
         -6261360091861140567L,
         -8023836963718260189L,
         -28959785051692277L,
         7570057236095516916L,
         -1629797155360519799L,
         8296203089163595629L,
         6915562905781070565L,
         -5555805688295629740L,
         3051300863560986453L,
         -1848267044209634036L,
         -4880687100841713130L,
         5847163006524047416L,
         -2529756999560003867L,
         -3722053214111817749L,
         1948194106349785884L,
         -4477273458380930841L,
         -4400860023871591420L,
         -2378951588533847780L,
         -5396406661847955693L,
         -2912252111071142582L,
         -3748958635726003702L,
         3038431484145818423L,
         3303916828887422883L,
         1421599312479415842L,
         5031157184565841522L,
         -3394243979593272102L,
         -5578665313696685593L,
         -6371168947873894024L,
         3603337463486745238L,
         -7799309411903166968L,
         -3054114579645779751L,
         423560509660439681L,
         5859834582319681393L,
         5162603384047325349L,
         9114511409182187961L,
         -447496345425915133L,
         -2715088734713291763L,
         -7734740112195479967L,
         -8997315236365609910L,
         -4869406810527965677L,
         4337838385444681354L,
         -7471048149690263754L,
         -8377082320772789982L,
         -4419738800535970426L,
         -7892108925832017039L,
         -7238415908350257135L,
         7519272106072296416L,
         -3738478513807561619L,
         -414672694360886228L,
         -785285695383285286L,
         -6499273083428533362L,
         1368902977013679915L,
         -4079070054714023105L,
         7872820448893172876L,
         5591054870576626464L,
         -7640617149222572423L,
         4171052186149663529L,
         -8987948463956187222L,
         -7525059297824840114L,
         6138801522409803657L,
         -5893999183328735957L,
         -1710712959751905410L,
         6177258914810625811L,
         -756229507214247121L,
         -8341186967781583331L,
         7520547443236241560L,
         6502003187351921209L,
         7647920622137713336L,
         4498733261514694787L
      };
      g = var2;
      Integer[] var3 = new Integer[126];
      h = var3;
      long[] var4 = new long[]{
         -4997463755976985404L,
         5891416934048371467L,
         1106616819483662806L,
         220708682716840691L,
         7832885641914443382L,
         884646441537783511L,
         4149428931565693723L,
         3412326806104203546L,
         2115740074484961822L,
         1349356924947445188L,
         7553276144764121505L,
         949719792381300783L,
         6610646697947774467L,
         4479346222395462216L,
         2950165365391549236L,
         8467871213247599344L,
         2288229233223537148L,
         5321810335335045240L,
         6120479636148778696L,
         4389657461183890959L
      };
      i = var4;
      Long[] var5 = new Long[20];
      j = var5;
      Object[] var6 = new Object[]{
         "\u0007E>\u001b(3\fJ/TD0\u0002H-\u001bh",
         boolean.class,
         "JLJ\u001d8|AC[RP|OLH",
         float.class,
         "gS\u0012t\u0019KiZU|\u001eP$[\u0018=1t9\u0007~_\u0018FX\u000er\\@GdaEq\u001e\u0017\u007f\u000fHU'GFZ^K\u0014H?^w/\njdZXaDpIY^kE\u0012AYD}\u001eOB{rK\u001eQ2\u0003M~:\u0011i}\u000bIE\u0014{e\u000bS3T2wSX\"WRBQZ\u0015\u0010=Z\u0004O(",
         "\u0019lR0l\"\u0017e\u00158k9ZdXys'3c3\u0012d:>;\u001d'S!@_\u0017)\u007f\u0017#s\nh},\u0005X&kJ\u000f\u001c}/4r=5P+5K\u001dBE\u0013\u000e]/\u000eAN\u0012`8&Z\u0018e4\u00043Q:\u001fg\u0006\u0005F\f1p:9\\I\u0014M&71\u0016?<!\u0000OL3c\u0018\u001c9NeR",
         int.class,
         "\u0013=T\u0006-4\u001d4\u0013\u000e*/P5^Ot\f0\u0002\u000e1w:;2C\u001cwbLj\u0012\u0000\b!\u0014(.%\u00124M\u001d2,\f+\f?\t%72\u0007\u00156\b-\u0016$(\u0011\u001e\u001e5F0J\u0018p3:4H:%\u000e\n\f<_\u000501;\u001e\u001b\u0002i$\u000b\".\u001c\u000b7\u0000C-\r\u00101`L\f5#\u00137\u001d\" ",
         "I[`\u00142HBTq[SFI_u\u0001",
         "n'\u001d]\u0003Be(\f\u0012\u007f[j(\n^AK",
         void.class,
         "v]JNzz}R[\u0001\u0007bnURH",
         "0r\u00140kc>{S8lxsz\u001eyRX\u0017&T>5v\u0017xH?0A(mI$s}?{\bk;A\u001aB~\u0014W]\u000fP~\u0014JNo%\u000b\u0017[]nt\u0002eTo)vc0tH4B\r\u00193?\u0018qLiK8dyXdt5\u001e\"\u007f-FVi#\u007f\u0004WY$]ioKXkAB*P",
         "p+>+'\\~\"y# G3#4b\u000bpj\u000bu*\u0005\u0005R#Uu\"tr*A \u0000\u000b+\tt-7boyg2{]\u007f=x\u0010\u0007vS(v\u0001\f|_ye,\f|E\nw,/`n/D\u0001\u000fdX9y~\u0003zL,{\u0007\u0004\u0004/)x\u0010xji\u001eZ*)U)\u001b'\u000b\u0002VIwU\u000b\u000f",
         "1Bg\u0000J\u0014?K \bM\u000frJmIr\u00157T=]E\u001a=\u007f\b\u0018`!\u001a\u0016!\u0017kH\u001do\u0005/J\u0003\u0006s:\ns+*T\u0007\u001cg\u0013k\u0016#Tl\u0012/v=\u0000v7;\u0014\u0005\u001bH\nh_z\u0007\u0012\u00131sqY{N>e(\u0004tJ\u0006J*\u001e\u0011-;v<.eL\u0017\u007f\u001d'j\u0016\u0015M\u000f=K",
         ".DD>6k.DSb:d4\u000fS|:q3~\u0007$m",
         "\u001b\u001c%\b\u0016u\u0015\u0015b\u0000\u0011nX\u0014/A+.%7;\u0003Gl2(l\u001c<\"ELbU\u0011U\u001f\u0012m\u0015\u0011C.\u0001R4/xB\tGS(p\u001e\u0015_\u0001.C\u00108L\u000f>bN\u001fJ\u0004\u0015)?.{+2s%\u000e<RG-=\u001dZ\n\u0018w\u00044a\u0006\u0011M \u000b^\u000b\u0016]#)@\u0001Fj3L{7\u0016",
         "7]asnJ7]v/bE-\u0016v1bP*g#n2",
         long.class,
         "5iH(@\f5i_tL\u0003/\"_jL\u0016(S\u000e5\u001e]",
         double.class,
         "N*\u001e4g\u000bN*\thk\u0004Ta\tvk\u0011S\u0010X)2P",
         "vR',JDx[`$M_5Z-eH@\\\u000484iD)X;2jG\u007f~g-MMVXD\u0014k\u007f#[B\t\u001bmlVX\nOh#GAwhGa~C\u0002a@VqzxwZnDG'eB}\u0001`+tq-Ad7TEc^H,REAFg\tpey\u0003x8P|I_h\u0012d",
         "\u001e\u0015bU?z\u0015\u001as\u001a\\w\u0000\u001c",
         "$7{ \u000fI/8johK:3j$S",
         "V78LAMV7/\u0010MBL|/\u000eMWK\r~V\u001f",
         "K\ne}Y\u0010@\u0005t23\u0013T\t\u007fy",
         "gjmgI*ic*oN1$bg.i\u001c3E\bxAsxHp~s$Y6!RM\u0016iM%PG\u00102^\u0015}l\rI97Ar\u0006}X\u000fzFt[^\f?n\b^9\f@t=o_:3f\u000b\u007f=\u0012f\u0016\u0010?Mp@Q\u0004r|\u0000LJ#\\i1CN$NE.R\u0015\tZ\\7GX",
         " [m~b\u001e.R*ve\u0005cSg79\u001d/t+!y\u0005\"j\"`=\u0015\u001dzs\"O\u0003\u0002k\u0001$80{P.TF+\bH) S\u001a$Z/{l=!g3Vr\u0019\u001fv6XN\u0017\u0015P\u0000d9\u0001\fJ\b%R\u00149N;zr\u001f\u000bt+{R\u0007\u001fgrFmDy]/WR\u0002.k\u0010GX",
         "85H1ua6<\u000f9rz{=BxnX/<W$HK\"7R2/l\u001bfV)DW#!R3]>fh\u0016\u0016[\u007f\u0019&\"l+Y\"\u0011#0mG\u0017\u001a_.kk<\b\u001e2Wd<!^\rH=8#Q9Vb\u0018d\u0001\u000bwa?\u0002\u0002;jjd;7\u0019L\\cb\"lE7\"\u001f\u000f\nh",
         "^\u001d4\u001febP\u0014s\u0017by\u001d\u0015>VcI\u00056(\u0004\\d|JJ\u0015GXI\u0015y=\u007f[W\u001a@BI5Q>OA]Y\u000b(]\u0013g`I\u0011R+HF}\tUGHF}\u0002-\u0016h:\u0002JX'4i\u007f<u\u0013vZu1vK|<I\rp\u0016^B\u007f\u0002X$xe~\u001f/(HY\n\u000bI\u0007Z",
         "\r(\u000fi\u001a\u0019\r(\u00185\u0016\u0016\u0017c\u0018+\u0016\u0003\u0010\u0012ItO",
         "|hG\u000ban|hPWmaf#PImtaR\u0005\u00164",
         "G{\u001dq4#G{\n-8,]0\n389ZAXm`}",
         "V\u0017\u0012%\u00045X\u001eU-\u0003.\u0015\u001f\u0018l\u001e5l\u0013K-\u000eb\n\u001aJ\u001f;mU\"h<\u0018\u001byBX1\u001a\u0016\u0003\u0000O>\u0001?R:\r8\u0004iw0k*$4\nKZ{\\\u0010R\u0001l\t:6h\u000bf;\u001d\bU\u0010q/\u0000;bC\u000fp5m\r<zy5kb\u0003i\u0004\u0017(S?I<\u0018\u000e\u000f\u0010\u000e.U",
         "N\u001daphrN\u001dv,d}TVv2dhS''k<-",
         "^\f/hq>P\u0005h`v%\u001d\u0004%!iaF.L\\p!\u007f0[a-\u0004b%QAZ t%xw[\u001cq9o1u!c\u0013oKN7\u0002\u0006IB~\u0003\u0002_dfB\"`Qn2+\u0004z!bkL\u0013u+q7z:A[saB9\u00071y_P:\u0005.cRk:j\u0011q7p4\u0004\u001cuMI",
         "\u001fEeVC`\u0011L\"^D{\\Mo\u001f\u00137!u(n[:8q>|`dAM?\u000fH`4i:Lz\u007f!Azyxe\u0011k#H|u9d\u001cu\\~0t}YFJ:C.loI\u0016g\u007fzFz\u0006J#IZk\u001eq\u0001iof\u0002N1T\u0012HFs\u0019nx8:SsnsLEK<Hf",
         "7]\u00151Iv9TR9NmtU\u001fxcU\u000e~Jh\u0018N8rS)\u0013z\u0012hy\fx_+~BnROmH\\\u0017j(<mC\u000bnu#\tV0tL\u000b{|\u0010L@\u0000@\u000f?S)<AB\nDR\fnO/\u0013^#M}\u0016in,\\P\fwj\u0014r_8SP\u0016YOoxu?mCl\u0011",
         "[yZ\u001a\u00016Up\u001d\u0012\u0006-\u0018qPS^\u000bbX8&2\u0018gN<A$nbD.>\u0005,zZ \"\u000f\tu(<.%!\u0002F\rN#\nBW\u0001\u0019\u001a,}i;\u001e/0\u000f{A\"\u00053Y\u007f,\u0012\r\u001b|-?5\u0019#gN\u0007\u001a+/O*\u001a\u0015& |h\r>=\u001eoX\u00003\u001f\u001a\u000fpE'\u0010",
         "C^lx\\PMW+p[K\u0000Vf1\u007fgc|\u0010QarOr&B\u0001HXo7OoL\u001aj'B\rnz\\\bb~JLK5$mIMH5L\u0007|F\t\u0004SC~HC\u0005TFYoLt#w}wr6g\u0006\u0007Zq\u001b|Tven\u0017Qwpjb\u0003{`Ud_5@\u0003|j\tpe{",
         "B\u0000C\r\\\u0007L\t\u0004\u0005[\u001c\u0001\bIDL,K]\u0003\u0006S_wSX7[ k. &[!W\u00139P\u0000=\u00173\u000eQ\\\u0004z$]\u0002s\u000b_\u0004'$Q\u0011n)$!v\u001c\u001b/\u0018\u0007G\nMP\u001e,t2\u001d\u001f\f\bz\u0000{\u0013*2d\u0010N\r?\b\u0003\u0000E\u0006T\"c]M)>+E\u0006N];\u000eq",
         ".Qf\u0004^\u00120Y|K\u0016\u0012*Sd\f\u001f\tjve\u000b\u0013\u0013-_~",
         "]l6&nhSeq.is\u001ed<oJ2JOP\u001c7UgFo-CK^<!\"H@\u007f=Z\u0012\u007fRs>v/H4H<h,c`\td\\\u0003JCXjZ:W5xgk:}aU\\,#0Mr~O-o]\u0003hWySD\u0005jy\bBj}|\\\bI>ZgP'qNaAN B",
         "8Z",
         "eK\u0018\u000bnseK\u000fWb|\u007f\u0000\u000fIbixq^\u00164.",
         "t1kwsVt1|+\u007fYnz|5\u007fLi\u000b,l-\r",
         "z3\u0013\u001bzcz3\u0004Gvl`x\u0004Yvyg\tU\u0007#2",
         "q\u001fqnbNq\u001ff2nAkTf,nTl%4y=\u0014",
         "\u001b`F[,X\u0005h\\\u0014qY\u0003dQW,~\u0005sU[o",
         "Kfp0d!Unj\u007f,!Odr8%:\u000fWt4.=Bfr4",
         "IoW7\u0012^\u00183H+\"P@vp FLK\n\u0012-\u001fWTp\u00147K\t&",
         "L0$ynP\u0015 %{\u0012\nH2t#~8\u001au-t#oE7k*t\u0015^.v<\u0012",
         "l~Fw^\u001bo}\u0004o#\u0006mk^qO4;*\u000e-\u001bc<s\u0003pQ\u0019:iW.#\u000fio_k[\fj-G\u0016",
         "02?\u001f?\u000bu6~\rO\u0016o/H\u00143\fU4L\u0011(\u001euS>\u0011r\u0011{)8\u000b&O\tiz\r6\u00144>f\u001auw",
         "p\u001eOr0+z\u0005IuN~?XI*\u007fUnH\u001a\u0007)dW6\u0015\u000e\rDO\u00197*tTQH\b.#%nD\u0012(\u000fQH66\"(VH%\b=\bjl\u0005\u0019\u0000$Z.\u0011\u0017\u00033{r:>\u0013%`a.\u001e4\tK\"*\u0014\r\u0017T\"\u0011:|\u0013_|\b\u0018\u0015\u0004CqJ1#1RK=\fMqv}\u001bL+*e}\u001bu",
         "\u000ef1]KFE~mN7G\u00134\u0017JHda(mn[\u0012DB5Q~]\u000fU\u001asxpA$<BqNnZ,T\rAbh:jQY\u0000B)Jj\u001aeF\tpr`S|\u0002\u000ef\u007fe^\n\\GimS=NzZ\u0003G6tp|Zw-yPGO\"\u0018oYGqq\u001aim\u001f{@h3\u000bF\u0002~!I\r\\V S\n^]QuoM\r^M\u0018",
         "0\u000e\u0019N\u0004-{\u0016E]x,-\\\ta%5K\u0011FL\n\u0003q\b%f2,g\b+l#1jL\u0005]%\u0015], e;\u000e92\u0004R\u001c\nG\"\u0019\u0011\u001d7k\"\u0010}\t\"SK*A\u0007\u0002fL\u0004C5&`\f*g1&;\u00128O#\u000bl\t<C\u0002\u000e>K$BFya?\u0002m \u000f;\u00001 D-<\u0016\tZB7hH{\u001a\u00001x\u0013FM\u001c&;p",
         "mb<J\u0002\u001b3vk\u0011dp\u0018v\u0007y\u0005I3mkrY\u001b\"N\tl[{\u0005i2S\u0001\u001aaN1Z\u0015\u001a\u0005NlH-y-P\u0006\u0015\u001b{\u0015C?C\u0019F\u001e0<\u0014*O\u0012i\u0019R(X\u0005a\u000bt<Y\u0003^gb G\u001c14R\u0016L`M1u4d27\u0007s$I\u0016I&\u0011$R<B\u0016(\b\u00195c(\u0012Y\u001d0dV\u0014\u0000\u001f:|,\u0012\u001aKd\u000e",
         "F<xq\u001c\n\u001f,ys`PB>(+\fb\u0014|tq\\5\u0015:05\u0003\bB&'v`",
         "XZ\u0010\u0019i!\u001aT\t\u0004\u0017&\\\u0013\u0015\u0014\u0017r]\n\u001c\u0019l*\u001a\u0004\ne*6E\u0006\r\u001erqK\u0010q",
         "Q\u000b\"2\"hR\b`*_uP\u001e:43G\u0004Zblc\u0010Q\u000b\"2\"hR\b`*_",
         "b\u0011k~pl~Z?f\t1(O\u0017{Wom\u00036>0ik\u0004>aF\u0015~\u0000\u001bs[0X!8OW7\\\t8]8,v\u0012;SSm<\u001d\u0018|9nm'0AP?<^`lN\u0010] 3Gu\rm9\u0010}8\fO[;Ds\u0013g\u0000&io\u0019\\\t\u00119q\u001av\u0006\u0000ghmv2\u0016\u0003n2\u007f\f*3fl9XZ",
         "\u0001IO+qh\u0002J\r3\fu\u0000\\W-`GV\u001b\u000f{2\u0010QD\n,~jW^^r\f|\u0004XV7t\u007f\u0007\u001aNJ",
         "8e\u000fF9\u000e=%\u001aLH\u0011lw\u0000R\u000f\u0005&7\ff\u001a7}\u00062QsI\u0002b\u0011M-\u000by!PF\u0016;p>\rhu1>a>l\n>\u0012\u0017 qp0\u0011\u0005+\n&N>bP_\u0011\u001a-d[\\\u001a\u0012)c-\r\u00073'#\u001fzq&\u0019#=O#9\rf.[9\u0016 ?\u001cG\b\u000f\u0005\u001c^6q\u001d?5\r\n6N<)`\n,I&)\u001a\f6\u001dx[_[&\u001by=\u0004H&\u001b@",
         "/\b>~^M9\b$yb\u000b9J.<bM0\f%2\u0018K*X{@]\u001c:^z&\u0006\u000f:^C",
         "9\\ZAf%k@\u0004Z\u0001\";S\u000f9lw8JW\u0000n&*YkT?'.\u000eRVn5=2",
         "K3<\u0014~*O#a]\u0010&\rt\r7|\u0007~\u0017(\u000e*sc\u0015.![\u001aP:4$*\u0000s!(+O\u0003ng\u0000\u000elzfe0\u0001_ \u0018e\u001a.-\u001bS\"#]V{\u001b<(\u001d+,d(\t7mrx\u0019\u0003\u0007i3\u001aa\u000e\u0006s:X\u001a\u0013.H!n \u0018+-\u0001j7\u0001\u0018{\u0007j$\u001ee|*Y9,\u001d\u007f)\u001b!QZ}-Na7\u0001n-NX",
         "vTtuZ0uW6m'-wAlsK\u001f#\u00056*\u001bH&Y1rU2 Ce,'",
         "p\u001d:e0\u0012eI,q\\\f'^&i:\tm>%w\f1H2$o\u0005ST3,'\u00126;\u000e(m\u000e\r42;]\u0013(t1\u0019K\u001b%R\u0018(p ,Z++Gm\u0012[6\bR\u0016/o;\u001eo\u001b)V0$U=Vq\u0012\u001aOeXj.\u0003U5\u001bu-\u001c]\u001f/iK\u000b(\r\u0010;.9\u0017e\u0000t\u001c(+\"Sw\u0000E+8Tm\u0000?-\"\u00003rzz2\u00062\u0014!i2\u0006\u000b",
         "D\t<\u0014:=R\t&\u0013\u0006d\u0013\u001c(j}:bm dOstO<H6D^O\u001dz|J@n=Nbf\u000e}\u0003s|DX\u000ep\u0015GdbW#m=Zgm<N9P[M!XIy\u0002\u0000\u0005\u0010yHCK;jMN\u0003k9UHyQZ$HHC{s\rvdO\u000eL\u0019\u001aesnjq*j:V]?\u0010;>SZA\u0016b<YB;\u0010xh\u00070xCyoR\f?\u0010zs?",
         ">R7Y^+nR5N$\"nE\u0000_@0n9cOE \u007fB;\bK6\u0003",
         "bC[lhh)[\u0007\u007f\u0014i\u007f\u0011B>H`8X\u0007Ptac\u0006\\]y|mc\u007fIUt0G|:vS\u000b\u0006~_fU+FrSnv5@Bd}Q3YP8V4\u001f\u0004TNJe.Fw3rh\u0011\u0005iHqsn\u0006\u0004BxibQA`qm-Orgk7\u001f\u0001\u0002B)OiBU\u0002(hn[Kx.r:\u00059=yb<\u0004_fjb<=",
         "\u0015\u000b\u0011\u000fp\u000b^\u0013M\u001c\f\n\bY\u0013\u0005K\u001eB\u0019\u001f1^,\u0019(!\u00067RfL\u0002\u001ai\u0010\u001d\u000fC\u0011R \u0014\u0010\u001e?1*ZO-;N%v93&4+u+8]bUZLC\bU\u0001IJH\u000b^\tMM>ZC(C\r\f-5=}\r.\u0018g\"iH=\f}\rD\u0011\u000f\u0010L\u0014a2Mal\u0016[\u001b\u0015\u001bw\u000fF\rs\u0001u\u0010J\u0013\t\u001al\r\\uO\u00051\tV\u000fI\u001feW$\u0018M\u000ftS\u001d\u001a\u001c\u001dgo",
         "^Q$W(\u0003\u0015IxDT\u0002C\u0003*\u0003\u0005\u0006\u0002m9\u0006\b\u0002\u0013w6i4=>\u0012\u0005V??RU+u.(\u0002w\u001ec,<\u0013D\u001bSi\u000e\rO=X?)-N\u001cp2\u00000N\t^\b\u000b-^|E\f*\u0011A,\u0007\u0004V\nJz\u00062\u0007\u000bs\u001fy\u0019\u0016*H\u0017\u0004\u000b\u001f\u0002\u0015\fk\u00127\u0016\u001469h\u0003RI4Cn\u0019\u0006\u0017F\u00069\t\u0000\u0016 ]*\t\u0000/",
         "\u001ekaq,\u0016\u001a ;mE\u000bO~\u001dH%,\f0\u0012l\u007f\u000e2b\u00019&<\u0007\u0015:xy\bYn3D\t)9\r\u0014^9\"S\u001fd?&WS5\u0017C\"-\u001fj\u0005h:\u0001\u001cj\u0002g\u0002\u0014'\u0019ey\u000f\u000f]74?;*;,>a?5/o5Z)+R6\nZ\u000529\t\u001cX\u0002*%9\u001c\u0003%\u0017\u001c<>y>\u000e\u0001*Xc<\u0011\r4\"x%\f\u001bR%q~\u0007\u001a\"6y?Qc",
         "=0\u001f{\u0014:>3]ci'<%\u0007}\u0005\u0015ha_*PB?g\u0000gX\"-f\u0007&i.8!\u0006g\u0011-;c\u001e\u001a",
         ":l';\u0010#qt{(l\"'>\u000e\u0007\u0010'M*\"m&+0*4\t'.t*=\u0017WyTh\u001c\u00102\u0002Dc4'*\u0018Ph:l\r=`[(?\f\u000e5Rt\u001f\u000exH_\u0014(\r\u007fE^t\n\u0017\u0006HBx*2#{V|\u001eV}qx\u000b\u0004&\u001e2R7,\u0007\u001dT+#>\u0001}kO\u0007UP#6t7/V9b*El\u00058e\u007fy+V;y\u0012",
         "\u0007E\u001a,VZL]F?*[\u001a\u0017\u001e\u0007cetd5<\u0011cmJH}zq\u0006X)\u0018o\\\u000fG\u0013\u0019zQjcD\u000ejF\u000fXB\u001d\u0017\u000ep[\u0002)M\u0001t|\u001c;S|\bA\u0007:U|dz9?VrPt%\u000ePSkZ\u0019}\u001aaWwA{Of\b\u00053\u0007Pr\bw\n#Fs\bK&B\u0016Z\u000b]\n8\u0010@_\u0003x}GPY\u0002\u001e&TPY;",
         "8zGE\\w#cZS:h5\u007fXLVZa;\u0002\u0011:m!|VM@v8a@+W36{\u0004\u0012Ub$h8",
         "KP&B\u000f\u0016PI;Ti\tFU9K\u0005;\u0012\u0019i\u0014TlF\u00177TUUDF%Gi\u0001\u0015G!\u0010P\u0003DU2,\u0004REQe\u0015\u0006\u0003WBYL\u0010\u0013EO#W\t\u000eS)",
         "$Wd\u001dZo\"LotE8/Zm3UQrN\u007f\u001aVm5\u001d|\u0006;>;Ci\u0015\u00058 H\u0000",
         "\u0019\u00012v;\t\u001d\u0011o?U\u0005_F\u0012b)\u0011\u000f\u00154y\fQ\u0002P#N:_7,\u0007^+->To}\u0014\u0005\u0019T3>\u0014\u0019=\fne\u0018./\u0018\u0003n*'=\f\u0014X<)\u0013\u001b\u0010[%8\r\u0012dA.+\n2`u\u0013:\n[\u0014J\n,\b#\"\u007fk'<81B\u0019\u0012)\b\r<:\u001e6\u00010\u00079\t\u000b\u000b\"\u007f:\nI\u0013_",
         "\u0014D\u0006L&QMT\u0007NZ\u000b\u0010FV\u001669F\u0003\nNdn\rV\f\u0015eVG\u0007_OZ",
         "h~B\u0005Jo:b\u001c\u001e-y`m\u0015\u0011-9\u007fh\n\u001e\u0010nc\u007fI}\u0011g:v\u0001\u0007\u0017}n(s",
         "\u0010'dY\u0007|U#%KwnM!0O)iM;43MxQ?:\u000e\u001adF|Y",
         "P7t$\u0002*L)s(g?\u001ezr+6jsfP\n7'o\fpzWb\f5\\\u000b\r&h'd\u007f\u0002$J.B\b\r\u0018X\rW\f^(U<b7)*iki8&\n\u000e\bd\u001a>\u0016Y\fa\"\f K1V\f\b\u0005UkL\r\u001ceu\u0010C\u0003\u0002(v*E\u0017<+\u0002=J.$\u0005H\u000eNG[>\u000f0|=]$[n\u000ex\n4]oh#\u00194]V",
         "u\u007f~M\u0017%.4$Of98!+1\u001dgIP#?/._r?\u0013V\u0019ur\u001e!\u001c\u0017kS>\u0015\u0002;%@\u0000(\u001c\u0019s3sN'9Ij 6]\u0007LP?\u0015Y\rpp\"\u0003)$)=\u0006K\u0019\u0015hv81-\u0013(V:\u000e($zg'\u0013(\u001ePN\u000e-\u0004\u0012%q\u001aA\u0005.EWrq\u0006%kc$\u000b\u001d<vuB\u0011\u001f#zk8\n\u0006>l\r~\u0015[:fwx\u000f\u000fd\u00147:\t\u001f?)`&\u001e\\\\",
         "k\u0001[_z\f;\u0001YH\u0000\u000fzFnpQ\u0001\u0004WTlf\u000b6\t[Pa\u0017\u0018;kUL\u0010\n\u0004\u000e]}P\u001a!kLL\f.\u0003JOI!9/K\u000ba\u0016+8\nM9\u0015=8\u0003oe/\u001d;p\b[\u0016i\u0017Soj\u0007\u00111CiP3\f\u000ft[c8-/Ui|18\u0014I\u000f?,\u001c\u000bw00Qn\u000e\t\u000bb\bhU2\u0000e\u0004=\u0006PHmR+j\u000f[i\u0005,\f_[k\u0012V",
         "\u001eg3\"SgU\u007fo1/f\u00035\u0012\u0011`x}]\u0017\nPhl#\u001bu`eP#n-_ZqU\u000e\u0017e_Vt\u000bu\u00109\u0011( 1d?vk+-j`U^!u\u00162wI\u0016r\u0016Lj~`#}S\u0014g\u0017\r@_cv5\u000bk`^T\tuEEEY\u0011\u0003DBTg\u0010\u0017nedG\u000bL\u0013g\u0012\u007f#6\u0015}F!QuF|Atm2\u0015\u007f]\u0019",
         "oMEzmklN\u0007b\u0010vnX]||D=\u001d\u0005+*\u0013c]BuvixD_c\u0010",
         "Wl\u0000\u001e\u000f/Lu\u001d\bi0Zi\u001f\u0017\u0005\u0002\u000e-EIi8\t{\u0007LP:Xi\u0014p\t,H{\u0019\n\u00125Um\u007f",
         "i(4.Pt\"0h=,utz\u0010\u0011\u001d+c\u0016(\t}w*\u0010\b\u001cU/f\u0019\u001a\u007fGt%i4\"hj\u0000/( ^S=\u001f\tqv #8\u0014zab\u0011\b&\"RB78\u0004\u007fSB9hg:KLg\u0007\u000e'KAb*.=S/\u0013m'\u007fJO\u0012\u0012\u001b\u0012Q[\u0016m8\u001bu.7/\u001d@\u0010te0$:\u0016n1nVyEo6;j>\u0016l*V",
         "\u00114\f\\\u001b\u0002O [\u0007}][=;C\"}]d>t!bc1\u0001s\u0013gq%\bG!w|\u0004\u0007b\u000fbI\u001f<f>c\u0019\u0017\u0003\u000f\u0011Xm2\u001f`\u001f[\u001f?]\u007f\"d\u0018\u001fYt XD`\rx\u0013k{4Zf@@j&\u0018LD\u0007n3\"s\u0019tZ%9L\u0011Qa\u0003(s\u0007A[<\u0014>@BA5\u001aE\u0018\u0005O#f\u0001\u0010UOa\u0000Z\u0003UOX",
         "psG9\u001cNkjZ/zQ}vX0\u0016c)2\u0003oz\u000ehrA4GYte\u0002W@Lhs[j\u0017P\u007f087\u0003K~lB,\u001aVh\n",
         "#\u0001J\u0019ZU6U\\\r6KtBW\u0016\u000ek\u0012'Q3O~\u0015*j\u0004q\u0011\u001c\u0014J\u0015\u000eq\u0002\u0011\u0004\u0004U\u0016a nRxT1\u001chTm^\u00130~!hrc\u0017Z\u0002\u000ft\u00131G\u0016VO'1\r2Y\u0017\u0006*S\u0004p\u00101\u0011I\u0006\u0007q\u0001\u0012D\tQ\u007f6\u0015K\"f\u0012\b\u0015['Q\u0010\u0004\u0017Sk\fV \u0017VV[J7T5QNV!\r\b\u0006RAbn\t\u000f\u000bH*\u0014\u000f\u0015_\u0016XQX\u0005Y\u0017>\nK\u0005Y.",
         "q0[.I\u007f?lZ})~c \u0006'EL7a]}\u0017\u001b4$\u001e9J&c8\tz)!v$\u001f#\u0014vj3\\@\u0013cv%\u0005}D\u007faff",
         "78&\u0018\u0016*-`bBg11a1n\u0006)-[9h\u0000(<c3$\u000bn?j \u001eZj:m^IY;.;gK\b)=\u0007",
         "`,\fm9\u00079<\roE]d.\\7)o7k\u0006`E\u0001`-R=yF3.NP",
         "\\\"tG{M\u0007i.E\nQ\u0011|\u0014;[_om.'lU]3!\u001bkIs\u0001\u0011\u001eFNa>t\u0016w\u000eq\u001b\u0011\u0007FRE90\u0004C\u007fR\u00151@kH@\u0002p\u00063KV\u0002y$oqv\u0001\nCQH\u0002-)$`Yz\u000b9\"Zmg5\u000e\u0010ifF\u0015/\"voS.3D5rw1\r{jMB>.\u0001qT_(H\u00164ZElq\u0014eHVP%EdL\u0001i'\u0014v_==v\u0015r\b\u0004?'\u0007a4\u0002=&\u00143RY.&\u0014\n",
         "/ W\u0004y\u0001'c\tFD\u001a{r!\u001f><(/[\u0011\u0016\u0002h\u0010\u001a\u0010\u001b\u001a\u001eg\u0014E\t4n/\u00057\"\u001e\u000b\u0019->\u001e\u001e\u0013#SE\u000bC\u001e\u0001*\"4'l\u000e\u0002-'\u0007h$+\u0019\u0019\u0000\u0014\u0003\u0011\u00166:\t\u0018.4!'\r\u0003:\u001e\u0003\u001e\u000f\u001bP\u00129-\ne\u0017C\u0000\u000f\u001a!\u0006,$\u0007)d\u001b}x\u001bj8\u0019\u0007~\u0001>fk\u0010z\u0011/bR\u0012+\u0003<^",
         "\u0006\u0015#MX4\u0005^yUeoSIyV\u0015@D\u0007'V,W@!<F\tKF\u000b4U\u001c@\u0002X\u0016P\u0002gD(/L'k\u001e\f%K\u0003`\u001e\u0006\u0004\u0017#P2\u0005\b\u001d\u001fIC\f>C+@\u001f\u001f\u0001i;l.%&V\u001e;\r\u000e\u0002K\u00190%7/t>h\u0000\"+p,R.\u001d\rh\u000e6\u001e\u0003\u0007,YnB\u00036V_t\u0016]D\u0015\fu\u0011\bxR_v\re",
         "MxS&\u0007\u000e\u001c$L:7\u001fKyW5p\u000f\"!NeQ\u0013X'T1\u000faMxS&\u0007\u000e\u001c$L:7",
         "\u0006K10\u0017%VK3'm&\u0017\f\".\n?wx\u001d-/\u001bA}\u001e\u0001W~bz'632bL'\u001e2,QL\u0004\u001d\u0013\u007fWj9\u0016'\u0013@@c\u000e\u0015(Tn7;\u0011=y@=&P9}\\ed\u0010yGxb\u0000\u0015\u000eC[b\u0010)8Q\\=2\u0003\t\u007fI\u0005e(\u0012\u0006\u001f5$\u0000-Jm\n_S!]Ga \u001d>D]X`\u0000-T\u0019>;\u0013-T ",
         "G\u0013\u001cT\u0018\b\u001e\u0003\u001dVdRC\u0011L\u000e\b`\u0013]\u0016XdR\u0015\u0001G\u0015Y\u000eQ\u001cPi",
         "qvYuz{qv_n\u0011-dvy|m/`\u0012Mg)+xc\u0006*n)\u0000+Uj\u007f)<l\u0006icD",
         "|\u001b~\u0001a\u0003(C&\u0004\u0004\u0010<xxRk\u0015*H\u001f\u0004m\u000e)I#C>\r5$",
         "iopIRZ;s.R5_lzA\\\u000bX~=x^ZJm\u0001,\u000f[N:8.^I]\u0006",
         "Uaupp~\u001ey)c\f\u007fH3FQjv\u0014sFCQ~X'Weba-pIyIP\u001ez,}l}5/NlKq;y'\"J&\u0001dMqrj5Tl`@k:''luq'UlUr%/@VETD%QGy3eYFE@P_\u0001P}u<sZGgU2!\u0002#h\u001e0~Yyed6d\r'\u0017'ee\nr+`6f\u0016\u001f",
         "5hL\u0016\u0015\u001a0(Y\u001cd\u0005azh\u001a.Z\u001d\u001d{\\[\u001d\u0004;r\u0019\u00182#\u0013Q\u0005U+)\u000by$\u001a]\u001f=s\u0003:\u001a\u0017\u001b~88\u0006\u000f\u0004q^8+\u0002,B\u0006\u0001<72o\u0014\u001a+/;o\f\n\u0019\u0002\u001cq[Y\u001f|\u0007y<\u0016\u001dv1N\u001b\u001e\u001b1<R\u001b\u001c/}\u001aS\u0018-#\u001f.dfX\u0004p0Q\u001c^\u001e$n#Z\u0000]+$Y\\\u001a\tuV",
         "\u0013I\u0005\u000f!)\u000fW\u0002\u0003D<]\u0004=\t!\u0001\nJ\u00150#\u001a4j\u0000=?9(g\u000318\u001b.m'\u0006\u001a#\u001aDA\u0014\u001d\u001d+\u0019:\u000b{:-l\u001b+~42fG.\u0016\";z!U>f@\u0016\u001dR\u00058\tx\u000f-y\u000b p4\u0012|hHI-\u000b#)Im'2<:/a:U8\u0006\n\u00142lx=LN\r\u0016~'\u0018\u0010\u007fS)7\u001e\u0011\u0019\b:7\u001e(",
         "#y/oKJr%0s{_!b;k\u0000HL 2,\u001dW6&(xC%pxkw\t_vb?){",
         "HRavW#\u0016\u0000\u007f#)=@Ep*E\u000f\u0010\u0003-s\u0018XK\u0003y([(SXk6)=\u0016U{1\u0014aRHlM\u00101RW}qWbQK\u0010",
         "\t\u007fpdcm\ro--\raO8BUC>%y[SaH*WCmbk\u0013R${A@\u001b[^L|?]~ZlnT%kB|7Y\tr[*D8\u001e/OXpv\u000e%Lr5Y?SZvPA1E!mqn\u0018IPmN_\u0007}S(2A -LTM\u007f[$gR4~\u001deT\u00154m\u001czp)s>\u001ff\u001d",
         "eIXC%s7U\u0006XBv`\\i\u0007&\"lU\u0013\u0001<v2'U_\u007fyx]SE+'\n",
         "y\u000bK-=\u0016 \u001bJ/AL}\t\u001bw-~*IF)|)|\u001c\u0003q<Q\u007f\u001fAiA",
         "eyP6vS.a\f%\nRx+l!q\thH\f\u0016DH\u0006A~`s^0[\\\u0013pK%xb6C|\nu@<PRl<vhwO>Y]\bXZ\u0012AL)ssnet;Kx.v[6;\b\tuU4s~\n]U>g\u000b>?C2vGdKI\u001aRunYp\u0004A\u000b\u0017n]X6Sia@\"0I=?2acH:j\u000e&0K&\u0007",
         "H*#\u0002V{\u00032\u007f\u0011*zUx,>u_\u00067$\u001cvt\u0016;\u0019\fog\u0000$,\u0015\u0014_D\u001a\u000e\u0012U'))\u001a/\u0017s7\u0016\u000f0DB>n.WjE#?\u007f\u0007U|$m<\u0014pZ\u0017\f\u0019*nB\u0004\u00069\\Nb\b\u001f\"\u001ee.(.'+nB\u0001/p7\u0011p\u0006\u00061 HN\u0000><l\u0016{D23\u0016\u0010a\u0010lAVRg\u00007|\u0001NpCT",
         "\t@K3#\u0018BX\u0017 _\u0019\u0014\u0012B bL^cj\u0018n\"SSf\u0004\u0015C^b\u00171\u00041\u007f\\wca\u001fI\u000fS\u0017'GJEMm1=AYR0n7\u0006uK1n7wSG?!\rgzD\u000f\u001e\u001ecau\u0012!M\u0001Cyl\u0014M[@\u0014d\u0006Gs\u0007U\u0000f#q]q \u0013\u0000\bYc]e\u0004@GJ`2\u0018W\u0004)a;A^LSg!\u0015\u0000>I$ \u0012^DR==\u00048",
         "<\u001c\u001fo]#m@\u0000sm6>\u0007\u000bk\u0016!\u0019\b\u001a|\u0016Lo\u001d[w\u001f6i\u0007\u000f)mp7D\u0000c\u0017v-\u0010^\u0011",
         "l*t dDo)68\u0019Ym?l&uk<r2z&<m}b9%\u0005o,p*\u0019Q>-t} So?gAt\u0002n;0xvS|(\f-pDa>t.s\u0006yC",
         "1f\u000efW\taf\fq-\n !\tLa\u001723\u0003y\\6Pa WK\u001fB]\u001djT+7|7kl6Ud$nIPIn+`\u0011\"3QZ0B3TP]Bq&Jh*pLRoQ\\Gf\u001e2I(dl)n}X1O\"Iv\u001dbs3EC[0j\u001d45\u001a6d)@j;\t\u0010\u0016m`\u001brHQcvg6@\u0001c4\u0001mS\u0001c\r",
         "x8%\u0016v\tm(xG\u0019\u000b:y#\u0015f\u000bg\u0007\\#v\u0016T$BGE5Q6)HXQ,\u001bV(u4/\u001b~'[\u0001D,RGk1P(V\u0006T2n\u0019u\u0019T u7)\u0002 \u0011j?'\u0001g1k\u001a \u0017E,R$H<f#gog%c\u001ep\u0007r\u0018!>G5G\bXS[\u001a%yu\u0007n4e\u0001v\u0004,,\u0018@p\u0011x8$\u0007#\u0012dU",
         "b1\u0001R@fy(\u001cD&yo4\u001e[JK;pG\r&|{7\u0010Z\\gb*\u0006<Fe}&\u0018F]|`0~",
         "/\u0011\u001fnft)\n\u0014\u0007m-'\u0005\u0016na\u0014)\u0005\u0006j\u0007s)\u001e\u0015j;4z\u001d\t\u0007",
         "`b\u0019<\tK||\u001e0l^./1=\nw2G!\u0010\u000bVE8[a\u0011U9_X.\u0017\u0005AA8\u00066ze<\u0013==AOyR\u001cV\u00073:\r\u001f5`^\u007f><\n_Yr\"\u00077p^B\u001c/P\u0000fz\u00139\u0013D2\u007f ;\f\u0005yS\u0011;\u001eaxi\u0000`\\CO}3\"\u000fG:[^_P_?e\u0011%VEk;c`\u0001Um:\u0005;\u0012Um\u0003",
         ";J5Fc??Zh\u000f\r3}\r\u0013SS2,y\bJF-\u001aM\u0015SW8\u001fS?wt(\u0017@\u0013Hr.)F4tk\u0012\u0001o\t^B\u0012\u0016N2wC'\u0010P\u0012SF$\u0017L\u001f]G5oJ\u0003uI<6`9F4\u000b\tz$]4*\u0013\u001e\u0011rtf\u0015\u0010gEn\n5\u0011%\t`9`\u0019672;?NaQi(?NX",
         "1KZhZ@h[[j&\u001a5I\n2J(c\u000bVh\u0018\u007fbM\u0012,EB5Q\u0005o&@5[\u0005l@\u001b&[\u0005U",
         "\tCL\u0002\u0015c\u0002L[A*j_\u000f\u007fTV}Ja\u000f\u0002\u0017W?oRFcQ7cVumo\u0011\u0013\tbGD\u0017d_Bo1\r\u0018\u000ft{A\tZ\fsjc2hzczv\u0015\u001bg_zQ1r\u007f{XB\rX\u000bqdOCYu_TR0gpTHC\bgdi@6\b^\u007fgdvCNw8\u0010w\u000bZU\u0005Gk\u001c\u00196BJuI\u001cZIEb\n#",
         "\u001a\u0013]\u001b72G\u0001\u0002\fJ7R_&*:>D=\u0016\u000ev\"\u0003\f=2\u0000 \u0005<:\u0012\u0012\u0011\u001c6=<z\u0003\u0015KT7$68CT\u0017\u0001-=\t\u0004%&\n9+9=)\u0016E\u0017Y\n\u0010m\u0004:\u000601\u0014\u0004J:3:;\u001e6\u0018Oz\u001992!O\u0003\u0003,NZ'1\u0011\u001aN\r\u001c\u0000<!K ws;\u0001\u001d\tK4h\u0002\u0001d",
         "\f|E\u00154\u000fP8X\u0002HW\u0004;I\u0019$eP\u007f\u0011OH_W)QBq]\u0006;B~%\f\u0007?\u0015G']\u0015,)\u0013v\\\u0011{\u0010\u0011'N\u0002GLE$Y\u0015z\u0010\u00019Ni",
         "NbzK\u0015UN=f\nm\u000bY,OC=()eG\u007f\u001d\u0014\u0004]iJ]Q\u0017y~\u0003'R\u000ez{yQ>2R`H\u0001\n6rNF02%bcx]\u0000\u000e_zz5\u0015\u0013rlqR0\u0016FEd\u0007%\u0007qXJ(\u00007`E|\u000b4.@JB]\u0017\u0015Ey\u0000\u001202~@w-\u0013)_@:W\u0016\ryc\u0007\u0000\n\u001a:\u0000\u0006\tS\u0013rz\u0000\u0013\u0007M\u0000:B\u0015\u0017\u0016=m^\u0002Tu",
         "\t\u0019tBmJP\tu@\u0011\u0010\r\u001b$\u0018}\"]Y\u007fF\u0011O\u0018\u001f=\u001c,\u0018\u0004\b~\u007f+\r\u0018\u001e'B|\u0011\u000f]D\u001fh\n\u000e\u0001>\u0004q\u0017\u0018g",
         "$W\\mCX'T\u001eu>E%BDkRwt\u000f\u001a7\u000e 6\u000e\u0014s\u0000\u001d1GI=>L!FEqFO\"\u0004]\f",
         "|i6C\u0013z68e\u0019,'ayl@@\u0015546\u0017\u0014B|i6C\u0013z68e\u0019,~h8jUVxrl4']&ieg\u0018]&o~\f",
         "\u001a|JJ\u0000ND.T\u001f~P\u0012k[\u0016\u0012bE&\u0000L~_\u0002mK\n\u0013U\u001e|Bq",
         "xG\u0007SwddY\u0000_\u0012q6\n\u0017\f_{S^>OnWVy2nH}\\V:{HMu}:jQuZ{\u001b_,+{\u0016\r@\\/\"O8M/zzA<UJ\u007fjl?R|ycT\u001e[ots\u007f\u0002\nRI O$vWFqT?TP{}C\f\fp%G{\u0001U[THm10.p'@\u000fJ(js\u001e}\t{ktKAN(hh&",
         "g\u0001(D\u0007}m\u001d9M|u`\u00002S\u0010G4Fk\u000eG\u00101\u0018oR\u000ej7\u0002;\f|,iA4F\u0006*s\u0015j4Eyr\u0012?\b\u0002*q\u000eR",
         "wg[%Xf.wZ'$<se\u000b\u007fH\u000e$%[\"\u0014Y'p\u0014vIe`#\u0017j$",
         "kvWOp\\~f\n\u001e\u001f^)7\u0013AAAJ\"-lFR5*\u001b\u0011AV:bZRqd8R\u0018j#\u0000iv\u0001kS\naD\u000b\u001fPY<A0Ru}EZ\u000b_MkYw\u000e@|\u0005<|Uj%RTC+A ~fRUdSu[JU\u007f@\u0004;q#FmYxB\u000eZZiXr\u0006 sR}z\u0017XpQ?bj\u001c{\u0006ci\u0010\u001aaR=\u001b\u001a\u001d.U{kQDuV\u0005"
      };
      m = var6;
      String[] var7 = new String[140];
      var7[1] = "java/lang/Boolean";
      var7[3] = "java/lang/Float";
      var7[6] = "java/lang/Integer";
      var7[10] = "java/lang/Void";
      var7[18] = "java/lang/Long";
      var7[20] = "java/lang/Double";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "ObstaclePasser";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Passes obstacles in your way. \n\u0001Requires either ElytraFly or Speed enabled.";
   }
}

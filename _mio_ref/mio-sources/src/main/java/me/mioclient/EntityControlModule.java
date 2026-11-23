package me.mioclient;

import java.util.function.Predicate;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.AbstractHorseEntity;
import net.minecraft.entity.vehicle.BoatEntity;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.Vec3d;

public class EntityControlModule extends Module {
   private MioType0042 m$$6QjRk0kshEseIQ1iTzBQiqNvnVqtkxW2q3QvPLVG2bf2COd5TQfPaRAf79Cj1vIcUZ617bi25n3tz4hvEK2X4YAkiSRoPInid;
   public MioType0042 m$$z3yBIhwtsvwlCisu6fdzHlwVATkydwprm0GAWArx8kgsqJrdBGUSZV4W820cTShikBPe9afn3u7UqYhdyAJ8vqiGGEHUXynIx;
   private MioType0042 m$$jo8SZpCW3OFkPpWMPb2mVpq6PBqby0UDcnC0pTCgIPgIux3eR8GihJupjztvj9stIjuIOnx9yGQ9zuJNEXJBFN4dRu0S32hvP;
   private MioType0042 m$$oyfUhuDxeG0Bfj8ZkauFga80ocO9XDs7MEYhQDBnsHRWOPN3fvaREcb1sDXzizBs23eTD03KjcLmw35O8xXO5AUTGqVEKjiTe;
   private MioType0042 m$$Nn3PCR6dcwU3aNz7Hg2zrxuQtbbkeemhxokaW3LmlZgCxyRkCCbxeWVachCKzjDJBZj2ktfv9X4Jpz0ccTGndEpeMCbXnOBXh;
   private MioType0042 m$$QdmnO1Rlj5SG49uNEhC9lGL7EvBur2mQl88XUcwPZpaAjVa2V1jokvNkmehqm9PJ7rYzB5ATkouRiDNKacygJ9AqE2jS8q9i6;
   private MioType0042 m$$P9eMlJdtuePrvBwXuukudbu7XpkjtJXNrmIVNM5pu9GXACfFhO7KRjy0v3uvWOzUEsexVIoqIZpPwnDuFojNJcGBBPI0AGGkk;
   private MioType0042 m$$vK5qm5qts4vNEpMOrqMEj4RoKoyBq9W43WbxJOxSpwQxh81p8UoBKL9MsuQoEVHZnHDYXR3tsvjgO8QWLGvPVRnYmY0AJXuzn;
   private MioType0042 m$$62IsPuHTKfMBsquvW3D7YKhuHnCwwMmloDpV0E06YUV2XfeAGedsZFHocU2lM1nMx6MHAHr1w51GCLSdAEjTtFUiMng4IJNV3;
   private MioType0042 m$$fyHfYL4YhN247EhC5sShZth7XWTQCndgUxTrA44ZQhNZWiZcus5wBgarx0leF29JOYnu0Qlalo3SNZmG3ztxlmuTEig3qplVm;
   private MioType0042 m$$zG1xQund4byHG8LwG8m7B7Xyto8VUdQBu0qniiP7srW2n1Pu9jBbpReixhtPsKDA3D1W03yAUULefBKCmtijDd0zPxh3JghFV;
   private Object m$$xS2szwubR786SH8YrwTNMQpLOSVUko8qQ6o2wK7zBpYUQtxfdZnLN6B8O4OukT2cY6aFEK4TKCPl0BnVaC1roYaEfIogvQul1;
   private boolean m$$EWvrFLTjdXqkImeVKX3QnDaqiJETqLlhDjFFhE297zwEXeXJjrsjxXiKHIxO9ksx2kjXZvszhm2vsTuTwPkKhzLEc0UsDKDQN;
   private long m$$VE6LfKz51vqwq9EEeQ0f5ypmWPoTyWfTz6cZ1RBRm2GQp1nHcP8JV9FYo1zTpF99YsMFUHPqOvlQClrftPeYXvNBiFX8ZUp2i;
   private volatile boolean m$$vjTt2ydZe6AXejS0ShYMWSKjoomvCQA4UJPdzWrdZy1683vNNemMHJ7b6RiF5eqR9rkOQ3SxsIKpfKfOXxauIO3u34Uri6tHL;
   private static int protectionSeed = -2129578382;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public EntityControlModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.MOVEMENT);
      EntityControlModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      MioType0042 var10000 = this.m$$Nn3PCR6dcwU3aNz7Hg2zrxuQtbbkeemhxokaW3LmlZgCxyRkCCbxeWVachCKzjDJBZj2ktfv9X4Jpz0ccTGndEpeMCbXnOBXh;
      Runnable var3 = () -> this.m$$VE6LfKz51vqwq9EEeQ0f5ypmWPoTyWfTz6cZ1RBRm2GQp1nHcP8JV9FYo1zTpF99YsMFUHPqOvlQClrftPeYXvNBiFX8ZUp2i = System.currentTimeMillis();
      MioType0042 var2 = var10000;
      var2.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var3);
      int var5 = -196122579;
      MioType0042 var4 = this.m$$zG1xQund4byHG8LwG8m7B7Xyto8VUdQBu0qniiP7srW2n1Pu9jBbpReixhtPsKDA3D1W03yAUULefBKCmtijDd0zPxh3JghFV;
      var4.m$$tPGyk1Tzo5VjMf1BV6Fnsr7N05IVHPnSubjcYBOv3eXWukGSCWPQEKIVfEPgs5hjVLY0GC7JyeodLOQ6ZfWgsgPlsczHnneAW(var5);
      MioContract0829 var6 = MioClient.m$$ldRILZm6Ztco16WsU8DZLLM68cpShKoVIMF0xaRrQnTWyQLKkjVMx4euuN64kdfv6VTz25YrrLz3fMUSK6lzQRBx8oHJiMfBJ;
      if (var6.m$$AfYItpiBfiprGUmAttdm5qIAHyaMTzpkeXtqqheCkkz8dQOoOCJnlbufG80RzaIU5WaCUyiP6T6xU5T2GC1TVGUqmVeGgISap()) {
         int var8 = 162388934;
         EntityControlModule var7 = this;
         var7.m$$Lm3DzSDLphQglM1ldGbvFCY5WndJLbb5naKMpc3YL2ghReI4zFudzR6JZXsWkJWqyazRrUviGOQX30mSQxhL7xrFmkk8F6oUu(var8);
      }
   }

   @Override
   public void onDisable() {
      this.m$$vjTt2ydZe6AXejS0ShYMWSKjoomvCQA4UJPdzWrdZy1683vNNemMHJ7b6RiF5eqR9rkOQ3SxsIKpfKfOXxauIO3u34Uri6tHL = false;
      EntityControlModule var3 = this;
      if (!var3.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (((Entity)var4).getVehicle() instanceof BoatEntity var1) {
            boolean var6 = false;
            BoatEntity var5 = var1;
            ((Entity)var5).setNoGravity(var6);
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1330 var1) {
      EntityControlModule var12 = this;
      if (!var12.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         int var13 = -1661869041;
         if (!MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var13)) {
            this.m$$VE6LfKz51vqwq9EEeQ0f5ypmWPoTyWfTz6cZ1RBRm2GQp1nHcP8JV9FYo1zTpF99YsMFUHPqOvlQClrftPeYXvNBiFX8ZUp2i = System.currentTimeMillis();
         }

         ClientPlayerEntity var14 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (((Entity)var14).hasVehicle()) {
            ClientPlayerEntity var15 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            Entity var2 = ((Entity)var15).getVehicle();
            if (var2 != null) {
               MioType0042 var16 = this.m$$6QjRk0kshEseIQ1iTzBQiqNvnVqtkxW2q3QvPLVG2bf2COd5TQfPaRAf79Cj1vIcUZ617bi25n3tz4hvEK2X4YAkiSRoPInid;
               Boolean var17 = (Boolean)var16.getValue();
               if (var17) {
                  ClientPlayerEntity var10001 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  float var19 = MioType0910.m$$prPi2tHC0EYQljFJ16N5j4EvTMzL3nDvWq94gazwdu0ffDOpwf2BPeezgzxDqvE0kBW9GT9342CR2fn3elCKD4wV2FnvCf5J3();
                  ClientPlayerEntity var18 = var10001;
                  float var21 = var18.getYaw(var19);
                  Entity var20 = var2;
                  var20.setYaw(var21);
               }

               if (var2 instanceof MobEntity var3) {
                  MobEntity var22 = var3;
                  if (!var22.hasSaddleEquipped()) {
                     return;
                  }
               }

               MioType0042 var23 = this.m$$Nn3PCR6dcwU3aNz7Hg2zrxuQtbbkeemhxokaW3LmlZgCxyRkCCbxeWVachCKzjDJBZj2ktfv9X4Jpz0ccTGndEpeMCbXnOBXh;
               Double var24 = (Double)var23.getValue();
               double var80 = var24;
               MioType0042 var25 = this.m$$fyHfYL4YhN247EhC5sShZth7XWTQCndgUxTrA44ZQhNZWiZcus5wBgarx0leF29JOYnu0Qlalo3SNZmG3ztxlmuTEig3qplVm;
               Float var26 = (Float)var25.getValue();
               double var5 = var26.floatValue();
               long var27 = 4626322717216342016L;
               if (var80 >= 20.0) {
                  long var29 = 4626319902466574909L;
                  var80 = 19.99;
               }

               MioType0042 var31 = this.m$$vK5qm5qts4vNEpMOrqMEj4RoKoyBq9W43WbxJOxSpwQxh81p8UoBKL9MsuQoEVHZnHDYXR3tsvjgO8QWLGvPVRnYmY0AJXuzn;
               Boolean var32 = (Boolean)var31.getValue();
               if (var32) {
                  MioType0042 var33 = this.m$$Nn3PCR6dcwU3aNz7Hg2zrxuQtbbkeemhxokaW3LmlZgCxyRkCCbxeWVachCKzjDJBZj2ktfv9X4Jpz0ccTGndEpeMCbXnOBXh;
                  Double var34 = (Double)var33.getValue();
                  double var10000 = var34;
                  long var35 = 4591870180066957722L;
                  MioType0042 var37 = this.m$$Nn3PCR6dcwU3aNz7Hg2zrxuQtbbkeemhxokaW3LmlZgCxyRkCCbxeWVachCKzjDJBZj2ktfv9X4Jpz0ccTGndEpeMCbXnOBXh;
                  Double var38 = (Double)var37.getValue();
                  double var10002 = var38;
                  long var45 = this.m$$VE6LfKz51vqwq9EEeQ0f5ypmWPoTyWfTz6cZ1RBRm2GQp1nHcP8JV9FYo1zTpF99YsMFUHPqOvlQClrftPeYXvNBiFX8ZUp2i;
                  double var43 = var10002;
                  double var41 = 0.1;
                  double var39 = var10000;
                  var80 = MioType0993.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                     var39, var41, var43, var45
                  );
               }

               Vec3d var83;
               if (this.m$$xS2szwubR786SH8YrwTNMQpLOSVUko8qQ6o2wK7zBpYUQtxfdZnLN6B8O4OukT2cY6aFEK4TKCPl0BnVaC1roYaEfIogvQul1 == null) {
                  var83 = null;
               } else {
                  int var48 = 1861211495;
                  EntityControlModule var47 = this;
                  var83 = var47.m$$9SSAAiwBQxpO0MZbAvVI0yxFn3XJ1qgBriaEDqcVebnPCzHCeEKJ82sb8mQIR5cXBrU1VhJImoann8XBN4ReqJlIp6pyAtoAH(var48);
               }

               Vec3d var7 = var83;
               MioType0042 var49 = this.m$$oyfUhuDxeG0Bfj8ZkauFga80ocO9XDs7MEYhQDBnsHRWOPN3fvaREcb1sDXzizBs23eTD03KjcLmw35O8xXO5AUTGqVEKjiTe;
               Boolean var50 = (Boolean)var49.getValue();
               if (var50) {
                  if (var7 == null) {
                     int var52 = 841938481;
                     EntityControlModule var51 = this;
                     if (var51.m$$U0WmPd9SM5HyVKvlH63RjIqcTqzLf1gCYQYatGUcdvJyzCKPhB9VmnM9p6PHJDYdHPkHW9bWk3bu41IRXbiI2vwL9mxQic6Pq(var52)) {
                        return;
                     }
                  }

                  double[] var86;
                  if (var7 == null) {
                     ClientPlayerEntity var84 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     float var54 = MioType0910.m$$prPi2tHC0EYQljFJ16N5j4EvTMzL3nDvWq94gazwdu0ffDOpwf2BPeezgzxDqvE0kBW9GT9342CR2fn3elCKD4wV2FnvCf5J3();
                     ClientPlayerEntity var53 = var84;
                     float var85 = var53.getYaw(var54);
                     double var57 = var80;
                     Input var56 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input;
                     float var55 = var85;
                     var86 = MioType0993.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                        var55, var56, var57
                     );
                  } else {
                     var86 = new double[]{var7.x, var7.z};
                  }

                  double[] var10 = var86;
                  MioType0042 var59 = this.m$$62IsPuHTKfMBsquvW3D7YKhuHnCwwMmloDpV0E06YUV2XfeAGedsZFHocU2lM1nMx6MHAHr1w51GCLSdAEjTtFUiMng4IJNV3;
                  Boolean var60 = (Boolean)var59.getValue();
                  double var8;
                  if (var60) {
                     if (var2 instanceof BoatEntity var11) {
                        boolean var62 = true;
                        BoatEntity var61 = var11;
                        ((Entity)var61).setNoGravity(var62);
                     }

                     KeyBinding var63 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options.sprintKey;
                     boolean var81 = MioType1213.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var63);
                     if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen instanceof ChatScreen
                        || m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen instanceof MioType0380
                        )
                      {
                        var81 = false;
                     }

                     if (var7 != null) {
                        double var64 = var7.y;
                        double var88 = Math.abs(var64);
                        long var66 = 4586105572780146688L;
                        double var89;
                        if (var88 > 0.04125F) {
                           var89 = var7.y;
                        } else {
                           float var90;
                           if (this.m$$EWvrFLTjdXqkImeVKX3QnDaqiJETqLlhDjFFhE297zwEXeXJjrsjxXiKHIxO9ksx2kjXZvszhm2vsTuTwPkKhzLEc0UsDKDQN) {
                              int var68 = -1121389117;
                              var90 = -0.04125F;
                           } else {
                              int var69 = 1026094531;
                              var90 = 0.04125F;
                           }

                           var89 = var90;
                        }

                        var8 = var89;
                     } else {
                        KeyBinding var70 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options.jumpKey;
                        if (var70.isPressed()) {
                           var8 = var5;
                        } else {
                           MioType0042 var71 = this.m$$P9eMlJdtuePrvBwXuukudbu7XpkjtJXNrmIVNM5pu9GXACfFhO7KRjy0v3uvWOzUEsexVIoqIZpPwnDuFojNJcGBBPI0AGGkk;
                           Boolean var72 = (Boolean)var71.getValue();
                           if (!var72 && !var81) {
                              double var87;
                              if (this.m$$EWvrFLTjdXqkImeVKX3QnDaqiJETqLlhDjFFhE297zwEXeXJjrsjxXiKHIxO9ksx2kjXZvszhm2vsTuTwPkKhzLEc0UsDKDQN) {
                                 long var73 = -4637266464074629120L;
                                 var87 = -0.04125F;
                              } else {
                                 long var75 = 4586105572780146688L;
                                 var87 = 0.04125F;
                              }

                              var8 = var87;
                           } else {
                              var8 = -var5;
                           }
                        }
                     }
                  } else {
                     MioType1330 var77 = var1;
                     var8 = var77.m$$dJLXYvwXoFs89bKyUwJIsHObr4gLGOr3AAnKkczY44AcQQxnrjjMpAjxEyaCwtI60W4u0F5J12qCfSbaBmsuSpst9V5sJGmgb();
                  }

                  Vec3d var82 = new Vec3d(var10[0], var8, var10[1]);
                  Vec3d var79 = var82;
                  MioType1330 var78 = var1;
                  var78.setVelocity(var79);
                  this.m$$EWvrFLTjdXqkImeVKX3QnDaqiJETqLlhDjFFhE297zwEXeXJjrsjxXiKHIxO9ksx2kjXZvszhm2vsTuTwPkKhzLEc0UsDKDQN = !this.m$$EWvrFLTjdXqkImeVKX3QnDaqiJETqLlhDjFFhE297zwEXeXJjrsjxXiKHIxO9ksx2kjXZvszhm2vsTuTwPkKhzLEc0UsDKDQN;
               }
            }
         }
      }
   }

   @MioContract0703
   public void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1552.MioType1554 var1) {
      MioType1552.MioType1554 var2 = var1;
      if (var2.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerPositionLookS2CPacket) {
         this.m$$VE6LfKz51vqwq9EEeQ0f5ypmWPoTyWfTz6cZ1RBRm2GQp1nHcP8JV9FYo1zTpF99YsMFUHPqOvlQClrftPeYXvNBiFX8ZUp2i = System.currentTimeMillis();
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1257 var1) {
      boolean var10001;
      label16: {
         ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         Entity var2 = ((Entity)var3).getVehicle();
         MioType0042 var4 = this.m$$jo8SZpCW3OFkPpWMPb2mVpq6PBqby0UDcnC0pTCgIPgIux3eR8GihJupjztvj9stIjuIOnx9yGQ9zuJNEXJBFN4dRu0S32hvP;
         Boolean var5 = (Boolean)var4.getValue();
         if (var5 && var2 instanceof AbstractHorseEntity) {
            Entity var7 = var2;
            EntityControlModule var6 = this;
            if (var6.m$$rVzl1xTEwg4n3bN60uXYvq4oA038pJGqLvD07WwAElqIBJ9rweiXxnKjiq8QT3ms7eJlM4gWkojRdgvd1kQEPR62D0Y9wOiVt(var7)) {
               var10001 = true;
               break label16;
            }
         }

         var10001 = false;
      }

      this.m$$vjTt2ydZe6AXejS0ShYMWSKjoomvCQA4UJPdzWrdZy1683vNNemMHJ7b6RiF5eqR9rkOQ3SxsIKpfKfOXxauIO3u34Uri6tHL = var10001;
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1042 var1) {
      this.m$$vjTt2ydZe6AXejS0ShYMWSKjoomvCQA4UJPdzWrdZy1683vNNemMHJ7b6RiF5eqR9rkOQ3SxsIKpfKfOXxauIO3u34Uri6tHL = false;
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1208.MioType1212 var1) {
      if (this.m$$xS2szwubR786SH8YrwTNMQpLOSVUko8qQ6o2wK7zBpYUQtxfdZnLN6B8O4OukT2cY6aFEK4TKCPl0BnVaC1roYaEfIogvQul1 != null) {
         int var4 = 640819525;
         MioType1208.MioType1212 var3 = var1;
         EntityControlModule var2 = this;
         var2.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var3, var4);
      }
   }

   public boolean m$$Cht9zY3xVkEoV6bQUgIVfSajY3otPSwO3665JcgkDPRLJ8bqehpVDgsn81PbqkH8RTjs2ka6UAOWgtoDzsTyOFdI9ob5YKCsq(int var1) {
      return this.m$$vjTt2ydZe6AXejS0ShYMWSKjoomvCQA4UJPdzWrdZy1683vNNemMHJ7b6RiF5eqR9rkOQ3SxsIKpfKfOXxauIO3u34Uri6tHL;
   }

   boolean m$$RWn5owhCtYv3K8wuH3WDYVYZ5zTDBDBZFha1rULCSfVhP8i185F6rPbDEH9P8Ol03bfNscJ9PKFOtcgwkGVBScEmj7JXT0tSA(int var1) {
      EntityControlModule var2 = this;
      if (var2.isToggled()) {
         MioType0042 var3 = this.m$$zG1xQund4byHG8LwG8m7B7Xyto8VUdQBu0qniiP7srW2n1Pu9jBbpReixhtPsKDA3D1W03yAUULefBKCmtijDd0zPxh3JghFV;
         Boolean var4 = (Boolean)var3.getValue();
         if (var4) {
            MioType0042 var5 = this.m$$oyfUhuDxeG0Bfj8ZkauFga80ocO9XDs7MEYhQDBnsHRWOPN3fvaREcb1sDXzizBs23eTD03KjcLmw35O8xXO5AUTGqVEKjiTe;
            Boolean var6 = (Boolean)var5.getValue();
            if (var6) {
               MioType0042 var7 = this.m$$62IsPuHTKfMBsquvW3D7YKhuHnCwwMmloDpV0E06YUV2XfeAGedsZFHocU2lM1nMx6MHAHr1w51GCLSdAEjTtFUiMng4IJNV3;
               Boolean var8 = (Boolean)var7.getValue();
               if (var8) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   double m$$mtzdq1gl9MHnQG6kKXUqiA1mfbDsa3JtiWaV0oKBS2zznUHxhbBffjpTCamy6pwxCYKjEdejGlRGFwNzYWErHnyDL3a9xLBTa(int var1) {
      MioType0042 var2 = this.m$$Nn3PCR6dcwU3aNz7Hg2zrxuQtbbkeemhxokaW3LmlZgCxyRkCCbxeWVachCKzjDJBZj2ktfv9X4Jpz0ccTGndEpeMCbXnOBXh;
      Double var3 = (Double)var2.getValue();
      double var10000 = var3;
      long var4 = 4626319902466574909L;
      double var8 = 19.99;
      double var6 = var10000;
      return Math.min(var6, var8);
   }

   double m$$eQJmfmEOnN0EdJnkKhZ8D7R5ciyMoxoXFWD1jUxHJnn1ziYjaZl1vAn2aoAebZ2jR2bL4g3jPcK9umVIAJb5fhTRLlVltfFvd(int var1) {
      MioType0042 var2 = this.m$$fyHfYL4YhN247EhC5sShZth7XWTQCndgUxTrA44ZQhNZWiZcus5wBgarx0leF29JOYnu0Qlalo3SNZmG3ztxlmuTEig3qplVm;
      Float var3 = (Float)var2.getValue();
      return var3.floatValue();
   }

   private boolean m$$U0WmPd9SM5HyVKvlH63RjIqcTqzLf1gCYQYatGUcdvJyzCKPhB9VmnM9p6PHJDYdHPkHW9bWk3bu41IRXbiI2vwL9mxQic6Pq(int var1) {
      ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (((Entity)var2).hasVehicle()) {
         ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (((Entity)var3).getVehicle().horizontalCollision) {
            MioType0042 var4 = this.m$$QdmnO1Rlj5SG49uNEhC9lGL7EvBur2mQl88XUcwPZpaAjVa2V1jokvNkmehqm9PJ7rYzB5ATkouRiDNKacygJ9AqE2jS8q9i6;
            Boolean var5 = (Boolean)var4.getValue();
            if (var5) {
               return true;
            }
         }
      }

      return false;
   }

   private boolean m$$rVzl1xTEwg4n3bN60uXYvq4oA038pJGqLvD07WwAElqIBJ9rweiXxnKjiq8QT3ms7eJlM4gWkojRdgvd1kQEPR62D0Y9wOiVt(Entity var1) {
      if (var1 != null) {
         Entity var2 = var1;
         if (var2.getControllingPassenger() == m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player) {
            return true;
         }
      }

      return false;
   }

   private void m$$Lm3DzSDLphQglM1ldGbvFCY5WndJLbb5naKMpc3YL2ghReI4zFudzR6JZXsWkJWqyazRrUviGOQX30mSQxhL7xrFmkk8F6oUu(int var1) {
      this.m$$xS2szwubR786SH8YrwTNMQpLOSVUko8qQ6o2wK7zBpYUQtxfdZnLN6B8O4OukT2cY6aFEK4TKCPl0BnVaC1roYaEfIogvQul1 = new MioType1481(this);
   }

   private void m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(MioType1208.MioType1212 var1, int var2) {
      if (this.m$$xS2szwubR786SH8YrwTNMQpLOSVUko8qQ6o2wK7zBpYUQtxfdZnLN6B8O4OukT2cY6aFEK4TKCPl0BnVaC1roYaEfIogvQul1 instanceof MioType1481 var3) {
         MioType1208.MioType1212 var6 = var1;
         MioType1481 var5 = var3;
         var5.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var6);
      }
   }

   private Vec3d m$$9SSAAiwBQxpO0MZbAvVI0yxFn3XJ1qgBriaEDqcVebnPCzHCeEKJ82sb8mQIR5cXBrU1VhJImoann8XBN4ReqJlIp6pyAtoAH(int var1) {
      if (this.m$$xS2szwubR786SH8YrwTNMQpLOSVUko8qQ6o2wK7zBpYUQtxfdZnLN6B8O4OukT2cY6aFEK4TKCPl0BnVaC1roYaEfIogvQul1 instanceof MioType1481 var2) {
         int var4 = ((-1685511249 + (protectionSeed - var1) >>> 6 | -1685511249 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
         int var6 = Integer.reverseBytes(var4) ^ protectionSeed;
         MioType1481 var5 = var2;
         return var5.m$$RYSGf3J2QhsEY2v05c3RkA0F2dGypOIdCH0ITAWYSs3oMysWn5bSRXqywEkD7mLiOX7nICZrW75RXPV4VWh9TOUyN6ogGXySR(var6);
      } else {
         return null;
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "$\u0090\u001d\u00d8-&\u001c\u00fd\u00c6I\t\u00bcq", "3 K\u00bd\u00fb\u00e9\u0015pO\"3S+2H\u00c0*\u009b\u00ab9\u00c8\u00ed\u0097\u0090m%J"
      };
      e = var0;
      String[] var1 = new String[2];
      f = var1;
      long[] var2 = new long[]{
         1444675715759247892L,
         -1125171641722771305L,
         -3411168088563528401L,
         6278650620043429298L,
         6706921606345218190L,
         -526782983088786872L,
         958629927114284258L,
         6387976809309834687L,
         -2332145835190140898L,
         3468856293126222957L,
         4896939181134530577L,
         8177714634026829467L,
         5734022200000364294L,
         1291263008508346559L,
         8993080190053077501L,
         -1153915938999729888L,
         -4020252019797281012L,
         4239517527179577815L,
         -2267043364879307653L,
         2125993141257213211L,
         -8135069419323530861L,
         303360354234303800L,
         -1943629650498108054L,
         -5443768719791190547L,
         9010609070773834606L,
         -3241200403573056070L,
         1325689215072243251L,
         -4509850768925844153L,
         3960779818966166038L,
         5979487286110588916L,
         -1360820330146244192L,
         -2971946612255469267L,
         7532329401309847571L,
         456768521618980045L,
         2053058127746291365L,
         -3478085139685782200L,
         4728136032119044679L,
         2101301610631013880L,
         -8289294622571858537L,
         2807484918938169673L,
         -4570948176887960008L
      };
      g = var2;
      Integer[] var3 = new Integer[41];
      h = var3;
      long[] var4 = new long[]{
         730771922941022854L,
         3364168101199196523L,
         9191197031345580636L,
         8415003060330427309L,
         3257700856990658251L,
         -7231934660864265032L,
         5576914743378505545L,
         839872527076862192L
      };
      i = var4;
      Long[] var5 = new Long[8];
      j = var5;
      Object[] var6 = new Object[]{
         "%y\u0001aX{+pFi_`fq\u000b(tW?YJ`z\"\u0007qj?]S'x~j\u007f,~[KgHE:+Xx\u0004z*oGZxQ\u0006zIKs[\n+Zfs[\u0010XHfPG;}{KpC\rkF4|]\u0019~DM{#z{GZ\u0007M<Le`Vr|I\u0018A}q\u001c%jAp",
         long.class,
         int.class,
         "cM\u0004Wj6hB\u0015\u0018\t;}D",
         double.class,
         "4\"erE\u0001?-t=/\u0002+!\u007fv",
         "\taK\u0017\u0015m\u0007h\f\u001f\u0012vJiA^LU*^\u0011 Oc!n\\\rO;V6\r\u00110x\u000et14*mWA-=4r\u0016c\u00164\u000fk\u001dI)\u0019\u0015O>t\u000e\u000f&l\\lU\tHj hW+\u001dW\u0010P#N=i+g\u0001\n:0>W=?$R-\\\\<5I+<S\u001d\rz\tk\u00023\u0018",
         "KHbH\u000b2@Gs\u0007j<KLw]",
         "Unf\\b\"[g!Te9\u0016fl\u0015s{~;\u001dX=\u0000Z:|d_'o=zxI=VX)Fl\u0001s< `D\u0015AJ\u0005B\\}k]|t@8TR=ZL\u0003}q-\\D5[=\u0007c?\u0003J]\u0012Vf8\u000fO>\u0004n\"|;?vc/\\<\t`o9qb\u000bZ>\bi9\u000b`R",
         "54D\tq/;=\u0003\u0001v4v<N@p\u0002\u0001d2(~8 0<\u0007P.!2\u0000U^\u00151\u0012\r\u0016s\u0016\u000ba?\\ov\u000270/|u\"'\u000f\bq\u0014<?\u001b\u0013z\f,\b\t\u001e{t\u00169-P.\u0006\u001f\u001eS,i9\r5$/a(\"5-\u0014t\u0016h\u0006R\u000b|3\t\u0002#1Zq\b\u0014\\\u0007qd5uN\u001c-\u0011\u0010e&Wp.=(S\u0015}\u0011?\u0005\u0018\u000eO\u000f!5 *S7\u0013\u0012:.Q'\r(R4Q\u000e\u0010\u0015\u001a\u000e)\u0019\u0014a8SI9\n8\u001e!B!j\b\u001b)Ky\u0012\u0005Y\\tp1<\u001ePn25cX t\u000f:\u0005\u0013]v\u0001\f\u0004[\u000ek%l\u0015-\u0017",
         void.class,
         "/x>>\u0007\u001c/x)b\u000b\u001353)|\u000b\u00062B}$\\",
         "SjVb^\"SjA>R-I!A R8NP\u0013~\n|",
         "],;|g#S%|t`8\u001e$15a\b\u0006\u0007'g^%\u007f{EvE\u0019J$v^}\u001aT+O!KtR\u000f@\"_\u0018\b\u0019Rpe!J ]HJ\u0007~8Z$J\u0007~3\"uj{\u0001{WD6(|\rzpt\u001bv\u0000y(~}J<\u007fu\\\u0003|3WGz$}. KJ\u0018\t:FdX",
         boolean.class,
         "h\u000bk[\bVh\u000b|\u0007\u0004Yr@|\u0019\u0004Lu1.C\\\u000f",
         "\f:\u0017i*.\u00075\u0006&F-\t7\u0004ij",
         "5,\u001d\u0005v05,\nYz?/g\nGz*(\u0016X\u0018+`",
         "\u001d\u0017~{o\u001d\u0013\u001e9sh\u0006^\u001ft2w+B&\u001eNU\u00175B\u0006PM1\u001eK:N^\u001e7B;fJ1F;duPF\u0011J\u0002/_$\u0014;\u0013D3\u0002\u0001\u001c qp# \u0019\u0006b682\u0006\u0004Tr*6\u0002gLr+G\b\u0000fB$(\u001faSm\u00007$\u0016\\\\>%\u0016d\u007fO(\b\u0014g{J",
         "}aYde2sh\u001elb)>iS-d\u001fI1/Ej%he!jD3ig\u001d8J\byG\u0010{g\u000bC4\"1{kJb-Bhhjr\u0012ee\ttj\u0006~n\u0011d]\u0014soi^l0=:\u001bWKNA}$E`9Bu5j`0y`\u000b SOfh.AW>\\Nl@AAje",
         "@JUJm\u001fKED\u0005\u0010\nY_FF",
         "j#[ \u007fPd*\u001c(xK)+QiePP'\u0002(u\u00076.\u0003\u001a@\bi\u0016!9c~Ev\u00114as?4\u0006;zZn\u000eD=\u007f\fK\u0004\"/_Q6\u007f\u0013~'un5%\fAST?/>fmi$8*{^^wFuN\b1\b3|N\u000e^7 \u0001lMo\u000b\u00009ck3$G+.",
         "\u0004\u00037\u0003q\u0013\u0004\u0003 _}\u001c\u001eH A}\t\u00199q\u0018%L",
         "-`#]+-&o2\u0012W4)o4^i$",
         "p_I.x7~V\u000e&\u007f,3WCgElNtW%).Yk\u0000:R`.\u000f\u000es\u007f\u0017tQ\u00013\u007f\u0001EB>\u0012A:)J+uF2uV3'@\u0001{{ )P %\\&\"{kTm\u0017\r\\1NMPt)oV^6,v5ow\r \u007f\u000fKH2-x\u001fHj,'((X\u000f\u0017\u0011x",
         "~\bE/\f-p\u0001\u0002'\u000b6=\u0000Of$\u0012 \\)\u0004\r AU%\u0007U!}:\u0012*\u000bqfT\u001f\u000e2!_\u0001\t\u0010\u0001.&\u0005 t\u001f\f}\u0001\u000f:Q\u0016P\u0002\t0PtX\u0002\u0013&\u000b)[ %\u0010\u000b7+X\u001a%/wp&\\\u0012Prb>\\\b&2+,\u0004\u000371K\u0019\u0006\u0001\u0000v$\u0001S\u0014=",
         "8L\u0007#5/3C\u0016l]/=L\u0005",
         float.class,
         "o\u0011,QO a\u0018kYH;,\u0019&\u0018K\bL1`j|\u000b01k\t`\u000ef<Z\u000bd;N\u0015Uz\u0010<J\u000eWLG}3\f4~S{N\rh\u007f\u001e\u0003E>7olw@\u0017N^`7cD5\fG\u001eq2OQ@\u0000zA3ZI{FFqJM+oEGF`?2Eqzh8m3I\ba",
         "gXv\u001e1ngXaB=a}\u0013a\\=tzb0\u0004o",
         "\u0004d1\f2t\u0004d&P>{\u001e/&N>n\u0019^t\u0011o%",
         "\b'\u000e#\u001ay\b'\u0019\u007f\u0016v\u0012l\u0019a\u0016c\u0015\u001dI=C",
         "Rq{L\u0016^\\x<D\u0011E\u0011yq\u0005%y\r$2v\u0015UGa7b0G\u000b]d\u0015.zf&\u0006T\u0018tS 7LO\u0002OXmq\u001d\\UZ\u0003K>IQu\u0004j;K\ts>@.zmR\u0000\u0019\u0014Eq^\u0014\u00123CQP:F5vgR,j\u0017uL~\u001bP\u0007sJ[:J7r[]l\u0014,",
         "\u007fGl{8\u0005\u007fG{'4\ne\f{94\u001fb}/aa",
         "/\u0017",
         "{tmtt\u0011u}*|s\n8|g=u<zP\u0011h,HRw\u0002[yGLB/]o$&rz\u007f+\r[k)}J\u0007Rz(wz\ntD\u000fmH\u000bGA3cl\u0010oY\u0019HnH[z,*V\u0016s)\u0001\u007fs=FX3\\G\rPv\u0015!l,D$zOT4U(2xD=g\\\u0002Iu",
         "c_'\u0000\u0011khP6Ovi}[6\u0004M",
         "Tzu\u007f 5\u0016g\"\u007f\u00185D2it\u007f,$FVwZ\b\u0012CU[\"m1DllF!1rlDG?\u0002rOGfl\u0004TrLR\u0000\u0013~(T`;\u0007P|ad.*~v|%*.b.>ej\u0014F)Z`\u001d\u0010e)J\\+\u0002bvhv\u001a,wN?]\u0001U!~~u>\u0019SA\u0005wk\npa~|2\u000f/\u0013:zk\u000b!kygk\u0007\u001e",
         "}S*\u0019D@t\u00166\r(SlW \u001aNDML?\u001amYuI;\f(D+\u0012k\u001eT@hSZ",
         "(6w'v;{<2'\u000fg&8/ cUuzqx5\u0002z?1%f{%:/z\u000f",
         "?,QcYbyf\u0005|)u-;PFrYHv\u001eWp`yPYX{zHi?\\\u0011aqY\u0007&yR8n\u000eWSqhZ-dBNl}\u0007EbbA\\\fPjR1-\u001aw\u0019uXV; B@Km<$wpCV\u0004z@vg'1Wo,[z\u0018_MQy)\u0019l`lf^!\u001d\u0010mdf\f%Vjm&a~Ladm\\cM-;\u0017",
         "a|\u007f\u0012:\fcy+\u0003GSf=\r\u000e;I\\&\t\u000b [|A~\u0012\"Cmy8\u0015+\u0003\u0000#y\u0003~\u000b80;\u001f{2",
         "R\u0017\u001eA_s\u0014]J^/d@\u0000s\u0007pd4@\u001fdj<,]p|Qe,\u0012\u0015eM@\u0015GrF]E\u0002\u0015At~X=ERprj\u0000RlN]J/tNu\u001e_\tJk\u000eW?4lls~m,tM\u007fp0\u0006sM\u0004E|P\u0015oe\u007fk\rm\u0014APE]I^fNjRtW?\u0016|\t]C\u0007P{\u0000\u001d.\u000eT\u007f\u000eEWQQaQ,",
         "\u0010\u001f\u0013_ch\u0017B\u001b\u0005^w\u000b$\u0019\n1r\u001d\u0014~T%h\u0012\u0011\u0007\u000b vMx",
         "\"w^}\u0016i`j\t}.i2?D_a}}*duI1@q}i\u0017F@-vaUv!U\u0000:oR^K^\\Sf|xiMir%~hXSoQHsXvUSPyY@AF|C:Nn@Wi?aG!QIjI`ZTa9|bA|ChvhexJGHjsZg\u0007\u0017q{bU?Qvr\"88L7},@{Q7q\u0013",
         "8}\u0010)\u0014\u0017ln\u0013+hDhgw)\u0007MopL{\bMg\u001cL}\b@n'\u001er\bH\u0002",
         "[\u001byi)<\u0013H`qTf\u0006[}u8TV\u0018%/TaUK$+lr\u0017W!\u00126=\u0007\u001e$*%\u007f\u001b\u001b\u001d",
         "x+G7>\u0018-4\u0007FTb<\u001cl'mI'pg{?X\u0004\u0012yy_\u007f#)F#>\u001b\u0004*O7>\u007f\u0004w]\u000f]W\u001a\u001d\u00009_o\t$V;bdz'\u0001\bkh#\u0002G\n|\u007f+\u0010a\u001e}y\u0014|w\u0002cf{/G4h\u001a\u0007*`\u0016@H}\u001cf\u0006ml\u0003=\u0004\u0006vF\b\r=:<\u0019u$A>\u007fXDt@#wK|2G*7&",
         "b\u001c\u001dw^<;\u0004\u0003`?3>\u0003\u0011oR\u00010\u001a\u0006f?d6\u001e\u0016g\u000469\u001e\u001e\u000b",
         "\u0018]8=K\u0010UF\"?qOEG:<\u001d}\u0013\u0005ffO*J\u00056bH\u0012YG*gq\u0015J\u00009d\tVW\u00005[",
         "5\u007fy\u001cu\u000e<;*\u001a\u0005\u0013t*\t\u0001[M1f(D<K7a \u001bJ7\"e\u0005\tW\u0012\u0004D&5[\u0015\u0000l&'4\u000e*w%)_O`x\u0006\u00065L1B.;\\\u001d`;~\u0016B2\u0001E-=y/1\\\u000e\u00074.\u0013>%>\u007f1;e8\u0013c;\u0000l\u000fC}8*c\u001e\u001ddO*W\byk\u000b8t{Bj\t`6D",
         "+%;\u0000-\u001bmoo\u001f]\f92q /\r,nW3\"\u0006)x0\u0014\u001bW-c[/#\u0010)yBFfYm\\D\u0007\u0019\u0017Y&4!\" Xzr?\u0017+$dt\u0013<9exH\u001c<\u0010%GWE8\u0012*sI\u001a\u0018UzAh\u0019?3yqu\u0012d\nLSS$cSY&ZO\".t@w~m\u000fwx1D \u0014mz\u000bO&\u0017wwr\u0010#\t(\u001e",
         "}nLz\u001dV;$\u0018emAoy8aVh1\u000e0@\u0015D\u001a:\u0018AT@/\u001a\u0016z#o\u0012h#b\u0001f\u0007?\u00169\u000bM\u0000\u0010\u0004oVu\u0007o\u0013d7I\u0002i\u000eJ\u0010H1\u000fBF?t8\n\u001fF2]2<\u000e^\u0017y=43C4txm\u0019_4T#\u0011Ct\u0017j&6\u001f4#\u001a$\b\u0001\u0004TY&$\u0011<\u0012^/d|;\u000f\u001f j\u0004x\u0012\u001f,U",
         "\u0018k%J1\u0015\u0018m%\u0012Z\u0010\u001f/y\u00176\"Oc&MZD\t-{\u0019#\u001b\f3$pe\u0017I0&\b&\nI<\u0019",
         "-\u0005\u001f\\\u0013\u00024\u0012CRu\tjYYI\u0012\u0010\n-fJ74<(efOQ\u001f/\\Q+\u001d\u001f\u0019\\y*\u0003,\u0019\u007fz\u000bP*?Bq?<=\u0015\u0018i\r\u0007);L\\\t\u0012\u0004\u0015FAH\u0016\u0000\t\u001e\u0003\bV:-\u0019g\r!>\u000e\u0019w1\u0017,\tFU\u001b&\u0002\u001c~\u00020={JNC\u0018\u000278q8\u0019\n$\u0007]\u0007\rW>M#\u0007\u0017W%J[D\nW)u",
         "\u000f\t\u0005;O]\u000fH\u0001y1IC\u001c\"m`m\u0013H\nI_M\u0017J$^Te\u0013L\u0007f\fU.y+rXi3B\u0013`\\|\u0013I\u0012c\\g\fS\u00193]u(W,HsJ\u000bZ\u0016m~\u001cWj\u0019jpqRo\u0002Hl]\u000ehU_\u000f\\2\r79~gVl5LlU\nn\u0006L^m4Y\u0013\u0003\u0000W\u0011R\u0002z_R\u000f\rk",
         "^ Q\u000bfmIf\u0006\b\u0003x\u0017vc5RvigY)e|[9V\u0015b`u\u000bf\u0010Ogg4\u0003\u0018~'w\u0011f\tO{C3G\nJVT\u001fFNbaF\b\u0007\b:bP\b\u000e*fXp\u000b}MXa\u0004'^*ip|\u0001N,SDa?y\u001e`O@\u001fX,\u007fFU$DJ<[q;zu8r[7SNj}[??Nl}V6\u0004\u001cc}^Z\u0004\u001acpWaV\u0015cx;&\u0005J2tG\"F\u000b\u0003&T:R\u00198t[:Zu",
         "A\u0007jx<6VA={Y#\bQ\u007fM(\u007fv\u0006]<hvA-G\u007f=\u0014\u007f\u0001?lg$k\u001d5m\u0005\"I\u001b={\u0005<j8`ki\tz&n} \f\u007f,uB+\u0007U3a6\t7v\u0005jE;\u001dD\u0016oe>\u0006z\u0005a|\u0018\ba\u0004fi7~\u001c#t|\u0003\u001fT\u001f4=0\u0017i\u0019B\u0006`;A\fi>&<HL\u00047\"8F\u0014}h'&\u0019}",
         "{u4\u0016fm=?`\t\u0016zibm(m$\u0018\u0013e&_m\u000e1y\n&Z$1X8lT:\u0010x\frxt\u0003F1lZ\"p5WWz\u0018)f/-D\u001d\u0013y\f)N!3d\u001aYgx~@RiV95~(]Py\u0015|\u0017Xg+$a\nX]\u0001\rH4tQt2\\Xum\u0014\u00144h(}!qjYpc\u007f0\u0004Qkz4#<\u0017lstN;\n-|z6x\u0017-pE",
         "\\Z&@j\"\u001eGq@R(\rB\u001eS6:\r>}\u0005+w\n\u0005?E)}`",
         "\u000bJXg\u000e&C\u0019A\u007fs|V\n\\{\u001fN\u0006I\u0002!s(@\b^u\nwE\u0016\u0001\u001c",
         "J\u00166\u0001YNS\u0001j\u000f?E\rJP4doO]H_f@Z+[_A\u0018\u001c\r1?\\i\u0019(0\tpQY!K\tt`\u0019'V,`qz\u001d1\u0002zQZ9lXU{{6s\u0014@mB*5\u0000{Af65\u0003~ks\u001cUZ\u0002zq>TYa\u007fAWV\"bQgXm\nppP=Pe\u0006]D\u0017g]@ZMW\n\u0006ZQD\u001c7\u001b[\u001d\u001bf",
         "l\u000fapF|)_<:vyy\u001alz\rn^\u0015}m\r\u0003-\u0019dq\u001b;k\u001em1v:i\u0001pmN|n\b0\u0000",
         "Q\tH9f;B]]u\u001f#^\u0011|${?X\f^8\u001f;V\u001cG3\"&WP\u0018I :\b\u000e\u001d1c'\b\u0002\"",
         "93L(Xtq`U0%.dsH4I\u001c4?\u0015o%{omNi\u001f6twLS",
         "_~ Nev\u000bm#L\u0019)\u0004yGNv,\bs|\u001cy,\u0000\u001f|\u001ay!\t$.\u0015y)e$(\u0015t ^v'\u0015|L",
         "RI\"\u001e\u0011}Y\u0006$\u001c.._\u001f \u0003G\"f\u0011 \u0013CD\t\u0003:\fG=V\u0006$S.",
         "AYs&C&C\\'7>vD\u0003\"'`qD\u0019&[\\&L]rcOdPXK",
         "_UffKw\u0005\tt#r\"BDY@\u0002+T&idN7\u0013\u0017BX85\u0015'Ex*\u0004\f-BVB\u0016\u0005P+]\u001c#(X+}98-\u0012{O\u001e\u001f)0FW\u0011\u0003U\f&`(x\u0014!yZ\t\u0001\u0014QEY\u0002.\u000e-g%B\f))^%;\u0016<U%M\t\u0004\nUrv8)1P_\u001dC<\u0010\nrd\u001c9\u000eU\u001b",
         "12\fT/=23N\u0017\u0014*8?\\\u000ex\u0018l\u007f\u0007U\u0014~.=^\u0000m!+#\u0001i",
         "nur\bEl#nh\n\u007f33op\t\u0013\u0001c-,T\u007f=1lz\u000e\u0004l&\"an",
         "!L\u001d4SbtS]E\r'xw\u001a\u001a-!!r-\u00192\u001ftM*+7\r`D\u001e\u0019'\u0000AK;725Zp?\u00063eROV)\b\u0011wS9'\u000bcz\u0011&\u001a4dZ\u0015-\u0018\b8%A!+;\u0007q\u0016?x\u0010\u0016cT\u0015|W\u0012vn*!$&`u\u0015)\u0001\u001dFd*?\u0011'yXgxT%-@\\:\u0014''*X'P?\"R\u001b:P3\u001d",
         "qj.)=\u0014b>;eD\u0012?\"(\u001b\u0000'Bp;\t#9h>u3\u0007\u0006Nq\u0006\u0018?7Td>e+3\\I>b\r>uM'26&/2\r2\u001d.ch>;&2kG&)\t\u0006zE;%\u0005I+Qx$|9.L}c=<}U.0\u000e\u0012hs\u001f!?\u000b\"Py\"\u00068va.Y\u007f\u0018sc(b-\u0017skD",
         "\u0000l\u00105+,Yt\u000e\"J+\\h\u0019\u0003+3@R\u0011\u0005-2Qj\u001bI6u\u0004?\u001f526E\u000eM&*\"W5\u001f)**;",
         "w\u007f3O\u000b2`9dLn'>)\u0001q?)@8;m\b#rf4Q\u000f?\\T\u0004T\"8Nka\\\u0013x^N\u0004M\"$jl%N'\t}@$\n\u000f>oWeLW=yWln\u000b\u0007YT\u001f\t5>-x<n\u0004/U^,h>\u001bH`\u001bZ\r\u0010i@:h\u0012\u0019|{&\u000eQ\u0004Xd\u00181\f|~<d\t\u001f>b9]WQ=uz?XS:l\u0005f^\u000e/~>4Q\u000e'\u0012c;_\f#,oeO\u000eB",
         "p\u0015Ch).i\u0012\u0018?J{;G!\u0016\u001buEV\u001b\n,\u007fw\b\u00146+cY:$3\u0006dK\u0005A;7$[ $*\u0006xo\u0002\u0005)\u0003Ux.\u0004m+bj9E+sa|9L\t/[\\:?n\u0011b(\u0016\u001c\t sP0\f\u000f\u001aGM\u000e;=)Ll.\u001a\u000f6Ey\u0015\u0006iuX]\n8V.o'VF$-ne\u0015}g1`u\u0002\u000484~*k"
      };
      m = var6;
      String[] var7 = new String[76];
      var7[1] = "java/lang/Long";
      var7[2] = "java/lang/Integer";
      var7[4] = "java/lang/Double";
      var7[10] = "java/lang/Void";
      var7[14] = "java/lang/Boolean";
      var7[27] = "java/lang/Float";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "EntityControl";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Helps with riding entities.";
   }

   public static class VisibilityRule01 implements Predicate {
      private EntityControlModule m$$w8BX7fKpRtomWmkJLIuS6KDoRgLMRw9ndqoQsbOmxg9SjtZceFbgWrsOoQeeP3hfxI0guq5fYBD8t2giLlOs06Sb3OsLSp8mr;

      public VisibilityRule01(EntityControlModule var1) {
         this.m$$w8BX7fKpRtomWmkJLIuS6KDoRgLMRw9ndqoQsbOmxg9SjtZceFbgWrsOoQeeP3hfxI0guq5fYBD8t2giLlOs06Sb3OsLSp8mr = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$w8BX7fKpRtomWmkJLIuS6KDoRgLMRw9ndqoQsbOmxg9SjtZceFbgWrsOoQeeP3hfxI0guq5fYBD8t2giLlOs06Sb3OsLSp8mr.m$$oyfUhuDxeG0Bfj8ZkauFga80ocO9XDs7MEYhQDBnsHRWOPN3fvaREcb1sDXzizBs23eTD03KjcLmw35O8xXO5AUTGqVEKjiTe;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule02 implements Predicate {
      private EntityControlModule m$$biw8EHRRwFrhGiCUMUq0yAgIqJ2vwNwBUGa6sHLazavC95257Elubn7JtREEndmkR7824XXJ8eegyBrE70k7bQRQgP47hAHz0;

      public VisibilityRule02(EntityControlModule var1) {
         this.m$$biw8EHRRwFrhGiCUMUq0yAgIqJ2vwNwBUGa6sHLazavC95257Elubn7JtREEndmkR7824XXJ8eegyBrE70k7bQRQgP47hAHz0 = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$biw8EHRRwFrhGiCUMUq0yAgIqJ2vwNwBUGa6sHLazavC95257Elubn7JtREEndmkR7824XXJ8eegyBrE70k7bQRQgP47hAHz0.m$$oyfUhuDxeG0Bfj8ZkauFga80ocO9XDs7MEYhQDBnsHRWOPN3fvaREcb1sDXzizBs23eTD03KjcLmw35O8xXO5AUTGqVEKjiTe;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule03 implements Predicate {
      private EntityControlModule m$$yX658hl9wruiwdwC4JQRepVTgkcKGpCKV95Tx72Lcm14xE5GykCAv98gu1ZBQ0Oa5EjVZ9An9T0wq3EiiijtjGrC76NbbpRZH;

      public VisibilityRule03(EntityControlModule var1) {
         this.m$$yX658hl9wruiwdwC4JQRepVTgkcKGpCKV95Tx72Lcm14xE5GykCAv98gu1ZBQ0Oa5EjVZ9An9T0wq3EiiijtjGrC76NbbpRZH = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$yX658hl9wruiwdwC4JQRepVTgkcKGpCKV95Tx72Lcm14xE5GykCAv98gu1ZBQ0Oa5EjVZ9An9T0wq3EiiijtjGrC76NbbpRZH.m$$oyfUhuDxeG0Bfj8ZkauFga80ocO9XDs7MEYhQDBnsHRWOPN3fvaREcb1sDXzizBs23eTD03KjcLmw35O8xXO5AUTGqVEKjiTe;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule04 implements Predicate {
      private EntityControlModule m$$TvkYoRpJtDq4iLnxs6dmtTg1GN0XXr9RAyBtxwmJ5Zk2vgHu2kNBsm4JAP4wE2Yh7sj29mxGMdi90XOL0kLQDDs3OuxWrAgLn;

      public VisibilityRule04(EntityControlModule var1) {
         this.m$$TvkYoRpJtDq4iLnxs6dmtTg1GN0XXr9RAyBtxwmJ5Zk2vgHu2kNBsm4JAP4wE2Yh7sj29mxGMdi90XOL0kLQDDs3OuxWrAgLn = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$TvkYoRpJtDq4iLnxs6dmtTg1GN0XXr9RAyBtxwmJ5Zk2vgHu2kNBsm4JAP4wE2Yh7sj29mxGMdi90XOL0kLQDDs3OuxWrAgLn.m$$oyfUhuDxeG0Bfj8ZkauFga80ocO9XDs7MEYhQDBnsHRWOPN3fvaREcb1sDXzizBs23eTD03KjcLmw35O8xXO5AUTGqVEKjiTe;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule05 implements Predicate {
      private EntityControlModule m$$iu5VNP0glO1zGrRbUcmGageYj5f4jdHjs8Sbg1PWFtT71toWZv9yG201uwCXj8K8WDrYcO8MlmawlZ6clRLvR2NVZi0TxbN3C;

      public VisibilityRule05(EntityControlModule var1) {
         this.m$$iu5VNP0glO1zGrRbUcmGageYj5f4jdHjs8Sbg1PWFtT71toWZv9yG201uwCXj8K8WDrYcO8MlmawlZ6clRLvR2NVZi0TxbN3C = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$iu5VNP0glO1zGrRbUcmGageYj5f4jdHjs8Sbg1PWFtT71toWZv9yG201uwCXj8K8WDrYcO8MlmawlZ6clRLvR2NVZi0TxbN3C.m$$oyfUhuDxeG0Bfj8ZkauFga80ocO9XDs7MEYhQDBnsHRWOPN3fvaREcb1sDXzizBs23eTD03KjcLmw35O8xXO5AUTGqVEKjiTe;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }
}

package me.mioclient;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.function.BiConsumer;
import java.util.function.Predicate;
import me.mioclient.portable.NativeBridge;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ClickSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.network.packet.s2c.common.DisconnectS2CPacket;
import net.minecraft.network.packet.s2c.play.CloseScreenS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.network.packet.s2c.play.GameJoinS2CPacket;
import net.minecraft.network.packet.s2c.play.InventoryS2CPacket;
import net.minecraft.network.packet.s2c.play.ScreenHandlerSlotUpdateS2CPacket;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.thread.ThreadExecutor;
import net.minecraft.world.World;

public final class MioType0948 implements MioContract1416 {
   private static final int m$$Kt8HP7unewv5lwfiPWrL9Jw6gCkzln5lzWSn05w0dGThE2hdIQSeJFxoeeVh7TIT9bLbOuTXMHZI26kPNaB2PD56Ccqop0zpK = 71;
   private static final long m$$0wgmZ7nkzoO1E8FDt6JmiI0hozaXNRRcinAeCwpIKyBOVY3WnpWplQkP6UTaSEdG8bOm0lhlqlp50dFD48Y0wNs0aUWC8rpZz = 4000L;
   private static AntiCheatModule m$$gU6kearSkNbSwxBDpd1NzpNoJmQ5Qy8ndYga0aDwTW8EmM0TbrHSt97kJjtXfWOL0ICXGszYN3DuK4PTRP7q4s8QqdftLOQFQ;
   private static XCarryModule m$$xIUHSzKsocNpNGXr1fxmCT638xq1lififlMiZR9CLSwfFGrOlvFZanJ9EzlJedhSA4B05kACHlquScUfJ1wZtcxUkEBlcnk5v;
   private final Map m$$buVQMz50rsRPAeB2GcOPPakq1O5U9ai45kJVmzMMgn7LQPn1UYjsAPsEELn929WJDfBTEcQQCa8ChMJCGSWU0REbHbXs8DVJ1;
   private final Queue m$$Cp29kuaqx8sg6eTj8oNiJxVSFOSbFE3lOpmmVx3i9LItjPfSL9EVbiKHGgAhLeBrNhbyiEK30UAEGBuErfn43F8UoxKPfusCj;
   private final MioType0557 m$$jfjtNNg8WIifYXu77msYZznuWEjONItamYIwIfTnqjCC9qBF9HIHa79BbceoNHPMQI3VZ6KvaA431zrvqlNiY5jr2OvstfFPL;
   private final MioType0557 m$$BFMaSuUavJBIyMGiKmJSLrQJr4X2yauzEdkJL4e3andvaKEttAnwnGRgr6rqO9RdeH1zkRqoMIA4ZOtwtD3mGUq5yaRHM4dB9;
   private volatile boolean m$$47aCwVYWtJlPaSJLQOs3vo5RlcrQLCAne0LYmj06Lr95dfcVV5KKq4V0zVcllE5jxfgKyTs24B3HD8AbF1pM7K5p5Nw41C2sI;
   private volatile boolean m$$KlIX0WaQKSVYGr3Z5kncbxXkKRO4bLhTw3yPOoQdbB3eT82I5BAivcOOqxhBDMwTML3H9XL7fqLzCKuoULTeWzSidlMR6wzEd;
   private volatile boolean m$$FnHG9p80pZTwwyCNdI153nVhLdQK25wAgTGrgbJkyQodVUkFRResIYSJMN9k8aP8IT9Pq24D5fV4nMYWzOgtqXw0RMg4iJoRx;
   private boolean m$$aVRmDq93WGMN3Lx1E7E859tJpRzJCuCBThgNMKhsXaxiq2IKJvQB73K7IVdACPozxGPq82a9YF1G5lL8z5Zufpt7jFWVfn2oP;
   private int m$$gqfbK6v7wIOaswTz0dBcFG1iglEchXFt34MCxiJppEvQ7EinoXoOddGsf1NJdJ4edRvMNR2EBEUnDrlCfZH8Zauy4mk4hQR0g;
   private boolean m$$GKGjiaJZdnW4IDcq25AFJQ4WnZCicv1FSLrgR8vJW81OgXaZUjkUHFn2w3vIERn9oYUMblSAY4UMLzqwCG6TN5NGPcT0avjGQ;
   private static int protectionSeed = 339746664;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   public MioType0948() {
      HashMap var1 = new HashMap();
      this.m$$buVQMz50rsRPAeB2GcOPPakq1O5U9ai45kJVmzMMgn7LQPn1UYjsAPsEELn929WJDfBTEcQQCa8ChMJCGSWU0REbHbXs8DVJ1 = Collections.synchronizedMap(var1);
      this.m$$Cp29kuaqx8sg6eTj8oNiJxVSFOSbFE3lOpmmVx3i9LItjPfSL9EVbiKHGgAhLeBrNhbyiEK30UAEGBuErfn43F8UoxKPfusCj = new ArrayDeque();
      this.m$$jfjtNNg8WIifYXu77msYZznuWEjONItamYIwIfTnqjCC9qBF9HIHa79BbceoNHPMQI3VZ6KvaA431zrvqlNiY5jr2OvstfFPL = new MioType0557();
      this.m$$BFMaSuUavJBIyMGiKmJSLrQJr4X2yauzEdkJL4e3andvaKEttAnwnGRgr6rqO9RdeH1zkRqoMIA4ZOtwtD3mGUq5yaRHM4dB9 = new MioType0557();
      this.m$$gqfbK6v7wIOaswTz0dBcFG1iglEchXFt34MCxiJppEvQ7EinoXoOddGsf1NJdJ4edRvMNR2EBEUnDrlCfZH8Zauy4mk4hQR0g = -1;
      MioType0948 var3 = this;
      MioType0280 var2 = m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
      var2.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var3);
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = 200)
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1257 var1) {
      Queue var10000 = this.m$$Cp29kuaqx8sg6eTj8oNiJxVSFOSbFE3lOpmmVx3i9LItjPfSL9EVbiKHGgAhLeBrNhbyiEK30UAEGBuErfn43F8UoxKPfusCj;
      Predicate<Long> lambdaLocal3 = var0 -> {
         long var10000x = System.currentTimeMillis();
         Long var1x = var0;
         return var10000x - var1x >= 4000L;
      };
      Queue var2 = var10000;
      var2.removeIf(lambdaLocal3);
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = -200)
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType0515 var1) {
      MioType0515 var8 = var1;
      if (var8.m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ() != MioEnum0880.Post) {
         synchronized (this.m$$buVQMz50rsRPAeB2GcOPPakq1O5U9ai45kJVmzMMgn7LQPn1UYjsAPsEELn929WJDfBTEcQQCa8ChMJCGSWU0REbHbXs8DVJ1) {
            ArrayList var3 = new ArrayList();
            Map var10000 = this.m$$buVQMz50rsRPAeB2GcOPPakq1O5U9ai45kJVmzMMgn7LQPn1UYjsAPsEELn929WJDfBTEcQQCa8ChMJCGSWU0REbHbXs8DVJ1;
            BiConsumer<Integer, MioType0948.MioType0949> lambdaLocal10 = (var1x, var2) -> {
               long var10000x = System.currentTimeMillis();
               MioType0948.MioType0949 var3x = var2;
               if (var10000x >= var3x.b()) {
                  Integer var5x = var1x;
                  List var4x = var3;
                  var4x.add(var5x);
               }
            };
            Map var9 = var10000;
            var9.forEach(lambdaLocal10);
            ArrayList var11 = var3;
            Iterator var4 = var11.iterator();

            while (true) {
               Iterator var12 = var4;
               if (!var12.hasNext()) {
                  break;
               }

               Iterator var13 = var4;
               Integer var5 = (Integer)var13.next();
               Integer var15 = var5;
               Map var14 = this.m$$buVQMz50rsRPAeB2GcOPPakq1O5U9ai45kJVmzMMgn7LQPn1UYjsAPsEELn929WJDfBTEcQQCa8ChMJCGSWU0REbHbXs8DVJ1;
               MioType0948.MioType0949 var6 = (MioType0948.MioType0949)var14.remove(var15);
               ClientPlayNetworkHandler var34 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.networkHandler;
               MioType0948.MioType0949 var16 = var6;
               ScreenHandlerSlotUpdateS2CPacket var18 = var16.a();
               ClientPlayNetworkHandler var17 = var34;
               var17.onScreenHandlerSlotUpdate(var18);
            }
         }

         this.m$$aVRmDq93WGMN3Lx1E7E859tJpRzJCuCBThgNMKhsXaxiq2IKJvQB73K7IVdACPozxGPq82a9YF1G5lL8z5Zufpt7jFWVfn2oP = false;
         XCarryModule var19 = (XCarryModule)NativeBridge.module(XCarryModule.class);
         if (!var19.isToggled()
            && !(m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen instanceof HandledScreen)) {
            int var23 = -1642444778;
            long var21 = 50L;
            MioType0557 var20 = this.m$$jfjtNNg8WIifYXu77msYZznuWEjONItamYIwIfTnqjCC9qBF9HIHa79BbceoNHPMQI3VZ6KvaA431zrvqlNiY5jr2OvstfFPL;
            if (var20.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var21, var23)
               && this.m$$47aCwVYWtJlPaSJLQOs3vo5RlcrQLCAne0LYmj06Lr95dfcVV5KKq4V0zVcllE5jxfgKyTs24B3HD8AbF1pM7K5p5Nw41C2sI) {
               long var35 = System.currentTimeMillis();
               int var25 = -222486712;
               MioType0431 var24 = MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz;
               if (var35 - var24.m$$pRoeA7lZZzGM8VB7r6nwSfGdQEdR4Z48OBfChskt6774sp1VAinURoofHWlvHennG42eF9C5CvX23l7751fNSAe9QK44AeQZY(var25) <= 2500L) {
                  int var26 = -1619642459;
                  if (MioType0626.m$$ChrnjTEzNG9415EldTBjV1bblLHCb8rl3cr1B0xvFhThigK4iGQmHK8Tf7eQRZDifRrJtNEyyW3j8TSOiiuHiXTq7OGEPndVD(var26)) {
                     int var30 = -1642444778;
                     long var28 = 200L;
                     MioType0557 var27 = this.m$$BFMaSuUavJBIyMGiKmJSLrQJr4X2yauzEdkJL4e3andvaKEttAnwnGRgr6rqO9RdeH1zkRqoMIA4ZOtwtD3mGUq5yaRHM4dB9;
                     if (!var27.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var28, var30)) {
                        return;
                     }
                  }

                  int var32 = -808696162;
                  MioType0948 var31 = this;
                  var31.close(var32);
                  return;
               }
            }
         }
      }
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = -100)
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1552.MioType1555 var1) {
      MioType1552.MioType1555 var4 = var1;
      if (!var4.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
         MioType1552.MioType1555 var5 = var1;
         if (var5.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof ClickSlotC2SPacket) {
            this.m$$47aCwVYWtJlPaSJLQOs3vo5RlcrQLCAne0LYmj06Lr95dfcVV5KKq4V0zVcllE5jxfgKyTs24B3HD8AbF1pM7K5p5Nw41C2sI = true;
            int var7 = -1036018400;
            MioType0557 var6 = this.m$$jfjtNNg8WIifYXu77msYZznuWEjONItamYIwIfTnqjCC9qBF9HIHa79BbceoNHPMQI3VZ6KvaA431zrvqlNiY5jr2OvstfFPL;
            var6.reset(var7);
            int var8 = 1544213453;
            if (!MioType0684.m$$ZnTxgT3x2u3ZKnZFztYUzSSKykLWIIPF99xQEq9MdDgUo4UYH47QtQk1v2T3uiEaGhd1C1ZTmMZ6rNvMTQ6Lqq0fCtT4nSdnd(var8)) {
               MinecraftClient var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
               Runnable var10 = () -> {
                  Queue var10000x = this.m$$Cp29kuaqx8sg6eTj8oNiJxVSFOSbFE3lOpmmVx3i9LItjPfSL9EVbiKHGgAhLeBrNhbyiEK30UAEGBuErfn43F8UoxKPfusCj;
                  long var1x = System.currentTimeMillis();
                  Long var4x = var1x;
                  Queue var3 = var10000x;
                  var3.add(var4x);
               };
               MinecraftClient var9 = var10000;
               ((ThreadExecutor)var9).execute(var10);
            }

            if (!this.m$$KlIX0WaQKSVYGr3Z5kncbxXkKRO4bLhTw3yPOoQdbB3eT82I5BAivcOOqxhBDMwTML3H9XL7fqLzCKuoULTeWzSidlMR6wzEd
               || !this.m$$FnHG9p80pZTwwyCNdI153nVhLdQK25wAgTGrgbJkyQodVUkFRResIYSJMN9k8aP8IT9Pq24D5fV4nMYWzOgtqXw0RMg4iJoRx) {
               MioType0280 var22 = m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
               MioType1025 var12 = new MioType1025(MioEnum0880.Pre);
               MioType0280 var11 = var22;
               var11.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var12);
            }
         }

         label34: {
            MioType1552.MioType1555 var13 = var1;
            if (!(
               var13.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof CloseHandledScreenC2SPacket
            )) {
               MioType1552.MioType1555 var14 = var1;
               if (!(
                  var14.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof DisconnectS2CPacket
               )) {
                  break label34;
               }
            }

            this.m$$47aCwVYWtJlPaSJLQOs3vo5RlcrQLCAne0LYmj06Lr95dfcVV5KKq4V0zVcllE5jxfgKyTs24B3HD8AbF1pM7K5p5Nw41C2sI = false;
         }

         MioType1552.MioType1555 var15 = var1;
         if (var15.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof UpdateSelectedSlotC2SPacket var2
            )
          {
            UpdateSelectedSlotC2SPacket var16 = var2;
            if (var16.getSelectedSlot() != this.m$$gqfbK6v7wIOaswTz0dBcFG1iglEchXFt34MCxiJppEvQ7EinoXoOddGsf1NJdJ4edRvMNR2EBEUnDrlCfZH8Zauy4mk4hQR0g) {
               MioType0280 var23 = m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
               UpdateSelectedSlotC2SPacket var17 = var2;
               MioType1590 var19 = new MioType1590(var17.getSelectedSlot());
               MioType0280 var18 = var23;
               var18.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var19);
               UpdateSelectedSlotC2SPacket var20 = var2;
               this.m$$gqfbK6v7wIOaswTz0dBcFG1iglEchXFt34MCxiJppEvQ7EinoXoOddGsf1NJdJ4edRvMNR2EBEUnDrlCfZH8Zauy4mk4hQR0g = var20.getSelectedSlot();
            }
         }

         MioType1552.MioType1555 var21 = var1;
         if (var21.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof DisconnectS2CPacket) {
            this.m$$gqfbK6v7wIOaswTz0dBcFG1iglEchXFt34MCxiJppEvQ7EinoXoOddGsf1NJdJ4edRvMNR2EBEUnDrlCfZH8Zauy4mk4hQR0g = -1;
         }
      }
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = 100)
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1552.MioType1554 var1) {
      MioType1552.MioType1554 var4 = var1;
      if (var4.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof GameJoinS2CPacket) {
         this.m$$GKGjiaJZdnW4IDcq25AFJQ4WnZCicv1FSLrgR8vJW81OgXaZUjkUHFn2w3vIERn9oYUMblSAY4UMLzqwCG6TN5NGPcT0avjGQ = true;
      }

      MioType1552.MioType1554 var5 = var1;
      if (var5.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof CloseScreenS2CPacket var2) {
         this.m$$47aCwVYWtJlPaSJLQOs3vo5RlcrQLCAne0LYmj06Lr95dfcVV5KKq4V0zVcllE5jxfgKyTs24B3HD8AbF1pM7K5p5Nw41C2sI = false;
      }

      MioType1552.MioType1554 var6 = var1;
      if (var6.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof InventoryS2CPacket) {
         Map var7 = this.m$$buVQMz50rsRPAeB2GcOPPakq1O5U9ai45kJVmzMMgn7LQPn1UYjsAPsEELn929WJDfBTEcQQCa8ChMJCGSWU0REbHbXs8DVJ1;
         var7.clear();
      }

      MioType1552.MioType1554 var8 = var1;
      if (var8.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof ScreenHandlerSlotUpdateS2CPacket var34
         )
       {
         int var9 = -1555323580;
         if (MioType0626.m$$RN5ZXlxS4VnXkZ8r9mXb4UaZenDRRxerDnJRMwfs7eeNqflY7pnS6XiVRrg4WwZFfhD5P5d6Cj5VXBpghCNepGrLSoJFa8bXh(var9)) {
            ScreenHandlerSlotUpdateS2CPacket var10 = var34;
            int var10000 = var10.getSlot();
            ClientPlayerEntity var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            PlayerInventory var12 = ((PlayerEntity)var11).getInventory();
            if (var10000 == 36 + var12.getSelectedSlot()) {
               return;
            }

            ScreenHandlerSlotUpdateS2CPacket var13 = var34;
            if (var13.getSlot() < 36) {
               return;
            }

            ScreenHandlerSlotUpdateS2CPacket var14 = var34;
            if (var14.getSlot() > 44) {
               return;
            }

            ScreenHandlerSlotUpdateS2CPacket var15 = var34;
            ItemStack var10001 = var15.getStack();
            ScreenHandlerSlotUpdateS2CPacket var16 = var34;
            int var19 = var16.getSlot();
            ItemStack var18 = var10001;
            MioType0948 var17 = this;
            if (!var17.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var18, var19)) {
               Map var39 = this.m$$buVQMz50rsRPAeB2GcOPPakq1O5U9ai45kJVmzMMgn7LQPn1UYjsAPsEELn929WJDfBTEcQQCa8ChMJCGSWU0REbHbXs8DVJ1;
               ScreenHandlerSlotUpdateS2CPacket var20 = var34;
               int var21 = var20.getSlot();
               Integer var23 = var21;
               Map var22 = var39;
               var22.remove(var23);
               return;
            }

            Map var38 = this.m$$buVQMz50rsRPAeB2GcOPPakq1O5U9ai45kJVmzMMgn7LQPn1UYjsAPsEELn929WJDfBTEcQQCa8ChMJCGSWU0REbHbXs8DVJ1;
            ScreenHandlerSlotUpdateS2CPacket var24 = var34;
            int var25 = var24.getSlot();
            Integer var40 = var25;
            MioType0948.MioType0949 var28 = new MioType0948.MioType0949(var34, System.currentTimeMillis() + 500L);
            Integer var27 = var40;
            Map var26 = var38;
            var26.put(var27, var28);
            MioType1552.MioType1554 var29 = var1;
            var29.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
         }
      }

      MioType1552.MioType1554 var30 = var1;
      if (var30.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof EntityStatusS2CPacket var35) {
         EntityStatusS2CPacket var31 = var35;
         if (var31.getStatus() == 35) {
            ClientWorld var33 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            EntityStatusS2CPacket var32 = var35;
            if (var32.getEntity((World)var33) == m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player) {
               this.m$$aVRmDq93WGMN3Lx1E7E859tJpRzJCuCBThgNMKhsXaxiq2IKJvQB73K7IVdACPozxGPq82a9YF1G5lL8z5Zufpt7jFWVfn2oP = true;
            }
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1552.MioType1553 var1) {
      MioType1552.MioType1553 var2 = var1;
      if (var2.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof ClickSlotC2SPacket
         && (
            !this.m$$KlIX0WaQKSVYGr3Z5kncbxXkKRO4bLhTw3yPOoQdbB3eT82I5BAivcOOqxhBDMwTML3H9XL7fqLzCKuoULTeWzSidlMR6wzEd
               || !this.m$$FnHG9p80pZTwwyCNdI153nVhLdQK25wAgTGrgbJkyQodVUkFRResIYSJMN9k8aP8IT9Pq24D5fV4nMYWzOgtqXw0RMg4iJoRx
         )) {
         MioType0280 var10000 = m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
         MioType1025 var4 = new MioType1025(MioEnum0880.Post);
         MioType0280 var3 = var10000;
         var3.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var4);
         this.m$$FnHG9p80pZTwwyCNdI153nVhLdQK25wAgTGrgbJkyQodVUkFRResIYSJMN9k8aP8IT9Pq24D5fV4nMYWzOgtqXw0RMg4iJoRx = true;
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1590.MioType1591 var1) {
      MioType1590.MioType1591 var3 = var1;
      this.m$$gqfbK6v7wIOaswTz0dBcFG1iglEchXFt34MCxiJppEvQ7EinoXoOddGsf1NJdJ4edRvMNR2EBEUnDrlCfZH8Zauy4mk4hQR0g = var3.m$$Byx5Q0Ct4YKZeMRSfCzKV8UnmKqhVGQ01fNR9bAUCvIyS3rCHIxBRZileyK356SsaKRdNpuKacKZ61Gg64wLpobx1pMDx6Tjb();
      ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      PlayerInventory var5 = ((PlayerEntity)var4).getInventory();
      int var2 = var5.getSelectedSlot();
      MinecraftClient var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
      if (!var6.isInSingleplayer()) {
         MioType0042 var7 = ((AntiCheatModule)NativeBridge.module(AntiCheatModule.class)).m$$19JlwPpFe0yh7HLqaYecJz9uxpc2k2PsEP3zG97vrkcgZGOw3qd8sHh0DI8yxsC5PKmL15Z0wsvGvuvJ8FUcHzauoH69HIS9U;
         Boolean var8 = (Boolean)var7.getValue();
         if (var8) {
            MioType1590.MioType1591 var9 = var1;
            int var10001 = var9.m$$Byx5Q0Ct4YKZeMRSfCzKV8UnmKqhVGQ01fNR9bAUCvIyS3rCHIxBRZileyK356SsaKRdNpuKacKZ61Gg64wLpobx1pMDx6Tjb();
            int var12 = -739443681;
            int var11 = var10001;
            MioType0948 var10 = this;
            var10.m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(var11, var12);
            if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.age < 5) {
               return;
            }

            MioType1590.MioType1591 var13 = var1;
            var13.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
            int var14 = -1555323580;
            if (MioType0626.m$$RN5ZXlxS4VnXkZ8r9mXb4UaZenDRRxerDnJRMwfs7eeNqflY7pnS6XiVRrg4WwZFfhD5P5d6Cj5VXBpghCNepGrLSoJFa8bXh(var14)) {
               MioType0530 var10000 = MioClient.m$$wm2KtjPcY83WPUGuNUoJYQOpnn23PyHIASZXgc5ly5wGDki9NPoAVmXAra91PqfoIujYV9bQrWCNslHVZEnDgpfllCY9lKdCq;
               Runnable var21 = () -> {
                  int var3x = 37736196;
                  boolean var2x = true;
                  int var1x = var2;
                  MioType1000.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var1x, var2x, var3x);
                  ClientPlayerEntity var4x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  if (var4x.isUsingItem()) {
                     ClientPlayerEntity var6x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     ClientPlayerInteractionManager var5x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager;
                     var5x.stopUsingItem((PlayerEntity)var6x);
                  }
               };
               byte var17 = 0;
               Runnable var16 = var21;
               MioType0530 var15 = var10000;
               var15.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var16, var17);
            } else {
               int var20 = 37736196;
               boolean var19 = true;
               int var18 = var2;
               MioType1000.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var18, var19, var20);
            }

            return;
         }
      }
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = -100)
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0550 var1) {
      MioType0550 var2 = var1;
      if (!var2.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
         MinecraftClient var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
         Runnable var4 = () -> {
            Queue var10000x = this.m$$Cp29kuaqx8sg6eTj8oNiJxVSFOSbFE3lOpmmVx3i9LItjPfSL9EVbiKHGgAhLeBrNhbyiEK30UAEGBuErfn43F8UoxKPfusCj;
            long var1x = System.currentTimeMillis();
            Long var4x = var1x;
            Queue var3x = var10000x;
            var3x.add(var4x);
         };
         MinecraftClient var3 = var10000;
         ((ThreadExecutor)var3).execute(var4);
         this.m$$47aCwVYWtJlPaSJLQOs3vo5RlcrQLCAne0LYmj06Lr95dfcVV5KKq4V0zVcllE5jxfgKyTs24B3HD8AbF1pM7K5p5Nw41C2sI = true;
         int var6 = -1036018400;
         MioType0557 var5 = this.m$$jfjtNNg8WIifYXu77msYZznuWEjONItamYIwIfTnqjCC9qBF9HIHa79BbceoNHPMQI3VZ6KvaA431zrvqlNiY5jr2OvstfFPL;
         var5.reset(var6);
         if (!this.m$$KlIX0WaQKSVYGr3Z5kncbxXkKRO4bLhTw3yPOoQdbB3eT82I5BAivcOOqxhBDMwTML3H9XL7fqLzCKuoULTeWzSidlMR6wzEd
            || !this.m$$FnHG9p80pZTwwyCNdI153nVhLdQK25wAgTGrgbJkyQodVUkFRResIYSJMN9k8aP8IT9Pq24D5fV4nMYWzOgtqXw0RMg4iJoRx) {
            MioType0280 var9 = m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
            MioType1025 var8 = new MioType1025(MioEnum0880.Pre);
            MioType0280 var7 = var9;
            var7.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var8);
         }
      }
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = -100)
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0550.MioType0553 var1) {
      if (!this.m$$KlIX0WaQKSVYGr3Z5kncbxXkKRO4bLhTw3yPOoQdbB3eT82I5BAivcOOqxhBDMwTML3H9XL7fqLzCKuoULTeWzSidlMR6wzEd
         || !this.m$$FnHG9p80pZTwwyCNdI153nVhLdQK25wAgTGrgbJkyQodVUkFRResIYSJMN9k8aP8IT9Pq24D5fV4nMYWzOgtqXw0RMg4iJoRx) {
         MioType0280 var10000 = m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
         MioType1025 var3 = new MioType1025(MioEnum0880.Post);
         MioType0280 var2 = var10000;
         var2.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var3);
         this.m$$FnHG9p80pZTwwyCNdI153nVhLdQK25wAgTGrgbJkyQodVUkFRResIYSJMN9k8aP8IT9Pq24D5fV4nMYWzOgtqXw0RMg4iJoRx = true;
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0469 var1) {
      ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (!var2.isSneaking()) {
         MioType0469 var3 = var1;
         BlockHitResult var4 = var3.m$$0IWdHM3rl1ZRrz4Sluc6xh8tG1zAMoz2WWE2350AvnwIh9pclpOl3Y0A2Gqdh8Sh942BI8fG7Bs6Sr73pAOE6An7yB7L5eNpF();
         BlockPos var10000 = var4.getBlockPos();
         int var6 = 1526234814;
         BlockPos var5 = var10000;
         if (MioType1312.m$$qiVrG1ODQa89y9Ve7q8zfW5AzB43decCD9lWi7Gj1RRzbNHIiwZXTdlhk61o7B2aYPIi7MkA7LDFVY7WW76bAnzjuQlrMZUad(var5, var6) == Blocks.ENDER_CHEST
            )
          {
            int var8 = -1036018400;
            MioType0557 var7 = this.m$$BFMaSuUavJBIyMGiKmJSLrQJr4X2yauzEdkJL4e3andvaKEttAnwnGRgr6rqO9RdeH1zkRqoMIA4ZOtwtD3mGUq5yaRHM4dB9;
            var7.reset(var8);
         }
      }
   }

   private boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(ItemStack var1, int var2) {
      ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ItemStack var10000 = ((LivingEntity)var4).getOffHandStack();
      ItemStack var6 = var1;
      ItemStack var5 = var10000;
      if (ItemStack.areEqual(var5, var6)) {
         return true;
      }

      for (int var3 = 0; var3 < 9; var3++) {
         if (var2 - 36 != var3) {
            ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            PlayerInventory var12 = ((PlayerEntity)var7).getInventory();
            int var9 = var3;
            PlayerInventory var8 = var12;
            var10000 = var8.getStack(var9);
            ItemStack var11 = var1;
            ItemStack var10 = var10000;
            if (ItemStack.areEqual(var10, var11)) {
               return true;
            }
         }
      }

      return false;
   }

   public boolean m$$bON0XDtk15F4B5ml43KbzCpsBiNjywNfqzBff280YgNXcz9Mc7LrRBxhLyh3aASjRaD4RH1ebqLqEW2rizssOOUp2OC6gS6Hk(int var1) {
      int var4 = ((647971313 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (647971313 - (protectionSeed ^ var1) ^ var1 + 31) << 19) ^ 339746681;
      byte var3 = 0;
      MioType0948 var2 = this;
      return var2.m$$uDOZLWXwsG672kb7sUIk4Qh2qzHAQ6bhBkwirUIafQWRSWp3OLkAQlI9JYEcOgKWPhGOLx7hVcTAtdF9X2ZQqvKCbcF9u5ZYV(var3, var4);
   }

   public boolean m$$uDOZLWXwsG672kb7sUIk4Qh2qzHAQ6bhBkwirUIafQWRSWp3OLkAQlI9JYEcOgKWPhGOLx7hVcTAtdF9X2ZQqvKCbcF9u5ZYV(int var1, int var2) {
      AntiCheatModule var10000 = (AntiCheatModule)NativeBridge.module(AntiCheatModule.class);
      int var4 = (
            (((829595631 ^ protectionSeed + var2) >>> 7 | (829595631 ^ protectionSeed + var2) << 25) ^ var2) >>> 3
               | (((829595631 ^ protectionSeed + var2) >>> 7 | (829595631 ^ protectionSeed + var2) << 25) ^ var2) << 29
         )
         ^ protectionSeed;
      AntiCheatModule var3 = var10000;
      if (var3.m$$ChrnjTEzNG9415EldTBjV1bblLHCb8rl3cr1B0xvFhThigK4iGQmHK8Tf7eQRZDifRrJtNEyyW3j8TSOiiuHiXTq7OGEPndVD(var4)) {
         Queue var5 = this.m$$Cp29kuaqx8sg6eTj8oNiJxVSFOSbFE3lOpmmVx3i9LItjPfSL9EVbiKHGgAhLeBrNhbyiEK30UAEGBuErfn43F8UoxKPfusCj;
         if (var5.size() + var1
            >= ((867610935 - (((protectionSeed ^ var2) & 0xFF) << 2) ^ var2) - (((protectionSeed ^ var2) & 0xFF) << 1) ^ protectionSeed)
               - ((protectionSeed ^ var2) & 0xFF)) {
            return true;
         }
      }

      return false;
   }

   public void close(int var1) {
      CloseHandledScreenC2SPacket var2 = new CloseHandledScreenC2SPacket(
         m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.currentScreenHandler.syncId
      );
      MioType1000.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((Packet)var2);
      this.m$$47aCwVYWtJlPaSJLQOs3vo5RlcrQLCAne0LYmj06Lr95dfcVV5KKq4V0zVcllE5jxfgKyTs24B3HD8AbF1pM7K5p5Nw41C2sI = false;
   }

   private void m$$Cf2ptpjarn5HJwiBfkqLxmjIH8MsWWR6HVLNPlm9MCOfrBHrNM9cudrYyELnTiuOrGaN5wmENCsO5xT5aPnEzZm5dHHVYWSck(int var1) {
      if (!(m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen instanceof HandledScreen)) {
         int var2 = ((60628498 + var1 >>> 15 | 60628498 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
         if (MioType0626.m$$RN5ZXlxS4VnXkZ8r9mXb4UaZenDRRxerDnJRMwfs7eeNqflY7pnS6XiVRrg4WwZFfhD5P5d6Cj5VXBpghCNepGrLSoJFa8bXh(var2)) {
            XCarryModule var3 = (XCarryModule)NativeBridge.module(XCarryModule.class);
            if (!var3.isToggled()
               && !this.m$$KlIX0WaQKSVYGr3Z5kncbxXkKRO4bLhTw3yPOoQdbB3eT82I5BAivcOOqxhBDMwTML3H9XL7fqLzCKuoULTeWzSidlMR6wzEd
               && this.m$$FnHG9p80pZTwwyCNdI153nVhLdQK25wAgTGrgbJkyQodVUkFRResIYSJMN9k8aP8IT9Pq24D5fV4nMYWzOgtqXw0RMg4iJoRx) {
               int var5 = -1182624274 - (-339746665 | var1) ^ var1 >>> 1;
               MioType0948 var4 = this;
               var4.close(var5);
               return;
            }
         }
      }
   }

   private void m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(int var1, int var2) {
      int var3 = 1081718814;
      int var10000 = (Integer.reverseBytes(var3) ^ var2 - 37) + 43 << 16;
      int var4 = 1081718814;
      int var5 = (var10000 | (Integer.reverseBytes(var4) ^ var2 - 37) + 43 >>> 16) ^ 339746705;
      int var6 = Integer.reverse(var5) - 37;
      if (MioType0626.m$$RN5ZXlxS4VnXkZ8r9mXb4UaZenDRRxerDnJRMwfs7eeNqflY7pnS6XiVRrg4WwZFfhD5P5d6Cj5VXBpghCNepGrLSoJFa8bXh(var6)
         && this.m$$GKGjiaJZdnW4IDcq25AFJQ4WnZCicv1FSLrgR8vJW81OgXaZUjkUHFn2w3vIERn9oYUMblSAY4UMLzqwCG6TN5NGPcT0avjGQ) {
         var10000 = (var1 + 1) % ((1199431370 + (~var2 & protectionSeed) ^ var2 >>> 3) - 1358986656);
         int var9 = (-868115799 ^ var2 >>> 4) - -1358986660 ^ protectionSeed & var2;
         boolean var8 = true;
         int var7 = var10000;
         MioType1000.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var7, var8, var9);
         int var12 = (-1916792838 ^ protectionSeed & var2) - (protectionSeed ^ var2) ^ (protectionSeed | var2);
         boolean var11 = true;
         int var10 = var1;
         MioType1000.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var10, var11, var12);
         this.m$$GKGjiaJZdnW4IDcq25AFJQ4WnZCicv1FSLrgR8vJW81OgXaZUjkUHFn2w3vIERn9oYUMblSAY4UMLzqwCG6TN5NGPcT0avjGQ = true;
      }
   }

   public void m$$7aIsGLf2r8oVJUszDmNNSdqG6Xqgw3Bs0EjSzzCeLdGyj4hHdpfe6F5zoPNPgVgnSdNtUuIe0eGnEF6ToijgKIVFpWXHkQEtI(boolean var1, int var2) {
      if (this.m$$KlIX0WaQKSVYGr3Z5kncbxXkKRO4bLhTw3yPOoQdbB3eT82I5BAivcOOqxhBDMwTML3H9XL7fqLzCKuoULTeWzSidlMR6wzEd != var1) {
         this.m$$KlIX0WaQKSVYGr3Z5kncbxXkKRO4bLhTw3yPOoQdbB3eT82I5BAivcOOqxhBDMwTML3H9XL7fqLzCKuoULTeWzSidlMR6wzEd = var1;
         int var4 = (1061476239 + (~var2 & protectionSeed) ^ var2 >>> 3) - 1358986656;
         MioType0948 var3 = this;
         var3.m$$Cf2ptpjarn5HJwiBfkqLxmjIH8MsWWR6HVLNPlm9MCOfrBHrNM9cudrYyELnTiuOrGaN5wmENCsO5xT5aPnEzZm5dHHVYWSck(var4);
         this.m$$FnHG9p80pZTwwyCNdI153nVhLdQK25wAgTGrgbJkyQodVUkFRResIYSJMN9k8aP8IT9Pq24D5fV4nMYWzOgtqXw0RMg4iJoRx = false;
      }
   }

   public boolean m$$4pMtyZNlpyVjZ5UD0eEOEWI46rB1UfLPj4nUaEn3fUmmcFh7TKgVgZB8Eq1SPfYDsCuNJtlJUHdlnZsUdo1SrbaGqyqxBh3R8(int var1) {
      return this.m$$aVRmDq93WGMN3Lx1E7E859tJpRzJCuCBThgNMKhsXaxiq2IKJvQB73K7IVdACPozxGPq82a9YF1G5lL8z5Zufpt7jFWVfn2oP;
   }

   public int m$$f8sp5sDJNu83wQxN3P8YeWNIoamCtCfRda3iwQYZObjbxj4RulBKhcXmZfGAt3w0XZ7MdUqHyuwMKRo83dIkms9AwqDxGDkvU(int var1) {
      return this.m$$gqfbK6v7wIOaswTz0dBcFG1iglEchXFt34MCxiJppEvQ7EinoXoOddGsf1NJdJ4edRvMNR2EBEUnDrlCfZH8Zauy4mk4hQR0g;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         -1760677029347114130L,
         -2543097145690630650L,
         6210940819760301026L,
         7281160628340410869L,
         -1765177596400900614L,
         -9175207079730327322L,
         -2220386716907231533L,
         9024641706121139339L,
         -1022552706667981434L,
         -6898598519310719188L,
         2035326190670447725L,
         -4297229545859402049L,
         4118683855561487544L,
         3543632771928582255L,
         -5762926232748815529L,
         1591455496662619363L,
         -445369013061004118L,
         -6657644203256537881L,
         -1043969619696448289L,
         2986447000264948985L,
         -5153980170052628125L,
         -4288732068548565011L,
         -6925102909415265480L,
         -8295899879674199179L,
         7610298656090839556L,
         4829392961278693889L,
         -3652252462042180100L,
         -2024783698326007360L,
         638827494371883206L,
         -7538212144261143350L,
         -6319756331256382852L,
         -6235555225150797819L,
         -5597317550639012948L,
         -8218510842225574809L,
         683419872884030139L,
         -6857125971670374788L,
         3153018022381229191L,
         7916066586776564889L,
         -698327259046473606L,
         -1385307745347784804L,
         -7645381182070564466L,
         1582479237883892776L,
         1638326667286576277L,
         -1915602701778590202L,
         -4645023135281149194L,
         7794866541879192256L,
         3677006773809457L,
         1723308554258133495L,
         -6025167356888035868L,
         -625869906860310556L,
         6146622917651303996L,
         -1466427527050848459L,
         2420454880039603902L,
         5694789037334298871L,
         7166325711223534389L,
         -8410463754464362079L,
         7892870234665281491L,
         -6857532221752221356L,
         2414419672349058946L,
         6676310884247988779L,
         6425838001743011417L,
         1250627218338399417L,
         8010104015393943981L,
         507419513552385172L,
         -6251594461682281685L,
         4267553067729996602L,
         4381582455322599546L,
         -3204670757604807398L,
         7052321407282347610L,
         -4513530454560409305L,
         -890723624576699305L,
         -2256557219553025427L,
         -7518677888543079138L,
         617539297130641703L,
         -1292286415569349833L,
         1942282671615476864L,
         9219570299007580779L,
         4122775744698527287L,
         -250656980632715634L,
         -3482871278873356705L,
         -1918980328202635530L,
         -2603092309311516126L,
         -2001768414786328375L,
         4230113492581313108L,
         8784908327948817716L,
         -2096534245041853789L,
         -8199185904774549161L,
         8832358113012342773L,
         899220705165451701L,
         8174238357420279249L,
         -841064601538013342L
      };
      c = var0;
      Integer[] var1 = new Integer[91];
      d = var1;
      long[] var2 = new long[]{
         2469724016359041889L,
         2907320404427607849L,
         3540003973135515040L,
         1792253917670071465L,
         4443296286962644513L,
         8352987480876997724L,
         2540954075907618117L,
         1949774464281517109L,
         5809009592596276533L,
         3358372484604618629L,
         7745338100227711294L
      };
      e = var2;
      Long[] var3 = new Long[11];
      f = var3;
      Object[] var4 = new Object[]{
         "sL,ev-}Ekmq60D&,X\u0004WeEo&+DDO]v\nJYS>.,[\u001eo8j\u0005q`dPK4sN78G8PNsr//DKmn-:&]clv\u0007yae|Wuw\u0010c;\\.F\u0010Q^Eu+\u0010iYt%FLW}WsfD2\u007fZqvyjQ}",
         "{?+\u0011Rl{?<M^cat<S^vf\u0005l\u0006\t0",
         "bC\u000f\u0019Y#bC\u0018EU,x\b\u0018[U9\u007fyL\u0003\u0002",
         boolean.class,
         "4t(M2l:}oE5ww|\"\u0004\u0011[\u0014VTd\u000fN8Xbwot/Esz\u0001pm@cwcR\rvLW\u0010v;aq\u0011\u0003u:bqyi@1#@f-B?iAa(e\u0018f0\u0016\u0019A\u0000XrRh;-[_I:J\u0012DSd\u0019L\u001dHGN\u000ei\u0013uqum@\u001d#4P\u0015",
         int.class,
         void.class,
         " ozA\u0012P om\u001d\u001e_:$m\u0003\u001eJ=U<\\L\u0001",
         "]j/;\u0013]Sch3\u0014F\u001eb%r\u0011Yw<0#0]\u0002`3%3^TFo:\u0014T}`L\u00032f\bcJ\u001eBtGnP\u001d\u0016q\b\u007fI`1^JFK\u00158Y}Iro.CE|O0<[V9h<-h\u0006yl \r\\Hf@;\u000b\\j~o\u001e)|R;p/\tebg`\u0005=",
         "Kg\t:\u000fbKg\u001ef\u0003mQ,\u001ex\u0003xV]O&V3",
         "22\u001ew5-<;Y\u007f26q:\u0014>\u0006\u001a\u0017\u0004ei.w\u0013\u001bB,\u0006.\u000e\u0005^-\t\u0006\u0005\u0016F)**\u0005.qil\u0005\u0015ctc\u001b!9 wc8\u0012*\u001b\b@\r\u0018\u0005\u0019\b\\o\u0014g\u001e`)o\u0000%!\tq\u001f\u001a\u0018\u0003ayn\u0018-\u0019hs?2&\rw~85\u0012'Qk62\u0011\u0011\\w\u0005",
         "\u0019b%$''\u0017kb, <Zj/m\u0003}\u000eAC\u001e~\u001a#H|/\n\u0004\u001a22 \u0001\u000f;3I\u00106\u001d70e-\u0001{\f2{.*/MjO\u0001\u0003\f\u001cdI8\u001ez<ix84.\u0011R?!y\u00026p\\/&\u0012GfD{\u001a\u000bAdj\n\u000b%9rO\n\u0000q\u001eiC%8\u0001%O]\"\u000b",
         "\\\u0007\u001f@\u001f&W\b\u000e\u000fx$B\u0003\u000eDC",
         "'wDc\u0017p)~\u0003k\u0010kd\u007fN*&\\']!W.Z!V\u001e\\NT=&\\K\u000en#k'>.)$@\rF3[~g\u00077Fe%P2{\u0019^\bj#?Lr\u0013D8f/j\u007ft\u0002D=^+X\u000781.=\\\t?\u000e[\u0006A\u00049J+x*YI\u001f'\u001aD^I\u0006J\bT\u0001G0",
         "WVJ}K<Y_\ruL'\u0014^@4c\u0003\t\u0002&VJ1h\u000b*U\u00120Td\u001dxL`O\n\u0010\\u0v_\u0006BF?\u000f[/&X\u001dT_\u0000h\u0016\u0007y\\\u0006b\u0017eq\\\u001ctL8r~*BL&\u0002\u0006\u0015whfYxS@\u0017cK`SZa#\u0002r\u000bQp bG\tSGg\r_\\Fz",
         "%C\u0013wM\u007f%C\u0004+Ap?\b\u00045Ae8yUl\u0019 ",
         "z\u0017(\u0012_\nt\u001eo\u001aX\u00119\u001f\"[s&`7c\u0013}SX\u001fCLZ\"x\u0016W\u0019x]!5b\u0014O4eEq\u000b\u0003\u000bu\u0001n)\u007f Y\u0014`8t*UEs\u0015t*O6a\u0015W6d\u0013R8w2R\u0005oG{,F\u0010m>|R%\u0015n)\u0000<c\"L\u0013Q\u0003#'12z\u0000CKC2w",
         long.class,
         "\u007fxe\u001ed9qq\"\u0016c\"<poW4,\\(}#E'Yo:\u0018EepMz>U#S|\u000568\u001ddg\u0003\u0007L1 M\u001c\u000b;n'g\t\u0000O!V~\u0011\tB\u0018|j\u0011&Y=`V*Dn\u0006gi,<B%sU\u0001Jh\u0002 U\u0001\u0016\\\fA/9\u0006:`[Y\u007f*N\u000fAJ\u0012\u0002J",
         "pM/\u0012t\u001d{B>]\u0015\u0013pI:\u0007",
         "lW\u000eV\u0019\u0003gX\u001f\u0019d\u0016uB\u001dZ",
         "\n3)ApX\u0014;3\u000e\u000fX\u0005':",
         "p1s#{h{>bl\u0019kt7",
         "sjm\u001f0G}c*\u00177\\0bgVheH}p\u0017\u0013ryW7?\u000fB\u007f7\u00170\t\u001e}g\u0001++P]8\u0002K\u001cR[k\u0015\u00014DkZ\u00167?N,;\u0006B7Yr> \u00015\u001fo;\u0017>ljlBt\u001a+\u007fW>'\u000b\u001e\\RJ\u0013\u0000 oIC1 4L(k.76@Z7;E0",
         "Q!7YM\r_(pQJ\u0016\u0012)=\u0010j\u000eH\r \\\\\u001b\n\u0017ip\u0013,\u007f<P~p!eqmuH1}\u0016~^u8q\u0013meM7O\ntn}Vp\u0011Xq\u0012\u001aR(*_E\u0004s\u0005ne\\:R\"M^MPP0MLgPI|L\fePh6.~\u0014:Y\u0010hP\u001c\u0006JsJw~",
         "f52]E\u0006f5%\u0001I\t|~%\u001fI\u001c{\u000fuB\u0018",
         ":\tyf\u0018c1\u0006h)dz>\u0006neZj",
         "\\]\u000ebxiRTIj\u007fr\u001fU\u0004+bifYWjr>\u0000PVXG1_ht{dGs\bDvfJ\tJSy}cXp\u0011\u007fx5}zwmXh\u0000\u0001F< LXKpNFjbAz|aT_Zmh|gh\t\u00137I1\u0007vf>I7hIuCktYuU{dR\u0005Z\u0012i)",
         "\u001f\\ 9>/\u001f\\7e2 \u0005\u00177{25\u0002ff/e~",
         "0K#\u001c\u0019I>Bd\u0014\u001eRsC)U$\u001e)i\\>\u001cHlg?\u0012*T\noz\u0017\nA/E5\u0018?mky4\u00058r\u0004_D\u0004#i*iC\"*t6o4;(J\u001aTA%#DdYbC\u0014_%|n\bCP\u000eoe\u00025\u001e3Hu75W?E[\u0013\u001c\u0016\u000eb>\u0017 H\f_f($",
         "\u007f\f\u0016fw\u0007\u007f\f\u0001:{\beG\u0001${\u001db6S~,_",
         "k\u007f=\r\u0012,k\u007f*Q\u001e#q4*O\u001e6vEx\u0014F|",
         "?:\b(G|!2\u0012g\u000f|;8\n \u0006g{\u000b\f,\r`6:\n,",
         "cS\u001eeTKcS\t9XDy\u0018\t'XQ~i\\x\u000f",
         "$\u0017>X\u0012e$\u0017)\u0004\u001ej>\\)\u001a\u001e\u007f9-{@J;",
         "\u0000\u001d{g:[\u000b\u0012j(VX\u0005\u0010hgz",
         "\u00182\u0011e\b\u0013\u0016;Vm\u000f\b[:\u001b,\u0014H\u0006`WJ\u0013\u000b;\u001fO9\t*<\u0018mF9\u0012 \u0012i<\u0003I&'nz\u000e1&?lL-\u000e\u001d9GP%\u001b,`\\E6(E \\CR)9\u0007~g\u00112\u0000 K{\n,$\u0012}_1\u001f1.\u000ey/\u0016\u0011>Fc\u0018\u0010\u0003-xJ\r6L=eZSX\u0018s\u001b\\)%\u0016\r\nf5\u0012\u001c?Ti\t\u0015\u0000\u0011fY\f8\u0007\u0003Y<\u0004\tG\u0013|Y\u00158\u001b'^x\u0016=60ryR\u0015\u0001\"e8\u0014M\u00024e16\u00118\u0014fBQ/\u0001`Ja6\u001e\u0010\u0018lq0$$\u0005RF\u0002\u0017/$rg0\b&1I{VK;\u0015VE",
         "lavco`bh1kh{/i|*OyCc`D~HtH\u0016B1_Mk\fAiM`v3Dp8cL`OIJyM\bhQB9KnhA7Vu\u0000D6\u007fGP\rtoU6o:{S=lF,BS@r43zAVL63EanXi5ZW\\nHaCd{o2:6K",
         "\u001c\u0002X\u001e]I\u0012\u000b\u001f\u0016ZR_\nRW\u0004q?=\u0002)\u0007G4\rO\u0004\u0007\u001fCU\u001e\u0018x\\\u001b\u0017\"=bIB\">4|V\u0003\u0000\u0005=GO\b*:\u0010]k+\u0017\u001d\u0006nHI\u000fF\u0000\u0000N5\u000bD\"Us\u000530GuM>\u0004\u0012\u0003r\u0014+4.6lv8?O5}m>_@\u0014E^\u001c\b\u0011:P",
         "QQ2yP[OY(62GHD",
         "@\u0006?\\rxN\u000fxTuc\u0003\u000e5\u0015CT@,ZhKRF'ec+\\ZW'tkfD\u001a\\\u0001K!C1vyVS\u0019\u0016|\b#mB!ID|Vo\u001bX\u0000)zt5CYJb\u0018\u0005y{XVL)|\u0007T&Z-r\u0000kSa0\u007f\u0006/#\u001f[\"vz/}5%vcBo%zxU3@G5eSNN9$_OyD\u000bzPs~X%H`vS_7w\u0005~b\u001f'R`oSC\u0013pAlVn\u0004\\@(~Y\u0016K\u0001n&Z\u0000K\bLz` H{+DYTdXLuH,BHJO|1|\u007fx|w\u0010\\^Jc~\u0005gB, c!x|",
         "jO_\u0003R2jOH_^=p\u0004HA^(wu\u0019\u001b\th",
         byte.class,
         "/\u0005\u0011@c\r/\u0005\u0006\u001co\u00025N\u0006\u0002o\u00172?WX;W",
         "'\u0018\\%\u000f\f9\u0010Fjl\u0018=",
         "9\u000fGx\u001799\u000fP$\u001b6#DP:\u001b#$5\u0002oIg",
         "pui\u0019g\u0012pu~Ek\u001dj>~[k\bmO,\u00053L",
         "1J\u0013\f@\u0004/B\tC-\u001e7G\u0000\u000e\u001a\u00184E\u0016",
         "ZWH9\u001f5D_Rvx4UD_,^2",
         "C\u0007,MSjM\u000ekETq\u0000\u000f&\u0004r\u007f~*kTND_\tEhCmy\tjHVi\u001d\u00041cx1|2J\u0010~L\u001c\u000ekIRMi0CH\u0003bES6MoaF\u0012cF\u000fPT83fJrC%nn|5V\f`iplX,O\u0016_uIUzrKW\\\u000bh\u0018iOy'cYh",
         "\u0012JH!bA\u001cC\u000f)eZQBBh^I\u0016\u001d6\u001alx(J+{B\u0016:\u001a\u001e=ZGK\u0018\u000e9~Z\u0007\u001b)\u001aAl\bWU?Ie\u0019A/\u000bX|\u0016_%~Nk\u0016{>\"[o\u0005|\u0010$R]Nw\u001e:zDLX>\u000e~T:yU-h\u001f\u0005d\u0010:BW\t[Q\u00058M6~3'>",
         "\u0002F5\u0012(t\fOr\u001a/oAN?[\u0007s*TW\u0019\bV\u0002@~M,.\u0007\u0015I\u000f\u0017T\u0019\u001b*6 W\u0007hy\u0015\u0005T\u000eZ)OxY\n\u0014J=\u0016X\u0000\u0011oG\u0017o\u0001px)\fp\u001apQ22C\u0001up\u000b1U>MC29c_fI\u000erYWYp9\u0014**t/\u0007\u000b+\\Zl\b6",
         "f;\u0005'\u0015xx3\u001fh]xb9\u0007/Tc\"\u0018\u001a\u0005Tc\u007f/\u001e#I",
         ">jx\u0017\u0014\u0018>joK\u0018\u0017$!oU\u0018\u0002#P:\nM",
         "|\"TVJ,(rVUq})yJQq*u$X\u0001Mu3{[<Mmw{UP\u0014*|q1",
         "5\tw\u00186D(\u001ds\u0007V]%\u0018s\u001b0J\u0004\u0003l\u001b\u0013W<\u0006h\rV]i\u00043\u001f:Q8[`v",
         "\u0019{19\u0002\u0011J>9G\b_\n|\u001e\u0018\u00013c\u007f%#T!|>-{6\u0017[/a7\rCZ\u000bf5$6A6e\u00182>\u001c\u007fb\u007f$\r@;\u001e'\\\u000bM '\u0000\tHw|\u0016}\"\nJ$o\u001c\rB\u001a~\u0015\u0006]\u001di{\u0015<S(\\{d?$4kz\u0016!R\u0002l{\u001bz\u00005^\n_~]\u0016\u001b\"3(\f\fXD",
         "Rx,j<nV?o<L7Ahdl\u0015\u0012Q\u0000/1*?\u001cum<\u0015=1>v\u000e\u000b#\u0001\u0006R\u00123\u0011&\u001cV\u0010#\u000f\u001ctL\u0010\n\u0012!<vh\u001d\u0016U\u001e+\b=\b\f8Y\u0003%h<=Q\n}\u00101\u007f$5t3\b8(/67W~X5\u000b815%7\u0005\u000e0}v*!n!\u000boQpjW-)m/,\b.\u0014k%#\u0002)q4.;\\D(iv;Pxw/)8mxok)6\u0001!(`#R",
         "\u0018\u000f\u000e\u000b9\u0001\u0011M\u0002KV\u0006\u0005\u0006Ow:\u001dU\u001bV\u0016,\u0018U\u00103",
         "T,*?djOz3m\u00000\u0000?\u0002,phu+\u0003!<\u0004oA%\u0018Z\u000eBX:\u001e^equ-\u001ey5r\\\u0011e9;jIy7I\bgm\t,[nVX\b\u001cp\u001fvA)9m$o(uc[.EP\u00121F-QP!6C\u0007\u0012*\u00072>iSW0:j%\u0015k\r\u0011pkpq\"]<m\u0016zuac+IyH",
         "%Z\u000b.\u001d\u0015:U\f+qB3Uez\f\u00162\\\u0004l\t\u001699_\u007f\u0000D2\\\u0000t\u0018\u001a_",
         "\n\u0001!1O(U\u001f6w\")H\\\u0012\u001cR\u001c=2i7m\u000e\u000e\fb7z!\u00071\u0005\nx)\u000f\u000ea\rg\u0015\r,9.e6Y=d\te\b*->6a\"\u0004Nd\u0011s\t\u000e\u0013f=\u001a.\u000795*\u001f\b.\t\u001f\tX'\u0014*1\nB>'Jg+R!\b\u001d8\u0005Fw\u0014M;#I'\rA!L\u0018%\u0015\u001f5)G.\rAX",
         "I\u000fM\tR\u001dC\u0007\u0006\u0006\"\u0015\n[%\u0003~\u0000I+L\u0015\u0018\r\u001d%4\u0003p>T\u000b&8P+}4\u0006\u0006f/g6/+\u0013AV.:\u001c\u00135J;\u00188EL{&7Y\u001d)Z.\u0014\\\\JzL\n\u0004o\u0019i\u0017\u001b\\iIt+\u0012 pN\\1\t ~)\u00183\u000e\u001c\u001a\u001em\u000b+YD+J\u0011\u001be\u001eH\u001c\u001eJYA\u000eC\u001dw_K\u0001I\u001a\u0012\u0000@\u0019\u0017w",
         "\u0002jD0D{\u0006#Je C,jp\u000bAz\u0007q\u001c\u0000\u001d(\u0016R~\u001e\u001fH1uE!E)URF(Q)1R\u001b:iJ\u0019Lqg_H!_H1]u*,Kfn|&un lk1}|\u0006xj7B\u0010\u0010dt(-C R\u007fTQF\u0007pW\u0006+p\u0001`z\"UQc`a\b^aZK \u000e(H6GqQ{!f\u0018+\u0001/\u001d9^t\u0002\u0012",
         "8$EY;\u0001 dT\u000bU\tfpO=2\u0001\u0003cS5\u0007\u001e\u0005\u0019\u00079\u001fS0bQ\u0018\u000e\u0002\u00050n*96v\u000e\u000bW\u0012&$\u0017W\u001c6\u0010tc\b[.\u0014s\u0002~\u000631\u0010;P\t\u00153.\"w\n3\n\u0005`\r\n\u001b]\u0001a|\u0019\u0005Vq8\bXhU$\u001al.8]\u0013\u001f\u000b[\u001c\u0001\u0013\u000efgiTp5\n[6\u0012/67\fd\np5[\u00005U#\\",
         "\bSVf4\u0010\u0000X[p\r\u0014\u0014OcZ0#h\u0007IG1/^3ZN=\u000b\t\u0006iv1,Q1TzA+b\u0013TfA\u0017z9|cc\n\u0007\u000eTZt\u001f\\2\u0006dk*\u00063XBW\u000bW_fc_?V\u0003u!ULT]r~0/h)Asm:~\u000eASw5c\u0004{RdAR3Y\u001c1I\u0002\n\u0004 n\u000f]\t9&d\u0000W\u000e\\yo\u0018\tc",
         "9\n\u000e!i@&G\u000e.\u0014Bw\u0019/;J\u001c2U\u000e~-\u001a4R\u0006![f!V#3FC\u0007w\u0000\u000fJD\u0003_\u0000\u001d%_)D\u0003\u0013N\u001ecK <$\u001d2q\b\u0001MLc\bX,Sc\u0002v\u000b\u0007h~2o(=%\u007f\u0010\r\u0003\u0004n`8V\u001e)rj\u0003_)yli)P8'u\u001e)d.C}JeO\u000e1j[bMb",
         "\nM=C)#\u0015_4\\Rz\u001aQlF>HN\u00140\u001dc\u001f\u0013Hl_>v\u001b\u00144\\R",
         "7\u001f>LFqe\u0018=\u0006/`a\n:K/&4K>\n\u0013yr\u0014=7\u0013a6\u00143[J&=\u001eW",
         "\u0000Yya\u0000E\u001fV~dl\u001a\u0006Wm0\u0010\u001c\u0000:g Q\u0007\u0015[nb]Gz",
         "q\u0017I\u0018&\b#\u0010JRO\u0006fUI#4X\u0017$A-\u0006\u0011\u0001\u0006]\u0001\u007f&+\u0006|35(5'\\\u0007+\u0004{4b:5&-G\u0011\\\u000e\u0006\u0017\u001eB$t8\u0012$]\u0007p2.\u0004@\u0011\u0000\u001bwIdY0*6\u0002Z#\u0004,v\"X\u001c\u0001\u001b$\u0013E\u0001\u0001!\u000e:l?--{\u0005xS,\u0011\u001b#\u0010c$R,CI\u000f(\u0003s\u0010 _wY#D\u001c\u00001\u0006 y\u001a\n>\f'\u001cE\u0001&RJ",
         "Y\u0005ZN\bz\u001e\u001c\u001fCr~M\u0018>X\u0016lMd\fLO|E\u0005\u001aIOw ",
         "?\u007f\u0010\u001bY/~}[H<:kq\u0000MP\b;2Y\u0017<eo|\u000fGY:ddQ*",
         "\u000e\u0003\f\u007f|+E\u0016Z\u007f\u00054\u0018\u0018\u000b~i\u0006L]W&=Q\t\u0004\f(`#EZ\u0004s\u0005",
         "\u001a\u001b\u000eS\tF\u0012\u0000\u0002\u0012s\u001f]G@J\"\u00107-@FB@*\tBD(A6'Ge2\u0015\u001cQ\u0007h0\u0003\u001e\u000bAY\u0003\n>\r`_\n4K\u0012\u0003f7(L\u0004or\n\u00177ZV_K':\u0017UcI\u0004\f\u0005F\u0012\u000f9\u0011\u0013@E(G1:Xx\u0014\u0007APCL\u0016C\u0014\u0011FF\u000e\"L\u000f}#\u001f\u0007L\u0006ZB\t\u0002L\r?O\u000eG\u001c\u000e^Y\u000bG\u0017k",
         "\u0018v\u0018r\u001e\u0000\u001c1[$nY\u000bfZ8\t@k\u0012e;,d]\u0017f\u0017T\u0001~\u0010_ 0M~&_\b1SM&|\u000b\u0010\u0000K\u0000A\u0000$l\\*\u001b\u0018\u0016WH\u0004O-\u0012Be*E0SFa6\u001dr\u0013\u0006[\u0012\u001a\u0016\u0016q_1\u001a\u0006*GM6E$\u0000vc#}s+m\u001auM2\u0003RV\u0007rI\u0007Q\u00190L;\u0010@\u001e2 u\u0015\u0006B.L,R\rHJ",
         "rKK\u000eIm%S\u001cD7+~Z\u001b?\u000bh%AK\u0003T.zBv",
         "}=:\f;\u0011*%mFEE|2\u0007Q8\u0011};fG=\u0011v^=T4C};b_,\u001d\u0010",
         "!\u0012v`r?\"\u0011*!\u001241\u0011 -n4A\u001dz.w;%\u0005:5,Y}\u0007q5v5$@z?\u0012",
         ":ic\r\u0013\u001a=?e\u0011u\u001a3xn\u0014\u0019(c85CuCf>gNI\u001c ads\u0011\u001a>zb\u001a\u0019Ffy\u000e",
         "zCcj\u0007\t%]t,j\b8\u001e_-V\u0017JNSNU?/ycy\u0012\u000bNi\"O5.J\u007f I-1Y\u000b@R\u000f\u0013yOVO\r'h`U~\u001a,D\b'GQ+^Yqy\u00001+nxYP7*K\\&,#NOfI07i\\VV\u0017Wr\u0002_g\u000bPjC^+\u001a3FL]\u0017V\u0016.W~{\u000fQ%]\u001a",
         "dT\u000b\u0018\bfr\u0014\u0002V5d~Q6\u0001^j\u0019\u0012C\n\tvtQ\u000b\u0002K2\u0019\u0017\u0000RPnuNGYZ\n",
         "\r.9_Jo\u0004l5\u001f%n\u0014,BNUr}mmRJc\u00182fJ\u0014\u000e",
         "m\u001fE]_\u0003jICA9\u0003d\u000eHDU17M\u0015\u0018\u0003f5J\u0012J\u0004Zj\fMI9",
         "&VGs.\u000egT\f K\u001brXW%')!\u001c\bsK\u001azDI.\"\u0012&\u001cJB",
         ":D:zt\u00192Koq\u000b\u00111Wfpg#f\u001b7(\u000b\u0013gQt}q\r&\u0011\u007f\u00177\u000ffNb{nHmD\u0006",
         "v<\u0013\u0001\u0006z-o\u0018\u0016\u0016\u0019*h\u0002\u001a\u001eu\u0018<GCA(Ox\u001eK\u001bbsg\fB\u0004\u0019s~D\u001f\u001du*9O\u0015y",
         "]qk\\-K\u000b q\u001fKB\t=n\u0006'p]~1^t'X>1\u000e!\u001f\u0000 6\fK",
         "9:@Y1>/zI\u0017\f9 (YS\fn?\u007fUM`7xt_)",
         "jmo\u001a'\r`={\u0011[\u001dk4\u007f\u000b!\u0001|3f\u00067#s*\u0014\u0016$\u0016jox\u0000d\u001f$Ri\u0014+\u0016'>\u007fT\"X\u001a",
         "Oq\u0006tF+\u001b!\u0004w}tRa(pGi\u00025\u0001w\u0007wC\r!a\u001c[\u0010.\u001aZ\rt\u001c\f#.8j!\u00129 =O:\u000b;z\u0018 ;\u0006$p\u0007[>7%[Lz\u0003!\u0019O\f\\:+?\u007f\u0000V\u0004\u0002\nX@n\u001b\u0000%U\u0006VC=?#\u0014I\u0018\u0000\u0011L\u0018,\u0012\r#@,N%&\u0000\u001eA)D$^\"\u001eo\u001b'c\"\u0006+\u001b)\u000f{A \u0011M",
         "k\t\bsm<'^N#\u000f82\u000bLsH([S\t$f{g\fO{eFk\t\bsm<'^N#\u000f",
         "11[4rEeaY7I\u001a,!b\u001e\u0018\u0014R0X\u0002/\u001e`nW>(\u0002N\\g;\u0005\u0005\\c\u000234ELFg\"\u0005\u0019xdF!\u00004oHGe(\u0003}_\u0006#p\u0000k_\u000f\u0001,:K\\|f\u0012\u0003?p_\u0001#\u0012GVO\u0007\u0019&Zhx5*-{HY\u00075$nsEav9Jl{^-\u001a`sR7%F8p>bqEi0\u0002=7\u001aj\r\u000478\u0010mh[< N\u0000",
         "mI\u000fZ}z:^\u001c\u0000\u0011a'h\u0012_~d1Xu\nxq3Y\u0010Usim4",
         ")]\u0001c/vwF]6R|f\u0014&9(\u007f(d +\u0014V{\u0004Td\u001f}&d';\f  R\t\u001d\u0012R \b\u0017=ir0\u0001'a\"g\u0004X193v\t\u0004\f\u0016\u000b|\n{]\u0005<&'a7\u000b\u001ex$b\u0017\u001b._\u0007I\u001c\u0006i{zd6\u001e3x7x\f\t\u000e`u\u007f\"\u0014\n\u007f&f!Yn!pQPe1g/Rmc;h%U\b<0p{8",
         "\u0017xP?B#\r~As:{C(aNku=9[R\\\u007f\u000fgTn[c!Udkvd3j\u0001cG$#Odrvx\u0017mEqsU\u0000AD5[b\u0012V\u0005s\u0003a\u0004V\fQ_[$U\u007f6abPy\\QPs(_LWjG5a{eYL\u0014AZWFE\u0001zF1\u0005X%ex\u000e[/\u0011a_jCo\n:=2\u0002$\u00069\u0001mD{\u0005\u0004\u0001u\u0000{\u000bhX2\u000bqo",
         "2b>7\u0019\u0006\"%9|xYop\u0013) Y;\u0000g\u00069\u0001\u0004\u0019\u0015,@n\u001e\u0010\u0010\u0011\u001cs%\u0010\u00122'Z&\u001c\u0005\f\u001cl' 4\u00126ux\u001a7&7m\f\u001a \u001c\u0006p\u001a\u0005\u0015\u001d\tN\u0001\u0018\u0002*(pzciu*g%\u0015 \u001dIb.!8\u0013:_/l?) \u0001%1\u0014,\u0015r#3\u001bL\n\u0004r':q\u0013]>mY",
         "M.`\u0010wDE5lQ\r\u001d\nrj\fr\u001dW\f\u0015:b\u0000d/\u000b^Q#a=`QLG\u001c\u0010\u001f1a\"\u001f\u00107>O\u0017t'\u001b^\u007f'`#\u001f\u001f@$^\u0012<\u0000@6E<`\u001b4\u0007Z4n\u0018s'[\u0011i\u000eQ:b/\u0001%r5Wd.<w\b@\f;\u00015(w>\u000e\u0011LEk\u0011l`a\u0005\u001b34\u0001w\u0000\u001b8Q\\vBC:=\u00051II^",
         "aTo*!\nw\u0014fd\u001c\u001eaW\u001f6a[qN~ d[z+s'!\u000byJe\"!\u0000\u001cGbgq\u0003}Qggzf",
         "Q%\u0011o\u0002N\u001drW?`N\f=Ex\u001bYa\u007f\u00108\t\t] Vg\n4]{\u0012k]\b\u0002=Mh`",
         "B\u0004\u007f^\u001c5\u0016T}]'j_\u0014WjhU3\u0005UYzrKT|R\u001dM(\u007faKyb\u000frEdeu5IaDdp?Iymje\bgAy@U9\u0007^_\u001dJO\u0003fOA\u007f6@VhzbL\tUj\u001eE\u000e[^\rfR\u000b\u0005}\b|F>Je_It\u001a{*j\u001aD:{~4\u001b7IQ'\bDq\u0016R\u001a\b\u001f5\u001a\u0005&WYj\u00198&O\u001dj\u0017T\u007f\b\u0016`s",
         "j:\u0006-\n%=\"Qgtbj<\\b\u0019YiY^s\u0004bf+\u0006vI!\u0007cRm\u001bub<YuE\u0018",
         " \u0012\u0011b\t\u0017/\r\\\u007f5\t/\b\u0001uY;{N].\u000fl~L[{\bP!\n\u0004x5",
         "\"cX%jZca\u0013v\u000fOvmHsc} (\u0015(?*\u007f|EjiOx*Cv\u000f",
         "\u0006l?c3J\u001d9f1H\u001fQx@?/\u001f\u001f\u000f7\n\u0019G#5d\u0018\u000eA21I\u0012\u0012%\u0019\fu\u00163K/dA\u00183#,\nC!q%\u001d\u001f7g\u0014\b\u0013\u0019M\"&\"0\u001aH\u001c\u0015\u001c\u001c\u000bG7t\b6\u00157!v\u001d\u0006\u0014W\u0002*F?\u0011mj7B\u0001=@`3J#=X\n\tC\u001b\u0018_[#K\u001bnn7/\u001aD=\u0007",
         "\\gD\u000b3\u000fI:TJ^\u0018[oI[\u0019\b2`\u0005Pd\u000f^lT\u000f7f\\gD\u000b3\u000fI:TJ^",
         "~b;\u0010a+5wm\u0010\u00184hy<\u0011t\u0006<<`H)Q{5b\u0013~:5nmL\u0018/z9;\nz?d|3v",
         "vy\u001bomt:.]?\u000ft+aOxtc\fn^ot\u000ez'\u0018k22%aGh\u000f2~%K?3m8zH\u0002",
         "=a\u001d\u001d#S&4DOX\u0006ju\u001c\u001e\u0014:\u000f\u001cZu\"\u001b#=\u001c\u001f1\u001d/\u0015l\u0019\b=\u0004\u0001\u001d~$.\u00175NN\u0007[\f\u0003_F\t\nz0g\\2(\u00160Tl\"\b;?Jf\u0013[\u000f\u0006hB6\"\u001d?Ux?,,\u0018BU\u001d=;i\u007fe\u0016*\u0004?u\u0014\n\"#\u001b^o\u0005\tz\u0016@%%\u0003w;^\u0019:\u0011~$%",
         "\u0014^\u0014W\t]@\u000e\u0016T2\u0002\tN\fqu5a=!BI(\u001b]K^XX^?0^\u000e>EX\bOr.|\\\u001b]x\u0004Z\u0003\u000b`s\u000eK;.gi8]Y6yQ.|\u00060\fp6h\t6Rq8}\u0002>zv\u0017\u001a\u0002/Vn.Y\u000e?\fb]w;\bCq,O\t?\fOZw3/=\u000e_\u001f\u000bL\u0001Q\u0019@\bq\u0001\n]L_M^L\u0002ObKTC\bH\u0007\u0014_[V%",
         "6mzAm05n&\u0000\r3;\u007f'\u0016a\u0001o>{K\rl?r(\u001ch34jvq",
         "\u0019}Th\u0010\"\u000fo@u|\"\u0019eV|\u0015. kVl\u0011HDkC~\u0011-\u001b`[ |",
         "=u&NQ\"((6\u000f</4\u007f9-U/.tV\u0018\r-ip:\u0014\\r:\u0019",
         "\u001e\u001bR\r/\n\u0016\u0010_\u001b\u0016\u000e\u0002\u0007v\u0017l\rLwp\u0005P$\u001f\u0017\u0004J[\u000fBww\u0015HRDAY3V D\u001bG\u0013-\u0000T\u0012wOf\u0015`Ka\u0017w\u0004m\u0017\\8O\u000enh\r+xTCrg%Z\n@qG5j-cZL(-\t\u001ewf0w\nSk\\'J\u0012\u0011lr:N\rBuqw*S\u0014B\u0000Ku\u0015KA=M\u007f\u001aAFX\u0012t\u0002\u001f+",
         "FglA,GN;4B@KO~lX,y\u001d33\u0004@JGbrS)B\u001b:q?$KB|`V,\u0017\u001a\u007f\f\u0005)_MoiZ\"G\u0013\u0002",
         "\u0010 i\b'>\u0006``F\u001a(\u0000:~\u0006wR\u0001\"$\u0015\u007f3\u0017'$\u001e\u001a>\u0010bt\u001d{(\u0015b\u007fx",
         "qL\r\u0012\u001dEn^\u0004\rf\u001caP\\\u0017\n.5\u0015\u0000M^y0\u0014\u0006\u0019[EoRY\u001af",
         "S9Ya\u001ab\u0012;\u00122\u007fw\u00077I7\u0013ETr\u0010m\u007f(\u0003:F=\u001aw\b\"\u0018P",
         "Vjs%A\u0019\u0005}`+=AG>i!c^$+W\fdM[#aqcITk 2S{V[b\n\u0001\u001f\u0007\u007f{\u000bq\u0015\u000fMq\u007frFRHJ2Wb+Sq?ot7~t ^\u001aRu/\n\u0007M:JQ!\u0002a\b[/\u0004qj5C/\u001fb\u001bUxY&OF\u0016Kt:xv6{|@\u0001[T}zxYES\u007f\u0010|\u0005\u001e\u0002/,#CA\u0001\u0012.&VORhtq\u0007Dk"
      };
      g = var4;
      String[] var5 = new String[119];
      var5[3] = "java/lang/Boolean";
      var5[5] = "java/lang/Integer";
      var5[6] = "java/lang/Void";
      var5[17] = "java/lang/Long";
      var5[42] = "java/lang/Byte";
      h = var5;
   }

   private record MioType0949(ScreenHandlerSlotUpdateS2CPacket a, long b) {
   }
}

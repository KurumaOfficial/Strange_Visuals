package me.mioclient;

import me.mioclient.mixin.MioContract1970;
import net.minecraft.client.gui.screen.ingame.CreativeInventoryScreen;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.ingame.ShulkerBoxScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.util.InputUtil.Key;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemGroup.Type;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.crash.CrashException;

public class InventoryTweaksModule extends Module {
   public MioType0042 m$$3KRqiFhuYNACmkQcA0RUrVwmsZ1enfR8MvLVuGP94oGmoIbxi27jZWiLfaSknMU7N05qqWcMa0eCUDs2LapHVulOB8RXjsSlq;
   private MioType0042 m$$hFbGHYvwLU82lhk9CLYvShX4xRFaEvgKC6ydBaFayDiHGXvnUGLAkPkBxd7PTVJ6sfwPmaJRQj7nFW99PGtvYLOiSSyzNwjpM;
   private MioType0042 m$$yNCrG1aP0aEXDbG5VLJWkJc6V4Tl6HcS0YtqHC0h42NWlGa3aqed4KIi7GZokOchzBoqPCEUKHitaWl3KY768adobFTSHXH6U;
   public MioType0042 m$$Un6UYXasGWKnf8P7lXBanoseAM4FPiQzlpQcnUVBmy472hvwyUkwUs1cAdy1YKKAYxdHpi5ZtNiJafbpzJP5w9qA6wdqxzNgN;
   public MioType0042 m$$w91kj0UbKg68wmLdX8uPmR4lxrUboZN6G2BdxrNB6Attwd64fOM4lXBhvEbvxpVqkOwBM0rvXk2V8UX2Rh34rmXtuKRcFE0Jx;
   public MioType0042 m$$zHRPkxtfpr2RRURPLQ5susU2AMtcb3RZJeXhwPo8OdwzKJrh9UxSQsTNNzQe2Rlzx5hv2gFLHHzQ9fzwRX85lr4eyChRKUP3c;
   public MioType0042 m$$IGPmCbawXe5AQFzrpcYobhPFQRYialpzAVEkEEfHe5T7Fl3OZ3IJzbsakURGPv2b8V8F5Ag1TQAjlaByLaKCztIUOcoqiPjGs;
   private final MioType0557 m$$StxJ68brrWOt3qjR6mmNXCuXcN1DI9x5amoSy3KapkOwMdZHbSJ9sPcwh5t4agUE7WFgdrO3CGjx4LUAdSEZmRYnIbVngzMMG;
   private int m$$gqfbK6v7wIOaswTz0dBcFG1iglEchXFt34MCxiJppEvQ7EinoXoOddGsf1NJdJ4edRvMNR2EBEUnDrlCfZH8Zauy4mk4hQR0g;

   public InventoryTweaksModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.PLAYER);
      InventoryTweaksModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$StxJ68brrWOt3qjR6mmNXCuXcN1DI9x5amoSy3KapkOwMdZHbSJ9sPcwh5t4agUE7WFgdrO3CGjx4LUAdSEZmRYnIbVngzMMG = new MioType0557();
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType0510 var1) {
      MioType0042 var4 = this.m$$3KRqiFhuYNACmkQcA0RUrVwmsZ1enfR8MvLVuGP94oGmoIbxi27jZWiLfaSknMU7N05qqWcMa0eCUDs2LapHVulOB8RXjsSlq;
      Boolean var5 = (Boolean)var4.getValue();
      if (var5) {
         if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen instanceof HandledScreen) {
            MioType0042 var6 = this.m$$hFbGHYvwLU82lhk9CLYvShX4xRFaEvgKC6ydBaFayDiHGXvnUGLAkPkBxd7PTVJ6sfwPmaJRQj7nFW99PGtvYLOiSSyzNwjpM;
            Boolean var7 = (Boolean)var6.getValue();
            if (!var7
               || m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen instanceof GenericContainerScreen
               || m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen instanceof ShulkerBoxScreen
               )
             {
               ScreenHandler var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.currentScreenHandler;
               ItemStack var9 = var8.getCursorStack();
               if (var9.isEmpty()) {
                  Slot var2 = ((MioContract1970)m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen)
                     .mio$getFocusedSlot();
                  if (var2 != null) {
                     Slot var10 = var2;
                     ItemStack var11 = var10.getStack();
                     if (!var11.isEmpty()) {
                        MioType0042 var12 = this.m$$yNCrG1aP0aEXDbG5VLJWkJc6V4Tl6HcS0YtqHC0h42NWlGa3aqed4KIi7GZokOchzBoqPCEUKHitaWl3KY768adobFTSHXH6U;
                        Boolean var13 = (Boolean)var12.getValue();
                        if (!var13) {
                           int var16 = 1815723594;
                           Slot var15 = var2;
                           InventoryTweaksModule var14 = this;
                           if (var14.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(var15, var16)
                              == this.m$$gqfbK6v7wIOaswTz0dBcFG1iglEchXFt34MCxiJppEvQ7EinoXoOddGsf1NJdJ4edRvMNR2EBEUnDrlCfZH8Zauy4mk4hQR0g) {
                              return;
                           }
                        }

                        byte var3 = -1;
                        int var18 = 1324550072;
                        byte var17 = 0;
                        if (MioType1213.m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(var17, var18)) {
                           var3 = 0;
                        }

                        short var19 = 340;
                        if (MioType1213.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var19)
                           && var3 != -1) {
                           ClientPlayerInteractionManager var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager;
                           int var10001 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player
                              .currentScreenHandler
                              .syncId;
                           int var22 = 1815723594;
                           Slot var21 = var2;
                           InventoryTweaksModule var20 = this;
                           int var10002 = var20.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(
                              var21, var22
                           );
                           ClientPlayerEntity var28 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                           SlotActionType var27 = SlotActionType.QUICK_MOVE;
                           byte var26 = var3;
                           int var25 = var10002;
                           int var24 = var10001;
                           ClientPlayerInteractionManager var23 = var10000;
                           var23.clickSlot(var24, var25, var26, var27, (PlayerEntity)var28);
                           int var31 = 1815723594;
                           Slot var30 = var2;
                           InventoryTweaksModule var29 = this;
                           this.m$$gqfbK6v7wIOaswTz0dBcFG1iglEchXFt34MCxiJppEvQ7EinoXoOddGsf1NJdJ4edRvMNR2EBEUnDrlCfZH8Zauy4mk4hQR0g = var29.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(
                              var30, var31
                           );
                        }

                        return;
                     }
                  }
               }
            }
         }
      }
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1009 var1) {
      MioType0042 var2 = this.m$$IGPmCbawXe5AQFzrpcYobhPFQRYialpzAVEkEEfHe5T7Fl3OZ3IJzbsakURGPv2b8V8F5Ag1TQAjlaByLaKCztIUOcoqiPjGs;
      Boolean var3 = (Boolean)var2.getValue();
      if (var3) {
         MioType1009 var4 = var1;
         if (!var4.m$$ho5odzwcjYWHGhAoqmdAhe5oQ639MGfArysesHJEqwJIR1ycyfMJfS3FEzLqavXiYFCIi14mgl6QatprqoFBwxoCxepAMMa5G()) {
            MioType1009 var5 = var1;
            int var10000 = var5.m$$8bQKA5It4UctDUlrWqVL8QtYMPwg4qRTybN0DcsJZph2PArR2vSygRgSFFEpqjCHoQsEsDK5ltEzzMUr0SzHVN7zhCgzNIyKR();
            Key var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options.dropKey.boundKey;
            if (var10000 == var6.getCode()) {
               if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen != null) {
                  return;
               }

               ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               ItemStack var8 = ((LivingEntity)var7).getMainHandStack();
               if (var8.getMaxCount() != 1) {
                  return;
               }

               int var12 = -1642444778;
               long var10 = 300L;
               MioType0557 var9 = this.m$$StxJ68brrWOt3qjR6mmNXCuXcN1DI9x5amoSy3KapkOwMdZHbSJ9sPcwh5t4agUE7WFgdrO3CGjx4LUAdSEZmRYnIbVngzMMG;
               if (!var9.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var10, var12)) {
                  return;
               }

               int var14 = -1036018400;
               MioType0557 var13 = this.m$$StxJ68brrWOt3qjR6mmNXCuXcN1DI9x5amoSy3KapkOwMdZHbSJ9sPcwh5t4agUE7WFgdrO3CGjx4LUAdSEZmRYnIbVngzMMG;
               var13.reset(var14);
               MioType1009 var15 = var1;
               var15.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
               return;
            }
         }
      }
   }

   public boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Slot var1, int var2) {
      InventoryTweaksModule var4 = this;
      if (var4.isToggled()) {
         MioType0042 var5 = this.m$$w91kj0UbKg68wmLdX8uPmR4lxrUboZN6G2BdxrNB6Attwd64fOM4lXBhvEbvxpVqkOwBM0rvXk2V8UX2Rh34rmXtuKRcFE0Jx;
         Boolean var6 = (Boolean)var5.getValue();
         if (var6 && (var2 == 1 || var2 == 0) && var1 != null) {
            ScreenHandler var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.currentScreenHandler;
            ItemStack var3 = var7.getCursorStack();
            TagKey var9 = ItemTags.BUNDLES;
            ItemStack var8 = var3;
            if (var8.isIn(var9)) {
               Slot var10 = var1;
               ItemStack var11 = var10.getStack();
               if (!var11.isEmpty()) {
                  return true;
               }
            }

            ItemStack var12 = var3;
            if (!var12.isEmpty()) {
               Slot var13 = var1;
               ItemStack var10000 = var13.getStack();
               TagKey var15 = ItemTags.BUNDLES;
               ItemStack var14 = var10000;
               if (var14.isIn(var15)) {
                  return true;
               }
            }

            return false;
         }
      }

      return false;
   }

   private int m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(Slot var1, int var2) {
      ItemGroup var4 = CreativeInventoryScreen.selectedTab;
      Type var3 = var4.getType();
      if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen instanceof CreativeInventoryScreen
         && var3 == Type.INVENTORY) {
         Slot var5 = var1;
         return var5.getIndex();
      } else {
         return var1.id;
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "InventoryTweaks";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Modifies your inventory actions.";
   }
}

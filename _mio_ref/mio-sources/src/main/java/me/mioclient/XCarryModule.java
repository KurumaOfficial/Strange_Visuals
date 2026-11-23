package me.mioclient;

import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.Box;
import net.minecraft.world.EntityView;
import net.minecraft.world.GameMode;

public class XCarryModule extends Module {
   private MioType0042 m$$bxVG03L3lHUljgny0wiHdq7ckOB6LjQ4iy6Y2ZcNwvyFZwdbQg2EHPNPpwoHwRsIJD2AmZn3Fw9IiaBZ7v30kPuvsyGJu9Od7;
   private MioType0042 m$$GLnAFWPUwRLhEx1AYVQntMaEHlFNoMranyf6uUt06NsDs85XRhILpRc9h7KMFFZtnfVvH8JaoB1tXxOThlP8KWCoNHuNWyJMF;
   private final MioType0557 m$$pKQdHtdqiMBWIQlZ5MrHTmj1i06cDfcuRz7w4JaXQX3CDj8NVTOBoAh2JthdbNovQEbwaNDbdV5bioGlyxGrQH98bBl2LlkkC;

   public XCarryModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.EXPLOIT);
      XCarryModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$pKQdHtdqiMBWIQlZ5MrHTmj1i06cDfcuRz7w4JaXQX3CDj8NVTOBoAh2JthdbNovQEbwaNDbdV5bioGlyxGrQH98bBl2LlkkC = new MioType0557();
      int var4 = 11325847;
      boolean var3 = false;
      XCarryModule var2 = this;
      var2.setDrawn(var3, var4);
   }

   @MioContract0703
   private void m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(MioType1552.MioType1555 var1) {
      MioType1552.MioType1555 var4 = var1;
      if (var4.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof CloseHandledScreenC2SPacket var2
         )
       {
         CloseHandledScreenC2SPacket var5 = var2;
         if (var5.getSyncId()
            == m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.playerScreenHandler.syncId) {
            MioType1552.MioType1555 var6 = var1;
            var6.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1257 var1) {
      MioType0042 var4 = this.m$$bxVG03L3lHUljgny0wiHdq7ckOB6LjQ4iy6Y2ZcNwvyFZwdbQg2EHPNPpwoHwRsIJD2AmZn3Fw9IiaBZ7v30kPuvsyGJu9Od7;
      Boolean var5 = (Boolean)var4.getValue();
      if (var5) {
         ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (((LivingEntity)var6).isAlive()) {
            ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (((AbstractClientPlayerEntity)var7).getGameMode() == GameMode.SURVIVAL) {
               if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.currentScreenHandler
                  != m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.playerScreenHandler) {
                  return;
               }

               MioType0042 var8 = this.m$$GLnAFWPUwRLhEx1AYVQntMaEHlFNoMranyf6uUt06NsDs85XRhILpRc9h7KMFFZtnfVvH8JaoB1tXxOThlP8KWCoNHuNWyJMF;
               Boolean var9 = (Boolean)var8.getValue();
               if (var9) {
                  int var11 = 1987265744;
                  XCarryModule var10 = this;
                  if (!var10.m$$dFBltYtahsUr35imtXb8G2qES1cOvCGal26ALQOtQxDcWnPaZOcfKdNMyqaZV19T6vEM4EpiGkobzT61sZVE7TyyvcMPomNGt(var11)) {
                     return;
                  }
               }

               Predicate<ItemStack> var10000 = this::m$$G3mXPd4ccrcYOktpxdk3wIgwpe2NAIcY5cJZqoscg4aUH05UIMvSMaNYyJ3b41SDHUZBWXctQxBZXh1IaoYeWYSmXFCO8BWyZ;
               boolean var13 = true;
               Predicate<ItemStack> lambdaLocal12 = var10000;
               int var2 = MioType1253.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(lambdaLocal12, var13);
               PlayerScreenHandler var14 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.playerScreenHandler;
               List var15 = var14.getInputSlots();
               Stream var28 = var15.stream();
               Predicate<Slot> lambdaLocal17 = var0 -> {
                  Slot var1x = var0;
                  ItemStack var2x = var1x.getStack();
                  return var2x.isEmpty();
               };
               Stream var16 = var28;
               Stream var18 = var16.filter(lambdaLocal17);
               Optional var29 = var18.findFirst();
               Object var20 = null;
               Optional var19 = var29;
               Slot var3 = (Slot)var19.orElse(var20);
               if (var3 != null && var2 != -1) {
                  int var24 = -368287667;
                  long var22 = 150L;
                  MioType0557 var21 = this.m$$pKQdHtdqiMBWIQlZ5MrHTmj1i06cDfcuRz7w4JaXQX3CDj8NVTOBoAh2JthdbNovQEbwaNDbdV5bioGlyxGrQH98bBl2LlkkC;
                  if (!var21.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var22, var24)) {
                     return;
                  }

                  int var27 = -1023718069;
                  int var26 = var3.id;
                  int var25 = var2;
                  MioType1253.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var25, var26, var27);
                  return;
               }

               return;
            }
         }
      }
   }

   private boolean m$$dFBltYtahsUr35imtXb8G2qES1cOvCGal26ALQOtQxDcWnPaZOcfKdNMyqaZV19T6vEM4EpiGkobzT61sZVE7TyyvcMPomNGt(int var1) {
      ClientWorld var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Box var10002 = ((Entity)var2).getBoundingBox();
      Predicate<ItemEntity> lambdaLocal6 = this::m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM;
      Box var5 = var10002;
      Class<ItemEntity> var4 = ItemEntity.class;
      ClientWorld var3 = var10000;
      List var7 = ((EntityView)var3).getEntitiesByClass(var4, var5, lambdaLocal6);
      return !var7.isEmpty();
   }

   private boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(ItemEntity var1) {
      ItemEntity var3 = var1;
      ItemStack var2 = var3.getStack();
      Item var5 = Items.OBSIDIAN;
      ItemStack var4 = var2;
      if (!var4.isOf(var5)) {
         Item var7 = Items.ENDER_CHEST;
         ItemStack var6 = var2;
         if (!var6.isOf(var7)) {
            return true;
         }
      }

      return false;
   }

   private boolean m$$G3mXPd4ccrcYOktpxdk3wIgwpe2NAIcY5cJZqoscg4aUH05UIMvSMaNYyJ3b41SDHUZBWXctQxBZXh1IaoYeWYSmXFCO8BWyZ(ItemStack var1) {
      Item var3 = Items.END_CRYSTAL;
      ItemStack var2 = var1;
      if (!var2.isOf(var3)) {
         Item var5 = Items.EXPERIENCE_BOTTLE;
         ItemStack var4 = var1;
         if (!var4.isOf(var5)) {
            return false;
         }
      }

      return true;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "XCarry";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Lets you use crafting slots as inventory slots.";
   }
}

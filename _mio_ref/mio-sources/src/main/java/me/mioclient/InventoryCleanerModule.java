package me.mioclient;

import java.util.AbstractList;
import java.util.Iterator;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.gui.screen.ingame.ShulkerBoxScreen;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.crash.CrashException;

public class InventoryCleanerModule extends Module {
   private MioType0042 m$$xF4KzTlq2mO1mBsZUhdPxjgtWYA5iVFH4RHhwVT1Y7OCv6zqGQ7CQ2kOBEJO33oU1LtooyX1dz8dH5y0mGwQ3ETEUpAP7BbHJ;
   private MioType0042 m$$RdfRhf1g7zy27V3SK8r6jTxDQhkyPf6MxKweE3770jc6nhoHpyLk5vQgr4oPpMrX7laVcsKQoODTIzqJLUEqbcqD2ZdsZamSf;
   private MioType0042 m$$zBhmLaJxBAD1KnnFIkIOgjTxXYIrJIFCwdULveXX9X8ucaGudZ490ofknB25tzAsEn1jR2eyxJBF45yXgPNL3p31lf7ZeAiNf;
   private MioType0042 m$$HsEVlQejhvdaLxscXqoojSXL5EdEGzq2Ehkxu6ZmDxoQXUJFAJD2sigswcsejiAkxSJBSBfK9nWLp7kKtmvWiAZMTW0FQmjsB;
   private MioType0042 m$$qBmgvxmszsIACr5e3OnM22fk5NsRO7M0MAn6ryuKN6i7cPYw6JoZoUUxfQX6WTk8rpR2f2aM6cbeUBhZmWpmh5Bt14ANPj96V;
   private MioType0042 m$$0gYrAtNMQIE0WEbsmB1uu37ceq9SFEPtsseW63i6Y14PCfpJkDgBkdaHI7fR1BLUVplizQpP01T74WDVHPfmpy6ToFgSyKbk8;
   private MioType0042 m$$Gzi1ds1MwDUkjte6Te67PSajH3nOB6riLKkKmoOEmAFrfjtVwuPkvslSQOw9GH5GK4Ltwt5KGzllsOZmm1KQtRKbKJzPW0wYG;
   private MioType0042 m$$ONN0rlckbA8sFJRDeyTVd038sYoLadFgyMFQsGq6sXVxdsYDslffVtyUtQCrDX5KFvJ7A3HSCbS82sybbph6pjTmOqRpHc2hk;
   private final MioType0557 m$$4OSubxAfoHh7OdcgBbnbuZzTh3C0i6MEvQbYIUnKSXQh7FlE9hIEMJ2BoM0DRa8Cn8tzigjC5ST3rqtTjbpy8faQntoYeyEwL;

   public InventoryCleanerModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.PLAYER);
      InventoryCleanerModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$4OSubxAfoHh7OdcgBbnbuZzTh3C0i6MEvQbYIUnKSXQh7FlE9hIEMJ2BoM0DRa8Cn8tzigjC5ST3rqtTjbpy8faQntoYeyEwL = new MioType0557();
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = 100)
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      int var2 = 0;
      MioType0557 var10000 = this.m$$4OSubxAfoHh7OdcgBbnbuZzTh3C0i6MEvQbYIUnKSXQh7FlE9hIEMJ2BoM0DRa8Cn8tzigjC5ST3rqtTjbpy8faQntoYeyEwL;
      MioType0042 var10 = this.m$$zBhmLaJxBAD1KnnFIkIOgjTxXYIrJIFCwdULveXX9X8ucaGudZ490ofknB25tzAsEn1jR2eyxJBF45yXgPNL3p31lf7ZeAiNf;
      Integer var11 = (Integer)var10.getValue();
      long var10001 = var11.intValue();
      int var15 = -1642444778;
      long var13 = var10001;
      MioType0557 var12 = var10000;
      if (var12.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var13, var15)) {
         MioType0042 var16 = this.m$$0gYrAtNMQIE0WEbsmB1uu37ceq9SFEPtsseW63i6Y14PCfpJkDgBkdaHI7fR1BLUVplizQpP01T74WDVHPfmpy6ToFgSyKbk8;
         Boolean var17 = (Boolean)var16.getValue();
         if (var17
            || m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.playerScreenHandler
               == m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.currentScreenHandler) {
            Screen var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen;
            boolean var4 = var3 instanceof InventoryScreen
               || var3 instanceof GenericContainerScreen
               || var3 instanceof ShulkerBoxScreen && !(var3 instanceof MioType1202);
            MioType0042 var18 = this.m$$Gzi1ds1MwDUkjte6Te67PSajH3nOB6riLKkKmoOEmAFrfjtVwuPkvslSQOw9GH5GK4Ltwt5KGzllsOZmm1KQtRKbKJzPW0wYG;
            Boolean var19 = (Boolean)var18.getValue();
            if (!var19 || var4) {
               boolean var5 = false;
               DefaultedList var20 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player
                  .currentScreenHandler
                  .slots;
               int var6 = var20.size();
               if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.currentScreenHandler instanceof PlayerScreenHandler
                  )
                {
                  var6--;
                  var5 = true;
               }

               DefaultedList var21 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player
                  .currentScreenHandler
                  .slots;
               Iterator var7 = ((AbstractList)var21).iterator();

               while (true) {
                  Iterator var22 = var7;
                  if (!var22.hasNext()) {
                     break;
                  }

                  Iterator var23 = var7;
                  Slot var8 = (Slot)var23.next();
                  Slot var24 = var8;
                  ItemStack var9 = var24.getStack();
                  int var27 = 670469504;
                  byte var26 = 1;
                  MioType0948 var25 = MioClient.m$$4Qdsuca4hnM7NambPA6kfZdU4UfRfMCBOnFwQJn5rRbIAkE852xRDpcm0fSroCQF2kfV0cQeRQQD0ToLpa1fYY02LJpsG6VE7;
                  if (var25.m$$uDOZLWXwsG672kb7sUIk4Qh2qzHAQ6bhBkwirUIafQWRSWp3OLkAQlI9JYEcOgKWPhGOLx7hVcTAtdF9X2ZQqvKCbcF9u5ZYV(var26, var27)) {
                     break;
                  }

                  ItemStack var28 = var9;
                  if (!var28.isEmpty()) {
                     MioType0042 var29 = this.m$$RdfRhf1g7zy27V3SK8r6jTxDQhkyPf6MxKweE3770jc6nhoHpyLk5vQgr4oPpMrX7laVcsKQoODTIzqJLUEqbcqD2ZdsZamSf;
                     MioEnum1089 var45 = (MioEnum1089)var29.getValue();
                     ItemStack var30 = var9;
                     Item var46 = var30.getItem();
                     MioType0042 var33 = this.m$$xF4KzTlq2mO1mBsZUhdPxjgtWYA5iVFH4RHhwVT1Y7OCv6zqGQ7CQ2kOBEJO33oU1LtooyX1dz8dH5y0mGwQ3ETEUpAP7BbHJ;
                     Item var32 = var46;
                     MioEnum1089 var31 = var45;
                     if (var31.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var32, var33)) {
                        if (var8.id >= var6 - 9 && var8.id != 45) {
                           MioType0042 var34 = this.m$$ONN0rlckbA8sFJRDeyTVd038sYoLadFgyMFQsGq6sXVxdsYDslffVtyUtQCrDX5KFvJ7A3HSCbS82sybbph6pjTmOqRpHc2hk;
                           Boolean var35 = (Boolean)var34.getValue();
                           if (var35) {
                              continue;
                           }
                        }

                        if (var8.id == 45) {
                           MioType0042 var36 = this.m$$qBmgvxmszsIACr5e3OnM22fk5NsRO7M0MAn6ryuKN6i7cPYw6JoZoUUxfQX6WTk8rpR2f2aM6cbeUBhZmWpmh5Bt14ANPj96V;
                           Boolean var37 = (Boolean)var36.getValue();
                           if (!var37) {
                              continue;
                           }
                        }

                        if (!var5 || (var8.id < 5 || var8.id > 8) && var8.id != 0) {
                           SlotActionType var40 = SlotActionType.THROW;
                           byte var39 = 1;
                           int var38 = var8.id;
                           MioType1253.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var38, var39, var40);
                           int var42 = -1036018400;
                           MioType0557 var41 = this.m$$4OSubxAfoHh7OdcgBbnbuZzTh3C0i6MEvQbYIUnKSXQh7FlE9hIEMJ2BoM0DRa8Cn8tzigjC5ST3rqtTjbpy8faQntoYeyEwL;
                           var41.reset(var42);
                           var2++;
                           MioType0042 var43 = this.m$$HsEVlQejhvdaLxscXqoojSXL5EdEGzq2Ehkxu6ZmDxoQXUJFAJD2sigswcsejiAkxSJBSBfK9nWLp7kKtmvWiAZMTW0FQmjsB;
                           Integer var44 = (Integer)var43.getValue();
                           if (var2 >= var44) {
                              break;
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "InventoryCleaner";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Gets rid of the selected items in your inventory.";
   }
}

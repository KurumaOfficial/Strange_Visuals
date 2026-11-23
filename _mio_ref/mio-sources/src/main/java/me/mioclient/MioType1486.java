package me.mioclient;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.component.ComponentHolder;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ContainerComponent;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.crash.CrashException;

public class MioType1486 extends MioType0246 {
   private int m$$5BhWjzpwjimKc3js7OcjptaPn9MVVX7CXwZBCmB1hWoj4BhRxMobh5prDtseIfZymxaVwyq3YJM8kvCPhqYn0YBwtCyRTv4iV = MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD;
   private boolean m$$ZqUTCG5MwBXavuavN03IQwZKSYTEFRYjzVO5um933hN7wmkh9a7V8sBVxMc1CiFeXsGJ0yUllMaUbY98h5DYN38gbJu8V3PL1;
   private static int protectionSeed = 1032978476;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] i;
   private static final String[] j;

   public MioType1486(ChestStealerModule var1) {
      super(var1);
   }

   public void m$$rmBLq7eyXsXWavBkQiR4fkmpyIRsjCarJSU8gw9GR1vh2BP82ckWWWNOkXyMP7c7ugVEmL7OY11K7yOyoeJaYaoA43sSlF0zL(int var1) {
      if (this.m$$ZqUTCG5MwBXavuavN03IQwZKSYTEFRYjzVO5um933hN7wmkh9a7V8sBVxMc1CiFeXsGJ0yUllMaUbY98h5DYN38gbJu8V3PL1) {
         ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         var7.closeHandledScreen();
         this.m$$ZqUTCG5MwBXavuavN03IQwZKSYTEFRYjzVO5um933hN7wmkh9a7V8sBVxMc1CiFeXsGJ0yUllMaUbY98h5DYN38gbJu8V3PL1 = false;
      } else {
         Screen var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen;
         if (!MioType1253.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var8)) {
            int var10 = ((-1958805432 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (-1958805432 - (protectionSeed ^ var1) ^ var1 + 31) << 19) ^ 1032978493;
            MioType1486 var9 = this;
            var9.m$$CjEzNLWO5VIiVtusNtQSaG2Phv0T4FCj0kAkBIBe25t1gDRuXqkyf7AAhBI0gKujHxfHm4MXknIN3b1mPqLlIKqI9Y2srNbY9(var10);
         } else {
            int var12 = (932247197 + (var1 & 3) ^ 0) - (var1 & 65536) ^ 16777216;
            ChestStealerModule var11 = this.m$$ZqA3guu8zIi57EOnnUorvvHtIkCwlLzCc8oMY3hTb7pYo7UENvdj4XW77OnLS9UsGf6O9KIpZMnBDoGkJtrhtDLx2GoxQtaCH;
            if (var11.m$$GAn0RKG1TobSefjqSKZqHkLtxABohXrdmxdjUHzUmvDKcfFo7KgtIWBl1M0sUQEfUbo9ZIo4zZ7eWQFiNi8t3uxLIgbv6dPJy(var12)) {
               if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.currentScreenHandler instanceof GenericContainerScreenHandler var2
                  )
                {
                  GenericContainerScreenHandler var13 = var2;
                  if (var13.getRows() == (int)(1256873L ^ var1 >>> 8)) {
                     int var16 = (1443418746 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
                     byte var15 = 1;
                     MioType0948 var14 = MioClient.m$$4Qdsuca4hnM7NambPA6kfZdU4UfRfMCBOnFwQJn5rRbIAkE852xRDpcm0fSroCQF2kfV0cQeRQQD0ToLpa1fYY02LJpsG6VE7;
                     if (!var14.m$$uDOZLWXwsG672kb7sUIk4Qh2qzHAQ6bhBkwirUIafQWRSWp3OLkAQlI9JYEcOgKWPhGOLx7hVcTAtdF9X2ZQqvKCbcF9u5ZYV(var15, var16)) {
                        int var18 = (int)(746806947L ^ var1 >>> 8);
                        MioType0327 var17 = MioClient.m$$js1dBJWwuPHd0JKwyoHmjVn9NZouiA3iO3C2TQzHXxD48qN6Bqd0GLuX7tXkg2LYNssNhoDoFSfPqsRYPaWrC7GmKisaBFKgl;
                        MioType1128 var44 = var17.m$$VqkLMYxPANuqXlFEl9puS7SI2xd73fkxWdYVzd7SXuJonGle8e6wAc8RRnNsba0ajkXyS0lIDzjrQxy7rojSlRdyj30d0XUuo(var18);
                        if (var44 != null) {
                           MioType1128 var21 = var44;
                           GenericContainerScreenHandler var20 = var2;
                           MioType1486 var19 = this;
                           MioType1486.MioType1487 var4 = var19.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                              var20, var21
                           );
                           MioType1486.MioType1487 var22 = var4;
                           if (var22.a() != MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD) {
                              int var23 = 860715027;
                              int var10000 = (Integer.reverseBytes(var23) ^ var1 - 37) + 43 << 16;
                              int var24 = 860715027;
                              int var25 = (var10000 | (Integer.reverseBytes(var24) ^ var1 - 37) + 43 >>> 16) ^ 1032978517;

                              for (int var5 = Integer.reverse(var25) - 37; var5 <= ((461710789 ^ var1 >>> 4) - 163053388 ^ protectionSeed & var1); var5++) {
                                 int var27 = var5;
                                 GenericContainerScreenHandler var26 = var2;
                                 Slot var28 = ((ScreenHandler)var26).getSlot(var27);
                                 ItemStack var6 = var28.getStack();
                                 TagKey var30 = ItemTags.SHULKER_BOXES;
                                 ItemStack var29 = var6;
                                 if (var29.isIn(var30)) {
                                    MioType1128 var33 = var44;
                                    ItemStack var32 = var6;
                                    MioType1486 var31 = this;
                                    float var47 = var31.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                                       var32, var33
                                    );
                                    MioType1486.MioType1487 var34 = var4;
                                    if (var47 >= var34.b()) {
                                       return;
                                    }
                                 }
                              }

                              GenericContainerScreenHandler var36 = var2;
                              MioType1486 var35 = this;
                              int var45 = var35.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var36);
                              int var46 = var45
                                 - (
                                    (
                                          (((-1905590566 ^ protectionSeed + var1) >>> 7 | (-1905590566 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
                                             | (((-1905590566 ^ protectionSeed + var1) >>> 7 | (-1905590566 ^ protectionSeed + var1) << 25) ^ var1) << 29
                                       )
                                       ^ protectionSeed
                                 );
                              MioType1486.MioType1487 var37 = var4;
                              var10000 = var37.a();
                              int var39 = var46;
                              int var38 = var10000;
                              MioType1253.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var38, var39);
                              int var41 = (int)(1542624597L ^ var1 >>> 8);
                              MioType0711 var40 = this.m$$ZqA3guu8zIi57EOnnUorvvHtIkCwlLzCc8oMY3hTb7pYo7UENvdj4XW77OnLS9UsGf6O9KIpZMnBDoGkJtrhtDLx2GoxQtaCH.m$$vxEd6DcGAQigcsKp8QMK6zHSfL5yCa06joMnOtmK2SdTQncg39X5gRTz1ibdzH7WBBanZHlBs6r9jCcwDo8o2YNHOqYSosTXC;
                              var40.m$$19JlwPpFe0yh7HLqaYecJz9uxpc2k2PsEP3zG97vrkcgZGOw3qd8sHh0DI8yxsC5PKmL15Z0wsvGvuvJ8FUcHzauoH69HIS9U(var41);
                              this.m$$5BhWjzpwjimKc3js7OcjptaPn9MVVX7CXwZBCmB1hWoj4BhRxMobh5prDtseIfZymxaVwyq3YJM8kvCPhqYn0YBwtCyRTv4iV = var46;
                              int var43 = (1927406902 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1);
                              ChestStealerModule var42 = this.m$$ZqA3guu8zIi57EOnnUorvvHtIkCwlLzCc8oMY3hTb7pYo7UENvdj4XW77OnLS9UsGf6O9KIpZMnBDoGkJtrhtDLx2GoxQtaCH;
                              if (var42.m$$fab6GsKhAkrhKiwREw9qLBqGKRtPdDgt8Pdafz2ll8uZR0FQWUOTTslfrl1eeMYNqdkJTR67d6xwXBGPG1khme59XlVBNASda(var43)) {
                                 this.m$$ZqUTCG5MwBXavuavN03IQwZKSYTEFRYjzVO5um933hN7wmkh9a7V8sBVxMc1CiFeXsGJ0yUllMaUbY98h5DYN38gbJu8V3PL1 = true;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void m$$CjEzNLWO5VIiVtusNtQSaG2Phv0T4FCj0kAkBIBe25t1gDRuXqkyf7AAhBI0gKujHxfHm4MXknIN3b1mPqLlIKqI9Y2srNbY9(int var1) {
      if (this.m$$5BhWjzpwjimKc3js7OcjptaPn9MVVX7CXwZBCmB1hWoj4BhRxMobh5prDtseIfZymxaVwyq3YJM8kvCPhqYn0YBwtCyRTv4iV
         != MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD) {
         int var3 = ((402112498 + var1 >>> 15 | 402112498 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
         int var2 = this.m$$5BhWjzpwjimKc3js7OcjptaPn9MVVX7CXwZBCmB1hWoj4BhRxMobh5prDtseIfZymxaVwyq3YJM8kvCPhqYn0YBwtCyRTv4iV;
         MioType1253.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var2, var3);
         this.m$$5BhWjzpwjimKc3js7OcjptaPn9MVVX7CXwZBCmB1hWoj4BhRxMobh5prDtseIfZymxaVwyq3YJM8kvCPhqYn0YBwtCyRTv4iV = MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD;
      }
   }

   private MioType1486.MioType1487 m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      GenericContainerScreenHandler var1, MioType1128 var2
   ) {
      short var10000 = 30754;
      int var3 = MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD;
      int var8 = 981668463;
      float var4 = 0.001F;

      for (int var5 = 0; var5 < 27; var5++) {
         int var10 = var5;
         GenericContainerScreenHandler var9 = var1;
         Slot var11 = ((ScreenHandler)var9).getSlot(var10);
         ItemStack var6 = var11.getStack();
         TagKey var13 = ItemTags.SHULKER_BOXES;
         ItemStack var12 = var6;
         if (var12.isIn(var13)) {
            MioType1128 var16 = var2;
            ItemStack var15 = var6;
            MioType1486 var14 = this;
            float var7 = var14.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var15, var16);
            if (var7 > var4) {
               var4 = var7;
               var3 = var5;
            }
         }
      }

      return new MioType1486.MioType1487(var3, var4);
   }

   private float m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(ItemStack var1, MioType1128 var2) {
      ComponentType var16 = DataComponentTypes.CONTAINER;
      ItemStack var15 = var1;
      ContainerComponent var3 = (ContainerComponent)((ComponentHolder)var15).get(var16);
      if (var3 == null) {
         return 0.0F;
      }

      ArrayList var4 = new ArrayList();
      ContainerComponent var17 = var3;
      Iterable var18 = var17.iterateNonEmpty();
      Iterator var5 = var18.iterator();

      while (true) {
         Iterator var19 = var5;
         if (!var19.hasNext()) {
            float var53 = 0.0F;
            int var24 = -968382808;
            MioType1128 var23 = var2;
            Map var25 = var23.m$$u6pcczs28HtZlKofrrYOJMxES7UZPnagNIQT6lhS5UihnJm98nbc4CBhK4GY0rXJhKbyx4dAHQZhpVk9y8GO6YdUNkPXc1Ckx(var24);
            Set var26 = var25.entrySet();
            Iterator var54 = var26.iterator();

            while (true) {
               Iterator var27 = var54;
               if (!var27.hasNext()) {
                  return var53;
               }

               Iterator var28 = var54;
               Entry var7 = (Entry)var28.next();
               short var10000 = 12237;
               Entry var29 = var7;
               MioType1128.MioType1129 var8 = (MioType1128.MioType1129)var29.getValue();
               long var10001 = 1530371665981962332L;
               ClientPlayerEntity var30 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               PlayerInventory var10002 = ((PlayerEntity)var30).getInventory();
               Entry var31 = var7;
               Integer var32 = (Integer)var31.getKey();
               int var34 = var32;
               PlayerInventory var33 = var10002;
               ItemStack var9 = var33.getStack(var34);
               int var35 = 1065353216;
               ItemStack var36 = var9;
               float var56 = var36.getCount();
               int var39 = 1935280163;
               ItemStack var38 = var9;
               MioType1486 var37 = this;
               float var10 = 1.0F
                  - var56 / var37.m$$ywteiHVECEZ0CwP37eHoQb0tpO8uz4gWEm9lKqYlWS66wxkNd5Zm5DZRwC0IJDhuUdh6wtlX4aLzyeQflCblVGUJJrzErozWf(var38, var39);
               ItemStack var41 = var9;
               MioType1128.MioType1129 var40 = var8;
               if (!var40.m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(var41) || var10 != 0.0F) {
                  TagKey var43 = ItemTags.SWORDS;
                  ItemStack var42 = var9;
                  if (!var42.isIn(var43)) {
                     float var11 = 0.0F;
                     ArrayList var44 = var4;
                     Iterator var12 = var44.iterator();

                     while (true) {
                        Iterator var45 = var12;
                        if (!var45.hasNext()) {
                           if (var11 > 0.0F) {
                              var53 += var10 * var11;
                           }
                           break;
                        }

                        Iterator var46 = var12;
                        ItemStack var13 = (ItemStack)var46.next();
                        ItemStack var47 = var13;
                        float var55 = var47.getCount();
                        int var50 = 1935280163;
                        ItemStack var49 = var13;
                        MioType1486 var48 = this;
                        float var14 = var55
                           / var48.m$$ywteiHVECEZ0CwP37eHoQb0tpO8uz4gWEm9lKqYlWS66wxkNd5Zm5DZRwC0IJDhuUdh6wtlX4aLzyeQflCblVGUJJrzErozWf(var49, var50);
                        ItemStack var52 = var13;
                        MioType1128.MioType1129 var51 = var8;
                        if (var51.m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(var52) && var14 > var11) {
                           var11 = var14;
                        }
                     }
                  }
               }
            }
         }

         Iterator var20 = var5;
         ItemStack var6 = (ItemStack)var20.next();
         ItemStack var22 = var6;
         ArrayList var21 = var4;
         var21.add(var22);
      }
   }

   private int m$$ywteiHVECEZ0CwP37eHoQb0tpO8uz4gWEm9lKqYlWS66wxkNd5Zm5DZRwC0IJDhuUdh6wtlX4aLzyeQflCblVGUJJrzErozWf(ItemStack var1, int var2) {
      ItemStack var3 = var1;
      int var8;
      if (var3.isEmpty()) {
         int var4 = -1717825677;
         var8 = (Integer.reverseBytes(var4) ^ var2 - 37) + 43 << 16;
         int var5 = -1717825677;
         int var6 = (var8 | (Integer.reverseBytes(var5) ^ var2 - 37) + 43 >>> 16) ^ 1032978517;
         var8 = Integer.reverse(var6) - 37;
      } else {
         ItemStack var7 = var1;
         var8 = var7.getMaxCount();
      }

      return var8;
   }

   private int m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(GenericContainerScreenHandler var1) {
      for (int var2 = 54; var2 <= 62; var2++) {
         int var4 = var2;
         GenericContainerScreenHandler var3 = var1;
         Slot var5 = ((ScreenHandler)var3).getSlot(var4);
         ItemStack var10000 = var5.getStack();
         TagKey var7 = ItemTags.SWORDS;
         ItemStack var6 = var10000;
         if (var6.isIn(var7)) {
            return var2;
         }
      }

      for (int var12 = 54; var12 <= 62; var12++) {
         int var9 = var12;
         GenericContainerScreenHandler var8 = var1;
         Slot var10 = ((ScreenHandler)var8).getSlot(var9);
         ItemStack var11 = var10.getStack();
         if (var11.isEmpty()) {
            return var12;
         }
      }

      return 54;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         8270053545682295010L,
         -6986918690662431286L,
         -956234186323449735L,
         7287684293027635016L,
         -1420915446350689588L,
         -5352081373097606241L,
         3737077707717987011L,
         5004442866655493369L,
         -6648241899950229996L,
         -7790286530347429531L,
         6759173258506424619L,
         -6073269874188240278L,
         -5360778273051321401L,
         -1670040372856583761L,
         -5451288777955503035L,
         -6837433296923492289L,
         5114936432485746300L,
         -301267088576653326L,
         1562331076988964917L,
         3310958603327450403L,
         -3901388163565742616L,
         9134637562557479444L,
         -2423591951152110810L,
         -4530569386703387522L,
         6684566129192499755L,
         1734297671934721214L,
         7998106210513692267L,
         -6445585965086811250L,
         -7196742774923188418L,
         5084760241436958479L,
         3710373085837346254L,
         236092021023201583L,
         396488642305897510L,
         7894244099962054366L,
         838828394367788625L,
         -5120238409021948498L,
         -8447118945084645970L,
         3413247370835856473L,
         -641200455765628403L,
         -5206679234698070563L,
         -4274992393741663558L,
         -7164479770868260754L,
         3040691710788454931L,
         -7823734225953164088L,
         1997583306668592065L,
         889343400975517449L,
         -8406846669500008428L,
         -9107603431941867212L,
         -991567520773623481L,
         3767282609347981151L,
         -6154892398958845018L,
         2611247669707203833L,
         8910330582068443400L,
         -520037459994248738L,
         2044177631660549453L,
         -8384796541613120973L,
         8755466995740011829L,
         4941812805308473392L,
         7265879148323651028L
      };
      c = var0;
      Integer[] var1 = new Integer[59];
      d = var1;
      long[] var2 = new long[]{
         7019227081623773863L,
         4460088697070446240L,
         -7412884654863455075L,
         3601391500698597000L,
         -3728740094404388763L,
         2796963063248994450L,
         773974001112737220L,
         2354443489923196633L,
         8114064490039322976L,
         2222247917896489200L,
         -8230204750228488897L,
         3851372005010760208L
      };
      e = var2;
      Long[] var3 = new Long[12];
      f = var3;
      Object[] var4 = new Object[]{
         "D\u00162\n.}D\u0016%V\"r^]%H\"gY,w\u0013p!",
         "REy\u001b8.REnG4!H\u000enY44O\u007f<\u0002l~",
         boolean.class,
         "\"\b$D/g\"\b3\u0018#h8C3\u0006#}?2fRt<",
         "\u001a\u0011\u001e*)?\u001a\u0011\tv%0\u0000Z\th%%\u0007+[3ta",
         int.class,
         "^W\u000f\u001fswUX\u001eP\u0014u@S\u001e\u001b/",
         "\\&_=\u001f'W)Nrw'Y&]",
         float.class,
         "*{y,-\u0017$r>$*\fisse5\u00116g\u0007\u00176\"7\\?\u0000\"!3s-v\n0~+\u0010&\u000e!\t\u007f%\tp?\u0014Y\u0004\u0005&\r\u0017s/9*M\u000ek.2\u0015 1O204\u000f+(:\f\f=)(-72\u001cw-'7/\u000e7P\u0002\t-\u001d\u0003d<rt\u0016\u0005V\u00117u\u0002\"P'x!",
         "y\u0014E7Xew\u001d\u0002?_~:\u001cO~TL~\u0007\f(ZY~\u0001?l\u0002hc\u0000<\"\u0007M^\u0006\\\u0012\u0004|n\u0004\u001c3tcB\u0015\u0011\u0003cAC\u0000\u0002\u001bXzl!\u0013 |Lp #\u0002]m- \u0004\u001diyX7.\"}af\u0010'#xP\u007f>\f\u0012c{A\u0016S\u000ecG#%\tntd':\b\u0013\u0004",
         "Z9\u0018f!rT0_n&i\u00191\u0012/!W\u00047SB\u0002Mq\u0011e|\u0019D\u00042~e,xb2P`:_\u00070OEye\\\ruq\u000e/\u0004?rd:*`\nWq*xS$co\u0018/Ql|H\u0006[Mjtb=KR\u000epA2/r\u0011g^y-z9ex{\\f*Dc\u001c*_lD~\u0010",
         "M`,$8-M`;x4\"W+;f47PZl9b",
         "0NY\u0003/0>G\u001e\u000b(+sFSJ\u001e\u001c0d<7\u0016\u001a6o\u0003<v\u0014*\u001fA+6.4R:^\u0016i3y\u0010&\u000b\u001bi^\u001aW~%2i/\u001b!\u001e\u001fS>_t2\u0004}%\u0006\u0017*hM\u001f$\u0005\u001e<a\u001aX\tn*e\u0014_6\u001b\u0011x\u0019Yrko\u0013D)'g\r}C)>\n\u001fm\u001c'\b",
         "\u00195u%x0\u0017<2-\u007f+Z=\u007fl`6\u0005)\u000b\u001ec\u0005\u0004\u00123\tw\u0006\u0000=!\u007f_\u0017Me\u001c/[\u0006:1)\u0000%\u0018'\u0017\b\fs*$=#0\u007fj=%\";@\u0007\u0002\u0001>9a(\u0018f6\u0005Y\u001a\u001af!>g;Dc+>z)\u0004\u001e\u000e\u0000x:0*0{!16\u0018\u001d> %\u0011\u001e+qt{\u0019t\u007f\u001cY\u0006\u0017\nn&E1\u001d80)y6\u0001\u0016\u0002\u0019|\u001b\u0006\u0004=|t*F\u0014\u0018\u0019e\u001b\u001a :8f\u001e77\u00169\"6\u0000%\u0001xdn\u00033\u0001qF29\u0013\u0002\u0002!\f\u0000g.!F=\u0011\u001f\b1@\u0007%\u00026\u0006r4.#\u0016'@+'6-;&h:\u00122\u0005",
         "F\u0017zdp3H\u001e=lw(\u0005\u001fp-[1{\u001f$]/\u001ebG\u001bD]4\u001b(\u0001MX\tG5:MZ*|\u001c9AM\u0014G*8}|\nm3gG\u007f>l+\u0013Gh\u0004]6\u0005X]\u0005R\b\u001eEJ2s6e>!mq!:Hh\u0005\u0012$1|p\u000ba\u001901w1{G:l\\4N4<nS",
         "p=+!?a~4l)8z35!h\u0010{[lG\u0014:=K7N\u001f\u0006\\G4s\u00078L[\u001al<\u0001Ar\u00027./oJ\u000e=\u0016\u0000\\N?i\u001f\"jQ`T%5iX k\u001c\u0002[z7N\u000b\u0012}d4}9=OW0m\u0003?Bw3r\u001a\u000fi%-W/\f=Q*2+>w)+g!\f",
         void.class,
         "tZAs$etZV/(jn\u0011V1(\u007fi`\u0002i\u007f",
         "RJ\u0011R9m\\CVZ>v\u0011B\u001b\u001b\u001fw\u000eJO\u0007:uPH\u0006S\u0007LXDy~`gQesL\u00044wdGO&UIJ}hbRh\\nOdT\b\u007f\fZfPKjJy\u0014;oIs\u000ef:^D\u0006R\u0006phLPX\u001cHG\u0019s}\bpxbQydmTxvX\u001bT\rUGg\u0012",
         "\u0015\\]QM[\u001bU\u001aYJ@VTW\u0018aw\u000f|\u0016Po\u00027T6\u000fHs\u0017]\"Zj\fN~\u0017W]e\n\u000e\u0004H\u0011Z\u001aJ\u001bjmq6_\u0015{f{:\u000e\u0006Vf{ }\u0014VEg\u000bX'{ec=N\u001a\u0004i})[\u0018}n\u0003J^\u001bj\u0012m\fi9PCRLlDqhQ,\u00006qe",
         long.class,
         "FW5\u001aYcX_/U>bID\"\u000f\u0018d",
         "^\u0000kekQU\u000fz*\n_^\u0004~p",
         "eqG\u00022S{y]MOC{",
         "G#\u0002\u000e#~Y+\u0018AAb^6",
         "\b`#W%V\b`4\u000b)Y\u0012+4\u0015)L\u0015ZfO~\u000e",
         "P4\nB\n_^=MJ\rD\u0013<\u0000\u000b\u0006vW'C]\bcW!p\u0019PRJ sWUww&\u0013gVFG$SF&Yk5^v1{j Mn\n@E\u0001\\U.vY\u0000lw\u000fW\u0004\u0000Kh;Cq\u0017aW/[O0hV*jV\u001eCg1Ah6\u001c{1}\n\u0005F\u001b&^\u000e\u001aGfV\u0014Pu\u0000{+i^\u000b\u0011A7^T9ON\u000bYH\u0017}~\u000etO\u0005B\u001b\u0006E\u000f\u0015g~\u0017tS!E_\u0014q~6i^PYI$~\u001f\u0016\u0001J2~\u00164]p\u0012}eScIfQF4RX\u001ewV2hl\u0003Ia\u0000[g\"i@2Dn7R\\T\u0007s\u0013Mb",
         "7~0sC[7~'/OT-5'1OA*D}n\u001d\u0003",
         "*I3~HY!F\"1/A%Z$}\nP",
         "g(Ez:\u0012y _5Y\u0006}mvu`\u0015t",
         "6}\u0014!}d(u\u000en\u001ep,",
         "{,9\r0#{,.Q<,ag.O<9f\u0016t\u0011er",
         "L,\u0015C\u0019H@w\u0007P%RP1\u0006\\BK0E9_go\u0006@:s\u001f\n%G\u0003D{F%q\u0003lzX\u0016q o[\u000b\u0010W\u001ddog\u0007}G|]\\\u0013S\u0013IYI>}\u0019T\u0018M:aA\u0016X\r\u0000EFr]z\u0004fFbaL\u0016a\u0019@K}8t!\u0017`fA\"\u0011VHY\rP.-\u0015P\u001e$\u0000I^S\u000em|\u0014@SCaDDH\\\u0012\u001d",
         "\u0002I.pt_\u0001Jsv\u001eUX\\NfzIS ,3rNYOj2.\f>",
         "hGbTzOeRn\u001c\u0002WkK`mm\u000f|\u0005|\u0010}^o\u000b\u001c",
         "PE^ecO_X\u0000h\nE\u0015\u000eb,id|sL\rCfD[l1Dm]\u0013D(Q\u001fbc\u0006%f\u001f\u0002L_%ULh|N95{i_~2lo]O\f84_pI\f\u000fPF\u007fYV<2I[Al$Q\u0018]cp'hZ`RMjpG[yX\u000ffQ[\u0019\u000492pd_[U6\u001cUX[:p\u001d\t\u001a<j3CXC\u00073pQY\"",
         "(\bu`o}*Jb`\u0010k$\u0016\u000ed.xv\u001ast\u007fkxz7nt=4Bgf{lH",
         "\u00189\u0007IJ\u0007Z7]\u001e:\u0006C%,\u0010F\u001cy>(\u0015]\u000eYYZMV\u001dB6\u001cL\n_%d\u0005\u0010_\u0017T$\u0019\u001fXg",
         "i~?yg\t~(`\u0003a\ni!>oSX$}f\u00038[y;>l~Z%yY",
         "e\u000f[\u007fFFe\u001a\u00150>\u001awL;@o\u0014\t]\u0001\\X\u001e;\u0003\u000e`_\u0002\u00151>er\u0005\u0007\u000e[mCE\u0017+>|r\u0019#\t\u001f\u007fw44%\u001e;_\u0003&2_}\u0007\u000002V_[:\u00101%8e\u0003d\u001d\u0006_T\u0012\u001c;\u0016Yn&\u0001\u0005!k]- %\u0000YB$5\u001e\u001c?\u00019\u0011\u0001\"\u0000\u0005@kQZfFB0\u0005g?\u0007\u001c:\u0001\\fD\u000e;`\u000ekN\u0018!X\fl[\u0002[",
         ">X\u0006\r\u0006\u007f<_\u0013\u0017|\"{\u001f$:<\u001c\nH\fW8\u0003-\r$\u000e%\u001d1\f+&.\u000e)\b\b\n.6\u001eHN%>{\u001bB9\u0001\u00128\u0018B\u001a2\u0001\u0003ga/8.\u0001g}M4L\u0006\u000f\bM \u000e9fP=:3\u001b\u000eXL8\u0006\u0001\u0007R\u001d\u0012\r\u0015\u0018_\u001a\u00159?>J\u0014\u0012:\t3V'j@{;I\u0011\u0005\u0006zg\u000bv",
         "f\u001c\u001b\u0014mqfO\b\u001c\u0007\u001bO\r&.f\"d\u0016J%:pu5(;8\u0010R\u0012\u0013\u0004bq65\u0010\rvqR5M\u001fN\u0012z+'Bx\u0010B8\u001e\u0014z-IK\u001dCI$E\u00128\u0005K3R\u001a*#_2T%F5C,KJ\u0015\u0005u'76\u0010\"W\u000feL&$G\"A2\u0007FG9k97\u007fir1\u0012\t\u001d;2h\nwC;%q\u0012\u0018\u0005:y3u",
         "H\nbECFH\u001f,\n;\u001aZI\u0015Xv\r0!\u0001}\u0006!7\u0004\u0000FF\u00040\u0019\u0007aR0L=>D\u0003#J+\u0015X\u0003\u001c?\u0006\u0014{q\u0012LX\"\u0003T3,\u0018\u000eCX\u000e\u0018Z\u0017s[57]1yF\u001d6\u00150z^C35=\\z9M\u000fg_c\u00062\u0001\u001fyB>G4dAA9\u001c4o:\u0007C\u001a\u001f9UABF]^Q\u0003C\u0018Z:Z\n\u0007\te",
         "q\u0013\u0017\u0019aa.[HF\u0003d?\u0007UYbe\u007flMOA\u007fVgh_gq\u007fahLZFA\u001b\u0011rICjyfHo_kjK\u0012=]_`K\\xAnu`lM0IOrgOZ)ug|asKHwAN<kKh\u001eQfoiB\u001bOZmobsCKUVmrinqAE\"\u007f>uQOLhh*+\u0015Gg>o\u0013EOho\u0013",
         "dNSc\b}s\u0018\f\u0019\u000e~d\u0011Ru<.(O\u0004%kqa\u0013\b'\u0013a#LS\u0019\u0004-bOUd\u0014|qA5",
         "z+?\u0001>3(+9\u001bE*e$>\u00139,cI*\u0006;ra7'\u00137:\u0019",
         "Z\u0013D1X\bY\u0010\u001972\u0019\u000b\u0004\u00174I\u000efFF\"H\u0004\t\u0000G~\ncZF\u00164U\f\u001cGJv2",
         "]#\u0015nh#JuJ\u0014n ]|\u0014x\\r\u0010\"K\u00142(E#\u000f,b Jrs",
         "\u0012\u00074`\u000fI\u001bX=}bF\u001bJ\fh\u0013)\u0019\b5;\u0002T\tY&5b",
         "z>V)|\u0002x|A)\u0003\u001cf!W+\u007f\u001a`LC>}Db2N+q\f\u001a",
         "NHV)l\u0011DO\u0013;\u0000\u0011HMO>l#\u001e\b\u0012e0tDS\u0014;:\u001fYIH%\u0000",
         "55=\\!rlv/]@,& #\u00038\"a~%\u0007p\tv^:~''pv\u000fz\u0002\fzA\u0005\u0002\u001d\u001bRj7R\u0006\bSP`Y \u00127Q?]&\u000bo=n[*\"6G\u0014]\u0003uE]fG\u0010\u000bjO4L0ufE\u001ed\u0012)rR=\f1yEK`l,\u0014Lo\u0006m+pAo.=|ufv9R:t:4^Y0t7j&E)3z\f",
         "(\t%>}O5\u0002}a\u0000\u0015hB\u007fiB\u0014;6>\u0016mH5\u000ey\u0018D\t-?+3B\u0002u\u00136 kJ'T\u001e#M(\u007f\u001c\ti?\u000e>\r-7R?\u0003\u0011}!l@?.&`L1t\u001f6#KM\u001c-#\u001c9M\u0016V9#~?:\u00138\u001a0>\u0019\u0005\u0006*i\r#.xi@1\u001f_\u001bX<L(\u0014!7zMtVF38L*Q\"81\b;n",
         ":$\bA+Ny&S\u0015\u0016MlgX\u0017z\u007f8$\u0003@&(='T\nqG{&\bH\u0016",
         "@:fy[\u000bA;m,5\tH)k'Y;\u0018d4y\tlF7p;N\u0014\u00147v!5",
         "\u00114\t8n\u001d\u00127T>\u0004\f@#Z=\u007f\u001bg,K*\u007fv\u0011a[=c\u0019W`\u0007\u007f\u0004J\u00111M k\f\u0010m\u000fG",
         "s\u001a5\u000bJ\u001b~U*\u001e8Bn\b-,\u007fu\u0006{\u0000\u001fCh|\u001bj\u0003R\u00189y\u0011\u0003\u0004~\"\u001e)\u0012xn\u001b\u001a:\u0000rD=E*=yN,}\u000f:cx:\u001f\u0017$[n\u001b@\u0011Qzv\u000fO\u0017\u000f{x\u001aD\u001f'|W}D\u000e\u000bdn>H\u001eQh\u001d\u0010})\u001e{l(O\u001eQE\u001a\u0010u\u000e`\u0004\u001b.^7\u000fB\u001ar\u001cP\\\u0004K8C?\u001a\u0005\u0017z$i\u0005\\\u0018>\u001c9\rSIB",
         ".Sz9\u007f\u001dx[|WwI8Q{;E\u001bz\u000e#Wn\u001b\"K\u007f9yM}1",
         "\tM>c~B\tXp,\u0006\u001e\u001b\u000e^\\W\u0010e\u001fd@`\u001aWAk|g\u0006ys[yJ\u0001kL>q{A{i[`J\u001dOKzcO0Xg{'g\u0007Jp:a?\u0004\\p3Cc>|s@$]\u0007\b_cCl\u0016pysEV\"mGDwe)LgeEz Y\\y#9=}CG\u001c=D\u0007\u0013?z~F\\G\u0002 :\u0017MEmf;K\u000f\"",
         "\u000687y\u0000h\u0002`\"v\u007fc\u001aj#\u007f\u0003e\u001c\u00077j\u0001;\u001ey:\u007f\rsf",
         "'\u000e\u0005@&\u0001%\t\u0010Z\\\\bI.I2wu\u000f0V\u000es4\u001c\u0011\u0018\u000ex49<fc{\u0003\"7l\u0002y\u0001/(I\u0010x\u0011Y.I\u0005\u007f\u0017=\u0010\\-\u00063'\u0018z`i\t\u001b<c:p>\u001bEdf\u007f\u0003\b\u0019c\u0000S%\u001d\bX%K\u0003\u0001\u000e[3\u0002%4(~!g\nZ\u0011\u0019\u0017k\u0005[\u001b'aZ/\u0000\u0005V!F \u0007u",
         "\u0014X\u001aFzT\u0012X\u001b\u001d\u0011URI\u0017L{\u000e1\u001e:EXS\u0004\u0005:Dnj3\u001aH\\Uz\u0007*:\u007fmh\u0012)\u0016Y!h\u0012\f\u0017W+T\u001aU\u0004wK\b0<&xVl\"\u001e\u001dKkTG\b\u0014`@v\u0007\t\u001agMj@Z\u0015\u001baO./6}^\t\u001d\u0005\u001cH,\u0001.\u0001'oWy%\t\u0010%-\f\u0012\u001f\u001eJk\rN]y\u001ctTA\u0019AL|[\u0010e",
         " \u0000iR\u0014R7V6(\u0012Q _hD \u0003m\u00063(K\u00000EhG\r\u0001l\u0007\u000f",
         "=?95Wl=*wz/0/|Y\n~>Qmc\u0016I4c3l*N(M\u0001\\/c/_>9'RoO\u001b\\6c3{9}5f\u001el\u0015|qN)~\u0002=7\u0016*h\u00024\u0015J\u0010H\u0001Grt)<-d\u0015E8D\u000bt\u0013\u007f\fY5C!L\u0007x\u0015b\u0013S\u000em.~u\u0010\u0013I1@JSje*f$D<:P:sL4bkc0^5\u0003mf+J%r-z$MU",
         "!;;V$I<!gH\u001eG-%`Sru}e;\u0004\u001e\u001e|5zSqX}i84b\u001d&#cZuKyY",
         "P/\u000ed]&V/\u000f?6'\u0016>\"NPz`Q\">j%PI\u0000iT;aQ?~v!~n\u001dN|%ZB\u0017kS2Vp0GD\u001f_l!D],tuRDY>{M'c\u000f\u0007\u0002i0^{,gx\n6d\u0003].\u001fU\t/eK#fp#\nnVzF\u0006{}\u0007y\b.bP\u001c\u0007\n~Vh\nhL\u007f\n*m>S&\u0005nUn[)T\u0012",
         "\u007fV573#rC9\u007fK=xQ\rc;!\u0011\u0013.jt!)C&e%]",
         "PZBF1'Z]\u0007T]'V_[Q1\u0015\u0004\u0018\u0007\b])\u0003\u001fU\t9\"\n[D6",
         "Q'W\u001e?>Xx^\u0003R1Xjr\u00126#X\u0016CE(`UkS\u0014;n5",
         "V/jaE\u0015V:$.=IDl'aAA\t\u0000\bSva:x\u001dae\u0017W-\u0016ydFP<.Y\rQ\u001a|9ApIY$\u0015glH7\u001bh B\\\u000b\u0006:#oIU\f\u0004DBgP\u0001\u0014R]Q5,6 BP\f\u0010jwy^\u0019-\u000fpYg\u0002$\bQ`n*:$SGK\u001a\u001f8\u001eA\u0013\u000e:5pVEQ@j\"QV\u000f/,#\r\u0014h|jrGK\u0007:k.\u0005,",
         "\u00017\u0003\u0018b\u007f\rl\u0011\u000b^e\u001d*\u0010\u00079|}^/\u0004\u001cXK[,(d=h\\\u0015\u001f\u0000qhj\u00157\u0001o[j64 <]L\u000b?\u0014PJfQ'&k^H\u0005\u0012\"~sf\u000f\u000fczwzWM#:M^P)&MI}P9\u001a{[z\u000f\u001b0Juo7L\u001bQ\f9\u0007\r3n@K8vb<]|\r\u0019$=\u0001>jJblKa\u0005\fc0\t\u0006\u0001Nbn\u000eb\nG&\u007f1",
         "D$\u0013R\u0015BX=T\u001fsWF(T\u001e(W\\TNP\u001dU_>J\b\bZ ",
         "s\u0002]\u0000qndT\u0002zwms]\\\u0016E;6\u0000\u0004A\u0012:0\u0001\n\u0013)kc[^z+ek\u0002GB{mdS;",
         "|&\"`L\u0019p}0sp\u0003`;\u0000G*\u0004\"o'Q\u0011\n2S1S5)+R7g\u001e\u000brx\u00011A\u0005 z9Q\u001b\u001fugu~\u001a\u000f7,&~/\u0004\u000fE&P\u0001\"wLqv<$\"y31 $\n/\u000bE!_\bP$S1!v[2\\\f\u0006uq/l-!+|wH9\n*tv\u000eLZ m,a\n[|/K2L\n6p$tMVt\u0017 6L\bss+?\b\u0019L",
         "\n-vU\u001a?I/-\u0001'<\\n&\u0003K\u000e\u000e,\u007f]'e\r~<\u0003H#\f\"~dM;W|+]\u001b3Q\u0012"
      };
      i = var4;
      String[] var5 = new String[76];
      var5[2] = "java/lang/Boolean";
      var5[5] = "java/lang/Integer";
      var5[8] = "java/lang/Float";
      var5[17] = "java/lang/Void";
      var5[21] = "java/lang/Long";
      j = var5;
   }

   record MioType1487(int a, float b) {
   }
}

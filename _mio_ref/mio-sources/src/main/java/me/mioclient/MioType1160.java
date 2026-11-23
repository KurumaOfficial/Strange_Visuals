package me.mioclient;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Queue;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.EnderChestBlockEntity;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.ComponentHolder;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.Entity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class MioType1160 extends MioType0246 {
   private final List m$$nsao3gsVjcJJ8bDeUzEJCHJd7BhHty7RRIx1RSecHxAREoi8tj2m94cLTvF0MqoH4ZPFclAkADtnmluSIROJsa3yWpul7tagi = new ArrayList();
   private final Queue m$$TTNZkZaMU1WTRyR1GI0GDj8Jv2YschuuCjxmCAZish8GbzljtYeFahqOahp8TdMZDZUNPOHkZsxIzGPYai2DsuaHnechfzJfk = new ArrayDeque();
   private boolean m$$47aCwVYWtJlPaSJLQOs3vo5RlcrQLCAne0LYmj06Lr95dfcVV5KKq4V0zVcllE5jxfgKyTs24B3HD8AbF1pM7K5p5Nw41C2sI;
   private boolean m$$pCoFWXbkd5VjvLgWDP3lHGiUzQmRN38tisjp7bEyQqHRGVoAe0kocLmrtt5yONfJeUYvzIjhHj8otQpEkv3gJUh7k3ulNc7Br;
   private boolean m$$6wBLMxIedwf99EK6H4AuINp7g10aM7BxeLfsUHeLKCpCWLhQNrLFDIJfEfmjtXr2NFzUVxfrNSi64mKrCfuvoLFpxPMuFvcfh;
   private boolean m$$MKAQWOENE95AsaasN9bAP8DydToHyuzQbh0EGmXQ4HwrsKUnatGUrYU9RZ3EzhLKYGzjE6bn0fDItzCJVhYNsKMZIkCF7Va1V;
   private boolean m$$l7F6mlho2ZF6MddwI8UUZuijDgozBMFB93lTzzpogl4KhvAT0HDSgELoLodXBgog7z7TExU2whBGc2008zNgpkCkjVUcDAY2E;
   private static int protectionSeed = 1795971136;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] i;
   private static final String[] j;

   public MioType1160(ChestStealerModule var1) {
      super(var1);
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(int var1, ItemStack var2) {
      Screen var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen;
      if (!MioType1253.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var5)) {
         if (var1 == m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.playerScreenHandler.syncId) {
            List var6 = this.m$$nsao3gsVjcJJ8bDeUzEJCHJd7BhHty7RRIx1RSecHxAREoi8tj2m94cLTvF0MqoH4ZPFclAkADtnmluSIROJsa3yWpul7tagi;
            Iterator var3 = var6.iterator();

            while (true) {
               Iterator var7 = var3;
               if (!var7.hasNext()) {
                  return;
               }

               Iterator var8 = var3;
               MioType1160.MioType1161 var4 = (MioType1160.MioType1161)var8.next();
               ItemStack var10 = var2;
               MioType1160.MioType1161 var9 = var4;
               if (var9.m$$4o9Fu4gBowLJhKKWTeJo2GJ4uke6u8omIBSJKgnESYuxNywydEbI5mjFuhiFCVcszRcqOX9ViHQG9mG9ULgtePBPj6LfwAPAq(var10)) {
                  this.m$$47aCwVYWtJlPaSJLQOs3vo5RlcrQLCAne0LYmj06Lr95dfcVV5KKq4V0zVcllE5jxfgKyTs24B3HD8AbF1pM7K5p5Nw41C2sI = true;
               }
            }
         }
      }
   }

   public void m$$JTFgqfKjgO3HVnF0WYluJLdvcQo80puAHndGm5zABLa9NkALiwZNOROS6cIDBNaXfWshPuRBKFMqPMNorWrl9kQPkssNUSuJd(int var1) {
      if (this.m$$47aCwVYWtJlPaSJLQOs3vo5RlcrQLCAne0LYmj06Lr95dfcVV5KKq4V0zVcllE5jxfgKyTs24B3HD8AbF1pM7K5p5Nw41C2sI) {
         int var6 = ((-1500411106 + var1 >>> 15 | -1500411106 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
         MioType1160 var5 = this;
         BlockPos var2 = var5.m$$WHudDYaraxgtmzkvWE9MNbndvOkx2zrqGyOG65YOpVmv2p0JamPARSYIr7FGsizV1C78ZBg5fCu087PQlUJZup5dW9hQcZKE9(var6);
         if (var2 != null) {
            Direction var8 = Direction.UP;
            BlockPos var7 = var2;
            List var9 = MioType1431.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var7, var8);
            Direction var3 = (Direction)var9.getFirst();
            BlockPos var10 = var2;
            Vec3d var10002 = var10.toCenterPos();
            double var13 = MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2;
            Direction var12 = var3;
            Vec3d var11 = var10002;
            BlockHitResult var4 = new BlockHitResult(var11.offset(var12, var13), var3, var2, false);
            ClientPlayerEntity var15 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            var15.closeHandledScreen();
            BlockHitResult var17 = var4;
            Hand var16 = Hand.MAIN_HAND;
            MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var16, var17);
            MioEnum0366 var20 = MioEnum0366.INTERACT;
            Hand var19 = Hand.MAIN_HAND;
            MioType0038 var18 = MioClient.m$$WJo1vFFRvBQTIDoD76lwq8JRi5CHAWFdHVJvIvHeGOKP5Yfm4h4pNyd27yRnYaVNWBEE3Eqo5LqmVdrtouUBe65tMLW7j0WMQ;
            var18.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var19, var20);
            MioType0626 var10000 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
            int var22 = 2673149 - (-1795971137 | var1) ^ var1 >>> 1;
            BlockPos var21 = var2;
            float[] var10001 = MioType0626.m$$uDOZLWXwsG672kb7sUIk4Qh2qzHAQ6bhBkwirUIafQWRSWp3OLkAQlI9JYEcOgKWPhGOLx7hVcTAtdF9X2ZQqvKCbcF9u5ZYV(var21, var22);
            int var25 = (
                  (((127233263 ^ protectionSeed + var1) >>> 7 | (127233263 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
                     | (((127233263 ^ protectionSeed + var1) >>> 7 | (127233263 ^ protectionSeed + var1) << 25) ^ var1) << 29
               )
               ^ protectionSeed;
            float[] var24 = var10001;
            MioType0626 var23 = var10000;
            var23.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var24, var25);
         }

         this.m$$47aCwVYWtJlPaSJLQOs3vo5RlcrQLCAne0LYmj06Lr95dfcVV5KKq4V0zVcllE5jxfgKyTs24B3HD8AbF1pM7K5p5Nw41C2sI = false;
      }
   }

   private BlockPos m$$WHudDYaraxgtmzkvWE9MNbndvOkx2zrqGyOG65YOpVmv2p0JamPARSYIr7FGsizV1C78ZBg5fCu087PQlUJZup5dW9hQcZKE9(int var1) {
      int var12 = ((-1853110099 + var1 >>> 5 | -1853110099 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
      ChestStealerModule var11 = this.m$$ZqA3guu8zIi57EOnnUorvvHtIkCwlLzCc8oMY3hTb7pYo7UENvdj4XW77OnLS9UsGf6O9KIpZMnBDoGkJtrhtDLx2GoxQtaCH;
      BlockPos var2 = var11.m$$wstEl2dIaFdU5wlpuQnBJBATBoShKtHGBssnHe0747zLQ5VgGu16hf2nuSLyknWsfAE2DNRpCNUxo2feCMKDlHTYbJcjcFF6m(var12);
      if (var2 != null) {
         int var15 = ((1366109788 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (1366109788 - (protectionSeed ^ var1) ^ var1 + 31) << 19) ^ 1795971153;
         BlockPos var14 = var2;
         MioType1160 var13 = this;
         if (var13.m$$GkrXQAJUNOh4WbrpColdAXYN22EqU4vSNzmVUeLXYYfg0KL7BejLlxWTN3bfOKlokpHk3EzQJKySC1CijaKh1oTL8LvA80WLF(var14, var15)) {
            BlockPos var17 = var2;
            ClientWorld var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            BlockState var10000 = ((World)var16).getBlockState(var17);
            Block var19 = Blocks.ENDER_CHEST;
            BlockState var18 = var10000;
            if (((AbstractBlockState)var18).isOf(var19)) {
               return var2;
            }
         }
      }

      BlockPos var3 = null;
      long var20 = 9218868437227405311L;
      double var4 = Double.MAX_VALUE;
      int var23 = ((1411473246 + (protectionSeed ^ var1) ^ 37) >>> 10 | (1411473246 + (protectionSeed ^ var1) ^ 37) << 22) - (var1 << 20) ^ 13702;
      MioType0406 var22 = MioClient.m$$FJxmcmkBHpodLdRLCa4VqVbos8mkceZMCATI7nANyaBhe0eiwx8qWP69CybjbkUqevo1gzz1x5Ex01RQ4npWc4ONc1iRWER7b;
      List var24 = var22.m$$4ABRMzXKitflrqG0VngWmqpA4tDvIUy7It76vOabngpShTSTU67u0xFDfMCHtq5DMX6Pwi1KJoc98fYPfDJGq4uuboAyJwkFE(var23);
      Iterator var6 = var24.iterator();

      while (true) {
         Iterator var25 = var6;
         if (!var25.hasNext()) {
            return var3;
         }

         Iterator var26 = var6;
         BlockEntity var7 = (BlockEntity)var26.next();
         if (var7 instanceof EnderChestBlockEntity) {
            BlockEntity var27 = var7;
            BlockPos var8 = var27.getPos();
            ClientPlayerEntity var28 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            Vec3d var34 = ((Entity)var28).getEyePos();
            BlockPos var29 = var8;
            Vec3d var31 = var29.toCenterPos();
            Vec3d var30 = var34;
            double var9 = var30.distanceTo(var31);
            long var32 = 4617315517961601024L;
            if (var9 <= 5.0 && var9 < var4) {
               var4 = var9;
               var3 = var8;
            }
         }
      }
   }

   private boolean m$$GkrXQAJUNOh4WbrpColdAXYN22EqU4vSNzmVUeLXYYfg0KL7BejLlxWTN3bfOKlokpHk3EzQJKySC1CijaKh1oTL8LvA80WLF(BlockPos var1, int var2) {
      ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var10000 = ((Entity)var3).getEyePos();
      BlockPos var4 = var1;
      Vec3d var6 = var4.toCenterPos();
      Vec3d var5 = var10000;
      double var9 = var5.distanceTo(var6);
      long var7 = 4617315517961601024L;
      return var9 <= 5.0;
   }

   public void m$$rmBLq7eyXsXWavBkQiR4fkmpyIRsjCarJSU8gw9GR1vh2BP82ckWWWNOkXyMP7c7ugVEmL7OY11K7yOyoeJaYaoA43sSlF0zL(int var1) {
      this.m$$MKAQWOENE95AsaasN9bAP8DydToHyuzQbh0EGmXQ4HwrsKUnatGUrYU9RZ3EzhLKYGzjE6bn0fDItzCJVhYNsKMZIkCF7Va1V = false;
      Screen var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen;
      if (!MioType1253.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var6)) {
         this.m$$l7F6mlho2ZF6MddwI8UUZuijDgozBMFB93lTzzpogl4KhvAT0HDSgELoLodXBgog7z7TExU2whBGc2008zNgpkCkjVUcDAY2E = true;

         while (true) {
            Queue var7 = this.m$$TTNZkZaMU1WTRyR1GI0GDj8Jv2YschuuCjxmCAZish8GbzljtYeFahqOahp8TdMZDZUNPOHkZsxIzGPYai2DsuaHnechfzJfk;
            if (var7.isEmpty()) {
               return;
            }

            List var32 = this.m$$nsao3gsVjcJJ8bDeUzEJCHJd7BhHty7RRIx1RSecHxAREoi8tj2m94cLTvF0MqoH4ZPFclAkADtnmluSIROJsa3yWpul7tagi;
            Queue var8 = this.m$$TTNZkZaMU1WTRyR1GI0GDj8Jv2YschuuCjxmCAZish8GbzljtYeFahqOahp8TdMZDZUNPOHkZsxIzGPYai2DsuaHnechfzJfk;
            MioType1160.MioType1161 var10 = (MioType1160.MioType1161)var8.poll();
            List var9 = var32;
            var9.add(var10);
         }
      } else {
         List var11 = this.m$$nsao3gsVjcJJ8bDeUzEJCHJd7BhHty7RRIx1RSecHxAREoi8tj2m94cLTvF0MqoH4ZPFclAkADtnmluSIROJsa3yWpul7tagi;
         if (!var11.isEmpty() && this.m$$l7F6mlho2ZF6MddwI8UUZuijDgozBMFB93lTzzpogl4KhvAT0HDSgELoLodXBgog7z7TExU2whBGc2008zNgpkCkjVUcDAY2E) {
            int var13 = (int)(914793012L ^ var1 >>> 8);
            ChestStealerModule var12 = this.m$$ZqA3guu8zIi57EOnnUorvvHtIkCwlLzCc8oMY3hTb7pYo7UENvdj4XW77OnLS9UsGf6O9KIpZMnBDoGkJtrhtDLx2GoxQtaCH;
            if (var12.m$$GAn0RKG1TobSefjqSKZqHkLtxABohXrdmxdjUHzUmvDKcfFo7KgtIWBl1M0sUQEfUbo9ZIo4zZ7eWQFiNi8t3uxLIgbv6dPJy(var13)) {
               if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.currentScreenHandler instanceof GenericContainerScreenHandler var2
                  )
                {
                  GenericContainerScreenHandler var14 = var2;
                  if (var14.getRows() == ((16777216 + (var1 & 3) ^ 0) - (var1 & 65536) ^ 16777216)) {
                     int var17 = (653692285 + (var1 & 3) ^ 0) - (var1 & 65536) ^ 16777216;
                     byte var16 = 1;
                     MioType0948 var15 = MioClient.m$$4Qdsuca4hnM7NambPA6kfZdU4UfRfMCBOnFwQJn5rRbIAkE852xRDpcm0fSroCQF2kfV0cQeRQQD0ToLpa1fYY02LJpsG6VE7;
                     if (!var15.m$$uDOZLWXwsG672kb7sUIk4Qh2qzHAQ6bhBkwirUIafQWRSWp3OLkAQlI9JYEcOgKWPhGOLx7hVcTAtdF9X2ZQqvKCbcF9u5ZYV(var16, var17)) {
                        this.m$$6wBLMxIedwf99EK6H4AuINp7g10aM7BxeLfsUHeLKCpCWLhQNrLFDIJfEfmjtXr2NFzUVxfrNSi64mKrCfuvoLFpxPMuFvcfh = true;
                        List var18 = this.m$$nsao3gsVjcJJ8bDeUzEJCHJd7BhHty7RRIx1RSecHxAREoi8tj2m94cLTvF0MqoH4ZPFclAkADtnmluSIROJsa3yWpul7tagi;
                        Iterator var31 = var18.iterator();

                        while (true) {
                           Iterator var19 = var31;
                           if (!var19.hasNext()) {
                              this.m$$6wBLMxIedwf99EK6H4AuINp7g10aM7BxeLfsUHeLKCpCWLhQNrLFDIJfEfmjtXr2NFzUVxfrNSi64mKrCfuvoLFpxPMuFvcfh = false;
                              List var30 = this.m$$nsao3gsVjcJJ8bDeUzEJCHJd7BhHty7RRIx1RSecHxAREoi8tj2m94cLTvF0MqoH4ZPFclAkADtnmluSIROJsa3yWpul7tagi;
                              var30.clear();
                              return;
                           }

                           Iterator var20 = var31;
                           MioType1160.MioType1161 var4 = (MioType1160.MioType1161)var20.next();
                           MioType1160.MioType1161 var22 = var4;
                           MioType1160 var21 = this;
                           int var5 = var21.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var22);
                           if (var5 != -1) {
                              if (var5 >= (1639427586 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1)
                                 && var5
                                    <= (
                                          (1649996928 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1)
                                             ^ protectionSeed
                                       )
                                       - ((protectionSeed ^ var1) & 0xFF)) {
                                 MioType1160.MioType1161 var23 = var4;
                                 int var10000 = var23.c();
                                 int var25 = var5 - ((1548217746 ^ var1 >>> 4) - 1406050044 ^ protectionSeed & var1);
                                 int var24 = var10000;
                                 MioType1253.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var24, var25);
                              } else {
                                 MioType1160.MioType1161 var26 = var4;
                                 int var10001 = var26.c();
                                 int var29 = (
                                       (((39856488 ^ protectionSeed + var1) >>> 7 | (39856488 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
                                          | (((39856488 ^ protectionSeed + var1) >>> 7 | (39856488 ^ protectionSeed + var1) << 25) ^ var1) << 29
                                    )
                                    ^ protectionSeed;
                                 int var28 = var10001;
                                 int var27 = var5;
                                 MioType1253.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
                                    var27, var28, var29
                                 );
                              }

                              this.m$$MKAQWOENE95AsaasN9bAP8DydToHyuzQbh0EGmXQ4HwrsKUnatGUrYU9RZ3EzhLKYGzjE6bn0fDItzCJVhYNsKMZIkCF7Va1V = true;
                              this.m$$l7F6mlho2ZF6MddwI8UUZuijDgozBMFB93lTzzpogl4KhvAT0HDSgELoLodXBgog7z7TExU2whBGc2008zNgpkCkjVUcDAY2E = false;
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0550 var1) {
      Screen var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen;
      if (MioType1253.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var4)
         && !this.m$$6wBLMxIedwf99EK6H4AuINp7g10aM7BxeLfsUHeLKCpCWLhQNrLFDIJfEfmjtXr2NFzUVxfrNSi64mKrCfuvoLFpxPMuFvcfh) {
         ScreenHandler var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.currentScreenHandler;
         MioType0550 var5 = var1;
         int var7 = var5.m$$2I6Go5CDYTvXnsaP6FqOytoEz2o21h1PN0TeHdZHh96k0iLG9QSp1t3vFQRUrf4TlgpJbgm9bo20HpM400rxXARkclUil4y4g();
         ScreenHandler var6 = var10000;
         Slot var2 = var6.getSlot(var7);
         Slot var8 = var2;
         ItemStack var9 = var8.getStack();
         Item var10002 = var9.getItem();
         Slot var10 = var2;
         ItemStack var10003 = var10.getStack();
         ComponentType var12 = DataComponentTypes.CUSTOM_NAME;
         ItemStack var11 = var10003;
         Text var34 = (Text)((ComponentHolder)var11).get(var12);
         MioType0550 var13 = var1;
         MioType1160.MioType1161 var3 = new MioType1160.MioType1161(
            var10002, var34, var13.m$$2I6Go5CDYTvXnsaP6FqOytoEz2o21h1PN0TeHdZHh96k0iLG9QSp1t3vFQRUrf4TlgpJbgm9bo20HpM400rxXARkclUil4y4g()
         );
         MioType0550 var14 = var1;
         int var10001 = var14.m$$2I6Go5CDYTvXnsaP6FqOytoEz2o21h1PN0TeHdZHh96k0iLG9QSp1t3vFQRUrf4TlgpJbgm9bo20HpM400rxXARkclUil4y4g();
         int var17 = 2137370745;
         int var16 = var10001;
         MioType1160 var15 = this;
         if (var15.m$$3vCpSJ0Z0jaAvC5h8u548Sr2CDZKKEtoSTqwuGmjZqmdFwHBrfrvpOi7arVnpyn9Pizuux1YowLFgx3tQBBw6CcTLQylhkSgi(var16, var17)) {
            Slot var18 = var2;
            ItemStack var33 = var18.getStack();
            TagKey var20 = ItemTags.SHULKER_BOXES;
            ItemStack var19 = var33;
            if (var19.isIn(var20)) {
               MioType0550 var21 = var1;
               if (var21.m$$j3i0SSQB7pEsvDGkCxVf9Fgj8yJG4wZxVBsvmyqC4JHtaHYebSPwfoHbiCJMZsyQw21HO16zCQAdwxk7FNvabdC43GbYtQcYz() == SlotActionType.SWAP) {
                  MioType0550 var22 = var1;
                  if (var22.m$$M5zFHW0RWOwfDLn59iOGO4BYxUC7ndO3x5pgdg9mDHMDhcBqP2HnsqzfeU4h7JBwWfhZ3aO2TC5caCEmMuDCN9jnHlvIQHVkE() < 9) {
                     MioType1160.MioType1161 var24 = var3;
                     Queue var23 = this.m$$TTNZkZaMU1WTRyR1GI0GDj8Jv2YschuuCjxmCAZish8GbzljtYeFahqOahp8TdMZDZUNPOHkZsxIzGPYai2DsuaHnechfzJfk;
                     var23.add(var24);
                  }
               }

               MioType0550 var25 = var1;
               if (var25.m$$j3i0SSQB7pEsvDGkCxVf9Fgj8yJG4wZxVBsvmyqC4JHtaHYebSPwfoHbiCJMZsyQw21HO16zCQAdwxk7FNvabdC43GbYtQcYz() == SlotActionType.QUICK_MOVE) {
                  MioType1160.MioType1161 var27 = var3;
                  Queue var26 = this.m$$TTNZkZaMU1WTRyR1GI0GDj8Jv2YschuuCjxmCAZish8GbzljtYeFahqOahp8TdMZDZUNPOHkZsxIzGPYai2DsuaHnechfzJfk;
                  var26.add(var27);
               }

               MioType0550 var28 = var1;
               if (var28.m$$j3i0SSQB7pEsvDGkCxVf9Fgj8yJG4wZxVBsvmyqC4JHtaHYebSPwfoHbiCJMZsyQw21HO16zCQAdwxk7FNvabdC43GbYtQcYz() == SlotActionType.PICKUP) {
                  if (this.m$$pCoFWXbkd5VjvLgWDP3lHGiUzQmRN38tisjp7bEyQqHRGVoAe0kocLmrtt5yONfJeUYvzIjhHj8otQpEkv3gJUh7k3ulNc7Br) {
                     MioType1160.MioType1161 var30 = var3;
                     Queue var29 = this.m$$TTNZkZaMU1WTRyR1GI0GDj8Jv2YschuuCjxmCAZish8GbzljtYeFahqOahp8TdMZDZUNPOHkZsxIzGPYai2DsuaHnechfzJfk;
                     var29.add(var30);
                  } else {
                     Queue var31 = this.m$$TTNZkZaMU1WTRyR1GI0GDj8Jv2YschuuCjxmCAZish8GbzljtYeFahqOahp8TdMZDZUNPOHkZsxIzGPYai2DsuaHnechfzJfk;
                     var31.poll();
                  }

                  this.m$$pCoFWXbkd5VjvLgWDP3lHGiUzQmRN38tisjp7bEyQqHRGVoAe0kocLmrtt5yONfJeUYvzIjhHj8otQpEkv3gJUh7k3ulNc7Br = false;
               }

               return;
            }
         }

         if (this.m$$pCoFWXbkd5VjvLgWDP3lHGiUzQmRN38tisjp7bEyQqHRGVoAe0kocLmrtt5yONfJeUYvzIjhHj8otQpEkv3gJUh7k3ulNc7Br) {
            MioType0550 var32 = var1;
            if (var32.m$$j3i0SSQB7pEsvDGkCxVf9Fgj8yJG4wZxVBsvmyqC4JHtaHYebSPwfoHbiCJMZsyQw21HO16zCQAdwxk7FNvabdC43GbYtQcYz() == SlotActionType.PICKUP) {
               this.m$$pCoFWXbkd5VjvLgWDP3lHGiUzQmRN38tisjp7bEyQqHRGVoAe0kocLmrtt5yONfJeUYvzIjhHj8otQpEkv3gJUh7k3ulNc7Br = false;
            }
         }
      }
   }

   public boolean m$$mS3CNl8dEMB2b7BbZ7t13v4NuSxCDPRg1F6IvS5zunsZlDqpqWCx43xpEUbk8XyoksYzkLpzw8RFQnf4oXl2s7F2bKPW1ZL68(int var1) {
      return this.m$$MKAQWOENE95AsaasN9bAP8DydToHyuzQbh0EGmXQ4HwrsKUnatGUrYU9RZ3EzhLKYGzjE6bn0fDItzCJVhYNsKMZIkCF7Va1V;
   }

   private int m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1160.MioType1161 var1) {
      for (int var2 = 27; var2 <= 62; var2++) {
         int var5 = var2;
         ScreenHandler var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.currentScreenHandler;
         Slot var3 = var4.getSlot(var5);
         Slot var6 = var3;
         ItemStack var8 = var6.getStack();
         MioType1160.MioType1161 var7 = var1;
         if (var7.m$$4o9Fu4gBowLJhKKWTeJo2GJ4uke6u8omIBSJKgnESYuxNywydEbI5mjFuhiFCVcszRcqOX9ViHQG9mG9ULgtePBPj6LfwAPAq(var8)) {
            return var2;
         }
      }

      return -1;
   }

   private boolean m$$3vCpSJ0Z0jaAvC5h8u548Sr2CDZKKEtoSTqwuGmjZqmdFwHBrfrvpOi7arVnpyn9Pizuux1YowLFgx3tQBBw6CcTLQylhkSgi(int var1, int var2) {
      return var1 >= 0 && var1 <= (1068142629 - (-1795971137 | var2) ^ var2 >>> 1);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         2409384517091656416L,
         7579207107582500082L,
         251471741650762686L,
         -2148520393713065559L,
         -1706510387854899644L,
         5492662095363395836L,
         2678431738940039884L,
         2611150412098877209L,
         -6571641539033026238L,
         7373264867230290389L,
         5048283589564404919L,
         2808561663171968222L,
         18285615816998371L,
         7102344466340090289L,
         593381963655089320L,
         -1516572805161320174L,
         8847080930602178531L,
         3511615305249650755L,
         -5829937285153526201L,
         -6322453227051585657L,
         4950216839095928249L,
         4827481008603244923L,
         -4049293669659049629L,
         4141505657332209944L,
         -1336732425356493179L,
         5967127344119799788L,
         2845103768933152712L,
         -2496339344443757498L,
         -2914050579534580635L,
         -5907461021615999183L,
         -8194567596151879052L,
         -1478184763781318667L,
         3523511478205162992L,
         -3924079636595800851L,
         -771013782103301393L,
         9103377500075942285L,
         4349303040966541981L,
         9039864331464093143L,
         -4090085828205881412L,
         -4272109575596803447L,
         3804321441317436974L,
         500216547174273125L,
         2819591509509092029L,
         -497616912882526184L,
         7587359519854363349L,
         -1217719568152564177L,
         -6307787742379529147L,
         85416191350463316L,
         -4952561665233815744L,
         -5705089605274669147L,
         -8001672542939319941L,
         2015664849697291672L,
         -3947368495493857142L,
         -3802438651849537698L,
         -7225293106562468559L,
         -8630268570505820966L,
         3985712828157008397L,
         -2478746692318918236L,
         -1312845100563954076L,
         6252893069793664355L,
         2838939580404864139L,
         -3465330881876768865L,
         -7758778040222105124L,
         -170400470732629880L,
         -1309923398976032242L
      };
      c = var0;
      Integer[] var1 = new Integer[65];
      d = var1;
      long[] var2 = new long[]{5672587502113906741L, 3728850103778557914L, 7853452208112690610L, 8904743089648338957L, 3835759344315629384L};
      e = var2;
      Long[] var3 = new Long[5];
      f = var3;
      Object[] var4 = new Object[]{
         "i\u0006iX/bi\u0006~\u0004#msM~\u001a#xt</@z;",
         "k['\u000e\u00108k[0R\u001c7q\u00100L\u001c\"vaa\u0012Ii",
         boolean.class,
         "y\u001c\u0002Bx@w\u0015EJ\u007f[:\u0014\b\u000bT[Y6JkRxW)~\\Ylw-v\u001b__C\u001c\u0015dRmpJHWE@B\nFfWZQ!]ZkBF\u0014^yX~rJFY!\u0017U(}a]lP+{hh\u0019BHDv\\{z\n\u001fHbDY\u000f|\u0018{\u0016XJ\u0015Ds~P\u0015MIe",
         int.class,
         "WB;^{3IJ!\u0011\u0019/NW",
         "\u0006EpfD\u0003\u0006Eg:H\f\u001c\u000eg$H\u0019\u001b\u007f6|\u001a",
         double.class,
         "n3\u0019kq\\p;\u0003$\u0016]a \u000e~0[",
         "\u007f\u0011H\u0010\u001d.t\u001eY_| \u007f\u0015]\u0005",
         "\u00028ERU\f\u00028R\u000eY\u0003\u0018sR\u0010Y\u0016\u001f\u0002\u0007O\u0000",
         ")\u001b[\"S6)\u001bL~_93PL`_,4!\u001d?\rg",
         "\u0007y\u0007p\u001a[\tp@x\u001d@Dq\r9\u0015e\u000b(G,\u0012[\t/\u001fl\u0012\u007f8.QP)B:koN\u0017\u0004)VCl*N\u0000Fs[FS+T|(Cu\u0013ooO\tr)Z`$D{\u0010tm\u007fAx\fu\u001f%\u001f{/Njn\"\u0002!h\\j0G2u}VG@?sjn?U#NAr)",
         "~\u0003z\u0004v\u007fp\n=\fqd=\u000bpMYeUR\u00161s#E\t\u001f:OBI\n\"\"qRU$=\u0019H_|<f\u000bfqD0l3IB@\u00018:kt_^\u0005\u0000|wV\u001e:9KEt\t\u001f.[cj\n,\u001ctQY\u000e<&v\\y\r#?Fw+\u0013\u0006\nE#_\u0014c\u000ewi'\u00156\u0004E",
         "=H\u0002\th~=H\u0015Udq'\u0003\u0015Kdd rA\u00133",
         "~.*B^:~.=\u001eR5de=\u0000R c\u0014lY\u000be",
         "gfz\u00145\u001flik[_\u001cxe`\u0010",
         long.class,
         "-t\t)\u0004^#}N!\u0003En|\u0003`\u0004{szB\r'a\u0006\\t3<hs\u007fo*\tT\u0015\u007fA/\u001fsp}^\n\\I+@d>+\u0003src+\u001f\u0006\u0017GF>\u000fT$ir =\u0003&!m\u0007#w:'e-\u0018g%Ca\u000e\u0017\u0003\u0005\\v\u0011\\\u0001\rtt7^p\u0011gU,9\u0006(!U15",
         "39\u0001\\*\u000f39\u0016\u0000&\u0000)r\u0016\u001e&\u0015.\u0003AAp",
         "%\u000690]\\+\u000f~8ZGf\u000e3yRb)WylU\\+P!,Ux\u001aQo\u0010nE\u0018\u0014Q\u000eP\u0003\u000b)},mI\"9M\u001b\u0001T\t+Bh\u0004r1\u0010Q\u000fNu\u000b%^d\u0003|2\u000bS?\u0006\u007f.\n!eX|\r1T.e\u0005\u0003\u0017b*w@\u0010\nC\u0016\u0000G\u001d\fT.xR\u00011\u007f2n\u0017%G3\t|j+9\"3`]!\u000b|<\\Z=%N\fYw:7qiQFz'T\f@w&\u0013v-Cr\u000b\u0004Z,\u0007Z<\u0016MmA\u0002?\u0000Mdc^\u0005 N\u0017\u0004`<Tb4cQ-,D$ek\u00191z\u0013WX\u0012\u0010Z2eG\u001b\u0005a.\u0003\u0004\u0006!~\u0010",
         "&Z>\u0013$^&Z)O(Q<\u0011)Q(D;`{\np\u000e",
         "$\u0016GQ7\u0011$\u0016P\r;\u001e>]P\u0013;\u000b9,\u0002HiM",
         "\"x{UaY,q<]fBapq\u001cBe \\9\b]e\u001c$\u0001\u0001\u007fS)^\u0005W_\u0002&)\u0012_[~yQ'U;e\rP hFf\u0017u\u001fv|n\u0004N\f\u000ez\u0000\u001cm#T~Uxl<NJ^x$\u0003^;T\u0000td\u000bO`(\\\u0000\t<E!T=J1r\u001a\\>SgB!(\u0003YC",
         "C^|\u0011d]C^kMhRY\u0015kShG^d9\b9\u0007",
         "6\u001e.e]_(\u00164*\"_9\n=",
         "x*\u0019O\u0013ox*\u000e\u0013\u001f`ba\u000e\r\u001fue\u0010TRM7",
         "J1@\r2PJ1WQ>_PzWO>JW\u000b\u0002\u001bi\u000b",
         "\u00067V4*r\u00067Ah&}\u001c|Av&h\u001b\r\u0013-~)",
         "~{_j\u001dT~{H6\u0011[d0H(\u0011NcA\u001asA\u000e",
         "SD[\u0002>R]M\u001c\n9I\u0010LQK\u0012~Id\u0010\u0003\u001c\u000bqL0\\;zQE$\t\u0019\u0005\bf\u0011\u0004.lL\u0016\u0002\u001bbS\\R\u001d9\u001expG\u0013(\u0015r|\u0016\u0000\u0005\u0015rfe\u0012\u00056nM@!(\u0016j{V\u001cW\u001atoC\u001e.\u001d\n\fF\u001d9adJq?\u00030[\ntB\"\u001bXj\u00180\"\u0016",
         void.class,
         "Y\fjr{\u001eW\u0005-z|\u0005\u001a\u0004`;J2Y&\u000fFB4_-0M\":C]rZb\u0000]\u0010\t/BGZ;#W_5\u0000\u001c)&*\u000b[+\u001cju0v\u0011\r. \u001cm?\u0016wC\u0004\u0001\u000f,UQ0U#))]@C''.b5x:*(&E\u0006QwXsId?pXj$v//V\\",
         "k0*4\f3k0=h\u0000<q{=v\u0000)v\no-Qm",
         "R]^$\u00118\\T\u0019,\u0016#\u0011UTm\"\u000fwk%:\nbst\u0002\u007f\";nj\u001e~-\u0013ey\u0006z\u000e?eA1:H\u0010u\f40?4YO70\u001c\u0007JtH\u0013)\revH\u000fK\u0001\u0007q zK\u0015ENI\";\u000fxl!*J\rMv( \u001b'Fb7-\u001c rH\u00118\u0012'q~\u001c$!",
         "\u001c7MFq4\u001c7Z\u001a};\u0006|Z\u0004}.\u0001\r\bZ*e",
         "=/qO\u0001\u0001=/f\u0013\r\u000e'df\r\r\u001b \u00156XZ]",
         "/s8KH7!z\u007fCO,l{2\u0002lm8P^q\u0011\n\u0015Ya@e\u0014,#/On\u001f\r\"T\u007fY\r\u0001!xBnk:#fAE?{{Rnl\u001c*uTWqj\nxeW[>'C\"N\u0016\u0012\u0000aA@I\u0002qwY\u0014u\u001bwuwed5\u000fcReoa(x^JW\u0011\u0013^@Md",
         "7:",
         "\"]~|\u001ah,T9t\u001dsaUt5CI\bw7y\u0003W\u0005w\u0003D4L\u0001M\u0007x4W\u0001q) ?f\u0000K f2S\u000eh7Z5A*R(e\u0019t\u0000T\u0017T\u001f_ \t*\u007fG}+Z\u0007v\u001fE\u001a\n\u0007z;Q-b\u001bH\tt\u0019\\\u0019X\u001fb\u0001\u007f\tX\u0018B|\u007fb!82\u007fy;WA",
         "3gk\u0012\u0007[=n,\u001a\u0000@poa[*\u0007\u0013u\u0012H\u0003N\u0006h5FXeg2\u0017/\u0007W\u001f7\fH/C05)I:s'L)6\u0004Cnkr/\u0007Z\rS(NX\u0007kMtM[qn{$>\"s0C 9 f\u000ekr\u0016;x3q\u0002>:\u0003iv\u0014\u0018%mmv\u00009\u0019Z<z\u001c\u0010_",
         "sh",
         "}*\u001c\\Wy}*\u000b\u0000[vga\u000b\u001e[c`\u0010ZA\u000f ",
         "$[3+\\0*Rt#[+gS9bZ(1I%v\u0007\u0005\"vn(p/1Rk>\u0001-=\u0006~\u0005{\u00103\u007fX\u000fA\u001a*R{?L=\u000b\\Eq\\n*Qr,V18\u000ep\u0003wn{S\\*q1xU[r~>\u0019Ph5G(\u0006v_\u0004^\u0015(k-2\u0007\u0017x\u0007o#O\b1Dv\nF",
         "x\u0011J8-\"t\u0010IzVv8\u0000\u000e31oXt10\u0014Knq2\u001cl.Mv\u000b+\bbM@\u000b\u0003\t|~@(\u0000(/xf\u0015\u000b\u001cCoLO\u0013.x{b\u001b&*mVL\u0011;kiRPIy+)htN\u001d.^lWN\r\u0012h~P\u0011/8YPE)x\u0013B)\u0013\u00199;}ea&B:j%TIr4p,Bt{*wk\u001dDy.wf,",
         ")jKXh\u001a$ur\u0005\u007fV-\u007f\u001e7(\u0015}%H`+\u001b+(\u0013\u001c}\u0015$~rYnN2)B[jN?\u0018",
         "\u0015 u})~Vjve\u0014}\u00037uJ^Bji\u0019@udA\u007f3z[ q}&\\qaWRu\u007fXfnF8<Ud\u0010%7D}rIt1XtDtG\u0014=+e\u0017k\u0007Oz]d[5z)TjKw[ky\u0016X\u000bd\u007f)\u001fu\u0018[zTmT0?ieE|\u0000rVgLU\u0004\u0003/\"Qc1s* \u0014&I8ohPe0|,c\u0013\u001b",
         "\u001c\u0013&~HY\u0010\u0012%<3\r\\\u0002qDHS-syJz\u001a;Qef\u0003-\u0011QDTI#\u000fpd`W\u000fAcZ]I-\u0017\u0010);r\r-IzC\b3(se`\f9\u0014Sxv|\u0010M\u001e\\>L!\fUbDx'Lu`{}\u0010\u001eD}f}*4mTXQ&AR@4P\u001a!t(\u0004\bR\u000eV`t\rPK\u0013\u0018?\t\u0016\bVh:\u000bSM.#>M\u0010\b^&<\bUpJg<\r\u001a\rBzt\u000fh",
         "\u0004!\f\u0005U\u0010\u0007`\t\u00193HT)\r|\rRU#K\u0005WL^6q",
         "\u0006;\u0002\u001a=xC$Z\u0018EtRe@j\u0002C:\u0016mY>^@v\u0007E/.\u0005\u0014|EyH\u001esDT\u0005X'wWF\u000fr\u0001(G{\u0004x\u0010\u0010b|\u001eN\u0006rzb&X'-|\u0017\u0007@3\"zI\u0006N&)ra\u0001aA)cM\u0019X\u0002%s\u0017\u0015+,\u0010DX\u0006Z\u0014\"s\u00178,,\u0018c&u(\u0017\"EF\"-F7=\u001d\u007fo\u00061M\u0018}*CIFE|`Cr\u0006Zt`~",
         "8\"uu \u0011|a~6^\u0001o5\u00054\"\u0004yc|n<\u000flY<v:\u00172i>r:\u001a\u0003",
         "\u001f.]wXl\u00145\u0006k>jIdfVod7u\\JXn\u0005+Sv_r+\u0019csru9&\u0006{C5)\u0003cjri\u001d!BiwD\n\rC-_s\u0018\u001a\u0002k\u0007p\u000e\u001a\u000bI[J.\u0019x.esZ5[ITb\"\u0013KOnV?-|}]]\u001e\r]OBT\u000b6A)\u0001I/)\u007f\u0016Yn\u0005,\u0005zArYs:m\u0006hT/Yx^0\u000fH^i\u00061\u00175VtN3e",
         "r8\u0013\u0002D\u0017|>\u0014\u0000%\r '\t\u001cI?}`SC%Xt2\u0002\u0003E\u000fqc\u0017{A\u001atc\u0013KL\u0005M",
         "\u0015NoQr\u0002J\u0016t[M\u0019\t\u0000K_7,|eFa\u000b;E\u0010[V7\u0004nK`P\u0004,tj>\u0006\u0000\u0005x\u0010zg\u000b\u000e@rYQ\t,t}jSu?a\u0013NQ/8A\\[`\u000bGOBC\u007f)\u001bFTD_v1WuF\u007f<'n\u0015O]/\u0015fL=[\u00118\u0015hzu}DzhJ<}ELG|\\*@\u001dR\u0004\u0007w\u0002]Tt\u0002uG\u0018,=@)\u0003\u0014\u001c?D)\u000e%",
         "qHqw;\ttJ,v^?Q\n@J?\u0006z\u0011,AcTk2N_a4L\u0015u`;U(2vi/UL2+{\u00176d,A&!4\\?xp#\tWL{'\u0010\u0000[\u0015^a\u0012\u0017L\u001dLG\u0006\u0016J\" Q\u001a\bUMsa,\u0003)1vF\u000e+{K@@\u001e\u0006_5a\"\u001e\u001du>Q\u001b5RiK~~:\u0014hI\u0011 d\u0013m\na%fV(r",
         "wl5%\u001d@3/>fcR(z, c]3/{(\u001eU.gyZ",
         "eWp+Hd3\u001f$*r`f\u0011}\"\u001eR6]#tN\u0005j\u0000o&\b8;Sd,r;w\u0001g\u007f\u000bai\nrE",
         "8Ah%83w\bf`BidDj|.[2\u00037${\f5\\1jyjyXrjB",
         "FkWGq\u0019\u00193LMN\u0002Z%\u0007T\u0005\u001f-K\u0004xv\u0005\u001f@Bas\u0007Ft\u0001\u0016~<\f3wf\u001c$5D@M\u0015;\u000fvAe+\u0005$pYF\u0000\u00186CFD4\u0019\u000eN]\u0015'\u001d(oD[(V.hNW3\u0017OX[U\n)\u0019y\u0007V\u0017-<v\u0002a%;2PMN.\u0004-f]*u]\bqDZp_M4<\u0011t\u0019\u000eqL\u0014v\\K\t\u0005V*\u0018G9\u0007R*\u0015v",
         "#\u000f\u001f,\u000e_gL\u0014opGd\u0019\u0015:\fAbtR+\r_~JQj\bC\u0018",
         "<\u001f>JO\u000b3\u000e$A?^7\r#ASlcNx\u0016\u000f;aK=^GKdIx\u001b?",
         "!2\u001d#r\u000f(t\u000brL\u0017&-\u001dLr\u0013-3C5(\r&&y",
         "}\r\u0004EA\u0017\"\u0014\u0011\u0016 \u0014>JF:\u001e>u[77q-l6\u001a\u0000I),(\u0005<Q\ru+\u000eAGK+\u0006E#fIN\u000b<\u0017r1rWB\u0018\u0018\u0010V)M\"{\t+\u001aG\u0005n(H;\u0006\u0015\u001c-v\t\u00049J\u001ewW\u0016\u001c\u001aIR\u001e9G\u0018Ih\u0016,2z\u0012y\u0002!\u001aDMcZ\u0013{\u001bKl\u001e\u0004\u000b\u001eI)[|",
         "x}'W$='d2\u0004E>;:=R$cLM\u0006#z#Zm!%\n8\\f\u0001\u0007t\u0015xto\u0018\u0007\u0014+i\r\u0019\u001b\u0011lh:\u0018<\u0010+T\u001f\u0015,\u001bF{52\u001d$yq\u001f\u0003$\u0010US\r\u00124\u0002h,f)\u0002b)d\u00140\f7hf<V\u000b\u001di\u007f5\u0005\u000eg,Y589\u0002|G-i&2*+aX{*nv_",
         "x2u\u000f$#'jn\u0005\u001b8d|A\"f1\u0004\u0001w\u0018r-',{\u0010x#\u0017\u001d/']7.<`%x-r\"d\u001bT,\u000f\u001f _J\u001a0\u000e{\u001c!%p\u0012w\u0007C\u0014\u0012\u000bO#ab\u0006\u001fe\u0003i\u0003q\u001b!RI\u0017'mp)fexoF;\u007f\u0000\n\u0002c\u001a&1\u0017a~;p\u000f\u000b\u001d/b g6(f\u0012%esm\u001eR\"4#(~\u0005'e6P",
         "\u000e\u000b,kM/\u000eH},*pG\u0018:\\mG/k\u0017oQZU\u000b}s@*\u0010i\u0006s\u0016L\u000b\u000e>bj\\2\n-p`v\u0014U=Mk|\u0005m\u0018JqJ\u0013\u000f\u0000TI\\2P\u0006!hD&_\u0000\u007fiJ3T\bWneTT\u0019{v\\\u0017X\t!z/9m>ni^\u0001_\t!W(9e\u0019\u0010\u0011/\u0015L?`\u0014-P\tG+\u0010k\u0013L7.\u0012.V4~lNjZ\u0004|hNgk",
         "e\u0012f5k#yO#=\n{/Y\u0007D[uQH=Xl\u007fc\u00162dkcM$\u0002aFd_\u001bgiw$O>\u0002xFx{\u001c#{CUl0\"?kb~'cy3ah'j[o[H$\u0019<Qb<\b:[`sD.*]ZGY\u0010\u001doiLx0<]vEm\u000b ;5XI\u0014\u001e\u0004m\u007fc\u0011dhuc?N[|6!n\u00051k`/|u?{2 q\b7fz\"\u0003",
         "c}!Amq/ybAVr2ezW:@f! \nV+;\"k\u000b0g?ak0kzb\"&\b'l$v\u001a",
         "\u0001%%|\u0017C\b?w|xO\u0002;~&\u0014}Py!~xDU*p{\u0019\u0012\u001d~qA",
         "{D,_*\u0006$]9\fK\u00058\u0003\u0011\\9.Tpl;\u0014'kA\u0018%-]%N\u0013.\f\\^~$<\u0000_rC\u0013Z;]l@8\u000ez\u0005Xo\u0011-+\u000b^V\f[\u000b\u0006oV&\u000f&=(Ok#\u0001\u001fKA43p\tS\u0015\b*v\u000b}d\u0019\u0004\u000e\u001dXd\u0012P)\u0006TK* \u0012 JL\u0019apZjW,\u0011uX/\u0012T",
         "\u0017q|\nv,\u000e5dS\u0007+\u001a4dQk\u0019Hv=\u000f\u0007uM6|NwpOs96i,Luk_`6\u001eu\u0004",
         "6\u001b\u0015\t_\u0002rX\u001eJ!\u0014`\u001c+\u0017[\u0000q`[\nM\u00017\u0019\u0001\u0014F\u0014\r",
         "\u0013l} \u0012\u000e\u001cmv8t\u0015S?@\u00014+\"hhl04\u0005-@5-*\u0019,O\u001d&9\u0001(l1&\u00016h*\u001e6L3b]:\u001a\u000f0b~\t\t4OAK\u0003&6O])\u000fD1'()\u001b\u0006\u000eNpY\u0001;,&x(\u0003\u000e6/ry)\u0005\"0\u007f~.1\b\u0016jp)2>\u001bvCQOJ\u0001kj!JHD.\u0012",
         "\u000es\u0019~}\tQ+\u0002tB\u0012\u0012=.S\u0013\u001cl,\u0014O$\u0016^r\u001bs#\np@+v\u000e\rb\u007fN~?MrZ+o\u000e\u0011Fx\nl\u000b<QT\u000b(#\u000bCCJn{\bUCCL'2u@0+\u0019\u000b\u0001l\u0013L(\u001ayJ\u0003J\u0012.dt4x!%ET\u0015J>,Po\t,}1tp7\u0013.\bQ`\u0014m!\tZxr(x\tFi\u0002-zL\u0003\u0011",
         "\u0012l>4/\u001e\u001b*(e\u0011\u0017\u001e{Zem\u0012\b-#?s\u0019\u001d\u0017c'u\u0001C'a#u\fr",
         ",] \u0005s[`Qs\u000f\t\u00001\u0010`Eu(y\u0006s\u007f`+qa\"Am\u001d`eytK/T`UYR\u0005^@_qC\u001efZ_S1Z!\u0003mzPXCSPC0[}R%Xt>YM|XV\u001esuR\u0004E#GDTxT\u0015z\u0006qSB ^p{~U4w~t\\b+S\u0002z>2_cDgN7]&\u0001\u001f\u000e0\fvD\u007fY5]c<",
         "AAf9t\rN@m!\u0012\u0016\u0001\u00125/#=P\u0002f\u0002u\fi|i\u000bQ,qSK/(<o\u0002t+\u007fMP\u000en-S9v|J't>vot8T\u0002ROe\u0005x2\u0010[k\u0006o\u0013LpB\u0016y\b_db1U#\u001c`h\bK<\u001c[FyO7BBd\u0010X+O\u0000M&m:uwpH|I@P3)*\u0001\u0014Q\tqn\u0017R\u000f9sj\u0017_>",
         "9\t~\u0010?,n\f/\u0005G)dLw\u001c+\u001b5\u000e*FwL5T,\n|*yPo\nG",
         "\u0015HU?cj\u001c\u000eCn]k\u000e~T(!{u\nM4\";E\bI4/\n",
         "cWr5Eh/[!??3~\u001a\u0002GYn\bu\u00027c18m `]/\tu\u001fw\u007f5\u0016J=Gu12f7bZ&>T\u0010NM\u000b7H\u0001MT8\u001cQrMP*\u0013i\u0007j\u0006\u0013jM\u0010Wr8\u000f\\*?m\u00175\n?\\\u0000;\ro\u0003oy7bJvsO\u0012\u0013Y'p\u0001:\nt<\u000e\u0004l,N5~\u0001ni\u000bM7C2-\u0007}5G2 6",
         "!YC0M2e\u001aHs3*aoV7O:\u001a\u001bO+Lz*\u0019K+AK",
         "\u0016Ce\u0014i.\u0015\u0002`\b\u000fpB@^\u0000\u007fl+\u0002d\tp!\u001b\u0000`\t}\u0010",
         "XSn\u0013:y\u0017\u001a`V@#\u0004VlJ,\u0011V\u00110\u0013@\"\u0016\u00122_=*\u000bZ0-",
         "k\u0014Gm@..\u000b\u001fo8\"?J$\u0011i,A[\u001e\r^&s\u0005\u00111Y:]7!4t=O\bD<E}_-!-t!k\u000f\u0000.q\f|#\u0001jY;n4@,\u00018x4I\u000e]\u0002X7:ic;,\u001b\u0019\u000eR*T=\t\bh\u001eI\u0003>:[\u0015h#\u001f\bD\u001c}\u0018\u0003n\u0007\u0001Y\u0007=QC$*\u0017Ej\u0003;\"\u0017xj\u00029k\u001e\bo\u0000|.f\u001c.\u0000ya\u001b\u00143H{\u0013",
         "pa\u001f:%6w2\u0002)D=t\u007f\u0007<(\u000f :_bzX):\u000e0<8~?_%D",
         "$R\f%O\u001b(S\u000fg4OdCH.SV\u00047w-vr22t\u0001\u000e\u0017\u00115M6j[\u0011\u0003M\u001ekE\"\u0003n\u001dJ\u0016$%S\u0016~z3\u000f\t\u000eLA'!];HT\n\u000fW&\tP\u000e\u0013\u000fdI\u001047\b\u0000Lg0\u0014\b\u0010pQ\"\u0013W2Z`\f\u0006oeq{uP_$YD9\"`_\u000f\u00106\u0017J/\n\u0012sR2d\u000eT0\u0017Ba\f\u0011uoV \f\u0014:\u0012^=D\u0016H",
         "O73\\S?X6>D-!B;>tL9^\u00016rJ8O9<>FzYd>[I<XfQ\u0003@x\u001eaiOV>J]",
         "b&e3M-.\"&3v.3>>%\u001a\u001cbydzHK\".7)Ntn;:{vv3\u007fe~N:%91BJ/e3e$\u0006+&3^",
         "~5n;p0(}::J4}sc2&\u0006+6>jqQqwqop2hl~hJhlk|dzjhkqU",
         "@\u0011V*\u0002\u000b\u0016Y\u0002+8\u000fCW[#T=\u0011\u001a\u0003u8\bAFC.@VR\u0010BD",
         "*h\u0018\u0001@\u000f$ \u0015@}Wz4RO\u001aN\u001a@mL?j,En`G\u000f\u000fBWW#C\u000ftW\u007f\"]<tt|\u0003\u000e:RIw7b-x\u0013o\u0005Y9VGZ\u0001L\u0014xMG@H\u0010d\u0015\u0005\u0000\b*@\u0012a\u0005\u007f.c\u0012q9I<dMS\u0013x\u0012qu\u00048ck'EE\u0010\\'Uz>M\u000b?sP^\u001a\u000enf(B\u0011[= \u0017\u000e\u0004Vo\u0018\u0013E\rM(aW\u0006\u0006\u000eV"
      };
      i = var4;
      String[] var5 = new String[91];
      var5[2] = "java/lang/Boolean";
      var5[4] = "java/lang/Integer";
      var5[7] = "java/lang/Double";
      var5[17] = "java/lang/Long";
      var5[31] = "java/lang/Void";
      j = var5;
   }

   private record MioType1161(Item a, Text b, int c) {
      public boolean m$$4o9Fu4gBowLJhKKWTeJo2GJ4uke6u8omIBSJKgnESYuxNywydEbI5mjFuhiFCVcszRcqOX9ViHQG9mG9ULgtePBPj6LfwAPAq(ItemStack var1) {
         ItemStack var2 = var1;
         Item var10000 = var2.getItem();
         MioType1160.MioType1161 var3 = this;
         if (var10000 == var3.a()) {
            ComponentType var5 = DataComponentTypes.CUSTOM_NAME;
            ItemStack var4 = var1;
            Object var7 = ((ComponentHolder)var4).get(var5);
            MioType1160.MioType1161 var6 = this;
            if (Objects.equals(var7, var6.b())) {
               return true;
            }
         }

         return false;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}

package me.mioclient;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Stream;
import java.util.stream.Stream.Builder;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.player.HungerManager;
import net.minecraft.entity.player.ItemCooldownManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Hand;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.BlockView;

public final class MioType0342 implements MioContract1416 {
   private static final float[] m$$uIOeLU0fLu1emyLUBl1pG2iSTZEMHx2n6KGaCb0HMJIuNbe2WA3u7DDxedVCd1GvFeGSRDuFaw8ZXH5wC3ZAiTjsOcHCTZ9oA;
   private static final ItemStack m$$nvMAzHrDijcjtOftd020NQs0DiYXIc4d2i2DKPvMULn28m9oQCNqKh8rk2agcfrTpdW8MLLZmsNcfXpSnPjswOUEyribPz6dn = new ItemStack(
      Items.ENDER_PEARL
   );
   private static int protectionSeed = -905829691;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   private MioType0342() {
   }

   public static boolean m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(PlayerEntity var0, int var1) {
      ClientWorld var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      PlayerEntity var2 = var0;
      Box var4 = ((Entity)var2).getBoundingBox();
      ClientWorld var3 = var10000;
      Stream var7 = ((BlockView)var3).getStatesInBox(var4);
      Predicate<BlockState> lambdaLocal6 = var0x -> {
         Block var2x = Blocks.COBWEB;
         BlockState var1x = var0x;
         return ((AbstractBlockState)var1x).isOf(var2x);
      };
      Stream var5 = var7;
      return var5.anyMatch(lambdaLocal6);
   }

   public static boolean m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(PlayerEntity var0, int var1) {
      PlayerEntity var3 = var0;
      float var10000;
      if (((Entity)var3).isOnGround()) {
         var10000 = 0.0F;
      } else {
         int var4 = (int)(1025389549L ^ var1 >>> 8);
         var10000 = Float.intBitsToFloat(var4);
      }

      float var2 = var10000;
      PlayerEntity var5 = var0;
      double var17 = ((Entity)var5).getX();
      PlayerEntity var6 = var0;
      double var10001 = ((Entity)var6).getBoundingBox().minY - var2;
      PlayerEntity var7 = var0;
      double var12 = ((Entity)var7).getZ();
      double var10 = var10001;
      double var8 = var17;
      BlockPos var18 = BlockPos.ofFloored(var8, var10, var12);
      int var15 = ((-864456359 + (protectionSeed ^ var1) ^ 31) >>> 10 | (-864456359 + (protectionSeed ^ var1) ^ 31) << 22) - (var1 << 17) ^ 206856;
      BlockPos var14 = var18;
      if (MioType1431.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var14, var15) != Blocks.WATER) {
         PlayerEntity var16 = var0;
         if (!((Entity)var16).isTouchingWater()) {
            return false;
         }
      }

      return true;
   }

   public static boolean m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(PlayerEntity var0) {
      int var2 = -1109071891;
      PlayerEntity var1 = var0;
      if (!m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var1, var2)) {
         PlayerEntity var3 = var0;
         if (!((Entity)var3).isInLava()) {
            return false;
         }
      }

      return true;
   }

   public static BlockPos m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(int var0) {
      int var2 = (((635332517 ^ var0 + 15) + 12 >>> 12 | (635332517 ^ var0 + 15) + 12 << 20) ^ protectionSeed) - 15;
      ClientPlayerEntity var1 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      return m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8((LivingEntity)var1, var2);
   }

   public static BlockPos m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(LivingEntity var0, int var1) {
      LivingEntity var2 = var0;
      double var10000 = ((Entity)var2).getX();
      LivingEntity var3 = var0;
      double var4 = ((Entity)var3).getY();
      double var10001 = Math.round(var4);
      LivingEntity var6 = var0;
      double var11 = ((Entity)var6).getZ();
      double var9 = var10001;
      double var7 = var10000;
      return BlockPos.ofFloored(var7, var9, var11);
   }

   public static Direction m$$g68LHQS9dXtCgNnldFAhgCOcDSHvFnr6KnvO64EbkxaxnLgFdnmjA6CgvOwiRECuiRSI1qsn1hcLZkpzMPCJ9QJdy1NXw8SgW(int var0) {
      Input var1 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input;
      ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      float var10000 = ((Entity)var3).getYaw();
      long var4 = 4607182418800017408L;
      double var8 = 1.0;
      Input var7 = var1;
      float var6 = var10000;
      double[] var2 = MioType0993.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6, var7, var8);
      double var18 = var2[1];
      double var12 = var2[0];
      double var10 = var18;
      double var14 = Math.atan2(var10, var12);
      double var16 = Math.toDegrees(var14) - MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl;
      return Direction.fromHorizontalDegrees(var16);
   }

   public static Vec3d m$$br9kyv3vT1sxwYXzlfLmRyBuWiFHTby3qK5dlzSNhFC0A1y79p4oW5kuWepBbyAZCMHMCSWigZO0liCRIzcFpRvCubYD0BWhA(int var0) {
      Input var1 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input;
      ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      float var10000 = ((Entity)var3).getYaw();
      long var4 = 4607182418800017408L;
      double var8 = 1.0;
      Input var7 = var1;
      float var6 = var10000;
      double[] var2 = MioType0993.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6, var7, var8);
      return new Vec3d(var2[0], 0.0, var2[1]);
   }

   public static Set m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(LivingEntity var0, int var1) {
      MioEnum1356 var2 = MioEnum1356.SURROUND;
      List var4 = var2.m$$0KrHVg66eZLyT5l5cHBigBePdaOGI2pVk0fgZBJMslVinEfllknKzspW5JLg959n2Rn5KuJEA7VJuxUmyK0vPKw84vpbBKmJb();
      LivingEntity var3 = var0;
      return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3, var4);
   }

   public static Set m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(LivingEntity var0, List var1) {
      HashSet var2 = new HashSet();
      LivingEntity var9 = var0;
      Set var3 = m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var9);
      Set var10 = var3;
      Iterator var4 = var10.iterator();

      while (true) {
         Iterator var11 = var4;
         if (!var11.hasNext()) {
            return var2;
         }

         Iterator var12 = var4;
         BlockPos var5 = (BlockPos)var12.next();
         List var13 = var1;
         Iterator var6 = var13.iterator();

         while (true) {
            Iterator var14 = var6;
            if (!var14.hasNext()) {
               break;
            }

            Iterator var15 = var6;
            Vec3i var7 = (Vec3i)var15.next();
            Vec3i var17 = var7;
            BlockPos var16 = var5;
            BlockPos var8 = var16.add(var17);
            BlockPos var19 = var8;
            Set var18 = var3;
            if (!var18.contains(var19)) {
               BlockPos var21 = var8;
               HashSet var20 = var2;
               var20.add(var21);
            }
         }
      }
   }

   public static Set m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(LivingEntity var0) {
      int var5 = 524634962;
      LivingEntity var4 = var0;
      BlockPos var1 = m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var4, var5);
      HashSet var2 = new HashSet();
      int var7 = 622015488;
      LivingEntity var6 = var0;
      Box var3 = MioType0725.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var6, var7);
      double var9 = -MioType0725.m$$xKPTRfnvQ8e4cz8ltPsNjeMSRqX6qYDZAym2ckjvL1SuMNERu9ZP8Q9kJlUWkVk0WDxEd58tlgc3NilDUuOsy2cFNjylvGtAb;
      Box var8 = var3;
      var3 = var8.expand(var9);
      double var10001 = var3.minX;
      BlockPos var11 = var1;
      double var10002 = ((Vec3i)var11).getY();
      double var16 = var3.minZ;
      double var14 = var10002;
      double var12 = var10001;
      BlockPos var19 = BlockPos.ofFloored(var12, var14, var16);
      HashSet var18 = var2;
      var18.add(var19);
      var10001 = var3.minX;
      BlockPos var20 = var1;
      var10002 = ((Vec3i)var20).getY();
      double var25 = var3.maxZ;
      double var23 = var10002;
      double var21 = var10001;
      BlockPos var28 = BlockPos.ofFloored(var21, var23, var25);
      HashSet var27 = var2;
      var27.add(var28);
      var10001 = var3.maxX;
      BlockPos var29 = var1;
      var10002 = ((Vec3i)var29).getY();
      double var34 = var3.minZ;
      double var32 = var10002;
      double var30 = var10001;
      BlockPos var37 = BlockPos.ofFloored(var30, var32, var34);
      HashSet var36 = var2;
      var36.add(var37);
      var10001 = var3.maxX;
      BlockPos var38 = var1;
      var10002 = ((Vec3i)var38).getY();
      double var43 = var3.maxZ;
      double var41 = var10002;
      double var39 = var10001;
      BlockPos var46 = BlockPos.ofFloored(var39, var41, var43);
      HashSet var45 = var2;
      var45.add(var46);
      return var2;
   }

   public static Vec3d m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(float var0, int var1) {
      RegistryEntry var5 = EntityAttributes.SCALE;
      ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      double var2 = ((LivingEntity)var4).getAttributeValue(var5);
      ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var10000 = ((Entity)var6).getEntityPos();
      double var10002 = var0 * var2;
      double var12 = 0.0;
      double var10 = var10002;
      double var8 = 0.0;
      Vec3d var7 = var10000;
      return var7.add(var8, var10, var12);
   }

   public static float[] m$$5FS3sZeuZj06XUyLAkQl4IDXl3QmIgpNrTBwsa7ryjgUuGMY0v2edK8MKZeD0JJwB1vLuSAWmLPZglJ2HC09LWFAkAzQVB2S2(int var0) {
      return m$$uIOeLU0fLu1emyLUBl1pG2iSTZEMHx2n6KGaCb0HMJIuNbe2WA3u7DDxedVCd1GvFeGSRDuFaw8ZXH5wC3ZAiTjsOcHCTZ9oA;
   }

   public static Stream m$$eDgIC6VzLD3pbtwmWhrlSzVVSIVt5X0Yk24qUYHRfi6XKqPWOITgX1bzmVIhMsNB6UaTPCQDoVO4c8ydVMNiKxjDjg0wrcCqh(int var0) {
      Builder var1 = Stream.builder();

      for (float var5 : m$$uIOeLU0fLu1emyLUBl1pG2iSTZEMHx2n6KGaCb0HMJIuNbe2WA3u7DDxedVCd1GvFeGSRDuFaw8ZXH5wC3ZAiTjsOcHCTZ9oA) {
         int var7 = (1251996458 - (protectionSeed & ~var0) ^ ~var0) - (protectionSeed & var0);
         float var6 = var5;
         Vec3d var9 = m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var6, var7);
         Builder var8 = var1;
         var8.add(var9);
      }

      Builder var10 = var1;
      return var10.build();
   }

   public static boolean m$$EFqldQg2shL2M4Rne8cO9bL7gmrkQjRt3U6Fey3i9uI7UyEiE1ljnKCSifJAgmtPWm6kWuno7zpM4CcvYzwKoMQ4GbchQohNH(int var0) {
      ClientPlayerEntity var1 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (!((PlayerEntity)var1).isCreative()) {
         ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (!((PlayerEntity)var2).isSpectator()) {
            ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            HungerManager var4 = ((PlayerEntity)var3).getHungerManager();
            return var4.getFoodLevel() <= (2126807916 - (protectionSeed & ~var0) ^ ~var0) - (protectionSeed & var0);
         }
      }

      return false;
   }

   public static boolean m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(LivingEntity var0, int var1) {
      if (var0 instanceof PlayerEntity var2) {
         PlayerEntity var5 = var2;
         List var6 = MioType1238.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5);
         Iterator var3 = var6.iterator();

         while (true) {
            Iterator var7 = var3;
            if (!var7.hasNext()) {
               break;
            }

            Iterator var8 = var3;
            ItemStack var4 = (ItemStack)var8.next();
            ItemStack var9 = var4;
            if (!var9.isEmpty()) {
               return true;
            }
         }
      }

      return false;
   }

   public static boolean m$$Ui3fNI1V6iQ1OMD4uNOAj09j20n5Zd7cZmQVyeQu24EdoOd3qjfGNBtbaLexQXMRP40zulaOoVnyjxrWlwdOEPhWwQE9bF3x0(int var0) {
      int var2 = (-343146090 + (~var0 & protectionSeed) ^ var0 >>> 3) - 671648532;
      ClientPlayerEntity var1 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      return m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn((PlayerEntity)var1, var2);
   }

   public static boolean m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(PlayerEntity var0, int var1) {
      PlayerEntity var2 = var0;
      PlayerInventory var10000 = var2.getInventory();
      int var4 = ((1951138281 + var1 >>> 15 | 1951138281 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
      EquipmentSlot var3 = EquipmentSlot.CHEST;
      int var6 = var3.getOffsetEntitySlotId(var4);
      PlayerInventory var5 = var10000;
      ItemStack var9 = var5.getStack(var6);
      Item var8 = Items.ELYTRA;
      ItemStack var7 = var9;
      return var7.isOf(var8);
   }

   public static boolean m$$5F0vhbBTo3QynEeP6VYDZxHtv57C56JJ5L3gDWpesybHqLZQPgEnW4BceBZnndgeezJ6LYPL9zEOuM2qJprcuPjMqJqaDAEpa(int var0) {
      ClientPlayerEntity var1 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Box var2 = ((Entity)var1).getBoundingBox();
      double var10000 = var2.getLengthY();
      long var3 = 4607182418800017408L;
      return var10000 < 1.0;
   }

   public static boolean m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK(int var0) {
      if (ElytraFlyModule.hook) {
         ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         return ((LivingEntity)var2).isGliding();
      } else {
         ElytraFlyModule.hook = true;
         ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         boolean var1 = ((LivingEntity)var3).isGliding();
         ElytraFlyModule.hook = false;
         return var1;
      }
   }

   public static float m$$M8uo5mLHeuEu63degkLaMfFriBAMicu7VgCbufiv3tYJjKCuFVOd6JE14x8cO9Zd8f501yJjUKlM0rWEulL9y0kcvGRUBfZzJ(int var0) {
      int var2 = (-725489087 ^ protectionSeed & var0) - (protectionSeed ^ var0) ^ (protectionSeed | var0);
      MioType1463 var1 = MioClient.m$$C90DhUSfEvs5qHzNLPNmsCkye88E4rJecGr7UkMvUBW3mQ6Cc3moMWMfdjcjyBuiJyuRGYwr9kVLRKtTfGWNiAsWhz0NFPijP;
      return var1.m$$M8uo5mLHeuEu63degkLaMfFriBAMicu7VgCbufiv3tYJjKCuFVOd6JE14x8cO9Zd8f501yJjUKlM0rWEulL9y0kcvGRUBfZzJ(var2);
   }

   public static Hand m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(Hand var0, int var1) {
      return var0 == Hand.MAIN_HAND ? Hand.OFF_HAND : Hand.MAIN_HAND;
   }

   public static boolean m$$sVX3VEQTS88AkI58GSKi11QGcE1DBYcs84t8OgZDqxA37sn0DlJJGH9qg7TKtyVA8MP6EOWnw2yIB5JJdjyumGm4Q9Po9ZWNc(int var0) {
      MioType0431 var10000 = MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz;
      int var2 = -1834785731;
      int var10001 = (Integer.reverseBytes(var2) ^ var0 - 37) + 43 << 16;
      int var3 = -1834785731;
      int var4 = (var10001 | (Integer.reverseBytes(var3) ^ var0 - 37) + 43 >>> 16) ^ -905829650;
      int var6 = Integer.reverse(var4) - 37;
      MioType0431 var5 = var10000;
      int var1 = var5.m$$RjrHDl78FdajmkIWPXzrevkcJc586eyhPZv9CTXoia07i94hDMoOh6sMRgEbgulydBTEPGOS07ahuoKwVARkjKBVWOt9MqtOl(var6);
      ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ItemCooldownManager var11 = ((PlayerEntity)var7).getItemCooldownManager();
      float var10 = var1;
      ItemStack var9 = m$$nvMAzHrDijcjtOftd020NQs0DiYXIc4d2i2DKPvMULn28m9oQCNqKh8rk2agcfrTpdW8MLLZmsNcfXpSnPjswOUEyribPz6dn;
      ItemCooldownManager var8 = var11;
      return var8.getCooldownProgress(var9, var10) > 0.0;
   }

   public static boolean m$$dbjQqCyspW6qRxPU94ud4rFEDLFIQXF1oe9hTqukbPkVQJZfHTk2cE9gw0EwDSEIdQxYOBh2QVaE9zQ9P8OWVpc9iYUEm5yhk(int var0) {
      ClientPlayerEntity var1 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      return m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT((PlayerEntity)var1);
   }

   public static boolean m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(PlayerEntity var0) {
      PlayerEntity var1 = var0;
      Box var2 = ((Entity)var1).getBoundingBox();
      double var10000 = var2.getLengthY();
      long var3 = 4607182418800017408L;
      return var10000 <= 1.0;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static void a() {
      g[0] = "j<F\u000b}Hj<QWqGpwQIqRw\u0006\u0000\u0016#\u0019";
      g[1] = "\u0013<\u0018\t!`\u0013<\u000fU-o\tw\u000fK-z\u000e\u0006^\u0014t;";
      g[2] = "\u001fR\u0001V\u001a/\u0001Z\u001b\u0019}.\u0010A\u0016C[(";
      g[3] = "N\u0016<zy,E\u0019-5\u0018\"N\u0012)o";
      g[4] = "FI\u00006zxXA\u001ay\u0007hX";
      g[5] = boolean.class;
      h[5] = "java/lang/Boolean";
      g[6] = "-\\\u0000%s\u00193T\u001aj\u0011\u00054I";
      g[7] = "IsA^?!Gz\u0006V8:\n{K\u0017\u0015\u0002pP\u001e\u0007n\u0019F\\\u0007Fe-lF-c\u000e\bUP\u0016\u0001$\u0018\u0013f\bx\u001c\u007fBC\u0017d\u0018\"]'\u0002_\u0002\u001buU(\u007f:\u0017~n[P%~Bo\u0016e2\u0005r@\u001b@e\t]c)y\u001f9Rr\u0004c\u0001=j\\\u000bW%\u0007hw\u001b\u0000\u000e\"AC\u0017\u0003g";
      g[8] = "C&C@k'C&T\u001cg(YmT\u0002g=^\u001c\u0006]6w";
      g[9] = "`\u0002\u001cp}\u0004~\n\u0006? \u0005x\u0006\u000b|}\"~\u0011\u000fp>";
      g[10] = "\u0017y\\Q'M\tqF\u001ezL\u000f}K]'k\tjOQd\u001c?mC\\m]\u000f";
      g[11] = float.class;
      h[11] = "java/lang/Float";
      g[12] = int.class;
      h[12] = "java/lang/Integer";
      g[13] = "\u00109</h.\u00109+sd!\nr+md4\r\u0003z56";
      g[14] = "mV\u0006p\u0003\u001amV\u0011,\u000f\u0015w\u001d\u00112\u000f\u0000plCh[D";
      g[15] = "9<-9\u000e^9<:e\u0002Q#w:{\u0002D$\u0006h!U\u0006";
      g[16] = "T(D sGT(S|\u007fHNcSb\u007f]I\u0012\u0001=.\u001a";
      g[17] = "rV\bfa<rV\u001f:m3h\u001d\u001f$m&olM\u007f5l";
      g[18] = "?'>Teo?')\bi`%l)\u0016iu\"\u001d{M14";
      g[19] = "Zd12,wZd&n x@/&p mG^r(w";
      g[20] = "\u0005s\u0002ar*\u0005s\u0015=~%\u001f8\u0015#~0\u0018I@w's";
      g[21] = double.class;
      h[21] = "java/lang/Double";
      g[22] = "\tP1h7Y\tP&4;V\u0013\u001b&*;C\u0014jtqc\u0006";
      g[23] = "q\u001bAmTMz\u0014P\"3Oo\u001fPi\b";
      g[24] = "gI3jaHi@tbfS$A9#NOO[QaAjgOx5e\u0012b\u001aOw^h|\u0014,Nikbg\u007fmLhkU/71eo\u001bLE_de\u001ei?^Sd\u007f~QEL\u007f\u007fWJ{\u007fdzvsxi[BEJp_:iOv;e2VvA]\u0016O{)\u007fB\u00179Ujp\u007f";
      g[25] = "1gsxN\u00111gd$B\u001e+,d:B\u000b,]5e\u001b";
      g[26] = ">Dd5{T5Kuz\u0011W!G~1";
      g[27] = long.class;
      h[27] = "java/lang/Long";
      g[28] = "\\948m\tR0s0j\u0012\u001f1>quVD\u001bW\fl\u0016}\u0005@113`\u0010J\u0011F\u0017v\u0010c'G+s\ftai\u0016a&t\u001bR\u0000\u00003R\u0012b4\u0000j\u007f6^\u0015bdub73x\u0014y;P$w\u001ejgf\rCnh1^\u000e\u0005\u0004b\u000fL\r\u0007\u001bx\u0002w\rh$jgl\u0003\u0006)n\u001dU";
      g[29] = "\u000b<d\u000b?M\u00003uD\\@\u00155";
      g[30] = "Z9O$i4Z9Xxe;@rXfe.G\u0003\n=4o";
      g[31] = "EBmb\u0005H[Jw-MHA@ojDS\u0001sifOTLBof";
      g[32] = "e\u0012]7-xe\u0012Jk!w\u007fYJu!bx(\u001f*x";
      g[33] = "mwa\ftXfxpC\u001cXhwc";
      g[34] = "r)m`-?| *h*$1!g)+'g;{=v\nt\u00040c\u0001 g 5up\"kt N\n\u001fe\r\u0006D0\u0015| %t=2].\u001b:-a|#,g'>n|.H\u0006a-!\u0002a\u0000>.'\u00059\u000f1O\"6~6'P\u0004\u0001O/\u001a~\u0019syv\u0018.u1h>\u0007g6(A7";
      g[35] = "p{clqtp{t0}{j0t.}nmA%p(%";
      g[36] = "@?R8*8@?Ed&7ZtEz&\"]\u0005\u0014%ra";
      g[37] = ";6\u0010#\u001f\u001f5?W+\u0018\u0004x>\u001aj,8dcY\u0019\u001c\u0014.&\\\r9\u0006b\u001a\u000fz';\u000fam;\u00115:g\\#FC&\u001f\u0006\u001e\u0014\u001d<\u001dh$7\b82o\u00052\n`4U/';\u0004\u0015kv\u001d\u0004\u0018\u0019\u007f}:\u00028\u0017Q)<7\u000e\u0015G\u0005\u001e4%9p?\u000e2#\u001cQ%>32\u001a\u0007{%";
      g[38] = "e,<\u0003D^e,+_HQ\u007fg+AHDx\u0016\u007f\u0019\u001d";
      g[39] = "\u007f1";
      g[40] = "\u0017,\\%HM\u0019%\u001b-OVT$Vlda\r\f\u0017$j\u00145$7{Me\u0015-#.o\u001aL\u000e\u0016#Xs\b~\u0005<\u0014L\u0018:\u001a\u001ehg4/\u0014\u000fcm8~\u0007\"cm\"\r\u0015\"@q\t(&\u000f`u?>\u001bplk++\u0019\tk\u0015H.\u001a\u001e\u0017{\u000e\u00198$FDN\u001cE\u0005mG.p7\u0005`";
      g[41] = "\u000e\u0007eb*H\u0000\u000e\"j-SM\u000fo+.f\u0004\u000b>8\u0017V4\u0001>9*B\u0017#'6w\u0011\u0002\t\u007fx+B\u0019\u0017\u000fC\u0019RPU\u001eZ7PS/\u007f^\u0012m\u0010\u00172GzV:\u000f\u0003{.t(%']7T/V\u001eb\"N\u001bZ<a m\u0014%\nfs\u0011\n\u0003\u0001<\u0019\u0011\t/=;qv(22A,";
      g[42] = "\u0014Ldc\u0019\u0016\u001aE#k\u001e\rWDn* =Nk\u001bX?\u000b6A{c\u0005\u0010?Q ?\u0016(\u0011d{z\u0005\u0000\u0011\u0019(@#\u0001(\u001e3}\b-\u0000e\u0019b<K#Ay_<\n\r`\u0001D\u001d\u0000?H\u000f@(\u000b\tPyV\u0011=>J\u001aH:?\u0001K\u007fV\u001a. \u0018\u001fo\u001b\u001d\u001a~\u0018]27\n\u001e,C\u001e";
      g[43] = "\u0006^\u0019%:8\bW^-=#EV\u0013l;-]QM\rb1^_g\u0007\u0002\u0005\u001dQx1\u000b=Ym\u0007\u0003\u0018\u0019.tp#\u0014&\u0000Az\u007fa:!^Y=cg&}txf\u0004RaN{\u0019-R\b@!\n\u0003<svy!#;Xr\u0018\u0007\u0011<yb\nf\u0011\u001dW\u0004\u001d'\"\u0011i\u0002\u0011\u0010g#KTx5";
      g[44] = "B\u0017\u0011\u0007xfB\u0017\u0006[tiX\\\u0006Et|_-W\u001f-?";
      g[45] = "\u0001!ih,\u0013\u0018i{fE\u000b\bgpp)9Z& )E^\u0000+uzt\u0002Yzp\u0017";
      g[46] = "Z7:~%\u001e\u000e>~wL\u0006[& v 4\tay!}c\u00070/ct\u001eL7+~L";
      g[47] = "O5\u0006\"f\u0007\u000f \u001e`\tT\u0017;\"5uV\u0011J\u0003:8Y\u0011t\n0cCqv]70Q\u0000.\f;2=";
      g[48] = "BU\u007fhu)CE#~I6\u0016U8\u0002s;\u001dL(b7\"\u0006]D";
      g[49] = "\u001b\u000e\"JI\u0005\u0006\u0007:\u001e0\f\u0013\u001f<C\\>DRa\u0018\u000ei\u001e\u001e3A\u0001Y\u0007\u0004`A0W\u0001\u0002\"K\n\u0017\u0014\u001a`$";
      g[50] = "3:4w`\u0005mr/i\u0006\u00013\u007f\u001dpz\u001b\td\u0019ua\t)\u0003gt6\u000582;-g\u0000U<.`=\u001e;9>\u007ft`";
      g[51] = ">)\b\u000b8Hu.\f\u0016\u0000Pb?\u0007\u001elb6{\\@\u0000Xk=\u000e\u0012`\t~\"\nymQq*\f\u0019<Dn.g\u0014dKf(\u0007EqTbCV\u0013oG7>\u001d\u0014kZ\u000f";
      g[52] = "6\u001eVP_\rb\u0017\u0012Y6\u00157\u000fLXZ'eH\u0010\u00036\u0014`\nSVK\r(\u0018]?";
      g[53] = "e\u001dqaq%|P >\u001bO[\u0014\u001fTzvp\u000fs_&$a,\u0011A$DF\u000b*~~%\",)wj%F,teRFn2\u001e8dDV!'nfy]R$9UpQ\u000b\u0001\u007fWgF\u0003\u0013YCf@<\u007fO_x_S,\u007fis#/)XK[qU\u001f^[vU+><[m\u007f \u000e\u0005yq~\u00032yp!`WN5~-z\u0001\u007fi'|\u007fl";
      g[54] = "\u0011\"5coME+qj\u0006U\u00103/kjgFqs1:0B6>7x^G&!~\u0006";
      g[55] = "lk#\u001c\u0017\bny>Lf\\='\u0012`7RC6(|\u0000Xqh'@\u0007D_Z\u0017E*CMerM\u001b\u0003]@\u0017\\*_ib6_/r~N7\u001b\u0007ElYv]_FzY\u007f\u007f\u0003|ZZ\f\u0018=E.v/\u007f\fTVP?y6`Kn\bK\u0005kjN)y\u001ab\u007fu5\u001fY\u007f[j\u000b \u000f\u0001v1$\u0018^Gs3N\u001c\u0000K-i6^\nUn\u000b";
      g[56] = "W\u000fJtQ3\u0003UIHF:A\b\u0011$tn\u0005RHt#gXX\u0013%\u0012;\u0001\t\u0016H";
      g[57] = "b#}B\u0019Y )c\u0001{@\"(u\u0017\u0007F$E6\u000e@Kb<7\u001e\u001c]^";
      g[58] = "N\u0004J^suW\u001e\u0019^B C\u0005E\\.\u0012\u0017F\u0014\u0007zEC\u001d[R)%\u0012\bDVB";
      g[59] = "[KP\u0001\u0007q\u0004\u001eS@gi\f\u0016,\u0002\ff\t\u0016LF\u0015}\u0018z\u0010\u0002\f9\f\u000bHS\u0000;`";
      g[60] = "i\u001e$\u0002m83\t(A\u0010?:\u001bEF{0?\u001b%\u0002b+.wz\u0015q(+\u0019 \u0002}kV";
      g[61] = "ze*CXHg4kL1W6y\tOKrV1l\u001d\u007f^s76NpmB\u0005!W\\Ly>\u0011F\f\u0002$8\"Mi`dd\u0018qaU{<k\u0012P\u0003&5\u001fhVuzk(hk]W?<PUCv\u001f\u000f`i}]\u000ek\u0012XRg2\u0010Ro{@61n{lE\u0012/\u001ctKf\u00127-\u0001W*0>\u001c]\u000e{5S\u001dT\u0002\u007f8bA\rSzU";
      g[62] = "i\f\u0017\b/\u001e=V\u001448\u0017\u007f\u000bLX\nC;S\u001b\r]\u0002=[M\u000b8\u0018y\u001a+^:F?\u0019O\n`E\u0003";
      g[63] = "iw<!w0=~x(\u001e(hf&)r\u001a9'}t#Mh{*#%?; \u007f2\u001e ad/%~qt{+N";
      g[64] = "u+Ov^z$mJt4'qoH+X\u0015&(\u0013v\rBqwV%_\" bI!4";
      g[65] = "zob(\u0001Tz.bsdG~\u001dmz\u001eVt*\u0000x\u0000Ep:`)\u0015ZtQmq\u001aRr1<d\u0005V\u0019";
      g[66] = "=?S\u0003jj9zUT\u0001}m:K]mO:}\u0010\u00031\u0018m\"USjx<7JW\u0001";
      g[67] = "4!Yxx3eg\\z\u0012n0e^%~\\`&\u0001{\u00127gr\u0007.co6~\u0005B";
      g[68] = "'Gzq+0~\u0000 vYh#C'w5Zs\u0003| Y=+\u000f\"}har^'\u001025-\u000e:-$w>@G";
      g[69] = "z\n\u0005p>@{\u001aYf\u0002Y*\u0001xwrECF\u0004q;U2\u001eU}99";
      g[70] = "7CT\u0017$mcJ\u0010\u001eMu6RN\u001f!Gd\u0015\u0013GM~<\u001eP\u00064a;^Ex";
      g[71] = "q7\u0013{WBur\u0015,<U!2\u000b%PgvuP{\u00030!*\u0015+WPp?\n/<";
      g[72] = "iK\u0011_|P=BUV\u0015HhZ\u000bWyz;\u0016[\u000f%-9\u001c\u0000\ty\\aM\f\u000b\u0015";
      g[73] = "'x\u0010E(`x>\u0005WAo!%\u0007} w=\u001f\u000f{&v,'\u00057#g',\u0014K*79xhZ%u/(\b\u000b0j+C";
      g[74] = "\u0014 Q]D\u0015\\xXN%\u0014A1cgt\u001a? Y{C\u0010\r~VGD\f#LfBi\u000b1s\u0003JXK!Vf[i\u0017\u0015tGXl:\u0002XF\u001cD\r\u0010O\u0007Z\u001c\u000e\u0006O\u000ex@4&L}\u001f~\rR`^xO\u001c*FN~u(7xyLF#\u0016XX~Y*\u0003cD\u0018\u001a7'|z'\u001a\b\u001c&AI\u001f\u0018\u0003o?^F\u001bPv\u0007_D\u0011\u0011\u001dRC[\u0018\u0006}\u0003VD\u001cmgYZ\u001b\u0010PsBK^q";
      g[75] = "0z\u0010eIHo/\u0013$)Rl-\u00105H_pKV7OPg+\u0012.TA\u000bwV7\u0010Uz/\u0007;\u00129";
      g[76] = "m8\u0018\u0002[\u001700\u0012\u0007*K}e\u0010{fVow\u001aN[w\r%9`L^\u001f\u0019\u0004]Sjj8.\\kw\b =YN\u0011\u0014*2W\u0016cn\u0015C\u0007Er\t\u0014Duvg\u0017,3GK\u00132\u0015Epa_o\r1Skh39A\u0006Hc\u00142\u0004Utr\u0018\u0007B\u0007m\\iq\u0003\u0001ch\u001d.\">C\u00166s\u0014\u0006\u0012P3q~\u0002\u0010Eh%\u000fZAIjI";
      g[77] = "\u0019q\u000b:ACMxO3([\u0018`\u00112DiK%Ke(\u0002OwH9YZ\u001e{JU";
      g[78] = "\u0012\"S\"]nO*Y',2\u0002\u007fl~g5k\u000e\u007fAL\nM\u000e\\`W\u0010\u0010\u000f\u0005ZO2O\tE}k%\u0017\rlR\u001c\u0019n-hzO=o\u0003n|\u0013>c\u0017YUcjci\u000erJ\u001eJ\"SeI\u0019a\u0014\r.G\tJ4D'\u0010\u0007G(q&}\u0016b\fgYs'qnlZ\u0016\u0010s2\u0005\u001eEoIi_&\u0014)Lk5.IgK>\u0004r\u00106NS\t$GnB\"QuKl.";
      g[79] = "\u0014^\fA)G\u001fC\f[\u0013AC\u001d\t\u007fid1^\u000f\u0002~v+@m\u0001w\u0019\u0004q{]|n\u0002i]UTk.\u000bIbp\u001c\u0001^cvQa\u0014Uo]ui\u0001UU_ug\u001dJIc.f+^\u0000\u0001\"BUkW\u0001PY-|x\u0003Mf\u0012AlYbgWOi\u007fl\u0014SOIVYg\ns[</B\u001d\rSDmH\u0003N1";
      g[80] = "\u0013wS\u001fG\u0001\u001b-GJ=\u001aY>`?g\u001d\u001bjG)\\\u0013\u000bVQ+x0\u0012WW\u001fS\u0012K}aI\f\u001c\u0019\u007fY)V\u0006Lb\u0015\u0006W\u0016\u000e)F\u0006b\u001d6@F(L;NI\u0011\u000eq=\u001b|SIm=3*k=lF1UD+|8O^R$A\u001fLtO\u0014`8\u0012y\u00170t\u0013\u0013q\u0016vW\u0018I.Y\u0012\u0003BJ\u0012\u001b\u0013\r\u001a\u0018#GJ\\\u001fuuK\u0012S\u0002\u0014pUI\\\u007f";
      g[81] = "jPQ\n\u0001\u0011j\u0011QQd\u0004n\u0013U[d\u0013m\u0010Z\\\u0004Bx\u000f^7\u0006\u0012h\u0001OK\u000fBvU3";
      g[82] = "#G\f\u0000\u0012 `X\f\u0012q73K\u0014\u001a\u001d\u0005d\bD@KR9W\u0010\u0013\f3<IK\u001cqnd\\M\u0011\u000065PO}";
      g[83] = "6ASY\u000e>g\u0007V[dc2\u0005T\u0004\bQd@\t_T\u00066\u0001\t\u0002\u0016;oFS\u0005d";
      g[84] = "\u001f8\u000b\u000bWqK1O\u0002>i\u001e)\u0011\u0003R[NeKU>l\u000e:\u0014U\u000eu\u0014i\u0014d";
      g[85] = "sZ6-6N3O.oY\u001e0D3?4\u000eM\u001a>2'\t#@)>dt";
      g[86] = "\u001e\u0019v\u0006\t7D\u000ezEt3\\\u0011s\u0014tg^\u0011i\u0017N'K\t+x";
      g[87] = "]\t6\u0001zw\fO3\u0003\u0010*YM1\\|\u0018\t\u000e`\n\u0010s\u000eZhWa+_Vj;";
      g[88] = "D9I\t\u0007c]#\u001a\t66I8F\u000bZ\u0004\u001d|\u001fP6>@:O\u0007VoU%KlV.K!\u0017\\O4\u0018!&";
      g[89] = "(m\u0001`l''1\u0004rPb*(\u0003j+uGf\u000b 5uv:Rq0\u0018w3^u=)+j\u000fpP";
      g[90] = "Cz\u001f3/-C;\u001fhJ+\\-\u001b4J/D:\u0014e*~Q%\u0010\u000e'&^-\u0016nv3A)}c.<I/\u001d2;#MD";
      g[91] = "I|slkV_>`\"\u0016\u000eO8p:z<\u001du.e\u0016W\u0018/)1g\u000fI#+]";
      g[92] = "Qde\u0017&L\u0000\"`\u0015L\u0011U bJ #\u0005l8\u001cL\u0014E3g\u001c|\r_`g-";
      g[93] = "A\u001b\u0019V@\u0013\u001c\u0013\u0013S1OQF&\nzH8755Qw\u001e7\u0016\u0014JmC6O.RO\u001c0\u000f\tvXD4&&\u0001d=\u0014\"\u000eR@<:$\b\u000eC0.\u0013!~\u00170PD\u0006Wc\u0019\u001b\u0019\u0011Td2-GZZt\u0019\r\u000eS\rz\u0014\u0011;R`k15--nZ\"W&.\u000bm \u000bOj\u000eS\fQ\u0001\u0004\u000bC\u0013\u0018\u007fZT\u001a\u0018\u0007N\u0006\rK\u001djN\u0000^XE\u0017\u0005\u0007ZE}";
      g[94] = "=C\"N_@2\u001f'\\c\u0005?\u0006 D\u0018\u0012\u0018\t1S\u0018\u007fb\u001d}[\u000eN>D,^cO7H(SR\u0013n\u0019->";
      g[95] = ">.\u0005I~}jt\u0006uit()^\u0019[%ew\u0002J\ft07P\u001el%%(Tua}* R\u00150h5$9\u0018hg=\"YI}x9IS\u00120%&-\u0007H3\u0019";
      g[96] = "\"X\fDY\u0005s\u001e\tF3X&\u001c\u000b\u0019_jq\\[D\u0003=wZ\u0000G_L/\u000b\fE3";
      g[97] = "\u000el\u0011!?HQ9\u0012`_XI0\u0017q#^O]ThdS\t$Ux8E5";
      g[98] = "\u0011z\u0018R/\tLr\u0012W^U\u0001'\u001c\u0013fugB\u001a6'``O!\u0001\u0019\u000fiq\u0001\u0010fowtO\u0001=\b\u0014E%W\u0010JDy#Q\u0005@fU5$\u0000l\u0016r\u0011\u0007gjfT\f\u0013>QRTF71\tsO\u0018\u0001\u0018\u000eDt\u0002\u0003ootw\u000f\f9aCp\u0000'\u000e\f}p\u0010\"9\u000eqr\u0018n7\bJ1\u0014VfNO3~^;\u0000HfO\u0002bQM\u000bBT5\tAz\u001a\u00059\u000b-";
      g[99] = "\u0018\u0019;$3KI_>&Y\u0016\u001c]<y5$K\u001ag'fs\u001cE\"w2\u0013MP=sY";
      g[100] = "A\u0002H'EKV\u0006[++DF\u0017E\"Gv\u0010Q\u001e\u007f\u0013!\u001b\u000e\u0015 F\u0010GWD%+\u0011N[@(\u001aM\u0017\nEE";
      g[101] = "7YW+|TwZN`G\u000bg\u001fyb\u001f\u0007\u0006}iSx\n%Wsi\u0005\u0003'J\u0018l\u0002(\roYt\u0005\u0000\u000ePJS\"S.pO+xQ\u000fue-\u001d_\u0004\u0002lK\u001d(\u0016\u000eY\u007f\u001eW\bnV}\u000bR\u0011OkM\u000b\u001f+kWR~\u0004\u0011l\u0010Y\u0004\u0015\u0000U\u0017m.\u001e+PB` '\rQS\u0012z\u00173\nB`~R5])\"\"^.^\u0018~{\u000f+3Io(\u000bz\u0003Pu{\u000bK";
      g[102] = "e\u0010\u0010LB'sR\u0003\u0002?\u007fcT\u0013\u001aSM5\u0011NB\u0003\u001aeO\u0013\u0013X`uT\u001c\u0016?&4CJ\u0011N~eOH}";
      g[103] = "BETGAJ\u0016L\u0010N(RCTNOD`\u0011\u0013\u0014\u0015(\u000b\u0014C\u0017DYSEO\u0015(";
      g[104] = "u@\rw5E`GQ~^E`VVa2w4\u0012\u000f;f `NHo5@1[Wk^Xg\u0011Gm;M`MN\u0006";
      g[105] = "*-F*.P5*\u0006?PL)6\u00163<~{{NiPB|)G)mT>:\tToP5q\b:j@*8vk)X\u007f4\u0018n9G6J";
      g[106] = "V6P>:e\u000b>Z;K9Fk_B0g7\u001aWL\u0002.!8K`{\u0019\u000b8jR1\u0017\u0015\u0019Jf/;[\nt[1\u0019\ry\u0007=\n97 TEp\u00072\u001aKft\r\u000e:Vp\u0004$Wwr84\u0015\u0016<LB\u0000\u0013V\u001cN}\u0005$\u0004-S`\u0005\u001e.\u0004z^)\u0012[;n2(.;\u001d\u0006\u0002v%\u0012~]pr`\u0014)62.l\u000f*\u0007nw=\nG\\ew`\u0018#\b?t\\";
      g[107] = "mBF$t\u0004i\u0007@s\u001f\u0013=G^zs!j\u0000\u0005'&v=_@tt\u0016lJ_p\u001f";
      g[108] = "\u001c\u001eor:\u001bA\u0016ewKG\fCU\u000e\u001aIrRo\u0012-C@\f`.*_n>P+\u0007X|\u00015#6\u0018l$P2\u0007DX\u0006q1\u0002iO*pu*^]=13r]K=8\u0011.gk>Kv\u0010^\u001f\u0012h\u0011!Og4x\u0017\u001b{z\nO%(p[*n\u00177yN\u0011rqtdj\u000eLNv[XVb<r\u001e^\u0001\tr-P\u001c\rq0'N_o2\u007f7\u001b@\u001em*4Z ";
      g[109] = "\u0013BA$T\nNJK!%V\u0003\u001fbSEq@Qmw\u001fS~\u0003~\"FaKtEc\u0019U\u0015\u000fL_itulkEY\u007f\u001f~\u001b$F\n\u001fThXBpS\u000bzsZ\\P\u000b}|bIkx\u001aboR\u0011VK$[wwMAz_hc\u000eJAIv\u001eWuAeouhcCbwiXc\u0018\u0018JW\nLj\u001c\u000fQ]'#\u0014O\u0016SV|ALW3";
      g[110] = "4Yd\u0005Nmk\\u\u0001$4z\u0017^KY6k^_;I,\u001bF%@H<9X_\u0012a?\u0018Az1m\u00147PfDz>\u001dQf\u0015E/mGJ9F\u0012\u001dFU%c=hyVB\u0018!fP\\Jv=fU&C\u001d \u0014YF8@\u0014nAD6Y5\u0012\njCG:(tA&n?\u0004IY{\u00144f^vJHm7[\u001bD] mEuAM?$;";
   }

   static {
      long[] var21 = new long[]{
         6853290067283676264L,
         1572673692260837675L,
         -2067774130613205401L,
         7508730605941636394L,
         2993502222213151383L,
         8966878468550852448L,
         -2713468606761452318L,
         -7040764560649557059L,
         5636517290085595750L,
         170106874456522163L,
         -2527520588410547279L,
         1754048592740369851L,
         -3472068658503685467L,
         4897426644368683939L,
         -3446734156419959246L,
         -2780216252821026944L,
         2317544043896891212L,
         -7859741368624534345L,
         -2705626367883263412L,
         7896441840035170314L,
         8947182653869616966L,
         8350951802354718094L,
         -1252133636297928782L,
         1387900978657548345L,
         -2876489501995391876L,
         -1463721665709941355L,
         2712100063118454037L,
         -3548256184764164330L,
         381910227439988580L,
         2226404508629471522L,
         -49136991514927080L,
         -7723054881814240082L,
         8966502184516076818L,
         -4899860730655973648L,
         1394967262140012226L,
         -5456987728070454214L,
         -1149573597218748510L,
         3114777961179951497L,
         -7866662739987267833L,
         219553620656916630L,
         -80959638603442597L,
         -5581271368222101441L,
         -5567616241091850749L,
         -8270186969599846780L,
         555952206231188220L,
         -2530551895295241291L,
         -7916378570108626795L,
         -5515209393421390359L,
         -506401881826006682L
      };
      c = var21;
      Integer[] var22 = new Integer[49];
      d = var22;
      long[] var23 = new long[]{
         2942627795624091348L,
         8074393597277209277L,
         7468440094638232708L,
         393185942694805908L,
         5339349691460028872L,
         7687570232975405644L,
         5862505769351103005L,
         6070926614030340229L,
         3158155899004975432L,
         2244615244872762971L
      };
      e = var23;
      Long[] var24 = new Long[10];
      f = var24;
      Object[] var25 = new Object[]{
         "j<F\u000b}Hj<QWqGpwQIqRw\u0006\u0000\u0016#\u0019",
         "\u0013<\u0018\t!`\u0013<\u000fU-o\tw\u000fK-z\u000e\u0006^\u0014t;",
         "\u001fR\u0001V\u001a/\u0001Z\u001b\u0019}.\u0010A\u0016C[(",
         "N\u0016<zy,E\u0019-5\u0018\"N\u0012)o",
         "FI\u00006zxXA\u001ay\u0007hX",
         boolean.class,
         "-\\\u0000%s\u00193T\u001aj\u0011\u00054I",
         "IsA^?!Gz\u0006V8:\n{K\u0017\u0015\u0002pP\u001e\u0007n\u0019F\\\u0007Fe-lF-c\u000e\bUP\u0016\u0001$\u0018\u0013f\bx\u001c\u007fBC\u0017d\u0018\"]'\u0002_\u0002\u001buU(\u007f:\u0017~n[P%~Bo\u0016e2\u0005r@\u001b@e\t]c)y\u001f9Rr\u0004c\u0001=j\\\u000bW%\u0007hw\u001b\u0000\u000e\"AC\u0017\u0003g",
         "C&C@k'C&T\u001cg(YmT\u0002g=^\u001c\u0006]6w",
         "`\u0002\u001cp}\u0004~\n\u0006? \u0005x\u0006\u000b|}\"~\u0011\u000fp>",
         "\u0017y\\Q'M\tqF\u001ezL\u000f}K]'k\tjOQd\u001c?mC\\m]\u000f",
         float.class,
         int.class,
         "\u00109</h.\u00109+sd!\nr+md4\r\u0003z56",
         "mV\u0006p\u0003\u001amV\u0011,\u000f\u0015w\u001d\u00112\u000f\u0000plCh[D",
         "9<-9\u000e^9<:e\u0002Q#w:{\u0002D$\u0006h!U\u0006",
         "T(D sGT(S|\u007fHNcSb\u007f]I\u0012\u0001=.\u001a",
         "rV\bfa<rV\u001f:m3h\u001d\u001f$m&olM\u007f5l",
         "?'>Teo?')\bi`%l)\u0016iu\"\u001d{M14",
         "Zd12,wZd&n x@/&p mG^r(w",
         "\u0005s\u0002ar*\u0005s\u0015=~%\u001f8\u0015#~0\u0018I@w's",
         double.class,
         "\tP1h7Y\tP&4;V\u0013\u001b&*;C\u0014jtqc\u0006",
         "q\u001bAmTMz\u0014P\"3Oo\u001fPi\b",
         "gI3jaHi@tbfS$A9#NOO[QaAjgOx5e\u0012b\u001aOw^h|\u0014,Nikbg\u007fmLhkU/71eo\u001bLE_de\u001ei?^Sd\u007f~QEL\u007f\u007fWJ{\u007fdzvsxi[BEJp_:iOv;e2VvA]\u0016O{)\u007fB\u00179Ujp\u007f",
         "1gsxN\u00111gd$B\u001e+,d:B\u000b,]5e\u001b",
         ">Dd5{T5Kuz\u0011W!G~1",
         long.class,
         "\\948m\tR0s0j\u0012\u001f1>quVD\u001bW\fl\u0016}\u0005@113`\u0010J\u0011F\u0017v\u0010c'G+s\ftai\u0016a&t\u001bR\u0000\u00003R\u0012b4\u0000j\u007f6^\u0015bdub73x\u0014y;P$w\u001ejgf\rCnh1^\u000e\u0005\u0004b\u000fL\r\u0007\u001bx\u0002w\rh$jgl\u0003\u0006)n\u001dU",
         "\u000b<d\u000b?M\u00003uD\\@\u00155",
         "Z9O$i4Z9Xxe;@rXfe.G\u0003\n=4o",
         "EBmb\u0005H[Jw-MHA@ojDS\u0001sifOTLBof",
         "e\u0012]7-xe\u0012Jk!w\u007fYJu!bx(\u001f*x",
         "mwa\ftXfxpC\u001cXhwc",
         "r)m`-?| *h*$1!g)+'g;{=v\nt\u00040c\u0001 g 5up\"kt N\n\u001fe\r\u0006D0\u0015| %t=2].\u001b:-a|#,g'>n|.H\u0006a-!\u0002a\u0000>.'\u00059\u000f1O\"6~6'P\u0004\u0001O/\u001a~\u0019syv\u0018.u1h>\u0007g6(A7",
         "p{clqtp{t0}{j0t.}nmA%p(%",
         "@?R8*8@?Ed&7ZtEz&\"]\u0005\u0014%ra",
         ";6\u0010#\u001f\u001f5?W+\u0018\u0004x>\u001aj,8dcY\u0019\u001c\u0014.&\\\r9\u0006b\u001a\u000fz';\u000fam;\u00115:g\\#FC&\u001f\u0006\u001e\u0014\u001d<\u001dh$7\b82o\u00052\n`4U/';\u0004\u0015kv\u001d\u0004\u0018\u0019\u007f}:\u00028\u0017Q)<7\u000e\u0015G\u0005\u001e4%9p?\u000e2#\u001cQ%>32\u001a\u0007{%",
         "e,<\u0003D^e,+_HQ\u007fg+AHDx\u0016\u007f\u0019\u001d",
         "\u007f1",
         "\u0017,\\%HM\u0019%\u001b-OVT$Vlda\r\f\u0017$j\u00145$7{Me\u0015-#.o\u001aL\u000e\u0016#Xs\b~\u0005<\u0014L\u0018:\u001a\u001ehg4/\u0014\u000fcm8~\u0007\"cm\"\r\u0015\"@q\t(&\u000f`u?>\u001bplk++\u0019\tk\u0015H.\u001a\u001e\u0017{\u000e\u00198$FDN\u001cE\u0005mG.p7\u0005`",
         "\u000e\u0007eb*H\u0000\u000e\"j-SM\u000fo+.f\u0004\u000b>8\u0017V4\u0001>9*B\u0017#'6w\u0011\u0002\t\u007fx+B\u0019\u0017\u000fC\u0019RPU\u001eZ7PS/\u007f^\u0012m\u0010\u00172GzV:\u000f\u0003{.t(%']7T/V\u001eb\"N\u001bZ<a m\u0014%\nfs\u0011\n\u0003\u0001<\u0019\u0011\t/=;qv(22A,",
         "\u0014Ldc\u0019\u0016\u001aE#k\u001e\rWDn* =Nk\u001bX?\u000b6A{c\u0005\u0010?Q ?\u0016(\u0011d{z\u0005\u0000\u0011\u0019(@#\u0001(\u001e3}\b-\u0000e\u0019b<K#Ay_<\n\r`\u0001D\u001d\u0000?H\u000f@(\u000b\tPyV\u0011=>J\u001aH:?\u0001K\u007fV\u001a. \u0018\u001fo\u001b\u001d\u001a~\u0018]27\n\u001e,C\u001e",
         "\u0006^\u0019%:8\bW^-=#EV\u0013l;-]QM\rb1^_g\u0007\u0002\u0005\u001dQx1\u000b=Ym\u0007\u0003\u0018\u0019.tp#\u0014&\u0000Az\u007fa:!^Y=cg&}txf\u0004RaN{\u0019-R\b@!\n\u0003<svy!#;Xr\u0018\u0007\u0011<yb\nf\u0011\u001dW\u0004\u001d'\"\u0011i\u0002\u0011\u0010g#KTx5",
         "B\u0017\u0011\u0007xfB\u0017\u0006[tiX\\\u0006Et|_-W\u001f-?",
         "\u0001!ih,\u0013\u0018i{fE\u000b\bgpp)9Z& )E^\u0000+uzt\u0002Yzp\u0017",
         "Z7:~%\u001e\u000e>~wL\u0006[& v 4\tay!}c\u00070/ct\u001eL7+~L",
         "O5\u0006\"f\u0007\u000f \u001e`\tT\u0017;\"5uV\u0011J\u0003:8Y\u0011t\n0cCqv]70Q\u0000.\f;2=",
         "BU\u007fhu)CE#~I6\u0016U8\u0002s;\u001dL(b7\"\u0006]D",
         "\u001b\u000e\"JI\u0005\u0006\u0007:\u001e0\f\u0013\u001f<C\\>DRa\u0018\u000ei\u001e\u001e3A\u0001Y\u0007\u0004`A0W\u0001\u0002\"K\n\u0017\u0014\u001a`$",
         "3:4w`\u0005mr/i\u0006\u00013\u007f\u001dpz\u001b\td\u0019ua\t)\u0003gt6\u000582;-g\u0000U<.`=\u001e;9>\u007ft`",
         ">)\b\u000b8Hu.\f\u0016\u0000Pb?\u0007\u001elb6{\\@\u0000Xk=\u000e\u0012`\t~\"\nymQq*\f\u0019<Dn.g\u0014dKf(\u0007EqTbCV\u0013oG7>\u001d\u0014kZ\u000f",
         "6\u001eVP_\rb\u0017\u0012Y6\u00157\u000fLXZ'eH\u0010\u00036\u0014`\nSVK\r(\u0018]?",
         "e\u001dqaq%|P >\u001bO[\u0014\u001fTzvp\u000fs_&$a,\u0011A$DF\u000b*~~%\",)wj%F,teRFn2\u001e8dDV!'nfy]R$9UpQ\u000b\u0001\u007fWgF\u0003\u0013YCf@<\u007fO_x_S,\u007fis#/)XK[qU\u001f^[vU+><[m\u007f \u000e\u0005yq~\u00032yp!`WN5~-z\u0001\u007fi'|\u007fl",
         "\u0011\"5coME+qj\u0006U\u00103/kjgFqs1:0B6>7x^G&!~\u0006",
         "lk#\u001c\u0017\bny>Lf\\='\u0012`7RC6(|\u0000Xqh'@\u0007D_Z\u0017E*CMerM\u001b\u0003]@\u0017\\*_ib6_/r~N7\u001b\u0007ElYv]_FzY\u007f\u007f\u0003|ZZ\f\u0018=E.v/\u007f\fTVP?y6`Kn\bK\u0005kjN)y\u001ab\u007fu5\u001fY\u007f[j\u000b \u000f\u0001v1$\u0018^Gs3N\u001c\u0000K-i6^\nUn\u000b",
         "W\u000fJtQ3\u0003UIHF:A\b\u0011$tn\u0005RHt#gXX\u0013%\u0012;\u0001\t\u0016H",
         "b#}B\u0019Y )c\u0001{@\"(u\u0017\u0007F$E6\u000e@Kb<7\u001e\u001c]^",
         "N\u0004J^suW\u001e\u0019^B C\u0005E\\.\u0012\u0017F\u0014\u0007zEC\u001d[R)%\u0012\bDVB",
         "[KP\u0001\u0007q\u0004\u001eS@gi\f\u0016,\u0002\ff\t\u0016LF\u0015}\u0018z\u0010\u0002\f9\f\u000bHS\u0000;`",
         "i\u001e$\u0002m83\t(A\u0010?:\u001bEF{0?\u001b%\u0002b+.wz\u0015q(+\u0019 \u0002}kV",
         "ze*CXHg4kL1W6y\tOKrV1l\u001d\u007f^s76NpmB\u0005!W\\Ly>\u0011F\f\u0002$8\"Mi`dd\u0018qaU{<k\u0012P\u0003&5\u001fhVuzk(hk]W?<PUCv\u001f\u000f`i}]\u000ek\u0012XRg2\u0010Ro{@61n{lE\u0012/\u001ctKf\u00127-\u0001W*0>\u001c]\u000e{5S\u001dT\u0002\u007f8bA\rSzU",
         "i\f\u0017\b/\u001e=V\u001448\u0017\u007f\u000bLX\nC;S\u001b\r]\u0002=[M\u000b8\u0018y\u001a+^:F?\u0019O\n`E\u0003",
         "iw<!w0=~x(\u001e(hf&)r\u001a9'}t#Mh{*#%?; \u007f2\u001e ad/%~qt{+N",
         "u+Ov^z$mJt4'qoH+X\u0015&(\u0013v\rBqwV%_\" bI!4",
         "zob(\u0001Tz.bsdG~\u001dmz\u001eVt*\u0000x\u0000Ep:`)\u0015ZtQmq\u001aRr1<d\u0005V\u0019",
         "=?S\u0003jj9zUT\u0001}m:K]mO:}\u0010\u00031\u0018m\"USjx<7JW\u0001",
         "4!Yxx3eg\\z\u0012n0e^%~\\`&\u0001{\u00127gr\u0007.co6~\u0005B",
         "'Gzq+0~\u0000 vYh#C'w5Zs\u0003| Y=+\u000f\"}har^'\u001025-\u000e:-$w>@G",
         "z\n\u0005p>@{\u001aYf\u0002Y*\u0001xwrECF\u0004q;U2\u001eU}99",
         "7CT\u0017$mcJ\u0010\u001eMu6RN\u001f!Gd\u0015\u0013GM~<\u001eP\u00064a;^Ex",
         "q7\u0013{WBur\u0015,<U!2\u000b%PgvuP{\u00030!*\u0015+WPp?\n/<",
         "iK\u0011_|P=BUV\u0015HhZ\u000bWyz;\u0016[\u000f%-9\u001c\u0000\ty\\aM\f\u000b\u0015",
         "'x\u0010E(`x>\u0005WAo!%\u0007} w=\u001f\u000f{&v,'\u00057#g',\u0014K*79xhZ%u/(\b\u000b0j+C",
         "\u0014 Q]D\u0015\\xXN%\u0014A1cgt\u001a? Y{C\u0010\r~VGD\f#LfBi\u000b1s\u0003JXK!Vf[i\u0017\u0015tGXl:\u0002XF\u001cD\r\u0010O\u0007Z\u001c\u000e\u0006O\u000ex@4&L}\u001f~\rR`^xO\u001c*FN~u(7xyLF#\u0016XX~Y*\u0003cD\u0018\u001a7'|z'\u001a\b\u001c&AI\u001f\u0018\u0003o?^F\u001bPv\u0007_D\u0011\u0011\u001dRC[\u0018\u0006}\u0003VD\u001cmgYZ\u001b\u0010PsBK^q",
         "0z\u0010eIHo/\u0013$)Rl-\u00105H_pKV7OPg+\u0012.TA\u000bwV7\u0010Uz/\u0007;\u00129",
         "m8\u0018\u0002[\u001700\u0012\u0007*K}e\u0010{fVow\u001aN[w\r%9`L^\u001f\u0019\u0004]Sjj8.\\kw\b =YN\u0011\u0014*2W\u0016cn\u0015C\u0007Er\t\u0014Duvg\u0017,3GK\u00132\u0015Epa_o\r1Skh39A\u0006Hc\u00142\u0004Utr\u0018\u0007B\u0007m\\iq\u0003\u0001ch\u001d.\">C\u00166s\u0014\u0006\u0012P3q~\u0002\u0010Eh%\u000fZAIjI",
         "\u0019q\u000b:ACMxO3([\u0018`\u00112DiK%Ke(\u0002OwH9YZ\u001e{JU",
         "\u0012\"S\"]nO*Y',2\u0002\u007fl~g5k\u000e\u007fAL\nM\u000e\\`W\u0010\u0010\u000f\u0005ZO2O\tE}k%\u0017\rlR\u001c\u0019n-hzO=o\u0003n|\u0013>c\u0017YUcjci\u000erJ\u001eJ\"SeI\u0019a\u0014\r.G\tJ4D'\u0010\u0007G(q&}\u0016b\fgYs'qnlZ\u0016\u0010s2\u0005\u001eEoIi_&\u0014)Lk5.IgK>\u0004r\u00106NS\t$GnB\"QuKl.",
         "\u0014^\fA)G\u001fC\f[\u0013AC\u001d\t\u007fid1^\u000f\u0002~v+@m\u0001w\u0019\u0004q{]|n\u0002i]UTk.\u000bIbp\u001c\u0001^cvQa\u0014Uo]ui\u0001UU_ug\u001dJIc.f+^\u0000\u0001\"BUkW\u0001PY-|x\u0003Mf\u0012AlYbgWOi\u007fl\u0014SOIVYg\ns[</B\u001d\rSDmH\u0003N1",
         "\u0013wS\u001fG\u0001\u001b-GJ=\u001aY>`?g\u001d\u001bjG)\\\u0013\u000bVQ+x0\u0012WW\u001fS\u0012K}aI\f\u001c\u0019\u007fY)V\u0006Lb\u0015\u0006W\u0016\u000e)F\u0006b\u001d6@F(L;NI\u0011\u000eq=\u001b|SIm=3*k=lF1UD+|8O^R$A\u001fLtO\u0014`8\u0012y\u00170t\u0013\u0013q\u0016vW\u0018I.Y\u0012\u0003BJ\u0012\u001b\u0013\r\u001a\u0018#GJ\\\u001fuuK\u0012S\u0002\u0014pUI\\\u007f",
         "jPQ\n\u0001\u0011j\u0011QQd\u0004n\u0013U[d\u0013m\u0010Z\\\u0004Bx\u000f^7\u0006\u0012h\u0001OK\u000fBvU3",
         "#G\f\u0000\u0012 `X\f\u0012q73K\u0014\u001a\u001d\u0005d\bD@KR9W\u0010\u0013\f3<IK\u001cqnd\\M\u0011\u000065PO}",
         "6ASY\u000e>g\u0007V[dc2\u0005T\u0004\bQd@\t_T\u00066\u0001\t\u0002\u0016;oFS\u0005d",
         "\u001f8\u000b\u000bWqK1O\u0002>i\u001e)\u0011\u0003R[NeKU>l\u000e:\u0014U\u000eu\u0014i\u0014d",
         "sZ6-6N3O.oY\u001e0D3?4\u000eM\u001a>2'\t#@)>dt",
         "\u001e\u0019v\u0006\t7D\u000ezEt3\\\u0011s\u0014tg^\u0011i\u0017N'K\t+x",
         "]\t6\u0001zw\fO3\u0003\u0010*YM1\\|\u0018\t\u000e`\n\u0010s\u000eZhWa+_Vj;",
         "D9I\t\u0007c]#\u001a\t66I8F\u000bZ\u0004\u001d|\u001fP6>@:O\u0007VoU%KlV.K!\u0017\\O4\u0018!&",
         "(m\u0001`l''1\u0004rPb*(\u0003j+uGf\u000b 5uv:Rq0\u0018w3^u=)+j\u000fpP",
         "Cz\u001f3/-C;\u001fhJ+\\-\u001b4J/D:\u0014e*~Q%\u0010\u000e'&^-\u0016nv3A)}c.<I/\u001d2;#MD",
         "I|slkV_>`\"\u0016\u000eO8p:z<\u001du.e\u0016W\u0018/)1g\u000fI#+]",
         "Qde\u0017&L\u0000\"`\u0015L\u0011U bJ #\u0005l8\u001cL\u0014E3g\u001c|\r_`g-",
         "A\u001b\u0019V@\u0013\u001c\u0013\u0013S1OQF&\nzH8755Qw\u001e7\u0016\u0014JmC6O.RO\u001c0\u000f\tvXD4&&\u0001d=\u0014\"\u000eR@<:$\b\u000eC0.\u0013!~\u00170PD\u0006Wc\u0019\u001b\u0019\u0011Td2-GZZt\u0019\r\u000eS\rz\u0014\u0011;R`k15--nZ\"W&.\u000bm \u000bOj\u000eS\fQ\u0001\u0004\u000bC\u0013\u0018\u007fZT\u001a\u0018\u0007N\u0006\rK\u001djN\u0000^XE\u0017\u0005\u0007ZE}",
         "=C\"N_@2\u001f'\\c\u0005?\u0006 D\u0018\u0012\u0018\t1S\u0018\u007fb\u001d}[\u000eN>D,^cO7H(SR\u0013n\u0019->",
         ">.\u0005I~}jt\u0006uit()^\u0019[%ew\u0002J\ft07P\u001el%%(Tua}* R\u00150h5$9\u0018hg=\"YI}x9IS\u00120%&-\u0007H3\u0019",
         "\"X\fDY\u0005s\u001e\tF3X&\u001c\u000b\u0019_jq\\[D\u0003=wZ\u0000G_L/\u000b\fE3",
         "\u000el\u0011!?HQ9\u0012`_XI0\u0017q#^O]ThdS\t$Ux8E5",
         "\u0011z\u0018R/\tLr\u0012W^U\u0001'\u001c\u0013fugB\u001a6'``O!\u0001\u0019\u000fiq\u0001\u0010fowtO\u0001=\b\u0014E%W\u0010JDy#Q\u0005@fU5$\u0000l\u0016r\u0011\u0007gjfT\f\u0013>QRTF71\tsO\u0018\u0001\u0018\u000eDt\u0002\u0003ootw\u000f\f9aCp\u0000'\u000e\f}p\u0010\"9\u000eqr\u0018n7\bJ1\u0014VfNO3~^;\u0000HfO\u0002bQM\u000bBT5\tAz\u001a\u00059\u000b-",
         "\u0018\u0019;$3KI_>&Y\u0016\u001c]<y5$K\u001ag'fs\u001cE\"w2\u0013MP=sY",
         "A\u0002H'EKV\u0006[++DF\u0017E\"Gv\u0010Q\u001e\u007f\u0013!\u001b\u000e\u0015 F\u0010GWD%+\u0011N[@(\u001aM\u0017\nEE",
         "7YW+|TwZN`G\u000bg\u001fyb\u001f\u0007\u0006}iSx\n%Wsi\u0005\u0003'J\u0018l\u0002(\roYt\u0005\u0000\u000ePJS\"S.pO+xQ\u000fue-\u001d_\u0004\u0002lK\u001d(\u0016\u000eY\u007f\u001eW\bnV}\u000bR\u0011OkM\u000b\u001f+kWR~\u0004\u0011l\u0010Y\u0004\u0015\u0000U\u0017m.\u001e+PB` '\rQS\u0012z\u00173\nB`~R5])\"\"^.^\u0018~{\u000f+3Io(\u000bz\u0003Pu{\u000bK",
         "e\u0010\u0010LB'sR\u0003\u0002?\u007fcT\u0013\u001aSM5\u0011NB\u0003\u001aeO\u0013\u0013X`uT\u001c\u0016?&4CJ\u0011N~eOH}",
         "BETGAJ\u0016L\u0010N(RCTNOD`\u0011\u0013\u0014\u0015(\u000b\u0014C\u0017DYSEO\u0015(",
         "u@\rw5E`GQ~^E`VVa2w4\u0012\u000f;f `NHo5@1[Wk^Xg\u0011Gm;M`MN\u0006",
         "*-F*.P5*\u0006?PL)6\u00163<~{{NiPB|)G)mT>:\tToP5q\b:j@*8vk)X\u007f4\u0018n9G6J",
         "V6P>:e\u000b>Z;K9Fk_B0g7\u001aWL\u0002.!8K`{\u0019\u000b8jR1\u0017\u0015\u0019Jf/;[\nt[1\u0019\ry\u0007=\n97 TEp\u00072\u001aKft\r\u000e:Vp\u0004$Wwr84\u0015\u0016<LB\u0000\u0013V\u001cN}\u0005$\u0004-S`\u0005\u001e.\u0004z^)\u0012[;n2(.;\u001d\u0006\u0002v%\u0012~]pr`\u0014)62.l\u000f*\u0007nw=\nG\\ew`\u0018#\b?t\\",
         "mBF$t\u0004i\u0007@s\u001f\u0013=G^zs!j\u0000\u0005'&v=_@tt\u0016lJ_p\u001f",
         "\u001c\u001eor:\u001bA\u0016ewKG\fCU\u000e\u001aIrRo\u0012-C@\f`.*_n>P+\u0007X|\u00015#6\u0018l$P2\u0007DX\u0006q1\u0002iO*pu*^]=13r]K=8\u0011.gk>Kv\u0010^\u001f\u0012h\u0011!Og4x\u0017\u001b{z\nO%(p[*n\u00177yN\u0011rqtdj\u000eLNv[XVb<r\u001e^\u0001\tr-P\u001c\rq0'N_o2\u007f7\u001b@\u001em*4Z ",
         "\u0013BA$T\nNJK!%V\u0003\u001fbSEq@Qmw\u001fS~\u0003~\"FaKtEc\u0019U\u0015\u000fL_itulkEY\u007f\u001f~\u001b$F\n\u001fThXBpS\u000bzsZ\\P\u000b}|bIkx\u001aboR\u0011VK$[wwMAz_hc\u000eJAIv\u001eWuAeouhcCbwiXc\u0018\u0018JW\nLj\u001c\u000fQ]'#\u0014O\u0016SV|ALW3",
         "4Yd\u0005Nmk\\u\u0001$4z\u0017^KY6k^_;I,\u001bF%@H<9X_\u0012a?\u0018Az1m\u00147PfDz>\u001dQf\u0015E/mGJ9F\u0012\u001dFU%c=hyVB\u0018!fP\\Jv=fU&C\u001d \u0014YF8@\u0014nAD6Y5\u0012\njCG:(tA&n?\u0004IY{\u00144f^vJHm7[\u001bD] mEuAM?$;"
      };
      g = var25;
      String[] var26 = new String[111];
      var26[5] = "java/lang/Boolean";
      var26[11] = "java/lang/Float";
      var26[12] = "java/lang/Integer";
      var26[21] = "java/lang/Double";
      var26[27] = "java/lang/Long";
      h = var26;
      float[] var10000 = new float[3];
      int var18 = 1070554153;
      var10000[0] = 1.62F;
      int var19 = 1067618140;
      var10000[1] = 1.27F;
      int var20 = 1053609165;
      var10000[2] = 0.4F;
      m$$uIOeLU0fLu1emyLUBl1pG2iSTZEMHx2n6KGaCb0HMJIuNbe2WA3u7DDxedVCd1GvFeGSRDuFaw8ZXH5wC3ZAiTjsOcHCTZ9oA = var10000;
   }
}

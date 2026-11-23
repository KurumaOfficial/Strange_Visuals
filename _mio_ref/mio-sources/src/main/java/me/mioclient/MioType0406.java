package me.mioclient;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiConsumer;
import java.util.function.Predicate;
import me.mioclient.mixin.MioContract1964;
import me.mioclient.mixin.MioContract1966;
import me.mioclient.portable.NativeBridge;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.network.PendingUpdateManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ExperienceOrbEntity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.ArrowEntity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.entity.projectile.thrown.ExperienceBottleEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkLoadDistanceS2CPacket;
import net.minecraft.network.packet.s2c.play.GameJoinS2CPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.EntityView;
import net.minecraft.world.World;

public final class MioType0406 implements MioContract1416 {
   private static AntiCheatModule m$$r8g8Mxvk5lQzsT9rM6zql8kk5gyDbeENxLVHik6SVz6dymSDOxOIdLCNUebYLqJdnG1P1eXZ90oOHn6qyXtwZ3ct2trnGrGkP;
   private final List m$$lnM86yjOF8NwJdRW08txHwVCpPGWoMglQpCAqccpYAooKxZrQiMiYPyndOQ5N7nFIDb6fBLq5SZ5A1hlyR04j9eOhgJPpUDpq;
   private final Map m$$BoQfvwMIlL37h60wewGjBICwx2gOPqUHoJt8erlPcmb3KaNLEDx8AEVtcxIppge9YGykXDD6m6ywTWjLTZ8Q22mzbzwMMEUcw;
   private final Set m$$J1ElKL7anv9gQwmiytGvwuJxfVkedVEXkRNX1dYjdjY6mY71UmJypfeamGJ721Z25sWrc7Nr8PlKf4X37eyNs6ZReJEVwBUfR;
   private final Set m$$hh1nyBL1OGWgcTKMJ5mFhkxFeM5uj7h2smMK4JrsSpsJXgZ6UyNrPUpLmR5DOupyW8tZXxq4OSIIGgpgzCkTijxYet7L0M5mO;
   private final Map m$$NXoeZOLTcfvkcuvis6RuJOtXMHCU9KsKESSGnfuCTmQr22wj3VC8OVwsda2pIKIVpYghDls653LP0XTQO6w9oltDnOdFDiMmj;
   private final Map m$$NiXmTdW1arZLFwps8wwzKZSdhDxlc6mkY8Q6U7kfgTxNvPoXRnQC4ugzI7kkENFgH8x6e7fuWhK5J3gEnUrUm5qz5eTbXdZTM;
   @Deprecated
   private BlockPos unconfirmedBreak;
   private BlockPos m$$hzdbPl8CtamTN2BJ3UaD5y687PChIsLYee1FoWPxgi8Af2lkwSNG9KkKAXRr7SruZrQYbLolz518IalFqvLsCJ1q6vot27OjX;
   private final MioType0557 m$$kMQa1tv8ggLhgKLFcvhqZVCkcuLQiSg7Jb3u8Ys8pcgZex7aCnn3DsiAsqrN7nsKT9ejSrgIKctDKMgNfuUcqXpBFxhZEDQ8j;
   private final MioType0557 m$$w3MJyaktSQLW8lgLCoTqOQBAwgshAp34vrm2SmjYFe9uz9664VqqBW1Mcl1grJXAy9GEFJ1lms6lDgCPpI5p9kBWRa314fhwq;
   private MioEnum1200 m$$f5oAW3WoQcZKGDbEKJYUtzuuYRogkD9AmE1yo5txfrbkQWkspGEUALIpbCN0Bgjme2zM6qFZRHLJuTn4oVhkxp57UgaEAEVlJ;
   private ItemStack m$$R4bQeqRUCFcw3uaYet075iwaXwBUsZcHYzWGeUkYGGKdUt6Hg5krcnYRxPuZlxeeGYO2Us5FmZtwjy5YPcYjMOrW7XBzQ7WnP;
   private ItemStack m$$2zYqD5diUjm9JRIYuegOE70FE6j3zhZv2LlWzrtQhPC92SMVUS38VnLktWHfisdyk2pij0RaJqmF1HIu0sVtSBqP3t1yGBzMq;
   private int m$$HWSFX4uHL9x8BuXQ1R5U4Jm7hF2dbOlFmlFXWXE1Kav5T2iTZbPQcr3XVDoiTO9hr6EaHs1uIiNkVZGkkQESb17ZogeMb4hNY;
   private static int protectionSeed = 576000159;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   public MioType0406() {
      ArrayList var1 = new ArrayList();
      this.m$$lnM86yjOF8NwJdRW08txHwVCpPGWoMglQpCAqccpYAooKxZrQiMiYPyndOQ5N7nFIDb6fBLq5SZ5A1hlyR04j9eOhgJPpUDpq = Collections.synchronizedList(var1);
      HashMap var2 = new HashMap();
      this.m$$BoQfvwMIlL37h60wewGjBICwx2gOPqUHoJt8erlPcmb3KaNLEDx8AEVtcxIppge9YGykXDD6m6ywTWjLTZ8Q22mzbzwMMEUcw = Collections.synchronizedMap(var2);
      HashSet var3 = new HashSet();
      this.m$$J1ElKL7anv9gQwmiytGvwuJxfVkedVEXkRNX1dYjdjY6mY71UmJypfeamGJ721Z25sWrc7Nr8PlKf4X37eyNs6ZReJEVwBUfR = Collections.synchronizedSet(var3);
      HashSet var4 = new HashSet();
      this.m$$hh1nyBL1OGWgcTKMJ5mFhkxFeM5uj7h2smMK4JrsSpsJXgZ6UyNrPUpLmR5DOupyW8tZXxq4OSIIGgpgzCkTijxYet7L0M5mO = Collections.synchronizedSet(var4);
      HashMap var5 = new HashMap();
      this.m$$NXoeZOLTcfvkcuvis6RuJOtXMHCU9KsKESSGnfuCTmQr22wj3VC8OVwsda2pIKIVpYghDls653LP0XTQO6w9oltDnOdFDiMmj = Collections.synchronizedMap(var5);
      this.m$$NiXmTdW1arZLFwps8wwzKZSdhDxlc6mkY8Q6U7kfgTxNvPoXRnQC4ugzI7kkENFgH8x6e7fuWhK5J3gEnUrUm5qz5eTbXdZTM = new ConcurrentHashMap();
      this.unconfirmedBreak = null;
      this.m$$hzdbPl8CtamTN2BJ3UaD5y687PChIsLYee1FoWPxgi8Af2lkwSNG9KkKAXRr7SruZrQYbLolz518IalFqvLsCJ1q6vot27OjX = null;
      this.m$$kMQa1tv8ggLhgKLFcvhqZVCkcuLQiSg7Jb3u8Ys8pcgZex7aCnn3DsiAsqrN7nsKT9ejSrgIKctDKMgNfuUcqXpBFxhZEDQ8j = new MioType0557();
      this.m$$w3MJyaktSQLW8lgLCoTqOQBAwgshAp34vrm2SmjYFe9uz9664VqqBW1Mcl1grJXAy9GEFJ1lms6lDgCPpI5p9kBWRa314fhwq = new MioType0557();
      this.m$$f5oAW3WoQcZKGDbEKJYUtzuuYRogkD9AmE1yo5txfrbkQWkspGEUALIpbCN0Bgjme2zM6qFZRHLJuTn4oVhkxp57UgaEAEVlJ = MioEnum1200.OVERWORLD;
      MioType0406 var7 = this;
      MioType0280 var6 = m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
      var6.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var7);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1042 var1) {
      Map var2 = this.m$$BoQfvwMIlL37h60wewGjBICwx2gOPqUHoJt8erlPcmb3KaNLEDx8AEVtcxIppge9YGykXDD6m6ywTWjLTZ8Q22mzbzwMMEUcw;
      var2.clear();
      Set var3 = this.m$$J1ElKL7anv9gQwmiytGvwuJxfVkedVEXkRNX1dYjdjY6mY71UmJypfeamGJ721Z25sWrc7Nr8PlKf4X37eyNs6ZReJEVwBUfR;
      var3.clear();
      List var4 = this.m$$lnM86yjOF8NwJdRW08txHwVCpPGWoMglQpCAqccpYAooKxZrQiMiYPyndOQ5N7nFIDb6fBLq5SZ5A1hlyR04j9eOhgJPpUDpq;
      var4.clear();
      Map var5 = this.m$$NXoeZOLTcfvkcuvis6RuJOtXMHCU9KsKESSGnfuCTmQr22wj3VC8OVwsda2pIKIVpYghDls653LP0XTQO6w9oltDnOdFDiMmj;
      var5.clear();
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = 200)
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1257 var1) {
      Set var2 = this.m$$hh1nyBL1OGWgcTKMJ5mFhkxFeM5uj7h2smMK4JrsSpsJXgZ6UyNrPUpLmR5DOupyW8tZXxq4OSIIGgpgzCkTijxYet7L0M5mO;
      var2.clear();
      int var3 = 839718121;
      this.m$$f5oAW3WoQcZKGDbEKJYUtzuuYRogkD9AmE1yo5txfrbkQWkspGEUALIpbCN0Bgjme2zM6qFZRHLJuTn4oVhkxp57UgaEAEVlJ = MioType1312.m$$wLrtdS8zdYrmSPi2HLli3xT0PW3dfPQHKJlvIxBZZvmjTJCtahB6Hs1OEe2QruubxS2jWuIa1HNkcdAg28nyW0JQZCdBELSZI(
         var3
      );
      int var5 = -74477281;
      MioType0406 var4 = this;
      var4.m$$JFPi7iynUD0VGvZqbDz0VuGAG1VLGgnJd354DBNbtU4Vu4l1XWuDaq2SAGWm8JGfNC3gm2Sqi7dj6Pzjyv81EN6Ls6vdof120(var5);
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = -200)
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      Set var9 = this.m$$hh1nyBL1OGWgcTKMJ5mFhkxFeM5uj7h2smMK4JrsSpsJXgZ6UyNrPUpLmR5DOupyW8tZXxq4OSIIGgpgzCkTijxYet7L0M5mO;
      var9.clear();
      int var13 = -1642444778;
      long var11 = 150L;
      MioType0557 var10 = this.m$$kMQa1tv8ggLhgKLFcvhqZVCkcuLQiSg7Jb3u8Ys8pcgZex7aCnn3DsiAsqrN7nsKT9ejSrgIKctDKMgNfuUcqXpBFxhZEDQ8j;
      if (var10.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var11, var13)) {
         this.unconfirmedBreak = null;
      }

      int var17 = -1642444778;
      long var15 = 150L;
      MioType0557 var14 = this.m$$w3MJyaktSQLW8lgLCoTqOQBAwgshAp34vrm2SmjYFe9uz9664VqqBW1Mcl1grJXAy9GEFJ1lms6lDgCPpI5p9kBWRa314fhwq;
      if (var14.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var15, var17)) {
         this.m$$hzdbPl8CtamTN2BJ3UaD5y687PChIsLYee1FoWPxgi8Af2lkwSNG9KkKAXRr7SruZrQYbLolz518IalFqvLsCJ1q6vot27OjX = null;
      }

      Set var10000 = this.m$$J1ElKL7anv9gQwmiytGvwuJxfVkedVEXkRNX1dYjdjY6mY71UmJypfeamGJ721Z25sWrc7Nr8PlKf4X37eyNs6ZReJEVwBUfR;
      Predicate<BlockPos> lambdaLocal19 = var0 -> {
         ClientPlayerEntity var1x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         BlockPos var10001x = ((Entity)var1x).getBlockPos();
         long var2 = 4638707616191610880L;
         double var6 = 128.0;
         BlockPos var5x = var10001x;
         BlockPos var4x = var0;
         return !((Vec3i)var4x).isWithinDistance((Vec3i)var5x, var6);
      };
      Set var18 = var10000;
      var18.removeIf(lambdaLocal19);
      synchronized (this.m$$BoQfvwMIlL37h60wewGjBICwx2gOPqUHoJt8erlPcmb3KaNLEDx8AEVtcxIppge9YGykXDD6m6ywTWjLTZ8Q22mzbzwMMEUcw) {
         ArrayList var3 = new ArrayList();
         Map var20 = this.m$$BoQfvwMIlL37h60wewGjBICwx2gOPqUHoJt8erlPcmb3KaNLEDx8AEVtcxIppge9YGykXDD6m6ywTWjLTZ8Q22mzbzwMMEUcw;
         Set var21 = var20.entrySet();
         Iterator var4 = var21.iterator();

         label53:
         while (true) {
            Iterator var22 = var4;
            if (!var22.hasNext()) {
               ArrayList var30 = var3;
               var4 = var30.iterator();

               while (true) {
                  Iterator var31 = var4;
                  if (!var31.hasNext()) {
                     break label53;
                  }

                  Iterator var32 = var4;
                  BlockPos var56 = (BlockPos)var32.next();
                  BlockPos var34 = var56;
                  Map var33 = this.m$$BoQfvwMIlL37h60wewGjBICwx2gOPqUHoJt8erlPcmb3KaNLEDx8AEVtcxIppge9YGykXDD6m6ywTWjLTZ8Q22mzbzwMMEUcw;
                  var33.remove(var34);
               }
            }

            Iterator var23 = var4;
            Entry var5 = (Entry)var23.next();
            long var57 = System.currentTimeMillis();
            Entry var24 = var5;
            MioType0990 var10001 = (MioType0990)var24.getValue();
            int var26 = -631038404;
            MioType0990 var25 = var10001;
            if (var57 > var25.m$$GKjDjtZkpGZ1bfskOQEQKGbk2B0oiJPDoVu5I9vD3UvSkvf7L0mJvSNwrbk6og4UkIJlwXXukgTGJnzh42CC70JS5YEtWwDcY(var26) + 250L) {
               Entry var27 = var5;
               BlockPos var29 = (BlockPos)var27.getKey();
               ArrayList var28 = var3;
               var28.add(var29);
            }
         }
      }

      int var36 = -1464033906;
      MioType0406 var35 = this;
      synchronized (var35.m$$4ABRMzXKitflrqG0VngWmqpA4tDvIUy7It76vOabngpShTSTU67u0xFDfMCHtq5DMX6Pwi1KJoc98fYPfDJGq4uuboAyJwkFE(var36)) {
         List var37 = this.m$$lnM86yjOF8NwJdRW08txHwVCpPGWoMglQpCAqccpYAooKxZrQiMiYPyndOQ5N7nFIDb6fBLq5SZ5A1hlyR04j9eOhgJPpUDpq;
         var37.clear();
         List var58 = this.m$$lnM86yjOF8NwJdRW08txHwVCpPGWoMglQpCAqccpYAooKxZrQiMiYPyndOQ5N7nFIDb6fBLq5SZ5A1hlyR04j9eOhgJPpUDpq;
         int var38 = -1561918581;
         List var40 = MioType1312.m$$w1HEnoVgfYTB1ixiZcKPnW9Gh2GiIH8aPHK8lVGcIwllzmVIOmr8q2c9RxlZfSxacN3h79QbPhGQaVzvIXxIbPKJlzCBvH2xg(var38);
         List var39 = var58;
         var39.addAll(var40);
         List var59 = this.m$$lnM86yjOF8NwJdRW08txHwVCpPGWoMglQpCAqccpYAooKxZrQiMiYPyndOQ5N7nFIDb6fBLq5SZ5A1hlyR04j9eOhgJPpUDpq;
         Predicate<BlockEntity> lambdaLocal42 = Objects::isNull;
         List var41 = var59;
         var41.removeIf(lambdaLocal42);
      }

      synchronized (this.m$$NXoeZOLTcfvkcuvis6RuJOtXMHCU9KsKESSGnfuCTmQr22wj3VC8OVwsda2pIKIVpYghDls653LP0XTQO6w9oltDnOdFDiMmj) {
         Map var60 = this.m$$NXoeZOLTcfvkcuvis6RuJOtXMHCU9KsKESSGnfuCTmQr22wj3VC8OVwsda2pIKIVpYghDls653LP0XTQO6w9oltDnOdFDiMmj;
         BiConsumer<BlockPos, MioType0198> lambdaLocal44 = (var0, var1x) -> {
            int var3x = -2062780187;
            MioType0198 var2 = var1x;
            if (var2.m$$goM53b4lwb4Ye8Kd0ejenOQ8idDvie6yGNwya7DOKBgCx99TLOpFO2r3Wds9uOH1dsBnkQV5VvouOF1ctPQc0LK8ZzPMoihaU(var3x)) {
               ClientWorld var10000x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
               int var5x = 1924946502;
               MioType0198 var4x = var1x;
               BlockPos var10001x = var4x.m$$Wtgcd8UMKPut6eOC1L8X0f20rWdYbV1hn8iUT6SwgojROcAvsmGRl1GorL7Jiki94C0qf7vkp9LFqY7TZ74ALYkdEX3eO1TLO(var5x);
               int var7 = 1835245280;
               MioType0198 var6 = var1x;
               BlockState var10x = var6.m$$9gyJ6nzEZPsviw4Y8Q9l9ZOwwV474rKWBWEe0WYZktrgh4LpOG1aV4FaYcNQDke0TD2qCobAtSorPEmtSKwOCnINWYj6e9N2C(var7);
               BlockPos var9x = var10001x;
               ClientWorld var8 = var10000x;
               ((World)var8).setBlockState(var9x, var10x);
            }
         };
         Map var43 = var60;
         var43.forEach(lambdaLocal44);
         Map var45 = this.m$$NXoeZOLTcfvkcuvis6RuJOtXMHCU9KsKESSGnfuCTmQr22wj3VC8OVwsda2pIKIVpYghDls653LP0XTQO6w9oltDnOdFDiMmj;
         var10000 = var45.entrySet();
         Predicate<Entry> lambdaLocal47 = var0 -> {
            Entry var1x = var0;
            MioType0198 var10000x = (MioType0198)var1x.getValue();
            int var3x = -2062780187;
            MioType0198 var2 = var10000x;
            return var2.m$$goM53b4lwb4Ye8Kd0ejenOQ8idDvie6yGNwya7DOKBgCx99TLOpFO2r3Wds9uOH1dsBnkQV5VvouOF1ctPQc0LK8ZzPMoihaU(var3x);
         };
         Set var46 = var10000;
         var46.removeIf(lambdaLocal47);
      }

      Map var48 = this.m$$NiXmTdW1arZLFwps8wwzKZSdhDxlc6mkY8Q6U7kfgTxNvPoXRnQC4ugzI7kkENFgH8x6e7fuWhK5J3gEnUrUm5qz5eTbXdZTM;
      Collection recoveredCollectionResult$0 = var48.values();
      Predicate<MioType0406.MioType0407> lambdaLocal50 = MioType0406.MioType0407::m$$DSdpVzAutFgG4JcXWmq4OnCyS8vBrXL516rOrQc3xZq3Pe58ANJBreHOjjQWg5rGFPYjEemKORMohArtUs8KHNjHGOe0zsERb;
      Collection var49 = recoveredCollectionResult$0;
      var49.removeIf(lambdaLocal50);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1552.MioType1555 var1) {
      MioType1552.MioType1555 var9 = var1;
      if (var9.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerInteractBlockC2SPacket var2
         )
       {
         int var11 = 1503775854;
         MioType0626 var10 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
         if (var10.m$$4UxcLYWFravs5EqkWg887EyrAAWuytCXgnm2c5SxYQWbDrluUD8cD7ZKL1XpdCAzboTXSzeJ5ChSfQXW8JqrDmyZRUvKY1JgI(var11)) {
            return;
         }

         PlayerInteractBlockC2SPacket var12 = var2;
         Hand var10001 = var12.getHand();
         int var15 = 800437466;
         Hand var14 = var10001;
         MioType0406 var13 = this;
         ItemStack var16 = var13.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(var14, var15);
         if (var16.getItem() instanceof BlockItem var38) {
            PlayerInteractBlockC2SPacket var17 = var2;
            BlockHitResult var39 = var17.getBlockHitResult();
            BlockHitResult var18 = var39;
            BlockPos var5 = var18.getBlockPos();
            BlockHitResult var19 = var39;
            Direction var21 = var19.getSide();
            BlockPos var20 = var5;
            BlockPos var6 = var20.offset(var21);
            BlockItem var22 = var38;
            Block var7 = var22.getBlock();
            boolean var8 = true;
            Block var25 = var7;
            BlockPos var24 = var5;
            MioType0406 var23 = this;
            if (!var23.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var24, var25)) {
               var5 = var6;
               var8 = false;
            }

            Block var28 = var7;
            BlockPos var27 = var5;
            MioType0406 var26 = this;
            if (!var26.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var27, var28)) {
               if (var8) {
                  return;
               }

               int var30 = 1526234814;
               BlockPos var29 = var5;
               if (var7 != MioType1312.m$$qiVrG1ODQa89y9Ve7q8zfW5AzB43decCD9lWi7Gj1RRzbNHIiwZXTdlhk61o7B2aYPIi7MkA7LDFVY7WW76bAnzjuQlrMZUad(var29, var30)) {
                  return;
               }
            }

            Map var10000 = this.m$$BoQfvwMIlL37h60wewGjBICwx2gOPqUHoJt8erlPcmb3KaNLEDx8AEVtcxIppge9YGykXDD6m6ywTWjLTZ8Q22mzbzwMMEUcw;
            int var32 = -1813552073;
            Block var31 = var7;
            MioType0990 var35 = MioType0990.m$$8SFx6eTlsEukZTDsiKLSylWQyXq8Fr6cZKEMr6hL17zh8cMvK2Mj3Sfr0cx8zcEiD2jR8DZ9ov8gryqaPkqWD8LpW9Awm3Y4e(var31, var32);
            BlockPos var34 = var5;
            Map var33 = var10000;
            var33.put(var34, var35);
            if (!var8) {
               BlockPos var37 = var5;
               Set var36 = this.m$$hh1nyBL1OGWgcTKMJ5mFhkxFeM5uj7h2smMK4JrsSpsJXgZ6UyNrPUpLmR5DOupyW8tZXxq4OSIIGgpgzCkTijxYet7L0M5mO;
               var36.add(var37);
            }
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1590 var1) {
      int var3 = -74477281;
      MioType0406 var2 = this;
      var2.m$$JFPi7iynUD0VGvZqbDz0VuGAG1VLGgnJd354DBNbtU4Vu4l1XWuDaq2SAGWm8JGfNC3gm2Sqi7dj6Pzjyv81EN6Ls6vdof120(var3);
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1552.MioType1554 var1) {
      MioType1552.MioType1554 var5 = var1;
      if (var5.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof BlockUpdateS2CPacket var2) {
         Map var10000 = this.m$$NXoeZOLTcfvkcuvis6RuJOtXMHCU9KsKESSGnfuCTmQr22wj3VC8OVwsda2pIKIVpYghDls653LP0XTQO6w9oltDnOdFDiMmj;
         BlockUpdateS2CPacket var6 = var2;
         BlockPos var8 = var6.getPos();
         Map var7 = var10000;
         var7.remove(var8);
         BlockUpdateS2CPacket var9 = var2;
         BlockState var10 = var9.getState();
         if (((AbstractBlockState)var10).isAir()) {
            Set var46 = this.m$$J1ElKL7anv9gQwmiytGvwuJxfVkedVEXkRNX1dYjdjY6mY71UmJypfeamGJ721Z25sWrc7Nr8PlKf4X37eyNs6ZReJEVwBUfR;
            BlockUpdateS2CPacket var11 = var2;
            BlockPos var13 = var11.getPos();
            Set var12 = var46;
            var12.remove(var13);
            var10000 = this.m$$BoQfvwMIlL37h60wewGjBICwx2gOPqUHoJt8erlPcmb3KaNLEDx8AEVtcxIppge9YGykXDD6m6ywTWjLTZ8Q22mzbzwMMEUcw;
            BlockUpdateS2CPacket var14 = var2;
            BlockPos var16 = var14.getPos();
            Map var15 = var10000;
            var15.remove(var16);
            var10000 = this.m$$NiXmTdW1arZLFwps8wwzKZSdhDxlc6mkY8Q6U7kfgTxNvPoXRnQC4ugzI7kkENFgH8x6e7fuWhK5J3gEnUrUm5qz5eTbXdZTM;
            BlockUpdateS2CPacket var17 = var2;
            BlockPos var19 = var17.getPos();
            Map var18 = var10000;
            var18.remove(var19);
         } else {
            var10000 = this.m$$BoQfvwMIlL37h60wewGjBICwx2gOPqUHoJt8erlPcmb3KaNLEDx8AEVtcxIppge9YGykXDD6m6ywTWjLTZ8Q22mzbzwMMEUcw;
            BlockUpdateS2CPacket var20 = var2;
            BlockPos var22 = var20.getPos();
            Map var21 = var10000;
            if (var21.remove(var22) != null) {
               Set var50 = this.m$$J1ElKL7anv9gQwmiytGvwuJxfVkedVEXkRNX1dYjdjY6mY71UmJypfeamGJ721Z25sWrc7Nr8PlKf4X37eyNs6ZReJEVwBUfR;
               BlockUpdateS2CPacket var23 = var2;
               BlockPos var25 = var23.getPos();
               Set var24 = var50;
               var24.add(var25);
            }
         }

         BlockUpdateS2CPacket var26 = var2;
         BlockPos var10001 = var26.getPos();
         BlockUpdateS2CPacket var27 = var2;
         BlockState var30 = var27.getState();
         BlockPos var29 = var10001;
         MioType0406 var28 = this;
         var28.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var29, var30);
      }

      MioType1552.MioType1554 var31 = var1;
      if (var31.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof ChunkDeltaUpdateS2CPacket var39
         )
       {
         synchronized (this.m$$NXoeZOLTcfvkcuvis6RuJOtXMHCU9KsKESSGnfuCTmQr22wj3VC8OVwsda2pIKIVpYghDls653LP0XTQO6w9oltDnOdFDiMmj) {
            BiConsumer<BlockPos, BlockState> lambdaLocal33 = (var1x, var2x) -> {
               BlockPos var4 = var1x;
               Map var3 = this.m$$NXoeZOLTcfvkcuvis6RuJOtXMHCU9KsKESSGnfuCTmQr22wj3VC8OVwsda2pIKIVpYghDls653LP0XTQO6w9oltDnOdFDiMmj;
               var3.remove(var4);
               BlockState var5x = var2x;
               if (((AbstractBlockState)var5x).isAir()) {
                  Map var10000x = this.m$$NiXmTdW1arZLFwps8wwzKZSdhDxlc6mkY8Q6U7kfgTxNvPoXRnQC4ugzI7kkENFgH8x6e7fuWhK5J3gEnUrUm5qz5eTbXdZTM;
                  BlockPos var6x = var1x;
                  BlockPos var8x = var6x.toImmutable();
                  Map var7x = var10000x;
                  var7x.remove(var8x);
               } else {
                  BlockState var11x = var2x;
                  BlockPos var10x = var1x;
                  MioType0406 var9x = this;
                  var9x.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var10x, var11x);
               }
            };
            ChunkDeltaUpdateS2CPacket var32 = var39;
            var32.visitUpdates(lambdaLocal33);
         }
      }

      MioType1552.MioType1554 var34 = var1;
      if (var34.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof GameJoinS2CPacket var40) {
         GameJoinS2CPacket var35 = var40;
         this.m$$HWSFX4uHL9x8BuXQ1R5U4Jm7hF2dbOlFmlFXWXE1Kav5T2iTZbPQcr3XVDoiTO9hr6EaHs1uIiNkVZGkkQESb17ZogeMb4hNY = var35.viewDistance();
      }

      MioType1552.MioType1554 var36 = var1;
      if (var36.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof ChunkLoadDistanceS2CPacket var41
         )
       {
         ChunkLoadDistanceS2CPacket var37 = var41;
         this.m$$HWSFX4uHL9x8BuXQ1R5U4Jm7hF2dbOlFmlFXWXE1Kav5T2iTZbPQcr3XVDoiTO9hr6EaHs1uIiNkVZGkkQESb17ZogeMb4hNY = var37.getDistance();
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0903 var1) {
      MioType0903 var4 = var1;
      if (var4.m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ() != null
         && m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player != null) {
         Map var10000 = this.m$$BoQfvwMIlL37h60wewGjBICwx2gOPqUHoJt8erlPcmb3KaNLEDx8AEVtcxIppge9YGykXDD6m6ywTWjLTZ8Q22mzbzwMMEUcw;
         MioType0903 var5 = var1;
         BlockPos var7 = var5.m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ();
         Map var6 = var10000;
         if (var6.containsKey(var7)) {
            var10000 = this.m$$BoQfvwMIlL37h60wewGjBICwx2gOPqUHoJt8erlPcmb3KaNLEDx8AEVtcxIppge9YGykXDD6m6ywTWjLTZ8Q22mzbzwMMEUcw;
            MioType0903 var8 = var1;
            BlockPos var10 = var8.m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ();
            Map var9 = var10000;
            MioType0990 var2 = (MioType0990)var9.get(var10);
            if (var2 == null) {
               return;
            }

            int var12 = -233970660;
            MioType0990 var11 = var2;
            if (var11.m$$UcYP9rn8WCLENVAGJQFAQVfPi21itdbJ3Z68wzMbZsc41vm4EYiDYbq9t1KJm4M6LskzcP6FF9G05PGazZ6aCPb1D7U7ltrl4(var12) == null) {
               return;
            }

            MioType0903 var13 = var1;
            Box var3 = new Box(var13.m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ());
            ClientPlayerEntity var14 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            Box var44 = ((Entity)var14).getBoundingBox();
            Box var16 = var3;
            Box var15 = var44;
            if (var15.intersects(var16)) {
               return;
            }

            int var18 = -233970660;
            MioType0990 var17 = var2;
            if (!((MioContract1964)var17.m$$UcYP9rn8WCLENVAGJQFAQVfPi21itdbJ3Z68wzMbZsc41vm4EYiDYbq9t1KJm4M6LskzcP6FF9G05PGazZ6aCPb1D7U7ltrl4(var18))
               .isCollidable()) {
               return;
            }

            ClientWorld var45 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            Predicate<Entity> lambdaLocal22 = var0 -> !(var0 instanceof ExperienceBottleEntity)
               && !(var0 instanceof ItemEntity)
               && !(var0 instanceof ExperienceOrbEntity)
               && !(var0 instanceof ArrowEntity)
               && !(var0 instanceof EnderPearlEntity);
            Box var21 = var3;
            Class<Entity> var20 = Entity.class;
            ClientWorld var19 = var45;
            List var23 = ((EntityView)var19).getEntitiesByClass(var20, var21, lambdaLocal22);
            if (!var23.isEmpty()) {
               return;
            }

            int var25 = -233970660;
            MioType0990 var24 = var2;
            Block var26 = var24.m$$UcYP9rn8WCLENVAGJQFAQVfPi21itdbJ3Z68wzMbZsc41vm4EYiDYbq9t1KJm4M6LskzcP6FF9G05PGazZ6aCPb1D7U7ltrl4(var25);
            BlockState var10001 = var26.getDefaultState();
            ClientWorld var10002 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            MioType0903 var27 = var1;
            BlockPos var30 = var27.m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ();
            ClientWorld var29 = var10002;
            BlockState var28 = var10001;
            VoxelShape var32 = ((AbstractBlockState)var28).getOutlineShape((BlockView)var29, var30);
            MioType0903 var31 = var1;
            var31.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var32);
         }

         int var33 = -1555323580;
         if (MioType0626.m$$RN5ZXlxS4VnXkZ8r9mXb4UaZenDRRxerDnJRMwfs7eeNqflY7pnS6XiVRrg4WwZFfhD5P5d6Cj5VXBpghCNepGrLSoJFa8bXh(var33)) {
            int var35 = -1272949615;
            MioType0431 var34 = MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz;
            MioType0557 var46 = var34.m$$d88UdpROGTMELIZK4CJI0QWXOTuRWSKDoDEEexxjzXCNQ3awD4YR9JhYuMj1znqXFLSk8Nkn0hLjER7OW6Zw80rYlOK1fpIaQ(var35);
            int var39 = -1642444778;
            long var37 = 300L;
            MioType0557 var36 = var46;
            if (var36.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var37, var39)) {
               MioType0903 var40 = var1;
               if (var40.m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ().equals(this.unconfirmedBreak)) {
                  VoxelShape var42 = VoxelShapes.empty();
                  MioType0903 var41 = var1;
                  var41.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var42);
               }
            }
         }
      }
   }

   public void m$$IzxcqkpClb8Znlv4jJPsTXKy04vCFgMkaBfmaloOmh91rQYi68ZafUsmGvgvjcdiuck65TUY9MXagqnqjHV2JFZ1PDmEcSaYg(BlockPos var1, int var2) {
      BlockPos var4 = var1;
      Map var3 = this.m$$NXoeZOLTcfvkcuvis6RuJOtXMHCU9KsKESSGnfuCTmQr22wj3VC8OVwsda2pIKIVpYghDls653LP0XTQO6w9oltDnOdFDiMmj;
      if (!var3.containsKey(var4)) {
         Map var10000 = this.m$$NXoeZOLTcfvkcuvis6RuJOtXMHCU9KsKESSGnfuCTmQr22wj3VC8OVwsda2pIKIVpYghDls653LP0XTQO6w9oltDnOdFDiMmj;
         int var6 = (
               (((-950661153 ^ protectionSeed + var2) >>> 7 | (-950661153 ^ protectionSeed + var2) << 25) ^ var2) >>> 3
                  | (((-950661153 ^ protectionSeed + var2) >>> 7 | (-950661153 ^ protectionSeed + var2) << 25) ^ var2) << 29
            )
            ^ protectionSeed;
         BlockPos var5 = var1;
         MioType0198 var9 = MioType0198.m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(var5, var6);
         BlockPos var8 = var1;
         Map var7 = var10000;
         var7.put(var8, var9);
      }
   }

   public void m$$kfRAF9Ou0CAfZton5JWmLOyhJeKUK5IDJ2mvYR4SJsbk9b27WyVNTIYiXU0T9KOy75lz8KaF0cRqVuv3ZHyawIM3e5g28AP06(BlockPos var1, int var2) {
      int var3 = (-894502326 ^ var2 << 3) + 2250000 ^ var2;
      int var6 = Integer.reverse(var3) - protectionSeed;
      BlockPos var5 = var1;
      MioType0406 var4 = this;
      var4.m$$IzxcqkpClb8Znlv4jJPsTXKy04vCFgMkaBfmaloOmh91rQYi68ZafUsmGvgvjcdiuck65TUY9MXagqnqjHV2JFZ1PDmEcSaYg(var5, var6);
      BlockPos var8 = var1;
      ClientPlayerInteractionManager var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager;
      var7.breakBlock(var8);
   }

   public void m$$uQVXs8br23FlfWBdKBcbvwlHmZ8gzOwrTUETvyoeL8V5TVHCk4ZAZgmLzYTjr77v9rl7s0HalgfR7H8hZddzfRn1SDUFpwnuC(BlockPos var1, int var2) {
      this.unconfirmedBreak = var1;
      MioType0557 var10000 = this.m$$kMQa1tv8ggLhgKLFcvhqZVCkcuLQiSg7Jb3u8Ys8pcgZex7aCnn3DsiAsqrN7nsKT9ejSrgIKctDKMgNfuUcqXpBFxhZEDQ8j;
      int var3 = ((459282439 + (protectionSeed - var2) >>> 6 | 459282439 + (protectionSeed - var2) << 26) ^ protectionSeed + var2) - var2;
      int var5 = Integer.reverseBytes(var3) ^ protectionSeed;
      MioType0557 var4 = var10000;
      var4.reset(var5);
   }

   public void m$$7aIsGLf2r8oVJUszDmNNSdqG6Xqgw3Bs0EjSzzCeLdGyj4hHdpfe6F5zoPNPgVgnSdNtUuIe0eGnEF6ToijgKIVFpWXHkQEtI(BlockPos var1, int var2) {
      this.m$$hzdbPl8CtamTN2BJ3UaD5y687PChIsLYee1FoWPxgi8Af2lkwSNG9KkKAXRr7SruZrQYbLolz518IalFqvLsCJ1q6vot27OjX = var1;
      MioType0557 var10000 = this.m$$w3MJyaktSQLW8lgLCoTqOQBAwgshAp34vrm2SmjYFe9uz9664VqqBW1Mcl1grJXAy9GEFJ1lms6lDgCPpI5p9kBWRa314fhwq;
      int var3 = ((-1365212957 + (protectionSeed - var2) >>> 6 | -1365212957 + (protectionSeed - var2) << 26) ^ protectionSeed + var2) - var2;
      int var5 = Integer.reverseBytes(var3) ^ protectionSeed;
      MioType0557 var4 = var10000;
      var4.reset(var5);
   }

   public BlockPos m$$u06LaKGuaAeS5jlgmdt0j3EJio5T7pakcGe3t0Uc7ELDsowxbiHsgZx3MTld58BCNMX5LSTrycDizJ51Eg301pXtWNQwi4MT7(int var1) {
      return this.unconfirmedBreak;
   }

   public BlockPos m$$y6Ej8TQBMlE5BSbaGhSycCozdJ1qVwEpw8WYlzaBcaZSzYjVgoh3QF23yToR0ZZ0IHiOAE35dDMJkjD5MPpBWenah5xxQ6Nz5(int var1) {
      return this.m$$hzdbPl8CtamTN2BJ3UaD5y687PChIsLYee1FoWPxgi8Af2lkwSNG9KkKAXRr7SruZrQYbLolz518IalFqvLsCJ1q6vot27OjX;
   }

   public Map m$$t2TJkDS9jPR0LabQQyAZrfUsE2aI1uNZbbevwzFAxDbSTCZDcXPnqdCjZIy3gQPmvelskJFsEpMVtaFyGALLT3CNw1yU3XM6L(int var1) {
      return this.m$$BoQfvwMIlL37h60wewGjBICwx2gOPqUHoJt8erlPcmb3KaNLEDx8AEVtcxIppge9YGykXDD6m6ywTWjLTZ8Q22mzbzwMMEUcw;
   }

   private ItemStack m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(Hand var1, int var2) {
      Hand var6 = var1;
      MioType0406 var5 = this;
      ItemStack var3 = var5.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var6);
      int var7 = ((-1665968397 + (protectionSeed - var2) >>> 6 | -1665968397 + (protectionSeed - var2) << 26) ^ protectionSeed + var2) - var2;
      int var9 = Integer.reverseBytes(var7) ^ protectionSeed;
      MioType0406 var8 = this;
      var8.m$$JFPi7iynUD0VGvZqbDz0VuGAG1VLGgnJd354DBNbtU4Vu4l1XWuDaq2SAGWm8JGfNC3gm2Sqi7dj6Pzjyv81EN6Ls6vdof120(var9);
      Hand var11 = var1;
      MioType0406 var10 = this;
      ItemStack var4 = var10.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var11);
      ItemStack var12 = var4;
      return var12.isEmpty() ? var3 : var4;
   }

   private ItemStack m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(Hand var1) {
      return var1 == Hand.MAIN_HAND
         ? this.m$$R4bQeqRUCFcw3uaYet075iwaXwBUsZcHYzWGeUkYGGKdUt6Hg5krcnYRxPuZlxeeGYO2Us5FmZtwjy5YPcYjMOrW7XBzQ7WnP
         : this.m$$2zYqD5diUjm9JRIYuegOE70FE6j3zhZv2LlWzrtQhPC92SMVUS38VnLktWHfisdyk2pij0RaJqmF1HIu0sVtSBqP3t1yGBzMq;
   }

   private void m$$JFPi7iynUD0VGvZqbDz0VuGAG1VLGgnJd354DBNbtU4Vu4l1XWuDaq2SAGWm8JGfNC3gm2Sqi7dj6Pzjyv81EN6Ls6vdof120(int var1) {
      ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ItemStack var3 = ((LivingEntity)var2).getMainHandStack();
      this.m$$R4bQeqRUCFcw3uaYet075iwaXwBUsZcHYzWGeUkYGGKdUt6Hg5krcnYRxPuZlxeeGYO2Us5FmZtwjy5YPcYjMOrW7XBzQ7WnP = var3.copy();
      ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ItemStack var5 = ((LivingEntity)var4).getOffHandStack();
      this.m$$2zYqD5diUjm9JRIYuegOE70FE6j3zhZv2LlWzrtQhPC92SMVUS38VnLktWHfisdyk2pij0RaJqmF1HIu0sVtSBqP3t1yGBzMq = var5.copy();
   }

   private void m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(BlockPos var1, BlockState var2) {
      BlockState var7 = var2;
      if (MioType1431.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7)) {
         long var3 = System.currentTimeMillis();
         int var9 = 1787629374;
         MioType0431 var8 = MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz;
         int var11 = var8.m$$RjrHDl78FdajmkIWPXzrevkcJc586eyhPZv9CTXoia07i94hDMoOh6sMRgEbgulydBTEPGOS07ahuoKwVARkjKBVWOt9MqtOl(var9) * 50 + 50;
         short var10 = 250;
         long var5 = Math.min(var10, var11);
         Map var10000 = this.m$$NiXmTdW1arZLFwps8wwzKZSdhDxlc6mkY8Q6U7kfgTxNvPoXRnQC4ugzI7kkENFgH8x6e7fuWhK5J3gEnUrUm5qz5eTbXdZTM;
         BlockPos var12 = var1;
         BlockPos var10001 = var12.toImmutable();
         MioType0406.MioType0407 var15 = new MioType0406.MioType0407(var3 + var5, var3 + 10000L);
         BlockPos var14 = var10001;
         Map var13 = var10000;
         var13.putIfAbsent(var14, var15);
      }
   }

   private boolean m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(BlockPos var1, Block var2) {
      int var4 = -1492826137;
      BlockPos var3 = var1;
      return MioType1312.m$$QrVwFi97paDED2BXJsOdKyxhs6rxar8H4XwjzCgtVLjpDp5UR7cVyvlzAo9EQEv4GsDZkpts9shTTqtmrvFkmrFXto87uBngN(var3, var4);
   }

   public List m$$4ABRMzXKitflrqG0VngWmqpA4tDvIUy7It76vOabngpShTSTU67u0xFDfMCHtq5DMX6Pwi1KJoc98fYPfDJGq4uuboAyJwkFE(int var1) {
      return this.m$$lnM86yjOF8NwJdRW08txHwVCpPGWoMglQpCAqccpYAooKxZrQiMiYPyndOQ5N7nFIDb6fBLq5SZ5A1hlyR04j9eOhgJPpUDpq;
   }

   public boolean m$$CRmrd9yVBcYcYGwgLJvyjfcYbvaz3hKDOBBymOwAfcybntzn0iCfVh2GcfPYbW91Mw42zkCK9fN2BalysVjyYTDsWJL0Op5SK(BlockPos var1, int var2) {
      BlockPos var4 = var1;
      Set var3 = this.m$$J1ElKL7anv9gQwmiytGvwuJxfVkedVEXkRNX1dYjdjY6mY71UmJypfeamGJ721Z25sWrc7Nr8PlKf4X37eyNs6ZReJEVwBUfR;
      if (!var3.contains(var4)) {
         BlockPos var6 = var1;
         Map var5 = this.m$$BoQfvwMIlL37h60wewGjBICwx2gOPqUHoJt8erlPcmb3KaNLEDx8AEVtcxIppge9YGykXDD6m6ywTWjLTZ8Q22mzbzwMMEUcw;
         if (!var5.containsKey(var6)) {
            return false;
         }
      }

      return true;
   }

   public boolean m$$3STTeRjKLi1SjP0xPr0tYLGIJ0Nzy4Si4QZIJpj3WLnR33Y8mvOYlodsxAmmCH2vZMw5HNemtWTRyq5SAYgkz2AAHpu5ycmkp(BlockPos var1, int var2) {
      BlockPos var4 = var1;
      Map var3 = this.m$$BoQfvwMIlL37h60wewGjBICwx2gOPqUHoJt8erlPcmb3KaNLEDx8AEVtcxIppge9YGykXDD6m6ywTWjLTZ8Q22mzbzwMMEUcw;
      return var3.containsKey(var4);
   }

   public boolean m$$pXk6HK8TPbqhXVrYPRmhSDzdf72CNa4ToXwhbDsSPIGpwZhUMHrPMaaOowwAhFyr3LSEQGy3GGITcemrs8J6OS4NeXmZ9cRgQ(BlockPos var1, int var2) {
      int var5 = (1814283437 + (~var2 & protectionSeed) ^ var2 >>> 3) - -1990966660;
      BlockPos var4 = var1;
      MioType0406 var3 = this;
      if (var3.m$$gWLRruIVNX5DdQpgJXT5vDSS1VmYwbmHPWpd5RIjpvBLCywqDnN4wmjglVEnyOvCUp0lUpzmJr2ePJSWuK9sxCt9oTB6utFYr(var4, var5)) {
         int var6 = (1880204705 ^ var2 << 3) + 2250000 ^ var2;
         int var7 = Integer.reverse(var6) - protectionSeed;
         if (MioType0626.m$$RN5ZXlxS4VnXkZ8r9mXb4UaZenDRRxerDnJRMwfs7eeNqflY7pnS6XiVRrg4WwZFfhD5P5d6Cj5VXBpghCNepGrLSoJFa8bXh(var7)) {
            return false;
         }
      }

      MioType0042 var8 = ((AntiCheatModule)NativeBridge.module(AntiCheatModule.class)).m$$bDsZ1L2IOIXQf17uUwc9CyQgSG6OXcDQN79wkLwIVuyCPFWb2Hs7mZiriw8PdcWb8gydtR2jpuU9K1CKrzxLKYqeRvujKdjrt;
      Boolean var9 = (Boolean)var8.getValue();
      if (var9) {
         BlockPos var11 = var1;
         Map var10 = this.m$$NXoeZOLTcfvkcuvis6RuJOtXMHCU9KsKESSGnfuCTmQr22wj3VC8OVwsda2pIKIVpYghDls653LP0XTQO6w9oltDnOdFDiMmj;
         if (var10.containsKey(var11)) {
            return false;
         }
      }

      BlockPos var13 = var1;
      ClientWorld var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockState var14 = ((World)var12).getBlockState(var13);
      if (((AbstractBlockState)var14).isReplaceable()) {
         BlockPos var16 = var1;
         Set var15 = this.m$$hh1nyBL1OGWgcTKMJ5mFhkxFeM5uj7h2smMK4JrsSpsJXgZ6UyNrPUpLmR5DOupyW8tZXxq4OSIIGgpgzCkTijxYet7L0M5mO;
         if (!var15.contains(var16)) {
            return false;
         }
      }

      return true;
   }

   public boolean m$$gWLRruIVNX5DdQpgJXT5vDSS1VmYwbmHPWpd5RIjpvBLCywqDnN4wmjglVEnyOvCUp0lUpzmJr2ePJSWuK9sxCt9oTB6utFYr(BlockPos var1, int var2) {
      BlockPos var5 = var1;
      Map var4 = this.m$$NiXmTdW1arZLFwps8wwzKZSdhDxlc6mkY8Q6U7kfgTxNvPoXRnQC4ugzI7kkENFgH8x6e7fuWhK5J3gEnUrUm5qz5eTbXdZTM;
      MioType0406.MioType0407 var3 = (MioType0406.MioType0407)var4.get(var5);
      if (var3 != null) {
         MioType0406.MioType0407 var6 = var3;
         if (var6.m$$pTwV0IwQExmdIoZFIQFHND3Y5YQxrBkV62bvI25c56BsQRCY7dq7Ixr8jvhhyLvqKlLFVI2u9SzxMfd2iaaL3UTT6TALll1s4()) {
            return true;
         }
      }

      return false;
   }

   public int m$$nKxL05zRaGhOGWKhqn8gqWeDqacvYSUM5ZY5tNGpVhfR5uEebfEetgrd1VKqN0rJrht1AwP3azmfCeRZHWoOloV6YPcu7FHeu(int var1) {
      return this.m$$HWSFX4uHL9x8BuXQ1R5U4Jm7hF2dbOlFmlFXWXE1Kav5T2iTZbPQcr3XVDoiTO9hr6EaHs1uIiNkVZGkkQESb17ZogeMb4hNY;
   }

   public MioEnum1200 m$$wLrtdS8zdYrmSPi2HLli3xT0PW3dfPQHKJlvIxBZZvmjTJCtahB6Hs1OEe2QruubxS2jWuIa1HNkcdAg28nyW0JQZCdBELSZI(int var1) {
      return this.m$$f5oAW3WoQcZKGDbEKJYUtzuuYRogkD9AmE1yo5txfrbkQWkspGEUALIpbCN0Bgjme2zM6qFZRHLJuTn4oVhkxp57UgaEAEVlJ;
   }

   public int m$$N57IisSQaHV6A3EiWeRAirUdCRUAR1qSGg8vETJNEYWfdQzXiCoPueFIzq6btuLHaSSsB79Er8JInEBFmylYVcPjjYcThavGu(int var1) {
      PendingUpdateManager var3 = ((MioContract1966)m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world)
         .getPendingUpdateManager();
      PendingUpdateManager var2 = var3.incrementSequence();
      PendingUpdateManager var4 = var2;
      var4.close();
      PendingUpdateManager var5 = var2;
      return var5.getSequence();
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         3525238281423037043L,
         5075590722088510083L,
         -1473139112756336741L,
         3937304299411193251L,
         3258173448161905575L,
         -4435068051368888602L,
         -1547292519373095695L,
         3706134085022300152L,
         6607285508964975499L,
         6996053521754162254L,
         -4902237070142572389L,
         -4548587429850959040L,
         -3009999445738745478L,
         -2816707925686642075L,
         -4377289869079763373L,
         9087973129687828854L,
         -7921515208393206060L,
         -4657384135467286324L,
         3744957211147251502L,
         3615322006187010673L,
         -457298208080115962L,
         -8650976526379805277L,
         -2824969172699679392L,
         -2441446184978531111L,
         807844850992814369L,
         -682089056952955041L,
         6053957282299559384L,
         -5415450905194593814L,
         -4590399477622470442L,
         -6801586826108100672L,
         -5502169623096089729L,
         -1726624026550215664L,
         3614509170714917703L,
         1197921122594486333L,
         -607647066126928918L,
         -2391119065143057482L,
         -931608024448173308L,
         -6857873025145419288L,
         -3054939225579673314L,
         17930586018097581L,
         5707834026215232962L,
         2655540505277795371L,
         1770039836766340835L,
         -9109230723066875065L,
         -1238985969369456108L,
         2811942890103154119L,
         551305912026719159L,
         -8968039185360040358L,
         -7511346007468792389L,
         3229431993005310495L,
         -8997179865553929238L,
         5894684833197111475L,
         -4396049584870440679L,
         5939845069978546802L,
         -7203601893925011846L,
         2640567019437388399L,
         5124901659481265156L,
         4356443423815205459L,
         3703862431820360049L,
         8617094735566626755L,
         920417924937437409L,
         -844578712352317118L,
         3436804349890429696L,
         734519650223003843L,
         5943150697522675900L,
         -7939346974001777549L,
         -3045028376482613807L
      };
      c = var0;
      Integer[] var1 = new Integer[67];
      d = var1;
      long[] var2 = new long[]{
         8736581667914079767L,
         5781747701744394100L,
         -8171321836265524168L,
         879215348756056466L,
         4734247418460412695L,
         2166327740261045335L,
         6527669536982480361L,
         7497038357083746940L,
         -3434681803305668042L,
         6082622950918227649L,
         1710246526164405069L,
         6792116926674855793L,
         29301441577496239L,
         -8065909510582403451L,
         6484197431793071253L,
         4158598258312132244L,
         2282959174483638677L,
         4073227172756997363L,
         800709673945502193L
      };
      e = var2;
      Long[] var3 = new Long[19];
      f = var3;
      Object[] var4 = new Object[]{
         "`Ck\u000f(\u0012nJ,\u0007/\t#KaF*\u0016J\u0015t\u0017\u000b\u0012?Iw\u0011\b\u0011io+\u000e/\u001b@I\b7\t)5J\u000e*y;zG\u0014)->5V\rT\n\u0011wo\u000f!\u0003\u0016@`6[\u0015\fxU\u000b\u0004\u0007\u0014k\u0010,\b\u0016';P(\u00146\u0013uO\u0004\u000f0\u0013WW+*\u00123o\u00124\u001b2*_N$1\u0006",
         "F\u0003\u0001`\u0000\u001eF\u0003\u0016<\f\u0011\\H\u0016\"\f\u0004[9G}^O",
         int.class,
         boolean.class,
         "ty\u0013\u0013y\bty\u0004Ou\u0007n2\u0004Qu\u0012iCU\u000e,S",
         double.class,
         "07w\tlh;8fF\u0006k/4m\r",
         long.class,
         "\u001a\u0006W\u001aw\\\u001a\u0006@F{S\u0000M@X{F\u0007<\u0014\u0000,",
         "\u000f\u0004fz\u0019\u0018\u0001\r!r\u001e\u0003L\fl3://&\u001aS$:\u0003(,@D\u0000\u00145=M*\u0004V0-@H&6\u0006\u0002`;\u0002\u0000\u0011?&(\u0001\u0001\u0012?NB4\nS\u000eQ\u00066\u0004\u0019\u000fV\u0003\u0011#\u0016~!25;(<eCO\u0016+\u0011~\u0011>)4\u001dS28&8\ty%\u001d(\u0005?BF4&Szg>",
         void.class,
         "~\u0003)0s$u\f8\u007f\u0014&`\u000784/",
         "\u0012\u0013F<x\u0011\u001c\u001a\u00014\u007f\nQ\u001bLu'+\u0005F\f+DL'\u0013 2a=;\" be\t7\u0012*=\u007f:)\u001a\t\u001dd\u0014%F!'~+H?\t0r\u001f-\u001c<9u):\u0002\u0011%s\n&!\u0005\u0016R\u0004\b;^+uF>\u0012]6)G\u0011N*`(\u0011\u0012\u001f/?x\u0016\u001b\u0001\u0003\u001e'6\u00118-\u001eC",
         "z\u0016y5w,z\u0016ni{#`]nw{6g,?-\"u",
         "sS5|6[sS\" :Ti\u0018\">:Aniwac",
         "C*\u0016}tzC*\u0001!xuYa\u0001?x`^\u0010Sd-$",
         "c}QU,\u0002c}F\t \ry6F\u0017 \u0018~G\u0017IuS",
         "+I&2\u00113+I1n\u001d<1\u00021p\u001d)6sa%Jo",
         "4U\u0013&*\u001a4U\u0004z&\u0015.\u001e\u0004d&\u0000)oU;rC",
         "c,i\u007f*\u0016m%.w-\r $c6\u0006\rC\u0006!V\u0000.M\u0019\u0015a\u000b:m\u001d\u001d&\r\tY,~Y\u0000;jz#j\u0017\u0016X:-[\u0005\fK\u00116g9\u0014\\$5D\n(hz-dsAO\u0018\u0016\\\u000f:J\u001b\u0010U:OXx/K\u000e-`:tu0\u0012C?\u0017%)@Bz~y!(J%&t7",
         "\u0011\r~Q$8\u0011\ri\r(7\u000bFi\u0013(\"\f7;M\u007fi",
         "CFp8Z+CFgdV$Y\rgzV1^|5!\u000e{",
         "\u00124\u001d8xG\u001c=Z0\u007f\\Q<\u0017qbG(0D0r\u0010N9E\u0002G\u001f\u0011\u0001g!di=aW,fdG#@#}M\u0016\u0019\u0002%x\u001b3\u0013d7XFNhUf b\u0016\"c\u0014FD,(i&az\u00113~2|I&`\u0000mI\u001fI\u001fudI\u0019& f\u0019kZ\u0017\u001cF!d|K3\u00013)",
         ":1]:IM:1JfEB zJxEW'\u000b\u001b!\u001d\u0012",
         "\u0000oh'YU\u001egrh:A\u001a",
         "B-6|}TI\"'3\u001cZB)#i",
         "f\u0011{T=Nh\u0018<\\:U%\u0019q\u001d\u0019\u0014q2\u001dnds\\;\"_\u0010meAlP\u001bfD@\u0017`,tHC;]\u001b\u0012sA%^0F2\u0019\u0011q\u0019ec\u0017\u0017H\u0004\u0013C\u001a&H.Gn!aQckI\u0003\u0002_<{8\u0015\u001a\u000b\u0000b>\u00174z\u0011LF\u0001\u0011z\u001a\u0018a\u001a\u001dU\"hZ<\u0003R\u0011",
         "c\fNz~Zc\fY&rUyGY8r@~6\bl+\u0006",
         ">JTg\u0005F0C\u0013o\u0002]}B^.6\u001d)m\u001f^\u0018o\u0015Y3\\U{=\u001f\u0014L\u000f~?V5D\u001dN>v\u0013R^g\u0007J\u0016O\u0006E\u0016a+I \u001fb\u00188K?S\u001eU/[/\u001c\u0010C>35}<w\u001b]_\u0011;b1z%@\u0010}\u001ce\u0016m%I5r_M\u0012G\u000fZ*l=FC~\u0000",
         "6`zh8n(h`'E~(",
         "\u0019]KY\u000b\u001b\u0019]\\\u0005\u0007\u0014\u0003\u0016\\\u001b\u0007\u0001\u0004g\u000e@_@",
         "KNl\u0004o`UFvK\ftQ\u000b_\u000b5gX",
         "\nb`K*n\nbw\u0017&a\u0010)w\t&t\u0017X\"Vq",
         "\u0010\u0000(\u0002~b\u000e\b2M\u0013x\u0016\r;\u0000$~\u0015\u000f-",
         "'\u0007};?O9\u000fgt]S>\u0012",
         "\u00005:@5[\u000e<}H2@C=0\teN#e\"}\u0014E&\"eF\u0014\u0007\u000f\u0000%`\u0004A,1Zhi\u007f\u001b*\\Y\u001dS_\u0000CUj\fX*V^\u001eC)3NW\u0013z\u0003'Nx\b_\u001f\u001bu\u001a?d\u0018$sb\u0013G\f\u0018^\u00149`_\u0018^H\rn>bfXk\u0002$\u0014 t\u001fm>\u0007M\\\u001b",
         "&/HjA\r&/_6M\u0002<d_(M\u0017;\u0015\u000bv\u001cV",
         "E\u001bu\u0004\u001amE\u001bbX\u0016b_PbF\u0016wX!3\u001cE2",
         "EV''\u001b7EV0{\u00178_\u001d0e\u0017-Xla?Ei",
         "4!\u001dx(s*)\u00077`s0#\u001fpihp\u0002\u0002Zih-5\u0006|t",
         "\u00002\u001dA~l\u00002\n\u001drc\u001ay\n\u0003rv\u001d\b[Y$=",
         ",+rs#6,+e//96`e1/,1\u00112oyl",
         "\f,\b+\u007fV\u0002%O#xMO$\u0002bSM,\u0006@\u0002Un\"\u0019t5^z\u0002\u001d|rXI6,\u001f\rU{\u0005zB>BV7:L\u000fPL$\u0011W3lT3$T\u0010_h\u0007zL0&\u0001 \u0018w\bZz%\u001bq\u0001o\u000f7xN\u001f[m\u000f:\u0015!eR,?vq|\u0000-z\u001f-th%%G b\u001d\fm\u0002\u0012^`\u0002\u0013\u0013(BW\b!M'~P\u0014\u000f\u007f\u0017{}\u0013\u001d@rsLS\re\u0017b}\u000f9G6ax\".k7%P\u0015<|vc\b\u0016*|\u007fAT,\n\u007f\f&j\u0015~S/A[\u0004\u0006u?Ga0\u001bK\buR;:k)GM2/P5!\u000e/\u000bO\u000b",
         "h\u001b\\\u001e;qh\u001bKB7~rPK\\7ku!\u001a\u0003n",
         "~(X-(\u0001u'IbE\u0001u:]",
         "\u0000I$_3M\u001eA>\u0010{M\u0004K&WrVDx [yQ\tI&[",
         "\u001f\nTI~G\u0011\u0003\u0013Ay\\\\\u0002^\u0000ArGY#c\u007fJ3ZHMAN197Lo@\u001d[\u0000NVN\u0004\u001f\u0010PT[;:\u0011W Z&=\u0016Q]{''\u0010jNE0\\BC[\u001b@%\u001bufY\u0019\u000bBvm\u001c\u0019>OJmKJ\u00185jOaB?\u000fpX\u007f9\"\u0010\\AY\u0017\u0005\u0012WD",
         "\u000fw^\u0011c\u0015\u000fwIMo\u001a\u0015<ISo\u000f\u0012M\u001b\u0006<N",
         ":z'|LJ:z0 @E 10>@P'@ad\u0014",
         "_\u0006c_\rY_\u0006t\u0003\u0001VEMt\u001d\u0001CB<%DY",
         "\u0011\u0004\u0014F(\f\u001f\rSN/\u0017R\f\u001e\u000f\u0007\u000b9\u0016vM\b.\u0011\u0002_\u0019,V\u0014Wh[\u0017,\nY\u000bb /\u0014*XA\u0005,\u001d\u0018\b\u001bx!\u0019Vki\u0016 \u0013SN\u0013\u0017\u0017\u00122Y}\f\b\t2pf2;\u00127Q_1--\u000fbf9\u001bL$hZr!D\u001bQm\u0014R96\u000eS\u000bSO\u0018M\\6",
         "2bP\u0019;o9mAVWl7oC\u0019{",
         ";fR#\"l5o\u0015+%wxnXj{T\u0018Y\b\u0014xb\u0013iE9x:d1\u0014%\u0007y<s(\u0000\u001dleF4\t\u0003s$d\u000f\u00008j/N0-\"N\fs\u0017;\u0011mnkL=\u007fk\u0012oN\u001f*V\"W:z\nh\u0019`\u0018>\r1\fP$\u000b\u0013S\u001f[E\b\u0002H\u0019;J):{;l\u001b\u0007/",
         ".\u000fIuD\n \u0006\u000e}C\u0011m\u0007C<J\u0014%\b,.[R4#(y^\u0012\u0017\u0010W|o\u0006\u0005-VqJ\t\u0006\t\u000f@k\u0011p^*[U\f\t\u001a\u0017][4t/\u000evB=,%\u0003|j\u0016%[)RI/w\u000f\u0003J[(\r8U]o \u0016\u0004#jA&%0/ w\u00046\u0013SuFQ+;5(J",
         "U* \u0005;&^%1JF3L?3\t",
         "\u0012q`30\u0011\fyz|W\u0010\u001dbw&q\u0016",
         "{\bX6j3e\u0000By\u0007)}\u0005K40/~\u0007",
         "H!J\u001cQ=F(\r\u0014V&\u000b)@U}\u0011R\u0001\u0001\u001dsdj)!BT\u0015J 5\u0017vj\u0013\u0003\u0000\u001aA\u0003Ws\u0013\u0005\r<G7\f'q\u0017k\"\u00026z\u001dgs\u0011\u001bz\u001d}\u0000\u0003\u001bY\u0001V%06y\u0005`3\rIu\u001bt&\u000f0re\u0017#\f'\u000e\u000bQ\u0014.\u001d_4\u0011\u0011S<t7q}!<y",
         "6>2\u0005^:87u\rY!u68LX\"#,$X\u0005\u000f0\u0013o\u0006r%#7j\u0010\u0003'/c\u007f+y\u001a!\u001aY!C\u001087z\u0011N7\u00199D_^d84s\u0002T;*kq-udi6]\u0004s;j0Z\\|4\u000b5i\u001bE\"\u0014\u0013^*\\\u001f:\u000e,\u001c\u0005\u001djbn\rM\u0002#!w$D",
         "\u0015R\u001f0Q2\u001e]\u000e\u007f2?\u000b[",
         "S\u0003/ZImRH6T\u001b\n\u0001G+D\u0015l\u0016f0[\u0015O\u000b^5_\u0003\nWP*Y\u001d1SD;\u000fx",
         "T^V|jG\u001d\u001c\u000b\u007f;|\u000b\tJmQ\u001c\u0014\u0002\u0004v)F\u0010\tP\u0011",
         "\u0019x=+EQ\u001a-)#?H\u0012/CsFG@$;)BL\u0014CyrXN\u001ez(-PE~",
         "X.\fR\u0011d\\fI\u000b!p\fkT\bMBX/\f^\u001a\u0015\neW\u0013Qt\u0011sP\u0005!,X/\t_P(\u0010jPo",
         "\u000e<P8f\u0013\riD0\u001c\b\rjGz\u001c\\Sy\u001ez&\u0006\nf\u001e\u0000",
         "\u007f\u0005T6\rP|P@>wItRcj\u0013 !\u0005\u00151F_%BPt\u0015 \"_Ma\u0017\u0019s\u0000Ejw",
         "F\u0006t\u001a7\u001b\rT&E\u000f\u001b\u001aJx\u0018c)M\b\"F?~\bPz\u0007eN\u001c\u0006vB\u000fGN\u000e%O~C\u0006K|\u007f\u007f\u0005GO{\u0016r\u001e\u0006_\u0018",
         "k<B\f\r0,8\u0012@g48.B@gw2'A\u0006\u000e#$+J<Xt+eU\u0006\u0002-4e/",
         "\u0006-in[N\u001a3%w$I\t\"Xu]F[) /YM\u000fNbtCO\u0005w3+KDe",
         "\u007f_\u001b\u0015]a:_\u0003\rO^)\n\u00019L:;\n}\u0007\\8x\u0000\u0005]X3,g",
         "5\u0010F\u001dd\u0002=\u0018R\tT\u001e \u000eI\u00108,qK\u0018Kn{t\u0015[\u0019n\u0012 \u0003W\u0012T",
         "<2\u0010\u00060?2qA\u001fZ7|fb#\u00023o+Q\u000b\u0007\u001eh\u0014o\u0013\b+:\u0006RU\u0004/\u001f\u0003oT\u0004\u0016\u001f%F/6imvl'\u001c8,\u0017\u001c3'n4sp2'\u001e93\u001a6\u0013\u001d\u000f/\u0010/\u0015<\u0016\u0001\u001b\u0002?h\u000b3AR60n\u0012R\u000f+,`sm+d\u0016+t^\u0001=<ip\u0018mc5\"$\u001a\u00047#./ R`,`0\u001a\b93`J",
         "D0\bMa^Ch\u0017@\u001dID)\rXq{\u0016dR\u0005\u001dAL0\u001fCoF\u0014/\u0012?",
         "\u000b\nR>7P\u001a\u000fS\u00074\u0000J:XY.b\u0007R\u001d\u007f8`+/\u0018M\u0001n\u001d$ND \\\u0006\u0018\u001c}!E\u001cSb;\u0001S\u0004\u0011ih-r\"\u0001ZK)\u0011;9\u001dl\u000f]\u0018\u0007PN6\u001d+:oymc\u001d/pd)P\u001dRYg\rp\u001f\u001fG}/b\u0005\u0006XI\u0001P\u0001S\u001dz\u001bJ\t%\">h\u0014[SS: Q\u0002c\u001b`#B\\\nOv/IfYC`>L_\b\u001ch5,",
         "\u000f\\%\u001d\u001d6]\f!\u0003,hTP75MpHj?3KqYR5\u007f\u0011fHQ=D\u0015rY\u0007XC\u0011mO[i\u0013UuW6",
         "U\t;9e\u0002I\u0017w \u001a\u0007Q\fv+{\nMjj;|RQ\u00120?w\u00066Pk%u\f\u000f\u00014-~l",
         "\u0006V\u0019\u000e\u0002\u001eIJT\u0005b\u001cVH\b\u0010\u000e.\u0005\fWFb\u0014^Q\u001a\u000b\u0010\u0013\u0006N\u0017w",
         "8P-p\u0016v3\u0017z.w%3A(nwqmRqnM+4Mq\u0014",
         "^6+\u001fM{E'0Gr.Z8-A\u001e\u001c\b{t\u001fr!W) E\u0019rE)&&",
         "zIX=;\u0018xM\u0014;A\fn\b\b8->:MSgpi:MPbq\u0018>\u0005\u0015;A",
         "\u0000_\u0010\\ru\u001c\bBE\u000f.\u001c\n\u0005t>u{V\u001aQa\u007f\u0012\u0002\f]jE",
         "\u0001\u0018p&\n:\u000f[!?`2AL|\u0004*\r(\u0012\u0010\u000e\u0001+\u0003\u0004:4/o3\u0006/\u0012\u0005.\u0015)|1,),=1r!+R^>\n\t=\u000b\u000f8\u0016\u0000\u000b6<\u001ds_*U\u0010\u000e\u0001\u000e\u0012& <4]\u001b(0~\u0015\u001f6T#\u0002*\u000bf]\u000e\u0011\u0015\u000e\u001b//9q\u001d*\u0007\u0007\t<\"(\u000e.\rMY0\u001f\u000ez$\r&\u0013\u0005@*[)U\u001a0)\u000e=]`",
         "<\"B_ce-3I\u0004\u001a?*.KSv\r}j\u0011\f$Z~5YZ 3*#UQ\u001a",
         "\u007ft\u001aki9wr\u0017{\u0000#yg\u0018|l\u0011-$G+8F\u007fi\u001bgp'd\u007f\u001cq\u0000",
         "\u0017\u0004\u001cb9M\u001cCK<X\u000b\u0011\u001c\rk#uACO9i\nE\u0004\n|:u",
         "z9K\r~sh3]\u0007\u000f-*x]2p\u0016>\u0015Z7B8c8d\t]\u0006G\rk.I\u0004=\u0005\u0018?V8|\u001eF01rl*dT2#;jo\u0015V\u0012M\u0005\u001a\u0002vwG$_^m6f4T*q1E0a Q\t<)\u00145}8C:ITn!o\u0010\u001e3S\u00148\bl*k,?/\u0019n5)a;EWdvi0%",
         "L\tJ\"\u0000G\u0003\u0015\u0007)`E\u001c\u0017[<\fwL[\u0001j`]\u0018[]a]\u0019\u0001\b@[",
         "bq\u0006oHljy\u0012{x~~t\u0012hx* mY\u007fBpyrY\u0005",
         "E\u001dM\nS\u001b\u001fAH\u0012nF\u000eQI\u0000\u0011FS/66\u0001[`\f(R2xe\u001eC]/\u001c\u00183<=\u0002y\u001b3\u00142,Lp\u00048R\u001c|d\u0000<\u0013#\u007fZ1\u001f\f#mA\u001fC\u0017W\\^\u0017M\u0014\u0010|_2J\u00022af\f\")\u0011nSG\r0\u0014SD/\u0018\rVss\u001d-\u001d/\u001eo2Ol\u000eZDC\u0015\u0014T^O\u0017rST]\u0012\u0007H\t\rB\u0012}",
         "\u0019O\u0019/nV\u0012\bNq\u000f\u0016\u000bOu+v\bHT\rqr\u0003\u001c3\u00152iP\u0011KO6b\u0004vS\f-1\t\u000e\t\b&en",
         "$,>\rHI6,f\u0006wQ9\"7\u0010\u001bcmfhLwD/n.\u0014\u001eI4/>w",
         "\u0017\t_Et\u0015\u001f\t\u001fE\f\u001a\u0018J\u000f\u0019`(L\fRB7\u007f\u001eY\r\u000ee\u0000\u0016_\u0000\u001e\f",
         "s`\\p\u0016\u0019u'Nt'\r{\"R*K?,n\u0003|'Q/f\u000f}VUg#VM\u001d\tq1RtLVy:2",
         "]\u001e*\u0007bf\u000fB8\u001e\u0010{\u0000Z-\u001fkl'U<\bk\u0001TC2\u000b*h\u0000U>\u0000\u00108\nV._yl\u001cZ%e",
         "L84,?\"B{e5U*\flA\f5\rO\"N(o/qp]}6\u001dD\u0007f<i)\u001a|o\u0000\u0019\bz\u001fH\u001a)\u0003\u0010\r8{6v\u0010'K\u00072\f\\xY,* _x^#\u00125d\u000b9=\u001f.\u001e%h{+\u000bx>b%/\u0014l}i\u001e9\n\u0011$V\u001e\u0015\u0013z\u001b@\u001c\u0012\u000bf+@Glv\u0018}46h>]$\u0004ve#Exa=7q\u001a@;}+\u007fZza$4\u007f ",
         "c5], G{:]lQ^tc\n<+Bcd\u00131=~hya?2\u0014~z\u000f#,Xg\u0005\u0002?`^zk\u001e!,G\u0005",
         "O\u0007:\u001aT$\u001c\u0007|\u000f\u000e\u0014\u0013\u0017k-wE\u001diz\u0017kr\u0017[$\u0018Wu\u000bu\u0016(RX\fg)MZiLw\f(KX\u0010C.\tH]=T\u0002\b\fu\nF\u0015IJ-\tP\u0015@hq3p\u00163\u000fO\n\u0004:\u0010h~\u001b|\u001c\u0000nD/a\"7\\w$@\u0002\u0016nh-U9\n\b+0q&47%FW\"IRn\u0014\u0005}q\ru\u0011T'H\\*\u0019_G",
         "Kr+-;m\u0004nf&[o\u001bl:37]H(fk[g\u0013u(()`Kj%T",
         ".\u0017rX\u0000a%P%\u0006a!<\u0017_R(3:\u0006x@a98\r [\u0019c<\u0006t<\u0001 'UyD[$,\u0001\u001e\\\u0018?\u007f\ff\u0006\u001c4+k",
         "3~>n\u0007>y}:f?)/(\u0003\u007fP'o4\u0001F|\u0014~xbnx\u0007:@lS\u0007\"9<&\\S\u001diZecY|bY\u0000=d3lc>Yx'Jz'fp\u0016g=\u0013dE\b<F=`^}?OdzQs}g$2{\u0002zUc_ms?M\u0018R\\ NTgnxu_@\u001b\u0003\u0006+qjfjR=}a\\:\u0006t>4->N1g\u0004",
         "bU)\rR!zAiE87kT\tT\\%k(7D^faPm@U2\u0006",
         "gYAu\u0011\u007faOBqa\"*\u001f\u0004M\u0011,Bbg^\u001b.xH\u0005]\u0018$Y\\\b ^\nwIqY>:wOs@\u000e!c\tS-:7Wjgz-=bNe\\Q,J\fjS%~VKT[(5lTd@:5kq\u0005[\u0001\u001chjhOQ\u0005\u007fItu\u0010\u0015\\nFS0~D\\y\u0010X t]\u0002y\f6xV8*\u0000 iS\u0001{_(b3",
         "m\u001c12.Df[flO\u0006o\u0005:(\"|b\u0019;h(\u00048\u001d0<O\u001c{\u0006c17F\u007f\r7V",
         "T4\u0014\u001d]\u0004_sCC<Q]4\u0002\bgQGH\u001b\u001a\rGD&\u0007\u0004A^;",
         ").un>\u0001b|'1\u0006\u0001ubylj3$#%4:d\"\u007f~df]s vo\u0006",
         "L0.\u000bJ0O7m\u001aJ\\'Hk%g=\u001ecpIlaLrS+rc,Ut\u0010M9M1S\u0013D-MUSNV\u0015.}M$\u000b#,E^\u001d]!\u0011N-\u001e\n\u0012\u0018Bt;L\u0010\u000fU|)j\u0004\u000eSCE|\u0018\u0010L,\u0016L.\u001b0P\u0013k\f3b*%m\u001c\u001eFT\u0004\u000f\u001c\u0005l_46a\u001fwt\u0011\re\u000bf\"t\u000f;\u0007b)\u001d[-\u000bi\u0013",
         "?2,\u0002\u0013t#,`\u001blq8<t\u0003l%f/-\u0003V\u007f?0-y",
         "^Rr\\[/XDqX+r\u0013\u0014Q\u007f\u0016Eo\\{b\u0017IYhhk\u001bm\u000e][S\u0017JVjf_gMeHfCgq}bNFEl\u0000Uf\u007fRy[i4AML\u0001hjgqmP\u0004TFyYQXG\u0004s*S\u0006@[\u0016IorsVK\\yUsvQSd_IwB'Uhk9\u0012pMV1PFfA]\u000b\u0003JpPX2R\u0015x[8",
         "{\u0016)`~k-H>|@|9\u000b\u000ez\u001e\"|G/?y$z@'`\u000fXoD\u0002r\u0012}Ie!N\u001ezMM!\\qagV\"R\u001a -Y\u0001}p#|c)@\u0019r-\u001aym\u0007]Ld*F<@|}\t|qA^\u001f\"E:^vD?h&TMM\b88WgB\u0019f! gv\u000f\u0002/#q\u00188{2crGC",
         "aG6\t9Mj\u0000aWX\u001ei]&\u00049\u0013ux7\u001cX\u0015w]d\n OsV0mb\u0014iT:T3Ka_Z",
         "\u0013N\u000bbDJI\t\u001a>$S\\[Q\tjFN\u001a=6_{\r\u00143\u000ehM\u00114%\tUR/.\u0010\u0002]\u0006>\r_9vu=2\u001blDrIH\u00132\u0014]5\t\"haTK,\u000f(\u001c]\u0000G\u00139iW<M\u0003\b\u0014z\"F\u0006,\u0014Y\n\u0006\u0018;|U\t(-b`N/F(-A\r!K\fRNV\u001d\u001a\u00029\u001dD\u001d\u001cakCD\u001eM\b?UH\u0015w\u0002kN\u0006\u0010\u000bX,_Zp",
         "b7830+ab,;J:ya<b6<\u007f\f\u007f1&6>76s{5o\f",
         "YG/;\u0003\u0003\u001eC\u007fwi\u0018K\u0002+K\u0012F:s#E \u000f,Q?iY8\u0006Q\u001e[\u00136\u0018p>o\r\u001aVc\u0000R\u00138\u0000\u0010s4(\u0018:I LR&?s?oV,\u0003S\"y&\u0005Z\u001e\u00061\u00164\u001bU8K\"2[u:t'\u0005\tD'i'?#m\u000eW\u000b3VR\u001a;\n\u000f6tr\u000bT\u0017\u001cI'0P\u0003\r\u001fB2\u000e\u000f\t\u0014+f\u0018\u0003\u0002.xj\u000e\u0012\u0007\u0017)5\u0006\u0019g",
         "*=K]~R7v\u001f\u0003\u000fQt*)\u0005ut\u0014bLWAX1d\u0016\u0004Nk\u0000V\u0001\u001dbJ;m1\f2\u0004fk\u0002\u0007Wf&78;_S9oKXn\u0005df?\"hs88\b\"U[\u0015l\u001c\u001akE4L/*W{\u001f]KXfT%a0\u0018Q}\u0002e\u0011$Ej\u0007A\u000fVJM$A\u0017g6S*hI\u000ebE&cs^hF6<\u001a\n~J=\u0006",
         "\tbJ<a7ZpJ:\u00029\u000e~G6n\u000bR?\u0019m\u0002mSnBig&\u0001<\u001dQ",
         "\u000b\u0018]#\fZ\u0000_\n}m\r\t\u00181'\u0014\u0004Z\u0003I}\u0010\u000f\u000edQ>\u000b\\\u0003\u001c\u000b:\u0000\bd",
         "\u0002x\u001e&T%\u00060[\u007fd1V=F|\b\u0003\u0002y\u001e%^T\u0002x\u001e&T%\u00060[\u007fd",
         "\u0014@!TD2\u001cH5@t.\u0001^.Y\u0018\u001cP\u001b\u007f\u0005KK\u0014@!TD2\u001cH5@t",
         "V\\\u0011d4d\f\u001b\u00008T}\u0019I4\u00176TW\u0019)7,Wg\\\u0011:/{r<6\r\u0017W_\u0006A\u001el\u007fT'#\u00183FHX:e*T\u000e8\u0005\u000f7f[Z?l1ZK>=+.rV[\u001c;hEV$90+He\u0018\u0018;\bWw\u0003\t4h\"~.Dl\u0016C\b46(\u000bgy\u000e*Tm\u007fG\u000bA=9iK\u0000{i>cR\u0000@m*r\u0004e",
         "`\u000bwB\u0007Xb\u000f;D}LtJ'G\u0011~ \u000f|\u0018M)(\u0006+EELcTy\u001a}",
         "RWjVJwAC)Qt~\u0001\u0011+t/YgD\feK!K\u0007\tZ(a\u007fC`d\u000ea\u001c\u007f>u\u0017xM_2y>%K{i\u0002\u0005]Dl\b~-U`y\u000bY\u000bcT_>H\u0011r|a\u0013\u00014yVq,{-BTR\u001c\b8#CFkx3Jfw\nF\u0015J]l3q3`KM\b8M\"\u0015\u0000aIIjPYQ",
         "\u001bJ(99r_S{$\u0003*\u000b_x8o\u0018W\u0012$_~&VE\"b:?\u0005X\u0018eb(\tC!4= \u0002#",
         " \u0013\nB\u0014:+T]\u001cul(\u0015+O\u001ebO\u0015V\u0019Eg?\fVT\u000f\u0002pU\u0018\u0016\u000f8*\f\u0007\u0016u",
         "u3\u001cF[,<qAE\n\u0017,`\u000bm\rg0\tJJ\u0007x,0\u001b\u0015\u000fsL",
         "*dDT'\u0004\"d\u0004T_\u000b%'\u0014\b39qaISan%d\tWd\u0015sa\u000b\u0016_",
         "/WTl9^!\u0014\u0005uSVo\u0003\u000bX\u0017i9R%Y\u0015c~c\b^+\\\u0001\u007f8:-\u007f\u0018t]Y6b<E\u0001G\u000bl;CY]\u0012Q;Q.C\u0018B<V(a\u0015\u000f<J\u0006h7m\u000eI\u0015@-x\u001eW\\c\u000eK1J&}i^\u001bm?X.prT\u0014L/\u0002$s.9.O\r~\u001e\u0007j\n{\u0012TvnB>Kd>4A-\u0015\rj\"M&/^f4\\#\u0016\u000f9<WC",
         "N\\@\t\u0016\\J\u001b\u0005LE#\r\n\u001aQYN6\t\u007fH_\u0012\u0017\u000e\u001f\nZD\u0013gEW@L\u0017^\u0014\bHGw",
         "A6AWj\nI0LG\u0003\u0010G%C@o\"\u0013f\u001c\u0018<u\u0013`\u001b\u001a3\u0004\u0017(^C\u0003",
         "\u0012p\u0014\u001c\u007fl\u0015(\u000b\u0011\u0003{\u0012i\u0011\toI@$I_\u0003zB,\u0014\u0007`n@kMn",
         "Z?w\u0002QOB0wB VMi \u0012ZJZn9\u001fLhUwK\u001d\\AXns\u0016\u001b\u0016\u0006\u000f$\u000eLI]7/I\u001b\u0017<",
         "fH\u0001N\u001f@,K\u0005F'Wz\u001eRLVphT\u0011nuj-L\u0002\\\u001bcfkRG\u0016`\u0011M\u001c}\u001b\rjH |mm\u001b_[|v`5N\u0019LG\u000e\u0012J$l\u001e[\b\u000e-JvY\u0010k/@J\n\n~YZlU<{\u001fx@H\u000e\u007f\u0006_|q)u(Eft\tc\u0001\u001dJ\u0003\u0010\b(#\u001eU$\\YJJC(Wc\u0012\u0017^3\n\u0006YE\fl2",
         "5<\u0019-G\u00126i\r%=\u0018?b\u0000kP#<\u0007\u0019m\f\u0002;g[hZ\u0006R=\u0006rR\u0002klYzYb",
         "lHlk4d'\u001a>4\fd0\u0004`i`VgF:71\u0001g\u0019gal86Foj\f",
         "R=&r0?N#jkO+\\;pw\"\u0010_^iq~1X>+t(51dvn 1\b5)f+Q",
         "\u000bP\u001d\u000bV*S\u0019E\u000f.%\u000f\u0014\u001bWB\u0017RSA\b.y[PF\u0000_}\u0013\u0015\u001f0\u001fp\u000e\rCUT\"\\R{",
         "fsGp\u0019X~|G0hAq%\u0010`\u0012]f\"\tm\u0004~a8\u0007\u0000\u000f\u0001~{\u0001p\fTjs{gSD89\u000bd\u0006P0C",
         "\u00189d4n\u0012\u0016z5-\u0004\u001aXm6\"<:>\b0\u0007}/9\u0005\u000b0C@0;+!< .>e0gGM\u000f\u000ffJ\u0005\u001d3\t`_\u000f?\u001f\u001f\u0015Z#O8;6=%?\u001e&\"d\u001e\u000b\u001el\u0006kF*\u000520BA\u001d>(25 -=%=c.\u001a:*\u0016TC$::\u0013cA(82_i@\tyo$?E\u000b8Tfc\r\u001a{=2u\u0001\u0011A9:a\r\b3>b~\u0000t",
         "@\u0013\u000f'&H\\\rC>Y\\N\u0015Y\"4&C\tXb>^\u0019\rS6Y\u001cB\u0017Q<`M\u001d\u001fZ\\",
         "\n\u0003\u0011qr#X_\u0003h\u0000>WG\u0016i{):\u0000\u001can~ST\nmeD\u0003^\t}:-WH\u0005v\u0000",
         ",\u0002\u001b4z\u0017+Z\u00049\u0006\u0000,\u001b\u001e!j2~V@~\u0006_ \u0000\u0011&?\u000e\u007f\b\u001aF",
         "\u0000\u0016ckJY\u0013\u0002 ltPSP\"t\u0013I3$\u001dw6m\u0005!\u001e[N\b&&'l*D&\u0010'D+Z\u0015\u0010\u0004G\n\t\u001369L>e\u0004\u001ccT\f^\u001027a\bK=\u001c=|IO9\u0000e>\t\u000f\u0003$bZ\fx\u0007\u0007bJ0N\u0015\u0000=h\u001a\u007f;\u0015\u0005?1dBC5~\u0019[\u000e1\n\u0005\u0004NO\u0005;l\tU\u000e\u0015X:NKO\u0006b`\u0017TO|",
         ",]\u0014\f\u0007l4ITDmz%\\)Q\u001c\u0015(Y\f\u0002\nmr]\u0007Vm",
         "8F1'#\u0007wZ|,C\u0005hX 9/7?\u0018}g~`<\u001dxcs\u00118U=:C",
         "\u001e\u0007WC4!T\u0004SK\f6\u0002QxpC\tn@zCQ.\u0016\u0011SH6\u0011u:NQR>R7j~N)h\fN^O,b\fVwA9U\"nck\tdBqE6\u0016\u0012FIUj#k\u0005yrQ>\u0011Lzp5\u0019S\u001eq\u0017M\u000eV@R\u0012W\u001ac\u000fJEb(G>\u0005p1\u0018g>Q.5j\u0016@\u0005_1\"S\u00195\u0017k!@G\\C}-K}\u0005Tn>\u0016\u000fOWj6.",
         "rC$I\u0003 |\u0000uPi(2\u0017zg%5 \u0005pR\u0018\u0014BWS|\u000f=PknA\u0010\t%JD@(\u0014GRWE\rr[XXKU\u0000!g)\u001b\u0006\u0011Ff.i5\u0004X^Y[\bp}g/l\"< \u007f[O(\u000b|K+\u001a\u000b\u0000[@nI7\u0011Wu(\u001b.?&\u0003i\u001d \u000bR\\H\"\u0004rc\u0003/YRwaB\u0014O\f(lGfHT7a;",
         "}=:TmB`vn\n\u001cA#*n^,yc~X)SxJKF/Ng3M@/$}PVE2a~P]A\"{hBKo\u001elF}VI(E\u001ffyNRM~>Db?aam?p\betABY\r,bl`:\u000eXFB\\=)C\u001a]y2VfukAAWr\\No[n%C}h8\u0007qUqc\u0002PuI?l|\u0017q\u0019s\u0006",
         "pA\b\f{/t\u0005X\n(O,\u001d\u000ets(;\u0012R\u001d'>7\u0019hM-='F\u0001\u0019;1,|Q\u00138!s\u0015\u0005\u00054*I",
         "ZgV\r\u0017\n\u001ee\f\u000b+\u001fNc\u0006TG-\u0018'X\t\u0012zY/Y\u0003N\n@/\u0014I+E\u0019aVI\u0011\u001f@~V3",
         "Ure! qQ: x\u0010e\u00017={|WUzb#)\u0000W!>d,eQ42c\u0010<Q*!q!l\u001529\u001c*a\u000b$=%{>\u0003/]",
         "q\r\u0019'(\fq\b[g\u0010\u0014d\u000f\u0006{y\u0018]\u0001\u0006k}~9\t\u0005ypGhV\rr\u0010",
         "5\b\u001f\fyt)\u0016S\u0015\u0006{*\u0006T\u001ez},k\u0017MjwmP^\u000f7t<k",
         "%,PIGKo/TA\u007f\\9z]C:\u0004.<\u000e@\u0000S)\u0007_\u0014<U-;PI\u0019~LfSH3Gt;\fU0\u007fj'[\u001b3~V\u001c]o\u000f\b$\nvc\u0007wRlH\u001f UngOc?\u0000y-xB\u001c`KklZ\u0018DR\u0018\u000bO\u0003aL=\n`<\tG$ja\u0018Xu?o$F^g8\bM\u0012Hk32\u001e\u001e^z6\u000bOAVqV",
         "\b1\u0019\u007f3~PxA{Kq\fu\u001f#'CQ2N|Ki\u0002v\u0001*1fZn\u0001D6}QoEyrd\u0002r\u007f:3%\u0001`\u001fx6s\u0005\t\u0018\u007f5,\u001by\u001b*!$a",
         "[z?\u0004\u0010\u000e\u00033g\u0000h\u0001_>9X\u00043\u0002\u007fa\u0006h]\u000bzd\u000f\u0019YC?=?YT^'aZ\u0012\u0006\fxY\u0005\t\u0003]\"`TV\u000bVB",
         "=g)\u00027Hg 8^WQrr\u001eY\u0006lo$%\u0002\b\u007f\u001a\u0013\u0005l\u001e{\u001c\u0007\r{\u000ej0\u0006\"\bnU\"2)plf`n<@\u0012^\f%(\u000enJ;b\u000ec6x\u000f4:\u0003+\r\u001d\u001c&\u000e\u0012\n\u001a% @<l`\u0010\r\u0003\u0018\fc\u0006\f[%f`7\bj=\r\u0012a\u001e\r3H$:\u007f2nS,0y[:E ;CX7Y3=(\u000b%Y5^",
         "\"pX)*E!%L!PT>\u0006Ci,DEqGv?U| \u0018~45",
         "p\u0011\f1/\u0011~R](E\u00190EF+\"\u0000P1y(\u0007$f4z\u0004\u007fAE3C3\u001b\rE\u0005C\u001b\u001a\u0013v\u0005`\u0018;@p#]\u0013\u000f,g\t\u0007\u000b=\u0017s'S>9\u0002^\tY#x\u0006Z\u0015\u0001a8F`1\u0006\u0005=1d\u0012\u0006\u0015\u0001\u0007v\u0015Y7+6X\u0000a`\u0000-!VQ!(\u0012m$nZ|E$T\f+x\ra\r<0%\u0011q\nWc7\u0011wi\u0006;\"\u0013|PWd*\u0018\u001c",
         "G<6O\u0014CV97v\u0017\u0013\u0006*\u007f6?YM\u000b)\u0018#c`l'\u0006\u0013mA\u0016\u001e\u0010-\u000ee5|9\u0013~je/.2|\u001a1\u00189\u0019~U1\"\u0004\u0017ak\u0012#\fBF\u0010>w,\u0002[x;\u001d\u0006\u001bTln&ICf@\r&9+Vt'87\"Ok?\u001e50[X\u001e\f\b2\u0005Z:FO\u0015MDo/\u001b\u0003AOU!M\f\u0007P%\"\u0018\u0018\u000f*",
         "~j\ffh\u0005oo\r_kU?|8%r\u0015H3\u000e3_\u0003vX$>49Wg\u001dd~%+[#db\u0017KZ<\u001cL\u001dmB\f\u0015\\+mf\u001e\u0003L2oj\u001c\u001509h:;\u0012cCJy\u0001\"d\tH9\u001e\u0000s8z:<\u0019m\u0012\u007fJ\u0013e>\u001fb\\D\u001dW+Xo6\u0012J\"AB|fi\u000b}9\u00152\u007f\u0007v\u0003Efd\u0019r=\u0016bk\bo\u0003",
         "\"X\u0013\u0000uh,\u001bB\u0019\u001f`b\fb\u0019on7C[ {o~rE\u000fa9,b{\u0010CU\rQ\u001bWaN\u0000Of\bvO EJ\u000fxB+@\u0012Re\\\u001fA\u001d[Ml }X\u000eP{!^A\u0000sd3K@U\"Y\u0013q\u0012.Ol!YE\u0012}E\u0010\u001aa%M<\u0016lF&t^'qLk&<v\u001d\u0013\u001a\"t3D#Rxw \u001aJ\u0006n{+ \u001cQa54\u001aF\b~5N",
         "w% aD%f !XGu651\u0006X\u0016#\u000b\u001c\u0001Ki+=a\u0006Ofc|\"6}dS>\u001ad\u00195w'\u001b\u0014\u0013=E-o\u0017@`@\u0016\"2d\u0019[-/\nr\u0005v(0;\u001c`}s\u001abK\bB\r1gg:Ss\u0014\u0014l\u0007Ks\u000f\u0007\u001dgp\u00056*@$C(*\u001dp\u0004s Pa\u001ba'|!eS$~Li?P7 %=)\\<\u001a&05O:qu\"5IY"
      };
      g = var4;
      String[] var5 = new String[161];
      var5[2] = "java/lang/Integer";
      var5[3] = "java/lang/Boolean";
      var5[5] = "java/lang/Double";
      var5[7] = "java/lang/Long";
      var5[10] = "java/lang/Void";
      h = var5;
   }

   private record MioType0407(long a, long b) {
      public boolean m$$DSdpVzAutFgG4JcXWmq4OnCyS8vBrXL516rOrQc3xZq3Pe58ANJBreHOjjQWg5rGFPYjEemKORMohArtUs8KHNjHGOe0zsERb() {
         return System.currentTimeMillis() >= this.b;
      }

      public boolean m$$pTwV0IwQExmdIoZFIQFHND3Y5YQxrBkV62bvI25c56BsQRCY7dq7Ixr8jvhhyLvqKlLFVI2u9SzxMfd2iaaL3UTT6TALll1s4() {
         return System.currentTimeMillis() < this.a;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}

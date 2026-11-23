package me.mioclient;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;
import me.mioclient.portable.NativeBridge;
import net.minecraft.block.BlockState;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;

public class BlockerModule extends MioType0259 {
   private static SpeedMineModule m$$gHmuz30VIM5sMXgNlVYCa3PJG0tKKSoFkH42qDJtdIpnBMPdCP3QtX5ZXozTFclMGLkygiIGxpn8xOeHPWGKor6SIctWBgZqc;
   private MioType0042 m$$DMFeJaLg8UoKSItVJoW7HuYYa7i7sCHZMhsPU5HLy3q9XcSwbsH5uiKGwtBoae0A3kYfyD4j9rg93W4eeAjvuPR83kU06Wi0h;
   private MioType0042 m$$aifpy9PILgkINVygtQeF2H0Ston4x2F0eE1MqnBIUsDEqE8mmKPnOZ3JYsjiRFdErcoj3h7FQHyYoEzLCNZxElJOyxOwisCxG;
   private MioType0042 m$$3J9cSH2VYv6hEqZ3JUTpYF54pAiiDSOQiT4WOT3NDfh3F4zBMJKt0v6G8Uf1ayXAzoOf8uBpRHPV2V34yztCLWabyAE4XG9N3;
   private MioType0042 m$$6AyvW5wxON34rp1mVcQhj4e3ZOLv7khEvCdKrZ3nIuy14y4i5yfUCuqq8U4u9iJAS6BY7gu9KOXywSpLNI768RN0FreOp9mzd;
   private MioType0042 m$$VaIu97qQiFfbRTm46JDheeRCsSeY9f7si1TSVEWd6sBfRqOR7ghWIvkbzGcKBqkJdkJFJFnilqJVr3Chq0Jfq9xcDJZAaHhQL;
   private MioType0042 m$$ImDF26vtVKJBiLnIguhZ7IWjV5COQtwKbjvs9cadBo25ilkwKnaRf5Bu3VxN3DzqNtlYRohxAoCFEYdTb6pUW9ZER79cdMtDS;
   private MioType0042 m$$HiKPJYReFXDpAxOhvjwP7L8ribudYtawGxWw0XJzpN79n9VIKkrCQHZ7ArHxuhvIdRXSrYaJ6RrTsUNdPYdi8NgfEKPmvLF5M;
   private MioType0042 m$$nne5ycjPU2qyFB3sxOcvdW4RNj0mk6EF8TwcRqHLkkUF59exrH4AA2PVtSVWXaNOiY1iX8a6O0BshQl77duVBY17v7I9OtFl9;
   private MioType0042 m$$X3vLo0VyDZJ8s3TbElNQSJSpe7WmOlwEa8BtFL248RCBGs2c7m7RzQq4YqWEt5Qqa8mcTstZeAJw1Ha8MidzoPzQ16mEyMQtM;
   private final Map m$$4nlxF0DfK1YcQqX9GcNPRGwTvE4bMJea4ee7op8pi7fnFzL0SMHJDTNEC8glfvOjVdtp7xtoNWadvieLW4ueo2OqvaOq9F7Wv;
   private static int protectionSeed = -1469520570;
   private static final String[] g;
   private static final String[] h;
   private static final long[] i;
   private static final Integer[] j;
   private static final long[] o;
   private static final Long[] p;
   private static final Object[] q;
   private static final String[] r;

   public BlockerModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.COMBAT);
      BlockerModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$4nlxF0DfK1YcQqX9GcNPRGwTvE4bMJea4ee7op8pi7fnFzL0SMHJDTNEC8glfvOjVdtp7xtoNWadvieLW4ueo2OqvaOq9F7Wv = new HashMap();
      MioType0042 var10000 = this.m$$m8RFBhCBNvndIs2yhqmniTckd2GTWwgp2a6eoMsIgeIu6wEyxNpQU6t0h9G3I9TLfpCkxrsZPM1j6oHl3SP59viLntDWOYNaI;
      boolean var2 = false;
      Boolean var10001 = var2;
      int var5 = 984079846;
      Boolean var4 = var10001;
      MioType0042 var3 = var10000;
      var3.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var4, var5);
      var10000 = this.m$$aifpy9PILgkINVygtQeF2H0Ston4x2F0eE1MqnBIUsDEqE8mmKPnOZ3JYsjiRFdErcoj3h7FQHyYoEzLCNZxElJOyxOwisCxG;
      Predicate<Float> var12 = var1x -> {
         MioType0042 var2x = this.m$$DMFeJaLg8UoKSItVJoW7HuYYa7i7sCHZMhsPU5HLy3q9XcSwbsH5uiKGwtBoae0A3kYfyD4j9rg93W4eeAjvuPR83kU06Wi0h;
         return var2x.getValue() == MioEnum0136.DAMAGE;
      };
      int var8 = 462569197;
      Predicate<Float> lambdaLocal7 = var12;
      MioType0042 var6 = var10000;
      var6.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(lambdaLocal7, var8);
      int var10 = 1145116624;
      BlockerModule var9 = this;
      var9.m$$tn53MVl2LS6AEj4ZxUds7nAxLeC3Hczip1QY3KWoXeJR8J1XMKHCmNhe5thf5ciZpN62XLFKT9xXqUDMltvIlvkQFFOxHYOIq(var10);
   }

   @Override
   public String getInfo() {
      MioType0042 var1 = this.m$$DMFeJaLg8UoKSItVJoW7HuYYa7i7sCHZMhsPU5HLy3q9XcSwbsH5uiKGwtBoae0A3kYfyD4j9rg93W4eeAjvuPR83kU06Wi0h;
      if (var1.getValue() == MioEnum0136.DAMAGE) {
         String var10000 = recoveredText$2();
         Object[] var10001 = new Object[1];
         MioType0042 var2 = this.m$$aifpy9PILgkINVygtQeF2H0Ston4x2F0eE1MqnBIUsDEqE8mmKPnOZ3JYsjiRFdErcoj3h7FQHyYoEzLCNZxElJOyxOwisCxG;
         var10001[0] = var2.getValue();
         Object[] var4 = var10001;
         String var3 = var10000;
         return var3.formatted(var4);
      } else {
         MioType0042 var5 = this.m$$DMFeJaLg8UoKSItVJoW7HuYYa7i7sCHZMhsPU5HLy3q9XcSwbsH5uiKGwtBoae0A3kYfyD4j9rg93W4eeAjvuPR83kU06Wi0h;
         MioEnum0136 var6 = (MioEnum0136)var5.getValue();
         return var6.getName();
      }
   }

   @Override
   public List m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba() {
      int var9 = 1396976350;
      BlockPos var1 = MioType0342.m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(var9);
      ArrayList var2 = new ArrayList();
      int var11 = -1352251537;
      BlockerModule var10 = this;
      List var12 = var10.m$$PciGzJA9kPD0pvzAnBcNrK6yehb8DzSZgrd9kJkpscGEvJLRa1iS6F7HHPB7iOV7TsubGtMqie1ZpOGCNqcAubCATzM9KnVoh(var11);
      Iterator var3 = var12.iterator();

      while (true) {
         Iterator var13 = var3;
         if (!var13.hasNext()) {
            ArrayList var72 = new ArrayList();
            int var21 = -145188176;
            BlockerModule var20 = this;
            if (var20.m$$dK8ofrlaBQKUvkIzAWIoHn17hUg1G06fcE2Xh1iXrOrwUUc0oQ96a1vz0NBBjppD6ymMRFlk5lc3GElC9GOBGHzzwV9G1o2rr(var21)) {
               BlockPos var22 = var1;
               BlockPos var10001 = var22.down();
               int var25 = 545745069;
               BlockPos var24 = var10001;
               BlockerModule var23 = this;
               if (var23.m$$bIh7Z2iw22RIXQNqmDPtFeV5v50AxFxGJ3Udqi7PwsfEQyuctyrHQMdJ5vMbSKYQLH16rJOT6SPQNGle7YjADjD4imCg3WXgq(var24, var25)) {
                  int var27 = -1432481553;
                  ClientPlayerEntity var26 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  Set var28 = MioType0342.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
                     (LivingEntity)var26, var27
                  );
                  Iterator var73 = var28.iterator();

                  while (true) {
                     Iterator var29 = var73;
                     if (!var29.hasNext()) {
                        break;
                     }

                     Iterator var30 = var73;
                     BlockPos var5 = (BlockPos)var30.next();
                     BlockPos var31 = var5;
                     BlockPos var33 = var31.down();
                     ArrayList var32 = var72;
                     var32.add(var33);
                  }
               }
            }

            ArrayList var34 = var2;
            Iterator var74 = var34.iterator();

            while (true) {
               Iterator var35 = var74;
               if (!var35.hasNext()) {
                  return var72;
               }

               Iterator var36 = var74;
               BlockPos var75 = (BlockPos)var36.next();
               MioEnum1356 var37 = MioEnum1356.SURROUND;
               List var38 = var37.m$$0KrHVg66eZLyT5l5cHBigBePdaOGI2pVk0fgZBJMslVinEfllknKzspW5JLg959n2Rn5KuJEA7VJuxUmyK0vPKw84vpbBKmJb();
               Iterator var6 = var38.iterator();

               while (true) {
                  Iterator var39 = var6;
                  if (!var39.hasNext()) {
                     break;
                  }

                  Iterator var40 = var6;
                  Vec3i var7 = (Vec3i)var40.next();
                  BlockPos var41 = var75;
                  int var10000 = ((Vec3i)var41).getY();
                  ClientPlayerEntity var42 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  Vec3d var43 = ((Entity)var42).getEntityPos();
                  if (var10000 != (int)var43.getY()) {
                     break;
                  }

                  ClientPlayerEntity var44 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  Vec3d var45 = ((Entity)var44).getEntityPos();
                  BlockPos var8 = BlockPos.ofFloored((Position)var45);
                  MioType0042 var46 = this.m$$ImDF26vtVKJBiLnIguhZ7IWjV5COQtwKbjvs9cadBo25ilkwKnaRf5Bu3VxN3DzqNtlYRohxAoCFEYdTb6pUW9ZER79cdMtDS;
                  Boolean var47 = (Boolean)var46.getValue();
                  if (var47) {
                     Vec3i var49 = var7;
                     BlockPos var48 = var75;
                     if (!var48.add(var49).equals(var8)) {
                        Vec3i var51 = var7;
                        BlockPos var50 = var75;
                        BlockPos var53 = var50.add(var51);
                        ArrayList var52 = var72;
                        var52.add(var53);
                     }
                  } else {
                     BlockPos var55 = var8;
                     BlockPos var54 = var75;
                     if (var54.subtract((Vec3i)var55).equals(var7)) {
                        Vec3i var57 = var7;
                        BlockPos var56 = var75;
                        BlockPos var59 = var56.add(var57);
                        ArrayList var58 = var72;
                        var58.add(var59);
                        break;
                     }
                  }
               }

               BlockPos var60 = var75;
               double var76 = ((Vec3i)var60).getY();
               ClientPlayerEntity var61 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               double var77 = ((Entity)var61).getY();
               long var62 = 4613937818241073152L;
               if (var76 == var77 + 3.0) {
                  BlockPos var64 = var75;
                  BlockPos var66 = var64.down();
                  ArrayList var65 = var72;
                  var65.add(var66);
               } else {
                  MioType0042 var67 = this.m$$HiKPJYReFXDpAxOhvjwP7L8ribudYtawGxWw0XJzpN79n9VIKkrCQHZ7ArHxuhvIdRXSrYaJ6RrTsUNdPYdi8NgfEKPmvLF5M;
                  Boolean var68 = (Boolean)var67.getValue();
                  if (var68) {
                     BlockPos var69 = var75;
                     BlockPos var71 = var69.up();
                     ArrayList var70 = var72;
                     var70.add(var71);
                  }
               }
            }
         }

         Iterator var14 = var3;
         BlockPos var4 = (BlockPos)var14.next();
         int var17 = 545745069;
         BlockPos var16 = var4;
         BlockerModule var15 = this;
         if (var15.m$$bIh7Z2iw22RIXQNqmDPtFeV5v50AxFxGJ3Udqi7PwsfEQyuctyrHQMdJ5vMbSKYQLH16rJOT6SPQNGle7YjADjD4imCg3WXgq(var16, var17)) {
            BlockPos var19 = var4;
            ArrayList var18 = var2;
            var18.add(var19);
         }
      }
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1552.MioType1554 var1) {
      MioType1552.MioType1554 var7 = var1;
      Packet var10000 = var7.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD();
      int var9 = 249916628;
      Packet var8 = var10000;
      if (MioType1774.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var8, var9)) {
         MioType1552.MioType1554 var10 = var1;
         MioType1774 var11 = new MioType1774(var10.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD());
         Iterator var2 = var11.iterator();

         while (true) {
            Iterator var12 = var2;
            if (!var12.hasNext()) {
               break;
            }

            Iterator var13 = var2;
            MioType1774.MioType1775 var3 = (MioType1774.MioType1775)var13.next();
            SpeedMineModule var27 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
            int var15 = -755079400;
            SpeedMineModule var14 = var27;
            BlockPos var4 = var14.m$$1R9WejmiNHGK0HLtf02SlH4LO5B6waqy9FKT3XP6dzQ6RF2qZKNIFyBiC8vFtNhDOyrhRexP2Qi7lRGIgvzTxmM7qmBwQRfHJ(var15);
            MioType1774.MioType1775 var16 = var3;
            BlockState var28 = var16.b();
            TagKey var18 = BlockTags.AIR;
            BlockState var17 = var28;
            if (!((AbstractBlockState)var17).isIn(var18)) {
               return;
            }

            if (var4 != null) {
               MioType1774.MioType1775 var19 = var3;
               if (var4.equals(var19.a())) {
                  return;
               }
            }

            synchronized (this.m$$4nlxF0DfK1YcQqX9GcNPRGwTvE4bMJea4ee7op8pi7fnFzL0SMHJDTNEC8glfvOjVdtp7xtoNWadvieLW4ueo2OqvaOq9F7Wv) {
               Map var29 = this.m$$4nlxF0DfK1YcQqX9GcNPRGwTvE4bMJea4ee7op8pi7fnFzL0SMHJDTNEC8glfvOjVdtp7xtoNWadvieLW4ueo2OqvaOq9F7Wv;
               MioType1774.MioType1775 var20 = var3;
               BlockPos var10001 = var20.a();
               long var21 = System.currentTimeMillis() + 150L;
               Long var25 = var21;
               BlockPos var24 = var10001;
               Map var23 = var29;
               var23.put(var24, var25);
            }
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1257 var1) {
      synchronized (this.m$$4nlxF0DfK1YcQqX9GcNPRGwTvE4bMJea4ee7op8pi7fnFzL0SMHJDTNEC8glfvOjVdtp7xtoNWadvieLW4ueo2OqvaOq9F7Wv) {
         Map var4 = this.m$$4nlxF0DfK1YcQqX9GcNPRGwTvE4bMJea4ee7op8pi7fnFzL0SMHJDTNEC8glfvOjVdtp7xtoNWadvieLW4ueo2OqvaOq9F7Wv;
         Collection var10000 = var4.values();
         Predicate<Long> lambdaLocal6 = var0 -> {
            long var10000x = System.currentTimeMillis();
            Long var1x = var0;
            return var10000x > var1x;
         };
         Collection var5 = var10000;
         var5.removeIf(lambdaLocal6);
      }
   }

   // $VF: Could not properly define all variable types!
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private boolean m$$bIh7Z2iw22RIXQNqmDPtFeV5v50AxFxGJ3Udqi7PwsfEQyuctyrHQMdJ5vMbSKYQLH16rJOT6SPQNGle7YjADjD4imCg3WXgq(net.minecraft.util.math.BlockPos blockPos, int n) {
        boolean bl;
        me.mioclient.MioType0042 mioType0042 = this.m$$DMFeJaLg8UoKSItVJoW7HuYYa7i7sCHZMhsPU5HLy3q9XcSwbsH5uiKGwtBoae0A3kYfyD4j9rg93W4eeAjvuPR83kU06Wi0h;
        me.mioclient.MioEnum0136 mioEnum0136 = (me.mioclient.MioEnum0136)mioType0042.getValue();
        switch (me.mioclient.BlockerModuleEnumSwitches.m$$9IkHDHNNTouPzdbacrRHycrRDu46WM0zd5G4DLR9zNNqEeR38tnMHReA3Thq40RIgG45FuNhW8eSyPLfEELAWfVUQIH58OcoF[((Enum)mioEnum0136).ordinal()]) {
            default: {
                throw new MatchException(null, null);
            }
            case 1: {
                boolean bl2;
                int n2 = (int)(0xEADA4E5L ^ (long)(n >>> 8));
                net.minecraft.util.math.BlockPos blockPos2 = blockPos;
                me.mioclient.MioType1277 mioType1277 = me.mioclient.MioClient.m$$RnC9ZVOaz4XbgjLgTbfd4orKswfxFX4mRkAzI6XyvOz01x9lZgdTp3TCEkZBCcHk7PIy1vxmqwDqN1vR4Q9NFCi44VUdqw3hP;
                me.mioclient.MioType0042 mioType00422 = this.m$$aifpy9PILgkINVygtQeF2H0Ston4x2F0eE1MqnBIUsDEqE8mmKPnOZ3JYsjiRFdErcoj3h7FQHyYoEzLCNZxElJOyxOwisCxG;
                Float f = (Float)mioType00422.getValue();
                bl = bl2 = mioType1277.m$$lGuulQ6vEza3s83gVqtV7SGSP3ZUVakhu5bJzZV1MYjZUegL6HA8dsQ1X5IA6hLsYMF32lRku8AEHhwmDKzo15BLUdynLAONx(blockPos2, n2) >= f.floatValue();
                break;
            }
            case 2: {
                boolean bl3;
                net.minecraft.util.math.BlockPos blockPos3 = blockPos;
                net.minecraft.client.world.ClientWorld clientWorld = BlockerModule.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
                int n3 = ((1181418930 + n >>> 15 | 1181418930 + n << 17) ^ n >>> 4) - protectionSeed;
                net.minecraft.block.BlockState blockState = ((net.minecraft.world.World)clientWorld).getBlockState(blockPos3);
                bl = bl3 = !me.mioclient.MioType0298.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(blockState, n3);
                break;
            }
            case 3: {
                java.util.Map map = this.m$$4nlxF0DfK1YcQqX9GcNPRGwTvE4bMJea4ee7op8pi7fnFzL0SMHJDTNEC8glfvOjVdtp7xtoNWadvieLW4ueo2OqvaOq9F7Wv;
                synchronized (map) {
                    net.minecraft.util.math.BlockPos blockPos4 = blockPos;
                    java.util.Map map2 = this.m$$4nlxF0DfK1YcQqX9GcNPRGwTvE4bMJea4ee7op8pi7fnFzL0SMHJDTNEC8glfvOjVdtp7xtoNWadvieLW4ueo2OqvaOq9F7Wv;
                    boolean bl4 = map2.containsKey(blockPos4);
                    // MONITOREXIT @DISABLED, blocks:[0, 1, 2, 6] lbl28 : MonitorExitStatement: MONITOREXIT : var4_17
                    bl = bl4;
                    break;
                }
            }
        }
        return bl;
    }

   private List m$$PciGzJA9kPD0pvzAnBcNrK6yehb8DzSZgrd9kJkpscGEvJLRa1iS6F7HHPB7iOV7TsubGtMqie1ZpOGCNqcAubCATzM9KnVoh(int var1) {
      ArrayList var2 = new ArrayList();
      int var7 = (-1432481556 + (var1 & 3) ^ 0) - (var1 & 65536) ^ 0;
      ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Set var3 = MioType0342.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8((LivingEntity)var6, var7);
      MioType0042 var8 = this.m$$VaIu97qQiFfbRTm46JDheeRCsSeY9f7si1TSVEWd6sBfRqOR7ghWIvkbzGcKBqkJdkJFJFnilqJVr3Chq0Jfq9xcDJZAaHhQL;
      Boolean var9 = (Boolean)var8.getValue();
      if (var9) {
         Set var11 = var3;
         ArrayList var10 = var2;
         var10.addAll(var11);
      }

      MioType0042 var12 = this.m$$nne5ycjPU2qyFB3sxOcvdW4RNj0mk6EF8TwcRqHLkkUF59exrH4AA2PVtSVWXaNOiY1iX8a6O0BshQl77duVBY17v7I9OtFl9;
      Boolean var13 = (Boolean)var12.getValue();
      if (var13) {
         ClientPlayerEntity var14 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         Set var15 = MioType0342.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL((LivingEntity)var14);
         Iterator var4 = var15.iterator();

         while (true) {
            Iterator var16 = var4;
            if (!var16.hasNext()) {
               MioType0042 var29 = this.m$$X3vLo0VyDZJ8s3TbElNQSJSpe7WmOlwEa8BtFL248RCBGs2c7m7RzQq4YqWEt5Qqa8mcTstZeAJw1Ha8MidzoPzQ16mEyMQtM;
               Boolean var30 = (Boolean)var29.getValue();
               if (var30) {
                  Set var31 = var3;
                  var4 = var31.iterator();

                  while (true) {
                     Iterator var32 = var4;
                     if (!var32.hasNext()) {
                        return var2;
                     }

                     Iterator var33 = var4;
                     BlockPos var38 = (BlockPos)var33.next();
                     BlockPos var34 = var38;
                     BlockPos var36 = var34.up();
                     ArrayList var35 = var2;
                     var35.add(var36);
                  }
               }
               break;
            }

            Iterator var17 = var4;
            BlockPos var5 = (BlockPos)var17.next();
            int var19 = ((1770658438 + var1 >>> 5 | 1770658438 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
            BlockPos var18 = var5;
            BlockPos var21 = var18.up(var19);
            ArrayList var20 = var2;
            var20.add(var21);
            int var22 = 2012940618;
            int var10002 = (Integer.reverseBytes(var22) ^ var1 - 37) + 43 << 16;
            int var23 = 2012940618;
            int var24 = (var10002 | (Integer.reverseBytes(var23) ^ var1 - 37) + 43 >>> 16) ^ -1469520529;
            int var26 = Integer.reverse(var24) - 37;
            BlockPos var25 = var5;
            BlockPos var28 = var25.up(var26);
            ArrayList var27 = var2;
            var27.add(var28);
         }
      }

      return var2;
   }

   private boolean m$$dK8ofrlaBQKUvkIzAWIoHn17hUg1G06fcE2Xh1iXrOrwUUc0oQ96a1vz0NBBjppD6ymMRFlk5lc3GElC9GOBGHzzwV9G1o2rr(int var1) {
      MioType0042 var8 = this.m$$6AyvW5wxON34rp1mVcQhj4e3ZOLv7khEvCdKrZ3nIuy14y4i5yfUCuqq8U4u9iJAS6BY7gu9KOXywSpLNI768RN0FreOp9mzd;
      Boolean var9 = (Boolean)var8.getValue();
      if (!var9) {
         return false;
      }

      ClientPlayerEntity var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Box var10000 = ((Entity)var10).getBoundingBox();
      ClientPlayerEntity var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      double var13 = ((Entity)var11).getY();
      Box var12 = var10000;
      Box var2 = var12.withMaxY(var13);
      double var15 = var2.minX;
      int var3 = MathHelper.floor(var15);
      double var17 = var2.maxX;
      int var4 = MathHelper.floor(var17);
      double var19 = var2.minZ;
      int var5 = MathHelper.floor(var19);
      double var21 = var2.maxZ;
      int var6 = MathHelper.floor(var21);
      int var7 = (var4 - var3 + 1) * (var6 - var5 + 1);
      return var7 == 1;
   }

   private static MatchException a(MatchException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u00a6\u0001\u00b1\u00a2\u00df(\u00dd{\u00fa\u0012\u00e2\u001f\u00cf\u00c0\u009d\u00d4\u00f1~\u00e7\u0000\u0095\u00bah>F\u001d:\u00f5\\\u00f4'HY\u008a\u00b2\u0007 \u00af&\u0089R\\\u00cf\u00ce|\u00f5(\u0096\u00a0",
         "sQ\u00de\u00a7",
         "\u00e2\u00029\u00c2\u00ce2\u00ad"
      };
      g = var0;
      String[] var1 = new String[3];
      h = var1;
      long[] var2 = new long[]{
         5059840007633855069L,
         -931497004431337896L,
         23677318632083904L,
         -4004633219261289391L,
         6467930574677035346L,
         3271428542790329602L,
         5241247174510451741L,
         5239672175669001732L,
         -1271604777378830527L,
         4449829048301076722L,
         2224197607445017629L,
         -8799868783212823322L,
         915711506673512654L,
         -3166506554060932485L,
         -6960146117717516924L,
         7158526170891883782L,
         -6737002633912057226L,
         1567699699686611246L,
         4864975105453733339L,
         7011248877087378271L,
         3470238822708248446L,
         2511596043033773726L,
         1307292005775085744L,
         2933424942194458707L,
         -5831386198718311852L,
         -6626271099082283511L,
         8814646862357992452L,
         3576814703213224747L,
         5199823143301015484L,
         4198317961190431224L,
         -7372757091614197892L,
         5617900121475959963L,
         -5514215168567844464L,
         -5408218533588195421L,
         5452866637000714609L,
         -3727219900286191513L,
         -5874638914244145369L,
         -8938983876443052136L,
         -1243953503725376112L,
         5993333734273986461L,
         -893074761472017629L,
         -3558742375345276330L,
         8018172494548699832L,
         8586083272819384082L,
         8135756891125909345L,
         1420163736352290450L,
         4051172501727960660L,
         8839152715825641474L,
         -2121264231867533564L,
         9206781942356077787L,
         8694137365083342815L,
         2570511251718912782L,
         -716990590730480192L,
         -4762044902136476982L,
         -3019257630851213176L,
         -4336791966560585675L,
         5301258203052413117L,
         6377142534657089724L
      };
      i = var2;
      Integer[] var3 = new Integer[58];
      j = var3;
      long[] var4 = new long[]{
         3036587005094370548L,
         848273481804561047L,
         3751111476368456550L,
         3049614124584291486L,
         3158293895423029364L,
         5635049518313440628L,
         2265362988526757940L,
         5376031811473293563L
      };
      o = var4;
      Long[] var5 = new Long[8];
      p = var5;
      Object[] var6 = new Object[]{
         "g\u0006\"\u001e\u001e>l\t3Qc&\u007f\u000e:\u0018",
         ",pw)CkYP|&R$8^w-V~L",
         "A\u001c2OF4O\u0015uGA/\u0002\u00148\u0006\u001f\fb#hx\u001c:i\u0013%U\u001cb\u001eKtIc!F\tHly4\u001f<Teg+^\u001eol\\2U4PAF\u0016v\twWu5\u0014\u0011,Q\u001b3h\u0015.sN\u000eX-Z\u0016n0c\u001axRiiv*Dgw\u000be!%df\u0010cA*E^#A\u0016{kK",
         "u_o\u0017?0~P~X^>u[z\u0002",
         "\f0a\u0001\u001eD\u00029&\t\u0019_O8kHCo\u0017\u00118\u001e4s3!\u001b\u001e<F\r-!U4\u0013\u0013`\u001c\u001b\u0013]\u0016$&U\u0019E)1\u0000\u001a\"h c?\t$\\W<}T=z'\u00005=&i\u0015\u0004\b\u00151Z &~\u0016\u0011]\u0011c7*\u0015o\u00158\u00034DS1\u0011\u000b9 L\u0014'\u000b\u00049qS08\u0016N",
         "WO\u0012H\u0007%WO\u0005\u0014\u000b*M\u0004\u0005\n\u000b?JuTUYt",
         int.class,
         "\u0001_X0`\u0010\u000fV\u001f8g\u000bBWRyJ38|\u0007i1(\u000ep\u001e(:\u001c$j4\rQ9\u001d|\u000fo{)[J\u0011\u0016CN\no\u000e\nG\u0013\u0015\u000b\u001b1]*=y1\u0011e&6BB>zO\nC\u000f\u000bm4:l\u0002.:8\u0015O0\u0017@\b\u001a^\u001d\r^\f\"p\u00129z6 [\u0002nQ\u0013\to\u000em8",
         "\u0000\u0011zSk?\u0000\u0011m\u000fg0\u001aZm\u0011g%\u001d+?N6o",
         "\u000eq/\fP\u0016\u0010y5C-\u0006\u0010",
         "&\u0019%\u001e\u001f\u00188\u0011?Qx\u0019)\n2\u000b^\u001f",
         "`#\u0005\u0000y|k,\u0014O\u0015\u007fe.\u0016\u00009",
         boolean.class,
         "Yf\fLr9Gn\u0016\u0003\u0010%@s",
         "\u0010\u0018y\u000b5;\u000e\u0010cDX!\u0016\u0015j\to'\u0015\u0017",
         "8`<'@\u00053o-h'\u0007&d-#\u001c",
         "43\r\u001aMD43\u001aFAK.x\u001aXA^)\tN\u0000\u0016",
         "ccmb!:ccz>-5y(z - ~Y+x\u007f",
         "!]\u0015\u0010\u001c$!]\u0002L\u0010+;\u0016\u0002R\u0010><gS\rI\u007f",
         "\u0017\u0016&CY\u0010\u0019\u001faK^\u000bT\u001e,\n@-\u0015\u0016I\u0019\\% \tOc\b)8Dz\u0018^\b)\u0015OJa:\u001e!<t\u0004G51nmX\f\u0011\u0007>\u0019\u0007K\t\u00039xq\u0016\u0014&ZA_\u00192$dXx\u001a\u0014\u001dO\u001a\u0002\u001a<JK\u001bs\t\"A;B\u0007HOBn`c>\u001fJYe\u0004K;\u0016Yti",
         double.class,
         "v\u000fclTWv\u000ft0XXlDt.XMk5%q\u000e\n",
         "dm`6o\u0000obqy\u0005\u0003{nz2",
         long.class,
         "FC\u001a\u0007\tpHJ]\u000f\u000ek\u0005K\u0010N\r^LOA]4n|EA\\\tz_gXST)JM\u0000\u001d\bzQSp&:j\u0018\u0011a?\u0014h\u001bk\u0000;1UXSM\"YnrK|\u001e\rL`aX8\u0014lg\u0012a\u0007\u0001vS\u001eC\u0004\u0003U\\au\u0003P)BG~Y:)AkB^RN`vM$\u000f",
         "sX#IyjxW2\u0006\u0004\u007fjM0E",
         ";~?\u000e\u0007?0q.Ae<?x",
         "VSBvd~XZ\u0005~ce\u0015[H?wUC{+u;wN\u0006\u000f)Fxx\u007f<v\u007f}u^\"-;vkY5bJXq\u0005\u0003T5YqO\u0007r[WYl5V_(o|&v8HL~U#~rbB\u0018U4@OaYZ_KPe\r-`CPFX\\^s\rN-IXgB^!kd5V\u0012HOEHXlYuY\u007fR^\u0007zexNp5J`UIb\n/hd\tr/JyUUF\rkzPxQ!j>xOC6+x LU6\"Z|vu5Q=BO\u0001\u0019rZs^y?b\\Ijd\u0001UnzaE!t\\ehP\u001ah:&ut\u0005V",
         "^\u000eX\r]e^\u000eOQQjDEOOQ\u007fC4\u001e\u0015\b<",
         "\u0011XBDF\u0019\u001fQ\u0005LA\u0002RPH\r\\\u0019+\\\u001bLLNMU\u001a~yA\u0012m8]Z7>\r\bPX:DO\u001f_C\u0013\u0015u]YFE0\u007f;Kf\u0018M\u0004\n\u001a\u001e<\u0015N<hx\u001a/D6Z_$\u0012_!NB\u0017%\f_\u0011wAJs*\u0018wG%L9eU\u0004\u0014p\u0019]Z\"H_^O\u0017",
         "Zk\\\u0003\u0000\u001fZkK_\f\u0010@ KA\f\u0005GQ\u001a\u0018T@",
         "\u001d\u000b\u0013~Hj\u0003\u0003\t1+~\u0007",
         "Z\u0015D?)\u0002T\u001c\u00037.\u0019\u0019\u001dNv\u0015Y\u0002?\u001c\u0000\u0001?q\u0006.0:[U*#\u001574C4:3+)\u0004\u0011\u0007(\u0012\u0003\u0000\u0018^\u0013!XT\u0002\u000e\u0010*9` \\90\u000bZF\u00061\"\u0001\u0003B\u0012c\u00184{A\u001e\u001b\u0004\u0000\u00057!\u0007w5e6[68\u0005N:-\u001fu\u0019X\u0011.c\u000f4B<\u0004\u0015\u0010",
         "Gt\f\u001c\u0010\nI}K\u0014\u0017\u0011\u0004|\u0006U\u0003!R\\e\u001fO\u0003_!AC2\fiXr\u001c\u000b\tdylGO\u0002z~{\b>,`\"M>A-`hI\u0018/#HK{<+\\~[h\u001cL<]Y\u001bI\n\u0006seV?@4^F\u00170+?ABCG\u00147Aa\u00166*\u0007\u001cic#,\u0013Syo\u0001\u0010",
         "\r{\u000e]\u0018w\r{\u0019\u0001\u0014x\u00170\u0019\u001f\u0014m\u0010ALKC,",
         ",\u0019]v4W2\u0011G9|W(\u001b_~uLh(Yr~K%\u0019_r",
         "\u0004y\u001b\u001dfS\np\\\u0015aHGq\u0011TJ\u007f\u001eYP\u001cD\n&qpCc{\u0006xd\u0016A\u0004_[Q\u001bvm\u001b+B\u0004:R\u000bo]&Fy'zS7Ms++@\u001aMs1XR\u001ano\u001a}a7Nk,k\\HBu8~^1E\u000b[{]&9e\u001dL\u007f\u001chZ]I\u0002=CY=%p=N",
         "\t2C|;\u0013\u0007;\u0004t<\bJ:I5j\u00117 (r\b8\u0016:U\"6\u001f\u0002'\u001aX\u0019)#\u0011\u001br\u0001+\u001e\u0000?b7/\b/\b|&7\\0\u001b\\\n\u001a\u00160Tf\u0018\u0013\u0014-]!g.Wn\bw\u0018\u001e\u00151\u0017[\u0001%\tf\u0003I\u0005\u0016-0#X\u0007\u0012.\u0006!E\u0019\f)$]@\u0016&\u0017/( f",
         void.class,
         "7\u00192%O\\7\u0019%yCS-R%gCF*#t8\u001a",
         "+8 B\u0019;+87\u001e\u001541s7\u0000\u0015!6\u0002gYG`",
         "E>?;ShK7x3Ts\u000665rP0p\t(\u0017xui:e\u0015\fR\u001fo#\u0018]7b\u0014i,JVn!bn\\5\u001a\f \u0010~IN\u001cK\u001e^ub\u001ev\u0002\rM\u001f3Z\u0002~}d\u001dk>]o\u0018\u0012g9SMzl!'Xb\u0018\r)\u0019[kM!Cf\u000bm\u007fi]\u001bRr\u001dhb/k",
         float.class,
         "v$B\u0002Ne}+SM&es$@",
         "\u0004Q}&\u0001\u0015\u0004Qjz\r\u001a\u001e\u001ajd\r\u000f\u0019k?;T",
         "T5\u0018o.\u0002Z<_g)\u0019\u0017=\u0012&\u0006\u000fLi\u007fT\u00175\u0000\u0007W;&\"[\u0011\u000fE\u0000;k\u0003As\u0016\u0003V)fx\"8r2u@-\\]8Qm4Xm\"\u0000U\u0012$Q'c3\u0014<n2Ek\".Ciro\r#a\u0017R[\t\u0003|;\u00012\u00067JbuOu'\u000b\"N@\r'j<\u0006Rp",
         "_\u0006{K\" ZA2\u0013By\n\u0015>\u0013\u007f'cg&O\u0006G\u0018p\u000f\u0017~NVd.\u000e}zoI\u0006\u0018\t'fR0\u0014:%\u007fhy6\u001d{vT\u0000/r^\u001fi\u00076\u0002WC\u007f\"\u0018\u007f`FW\u007f\u001e#N^\u007f|O\u0012Xhz\u001eD2L_d\u000e0&`Xx&\u000b!Ehw\u0005\u0005\u0002Max;u~`@X|\u0011:yI\u0004B\f3eO\\(\u0007>-\u00189",
         "a(t\tB\u0002lwv\u000f;\u00160nz\fW$d*\"[\u0005san|\n\u0005\u0017%wuV;Og|x\u0012JB8~~k",
         "W\t\u0004%C-O\u0011Zix9P\u0016\\2\u0014\u000b\u0002Q\u0005eI\\V\u0000\u0007>A;SR@8x",
         "]~\"#\u000bP\rui\u007f:\u0001@c\"r\\\u0016ax=r\u007f\u000bY}9d:\u0005Rv3b\n\u0010\\ ?\u001f",
         "pfV\u000f\u0004\u00013:ACt\u0004\"&F2N_.=FOJ\u0013+j:",
         "\u007f\u0012/\u0014wL\u007fTdBLZ\"ATBqR%Q)F=Wr-d\u0013(\u0003tT6\u001d!ZN",
         "bL\u0012i\u0013X*TEvss^T{Z\u0012JuO\u0017QN\u0018dluOLxCKNp\u0016\u0019'lMy\u0002\u0019Cl\u0010k:zkrz6\fxSaC`\u000eEX\u0012@7=LTKeq?[CCwW+ZE|\u001bA7DZ\u0013Hq\u0001O&oMV#gt\u0015{P3JPkZ23Qz`j\u000b\u001cNuGW;\t@#K*7\u000fG{\u0012Ns\u0016N',",
         "(Zt\u0014(\u001d%\u0005v\u0012Q\ty\u001cz\u0011=;-X\"Iml(Zt\u0014(\u001d%\u0005v\u0012Q",
         "s\u0003`\u0015\u000eNsE+C5X.PR\u001dQ1+\ri\u0013\u000bP'\u0002c\u00015\u0001)X+CLS'Qry",
         "d\u0012\u0015\"N{f\u000e\u001361g+S>*o9n\u001f\u001fo\b?h\u0018\u00170~C}\u001c2\"cf[=\u0011\u001eoa_\u0015\u0011\f\u0000zu\u000e\u0012\u0002k;?\u00011-\u00018n;\u0019\u0010hi?BI=vF^<\u001a\u0016M[n%9,\u0000ZLG\u0012\u0015KEd\u001c\u000f8WO_\u00158hILu\u001a)6P;u.?RUl;\u000e\u00108[>mOs",
         "\\$,PyK^hz\u0015\u0017JLz,6YS8m|\rzS2\u0010/\nOP\u001d\u001b\b-\\I$f{\u0005UB-\u000e\u001e\u001eGF\u001a5\"?&BZ8?\nl\u0015=\u0016\u001b3en_:\u0007\u000e(b'fr!r~?)?,Wb\u001f1{\u0012FD^\u0015%5Ea\t\u001b\u0006\fGi\u000b\b{\u001cM@Z\f\u0004n+S\u00067}\noJ\u000fkCR-A\u0002/2_rC\u0004V",
         "\u0003\u0006@+2o\u000eYB-K{R@N.'I\u0006\u0004\u0014ww\u001e\u0003@H(uzGYAtK",
         "^(q|\u0000\u0010U(js9@]?mdXMA\u001a||9\u0011\u00078zqD\u0015K=-\r\t@^i+t[NW0\u0011",
         "(KS`\u0014\u001c(\r\u00186/\u0002e\u0019ReS\u0004ct\u0017<C^i\u0017T`T\u0012\u0019",
         "0+\u0019\n]aaxG\u0018$\u007fgmv\u000e@mg\u0011\u0012ZE{vl\u0016\u0016@,\n",
         "'c\u0014\u0010\fjq*\u0001A7~q/)\u0012R|\u001c5\u001f\u001fL`}:\t\u001e7",
         "| I#\"vyr\u000e%\u001btz6\u0012/wF.rHq'\u0011{8\u00171e|wv\u0014:\u001b",
         "Jx\u001e7bJG'\u001c1\u001b^\u001b>\u00102wlOzHe\";\u001d8\u0014j|C\u000b|\u0019.\u001b\u0007L,\u0012,j\n\u0013.\u0014U",
         "gl\u001c\"&m=(Z;@q>1X.\u0007aWeN'p5.7@.)\u000fgl\u001c\"&m=(Z;@",
         "S~D3]z\r3P\"\"#\u001dnb/M-]r`\u0016a\u001eL>\u0003>e\r\b\u0006\r\u0003\u001a(\u000bzG\fN\u0017[\u001c\u00043DvP\u001famy9^%_\te-x<F6m\u001cU{r4X\u0002\u000e\u0000\\0Cw\r\t\u0005*LyO!Ebf\bH\u0013\u0002\u000fpy\r\u000by\u0002A*|\u0012\u0006>e\u007fm\u0006zS\u001e|_ D\"\u0013#]&=",
         "/)_\u001aX\u00126*\\\u0005a\u00077<\\\u0017?\u00007&Xk\u001d\u0011n\"\u000f\u0010\n\rb%5",
         "2\u0004ikp\u001bqX~'\u0000\u0018dOC;p\u0004\r\u0004n20BtV`;ix",
         "Q >G\u0006A\u00198iXf^R%[X9~T|^o:aj)ah\bdx=h\\:tu\u001cgy\u0014a@\u0007\\}%`\u0010\u000fc\u0014\n[d*\u007f{\u0004X\u0016'=d9g\u0011\u00079o;[Mxmc\bhr,:}[Cc>xW_\u0004g+Bh\u0002wS=YW\nRh\u001bHh\u001cBR$t%\\\u0005H+zXXIM|\u0006\\\u0017A@%lW\u001a\t\u0017@",
         "~z\u0007!l\\df^k\u0003U73Y\u00012ov}\u0005:EpT\\X\u001bGLu'Z\u0000gp'['fI\u000edv\u0019*2~XC[\u000b[\u000ewm9eY~!f2\u0018EqUn*:H\u0000eQ\u001c\u001dc|\\n\u001a;Y]kGZ\u0002b\u000f\u007fE/\u001alNiC\u0010>F\u000fbz*$Zju_\"[?L}~^?{Ut\"`g9^yf\u0011jf\\\u007f\u001f",
         "\"2\n\bTB-$\u000bsKD>'\u0007\u000fYN(BWK\u001b@z)WHGCD$\u001e\u0017^R%+\b\u0016%",
         "a\u001f[d!k6\u000e]?\\`h\u0007\bO=xt=\u0000I;ye\u0005\n\u00053k`\n\u001a5&e6\u0006gi.av\u001f\ne`b}a",
         "VP!qW!RV)&o{LQ6#\u0013}J<sz\u0003'@_0&\u0014k0",
         "2qoO\u0000\u0017}b2KaL`3<WYl\u0006V:r\u0018y\u0001[\u0001E&\u0016\be!TYv\u0016`oE\u0002\u0011uQ\u0005\u0013/S%m\u0003\u0015:Y\u0007A\u0015`?uwf1CXs\u0007@,W\u0001H3@fs\u000e\u0010\u0012[8E'\u0017%`\"GPv\u0015c/H\u0006x\"d c1\u0015\u001cd0f\u0006\u0017\u0010f8*\u0002\u0010#q7J\u0007D\"$^\u0016\u001dO-!:R\u0004Fq\u001fnA\u0005\u0019vf<O\f@L",
         "\u00024JSX\u0002\u000e;@Af\u0019\u0006`_G\u000b\"\u0005\u0005_Z\u0019\u0013\t>\u0005F\n\u0004k5S]VY\u0012g]T\u000fc",
         "7\u0007|\u0005BB2S}P+G9Bs\fGun\u0000*U\u0017\"2YiV\u0016G:\u0006-\u001a+\u0012?Z#QR@1Szk",
         "_3\u0005tLl\u0004n\u0018n<n\u0013&\\IFKaeZ4QY{{87X6TJ.kSARR\bc{D~0\u001cT_3Qe6@~NDn:kZFQn\u0000iZHMq\u001cU\u0001I{eU7\rm\u0005P\u00027\u007fv}G-5bIBz9oMH\u0007t<IC;\u0003t\u001c`vHZH\u000e\n\r4Df_u\rr\u000f0d",
         "`\u001d\u0013\u000bD\u0003g\rR\u0011*\f7JN/W\u0014\u007f?\u0014\u001eg\u001br]QP\u0011\u0006E\u001fV>\u00152T=r[x4E\u000fI\u0000WTq$X2tP^7H2w\u0004t\"\u0014 cYw\u001dsYzTZ/\u0014\u0000n\u0012J#d[\u0010\rA\u0005WPc$[\u0006U\u0005f*i\u0001\u0013]`-F\n[\u0006n \\ Z`\u0016Su\u0004S\u0011\u001b\fw\u0002*\\V\u000fzXN\u0018O\u0006&fV\u0018\u0017\u0010!\u001dA\u0004\u001b\u0017\u001b",
         "=oi85l00k>Lxl)g= J8m?g}\u001dj/ce+e|kn!L!;;e#=,d9cZ",
         "\u0017\u0014u}\u000f%\u001c\u0014nr6`\u001a\u0001haM\u001e\u001aTgf\b\u007f\u0016[mt6",
         "x7m\u0010J)`/3\\q=\u007f(5\u0007\u001d\u000f/doQq\",%)\u0010\u0000*pj8`",
         "jxK/!\u0005|+V(S\u0002*:q*2(tT`p0?J.Q?!.`\\B\u0007)$8gD!9WJdr\u0013<\u001dj'J\u00030\u001f}}f\f-%BL@x2<8X\u0016\u0001\u0013?L)H\u0006\rXZmT+\u001c\u001bCoH,j5~Qf\n\u0015\u001em_T+\u0018.Zdlp\u0010\u0001XqIAo\u001b`w\u0017%+\u0002i+)pl\u001cj-Vp*W<\u0016",
         "H/\"\u0019ufEn8\r\r{X-&\u0003aI\u0005j|\\\r\"\u000f?$\u001d|/P=\"dn'Z?/\u0004ks[jF",
         "#\u0005A$)urV\u001f6Pa5\u0013 9\bmTq0\bo`w[*2\u0012iuFA7\u0015B_c\u0000/\u0012j\\\\\u0013\b59||\u0016po;]y<v\n5V\u000e5\u0010\nBD\u0002\u0000$\t=Zb\u000f&\u001c8CC2\u0016\u001cuyg\u000e\tinC`I\u0002\u0013\u007fRYN69ty\\\u001b;7M_]\nIj9xT\f4nu}\u0003pu,bx\u0001\u001415k$?\t8)m|U\u00025a:\u0019",
         "\rF\u0018N-(\u0006F\u0003A\u0014k\u0014Kx\u0005)r\u0002K\u0005\u0001ewU7B\u0002ux\u0015JFNp/i\rE^\u007fo\u0014\t\t[(\u0013",
         ")~g\u0005SRzmi]5N-}{NNY@?jRT\n${s[\b4|\u007fpU\u000bP8fy\t5",
         "q!\u0016OJ,gr\u000bH8+1c\u0018b\b)s5\u0010Hr\u0017^\u0012\nBy<T\u00105Fx($p\u0014|WwRwJOS\u0003'\u001f\u0014\u0018Y\u001eg\b\u000e^e\u0013vw\u0013x\tptv\nS\u0000\bW\u0005\u0016Y@\u0002#>\u0011db\u0000y,IESuR\u0002\u0010j\t\u0001Z\u0005;aJ<b\u0011En\u0001)'5\u000e!\u00042{.JE@+rrt\u0011S*-u\rC]#tO",
         "i%\u0014BpYm#\u001c\u0015H\u0007#e\u001093YR\u0014\u00187\u0001\u0010D6\u0004\u001bx'n6%)2)p\u0017\u0005\u001d,\u0005>\u0004; 2'hwHF\t\u0007R.\u001b>s9W\u0014\u0004\u001dw3k4\u0019\u000b\u0007\u001a2y=C7+s2\u00039\u0003-3\u0012\u0001\u0006\u0006\u001aa#\u001c\u001b\u0006 K\n5%*,>5!I+\u0010^\u0013Iy,\f38\u001a\u0013\"^eyyE4\u0004nw\u001d\u0001-\r2II\u0012,R50\u001b\u001c%\u000b\u000f",
         "=(M%a56pOe\u0004/5*H5C?\\!Z7o,l4TacQ=(M%a56pOe\u0004",
         "'1M4\u001c\u0017/m\u0002%l\u00030s\\/\u00001f2\u0001w\\f1}Y1\u0012\u000b=3Z:l\u001cc~@8\u001d\u0014?1QH",
         ")g\u0016;\u0015\u007fzt\u0018csc-d\np\bt\nk\u001bg\b\u0019|f\u0001kM}8\u007f\b7s%<|\u00064\u0017a%uZ\n",
         ">~\u00184}\u000e(-\u00053\u000f\t~<\u0010\u001boS\u0000*\u001b%5V\bQ*\u0003I\u00157\\\"&A\u0001\f-\u0004g7%\"^\n\u0015MW\u000f|\u0003;04-k\u0014\u0017V\u001d/{\u0006+u,\u000bU\u0016\u00182\u0012\u0017z!\u0019^5\u0016PCdu.\u0015LD\u0001W5\u0014_\u001e70=0Y68CP3u1543\u0002\u007f\u0003Z3V<r\u0003+>\t>tzfs\n3.\u001e\"j\u0003o\u0010J1k\\hi\u0018?b\u0005R",
         "~\u0007!\u000eVd|KwK8enY\u0017Psb\u0007(\u0004oX]!('NCG|)~t[e#/>S\u007fr{+\u0017|\bN\u0002\u000b\u0013T[j\u0003%\u0015R\u0007i\u000f1\"{w=\u000fOu\\^I&\u0004(K]N\r2v\u0000S^&\u0012?\t\u0004P+\u000e\n\biA\u000e*\u001cwgp\u001dH\u0017t\u0002G\u001f\u0014~0\u0005{3\u001c(QQx$\nN\fDf#K*H]o\u007fupMX{>\u0015*MBpB",
         "Zx\u001c@_\u0014\u0000<ZY9\u001c\r&ALP\u00104(A\\TvZ*A\u0011\u0003\u000f\b$HH9",
         "\u0002x6?\u001a\u0006Xx,4f\u0007@h,-\u001a\u0001F\u0005it\n[Lf*(\u001d\u0017<",
         "\r\u0001\u0016L%L\\RH^\\X\u001b\u0017W\u001c\u0005}\u000b\u007f\u001cA:PF\n^L\u0005RkAE~\u001bL[yab#~|ce`3`F\u000b\u007f`\u001a}{CE\u0018\ry\u000fa\u0018x-gVGjs5\u0007fBbzm\u007fk\u0000\u0017Ed\\RG\u001b_&X\r\u0001kE\u001bWkJ\u0016G\u0015aj\u0002EZ1\u0001{t\\!;^HKE\u001aaB[\\'\u001d [V\u0005CY9R\n;^P%TRQU]m\u00037",
         "(\u00150\u0007Q\u001d#M2G4\u001d.\u0015'$]\u001d4\u001eH\u0015[\u0016\"\u000ex\u0000U@.s",
         "9\u0012,0@\u0005g_8!?\\w\u0002d?N{eH'\u001dma P4/\u0003hkwd4\u000ek\u001cQ*\u000e\u0003\u0006gT\u0016\u000fuf\u0016Cm\u000fnk8R/?_\u0005\u001fV\u0012\u001f\u0006P\u0005\u0012\u001b9nR\u001dw\u00193R\u0001\u0007bo)t^1g)\u000bXC\u0003c0,dz$i\u001e6~\u007f\u0004\u007f7nR\b\u001d\u0014\u001eP\\\u00004@<0YT5\u0015U",
         "zy(\u001cUcbavPnw}fp\u000b\u0002E*!+U^\u0012|hu\u0015\u0010\u007fp&v\u001en",
         "\u0003\u0005628\u001b@\u001a=;JB\u0014\t2<&p@Hifu'\u0015\u00077\"4J\u0019I4)J\u001b\u0005\u00133e._\u001c\u001ao[",
         "7\u00024!\u0015\u0002:]6'l\u0016fD:$\u0000$2\u0000bsPs7\u00024!\u0015\u0002:]6'l",
         "}GiC\u007fRp\u0018kE\u0006F,\u0001gFjt}L9\u001a6#/BaOkA/\u001d|H\u0006\u001f{\u0013eXw\u0012$\u0011c!",
         "m\u0007\u0016jhq;N\u0003;Sm,[\fg:nV\u000b\u0011g242O\bnn\n",
         "vn2Mc$t\"d\b\r%f0\u00188m\u0002%~\u0017\u001c7 \u001b,\u0004In\u0012.[?\b1&p 64A\u0007\u0010C\u0011.q\fzQaOnyz{\u00123j\u00036$\u0000\u0018r/5$\u0007\u0017J:\u000eW`\tG!ty1Os\u0004\u0012b;\u0011w\u001b\u0006!0*a\u0005{x\u000f*M\u001c\u0010G\u0019(J\u0004\fw\u0019s0;;u;\u0012d8,c]Mp 1`=\u0017p::\u001c"
      };
      q = var6;
      String[] var7 = new String[104];
      var7[6] = "java/lang/Integer";
      var7[12] = "java/lang/Boolean";
      var7[20] = "java/lang/Double";
      var7[23] = "java/lang/Long";
      var7[38] = "java/lang/Void";
      var7[42] = "java/lang/Float";
      r = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Blocker";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Blocks certain offsets to prevent crystal damage.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "%.1f";
   }
}

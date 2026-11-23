package me.mioclient;

import java.util.Iterator;
import net.minecraft.block.AirBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.World;

public final class MioType0234 implements MioContract1416 {
   private boolean m$$EpuJxGE3ZUyOpm6kktMcGhj2xBOSe4H0snsLOv8LGKKkEfj9LO7qkLFqzUfuBhCwUHnex5XPmj1vcYvqxcRAsHwDhJuA48478;
   private boolean m$$YV4alGrsORDOU8Sm3lLUidMgW5LjoapApY7HctnmyFovTrRjyFDsl2dbVzJ503fdfFFyTToSJ2QfuWnnJwHrf7Xb89pWKvs6M = true;
   private boolean m$$KlIX0WaQKSVYGr3Z5kncbxXkKRO4bLhTw3yPOoQdbB3eT82I5BAivcOOqxhBDMwTML3H9XL7fqLzCKuoULTeWzSidlMR6wzEd;
   private boolean m$$l9YSBhIMj5ax5cF5E2IhyvTeUdE4DOEkE9dQwrLIMUA2GHUv4ZlVIJZaUYYSrOiP4KwP8vL8FTmwz6PLa8EmMh8jHua4LPDBS = true;
   private boolean m$$qguGdD2uEUIc1qz8HigbCtekKqzSSWZPYajHFggJxYWeE7AqwaeqvF0OFJsBxNPYNeO1tCsMz2QUS5OAljgOiuUT3hcXtLTw7;
   private boolean m$$iiRS6KLdTXCmmgsWqrJ1J2JBT3nzdTgSaIDafqxjritkkINAi3BivBQlz9HZz5a4GZ6QxGgxgQDH9UDdYrZb0BfrmBSzvlOpx;
   private boolean m$$PCrvJTeCH5cnm3NSk1ARWsCsIauvFjvYKPkIiozsjjITREnppshP0PlSzPXIvJdHYYOtyH7CGMvleCVY33iKOiGV77PsWNOk6;
   private boolean m$$oGmhke5VlGWfq6UObtOPYQJXITLc2SXD2BSYe79CzT4lbbQvlb1QyG4345wT2eGAqZ1ShTG2dMI7H3xVxDYBM0KNaJDJ7gnvD;
   private int m$$Rl9piG3PeDU7owcuDCOlwuDJGpYYpyVjQWLf1MwnvmeFZBJB1R4LRaN77v4LhWdkrwTFg2GAFcoAKiYdNO7DIK5LtYerCGYuY;
   private float m$$lDYuWZ26VhageHgZ0WUaOkNS9q0Nwht3A7fU583UdI351hXPEoFO4d2LRMhbC8VweHy7ZMRYVG4khM2dJdwfeQ6ACpE5QzGk3;
   private static int protectionSeed = -593988770;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   public MioType0234() {
      int var1 = 1098907648;
      this.m$$lDYuWZ26VhageHgZ0WUaOkNS9q0Nwht3A7fU583UdI351hXPEoFO4d2LRMhbC8VweHy7ZMRYVG4khM2dJdwfeQ6ACpE5QzGk3 = 16.0F;
   }

   public boolean m$$ySbvHlzVaVZZ0xM1FStoyjiNNERd0sw40ruo6NI23oZNb5KzzKrjySOx35bPaeLQwlplwJUvyIKvCtPpa5hbGWTyODvS20VtR(BlockPos var1, int var2) {
      if (!this.m$$PCrvJTeCH5cnm3NSk1ARWsCsIauvFjvYKPkIiozsjjITREnppshP0PlSzPXIvJdHYYOtyH7CGMvleCVY33iKOiGV77PsWNOk6) {
         int var15 = (489471118 ^ var2 >>> 4) - -1919012220 ^ protectionSeed & var2;
         BlockPos var14 = var1;
         if (!MioType1312.m$$tcry4FhbV8h8zdFUnfUB8pHVfK3rbo7DD7ZCGLysUSvquukE8ijXwsLwN8qay15ocSjJ5I8ciu86QfZ9fjjQjd2BXuQ4zBby5(var14, var15)) {
            return false;
         }
      }

      BlockPos var3;
      BlockState var4;
      Block var5;
      boolean var10000;
      label127: {
         byte var19 = 0;
         byte var18 = 1;
         byte var17 = 0;
         BlockPos var16 = var1;
         var3 = var16.add(var17, var18, var19);
         BlockPos var21 = var3;
         ClientWorld var20 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         var4 = ((World)var20).getBlockState(var21);
         BlockState var22 = var4;
         var5 = ((AbstractBlockState)var22).getBlock();
         if (!(var5 instanceof AirBlock)) {
            int var24 = (-2112888945 + (var2 & 3) ^ 512) - (var2 & 65536) ^ 0;
            MioType0406 var23 = MioClient.m$$FJxmcmkBHpodLdRLCa4VqVbos8mkceZMCATI7nANyaBhe0eiwx8qWP69CybjbkUqevo1gzz1x5Ex01RQ4npWc4ONc1iRWER7b;
            if (!var3.equals(var23.m$$u06LaKGuaAeS5jlgmdt0j3EJio5T7pakcGe3t0Uc7ELDsowxbiHsgZx3MTld58BCNMX5LSTrycDizJ51Eg301pXtWNQwi4MT7(var24))) {
               var10000 = false;
               break label127;
            }
         }

         var10000 = true;
      }

      boolean var6 = var10000;
      BlockState var25 = var4;
      FluidState var26 = ((AbstractBlockState)var25).getFluidState();
      if (!var26.isEmpty()) {
         var6 = false;
      }

      if (this.m$$l9YSBhIMj5ax5cF5E2IhyvTeUdE4DOEkE9dQwrLIMUA2GHUv4ZlVIJZaUYYSrOiP4KwP8vL8FTmwz6PLa8EmMh8jHua4LPDBS) {
         if (!var6 && var5 != Blocks.FIRE) {
            return false;
         }
      } else if (!var6) {
         return false;
      }

      if (this.m$$EpuJxGE3ZUyOpm6kktMcGhj2xBOSe4H0snsLOv8LGKKkEfj9LO7qkLFqzUfuBhCwUHnex5XPmj1vcYvqxcRAsHwDhJuA48478) {
         ClientWorld var76 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         int var10003 = (
               (((-1761959398 ^ protectionSeed + var2) >>> 7 | (-1761959398 ^ protectionSeed + var2) << 25) ^ var2) >>> 3
                  | (((-1761959398 ^ protectionSeed + var2) >>> 7 | (-1761959398 ^ protectionSeed + var2) << 25) ^ var2) << 29
            )
            ^ protectionSeed;
         byte var30 = 0;
         int var29 = var10003;
         byte var28 = 0;
         BlockPos var27 = var1;
         BlockPos var32 = var27.add(var28, var29, var30);
         ClientWorld var31 = var76;
         BlockState var33 = ((World)var31).getBlockState(var32);
         if (!(((AbstractBlockState)var33).getBlock() instanceof AirBlock)) {
            return false;
         }
      }

      Box var77 = new Box(var3);
      BlockPos var34 = var3;
      double var36 = ((Vec3i)var34).getY()
         + (
            this.m$$qguGdD2uEUIc1qz8HigbCtekKqzSSWZPYajHFggJxYWeE7AqwaeqvF0OFJsBxNPYNeO1tCsMz2QUS5OAljgOiuUT3hcXtLTw7
               ? 1
               : 2022296400 - (593988769 | var2) ^ var2 >>> 1
         );
      Box var35 = var77;
      Box var7 = var35.withMaxY(var36);
      int var8 = 0;
      ClientWorld var38 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      Iterable var39 = var38.getEntities();
      Iterator var9 = var39.iterator();

      while (true) {
         Iterator var40 = var9;
         if (!var40.hasNext()) {
            break;
         }

         Iterator var41 = var9;
         Entity var10 = (Entity)var41.next();
         if (var10 != null) {
            Entity var42 = var10;
            if (!var42.isRemoved()) {
               Entity var43 = var10;
               if (var43.isAlive()) {
                  Entity var44 = var10;
                  Box var11 = var44.getBoundingBox();
                  if (var10 instanceof PlayerEntity
                     && var10 != m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player) {
                     LivingEntity var79 = (LivingEntity)var10;
                     int var46 = (((-1122750917 ^ var2 + 9) + 16 >>> 16 | (-1122750917 ^ var2 + 9) + 16 << 16) ^ protectionSeed) - 9;
                     LivingEntity var45 = var79;
                     var11 = MioType0725.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var45, var46);
                     if (this.m$$iiRS6KLdTXCmmgsWqrJ1J2JBT3nzdTgSaIDafqxjritkkINAi3BivBQlz9HZz5a4GZ6QxGgxgQDH9UDdYrZb0BfrmBSzvlOpx) {
                        MioContract1002 var47 = (MioContract1002)var10;
                        if (!var47.mio$isNextToWall()) {
                           long var48 = 4547007122018943789L;
                           long var50 = 4547007122018943789L;
                           double var57 = 1.0E-4;
                           double var55 = 0.0;
                           double var53 = 1.0E-4;
                           Box var52 = var11;
                           var11 = var52.expand(var53, var55, var57);
                        }
                     }

                     for (int var12 = 1;
                        var12 <= this.m$$Rl9piG3PeDU7owcuDCOlwuDJGpYYpyVjQWLf1MwnvmeFZBJB1R4LRaN77v4LhWdkrwTFg2GAFcoAKiYdNO7DIK5LtYerCGYuY;
                        var12++
                     ) {
                        PlayerEntity var10001 = (PlayerEntity)var10;
                        int var61 = var12;
                        PlayerEntity var60 = var10001;
                        MioType0332 var59 = MioClient.m$$txOUqO32iGgvXJaVSvVeT5G1g76LYpGYfpvqnP6DsrGNmsklQqAmyeuLnx9MCk5qk0ig23ZHwwQxKNmjri8t5PjPxwCSlgOOR;
                        Box var80 = var59.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var60, var61);
                        double var63 = var11.maxY;
                        Box var62 = var80;
                        Box var81 = var62.withMaxY(var63);
                        double var66 = var11.minY;
                        Box var65 = var81;
                        Box var13 = var65.withMinY(var66);
                        Box var69 = var7;
                        Box var68 = var13;
                        if (var68.intersects(var69)) {
                           var8++;
                        }
                     }
                  } else {
                     if (var10 instanceof EndCrystalEntity
                        && !this.m$$KlIX0WaQKSVYGr3Z5kncbxXkKRO4bLhTw3yPOoQdbB3eT82I5BAivcOOqxhBDMwTML3H9XL7fqLzCKuoULTeWzSidlMR6wzEd) {
                        ClientPlayerEntity var70 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                        Vec3d var78 = ((Entity)var70).getEyePos();
                        Entity var71 = var10;
                        Vec3d var73 = var71.getEntityPos();
                        Vec3d var72 = var78;
                        if (var72.squaredDistanceTo(var73)
                           <= this.m$$lDYuWZ26VhageHgZ0WUaOkNS9q0Nwht3A7fU583UdI351hXPEoFO4d2LRMhbC8VweHy7ZMRYVG4khM2dJdwfeQ6ACpE5QzGk3) {
                           continue;
                        }
                     }

                     if (var10 instanceof ItemEntity
                        && this.m$$oGmhke5VlGWfq6UObtOPYQJXITLc2SXD2BSYe79CzT4lbbQvlb1QyG4345wT2eGAqZ1ShTG2dMI7H3xVxDYBM0KNaJDJ7gnvD
                        && var10.age < (1754371925 + (~var2 & protectionSeed) ^ var2 >>> 3) - 1919012216) {
                        continue;
                     }
                  }

                  Box var75 = var7;
                  Box var74 = var11;
                  if (var74.intersects(var75)) {
                     var8++;
                     break;
                  }
               }
            }
         }
      }

      return !this.m$$YV4alGrsORDOU8Sm3lLUidMgW5LjoapApY7HctnmyFovTrRjyFDsl2dbVzJ503fdfFFyTToSJ2QfuWnnJwHrf7Xb89pWKvs6M || var8 == 0;
   }

   public MioType0234 m$$QrVwFi97paDED2BXJsOdKyxhs6rxar8H4XwjzCgtVLjpDp5UR7cVyvlzAo9EQEv4GsDZkpts9shTTqtmrvFkmrFXto87uBngN(boolean var1, int var2) {
      this.m$$EpuJxGE3ZUyOpm6kktMcGhj2xBOSe4H0snsLOv8LGKKkEfj9LO7qkLFqzUfuBhCwUHnex5XPmj1vcYvqxcRAsHwDhJuA48478 = var1;
      return this;
   }

   public MioType0234 m$$qiVrG1ODQa89y9Ve7q8zfW5AzB43decCD9lWi7Gj1RRzbNHIiwZXTdlhk61o7B2aYPIi7MkA7LDFVY7WW76bAnzjuQlrMZUad(boolean var1, int var2) {
      this.m$$YV4alGrsORDOU8Sm3lLUidMgW5LjoapApY7HctnmyFovTrRjyFDsl2dbVzJ503fdfFFyTToSJ2QfuWnnJwHrf7Xb89pWKvs6M = var1;
      return this;
   }

   public MioType0234 m$$mKQipGVbNY9l5MVidAlDYbkqeZ9b0rOzB9QhAhmInAGLzu45r8kLfOjfjzjTftASYtFu9nfij13KL4FFRcQwi5HiS9pVdXi3y(boolean var1, int var2) {
      this.m$$KlIX0WaQKSVYGr3Z5kncbxXkKRO4bLhTw3yPOoQdbB3eT82I5BAivcOOqxhBDMwTML3H9XL7fqLzCKuoULTeWzSidlMR6wzEd = var1;
      return this;
   }

   public MioType0234 m$$duGEGW4aAuF8ELv8D0Xkg2BHz0JW1ntY3F8yNprMUJz95OYYWr8sLAwYhKt5cfS9taEwTcIJjQQWOHBjLfNKjptMaIMSn791o(boolean var1, int var2) {
      this.m$$l9YSBhIMj5ax5cF5E2IhyvTeUdE4DOEkE9dQwrLIMUA2GHUv4ZlVIJZaUYYSrOiP4KwP8vL8FTmwz6PLa8EmMh8jHua4LPDBS = var1;
      return this;
   }

   public MioType0234 m$$DkoFkB6f560pYkrjzuWA1rnczGfxb5tKOccl1Uu1u7ercrjXvhf87cJz5RTCVun0Q11h4H2xvckzA5UpurwA5aKH2W79Jk4JD(boolean var1, int var2) {
      this.m$$qguGdD2uEUIc1qz8HigbCtekKqzSSWZPYajHFggJxYWeE7AqwaeqvF0OFJsBxNPYNeO1tCsMz2QUS5OAljgOiuUT3hcXtLTw7 = var1;
      return this;
   }

   public MioType0234 m$$8ZNwmoXA32xF4QPNzBMOmShrk4J4N5JouCYBBx4z8LCvWFTSEhbGch1vC6hX0w5Dv57JsrIeYSgQJv8LeRY5lA5O1qJs7mSzf(boolean var1, int var2) {
      this.m$$iiRS6KLdTXCmmgsWqrJ1J2JBT3nzdTgSaIDafqxjritkkINAi3BivBQlz9HZz5a4GZ6QxGgxgQDH9UDdYrZb0BfrmBSzvlOpx = var1;
      return this;
   }

   public MioType0234 m$$VQ1S4FFKWiGTUZ1dIQuBwPBzI9Du7RSGbfdQlbwJJfRbInm3SQNxh7HQhSjkkHs4fh67vdftaxnh1dNbDUI1Meq3xc33GNC9i(boolean var1, int var2) {
      this.m$$PCrvJTeCH5cnm3NSk1ARWsCsIauvFjvYKPkIiozsjjITREnppshP0PlSzPXIvJdHYYOtyH7CGMvleCVY33iKOiGV77PsWNOk6 = var1;
      return this;
   }

   public MioType0234 m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(boolean var1, int var2) {
      this.m$$oGmhke5VlGWfq6UObtOPYQJXITLc2SXD2BSYe79CzT4lbbQvlb1QyG4345wT2eGAqZ1ShTG2dMI7H3xVxDYBM0KNaJDJ7gnvD = var1;
      return this;
   }

   public MioType0234 m$$IAD5RLJVaWKIvQ9TtMQpINmfEndsj9qgC4zZ3vaG8pkcxVGpKh4cNJjskh7bu8Bp63RaEZLrBqIzKejSg5zmn8A2s8H1XpkTj(int var1, int var2) {
      this.m$$Rl9piG3PeDU7owcuDCOlwuDJGpYYpyVjQWLf1MwnvmeFZBJB1R4LRaN77v4LhWdkrwTFg2GAFcoAKiYdNO7DIK5LtYerCGYuY = var1;
      return this;
   }

   public MioType0234 m$$mKQipGVbNY9l5MVidAlDYbkqeZ9b0rOzB9QhAhmInAGLzu45r8kLfOjfjzjTftASYtFu9nfij13KL4FFRcQwi5HiS9pVdXi3y(float var1, int var2) {
      this.m$$lDYuWZ26VhageHgZ0WUaOkNS9q0Nwht3A7fU583UdI351hXPEoFO4d2LRMhbC8VweHy7ZMRYVG4khM2dJdwfeQ6ACpE5QzGk3 = var1 * var1;
      return this;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         -8367446426257873387L,
         -6116077682857544694L,
         -9000992797560261479L,
         6794668901854424700L,
         1670574642233318974L,
         -5155346772101832473L,
         -6120869641491183812L,
         -4835032747793809374L,
         8289306694972848022L,
         8095127041845678305L,
         8072214500399786749L,
         -5846748364116504082L,
         5621992522164977040L,
         7061323367823023063L,
         -3493215047996220111L,
         5656015033226247089L,
         8917280189512864613L,
         6160938185458041849L,
         5591343360979459160L,
         1670361999749914997L,
         776369363571480859L,
         8282391752870843748L,
         1634027573598507146L,
         -7228888885700978282L,
         1774227460168005244L,
         3159429159906096157L,
         -3165959855917858590L,
         5697220706159002727L,
         -5300125877349673198L,
         -1853816855782227278L
      };
      c = var0;
      Integer[] var1 = new Integer[30];
      d = var1;
      long[] var2 = new long[]{4668287545432915199L, 7955781897352833090L, 486826235948038719L};
      e = var2;
      Long[] var3 = new Long[3];
      f = var3;
      Object[] var4 = new Object[]{
         "\"\u001b\u001c\nG`,\u0012[\u0002@{a\u0013\u0016CkL8;W\u000be9\u0000\u0013wTBH \u001ac\u0001`7y9V\fW^=IE\u0013\u001ba-\rZ1gJ\u0001\u0018T l@\rIG\rl@\u0017:U\rO\\<\u001ff oX\n\t[_cF\u001e\u001cY&d8}\u0019Z1\u0018V;.x\u000bIi{+\u0005*bj\u001bGw*o",
         long.class,
         int.class,
         ".Q\u00187\"B.Q\u000fk.M4\u001a\u000fu.X3k]+v\u001c",
         boolean.class,
         ":j\u0018pxC$b\u0002?\u001fB5y\u000fe9D",
         "Bln/<?Ic\u007f`]1Bh{:",
         "@ \u0001Z\u001euN)FR\u0019n\u0003(\u000b\u00134*k(\u0017\\3_\u001f0bR\u001fOI+b{\u0010QY\u001fZZ-\\\u001d<E\u00038#^wH\u0004\u0000]\u0015\fx\u0000'I\\tEN\u0019.j*x\u0006\u0014BI\u0001GRN\\\u001f-b^0SC=VTB\"[\n\u001cs>Rf2Cc\u0001_a\u0014F[CL~\u000e|u\u0019",
         "\u0003U9\u001d\u0017.\u0003U.A\u001b!\u0019\u001e._\u001b4\u001eo|\u0005Op",
         "L@FL&\u0010L@Q\u0010*\u001fV\u000bQ\u000e*\nQz\u0000Qs",
         "\u000f`mgSY\u000f`z;_V\u0015+z%_C\u0012Z/z\u0006",
         "\u0001XM$f\u0005\u0001XZxj\n\u001b\u0013Zfj\u001f\u001cb\u000b98T",
         "85\fp\u0019Z85\u001b,\u0015U\"~\u001b2\u0015@%\u000fJhL\u0003",
         "#8\u0004d ](7\u0015+GE,+\u0013gbT",
         "}wKTd4s~\f\\c/>\u007fA\u001dH/]]\u0003}N\fSB7JE\u0018sF?\rC+Gw\\rN\u0019t!\u0001AY4Fa\u000fpK.UJ\u0014Lw6B\u007f\u0017oD\nv!\u000fO=cQC4wA\u0018T@2~tmF#\r`@\u000f~aV^~0]d5\u000egb\\!\\Ro\nT~\u0004_y",
         "W:<_@\u0010W:+\u0003L\u001fMq+\u001dL\nJ\u0000\u007fE\u001b",
         "\u0005p^'Zv\u0005pI{Vy\u001f;IeVl\u0018J\u0018=\u0004",
         double.class,
         "\rl\u001f ^0\rl\b|R?\u0017'\bbR*\u0010VX8\u0002i",
         "OSh}p\u0007AZ/uw\u001c\f[b4I,\u0015t\u0017FV\u001am^w}l\u0001dN,!\u007f9J{wdl\u0011J\u0006$^J\u0010s\u0001?ca<[z\u0015|UZx^uAU\u001bV\u007f\rZt\u0011dW\u0003^A\u001aROuHx,eU\u0016VS.ZTsHs?{\u0007\u0013qr\fAa\u0014C[&Q\u0001 ]w",
         "\u0012V8G9_\u0012V/\u001b5P\b\u001d/\u00055E\u000fl}Zd\u000f",
         "#\u0015\u0004e*\u0015-\u001cCm-\u000e`\u001d\u000e,\u0019\u001b\u0014\u0013Io\u0000;|AaO\f\u001b\nD\u001bd\u0005-\r\u0011~0\u000fJ\u001dH\u001aM\u00143?\u0013ho\u001a\u0013y;Ek\u00053\n@S=t\u001c9\u0016Zit\u0016\u0002 lG:B\u000b8BK\f7w\u0016y^t\n7\u001e\u001c92\u0017; ey5\u001c$*\u0013n-))\u0003a\\-",
         "X\u0018\u0014b\u001dFX\u0018\u0003>\u0011IBS\u0003 \u0011\\E\"R~D\u0017",
         "\u0011\u0005=\u0000{C\u001f\fz\b|XR\r7IyG;S\"\u0018XCN\u000f!\u001e[@\u0018)}\u0001|J1\u000f^8ZxD\fX%*j\u000b\u0001B&~oD\u0010[[Y@\u0006)Y.PG1&`TF]\t\u0013]\u000bTE\u001aVz\u0007EvJ\u0016~\u001beB\u0004\tR\u0000cB&\u0011}%Ab\u001eTb\u0014a{.\br>U",
         "S\u001fVbqIX\u0010G-\u001bJL\u001cLf",
         "E%.\u0018\u0001\u001cN*?Wi\u001c@%,",
         float.class,
         "K/\u0017\u0002UQN8E\t7\u000e\u001c<J\u001e[<Lp\u0012D7P\u001b{\u001b\u0013^[\u00162Qy",
         "@ @\u0011\u001cA@#\u0001Y$K\u0016,\ri\u0018GJ;\u000b\f\u001aH\u0004:q",
         "\u0002\u0016W\u0019\u001ci\u0007\u0001\u0005\u0012~6U\u0005\n\u0005\u0012\u0004\u0003@VRGS\u0003\u0013QS\u0014:\b\u001e\u0018\u0019~",
         "2xS\u0018V\u001et(K\u0003fK#?}&7E].G:\u0000OopH\u0006\u0007SABx\u0003*TS}\u001d\u000b\u001b\u0014CXx\u001a*HwzY\u0019/e`VX]\u0007RrA\u0019\u001b_QdA\u00109\u0003kDBc^=R0n@9\fCHHP?6wUvg\r\u0005|tVF?\u001auamZYYhErdf[\\b)@\u0001\u001c\u0012ub!_\u0018I4|\u001d\u0006\bTp\u0013\u001f\b\u0007\u0014}z\\\n[O\u000f",
         "/`wrVTp'e\u007f1P)cDyMJ\u0013x@|VX3\u001f7fV\n #nvKNO~o#\fM4pu(T1",
         "\u0005\\A\u0005\u001feKJQ\u0004}>WNS^\u0011\f\n\t\t\u0001}d][MK\u001c$\u0005WR9M9\u0004M\u0002\u0005F8V_3",
         "&]\u00181\u001dE6^\u001cZ){2p3;\u0010P)\u001c8gBA\n~&e\"f-E\u0019?C\u0002\nF\u0010+Cf\n\u001b\u0002\u0013 N\u0014q_%\"v\u0007H\t'\u001f}tK^\u0014\u0016q-n\u0018\u0016\u0001f%|>\u0002\u0000`\u001a\u0010(\u001e\u001e\u007fuC\u0018(\u0015\u0003\tF?\n=Qsp9\u001a\u0010u\rQ[\u001a\u000b_\u0006abc\u0012^0J\\aDVv![$\u001c\u0004%\u001d\u00024\u0001@J",
         "}{w*%H(\u007f0g\u0019\u00180rt~e\u001e6\u001f5k(\u0001ts5hiIL",
         "o$\\Y\u0014s8z[C/+*8O\u0007\u0011\noW}BF\u0007kO\u000f]K!cxN\u0007MuKVSX\u0012\u00129l[\\D\u0001k/N\u0007r%9YvsT)ydX^o5iFB\u0004j\u0012bx\u000f\u000fe\u0005@Qb\u0002k\u0015ZnCTc/tV\u000f\u0006b!=,\u000bG\u007f2YRk@NrCH\r?\u00160a/]\u0003O |k2\u0000H'xfS@\u0010+g\u0014",
         "-cGN~H4{FS\u0010\u0016)~@S|$\u007f9\u001d\u000b)s.h\u001fOz\u0016zxE\n\u0010",
         "B(\u0005z86\u0002p\teJ2\u00103\fc&\u0000DwT:{WD1\u000b?%k\u001d!\u0016{Jn\u0003(Wkv7\u00135\u0013\u0004s)\u001at\u00038*9\u00070l;->\u0003=\r{u2\u001cO",
         ";{\u0015\u0012%D{#\u0019\rW@i`\u001c\u000b;r=$FRk%=b\u001bW8\u0019dr\u0006\u0013W",
         "\u0003\u001cs\u0013AC@\u001e/H3OP\u000erN_}\u0006O/\u0016\u0003*W\to\u0016HU\u0005CnN3\u0014S\u0013([ZWQOs)",
         "A\u000fs3{YP\u0012*w@\u0001G\u0014u(,3\u0013U*qqd\u0011\u0002.~*\r\u001a\u000fg4@",
         "\u0019j\u001f\u001c3\u001aZhCGA\u0016Jx\u001eA-$\u001c9C\u0019|sM\u007f\u0003\u0019:\f\u001f5\u0002AAMIeDT(\u000eK9\u001f&",
         ")>\u0007\b%-g(\u0017\tGv{,\u0015S+D/`L\r}\u0013'4\f\t{\"r0KDG",
         "Wjf\nV\f\u0003a2@.\u0004\u0017#ZJv\bvAJ{\u0011\u0005UkPAl\fWv;Dk'}Sz\\l\u000f~li{K\\^Ll\u0003\u0011^\u007fIF\u0005tPt>Oct'f2zWwXxRuUb]asHeb\u0010[Wtz\u0017\u000baP3qm\u001api4EG\u0011[laHI(}mp:C\rE>0@I\u001a\u0004k\n\u0003P\u0006\u0000`6Z@\u001bD\u000f4TO[IfwV\u0013\u0000;",
         "\u000eq`I\fv\u001a7|\u000b0(\u0001.=VK\u000b\r9mkW\u0012\t-u7\u000b'[x{^\u0000*\u00122\u0011",
         "oi] \u001c\u0016,k\u0001{n\u001a<{\\}\u0002(h?\u0004+n\u0015*z\u0003a\u0011G`{[\u001a\u0004\u0004,8GeVN-`<p\u0015\u0002n|C\"_\u00036\u0007\u0002t\u000fE#nAvS\u001eQ",
         "\u0012BB\u0002\f`\u0019C\u0010\u0010=9O\\\u001c\u001aQ\u000b\u0018\u001eFE\u0001\\LK\u0001\u0017Z,\u001e\u001d\u0015\u0012=",
         "A\bOk5Q\u0002\n\u00130G]\u0012\u001aN6+oNW\u0012QyV\u001e\\\\8:TB\u0007.j-\u0003N\fGa J\u0004f",
         "P\u0015h.~\fP\u0016)fF\u0000\u0002\u0012\u001f;6\u001ckR3mw\n\u0002Y>$=`",
         "oDSp9\"jS\u0001{[}8W\u000el7Oh\u001bT:[&;JTy2e9\u0016\u000f\u000b",
         "\u0014;[\u0004Q-Gn\u001eO5'W+\u001a_O3GI\u0006^kr\u001b7\u0014X{\u001f\u001di;~\u0005:;Y\bw\u000e8\u0011`Yxy})L)pD9&\\\u0018MH?\u0018JVUW\u0012\u0004|\"Ksr\u0002n\u0017\r\b%\u0010\\\u0004v\b\u0003Kl\u0007I\u0005|\"i4\u0005[ \u0019^\u0004X\u000f\b+z?\bG\b\u0011v[4\n%\u0012y\u0014UJ}\u001eff\rK%@hZT[8\u0004\u0007]^\u000es\u0011nVSG9{",
         "N<vuY\u0018J=5hd\u001bF&kS\u0005\u0003Z\u001ccU\u0003\u0002K$i\u0019]\u0016@:o'_@H|\u0004s\u001f\u0002\u001e;{!U\u0003F@",
         "`:\u007fcmp4*%&\u0007pg, \u007fkB3hz%\u0007\u007f`o;rb+p5~\u0018mnwo;g?$v7@",
         "\u0001wQD^H\u0004`\u0003O<\u0017Vd\fXP%\u0004#U\u000f\rrQrSDV\u0017\u0005b\t\u0001<",
         "B~b<1gI\u007f0.\u0000>\u001f`<$l\fH\"fy?[\u0019{:?;f\bfc{\u0000"
      };
      g = var4;
      String[] var5 = new String[55];
      var5[1] = "java/lang/Long";
      var5[2] = "java/lang/Integer";
      var5[4] = "java/lang/Boolean";
      var5[17] = "java/lang/Double";
      var5[26] = "java/lang/Float";
      h = var5;
   }
}

package me.mioclient;

import java.util.Comparator;
import java.util.Optional;
import java.util.Spliterator;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import net.minecraft.block.BlockState;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class SelfWebModule extends Module {
   private MioType0042 m$$8gQ5rvyxwSGeASBiIZQNbsnDv3j69Ehr0eDrZNXiqJPZiWVEjO028coJWRYSNNbCEZfIo2FMow6E06H72jFXd0R7aDr9t73hF;
   private MioType0042 m$$Y1EluNWgSKztrLE2NxvNVfVZx2i7oqSLkj2ogkmCjWAqQNrIXfviWcTi2hrQNJZDhdIkI8qHSc69aJi3e4zhVh42qvVMqhhPz;
   private MioType0042 m$$oOEK4A5et8xL80vqmMYZ8eRsXQJZTNXQOPqmct0ZmOKR8GkZRK7bNy9VcdzHweKARAeBs09t0aLPdqw9LRRiCuDgSicXTWrFm;
   private MioType0042 m$$vSeISF4mAhNksmoC4Nv3g19zGzIFCplj7EEMcNLsSyYTjG7biACsreyIq9D8Av2tlyIkoE4j0TRS6bqXYEzuGji8tEPrk3a6y;
   protected MioType0042 m$$PkCA4GKK9HOpj54g7g7r2eG3HWzuQLsokoXNH22C9tURZQER3QWrmJLHGi5pNnoZygwYREywgXYepANR8BMYhYBdfau1cN03h;
   protected MioType0042 m$$uc33fbk28Jip4uJIZn8K613uSSshBLwzeCwllAKC0yoWzY3I8jmoEPc0YYNsPGFr2t7Z3xxEsNCb23LEXaujHhW57wGDuF0bU;

   public SelfWebModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.COMBAT);
      SelfWebModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
   }

   @MioContract0703
   private void m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(MioType0516 var1) {
      int var5 = -2006056618;
      MioType0042 var4 = this.m$$PkCA4GKK9HOpj54g7g7r2eG3HWzuQLsokoXNH22C9tURZQER3QWrmJLHGi5pNnoZygwYREywgXYepANR8BMYhYBdfau1cN03h;
      SelfWebModule var3 = this;
      Entity var2 = var3.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var4, var5);
      MioType0042 var6 = this.m$$vSeISF4mAhNksmoC4Nv3g19zGzIFCplj7EEMcNLsSyYTjG7biACsreyIq9D8Av2tlyIkoE4j0TRS6bqXYEzuGji8tEPrk3a6y;
      Boolean var7 = (Boolean)var6.getValue();
      if (var7) {
         if (var2 != null) {
            MioType0516 var9 = var1;
            SelfWebModule var8 = this;
            var8.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var9);
         }
      } else {
         MioType0516 var11 = var1;
         SelfWebModule var10 = this;
         var10.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var11);
      }
   }

   private void m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(MioType0516 var1) {
      ClientPlayerEntity var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (!((Entity)var8).hasVehicle()) {
         int var10 = -130419953;
         MioType1494 var9 = MioClient.m$$xFef56RU7WHwt56YI9qdWyg2xtIeKdCoYmTICx4UKI6JhOxLyKssuc6b5O3dneuQJEM9ii7ib4guq07LGjwBvFrue1gkl2esQ;
         if (!var9.m$$e5aD5lPFjoiq4WB5STjPMHgHaYPTo0uXm0vU5KrnkwtPn8ux5MG9Ia4zjM6vRJjZcg61gDVFg5kMSBzs3VPOHA6pHGBNfVKEO(var10)) {
            MioType0042 var11 = this.m$$oOEK4A5et8xL80vqmMYZ8eRsXQJZTNXQOPqmct0ZmOKR8GkZRK7bNy9VcdzHweKARAeBs09t0aLPdqw9LRRiCuDgSicXTWrFm;
            Boolean var12 = (Boolean)var11.getValue();
            if (var12) {
               return;
            }
         }

         ClientPlayerEntity var13 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         Vec3d var14 = ((Entity)var13).getEntityPos();
         BlockPos var2 = BlockPos.ofFloored((Position)var14);
         BlockPos var16 = var2;
         ClientWorld var15 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         BlockState var3 = ((World)var15).getBlockState(var16);
         BlockState var17 = var3;
         if (((AbstractBlockState)var17).isReplaceable()) {
            BlockState var18 = var3;
            if (!((AbstractBlockState)var18).isLiquid()) {
               ClientPlayerEntity var19 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               if (((Entity)var19).isOnGround()) {
                  int var21 = -1693824131;
                  Item var20 = Items.COBWEB;
                  int var4 = MioType1253.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var20, var21);
                  ClientPlayerEntity var22 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  PlayerInventory var23 = ((PlayerEntity)var22).getInventory();
                  int var5 = var23.getSelectedSlot();
                  if (var4 == -1) {
                     SelfWebModule var24 = this;
                     String var25 = var24.getName();
                     MutableText var59 = Text.literal(var25);
                     String var27 = recoveredText$2();
                     MutableText var26 = var59;
                     var59 = var26.append(var27);
                     int var29 = -627233106;
                     byte var28 = -2;
                     MessageSignatureData var61 = MioType0941.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
                        var28, var29
                     );
                     MioType0941.MioEnum0942 var32 = MioType0941.MioEnum0942.HIGH;
                     MessageSignatureData var31 = var61;
                     MutableText var30 = var59;
                     MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var30, var31, var32);
                     SelfWebModule var33 = this;
                     var33.disable();
                     return;
                  }

                  int var35 = -377772978;
                  BlockPos var34 = var2;
                  Direction var6 = MioType1431.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(
                     var34, var35
                  );
                  if (var6 == null) {
                     return;
                  }

                  int var37 = -1456070922;
                  int var36 = var4;
                  MioType1253.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(var36, var37);
                  ClientPlayerEntity var38 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  Box var7 = ((Entity)var38).getBoundingBox();
                  ClientPlayerEntity var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  Box var40 = new Box(0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
                  ClientPlayerEntity var39 = var10000;
                  ((Entity)var39).setBoundingBox(var40);
                  Hand var44 = Hand.MAIN_HAND;
                  boolean var43 = false;
                  Direction var42 = var6;
                  BlockPos var41 = var2;
                  MioType1431.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var41, var42, var43, var44);
                  Box var46 = var7;
                  ClientPlayerEntity var45 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  ((Entity)var45).setBoundingBox(var46);
                  int var48 = -1456070922;
                  int var47 = var5;
                  MioType1253.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(var47, var48);
                  MioType0042 var49 = this.m$$8gQ5rvyxwSGeASBiIZQNbsnDv3j69Ehr0eDrZNXiqJPZiWVEjO028coJWRYSNNbCEZfIo2FMow6E06H72jFXd0R7aDr9t73hF;
                  Boolean var50 = (Boolean)var49.getValue();
                  if (var50) {
                     MioType0626 var58 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
                     float[] var10001 = new float[2];
                     MioType0516 var51 = var1;
                     var10001[0] = var51.m$$eZWHwkmxTcggPhMpqxeq6H5FGvw0XuSK5dFJFTfUO2g3HRRc6cwkU1upRMfPPNLUuZp8luyCkzG9YrnOLUps9S3gwZxDjYqbu();
                     var10001[1] = MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl;
                     byte var54 = 5;
                     float[] var53 = var10001;
                     MioType0626 var52 = var58;
                     var52.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var53, var54);
                  }

                  MioType0042 var55 = this.m$$Y1EluNWgSKztrLE2NxvNVfVZx2i7oqSLkj2ogkmCjWAqQNrIXfviWcTi2hrQNJZDhdIkI8qHSc69aJi3e4zhVh42qvVMqhhPz;
                  Boolean var56 = (Boolean)var55.getValue();
                  if (var56) {
                     SelfWebModule var57 = this;
                     var57.disable();
                  }

                  return;
               }
            }
         }
      }
   }

   private Entity m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(MioType0042 var1, int var2) {
      ClientWorld var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      Iterable var4 = var3.getEntities();
      Spliterator var10000 = var4.spliterator();
      boolean var6 = false;
      Spliterator var5 = var10000;
      Stream var15 = StreamSupport.stream(var5, var6);
      Predicate<Entity> lambdaLocal8 = var2x -> {
         if (var2x != m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player) {
            Entity var4x = var2x;
            ClientPlayerEntity var3x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            float var10000x = ((Entity)var3x).distanceTo(var4x);
            MioType0042 var5x = var1;
            Float var6x = (Float)var5x.getValue();
            if (var10000x <= var6x) {
               int var9x = 1336516365;
               Entity var8x = var2x;
               SelfWebModule var7x = this;
               if (var7x.m$$TZdLWGqc28JEwLCQyjmI2KZqqFWHG7Yct1O5ilGk15CC5Pzrz0N02lqp3gMxPZu9QIZjqx31WkkqqJJCPjGpAF5JCgXucLCtG(var8x, var9x)
                  && var2x instanceof PlayerEntity) {
                  MioType0973 var16x = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
                  Entity var10x = var2x;
                  Text var11x = var10x.getName();
                  String var10001 = var11x.getString();
                  int var14x = -1278762885;
                  String var13x = var10001;
                  MioType0973 var12x = var16x;
                  if (!var12x.m$$VeovpCz8Cvq4BOHZQbLUyrcV2Zgo4T53uQDoOGsGj1z6Zlr0FG7dELmwhaE2vRA07K3gKEKBpc41wgr3Hdkc7CnS84QMKq8t2(var13x, var14x)) {
                     Entity var15x = var2x;
                     if (var15x.isAlive()) {
                        return true;
                     }
                  }
               }
            }
         }

         return false;
      };
      Stream var7 = var15;
      Stream var16 = var7.filter(lambdaLocal8);
      ClientPlayerEntity var9;
      Function<Entity, Double> lambdaLocal10 = (var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player)::squaredDistanceTo;
      Comparator var12 = Comparator.comparing(lambdaLocal10);
      Stream var11 = var16;
      Optional var17 = var11.min(var12);
      Object var14 = null;
      Optional var13 = var17;
      return (Entity)var13.orElse(var14);
   }

   private boolean m$$TZdLWGqc28JEwLCQyjmI2KZqqFWHG7Yct1O5ilGk15CC5Pzrz0N02lqp3gMxPZu9QIZjqx31WkkqqJJCPjGpAF5JCgXucLCtG(Entity var1, int var2) {
      MioType0042 var3 = this.m$$uc33fbk28Jip4uJIZn8K613uSSshBLwzeCwllAKC0yoWzY3I8jmoEPc0YYNsPGFr2t7Z3xxEsNCb23LEXaujHhW57wGDuF0bU;
      Boolean var4 = (Boolean)var3.getValue();
      if (var4) {
         Entity var5 = var1;
         double var9 = var5.getY();
         ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         return var9 >= ((Entity)var6).getY();
      } else {
         Entity var7 = var1;
         double var10000 = var7.getY();
         ClientPlayerEntity var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         return var10000 > ((Entity)var8).getY();
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "SelfWeb";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Places a cobweb at your feet.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return " is out of blocks!";
   }

   public static class VisibilityRule01 implements Predicate {
      private SelfWebModule m$$cftjSjZT2OcaNNyzLVDYHfphAxqONfvQGetgk8x8Z1HyNntVcMzGuLhGeAd52HMBpTIvtw9SrZHQMz6U9DXosuR1Yq4BgBR5r;

      public VisibilityRule01(SelfWebModule var1) {
         this.m$$cftjSjZT2OcaNNyzLVDYHfphAxqONfvQGetgk8x8Z1HyNntVcMzGuLhGeAd52HMBpTIvtw9SrZHQMz6U9DXosuR1Yq4BgBR5r = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$cftjSjZT2OcaNNyzLVDYHfphAxqONfvQGetgk8x8Z1HyNntVcMzGuLhGeAd52HMBpTIvtw9SrZHQMz6U9DXosuR1Yq4BgBR5r.m$$vSeISF4mAhNksmoC4Nv3g19zGzIFCplj7EEMcNLsSyYTjG7biACsreyIq9D8Av2tlyIkoE4j0TRS6bqXYEzuGji8tEPrk3a6y;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }
}

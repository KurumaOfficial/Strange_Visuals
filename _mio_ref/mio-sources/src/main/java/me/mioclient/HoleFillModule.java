package me.mioclient;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import me.mioclient.mixin.MioContract1964;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.world.World;

public class HoleFillModule extends MioType0259 {
   protected MioType0042 m$$v5uJXgzj0InlSDBRS9uU8q8eQJ6mpkl8WKKOZNNUkO263hUv1fYeZRDi98SL14sbtYAQHHRdZVfSL3I5tPHHncT0M0BFm07ql;
   private MioType0042 m$$2cL92I6TZbwJLohUGMmjgVPmliBNVhjeWh1gn3JrWjjkOAXtuPspNptwaXHch5Qt7XdMdndnGC6XGWyC0cNXy6mJKjiyjqKtI;
   private MioType0042 m$$jFiibsIW7bMih3gMx2n2zWDeIQa76GwQLwN6TWsW5quMM8navRzhEbKue3ltw4QjB3QUuGnhdxbfrBaKyJmKcAYybP2BghCp8;
   protected MioType0042 m$$8xJHdBcgBvyxV7FzXXP8nffcH3ZBvvAzvSYESdi1Rv9zeL7CMT219c96ALLSFWRLhFgqNfjEGymcs94jHVA5RrGdMxEQILo9G;
   protected MioType0042 m$$vREdh2EO2rLEkdiXSLomAZ9blWtq7OeSnjUpfw2MeuBXxKSsGWXAmYGUtIEADQhE1V2JPhsqHkQSugEUHBNY44URqXT9jM0Ue;
   protected MioType0042 m$$Te4uhXEkgoEiK0lOzdxHPjDjk5RmPnkeOte8eoIW38IJBjjXRhtoNaVkwnDeFuU1NMnlYrOCQ6U75p3mOqePcJ5GUrVqavwkA;
   protected MioType0042 m$$ZRTejBK1Q7iAkwAkOj893s4bJuWGx50qR5kK69BR9aFAMxY00wxm3pFkBUlvQlHdlPbNuU8RW69mNDI5Dbc9bApTB7VFHvRmr;
   protected MioType0042 m$$8WpDTU3p4qROhY3ISYbnOjo9MMsc1UCtbYmpDtFGvzn6gYawwJQsLYq9eQY7WaOQ94U1oT3CGDEgRYCjuJX1m2Pxh7Cc3jMs1;
   protected MioType0042 m$$gTDCso2Ix8ThJTrItVyQNB69dcHOAuu3RJYo6OCSdblIVK93vPiACgH6mj2klaiMfoDfSopjdRHMGM8KN5qqTgZe9aFrt83ps;
   public MioType0042 m$$Q27Ayt9EnssNGqYv1h4uGvhNqmCdM8LRpTwqxtIvduiP5MZU2tB383S2olheqMZbQHPtJjr2LaPhg2dNGACATFc7SLWmuxtFY;
   public MioType0042 m$$M4s0eXVtBGBbaZCZyGfRWQnOvjtvTV7Brx02iHpMFhjxM8t0DAV6OM2SjAjOsGYWlb4QKGcmfMASJ4uWVstnlzQJf8LKo4waX;
   protected MioType0042 m$$PHsqpxQb79VVHw96uQpKN1Ugg3DUBtxMDwHIhxckXZa4UVFXSWUM0fk6uRywplTjlJ6EklhtBnxQpynT7FjTligQS1LdSDsel;
   protected MioType0042 m$$Tvc1RqOjaFvNsmD0QGeMx3G1EWpI2j18ubyXNsPmGzzd5PiR0P0DB6RZUtG35aeP68iXZZi27RW30AkAz3Tvzod5nKzhwqRXk;
   protected MioType0042 m$$N2kpEGNwRWEwNTVRWxcZQg3arg90eaDSZxvV7Jq5y37XnaBvSWw7eMrDDFjZhowAV0BYnhuXdfEnFAIF51i2ytZBObgDkVsyW;
   protected final MioContract1515 m$$FXVKssYVEikO2hTBvzInOhg2nM6TW1yKLNLN9pR8xq1rxNUm7MI3V1UdzHvKbzMDH1N0lwskkfyegx5rp4rUKuTeLpitvXiIe;
   protected final MioContract1515 m$$8o9fJX1XgyIXa0dxmQkc703CYRXg98OpyXlEDHrSdSq4sH5rMRnzsRGFlBXLED417kflNeIyTUKseVDR572Uyap3XlTZZUqMb;
   protected int m$$qLaMb3hIwCfXNNSg55H7PuHTegGgk0xC2RjIjBQTIcY2Y02ujKCzSuoFmKd0N26tIb0d356Ruqo05U3jYTOJDsCzo3jrdd9Rz;

   public HoleFillModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.COMBAT);
      HoleFillModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$FXVKssYVEikO2hTBvzInOhg2nM6TW1yKLNLN9pR8xq1rxNUm7MI3V1UdzHvKbzMDH1N0lwskkfyegx5rp4rUKuTeLpitvXiIe = new MioType0963(this);
      this.m$$8o9fJX1XgyIXa0dxmQkc703CYRXg98OpyXlEDHrSdSq4sH5rMRnzsRGFlBXLED417kflNeIyTUKseVDR572Uyap3XlTZZUqMb = new MioType0166(this);
      int var4 = -450665252;
      MioType0042 var3 = this.m$$ywteiHVECEZ0CwP37eHoQb0tpO8uz4gWEm9lKqYlWS66wxkNd5Zm5DZRwC0IJDhuUdh6wtlX4aLzyeQflCblVGUJJrzErozWf;
      HoleFillModule var2 = this;
      var2.unregister(var3, var4);
      int var7 = -450665252;
      MioType0042 var6 = this.m$$3vCpSJ0Z0jaAvC5h8u548Sr2CDZKKEtoSTqwuGmjZqmdFwHBrfrvpOi7arVnpyn9Pizuux1YowLFgx3tQBBw6CcTLQylhkSgi;
      HoleFillModule var5 = this;
      var5.unregister(var6, var7);
      int var10 = -450665252;
      MioType0042 var9 = this.m$$Ln4J1aMxsEdgRZNR4vio6nw7XfMceEqOL35B8YE4NjxDY9OkFZ4sWHeaN4tQQOpCC07Ec33wXd9QYxWIRYPG7lG4kSzGXG4vz;
      HoleFillModule var8 = this;
      var8.unregister(var9, var10);
      MioType0042 var10000 = this.m$$Ln4J1aMxsEdgRZNR4vio6nw7XfMceEqOL35B8YE4NjxDY9OkFZ4sWHeaN4tQQOpCC07Ec33wXd9QYxWIRYPG7lG4kSzGXG4vz;
      boolean var11 = false;
      Boolean var13 = var11;
      MioType0042 var12 = var10000;
      var12.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var13);
      var10000 = this.m$$m8RFBhCBNvndIs2yhqmniTckd2GTWwgp2a6eoMsIgeIu6wEyxNpQU6t0h9G3I9TLfpCkxrsZPM1j6oHl3SP59viLntDWOYNaI;
      boolean var14 = false;
      Boolean var10001 = var14;
      int var17 = 984079846;
      Boolean var16 = var10001;
      MioType0042 var15 = var10000;
      var15.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var16, var17);
      var10000 = this.m$$8WpDTU3p4qROhY3ISYbnOjo9MMsc1UCtbYmpDtFGvzn6gYawwJQsLYq9eQY7WaOQ94U1oT3CGDEgRYCjuJX1m2Pxh7Cc3jMs1;
      Predicate<Boolean> var23 = var1x -> {
         MioType0042 var4x = this.m$$v5uJXgzj0InlSDBRS9uU8q8eQJ6mpkl8WKKOZNNUkO263hUv1fYeZRDi98SL14sbtYAQHHRdZVfSL3I5tPHHncT0M0BFm07ql;
         Set var5x = (Set)var4x.getValue();
         Iterator var2x = var5x.iterator();

         Block var3x;
         do {
            Iterator var6x = var2x;
            if (!var6x.hasNext()) {
               return false;
            }

            Iterator var7x = var2x;
            var3x = (Block)var7x.next();
         } while (((MioContract1964)var3x).isCollidable());

         return true;
      };
      int var20 = 462569197;
      Predicate<Boolean> lambdaLocal19 = var23;
      MioType0042 var18 = var10000;
      var18.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(lambdaLocal19, var20);
   }

   @Override
   public String getInfo() {
      int var1 = this.m$$qLaMb3hIwCfXNNSg55H7PuHTegGgk0xC2RjIjBQTIcY2Y02ujKCzSuoFmKd0N26tIb0d356Ruqo05U3jYTOJDsCzo3jrdd9Rz;
      return String.valueOf(var1);
   }

   @Override
   protected void m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5() {
      int var2 = -130419953;
      MioType1494 var1 = MioClient.m$$xFef56RU7WHwt56YI9qdWyg2xtIeKdCoYmTICx4UKI6JhOxLyKssuc6b5O3dneuQJEM9ii7ib4guq07LGjwBvFrue1gkl2esQ;
      if (!var1.m$$e5aD5lPFjoiq4WB5STjPMHgHaYPTo0uXm0vU5KrnkwtPn8ux5MG9Ia4zjM6vRJjZcg61gDVFg5kMSBzs3VPOHA6pHGBNfVKEO(var2)) {
         MioType0042 var3 = this.m$$ZRTejBK1Q7iAkwAkOj893s4bJuWGx50qR5kK69BR9aFAMxY00wxm3pFkBUlvQlHdlPbNuU8RW69mNDI5Dbc9bApTB7VFHvRmr;
         Boolean var4 = (Boolean)var3.getValue();
         if (var4) {
            return;
         }
      }

      super.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5();
   }

   @Override
   public List m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba() {
      ArrayList var1 = new ArrayList();
      int var12 = 1398681691;
      MioType1494 var11 = MioClient.m$$xFef56RU7WHwt56YI9qdWyg2xtIeKdCoYmTICx4UKI6JhOxLyKssuc6b5O3dneuQJEM9ii7ib4guq07LGjwBvFrue1gkl2esQ;
      List var13 = var11.m$$Ht4c0pFlJ9N39ph8m0I6xrtv915KMJa982dggBJ8f2zAS3xGnB8Lwkuu7IxEQuPp6okxjZvBPIC0xV6zq10vC0DMFKwppm9BO(var12);
      Iterator var2 = var13.iterator();

      while (true) {
         MioType0045 var3;
         while (true) {
            Iterator var14 = var2;
            if (!var14.hasNext()) {
               ArrayList var56 = var1;
               this.m$$qLaMb3hIwCfXNNSg55H7PuHTegGgk0xC2RjIjBQTIcY2Y02ujKCzSuoFmKd0N26tIb0d356Ruqo05U3jYTOJDsCzo3jrdd9Rz = var56.size();
               Function<BlockPos, Double> lambdaLocal57 = var0 -> {
                  ClientPlayerEntity var1x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  Vec3d var10000x = ((Entity)var1x).getEyePos();
                  BlockPos var2x = var0;
                  Vec3d var4x = var2x.toCenterPos();
                  Vec3d var3x = var10000x;
                  double var5x = var3x.distanceTo(var4x);
                  return var5x;
               };
               Comparator var59 = Comparator.comparing(lambdaLocal57);
               ArrayList var58 = var1;
               var58.sort(var59);
               return var1;
            }

            Iterator var15 = var2;
            var3 = (MioType0045)var15.next();
            int var17 = 1835204806;
            MioType0045 var16 = var3;
            if (!var16.m$$PRabLOm2MAfZREQnpbM7JhBJGmJAdHEJq5R3bxaH6xDlrbP5ARPVJ1x4C5uTM37rmA2Yc7drzCdegnknl7N4dEpoMiSXsoati(var17)) {
               MioType0042 var18 = this.m$$jFiibsIW7bMih3gMx2n2zWDeIQa76GwQLwN6TWsW5quMM8navRzhEbKue3ltw4QjB3QUuGnhdxbfrBaKyJmKcAYybP2BghCp8;
               HoleFillModule.MioEnum0633 var10000 = (HoleFillModule.MioEnum0633)var18.getValue();
               HoleFillModule var20 = this;
               HoleFillModule.MioEnum0633 var19 = var10000;
               MioContract1515 var60 = var19.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var20);
               MioType0045 var22 = var3;
               MioContract1515 var21 = var60;
               if (var21.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var22)) {
                  MioType0042 var23 = this.m$$8WpDTU3p4qROhY3ISYbnOjo9MMsc1UCtbYmpDtFGvzn6gYawwJQsLYq9eQY7WaOQ94U1oT3CGDEgRYCjuJX1m2Pxh7Cc3jMs1;
                  Boolean var24 = (Boolean)var23.getValue();
                  if (var24) {
                     int var26 = -198902423;
                     MioType0042 var25 = this.m$$8WpDTU3p4qROhY3ISYbnOjo9MMsc1UCtbYmpDtFGvzn6gYawwJQsLYq9eQY7WaOQ94U1oT3CGDEgRYCjuJX1m2Pxh7Cc3jMs1;
                     if (var25.m$$rrTPq1eGmebRz98bzMCPuSQhegHU6GLBJiQMRWHT5yBQdYezkuIfrCOgxhUVrAEIiYIlNLzOLYUNngRE4YbegmllGwEGofX4J(var26)) {
                        break;
                     }
                  }

                  int var28 = 1152675546;
                  MioType0045 var27 = var3;
                  BlockPos var61 = var27.m$$Wtgcd8UMKPut6eOC1L8X0f20rWdYbV1hn8iUT6SwgojROcAvsmGRl1GorL7Jiki94C0qf7vkp9LFqY7TZ74ALYkdEX3eO1TLO(var28);
                  int var29 = 1396976350;
                  if (!var61.equals(MioType0342.m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(var29))) {
                     break;
                  }
               }
            }
         }

         boolean var4 = true;
         int var31 = 1152675546;
         MioType0045 var30 = var3;
         BlockPos var32 = var30.m$$Wtgcd8UMKPut6eOC1L8X0f20rWdYbV1hn8iUT6SwgojROcAvsmGRl1GorL7Jiki94C0qf7vkp9LFqY7TZ74ALYkdEX3eO1TLO(var31);
         BlockPos var5 = var32.up();

         for (Direction var9 : Direction.values()) {
            Direction var33 = var9;
            Axis var34 = var33.getAxis();
            if (!var34.isVertical()) {
               boolean var65;
               label62: {
                  ClientWorld var62 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
                  Direction var36 = var9;
                  BlockPos var35 = var5;
                  BlockPos var38 = var35.offset(var36);
                  ClientWorld var37 = var62;
                  BlockState var39 = ((World)var37).getBlockState(var38);
                  if (!MioType0298.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var39)) {
                     ClientWorld var63 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
                     Direction var41 = var9;
                     BlockPos var40 = var5;
                     BlockPos var43 = var40.offset(var41);
                     ClientWorld var42 = var63;
                     BlockState var64 = ((World)var42).getBlockState(var43);
                     int var45 = 911070760;
                     BlockState var44 = var64;
                     if (!MioType0298.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(var44, var45)) {
                        var65 = false;
                        break label62;
                     }
                  }

                  var65 = true;
               }

               boolean var10 = var65;
               BlockPos var47 = var5;
               ClientWorld var46 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
               BlockState var66 = ((World)var46).getBlockState(var47);
               int var49 = -1319653655;
               BlockState var48 = var66;
               if (MioType0298.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var48, var49) || !var10) {
                  var4 = false;
                  break;
               }
            }
         }

         if (var4) {
            BlockPos var51 = var5;
            ArrayList var50 = var1;
            var50.add(var51);
         } else {
            int var53 = 1152675546;
            MioType0045 var52 = var3;
            BlockPos var55 = var52.m$$Wtgcd8UMKPut6eOC1L8X0f20rWdYbV1hn8iUT6SwgojROcAvsmGRl1GorL7Jiki94C0qf7vkp9LFqY7TZ74ALYkdEX3eO1TLO(var53);
            ArrayList var54 = var1;
            var54.add(var55);
         }
      }
   }

   @Override
   protected MioType1253.MioType1254 m$$QrVwFi97paDED2BXJsOdKyxhs6rxar8H4XwjzCgtVLjpDp5UR7cVyvlzAo9EQEv4GsDZkpts9shTTqtmrvFkmrFXto87uBngN() {
      MioType0042 var1 = this.m$$v5uJXgzj0InlSDBRS9uU8q8eQJ6mpkl8WKKOZNNUkO263hUv1fYeZRDi98SL14sbtYAQHHRdZVfSL3I5tPHHncT0M0BFm07ql;
      Set var2 = (Set)var1.getValue();
      if (var2.isEmpty()) {
         return super.m$$QrVwFi97paDED2BXJsOdKyxhs6rxar8H4XwjzCgtVLjpDp5UR7cVyvlzAo9EQEv4GsDZkpts9shTTqtmrvFkmrFXto87uBngN();
      }

      Predicate<ItemStack> var10000 = var1x -> {
         MioType0042 var2x = this.m$$v5uJXgzj0InlSDBRS9uU8q8eQJ6mpkl8WKKOZNNUkO263hUv1fYeZRDi98SL14sbtYAQHHRdZVfSL3I5tPHHncT0M0BFm07ql;
         Set var10000x = (Set)var2x.getValue();
         int var5 = -399916483;
         ItemStack var4x = var1x;
         HoleFillModule var3x = this;
         Block var7 = var3x.m$$7aIsGLf2r8oVJUszDmNNSdqG6Xqgw3Bs0EjSzzCeLdGyj4hHdpfe6F5zoPNPgVgnSdNtUuIe0eGnEF6ToijgKIVFpWXHkQEtI(var4x, var5);
         Set var6 = var10000x;
         return var6.contains(var7);
      };
      boolean var4 = false;
      Predicate<ItemStack> lambdaLocal3 = var10000;
      return MioType1253.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(lambdaLocal3, var4);
   }

   @Override
   protected int m$$ySbvHlzVaVZZ0xM1FStoyjiNNERd0sw40ruo6NI23oZNb5KzzKrjySOx35bPaeLQwlplwJUvyIKvCtPpa5hbGWTyODvS20VtR() {
      return 150;
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1602 var1) {
      MioType0042 var2 = this.m$$2cL92I6TZbwJLohUGMmjgVPmliBNVhjeWh1gn3JrWjjkOAXtuPspNptwaXHch5Qt7XdMdndnGC6XGWyC0cNXy6mJKjiyjqKtI;
      Boolean var3 = (Boolean)var2.getValue();
      if (var3) {
         HoleFillModule var4 = this;
         var4.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5();
      }
   }

   private Block m$$7aIsGLf2r8oVJUszDmNNSdqG6Xqgw3Bs0EjSzzCeLdGyj4hHdpfe6F5zoPNPgVgnSdNtUuIe0eGnEF6ToijgKIVFpWXHkQEtI(ItemStack var1, int var2) {
      ItemStack var5 = var1;
      if (var5.getItem() instanceof BlockItem var3) {
         BlockItem var6 = var3;
         return var6.getBlock();
      } else {
         return Blocks.VOID_AIR;
      }
   }

   private static CrashException b(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "HoleFill";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Blocks safe holes nearby with obsidian.";
   }

   private enum MioEnum0633 implements MioContract1193 {
      PLAIN("Plain"),
      SMART("Smart");

      private final String m$$zaGhYAtEplrfQ7AwGzQeB3TVG4ExcVmxHuvBAR8BgdbO2XI7SxEVguDtgSv1cC0ur6W5AjXPV4XQpMtl0epBbRSWj7fUh2uo0;

      MioEnum0633(String var3) {
         this.m$$zaGhYAtEplrfQ7AwGzQeB3TVG4ExcVmxHuvBAR8BgdbO2XI7SxEVguDtgSv1cC0ur6W5AjXPV4XQpMtl0epBbRSWj7fUh2uo0 = var3;
      }

      @Override
      public String getName() {
         return this.m$$zaGhYAtEplrfQ7AwGzQeB3TVG4ExcVmxHuvBAR8BgdbO2XI7SxEVguDtgSv1cC0ur6W5AjXPV4XQpMtl0epBbRSWj7fUh2uo0;
      }

      public MioContract1515 m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(HoleFillModule var1) {
         return this == PLAIN
            ? var1.m$$FXVKssYVEikO2hTBvzInOhg2nM6TW1yKLNLN9pR8xq1rxNUm7MI3V1UdzHvKbzMDH1N0lwskkfyegx5rp4rUKuTeLpitvXiIe
            : var1.m$$8o9fJX1XgyIXa0dxmQkc703CYRXg98OpyXlEDHrSdSq4sH5rMRnzsRGFlBXLED417kflNeIyTUKseVDR572Uyap3XlTZZUqMb;
      }

      // $VF: synthetic method
      private static HoleFillModule.MioEnum0633[] m$$AQ9wQFueUt9HAMe8fzY3LoHSsFR0gG1zrNHeD1bP4lkYNVgw3lLK2MbYiRGO1H7gx13EkRfelSK6zoBhj2BvvO4tda1rkyRDi() {
         return new HoleFillModule.MioEnum0633[]{PLAIN, SMART};
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule01 implements Predicate {
      private HoleFillModule m$$AB6dfd1CLKzM5uRz9wr17fU42gUH2U8Zw6SWgltYqtWf7VxGi4x88jRL4tC5POpkR1zcpIlg4tG9o56DqziXijObUpg2NeoWA;

      public VisibilityRule01(HoleFillModule var1) {
         this.m$$AB6dfd1CLKzM5uRz9wr17fU42gUH2U8Zw6SWgltYqtWf7VxGi4x88jRL4tC5POpkR1zcpIlg4tG9o56DqziXijObUpg2NeoWA = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$AB6dfd1CLKzM5uRz9wr17fU42gUH2U8Zw6SWgltYqtWf7VxGi4x88jRL4tC5POpkR1zcpIlg4tG9o56DqziXijObUpg2NeoWA.m$$gTDCso2Ix8ThJTrItVyQNB69dcHOAuu3RJYo6OCSdblIVK93vPiACgH6mj2klaiMfoDfSopjdRHMGM8KN5qqTgZe9aFrt83ps;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule02 implements Predicate {
      private HoleFillModule m$$kCcPFSSxc4hg8t6Lq5dlpoHzDiXdoPgaSW3sQyWBBjLxNcmdUGhm089c2YxHdAejNhzyFrs0bXBxYAZfsRTKVlFlSkHpOYLWd;

      public VisibilityRule02(HoleFillModule var1) {
         this.m$$kCcPFSSxc4hg8t6Lq5dlpoHzDiXdoPgaSW3sQyWBBjLxNcmdUGhm089c2YxHdAejNhzyFrs0bXBxYAZfsRTKVlFlSkHpOYLWd = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$kCcPFSSxc4hg8t6Lq5dlpoHzDiXdoPgaSW3sQyWBBjLxNcmdUGhm089c2YxHdAejNhzyFrs0bXBxYAZfsRTKVlFlSkHpOYLWd.m$$jFiibsIW7bMih3gMx2n2zWDeIQa76GwQLwN6TWsW5quMM8navRzhEbKue3ltw4QjB3QUuGnhdxbfrBaKyJmKcAYybP2BghCp8;
         return var2.getValue() == HoleFillModule.MioEnum0633.SMART;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}

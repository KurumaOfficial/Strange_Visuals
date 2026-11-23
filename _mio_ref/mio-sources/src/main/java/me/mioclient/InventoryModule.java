package me.mioclient;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.MathHelper;

public class InventoryModule extends MioType1768 {
   private final MioType0042 m$$uwAQIKmcqMjM8VF9tTy3DVURno78CjSgLmmYvMjnvjTt9b9CMcFwnNGjP7lKSCqkvkaFL2oxUmIXwT5hrBz4zfAbTJtwXkZRw;
   private final MioType0042 m$$YQqCDx0AbD8qG86xFt4qrYtaIRdQCguOhmAP9ol0I0xMvU3q16FxJQdBYz0qfKXE7TagtW3gYhn0Ssap4bVWylLPdXK0HZIui;
   private final MioType0042 m$$07zcPZK566Dc14EB8rrbIhDYoQQbZA62kniLJwiZbC5dsuhwDuYFT0oXjAgbc3SOMj6mM7qbNAtvSJDG1r3vZxLSM3tyOtkUR;
   private final MioType0042 m$$GJxBmAqTOeTXfqs1tlDRpUlFxcW5uMEz8pr9hHGwh5NDNk029jVI20pbMzv86AyewODKcWQnRoQZ2Y9cQqQLDyong1JylTjbU;
   private final MioType0042 m$$ojFiDZRDcKP8x7BZkPtqIED3ykYLhT8ECF5N3GMrZrSeXBYdVPYeCv5N7feRMKeDBQkVt9Ch9h3aoMe1NpdI3TRB0X0NbT0KJ;
   private final MioType0042 m$$fAkkzdTmcZBmFnc9V6zlHJXQQVChyKcwIKvFikrwZKZxVK7be25XYNJfwm23v0sc7wWfEV1N6AOCfKruVU7tj5WWUwEZMG2nQ;
   private boolean m$$GFfwzr50NwfRPT8mFrdNsipSxdvFrXdvStSafkHDwZ8pRJWBgDrJCAZNn2GpTb3EvGa1voOx88km4ywF1YfcL6YI2Sw8ajgoa;
   private final MioType1456 m$$53mQc9elWwzEfw6TJ0hUtj5y87TjzKyj9jKJy70t1xUqEneAePc7O7NxKxG0VlhxWPVTl4TXW4yMg3ulKaJrxxo8QWuTLN1f9;
   private static int protectionSeed = 1999097139;
   private static final String[] g;
   private static final String[] h;
   private static final long[] m;
   private static final Integer[] n;
   private static final long[] q;
   private static final Long[] r;
   private static final Object[] w;
   private static final String[] x;

   public InventoryModule() {
      super(recoveredText$0());
      MioType0394 var3 = new MioType0394(recoveredText$1(), MioEnum1089.ANY);
      InventoryModule var2 = this;
      this.m$$uwAQIKmcqMjM8VF9tTy3DVURno78CjSgLmmYvMjnvjTt9b9CMcFwnNGjP7lKSCqkvkaFL2oxUmIXwT5hrBz4zfAbTJtwXkZRw = var2.add(var3);
      MioType1310 var5 = new MioType1310(recoveredText$2(), Registries.ITEM);
      InventoryModule var4 = this;
      this.m$$YQqCDx0AbD8qG86xFt4qrYtaIRdQCguOhmAP9ol0I0xMvU3q16FxJQdBYz0qfKXE7TagtW3gYhn0Ssap4bVWylLPdXK0HZIui = var4.add(var5);
      String var10004 = recoveredText$3();
      boolean var6 = true;
      MioType1316 var8 = new MioType1316(var10004, var6);
      InventoryModule var7 = this;
      this.m$$07zcPZK566Dc14EB8rrbIhDYoQQbZA62kniLJwiZbC5dsuhwDuYFT0oXjAgbc3SOMj6mM7qbNAtvSJDG1r3vZxLSM3tyOtkUR = var7.add(var8);
      var10004 = recoveredText$4();
      byte var9 = 9;
      Integer var10005 = Integer.valueOf(var9);
      byte var10 = 1;
      Integer var10006 = Integer.valueOf(var10);
      byte var11 = 9;
      MioType0535 var13 = new MioType0535(var10004, var10005, var10006, Integer.valueOf(var11));
      InventoryModule var12 = this;
      this.m$$GJxBmAqTOeTXfqs1tlDRpUlFxcW5uMEz8pr9hHGwh5NDNk029jVI20pbMzv86AyewODKcWQnRoQZ2Y9cQqQLDyong1JylTjbU = var12.add(var13);
      MioType1595 var15 = new MioType1595(recoveredText$5(), new Color(10, 10, 10, 50));
      InventoryModule var14 = this;
      this.m$$ojFiDZRDcKP8x7BZkPtqIED3ykYLhT8ECF5N3GMrZrSeXBYdVPYeCv5N7feRMKeDBQkVt9Ch9h3aoMe1NpdI3TRB0X0NbT0KJ = var14.add(var15);
      MioType1595 var17 = new MioType1595(recoveredText$6(), new Color(10, 10, 10, 100));
      InventoryModule var16 = this;
      this.m$$fAkkzdTmcZBmFnc9V6zlHJXQQVChyKcwIKvFikrwZKZxVK7be25XYNJfwm23v0sc7wWfEV1N6AOCfKruVU7tj5WWUwEZMG2nQ = var16.add(var17);
      this.m$$53mQc9elWwzEfw6TJ0hUtj5y87TjzKyj9jKJy70t1xUqEneAePc7O7NxKxG0VlhxWPVTl4TXW4yMg3ulKaJrxxo8QWuTLN1f9 = new MioType1456();
      MioType0042 var10000 = this.m$$YQqCDx0AbD8qG86xFt4qrYtaIRdQCguOhmAP9ol0I0xMvU3q16FxJQdBYz0qfKXE7TagtW3gYhn0Ssap4bVWylLPdXK0HZIui;
      Predicate var10001 = var1x -> {
         MioType0042 var2x = this.m$$uwAQIKmcqMjM8VF9tTy3DVURno78CjSgLmmYvMjnvjTt9b9CMcFwnNGjP7lKSCqkvkaFL2oxUmIXwT5hrBz4zfAbTJtwXkZRw;
         return var2x.getValue() != MioEnum1089.ANY;
      };
      int var20 = 462569197;
      Predicate<Set> lambdaLocal19 = var10001;
      MioType0042 var18 = var10000;
      var18.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(lambdaLocal19, var20);
      var10000 = this.m$$GJxBmAqTOeTXfqs1tlDRpUlFxcW5uMEz8pr9hHGwh5NDNk029jVI20pbMzv86AyewODKcWQnRoQZ2Y9cQqQLDyong1JylTjbU;
      var10001 = var1x -> {
         MioType0042 var2x = this.m$$uwAQIKmcqMjM8VF9tTy3DVURno78CjSgLmmYvMjnvjTt9b9CMcFwnNGjP7lKSCqkvkaFL2oxUmIXwT5hrBz4zfAbTJtwXkZRw;
         return var2x.getValue() != MioEnum1089.ANY;
      };
      int var23 = 462569197;
      Predicate<Integer> lambdaLocal22 = var10001;
      MioType0042 var21 = var10000;
      var21.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(lambdaLocal22, var23);
      MioType1372 var1 = new MioType1372(this);
      var1.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(this, -294610118);
      this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1);
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MatrixStack var1) {
      MioType0042 var9 = this.m$$uwAQIKmcqMjM8VF9tTy3DVURno78CjSgLmmYvMjnvjTt9b9CMcFwnNGjP7lKSCqkvkaFL2oxUmIXwT5hrBz4zfAbTJtwXkZRw;
      int var2 = var9.getValue() == MioEnum1089.ANY ? 18 : 20;
      MioType0042 var10 = this.m$$uwAQIKmcqMjM8VF9tTy3DVURno78CjSgLmmYvMjnvjTt9b9CMcFwnNGjP7lKSCqkvkaFL2oxUmIXwT5hrBz4zfAbTJtwXkZRw;
      float var10000;
      if (var10.getValue() == MioEnum1089.ANY) {
         int var11 = 1056964608;
         var10000 = 0.5F;
      } else {
         int var12 = 1069547520;
         var10000 = 1.5F;
      }

      float var3 = var10000;
      MioType0042 var13 = this.m$$uwAQIKmcqMjM8VF9tTy3DVURno78CjSgLmmYvMjnvjTt9b9CMcFwnNGjP7lKSCqkvkaFL2oxUmIXwT5hrBz4zfAbTJtwXkZRw;
      int var47;
      if (var13.getValue() == MioEnum1089.ANY) {
         var47 = 9;
      } else {
         MioType0042 var14 = this.m$$GJxBmAqTOeTXfqs1tlDRpUlFxcW5uMEz8pr9hHGwh5NDNk029jVI20pbMzv86AyewODKcWQnRoQZ2Y9cQqQLDyong1JylTjbU;
         Integer var15 = (Integer)var14.getValue();
         var47 = var15;
      }

      int var4 = var47;
      MioType1456 var48 = this.m$$53mQc9elWwzEfw6TJ0hUtj5y87TjzKyj9jKJy70t1xUqEneAePc7O7NxKxG0VlhxWPVTl4TXW4yMg3ulKaJrxxo8QWuTLN1f9;
      int var17 = 555940998;
      InventoryModule var16 = this;
      boolean var10001 = !var16.isEmpty(var17);
      long var20 = 200L;
      boolean var19 = var10001;
      MioType1456 var18 = var48;
      var18.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var19, var20);
      int var23 = -87863182;
      MioType1456 var22 = this.m$$53mQc9elWwzEfw6TJ0hUtj5y87TjzKyj9jKJy70t1xUqEneAePc7O7NxKxG0VlhxWPVTl4TXW4yMg3ulKaJrxxo8QWuTLN1f9;
      float var5 = var22.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2(var23);
      MioType0042 var24 = this.m$$07zcPZK566Dc14EB8rrbIhDYoQQbZA62kniLJwiZbC5dsuhwDuYFT0oXjAgbc3SOMj6mM7qbNAtvSJDG1r3vZxLSM3tyOtkUR;
      Boolean var25 = (Boolean)var24.getValue();
      if (!var25) {
         int var26 = 1065353216;
         var5 = 1.0F;
      }

      MioType0042 var27 = this.m$$ojFiDZRDcKP8x7BZkPtqIED3ykYLhT8ECF5N3GMrZrSeXBYdVPYeCv5N7feRMKeDBQkVt9Ch9h3aoMe1NpdI3TRB0X0NbT0KJ;
      Color var49 = (Color)var27.getValue();
      MioType0042 var28 = this.m$$ojFiDZRDcKP8x7BZkPtqIED3ykYLhT8ECF5N3GMrZrSeXBYdVPYeCv5N7feRMKeDBQkVt9Ch9h3aoMe1NpdI3TRB0X0NbT0KJ;
      Color var29 = (Color)var28.getValue();
      float var51 = var29.getAlpha();
      int var30 = 1132396544;
      Color var6 = MioType1030.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var49, var51 / 255.0F * var5
      );
      MioType0042 var31 = this.m$$fAkkzdTmcZBmFnc9V6zlHJXQQVChyKcwIKvFikrwZKZxVK7be25XYNJfwm23v0sc7wWfEV1N6AOCfKruVU7tj5WWUwEZMG2nQ;
      Color var50 = (Color)var31.getValue();
      MioType0042 var32 = this.m$$fAkkzdTmcZBmFnc9V6zlHJXQQVChyKcwIKvFikrwZKZxVK7be25XYNJfwm23v0sc7wWfEV1N6AOCfKruVU7tj5WWUwEZMG2nQ;
      Color var33 = (Color)var32.getValue();
      float var52 = var33.getAlpha();
      int var34 = 1132396544;
      Color var7 = MioType1030.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var50, var52 / 255.0F * var5
      );
      InventoryModule var35 = this;
      float[] var8 = var35.m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW();
      MioType0235.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var1, 0.0F, 0.0F, var8[0], var8[1], var6);
      int var36 = -1082130432;
      int var37 = -1082130432;
      MioType0235.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
         var1, -1.0F, -1.0F, var8[0], var8[1], var7
      );
      MioType0235.m$$pxFxgnAYmefN38FGDiI7JyXOXFHcmZyMTAhrQ62IifAyWMFVnt7xlZUyhpeRLtfplwrFsyfFWv1okdrrXWbFH2jss2GBhM1wN();
      MioType0910.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         MioType0105.m$$RTI12Q8mL4a8LokXGSu6YX5fraBiEkfLgBMuWHVUQwFt2OouLqgApeozn6mvW57S0qI3jfkQUu2GmOqRu4LEL1k1ubukqNzud, Color.black
      );
      MioType0910.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         MioType0105.m$$RTI12Q8mL4a8LokXGSu6YX5fraBiEkfLgBMuWHVUQwFt2OouLqgApeozn6mvW57S0qI3jfkQUu2GmOqRu4LEL1k1ubukqNzud
      );
      MioType0590.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
         MioType0105.m$$RTI12Q8mL4a8LokXGSu6YX5fraBiEkfLgBMuWHVUQwFt2OouLqgApeozn6mvW57S0qI3jfkQUu2GmOqRu4LEL1k1ubukqNzud
      );
      MatrixStack var38 = var1;
      var38.push();
      float var42 = 0.0F;
      float var41 = var3;
      float var40 = var3;
      MatrixStack var39 = var1;
      var39.translate(var40, var41, var42);
      Consumer<InventoryModule.MioType0690> var53 = var4x -> {
         InventoryModule.MioType0690 var10x = var4x;
         int var5x = var10x.b();
         InventoryModule.MioType0690 var11x = var4x;
         ItemStack var6x = var11x.a();
         int var7x = var5x % var4 * var2;
         int var8x = var5x / var4 * var2;
         int var14x = -1387256707;
         ItemStack var13x = var6x;
         InventoryModule var12x = this;
         String var9x = var12x.m$$QrVwFi97paDED2BXJsOdKyxhs6rxar8H4XwjzCgtVLjpDp5UR7cVyvlzAo9EQEv4GsDZkpts9shTTqtmrvFkmrFXto87uBngN(var13x, var14x);
         int var20x = var8x;
         int var19x = var7x;
         String var18x = var9x;
         ItemStack var17x = var6x;
         MatrixStack var16x = var1;
         InventoryModule var15x = this;
         var15x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var16x, var17x, var18x, var19x, var20x);
      };
      int var45 = 1133420157;
      Consumer<InventoryModule.MioType0690> lambdaLocal44 = var53;
      InventoryModule var43 = this;
      var43.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(lambdaLocal44, var45);
      MatrixStack var46 = var1;
      var46.pop();
      MioType0910.m$$cu6i1rWG6Qct7qeAI3Q5diRyXunlw3oPVXDajLwSGQFBq1h3bbQdk2yOsPEPwt85PBxjp2rDnKMBjN44HGBCW0wM2mZ5Qhlvg
         .m$$xAIpKq2CGe0lthao1l5QDgMYrcu1p6oROgELnJf3O7AOrpBVMR436RiXjTSwO6wkb08ZCEEBzGpSB9DuWtzF3vE9WgfhRNyrs();
      MioType0590.m$$oU6rW46BilUwU9lCzWtCLANi7QjCwv2E9Xdeg2PGSdPg3kkI7V0YNHarEoSKhfjXBa5XVgTnxWnM8PJwDESVtawDKjYQSzDA3();
      MioType0910.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         MioType0105.m$$RTI12Q8mL4a8LokXGSu6YX5fraBiEkfLgBMuWHVUQwFt2OouLqgApeozn6mvW57S0qI3jfkQUu2GmOqRu4LEL1k1ubukqNzud
      );
      MioType0910.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
         MioType0105.m$$RTI12Q8mL4a8LokXGSu6YX5fraBiEkfLgBMuWHVUQwFt2OouLqgApeozn6mvW57S0qI3jfkQUu2GmOqRu4LEL1k1ubukqNzud
      );
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var1, ItemStack var2, String var3, int var4, int var5
   ) {
      ItemStack var7 = var2;
      boolean var6 = var7.getItem() instanceof BlockItem;
      if (var6 != this.m$$GFfwzr50NwfRPT8mFrdNsipSxdvFrXdvStSafkHDwZ8pRJWBgDrJCAZNn2GpTb3EvGa1voOx88km4ywF1YfcL6YI2Sw8ajgoa) {
         MioType0910.m$$cu6i1rWG6Qct7qeAI3Q5diRyXunlw3oPVXDajLwSGQFBq1h3bbQdk2yOsPEPwt85PBxjp2rDnKMBjN44HGBCW0wM2mZ5Qhlvg
            .m$$xAIpKq2CGe0lthao1l5QDgMYrcu1p6oROgELnJf3O7AOrpBVMR436RiXjTSwO6wkb08ZCEEBzGpSB9DuWtzF3vE9WgfhRNyrs();
      }

      this.m$$GFfwzr50NwfRPT8mFrdNsipSxdvFrXdvStSafkHDwZ8pRJWBgDrJCAZNn2GpTb3EvGa1voOx88km4ywF1YfcL6YI2Sw8ajgoa = var6;
      MatrixStack var8 = var1;
      var8.push();
      MioType0235.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var2, var4, var5, 0.0F, false);
      MioType0042 var9 = this.m$$uwAQIKmcqMjM8VF9tTy3DVURno78CjSgLmmYvMjnvjTt9b9CMcFwnNGjP7lKSCqkvkaFL2oxUmIXwT5hrBz4zfAbTJtwXkZRw;
      if (var9.getValue() == MioEnum1089.ANY) {
         MioType0235.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var2, var4, var5);
      }

      ItemStack var10 = var2;
      if (var10.getCount() > 1) {
         MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var1,
               var3,
               var4 + 17
                  - MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
                     .m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(var3),
               var5 + 9,
               Color.white
            );
      }

      MioType0235.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1, var2, var4, var5);
      MatrixStack var11 = var1;
      var11.pop();
   }

   private String m$$QrVwFi97paDED2BXJsOdKyxhs6rxar8H4XwjzCgtVLjpDp5UR7cVyvlzAo9EQEv4GsDZkpts9shTTqtmrvFkmrFXto87uBngN(ItemStack var1, int var2) {
      ItemStack var3 = var1;
      if (var3.getCount() > (((714159046 - (protectionSeed ^ var2) ^ var2 + 31) >>> 13 | (714159046 - (protectionSeed ^ var2) ^ var2 + 31) << 19) ^ 1999097156)
         )
       {
         return recoveredText$7();
      } else {
         ItemStack var4 = var1;
         if (var4.getCount() > ((1119211841 ^ var2 >>> 4) - 593546032 ^ protectionSeed & var2)) {
            String var10000 = recoveredText$8();
            Object[] var10001 = new Object[1];
            ItemStack var5 = var1;
            float var10004 = var5.getCount();
            int var6 = (
                  (((-78576725 ^ protectionSeed + var2) >>> 7 | (-78576725 ^ protectionSeed + var2) << 25) ^ var2) >>> 3
                     | (((-78576725 ^ protectionSeed + var2) >>> 7 | (-78576725 ^ protectionSeed + var2) << 25) ^ var2) << 29
               )
               ^ protectionSeed;
            float var7 = var10004 / Float.intBitsToFloat(var6);
            var10001[0] = var7;
            Object[] var9 = var10001;
            String var8 = var10000;
            return var8.formatted(var9);
         } else {
            ItemStack var10 = var1;
            int var11 = var10.getCount();
            return String.valueOf(var11);
         }
      }
   }

   private boolean isEmpty(int var1) {
      int var4 = ((1337203757 + (protectionSeed - var1) >>> 6 | 1337203757 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
      int var6 = Integer.reverseBytes(var4) ^ protectionSeed;
      InventoryModule var5 = this;
      List var7 = var5.m$$PciGzJA9kPD0pvzAnBcNrK6yehb8DzSZgrd9kJkpscGEvJLRa1iS6F7HHPB7iOV7TsubGtMqie1ZpOGCNqcAubCATzM9KnVoh(var6);
      Iterator var2 = var7.iterator();

      while (true) {
         Iterator var8 = var2;
         if (!var8.hasNext()) {
            return true;
         }

         Iterator var9 = var2;
         ItemStack var3 = (ItemStack)var9.next();
         ItemStack var10 = var3;
         if (!var10.isEmpty()) {
            MioType0042 var11 = this.m$$uwAQIKmcqMjM8VF9tTy3DVURno78CjSgLmmYvMjnvjTt9b9CMcFwnNGjP7lKSCqkvkaFL2oxUmIXwT5hrBz4zfAbTJtwXkZRw;
            MioEnum1089 var10000 = (MioEnum1089)var11.getValue();
            ItemStack var12 = var3;
            Item var10001 = var12.getItem();
            MioType0042 var15 = this.m$$YQqCDx0AbD8qG86xFt4qrYtaIRdQCguOhmAP9ol0I0xMvU3q16FxJQdBYz0qfKXE7TagtW3gYhn0Ssap4bVWylLPdXK0HZIui;
            Item var14 = var10001;
            MioEnum1089 var13 = var10000;
            if (var13.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var14, var15)) {
               return false;
            }
         }
      }
   }

   @Override
   public float[] m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW() {
      MioType0042 var6 = this.m$$uwAQIKmcqMjM8VF9tTy3DVURno78CjSgLmmYvMjnvjTt9b9CMcFwnNGjP7lKSCqkvkaFL2oxUmIXwT5hrBz4zfAbTJtwXkZRw;
      float var10000;
      if (var6.getValue() == MioEnum1089.ANY) {
         int var7 = 1099956224;
         var10000 = 18.0F;
      } else {
         int var8 = 1101004800;
         var10000 = 20.0F;
      }

      float var1 = var10000;
      MioType0042 var9 = this.m$$uwAQIKmcqMjM8VF9tTy3DVURno78CjSgLmmYvMjnvjTt9b9CMcFwnNGjP7lKSCqkvkaFL2oxUmIXwT5hrBz4zfAbTJtwXkZRw;
      if (var9.getValue() != MioEnum1089.ANY) {
         MioType0042 var10 = this.m$$GJxBmAqTOeTXfqs1tlDRpUlFxcW5uMEz8pr9hHGwh5NDNk029jVI20pbMzv86AyewODKcWQnRoQZ2Y9cQqQLDyong1JylTjbU;
         Integer var11 = (Integer)var10.getValue();
         int var2 = var11;
         int var13 = -217418526;
         InventoryModule var12 = this;
         List var14 = var12.m$$PciGzJA9kPD0pvzAnBcNrK6yehb8DzSZgrd9kJkpscGEvJLRa1iS6F7HHPB7iOV7TsubGtMqie1ZpOGCNqcAubCATzM9KnVoh(var13);
         int var3 = var14.size();
         int var17 = var2;
         byte var16 = 1;
         int var15 = var3;
         float var4 = MathHelper.clamp(var15, var16, var17);
         double var18 = (float)var3 / var2;
         double var29 = Math.ceil(var18);
         long var20 = 4607182418800017408L;
         double var24 = 1.0;
         double var22 = var29;
         float var5 = (float)Math.max(var22, var24);
         return new float[]{var1 * var4, var1 * var5};
      } else {
         float[] var28 = new float[2];
         int var26 = 1091567616;
         var28[0] = var1 * 9.0F;
         int var27 = 1077936128;
         var28[1] = var1 * 3.0F;
         return var28;
      }
   }

   private void m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(Consumer var1, int var2) {
      int var5 = (((-1620157302 ^ var2 + 16) + 15 >>> 15 | (-1620157302 ^ var2 + 16) + 15 << 17) ^ protectionSeed) - 16;
      InventoryModule var4 = this;
      List var3 = var4.m$$PciGzJA9kPD0pvzAnBcNrK6yehb8DzSZgrd9kJkpscGEvJLRa1iS6F7HHPB7iOV7TsubGtMqie1ZpOGCNqcAubCATzM9KnVoh(var5);
      List var6 = var3;
      int var8 = var6.size();
      byte var7 = 0;
      IntStream var10000 = IntStream.range(var7, var8);
      IntFunction<InventoryModule.MioType0690> lambdaLocal10 = var1x -> {
         int var3x = var1x;
         List var2x = var3;
         return new InventoryModule.MioType0690((ItemStack)var2x.get(var3x), var1x);
      };
      IntStream var9 = var10000;
      Stream var16 = var9.mapToObj(lambdaLocal10);
      Function<InventoryModule.MioType0690, Boolean> lambdaLocal11 = var0 -> {
         InventoryModule.MioType0690 var1x = var0;
         ItemStack var2x = var1x.a();
         boolean var3x = var2x.getItem() instanceof BlockItem;
         return var3x;
      };
      Comparator var13 = Comparator.comparing(lambdaLocal11);
      Stream var12 = var16;
      Stream var17 = var12.sorted(var13);
      Consumer var15 = var1;
      Stream var14 = var17;
      var14.forEach(var15);
   }

   private List m$$PciGzJA9kPD0pvzAnBcNrK6yehb8DzSZgrd9kJkpscGEvJLRa1iS6F7HHPB7iOV7TsubGtMqie1ZpOGCNqcAubCATzM9KnVoh(int var1) {
      MioType0042 var2 = this.m$$uwAQIKmcqMjM8VF9tTy3DVURno78CjSgLmmYvMjnvjTt9b9CMcFwnNGjP7lKSCqkvkaFL2oxUmIXwT5hrBz4zfAbTJtwXkZRw;
      List var10000;
      if (var2.getValue() == MioEnum1089.ANY) {
         int var4 = ((-1343011432 + (protectionSeed ^ var1) ^ 29) >>> 10 | (-1343011432 + (protectionSeed ^ var1) ^ 29) << 22) - (var1 << 15) ^ 122015;
         InventoryModule var3 = this;
         var10000 = var3.m$$wL1oT63d16HTSmbQoqM9DIoVqkru7xlX8pBLBUwymloYfl0IcgZERUe8T1a5ENaLZc1ysliRaLvc5z8u86G03YgyJ4P5MSF5g(var4);
      } else {
         int var6 = (int)(799389804L ^ var1 >>> 8);
         InventoryModule var5 = this;
         var10000 = var5.m$$gyLTO2Z5u5MKTG42p4WBInpsL4SYoxWTR1nU40R6dKhJGQ2ovn9b9EYMu2Wuf4wwfHMSisP3TxW9vO90vQnCmqGcHDNJTja0A(var6);
      }

      return var10000;
   }

   private List m$$gyLTO2Z5u5MKTG42p4WBInpsL4SYoxWTR1nU40R6dKhJGQ2ovn9b9EYMu2Wuf4wwfHMSisP3TxW9vO90vQnCmqGcHDNJTja0A(int var1) {
      HashMap var2 = new HashMap();
      ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      PlayerInventory var7 = ((PlayerEntity)var6).getInventory();
      Iterator var3 = ((Inventory)var7).iterator();

      while (true) {
         Iterator var8 = var3;
         if (!var8.hasNext()) {
            HashMap var26 = var2;
            Set var27 = var26.entrySet();
            Stream var34 = var27.stream();
            Function<Entry, ItemStack> lambdaLocal29 = var0 -> {
               Entry var1x = var0;
               ItemConvertible var10002x = (ItemConvertible)var1x.getKey();
               Entry var2x = var0;
               Integer var3x = (Integer)var2x.getValue();
               return new ItemStack(var10002x, var3x);
            };
            Stream var28 = var34;
            var34 = var28.map(lambdaLocal29);
            Function<ItemStack, String> lambdaLocal30 = var0 -> {
               ItemStack var1x = var0;
               Item var2x = var1x.getItem();
               return var2x.getTranslationKey();
            };
            Comparator var32 = Comparator.comparing(lambdaLocal30);
            Stream var31 = var34;
            Stream var33 = var31.sorted(var32);
            return var33.toList();
         }

         Iterator var9 = var3;
         ItemStack var4 = (ItemStack)var9.next();
         ItemStack var10 = var4;
         Item var5 = var10.getItem();
         ItemStack var11 = var4;
         if (!var11.isEmpty()) {
            MioType0042 var12 = this.m$$uwAQIKmcqMjM8VF9tTy3DVURno78CjSgLmmYvMjnvjTt9b9CMcFwnNGjP7lKSCqkvkaFL2oxUmIXwT5hrBz4zfAbTJtwXkZRw;
            MioEnum1089 var10000 = (MioEnum1089)var12.getValue();
            MioType0042 var15 = this.m$$YQqCDx0AbD8qG86xFt4qrYtaIRdQCguOhmAP9ol0I0xMvU3q16FxJQdBYz0qfKXE7TagtW3gYhn0Ssap4bVWylLPdXK0HZIui;
            Item var14 = var5;
            MioEnum1089 var13 = var10000;
            if (var13.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var14, var15)) {
               byte var16 = 0;
               Integer var19 = Integer.valueOf(var16);
               Item var18 = var5;
               HashMap var17 = var2;
               Integer var20 = ((java.lang.Integer) (java.lang.Object) (var17.getOrDefault(var18, var19)));
               int var10002 = var20;
               ItemStack var21 = var4;
               int var22 = var10002 + var21.getCount();
               Integer var25 = var22;
               Item var24 = var5;
               HashMap var23 = var2;
               var23.put(var24, var25);
            }
         }
      }
   }

   private List m$$wL1oT63d16HTSmbQoqM9DIoVqkru7xlX8pBLBUwymloYfl0IcgZERUe8T1a5ENaLZc1ysliRaLvc5z8u86G03YgyJ4P5MSF5g(int var1) {
      ArrayList var2 = new ArrayList();
      ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      PlayerInventory var6 = ((PlayerEntity)var5).getInventory();
      DefaultedList var3 = var6.getMainStacks();
      int var4 = 0;

      while (true) {
         DefaultedList var7 = var3;
         if (var4 >= var7.size() - ((((955071132 ^ var1 + 2) + 17 >>> 17 | (955071132 ^ var1 + 2) + 17 << 15) ^ protectionSeed) - 2)) {
            return var2;
         }

         int var9 = var4
            + (
               (
                     (((-937748386 ^ protectionSeed + var1) >>> 7 | (-937748386 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
                        | (((-937748386 ^ protectionSeed + var1) >>> 7 | (-937748386 ^ protectionSeed + var1) << 25) ^ var1) << 29
                  )
                  ^ protectionSeed
            );
         DefaultedList var8 = var3;
         ItemStack var11 = (ItemStack)var8.get(var9);
         ArrayList var10 = var2;
         var10.add(var11);
         var4++;
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u00c5\u00dc\u00d1\u00bdR\u00c3\u00ae19\u0099",
         "R\u00a5o\u0095@\u0016\u0095v\u00b5",
         "cv\u00a5\u00b2",
         "\u0015;\u00a7\u00f0N",
         "`l\u00bc\u0000\u00eb",
         "\u00d9t\u00e99\u00ae\u00a8\u00f4",
         "\u0095\u0098\u00dd\u00e2",
         "\u008e!\u00c7\u00e2.\u00e1\t\u00b4\u00da",
         "\u00af(\u00a0\u00a9\u0096\u0088\u00b4\u0084\u00bc"
      };
      g = var0;
      String[] var1 = new String[9];
      h = var1;
      long[] var2 = new long[]{
         -4844661830830987069L,
         2324351301363571215L,
         8361351038737641964L,
         -2367149338163420907L,
         -8012921891062555958L,
         -7483798675476973835L,
         6558751403621102414L,
         -7893176596673618299L,
         -7104569818068734578L,
         -4666658832371687535L,
         -4173612031664064901L,
         1891359095085881457L,
         -8762171044433249299L,
         -7535999402406886729L,
         2789448736847101209L,
         -5030479441298457941L,
         6679163350816493973L,
         -5139283423098078349L,
         2082391538527886175L,
         -8279604762138684658L,
         -4182063714380236940L,
         -8358638323520691466L,
         -8421641658423526093L,
         -5099612439306420533L,
         -7697973503064888520L,
         -139604648674730286L,
         5476814222031300470L,
         7954566208613956350L,
         -5224010189717962002L,
         6412855100116655431L,
         -7716468900931808689L,
         8403225917092485844L,
         2302999848932328126L,
         2870646744683304177L,
         -362513781634741487L,
         9043906221063299307L,
         8904135809287343234L,
         6660079983778588599L,
         -4505001347979525299L,
         -1039340379682462913L,
         3082116134387820383L,
         -1698714897469615201L,
         -3092253599935898337L,
         1766117146606603480L,
         7822916491919019250L,
         3651062787865583677L,
         -3216024733437341682L,
         -6273950140815933204L,
         -3318452525983995020L,
         -2553476984623507239L,
         7651238408660043142L,
         9191290299258254681L,
         -914769643013464752L,
         2900191055745685953L,
         4228520148438684284L,
         -6399050902936136787L,
         7771626844706968808L,
         -4665929358282252960L,
         6118552012431930052L,
         -6745042626986894390L,
         7375557762221432623L,
         -634181930607900029L,
         -8461594843851974344L,
         -2151164259798511605L,
         7123968912210134481L,
         -3107154721891586887L,
         2628289437150191732L,
         -8911982566111988559L,
         6881673858518812701L,
         15453821541215902L,
         -1826809815616369976L,
         -6014269814605859107L,
         -8620114515116720763L,
         -5100210974755232077L,
         1271211637065489145L,
         5933290826643444755L,
         -3865373856816602874L,
         6896236327167866833L,
         -5884302118430998129L,
         -2532360970966778981L,
         396910465934960036L,
         -6263115882825026278L,
         8576955369694897420L,
         289036175950111358L,
         -8174997957273563607L,
         -819093152277750700L,
         -4717760500464893492L,
         -981058254736989874L,
         -3364766619411173629L,
         -2899289946139045890L,
         -1781617465648829209L,
         -2426786869458700850L,
         -1986266871654477542L,
         3815240951269130939L,
         70217420606697763L,
         -8625652128142860520L,
         -1558231878956997348L,
         -7074036146399644324L,
         -1684618764222390037L,
         -4385537685919144351L,
         -5694461281993556676L,
         8282877656621136477L,
         -1844856180102692146L,
         -6164886615974710254L,
         -5551836111790608787L,
         -5773026832669196581L,
         -4009437022481626664L,
         -3674479393687878618L,
         9019091073419539651L,
         4976891218417020631L,
         -6516273524987812992L,
         -129673998464823342L
      };
      m = var2;
      Integer[] var3 = new Integer[112];
      n = var3;
      long[] var4 = new long[]{
         -2591138376583335858L,
         8312963222116843812L,
         5550455943051791388L,
         2565326503791596793L,
         -9089026816993223221L,
         2211731151572980440L,
         4401375055499008291L,
         1396593351806694974L,
         1894872287112492108L,
         1039187976140734974L,
         1191934804554180151L,
         3694609242227880822L,
         -2629446960609626249L,
         -1401281074023739029L,
         7630216814738226959L,
         2986134616929478232L
      };
      q = var4;
      Long[] var5 = new Long[16];
      r = var5;
      Object[] var6 = new Object[]{
         ">w]\u0019TO \u007fGV6S'b",
         int.class,
         "\u0012L\"q4,\u0019C3>U\"\u0012H7d",
         "\u00012:C*!\n=+\fF\"\u0004?)Cj",
         boolean.class,
         "\"\u000b\"[s\u0006,\u0002eSt\u001da\u0003(\u0012T\u001e\f\u000f\u007fds/\u001c&eWo&'Xdro0;\u000fe\u0003\\\u0000+VEoXX\u0019'd\u000e-$&\u001fOrC\r!$z\u000fq$\u001b6BBC\u0002\r\tCC^&9X\\\\)?(4D}}/\u00008voB&\u001c9O~M\u0000$,\u007f\u007fK\u000f6\u0019>aOM\"J(bR0,49XN\u0007&\u0006gWr\u0000:(Ugw-=:j\u0002\u007f\u001c}*Ogn-!\u001emFm(\f\tAG)\u0000;\u001bV\u0006oX8\rV\u000fM\u0004\u0002-U|*:;Yy_M\u000b*!_OK1\u001e<axy\u0002\u0015\u001dAYK\u001d\u001c\bzE-^\u0001,e{",
         "/yq\u0014FS/yfHJ\\52fVJI2C4\r\u0012\u0003",
         "\u0001SB/>@\u0001SUs2O\u001b\u0018Um2Z\u001ci\u00076j\u001b",
         "mk2X!Ksc(\u0017|Juo%T!msx!Xb",
         "`Qsu\t\"k^b:n ~UbqU",
         "WD\u000bA0 IL\u0011\u000eW!XW\u001cTq'",
         "@1BXIEN8\u0005PN^\u00039H\u0011D\u001b\u00186>^\u0017hT\u0001\u000bBqfF\u001c\bQWp\u001f\u0012\u0006TAeA \u000bmTX},:\u0006Rc_.!MD[I'_xQz\u0015\u0019]tB^|\u0002\u0015Y\u0010\u001c~\u0000YSqF[<8AJ]\u001b>\u001d\u0004x\u001e\u001a\u001e\u0019vurO-\tFufk\u001a.]x",
         "O\u0004c<G-A\r$4@6\f\fiu\u001e\u0015l;9\u000b\u001d#g\u000bt&\u001d{\u0010S%:b8H\u0011\u0019\u001fx-\u0011$\u0005\u0016f2P\u0006>\u001f]+[,\u00012G\u000fx\u0011&$t,\u001a\t}\"\u001a*f\r\u007f\u0000O\u0017V5\u000beo)m\u0002)!hpx2\u0015\u0014v\u0012k9t\u0017g\tmY{6_:O\u000e*\u0018J",
         "yp@*:\u0007gxZeW\u001d~aW9u\u0006|c",
         "2\u001b\"H^\u000f,\u00138\u0007\u0016\u000f6\u0019 @\u001f\u0014v<!G\u0013\u000e1\u0015:",
         "Uh\u007f\u0010}\u0017K`e_\u001e\u0003O",
         "]0wAi.C8m\u000e\u0014>C",
         "55o'Q\u001455x{]\u001b/~xe]\u000e(\u000f,=\n",
         "2-\u0003\u001a4%2-\u0014F8*(f\u0014X8?/\u0017F\u0002o}",
         "; \u001d0WF5)Z8P]x(\u0017yp^\u0015$@\u000fWo\u0005\rZ<Kf>s[\u0019Kp\"$Zhx@2}z\u0004|\u0018\u0000\f[e\td?4p\u0019gM8\u000fEdUd\u0002\u001d})gB\u0014\"|(zf sc7\r\u007f1\u001f{\u0016Yo\u0019\u0013I\u0004ff\u0005\u0012p\u0015i@=\u0007@\u0014oO/2\u0001\nk",
         "*9{h\u0016,!6j'~,/9y",
         float.class,
         "]?kv+\u0004V0z9V\u001cE7sp",
         "i=+^&\u001e\u001c\u001d Q7Q}\u0013+Z3\u000b\t",
         "ws\r<--i{\u0017se-sq\u000f4l63Q\u00143p-pw\t",
         void.class,
         "\n\u001cI{Wn\u0014\u0014S4\no\u0012\u0018^wWR\u000e\tln\u000b~\u0001\u0010",
         "N\u0017S&i,P\u001fIi!,J\u0015Q.(7\n?K3\u0001,J\u0015Q.(7",
         "\u0010k\u0010G\u0015\u001c\u0010k\u0007\u001b\u0019\u0013\n \u0007\u0005\u0019\u0006\rQP\\@B",
         "\u0011\u001eS@_K\f\u000b\u000bb\u001eF\u0014\r",
         "Hg",
         "\u0001-{{\u0019/\u000f$<s\u001e4B%q2\u00002<!gb8\u0003\\\r\fG\u001c**\u0002d >u\u0006|\u0010`$\r\u0016\u0004fx46;9l\"\u0017!\u0016?1c@&\n\f\u001af\u0007&^\n\u0005s\u0015:\u000b2-R\u00016)x>T'y+\u001cl%Dr/\u001agp\u001es\t$\u0016]4t\u001b\u001egP\u001e6/.`\\C",
         long.class,
         "PI(O3EPI?\u0013?JJ\u0002?\r?_MsnRi\u001d",
         "d,q\u0013N\no#`\\-\u0007z%",
         double.class,
         "\u0014\u001f\u001e\u001d(y\u001f\u0010\u000fRBz\u000b\u001c\u0004\u0019",
         "\u0005U$Pu\u0010\u0005U3\fy\u001f\u001f\u001e3\u0012y\n\u0018ocK+K",
         "V\u000b\u007f6T6X\u00028>S-\u0015\u0003u\u007fx\u001aL+47vot\u0003\u0014hQ\u001eT\n\u0000=sa\r)50D\bIY&/\b7Y\u001d9\rt\u001cu\b7\u001c\u007f\u0016yY$1\u007f\u0016c*61\\\nH\u000f\u0005\u001c|\u000e~\u00198cp\u0010j\f:\u001awn\t\t9\r\u000b\u0000O>\u001b7Z?\u000f;f\u0016q<oW\u0014\u0016|",
         "\u000en)\f7*\u0010f3CT>\u0014+\u001a\u0003m-\u001d",
         "PBaSm ^K&[j;\u0013Jk\u001aE\u001f\u000e\u0016\rxl-o\u001f\u0001{4,Sp6Vj|H\u001e;rS,qK-l`#\bO\u0004\b~\u0001SK+F0\u001b~H-L1yvH7Zj$uj\u0001lj:\u0005\u0012>YNz^lxn1\u007fLtxtG?\u0005f \u007fV<eS\"}a{\nKwh\\",
         "\u00037ckz\u001e\u001d?y$2\u001e\u00075ac;\u0005G\u0006go0\u0002\n7ao",
         "'\u0010a\u0017g0g\u0010u\u0019\u0016*\u007f\rS\u001ar6tq4Ms/\"\u001bt\u0012vw\u0019",
         "\u001d)\u0002LeV^>\u0002\u001a\u0019\u0005\u000b9|\u001btU\u0005hA\u0016x\r\u0001ULF \u000eZhAJx\ng",
         "=X\u0010K&\u0012}G\rCI\u0015oG\u001e/p\u0001{^\u0000\u0016r\u001f;Sb",
         "~\f\bDPo{\u000e\u0007x\u0003?|wS\n\u0013:rNQ\u0014S7\u0010LZ\u0001\fkjL\u0005D\u0001S",
         "o`:|GCgpwnv^el\u0001s\nD_w\u0005v\u0011V\u007f\u0010r,\u0013[8z2s\u0016\u0003\u0003}0o\u001a]:bp`\u0015?",
         "ST1\u0002\u0003VW\u000b3_9inL\u000f7XPEWc<\u0004\u0002Tt\u0001\"\u0006bsS:\u001d\\\u0003\u0017t9\u0014H\u0003std\u0006p`[j\u000e[Fbcy7\rD_h\n4ZwVdS\u0011\u001cuAs[\u0003:a@udo,}^j\u000b<\u001cKU\u0016w9;i}D\r\u000f=yP`s._yKJx\u001ef\\RP\u000f \u001aE\\W^^_\u0007^N\u000f4\u001fX[\u00164",
         "x\u0018e\u0014\u000f\u0004sNc\u000bp_8Z! I]HHe\bI\u0004T*\u0005\u0001\u001acs\u000f\u001bU<{s('\u0007\nG+\u0006:4@B^2\u00149\u000fKq\u001295\u001e^,75\u000b\"wN+3T,\u0003}K\u0013\"\u0019~F\u001dg\u0015\u000b^u,7 \u000eQ)\u0004n\u0019@\u0004[Ne5\u001fKVJ\u0006Y5aZK1dI\u0004q\u0012e\u000e\t[tJ^\n\u000bX(Lb\u000f\tW\u0014",
         "?B\t\u001e<T4\u0014\u000f\u0001C\u000f\u007f\u0000j\u0005\"%!n{_ 2\u001f\u0014J\u00101#5fY(9)m]_\u000e)Z\u001f^i<,\u0010?\u001dQ, \u0012(G}#=(\u0017v[W\"1mb\r.\u00032\u0019\u0013S)\u001dU\u000fWO\u0004\f\u0016\u0016US\u0003z8+k}%\u0005\u00138eO\u0004\b#\u000f^w_\u0000\f\rKRnzT6H\t\u0004:\u000b3\u00102\u00008\bo\u0016\u000e\u0005:\u0007S",
         "xj&r'\u001a|t4fW\u0000sh9\u000f0\u0001\u007f3lh(S\"8]h=\n$8:poW/\t",
         "'6XF$|,`^Y['gt:L\u0005=\u00059R\t#+\u0007\u0015/\f\u0011\u0012\t#$Z\u00183;8\u0018\b!2\"\"Svg\u00124:\u0011}4>\u0015\u001c\u0001N\u0017:v\u00059\t0\u001c:&\u0007D\u0012%z\u0015:{%~\u0004#/d8:7#RM;\u001e\u0017!\u001fS!<\u0005;\u0006L\u0015\u00127?S\t&\b-7%6g-/`Y\u000b9)94c\u000fe'/c\tO:\"wX\rS0staSPd=K",
         " nWH\u0012E%lXtI\u0005#o\\\bO\u0003N*Z\u0006L\u0016/jE\u001bDy",
         "\u001bm0Mp{\u0016ahIM)F|WF);F\u00000]4/I92Ct\"+",
         "s\u001f\u001aM}$o\u0017X\b\u001az}[\u0001WvH*\u001dP\b+\u001fp[\u001cVux+B\u0013K\u001a",
         "ema\u000ba\u0017mthK\u0007Hns\nL9Bg4`\ffG?\u000f3\u0007~Na61\u0019>C\u0003",
         "=\u0004c;wml\u0013g2Ihn\fcf\u000ex\u0007S.r/.}Sq7\"\u0016=\u0004c;wml\u0013g2I",
         "j\"P\u0000\f\u0003atV\u001fsX*`\u001a\u00191G^t+5\"bA*4\u0001!b`\u000b\u001b0BMT\":\u0014#G7%&=/Q<%5\nI\rk6\u0012K8tF!.6\u0015_Y%5\u0000/]y4\u00027N\u0007f\u001d$>,|T\u0001U7)EAt,\u00004O9\u0014W7\u0002a8\"0\u0002L\u0000o34p\u0010L}-\u0000\u0015\u000b\u0003:qk",
         "\nv\u0015{&C\fh\u001c)LH\u001d8<\u0002wnud!~\u0002J}r3\u0005\u0007\u0015J{\u0014\"rFQr!*\t\u0015vt\u00166(WJ^%.pMKj8\u0000u`iZ/8%CTPA=*saVN}vMX+D\u0019w\u0014\np\u001a>\u0005\u0015qk\"\u0014|aqD\u000fu\u0005lt-\"\b2iwd!DpBU,Ey.FCx\u007f",
         "\fpE6@l\u0007&C)?7L2\"\u0006n92#\u0018\u001aY3\u0000}\u0017&^/.O'#s(<pB+Bh,U':s4\u0018w\u00069v\u0019\u000f[\u0007}^.\u001dLF;\u0006-\u000bLO\u0019Z\u0017+O<~d._c\u001f\u0019U?'E\u000f\u001fo\u000b:{8-\\\u0000\u001b[\u0019\u001fC\t\u000e`\u0005y\u0000\u0014*\u007f;F\\j\u001bc\u0019}@bY&~zP6X$C$T \f\u001e\u0010#Tc_'N \u0000-`'@#[i\ng\u001f&\u0003RY \u001b\"\u00048\u0019\u007f\u001ez?2\u001cc\u0018)Xi\u0005l\u0005F",
         "{\u0007I3ZEpQO,%\u001al$\u0017;Y\n\u0017PL&A@}\u0010\u0013#\u0019{,Y\u000b%\u001d\u0001,\u0006N(%",
         "\u0016>K\u0007\u0016T\u0013<D;C\u0005\u0004E\u0010\u0005I\fC/PZLTx|[BE\nA~E\u0002Hh",
         "\n[f?\r=JD{7b<\\OR6\u0012 5\u000f$\"\u0004dO\u000f{g\t\\",
         "|#j^6vwulAI-<a8n2sM\u00100`\u0000:[2,Ly\rq2\r~3\u0003o\u0013-J-/!\u0000\u0013w3\rws`\u0011\b-M*3ir\u0013H\u0010,Jv\u0019t01\\\u00060-}\u0015\u00146\u0001l6+n\u0002\u0007,\u0016)Q\u00070~'4L\u0007\nT\u000e\u001dr+\u0006!1\t\u001e*:A\u0017a.)ws$:K'/,2Q\u0017w-tv;W((,M1R4.\u007f*jK;3\u0010",
         "Egxw,c\u001bd,9\u00134Lxv/o&Fn\u0013)-4Q>xvu?J\u0002}#xk\u0014;# ,%+",
         "`4i\u0007ch`<)\u0001Xt0#3X4Fbol\u0001X\u007f84b\u0000a!;`,?",
         "~7B\u001e\u0001\u0014h.RKs\u0001a0Le\u0012\u0019}\nDc\u0014\u0018l2N/\u0016\f|m]S\u000f\u0002{<#H\u0019\u0004<gDPKY7V",
         "8m\u0007\u0017_/>s\u000eE5$/#\u0004MT1ZU=z\n\u007fR`\u0017I{\u0005{n\u000bRN9~b\u0004Rl\u0001=I\u0016ZR\u000b>O7uJ<g6&FG=26,SE e]\u001fAK(hU\u000ef\u007f=oH\u000ed\u000e\u0010hF\u0010eY~~C\u0017Pp\u0007>^4b\b\u0010JP\rP\\9@p\t(\f\u007ffkVBL c3m",
         "b[F|4YfEThDMmH=f.I>\tZ~|\u001458Zk%\u00125_B9x\u0019\u0004_W`~\u0019cG\u0005=u(",
         "N\u0007U\u001diH\u0010\u0003CIS\u0010\u001f\u0014QB?\"MY\t\u0014SH\u0019R\t\u001e*H\u0011\u0012\u000f%",
         "\u000bik!\u0013\u0002R-}3m\u0010QWl$\u0011lXhocWP]j`_",
         "I\t[M31\t\tOCB4\u001e\fJD\u0005$wQ\tL&q\u001d\u0011VI~JI\t[M31\t\tOCB",
         "A+\u000eY\u0000nD)\u0001eA3]=l\\\u00047Kk\u0006\u001c[2\u0013P",
         "K)5(4Z\u0015-#|\u000e\u0002\u001a:1wb0Hwm/\u000e^I#5+d\u001e\u0016&m\u0010",
         "\n\u00137\u0004D_\u0002\n>D\"\u0014\r\u00031z\u001bQ\t\u0015g\u0010[\u000e\fM\\",
         "oA'2\u001bPd\f`\"cV&Pbo\u0018\fj6e,%srE\u007f\r\"tP:O5>~T@un8KS\u0006x\u00168SQ0[)\u0003Uz,S<2\fa9@\u000f[La?$\u000e'kC\u001bg\u0015\u001eLv\u0007|\u000b:~@#G8/B3\u0005Y1\u000fR{\u001fn7\u001dAE6{\u0011RQX&%SZ\ro\u0018$9\u001aRj@\u001f>\u0018Nf\u001e&!XAi|",
         "F&\u0003psmC*@#\t2N0!~N=EH\u001f&j9Y,M`8*'u\u0007\u007fw)I,CieW",
         "C!!#I\u0013P/\u007fu \u0019E9$|L+\u0016zy \u001b|N'/eFLF>&% ",
         "\u0004mN@UnScW\u00117v\u0010a3FEw\u0004\u007f\nD[7\t\u001d\n\rNg\u000f$\b\u0013\u000ejm$A\u0006^lT&_FS\u000e",
         "\u0015Hs<\u0016q\u001e\u00054,nw\\Y\u0017\u001d?y\"H-\u0001\bs\u0010\u0016\"=\u000fo>$\u00128\"h,\u001bw0\u0013(<>\u0012!\"t\b\u001c3\"'Y\u001f02f\u000fn\r's Wm\u001b'z\u0002\u000bW;$\te5nO\b*\u0002\u0004\u007f7.:\u0004>K*\u0010\r6\r@\u000b0,\u0004\u0012I\u001e\u000b0bQT:\u0014\u000e]U\"\t\u0013s'U}L\u001eK8\u0007hK\u000b7!\to\u001au+!\u0013t\u001f\u0012p8\u001cip",
         "O\u000fGlRi\u0011\u000bQ8h1\u001e\u001cC3\u0004\u0003LQ\u001dlhoC\u0019El\u0012o\u001c\\HT",
         "~R\t>\u000b\u001bvBD,:\u0019{F\u0005=}\t\u0012O\u0003-V\u0005+PC\"Yg~R\t>\u000b\u001bvBD,:",
         "X81\u001cjo\u0018:;\u0017\u0006:O \u001d\u001bwU\u001b.'\u001fdl\u00190g\u0012\u0006",
         "/w<:3T5vjdPU)508<g\u007fpmc`0/-5g9_<#k1P",
         "H6K\u001bh\u0016Mh\u0007\u0004\u0001\u001c\\zV\u0012m.\b;\rI9y\b8S\u0011:\u0013HgVI\u0001@\u000fcRNk\u0000Pf\nu8GTb\r\u001fx\u0018Q:6L?\u001cU=\\\f`\u0019\r\u0006",
         "\f Wm\u001ap\u001f.\t;s~\u001b)H<\u000fx\u001dD\r:\u0001{\b%M%\u001csg",
         ")e\u0012ZV~p!\u0004H(u}gtM\u0010}m~JHKud\u001fI^Nnjq\u0010\u001aX|\u0014",
         "\u0018,\"{;}X,6uJ|K3#e1kl<2r1\u0006\u001fs+{ql_,.#J?\u0018(*$ \u007fG-r\u001f",
         "'\u0016pGa$;\u0014'\u0014[.)\u000f\bJ#!-sx\u0010>%\u007f\u00198O;}D",
         "ZZP\u001d>?FR\u0012XYaT\u001eK\u00075S\u0005\\\u0017Yg\u0004T\u0019V\f;=KYY\u0003YiB\u001fG\u0002`v\u0002\u0010H`4\u007fD\u000eIY+?K\u0001+\u0000%y_\rL[<vBb",
         ";Z\rt\r\u0018jM\t}3\tfQ\u0014)Z\u0005__\u00149^c:\u0006\t\"\u000b\u0019:YL/3",
         "\nB\n@8rS\u0006\u001cRFrPB!W-|7XS]/wRV\u000b\u00029\u001cWD\u0011X){\f]\u001eEF",
         "o!fv9Fb->r\u0004\u001es`/)];c\bdtb\u0016.}&y]\u0014\u00036=KC\n3\u000e\u0019W{8\u0014\u0014\u001dUk&.|\u0007UB;\u00134=-U?g\u0016`Mu!>0\u0012FmA\u000e5\u001aO59\u0003wop<\u001a:0cj~\u001eev\u0013pC\u0011\u0003=nrM'\u0002u=oiG\u0013\u0003$\u0014\u007f\u001ca'5hd\u001bo7_-:\u001e;w5me\u001bcL?hy\u001d0+dqv\u0000_",
         "5\u0018\u0016kib<DZj\u0019v)\t7LHxW\u0018\rP\u007freF\u0002lxnKt2iUiYKWad)In2pUu}L\u0013sPXj`\u00127xoxwSq lnwZS|VNt)4Bo:X\nSs~B~\u001aUIJ_@-gzA~`\fUeHk[\u00103&UOD.\f a|L\t5\"\u007f<Ak<t*g\u0018V1xrc%P<`u=_Pc%x\u0005",
         "1?\u0007n4$;v\u0015gM#gj\u0011>7)f`i>u%ynW;.-p\u000fXg#qycR.1x\u0000",
         "\tV0u\u0006\u0016P\u0012&gx\u0003SV*f\u0014x\u0005\u001c82\u0001\u0014\u000fU*;xENJ(u\u0016\u001c\n\\:\u000b",
         "*\\\u0012pSB}R\u000b!1M.P(5}O-E\u0012+M\"z^\u0016&S\u001bx@V+1\u001b1U\u0006-\b\u0019/\u0015\u000bO\bP:E\rv\nNzHo",
         "\u0002\u0006(:q'B\u0004\"1\u001dr\u0015\u001e\u00199y`\u0015b~\"dt\u001a[|<$yx",
         "h`\u0004m`QmlG>\u001a\u0011`h\u0015i\u001aR7k\u001e?p\u0012hnF\u0004#UljAnc\ni2zet\u0015`t@`xV3\u000e",
         "\u0006u&|\u000e\u001b\u001a}d9iE\b1=f\u0005w_wl9R \u00051 g\u0006G^(/zi",
         "i`g+\r/>n~zo\"fl`e4\"|\u0010pp\r3gtez\u00101\u0000",
         "!\u0017r.\nB\u007f\u0014&`5\u0005&\u0016drr\u0015OK'zQ@%\u000bx\u007f\t{!\u0017r.\nB\u007f\u0014&`5",
         "E C\u0017t\u001eP*^\u0015\u0013\u0001S>L\u0002vz\u0012>G\u0015m\u0014KzQ\u0007\u0013",
         "\u0001S<G:l\n\u0005:XE7A\u0011hF\u0001\u000e*\u0007U\n8o(~[xyh\u0015\u0001X}\u00044\u0015FC\u000b\u001e\u0003\nMXk\u001fk\u000b`;\u000f\u001fl\u0001~gu\n\u000bWZyQt8\\pVr8h2@i\u000b:-\u0003}Bl$)5\u0006[G\u001ac\u0013z6\u000f;\u000b\u000bvbN\n9-qAu\u00190\u0004\u0005N7|l\bY<]<3\r\u0001\u0007Y>0Q\u0007;\\<?m"
      };
      w = var6;
      String[] var7 = new String[104];
      var7[1] = "java/lang/Integer";
      var7[4] = "java/lang/Boolean";
      var7[21] = "java/lang/Float";
      var7[25] = "java/lang/Void";
      var7[32] = "java/lang/Long";
      var7[35] = "java/lang/Double";
      x = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Inventory";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Selection";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "Items";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "HideEmpty";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "Rows";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "Background";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "Outline";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return ">10k";
   }

   // $VF: synthetic method
   private static String recoveredText$8() {
      return "%.1fk";
   }

   record MioType0690(ItemStack a, int b) {
   }
}

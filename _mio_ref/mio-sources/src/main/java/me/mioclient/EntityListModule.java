package me.mioclient;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ItemEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.crash.CrashException;

public class EntityListModule extends MioType1768 {
   private final MioType0042 m$$3iVxpyvBHS4z2caclQBwGiQ5A3tNUx8ihpMkOThZpIjSVpqUmxNod0xWyGrFqJhtUT4OWlih7BqxFZQSLLgHSX73furvg6RAK;
   private final MioType0042 m$$aHEOV0wdHYT7tpe4gK1IeNgAKKBRyCprkDzNOIX3ZDBeJqwS6kfH0ReXv61Ypxk1vD29DqW5PxrYw3vpkvsMJlNlIm5x4oaPn;
   private final MioType0042 m$$ICEhGP7kekwfbjeFiV9kr9Gkk3Mo7fQex4PKMTXIbs4a8aUvLJkKX8M4IqCCcEQXmg0RIrd7lucE84YRLPLAgnHDVoR3s1Nyo;
   private final MioType0042 m$$mUiDID5frVj72WFjAxvYrkwyBvC2MXcKkg2zuBivRZYZOIGquEUwGyNj4TrFFmzn6eyaXBo99DHUGzznHttW0t2A0zfRT3alW;
   private final MioType0042 m$$ARDdcpB3Su0vIOTx4kD1zlh5Bw2MTRJRNHtq0R3YuK7M4y3loQ8lLJDtQUROd7TtMXy5H8eRPuEMZlvgjY4XrR20fx3Zb6BT6;
   private final MioType0042 m$$7UjfoAeGij8xZBHJwFBXW9f9D7GzglZCfa2hNQxfwzwyd6WTu7zgOGa9wJXKQWd9BhNKhLUm2e9pIuoHATQJaeWE4HBWLLKQa;
   private final MioType0042 m$$G494IWzCHuXIJYhEn7HkexUciRUM5ol57ADClV0s4iDm4A8UHfpBnpezbC36JNWZLAYfJTLorQYRYVU2AhRDnFbq5ZpE1WFqv;
   private final Map m$$sd6QAS6VV0qUkwheUalz7Yob2ZcEBjVDqHVVTTU0YGf6PVGzWIwrTwjFlNLN9UCZRW5utLR6aULqzhyKwt8KvvM44j0Eh78cQ;
   private final List m$$Zv2YZyeXXETU13Touz83id4fax4vbQs1xXikORFTSpkcsP1WBTuBEye4YfhVz3BMcbFvZ237pN1F2r4pnOIterhBbiJsIWsqC;

   public EntityListModule() {
      super(recoveredText$0());
      MioType1310 var3 = new MioType1310(recoveredText$1(), Registries.ENTITY_TYPE, EntityType.PLAYER);
      EntityListModule var2 = this;
      this.m$$3iVxpyvBHS4z2caclQBwGiQ5A3tNUx8ihpMkOThZpIjSVpqUmxNod0xWyGrFqJhtUT4OWlih7BqxFZQSLLgHSX73furvg6RAK = var2.add(var3);
      MioType1310 var5 = new MioType1310(recoveredText$2(), Registries.ITEM, Items.OBSIDIAN);
      EntityListModule var4 = this;
      this.m$$aHEOV0wdHYT7tpe4gK1IeNgAKKBRyCprkDzNOIX3ZDBeJqwS6kfH0ReXv61Ypxk1vD29DqW5PxrYw3vpkvsMJlNlIm5x4oaPn = var4.add(var5);
      MioType0394 var7 = new MioType0394(recoveredText$3(), MioEnum1089.BLACKLIST);
      EntityListModule var6 = this;
      this.m$$ICEhGP7kekwfbjeFiV9kr9Gkk3Mo7fQex4PKMTXIbs4a8aUvLJkKX8M4IqCCcEQXmg0RIrd7lucE84YRLPLAgnHDVoR3s1Nyo = var6.add(var7);
      MioType0394 var9 = new MioType0394(recoveredText$4(), MioEnum1089.ANY);
      EntityListModule var8 = this;
      this.m$$mUiDID5frVj72WFjAxvYrkwyBvC2MXcKkg2zuBivRZYZOIGquEUwGyNj4TrFFmzn6eyaXBo99DHUGzznHttW0t2A0zfRT3alW = var8.add(var9);
      MioType0394 var11 = new MioType0394(recoveredText$5(), EntityListModule.MioEnum1412.ALPHABET);
      EntityListModule var10 = this;
      this.m$$ARDdcpB3Su0vIOTx4kD1zlh5Bw2MTRJRNHtq0R3YuK7M4y3loQ8lLJDtQUROd7TtMXy5H8eRPuEMZlvgjY4XrR20fx3Zb6BT6 = var10.add(var11);
      String var10004 = recoveredText$6();
      boolean var12 = true;
      MioType1316 var14 = new MioType1316(var10004, var12);
      EntityListModule var13 = this;
      this.m$$7UjfoAeGij8xZBHJwFBXW9f9D7GzglZCfa2hNQxfwzwyd6WTu7zgOGa9wJXKQWd9BhNKhLUm2e9pIuoHATQJaeWE4HBWLLKQa = var13.add(var14);
      var10004 = recoveredText$7();
      boolean var15 = true;
      MioType1316 var17 = new MioType1316(var10004, var15);
      EntityListModule var16 = this;
      this.m$$G494IWzCHuXIJYhEn7HkexUciRUM5ol57ADClV0s4iDm4A8UHfpBnpezbC36JNWZLAYfJTLorQYRYVU2AhRDnFbq5ZpE1WFqv = var16.add(var17);
      this.m$$sd6QAS6VV0qUkwheUalz7Yob2ZcEBjVDqHVVTTU0YGf6PVGzWIwrTwjFlNLN9UCZRW5utLR6aULqzhyKwt8KvvM44j0Eh78cQ = new HashMap();
      this.m$$Zv2YZyeXXETU13Touz83id4fax4vbQs1xXikORFTSpkcsP1WBTuBEye4YfhVz3BMcbFvZ237pN1F2r4pnOIterhBbiJsIWsqC = new ArrayList();
      MioType0042 var10000 = this.m$$mUiDID5frVj72WFjAxvYrkwyBvC2MXcKkg2zuBivRZYZOIGquEUwGyNj4TrFFmzn6eyaXBo99DHUGzznHttW0t2A0zfRT3alW;
      Predicate<MioEnum1089> var10001 = var1x -> {
         MioType0042 var2x = this.m$$ICEhGP7kekwfbjeFiV9kr9Gkk3Mo7fQex4PKMTXIbs4a8aUvLJkKX8M4IqCCcEQXmg0RIrd7lucE84YRLPLAgnHDVoR3s1Nyo;
         MioEnum1089 var10000x = (MioEnum1089)var2x.getValue();
         EntityType var10001x = EntityType.ITEM;
         MioType0042 var3x = this.m$$3iVxpyvBHS4z2caclQBwGiQ5A3tNUx8ihpMkOThZpIjSVpqUmxNod0xWyGrFqJhtUT4OWlih7BqxFZQSLLgHSX73furvg6RAK;
         Collection var6x = (Collection)var3x.getValue();
         EntityType var5x = var10001x;
         MioEnum1089 var4x = var10000x;
         return var4x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5x, var6x);
      };
      int var20 = 462569197;
      Predicate<MioEnum1089> lambdaLocal19 = var10001;
      MioType0042 var18 = var10000;
      var18.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(lambdaLocal19, var20);
      MioType1372 var1 = new MioType1372(this);
      var1.m$$DQ0fwb4lNWo9Y72e8eZ9vUWpNr71VdPX2ordkJj6bvXLuZo4xjtkeu5Et8VNEkrJ1z8kTRUdx1JN7Y2TmK21jutWHCEnoDg2k(1372024558);
      this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      Map var7 = this.m$$sd6QAS6VV0qUkwheUalz7Yob2ZcEBjVDqHVVTTU0YGf6PVGzWIwrTwjFlNLN9UCZRW5utLR6aULqzhyKwt8KvvM44j0Eh78cQ;
      var7.clear();
      ClientWorld var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      Iterable var9 = var8.getEntities();
      Iterator var2 = var9.iterator();

      while (true) {
         Iterator var10 = var2;
         if (!var10.hasNext()) {
            List var41 = this.m$$Zv2YZyeXXETU13Touz83id4fax4vbQs1xXikORFTSpkcsP1WBTuBEye4YfhVz3BMcbFvZ237pN1F2r4pnOIterhBbiJsIWsqC;
            var41.clear();
            List var67 = this.m$$Zv2YZyeXXETU13Touz83id4fax4vbQs1xXikORFTSpkcsP1WBTuBEye4YfhVz3BMcbFvZ237pN1F2r4pnOIterhBbiJsIWsqC;
            Map var42 = this.m$$sd6QAS6VV0qUkwheUalz7Yob2ZcEBjVDqHVVTTU0YGf6PVGzWIwrTwjFlNLN9UCZRW5utLR6aULqzhyKwt8KvvM44j0Eh78cQ;
            Set var43 = var42.entrySet();
            Stream var71 = var43.stream();
            Function<Entry, EntityListModule.MioType1411> lambdaLocal45 = EntityListModule.MioType1411::m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8;
            Stream var44 = var71;
            Stream var46 = var44.map(lambdaLocal45);
            List var48 = var46.toList();
            List var47 = var67;
            var47.addAll(var48);
            MioType0042 var49 = this.m$$ARDdcpB3Su0vIOTx4kD1zlh5Bw2MTRJRNHtq0R3YuK7M4y3loQ8lLJDtQUROd7TtMXy5H8eRPuEMZlvgjY4XrR20fx3Zb6BT6;
            EntityListModule.MioEnum1412 var50 = (EntityListModule.MioEnum1412)var49.getValue();
            switch (var50.ordinal()) {
               case 0:
                  var67 = this.m$$Zv2YZyeXXETU13Touz83id4fax4vbQs1xXikORFTSpkcsP1WBTuBEye4YfhVz3BMcbFvZ237pN1F2r4pnOIterhBbiJsIWsqC;
                  Function<EntityListModule.MioType1411, String> lambdaLocal51 = var0 -> var0.a;
                  Comparator var53 = Comparator.comparing(lambdaLocal51);
                  List var52 = var67;
                  var52.sort(var53);
                  break;
               case 1:
                  var67 = this.m$$Zv2YZyeXXETU13Touz83id4fax4vbQs1xXikORFTSpkcsP1WBTuBEye4YfhVz3BMcbFvZ237pN1F2r4pnOIterhBbiJsIWsqC;
                  Function<EntityListModule.MioType1411, Integer> lambdaLocal54 = var0 -> {
                     int var1x = -var0.b;
                     return var1x;
                  };
                  Comparator var56 = Comparator.comparing(lambdaLocal54);
                  List var55 = var67;
                  var55.sort(var56);
                  break;
               case 2:
                  var67 = this.m$$Zv2YZyeXXETU13Touz83id4fax4vbQs1xXikORFTSpkcsP1WBTuBEye4YfhVz3BMcbFvZ237pN1F2r4pnOIterhBbiJsIWsqC;
                  Function<EntityListModule.MioType1411, Float> lambdaLocal57 = var0 -> {
                     boolean var2x = false;
                     EntityListModule.MioType1411 var1x = var0;
                     float var3x = MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
                        .m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(
                           var1x.m$$G3mXPd4ccrcYOktpxdk3wIgwpe2NAIcY5cJZqoscg4aUH05UIMvSMaNYyJ3b41SDHUZBWXctQxBZXh1IaoYeWYSmXFCO8BWyZ(var2x)
                        );
                     return var3x;
                  };
                  Comparator var59 = Comparator.comparing(lambdaLocal57);
                  List var58 = var67;
                  var58.sort(var59);
            }

            return;
         }

         Iterator var11 = var2;
         Entity var3 = (Entity)var11.next();
         MioType0042 var12 = this.m$$ICEhGP7kekwfbjeFiV9kr9Gkk3Mo7fQex4PKMTXIbs4a8aUvLJkKX8M4IqCCcEQXmg0RIrd7lucE84YRLPLAgnHDVoR3s1Nyo;
         MioEnum1089 var10000 = (MioEnum1089)var12.getValue();
         Entity var13 = var3;
         EntityType var10001 = var13.getType();
         MioType0042 var14 = this.m$$3iVxpyvBHS4z2caclQBwGiQ5A3tNUx8ihpMkOThZpIjSVpqUmxNod0xWyGrFqJhtUT4OWlih7BqxFZQSLLgHSX73furvg6RAK;
         Collection var17 = (Collection)var14.getValue();
         EntityType var16 = var10001;
         MioEnum1089 var15 = var10000;
         if (var15.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var16, var17)) {
            if (var3 instanceof ItemEntity var4) {
               ItemEntity var18 = var4;
               ItemStack var19 = var18.getStack();
               if (var19.isEmpty()) {
                  continue;
               }

               ItemEntity var20 = var4;
               ItemStack var21 = var20.getStack();
               Item var5 = var21.getItem();
               MioType0042 var22 = this.m$$mUiDID5frVj72WFjAxvYrkwyBvC2MXcKkg2zuBivRZYZOIGquEUwGyNj4TrFFmzn6eyaXBo99DHUGzznHttW0t2A0zfRT3alW;
               var10000 = (MioEnum1089)var22.getValue();
               MioType0042 var25 = this.m$$aHEOV0wdHYT7tpe4gK1IeNgAKKBRyCprkDzNOIX3ZDBeJqwS6kfH0ReXv61Ypxk1vD29DqW5PxrYw3vpkvsMJlNlIm5x4oaPn;
               Item var24 = var5;
               MioEnum1089 var23 = var10000;
               if (!var23.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var24, var25)) {
                  continue;
               }
            }

            MioType0042 var26 = this.m$$7UjfoAeGij8xZBHJwFBXW9f9D7GzglZCfa2hNQxfwzwyd6WTu7zgOGa9wJXKQWd9BhNKhLUm2e9pIuoHATQJaeWE4HBWLLKQa;
            Boolean var27 = (Boolean)var26.getValue();
            String var64;
            if (var27) {
               Entity var28 = var3;
               Text var29 = var28.getName();
               var64 = var29.getString();
            } else {
               Entity var30 = var3;
               EntityType var31 = var30.getType();
               Text var32 = var31.getName();
               var64 = var32.getString();
            }

            String var60 = var64;
            if (var3 instanceof ItemEntity var61) {
               ItemEntity var33 = var61;
               ItemStack var34 = var33.getStack();
               Text var35 = var34.getName();
               var60 = var35.getString();
            }

            int var65;
            if (var3 instanceof ItemEntity var6) {
               ItemEntity var36 = var6;
               ItemStack var37 = var36.getStack();
               var65 = var37.getCount();
            } else {
               var65 = 1;
            }

            int var62 = var65;
            Map var66 = this.m$$sd6QAS6VV0qUkwheUalz7Yob2ZcEBjVDqHVVTTU0YGf6PVGzWIwrTwjFlNLN9UCZRW5utLR6aULqzhyKwt8KvvM44j0Eh78cQ;
            BiFunction<String, Integer, Integer> lambdaLocal40 = (var1x, var2x) -> {
               if (var2x == null) {
                  int var3x = var62;
                  return var3x;
               } else {
                  Integer var4x = var2x;
                  int var5x = var4x + var62;
                  return var5x;
               }
            };
            String var39 = var60;
            Map var38 = var66;
            var38.compute(var39, lambdaLocal40);
         }
      }
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MatrixStack var1) {
      int var11 = 2046736569;
      HUDModule var10 = hud;
      float var2 = var10.m$$Y2Ci9YjzHLiOT6xJIHBy2XluTe7Ma1hE7EbTY5VPRjEarhFjtxDO78IdyuculUiLVxSXTXxKRmEZHZpUH8dLF9eSdxHaaNdV0(var11);
      float var3 = this.m$$XGRpdJ4oObUNJZTjDuozDm6tpwTMwMqUX4XO7j4fGq1mJX9hLKASOU6Xp1dyRVhGTup0RSXIBOvyPB8f8A7NnQfFQDkdWQUNB
            .m$$bIh7Z2iw22RIXQNqmDPtFeV5v50AxFxGJ3Udqi7PwsfEQyuctyrHQMdJ5vMbSKYQLH16rJOT6SPQNGle7YjADjD4imCg3WXgq(
               MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
                     .m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt()
                  * var2
            )
         - this.m$$XGRpdJ4oObUNJZTjDuozDm6tpwTMwMqUX4XO7j4fGq1mJX9hLKASOU6Xp1dyRVhGTup0RSXIBOvyPB8f8A7NnQfFQDkdWQUNB
            .m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK();
      var3 /= var2;
      List var12 = this.m$$Zv2YZyeXXETU13Touz83id4fax4vbQs1xXikORFTSpkcsP1WBTuBEye4YfhVz3BMcbFvZ237pN1F2r4pnOIterhBbiJsIWsqC;
      Iterator var4 = var12.iterator();

      while (true) {
         Iterator var13 = var4;
         if (!var13.hasNext()) {
            return;
         }

         Iterator var14 = var4;
         EntityListModule.MioType1411 var5 = (EntityListModule.MioType1411)var14.next();
         Color var6 = this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var3);
         MioType0042 var15 = this.m$$G494IWzCHuXIJYhEn7HkexUciRUM5ol57ADClV0s4iDm4A8UHfpBnpezbC36JNWZLAYfJTLorQYRYVU2AhRDnFbq5ZpE1WFqv;
         Boolean var16 = (Boolean)var15.getValue();
         boolean var18 = var16;
         EntityListModule.MioType1411 var17 = var5;
         String var7 = var17.m$$G3mXPd4ccrcYOktpxdk3wIgwpe2NAIcY5cJZqoscg4aUH05UIMvSMaNYyJ3b41SDHUZBWXctQxBZXh1IaoYeWYSmXFCO8BWyZ(var18);
         float var8 = MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
               .m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(var7)
            * var2;
         float var9 = (
               this.m$$XGRpdJ4oObUNJZTjDuozDm6tpwTMwMqUX4XO7j4fGq1mJX9hLKASOU6Xp1dyRVhGTup0RSXIBOvyPB8f8A7NnQfFQDkdWQUNB
                     .m$$r9FoprATTdFhoi1IbvsnMQPGcfyLECzBFdc7GfVRel3qdhXfvrWSTjointCkUbuTstyJWKhHk3DbPdt7NyubFzf5vi2MlU0pt(var8)
                  - this.m$$XGRpdJ4oObUNJZTjDuozDm6tpwTMwMqUX4XO7j4fGq1mJX9hLKASOU6Xp1dyRVhGTup0RSXIBOvyPB8f8A7NnQfFQDkdWQUNB
                     .m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd()
            )
            / var2;
         MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var7, var9, var3, var6);
         var3 += (
               MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
                     .m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt()
                  + 1
            )
            * this.m$$XGRpdJ4oObUNJZTjDuozDm6tpwTMwMqUX4XO7j4fGq1mJX9hLKASOU6Xp1dyRVhGTup0RSXIBOvyPB8f8A7NnQfFQDkdWQUNB
               .m$$JwLUFDPOuDLoDEOVSuh0r0uOoLAHmHtr5pkA7WxiU9M3B4y4sMBRJyVSpgF4IlyILXsDlBmJaEv64S2mZUmr8yyddZHEZ1UbJ();
      }
   }

   @Override
   public float[] m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW() {
      float var1 = 0.0F;
      float var2 = 0.0F;
      List var6 = this.m$$Zv2YZyeXXETU13Touz83id4fax4vbQs1xXikORFTSpkcsP1WBTuBEye4YfhVz3BMcbFvZ237pN1F2r4pnOIterhBbiJsIWsqC;
      Iterator var3 = var6.iterator();

      while (true) {
         Iterator var7 = var3;
         if (!var7.hasNext()) {
            return new float[]{var2, var1};
         }

         Iterator var8 = var3;
         EntityListModule.MioType1411 var4 = (EntityListModule.MioType1411)var8.next();
         boolean var10 = false;
         EntityListModule.MioType1411 var9 = var4;
         float var5 = MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
            .m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(
               var9.m$$G3mXPd4ccrcYOktpxdk3wIgwpe2NAIcY5cJZqoscg4aUH05UIMvSMaNYyJ3b41SDHUZBWXctQxBZXh1IaoYeWYSmXFCO8BWyZ(var10)
            );
         var1 += MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
               .m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt()
            + 1;
         if (var5 > var2) {
            var2 = var5;
         }
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "EntityList";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Entities";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "Items";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "Selection";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "ItemSelection";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "Sorting";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "CustomNames";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "ColoredCount";
   }

   public enum MioEnum1412 implements MioContract1193 {
      ALPHABET("Alphabet"),
      COUNT("Count"),
      LENGTH("Length");

      private final String m$$jEFbYJ8RCr5TONzP9D56wIPxVEp11C22OIGs2NBP0I8WJdg9aKaBid0EIygmkmWmiKWfjKGi0mjEGCTiEdbbq0oey3bKEpF9X;

      MioEnum1412(String var3) {
         this.m$$jEFbYJ8RCr5TONzP9D56wIPxVEp11C22OIGs2NBP0I8WJdg9aKaBid0EIygmkmWmiKWfjKGi0mjEGCTiEdbbq0oey3bKEpF9X = var3;
      }

      @Override
      public String getName() {
         return this.m$$jEFbYJ8RCr5TONzP9D56wIPxVEp11C22OIGs2NBP0I8WJdg9aKaBid0EIygmkmWmiKWfjKGi0mjEGCTiEdbbq0oey3bKEpF9X;
      }

      // $VF: synthetic method
      private static EntityListModule.MioEnum1412[] m$$wHBSC2Sc7Az5GyGqpkcSsTRXl8xKPZO3NIoyZOUgsngefxLTTtQ8LrOg9a8ZA3ImZBrD5Jecp2AwUhEJU0QxCBMxJDC3jr7ZE() {
         return new EntityListModule.MioEnum1412[]{ALPHABET, COUNT, LENGTH};
      }
   }

   private record MioType1411(String a, int b) {
      static EntityListModule.MioType1411 m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(Entry var0) {
         Entry var1 = var0;
         String var10002 = (String)var1.getKey();
         Entry var2 = var0;
         Integer var3 = (Integer)var2.getValue();
         return new EntityListModule.MioType1411(var10002, var3);
      }

      public String m$$G3mXPd4ccrcYOktpxdk3wIgwpe2NAIcY5cJZqoscg4aUH05UIMvSMaNYyJ3b41SDHUZBWXctQxBZXh1IaoYeWYSmXFCO8BWyZ(boolean var1) {
         if (var1) {
            String var3 = this.a;
            Formatting var2 = Formatting.WHITE;
            String var4 = String.valueOf(var2);
            int var10002 = this.b;
            return new MioType1511()
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10002)
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4)
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3)
               .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$0());
         } else {
            String var10000 = this.a;
            int var10001 = this.b;
            return new MioType1511()
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10001)
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10000)
               .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$1());
         }
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }

      // $VF: synthetic method
      private static String recoveredText$0() {
         return "\u0001\u0001 x\u0001";
      }

      // $VF: synthetic method
      private static String recoveredText$1() {
         return "\u0001 x\u0001";
      }
   }
}

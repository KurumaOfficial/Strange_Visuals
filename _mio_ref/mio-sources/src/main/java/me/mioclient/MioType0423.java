package me.mioclient;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.block.BarrelBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.ChestBlock;
import net.minecraft.block.HopperBlock;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.entity.EntityType;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

final class MioType0423 {
   private static final List m$$jzx5wPQGKl2v8psrOXna0ztqTHsm3ho5pQhPFT7qW76zXWz7WuvBzCmdVrAXql3nWpzXXs7Kepqv5sTa9ccET8RLGenSB9G3c = m$$kNK4u3xG9XM0oCc8VNgCf7S1K3bQToT59QIstnkMfC1fWTol4T6MhGnESpAxwFTcsDtWxLXHqks6lyTt4r3IKvWymYQEH99QY(
      897248526
   );
   private static final List m$$M3Dc77jUGcOks8SAYWXYgs9bwkgFf0stTL8TDSBePfGxZBXBiycXlanXYhOfeFsocuZ42CxSEcjoHxPejrcRmve8BVWVHm04G = m$$SvYCGafw5WDWwOyD7D1773cW1X7jAoxzvFE5UZoxALv5na5YPJmyntJMAG6uvlPdYZd8DJlLNk6iibG5ONw9YNzIvUcA14ozm(
      -1188234718
   );
   private static final List m$$3kQK9s84G232l8iBXsJFRAC7eHJDc4LjXF0lD7n4abzjOrhiZNu7KPSIlyiAJ4eA8kPFUnLJnU5H58vHqntkvagWpzAhKQPpu = m$$NjRjH99Py0NvNSV1AFTMZOGybyOxHxJ0bt3mL910PGv5tlF6rXTcUGd2cROR0AsFg6gdm0lfsfAylCZrEwaqu91DNdHgQWLIv(
      37445229
   );
   private static final Map m$$4so9tcVYL08TzLMmuwIEdNs3PZy2aB0DjgZEKCOGBVIepSVS7DHlTFAF740BgLKJaGE3kU4sdVbQNDRJ1hdgMgB9jxQSOYuV5 = Map.of(
      Registries.BLOCK,
      MioType0423.MioType0424.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(
         m$$jzx5wPQGKl2v8psrOXna0ztqTHsm3ho5pQhPFT7qW76zXWz7WuvBzCmdVrAXql3nWpzXXs7Kepqv5sTa9ccET8RLGenSB9G3c
      ),
      Registries.ITEM,
      MioType0423.MioType0424.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(
         m$$M3Dc77jUGcOks8SAYWXYgs9bwkgFf0stTL8TDSBePfGxZBXBiycXlanXYhOfeFsocuZ42CxSEcjoHxPejrcRmve8BVWVHm04G
      ),
      Registries.ENTITY_TYPE,
      MioType0423.MioType0424.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(
         m$$3kQK9s84G232l8iBXsJFRAC7eHJDc4LjXF0lD7n4abzjOrhiZNu7KPSIlyiAJ4eA8kPFUnLJnU5H58vHqntkvagWpzAhKQPpu
      )
   );
   private static int protectionSeed = 730001617;

   private MioType0423() {
      throw new AssertionError();
   }

   public static MioType0423.MioType0424 m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Registry var0) {
      return ((me.mioclient.MioType0423.MioType0424) (java.lang.Object) (m$$4so9tcVYL08TzLMmuwIEdNs3PZy2aB0DjgZEKCOGBVIepSVS7DHlTFAF740BgLKJaGE3kU4sdVbQNDRJ1hdgMgB9jxQSOYuV5.getOrDefault(
         var0, MioType0423.MioType0424.m$$qrFsGPZETwKKDm34isSO8ncWc0W0fVfQTAvOKePY4IzGk1t9KKo8SaBrvhm2C8qAAIUHkU9V1AJUiYtaosEmmSVKRfF71xTvf()
      )));
   }

   private static List m$$kNK4u3xG9XM0oCc8VNgCf7S1K3bQToT59QIstnkMfC1fWTol4T6MhGnESpAxwFTcsDtWxLXHqks6lyTt4r3IKvWymYQEH99QY(int var0) {
      ArrayList var1 = new ArrayList();
      var1.add(Blocks.OBSIDIAN);
      var1.add(Blocks.ENDER_CHEST);
      var1.add(Blocks.NETHER_PORTAL);
      var1.add(Blocks.END_PORTAL);
      ArrayList var2 = new ArrayList();
      ArrayList var3 = new ArrayList();
      ArrayList var4 = new ArrayList();

      for (Block var6 : Registries.BLOCK) {
         if (var6.getTranslationKey().contains("_ore")) {
            var3.add(var6);
         }

         if (var6 instanceof ShulkerBoxBlock) {
            var2.add(var6);
         }

         if (var6 instanceof ChestBlock || var6 instanceof HopperBlock || var6 instanceof BarrelBlock) {
            var4.add(var6);
         }
      }

      List[] var10000 = new List[(((943215892 ^ var0 + 1) + 20 >>> 20 | (943215892 ^ var0 + 1) + 20 << 12) ^ protectionSeed) - 1];
      var10000[0] = var2;
      var10000[1] = var3;
      var10000[((1098275511 + var0 >>> 5 | 1098275511 + var0 << 27) ^ var0 >>> 8) - protectionSeed] = var4;
      var10000[Integer.reverse(
            ((Integer.reverseBytes(-1093435195) ^ var0 - 37) + 43 << 16 | (Integer.reverseBytes(-1093435195) ^ var0 - 37) + 43 >>> 16) ^ 730001658
         )
         - 37] = var1;
      return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10000);
   }

   private static List m$$SvYCGafw5WDWwOyD7D1773cW1X7jAoxzvFE5UZoxALv5na5YPJmyntJMAG6uvlPdYZd8DJlLNk6iibG5ONw9YNzIvUcA14ozm(int var0) {
      ArrayList var1 = new ArrayList();
      var1.add(Items.ENCHANTED_GOLDEN_APPLE);
      var1.add(Items.GOLDEN_APPLE);
      m$$jzx5wPQGKl2v8psrOXna0ztqTHsm3ho5pQhPFT7qW76zXWz7WuvBzCmdVrAXql3nWpzXXs7Kepqv5sTa9ccET8RLGenSB9G3c.stream()
         .<Item>map(((java.util.function.Function<net.minecraft.block.Block, net.minecraft.item.Item>) (Block::asItem)))
         .filter(((java.util.function.Predicate<net.minecraft.item.Item>) (var0x -> var0x != Items.AIR)))
         .forEach(var1::add);
      return Collections.unmodifiableList(var1);
   }

   private static List m$$NjRjH99Py0NvNSV1AFTMZOGybyOxHxJ0bt3mL910PGv5tlF6rXTcUGd2cROR0AsFg6gdm0lfsfAylCZrEwaqu91DNdHgQWLIv(int var0) {
      return List.of(EntityType.LLAMA, EntityType.MULE, EntityType.DONKEY, EntityType.ITEM_FRAME, EntityType.ITEM, EntityType.ENDER_PEARL);
   }

   @SafeVarargs
   private static List m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(List... var0) {
      ArrayList var1 = new ArrayList();

      for (List var5 : var0) {
         var1.addAll(var5);
      }

      return Collections.unmodifiableList(var1);
   }

   public record MioType0424(List a, Set b) {
      public static MioType0423.MioType0424 m$$qrFsGPZETwKKDm34isSO8ncWc0W0fVfQTAvOKePY4IzGk1t9KKo8SaBrvhm2C8qAAIUHkU9V1AJUiYtaosEmmSVKRfF71xTvf() {
         return m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(Collections.emptyList());
      }

      public static MioType0423.MioType0424 m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(List var0) {
         return new MioType0423.MioType0424(var0, Set.copyOf(var0));
      }

      public boolean m$$tn53MVl2LS6AEj4ZxUds7nAxLeC3Hczip1QY3KWoXeJR8J1XMKHCmNhe5thf5ciZpN62XLFKT9xXqUDMltvIlvkQFFOxHYOIq(Object var1) {
         return this.b.contains(var1);
      }
   }
}

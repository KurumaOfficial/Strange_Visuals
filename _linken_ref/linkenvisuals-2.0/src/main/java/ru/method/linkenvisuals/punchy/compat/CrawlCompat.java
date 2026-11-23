package ru.method.linkenvisuals.punchy.compat;

import net.minecraft.entity.player.PlayerEntity;
import ru.method.linkenvisuals.punchy.platform.Services;

public final class CrawlCompat {
  private static final String MOD_ID = "crawl";
  private static boolean checked;
  private static boolean available;

  private CrawlCompat() {
  }

  public static boolean isAvailable() {
    if (!checked) {
      checked = true;
      available = Services.PLATFORM != null && Services.PLATFORM.isModLoaded("crawl");
    }

    return available;
  }

  public static boolean isCrawling(PlayerEntity player) {
    if (player == null) {
      return false;
    } else {
      String pose = player.getPose().name();
      if ("CRAWLING".equals(pose)) {
        return true;
      } else {
        return !"SWIMMING".equals(pose) ? false : !player.isTouchingWater() && !player.isSubmergedInWater();
      }
    }
  }
}

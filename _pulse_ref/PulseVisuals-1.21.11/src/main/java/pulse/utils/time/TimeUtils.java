package pulse.utils.time;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import lombok.Generated;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class TimeUtils {
   private long a = System.currentTimeMillis();
   private static ZoneId b = ZoneId.of("Europe/Moscow");
   private static DateTimeFormatter c = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

   public boolean a(long delayMillis) {
      return System.currentTimeMillis() - this.a >= delayMillis;
   }

   public long a() {
      return System.currentTimeMillis() - this.a;
   }

   public void b() {
      this.a = System.currentTimeMillis();
   }

   public static long c() {
      return Instant.now().atZone(b).toInstant().toEpochMilli();
   }

   public static ZonedDateTime d() {
      return ZonedDateTime.now(b);
   }

   public static String b(long epochMillis) {
      return Instant.ofEpochMilli(epochMillis).atZone(b).format(c);
   }

   public static String e() {
      return d().format(c);
   }

   public static boolean a(long firstTimestamp, long secondTimestamp, long toleranceMillis) {
      return Math.abs(firstTimestamp - secondTimestamp) <= toleranceMillis;
   }

   public static long a(long firstTimestamp, long secondTimestamp) {
      return Math.abs(firstTimestamp - secondTimestamp);
   }

   public static String f() {
      ZonedDateTime moscowTime = d();
      return String.format("MSK: %s (UTC%s)", moscowTime.format(c), moscowTime.getOffset());
   }

   @Generated
   public void c(long startTimestamp) {
      this.a = startTimestamp;
   }
}

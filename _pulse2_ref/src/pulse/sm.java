package pulse;

import aethereal.NativeMethodLookup;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import lombok.Generated;

public class sm {
   private long a;
   private static ZoneId b;
   private static DateTimeFormatter c;

   public sm() {
      this.compiled$init$5e8b5090$1929();
   }

   public native boolean a(long var1);

   public native long a();

   public native void b();

   public static native ZonedDateTime c();

   @Generated
   public native void b(long var1);

   static {
      NativeMethodLookup.lookup(sm.class, 1799);
      compiled$clinit$5e8b5090();
   }
}

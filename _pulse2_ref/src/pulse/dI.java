package pulse;

import aethereal.NativeMethodLookup;
import java.awt.Color;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public final class dI {
   private static final DateTimeFormatter a;
   private static final DateTimeFormatter b;
   private static final DateTimeFormatter c;

   private static native Locale a();

   public static native LocalDateTime a(long var0);

   public static native String b(long var0);

   public static native String a(LocalDate var0);

   public static native String b(LocalDate var0);

   public static native String c(long var0);

   public static native String d(long var0);

   public static native String e(long var0);

   public static native String f(long var0);

   public static native String a(String var0);

   public static native String b(String var0);

   public static native Color c(String var0);

   public static native String a(String var0, int var1);

   public static native String a(int var0);

   public static native String a(int var0, String var1, String var2, String var3);

   private dI() {
   }

   static {
      NativeMethodLookup.lookup(dI.class, 458);
      compiled$clinit$5e8b4e9b();
   }
}

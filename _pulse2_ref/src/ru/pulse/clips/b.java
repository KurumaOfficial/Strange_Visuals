package ru.pulse.clips;

import aethereal.NativeMethodLookup;
import java.nio.file.Path;
import java.time.format.DateTimeFormatter;

final class b {
   private static final DateTimeFormatter a;

   private b() {
   }

   static native void a(Path var0);

   static native void a(k var0, a var1, Runnable var2);

   static native String a(long var0);

   static native String b(long var0);

   static {
      NativeMethodLookup.lookup(b.class, 186);
      compiled$clinit$2b98a134();
   }
}

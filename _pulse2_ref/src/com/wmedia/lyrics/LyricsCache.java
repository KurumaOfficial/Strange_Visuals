package com.wmedia.lyrics;

import aethereal.NativeMethodLookup;
import java.nio.file.Path;
import java.util.Map;

final class LyricsCache {
   static final Lyrics NOT_FOUND;
   private static final long NOT_FOUND_TTL_MS = 259200000L;
   private static final int MEMORY_ENTRIES = 128;
   private static final int FORMAT = 1;
   private static final int DISK_MAX_FILES = 2000;
   private static final int DISK_KEEP = 1500;
   private final Map<String, Lyrics> memory;
   private volatile Path directory;

   LyricsCache() {
      this.compiled$init$31d01ea7$1966();
   }

   native void setDirectory(Path var1);

   static native String key(String var0, String var1, long var2);

   native Lyrics getMemory(String var1);

   native Lyrics get(String var1);

   native void put(String var1, Lyrics var2);

   native void clearMemory();

   native void prune();

   private static native long modified(Path var0);

   private native Lyrics readDisk(String var1);

   private native void writeDisk(String var1, Lyrics var2);

   private native Path file(String var1);

   private static native String sha1(String var0);

   private static native String lower(String var0);

   static {
      NativeMethodLookup.lookup(LyricsCache.class, 1836);
      compiled$clinit$31d01ea7();
   }
}

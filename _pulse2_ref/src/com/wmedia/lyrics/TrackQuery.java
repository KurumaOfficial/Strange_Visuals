package com.wmedia.lyrics;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

final class TrackQuery {
   final String title;
   final String artist;
   final String album;
   private static final Pattern BRACKETS;
   private static final Pattern JUNK;
   private static final Pattern FEAT;
   private static final Pattern PIPE_TAIL;
   private static final Pattern ARTIST_SPLIT;
   private static final String[] DASHES;

   TrackQuery(String var1, String var2, String var3) {
      this.compiled$init$5963a464$1968(var1, var2, var3);
   }

   static native List<TrackQuery> variants(String var0, String var1, String var2);

   private static native void add(Map<String, TrackQuery> var0, String var1, String var2, String var3);

   static native String cleanTitle(String var0);

   static native String cleanArtist(String var0);

   private static native String stripFeat(String var0);

   private static native String primaryArtist(String var0);

   static native String normalize(String var0);

   static native boolean similar(String var0, String var1);

   private static native String collapse(String var0);

   private static native String safe(String var0);

   @Override
   public native String toString();

   static {
      NativeMethodLookup.lookup(TrackQuery.class, 1838);
      compiled$clinit$5963a464();
   }
}

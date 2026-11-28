package com.wmedia.lyrics;

import aethereal.NativeMethodLookup;
import java.util.List;

public final class Lyrics {
   private final long id;
   private final List<Lyrics.Line> lines;
   private final String plainText;
   private final boolean instrumental;
   private final long durationMs;
   final String syncedSource;

   Lyrics(long var1, String var3, String var4, boolean var5, long var6) {
      this.compiled$init$f26699b$1964(var1, var3, var4, var5, var6);
   }

   public native long getId();

   public native List<Lyrics.Line> getLines();

   public native boolean isSynced();

   public native String getPlainText();

   public native boolean isInstrumental();

   public native long getDurationMs();

   public native int indexAt(long var1);

   public native long lineEndMs(int var1);

   @Override
   public native String toString();

   static {
      NativeMethodLookup.lookup(Lyrics.class, 1834);
   }

   public static final class Line {
      private final long startMs;
      private final String text;

      Line(long var1, String var3) {
         this.compiled$init$3011d17d$1963(var1, var3);
      }

      public native long getStartMs();

      public native String getText();

      public native boolean isBlank();

      @Override
      public native String toString();

      static {
         NativeMethodLookup.lookup(Lyrics.Line.class, 1833);
      }
   }
}

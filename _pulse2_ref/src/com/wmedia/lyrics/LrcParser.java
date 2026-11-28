package com.wmedia.lyrics;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.regex.Pattern;

final class LrcParser {
   private static final Pattern TIME;
   private static final Pattern WORD_TAG;
   private static final Pattern OFFSET;

   private LrcParser() {
   }

   static native List<Lyrics.Line> parse(String var0);

   static native long parseTime(String var0);

   static {
      NativeMethodLookup.lookup(LrcParser.class, 1832);
      compiled$clinit$6bb1ab15();
   }
}

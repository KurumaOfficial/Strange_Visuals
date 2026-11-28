package com.wmedia.lyrics;

import aethereal.NativeMethodLookup;
import java.io.IOException;
import java.net.http.HttpClient;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.List;
import java.util.Map;

final class LrcLib {
   private static final String BASE = "https://lrclib.net/api/";
   private static final double DURATION_TOLERANCE_SEC = 3.0;
   private static final Duration REQUEST_TIMEOUT;
   private static final int MAX_ATTEMPTS = 3;
   private static final long RETRY_DELAY_MS = 600L;
   private static final long MAX_RETRY_DELAY_MS = 3000L;
   private final HttpClient http;
   private final String userAgent;

   LrcLib(HttpClient var1, String var2) {
      this.compiled$init$ebc874f$1961(var1, var2);
   }

   native LrcLib.Record find(String var1, String var2, String var3, long var4) throws IOException;

   private static native LrcLib.Record pick(List<LrcLib.Record> var0, TrackQuery var1, long var2, boolean var4);

   private static native boolean durationMatches(LrcLib.Record var0, long var1);

   private native LrcLib.Record get(TrackQuery var1, boolean var2, long var3) throws IOException;

   private native List<LrcLib.Record> search(TrackQuery var1) throws IOException;

   private native List<LrcLib.Record> searchText(String var1) throws IOException;

   private static native List<LrcLib.Record> records(String var0) throws IOException;

   private native String request(String var1) throws IOException;

   private static native String decode(HttpResponse<byte[]> var0) throws IOException;

   private static native void backoff(int var0, String var1) throws IOException;

   private static native Object parse(String var0) throws IOException;

   private static native String encode(String var0);

   private static native String nonNull(String var0);

   static {
      NativeMethodLookup.lookup(LrcLib.class, 1831);
      compiled$clinit$ebc874f();
   }

   static final class Record {
      long id;
      String track;
      String artist;
      String album;
      double durationSec;
      boolean instrumental;
      String plain;
      String synced;

      Record() {
         this.compiled$init$74f61f66$1960();
      }

      native boolean hasSynced();

      native boolean hasAny();

      native Lyrics toLyrics();

      static native LrcLib.Record from(Map<?, ?> var0);

      static {
         NativeMethodLookup.lookup(LrcLib.Record.class, 1830);
      }
   }
}

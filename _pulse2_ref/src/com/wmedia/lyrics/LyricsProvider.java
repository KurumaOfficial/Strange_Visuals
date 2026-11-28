package com.wmedia.lyrics;

import aethereal.NativeMethodLookup;
import com.wmedia.MediaInfo;
import java.net.http.HttpClient;
import java.nio.file.Path;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;

public final class LyricsProvider {
   public static final String DEFAULT_USER_AGENT = "WMedia/1.3.3";
   private static final LyricsCache CACHE;
   private static final ConcurrentHashMap<String, CompletableFuture<Optional<Lyrics>>> IN_FLIGHT;
   private static final ExecutorService EXECUTOR;
   private static volatile String userAgent;
   private static volatile HttpClient http;

   private LyricsProvider() {
   }

   public static native void setUserAgent(String var0);

   public static native void setCacheDirectory(Path var0);

   public static native CompletableFuture<Optional<Lyrics>> fetch(MediaInfo var0);

   public static native CompletableFuture<Optional<Lyrics>> fetch(String var0, String var1, String var2, long var3);

   public static native void clearMemoryCache();

   private static native Optional<Lyrics> lookup(String var0, String var1, String var2, String var3, long var4);

   private static native Optional<Lyrics> unwrap(Lyrics var0);

   private static native HttpClient client();

   static {
      NativeMethodLookup.lookup(LyricsProvider.class, 1837);
      compiled$clinit$291b08ac();
   }
}

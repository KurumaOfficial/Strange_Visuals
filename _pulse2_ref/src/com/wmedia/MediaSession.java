package com.wmedia;

import aethereal.NativeMethodLookup;

public final class MediaSession {
   private final String appId;
   private final String appName;
   private final String title;
   private final String artist;
   private final boolean playing;
   private final boolean shown;

   MediaSession(String var1, String var2, String var3, String var4, boolean var5, boolean var6) {
      this.compiled$init$60ad4da6$1954(var1, var2, var3, var4, var5, var6);
   }

   public native String getAppId();

   public native String getAppName();

   public native String getTitle();

   public native String getArtist();

   public native boolean isPlaying();

   public native boolean isShown();

   @Override
   public native String toString();

   @Override
   public native boolean equals(Object var1);

   @Override
   public native int hashCode();

   static {
      NativeMethodLookup.lookup(MediaSession.class, 1824);
   }
}

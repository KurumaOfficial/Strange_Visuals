package com.wmedia;

import aethereal.NativeMethodLookup;

public final class MediaInfo {
   private final String title;
   private final String artist;
   private final String album;
   private final String appId;
   private final String appName;
   private final byte[] albumArt;
   private final byte[] appIcon;
   private final boolean playing;
   private final long durationMs;
   private final long positionMs;
   private final int controls;

   MediaInfo(String var1, String var2, String var3, String var4, String var5, byte[] var6, byte[] var7, boolean var8, long var9, long var11, int var13) {
      this.compiled$init$9aef39e$1952(var1, var2, var3, var4, var5, var6, var7, var8, var9, var11, var13);
   }

   public native String getAppId();

   public native String getAppName();

   public native boolean isPlayPauseEnabled();

   public native boolean isNextEnabled();

   public native boolean isPreviousEnabled();

   public native boolean isSeekEnabled();

   public native String getTitle();

   public native String getArtist();

   public native String getAlbum();

   public native byte[] getAlbumArt();

   public native byte[] getAppIcon();

   public native boolean hasAppIcon();

   public native boolean isPlaying();

   public native long getDurationMs();

   public native long getPositionMs();

   public native double getProgress();

   public native boolean hasAlbumArt();

   public native String getFormattedDuration();

   public native String getFormattedPosition();

   private static native String formatTime(long var0);

   @Override
   public native String toString();

   @Override
   public native boolean equals(Object var1);

   @Override
   public native int hashCode();

   static {
      NativeMethodLookup.lookup(MediaInfo.class, 1822);
   }
}

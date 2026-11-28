package com.wmedia;

import aethereal.NativeMethodLookup;
import com.sun.jna.Memory;
import com.sun.jna.ptr.FloatByReference;
import com.sun.jna.ptr.IntByReference;
import com.sun.jna.ptr.LongByReference;
import com.wmedia.internal.WMediaNative;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;

public final class MediaProvider {
   private static final WMediaNative NATIVE;
   private static final AtomicBoolean shutdownCalled;
   private static final int WCHAR_SIZE = 2;
   private static final ReentrantLock mediaLock;
   private static final ReentrantLock audioLock;
   private static final ReentrantLock sessionsLock;
   private static Memory titleBuf;
   private static Memory artistBuf;
   private static Memory albumBuf;
   private static Memory appIdBuf;
   private static Memory appNameBuf;
   private static Memory albumArtBuf;
   private static IntByReference albumArtSize;
   private static Memory appIconBuf;
   private static IntByReference appIconSize;
   private static IntByReference isPlaying;
   private static LongByReference durationMs;
   private static LongByReference positionMs;
   private static IntByReference controls;
   private static Memory sessionsBuf;
   private static IntByReference sessionsManual;
   private static FloatByReference masterPeak;
   private static FloatByReference leftPeak;
   private static FloatByReference rightPeak;
   private static float[] channelPeaks;
   private static IntByReference channelCount;
   private static volatile boolean buffersInitialized;

   private MediaProvider() {
   }

   private static native void ensureBuffersInitialized();

   public static native Optional<MediaInfo> getCurrentMedia();

   public static native long waitForChange(long var0, int var2);

   public static native MediaSessions getSessions();

   public static native boolean selectSession(String var0);

   public static native boolean followSystemSession();

   public static native byte[] getAppIcon(String var0);

   public static native Optional<PlayerVolume> getVolume();

   public static native boolean setVolume(float var0);

   public static native boolean setMuted(boolean var0);

   public static native boolean getSpectrum(float[] var0);

   public static native boolean play();

   public static native boolean pause();

   public static native boolean playPause();

   public static native boolean next();

   public static native boolean previous();

   public static native Optional<AudioLevels> getAudioLevels();

   public static native boolean seek(long var0);

   public static native boolean isAvailable();

   public static native void shutdown();

   private static native String extractWideString(Memory var0, int var1);

   static {
      NativeMethodLookup.lookup(MediaProvider.class, 1823);
      compiled$clinit$26609ce1();
   }
}

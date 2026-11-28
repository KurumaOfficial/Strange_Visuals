package com.wmedia.internal;

import aethereal.NativeMethodLookup;
import com.sun.jna.Library;
import com.sun.jna.Pointer;
import com.sun.jna.WString;
import com.sun.jna.ptr.FloatByReference;
import com.sun.jna.ptr.IntByReference;
import com.sun.jna.ptr.LongByReference;
import java.io.IOException;
import java.nio.file.Path;

public interface WMediaNative extends Library {
   int TITLE_MAX_LEN = 512;
   int ARTIST_MAX_LEN = 512;
   int ALBUM_MAX_LEN = 512;
   int APP_ID_MAX_LEN = 512;
   int APP_NAME_MAX_LEN = 256;
   int SESSIONS_MAX_LEN = 32768;
   int ALBUM_ART_MAX_LEN = 10485760;
   int APP_ICON_MAX_LEN = 1048576;
   int CONTROL_PLAY = 1;
   int CONTROL_PAUSE = 2;
   int CONTROL_PLAY_PAUSE_TOGGLE = 4;
   int CONTROL_NEXT = 8;
   int CONTROL_PREVIOUS = 16;
   int CONTROL_SEEK = 32;
   WMediaNative INSTANCE = WMediaNative.Loader.loadLibrary();

   int MediaProvider_GetCurrentMedia(
      Pointer var1,
      int var2,
      Pointer var3,
      int var4,
      Pointer var5,
      int var6,
      IntByReference var7,
      IntByReference var8,
      LongByReference var9,
      LongByReference var10,
      Pointer var11,
      int var12,
      IntByReference var13,
      Pointer var14,
      int var15,
      Pointer var16,
      int var17,
      Pointer var18,
      int var19,
      IntByReference var20
   );

   int MediaProvider_GetSessions(Pointer var1, int var2, IntByReference var3);

   int MediaProvider_SelectSession(WString var1);

   int MediaProvider_GetAppIcon(WString var1, Pointer var2, int var3);

   long MediaProvider_WaitForChange(long var1, int var3);

   int MediaProvider_GetVolume(FloatByReference var1, IntByReference var2);

   int MediaProvider_SetVolume(float var1);

   int MediaProvider_SetMute(int var1);

   int MediaProvider_GetSpectrum(float[] var1, int var2);

   int MediaProvider_Play();

   int MediaProvider_Pause();

   int MediaProvider_PlayPause();

   int MediaProvider_Next();

   int MediaProvider_Previous();

   int MediaProvider_GetAudioLevels(FloatByReference var1, FloatByReference var2, FloatByReference var3, float[] var4, IntByReference var5);

   int MediaProvider_Seek(long var1);

   void MediaProvider_Shutdown();

   public static class Loader {
      static native WMediaNative loadLibrary();

      private static native Path extractBundled() throws IOException;

      private static native String contentHash(byte[] var0);

      static {
         NativeMethodLookup.lookup(WMediaNative.Loader.class, 1828);
      }
   }
}

package ru.pulse.clips;

import aethereal.NativeMethodLookup;
import com.sun.jna.Library;
import com.sun.jna.Pointer;
import com.sun.jna.WString;

public final class ClipsNative {
   private static final String e = "assets/pulse/native/PulseCapture.dll";
   public static final int a = 1;
   public static final int b = 2;
   public static final int c = 4;
   public static final int d = 8;
   private static volatile ClipsNative.Api f;
   private static volatile boolean g;
   private static volatile boolean h;
   private static String i;

   private ClipsNative() {
   }

   public static native ClipsNative.Api a();

   public static native boolean b();

   public static native String c();

   static native boolean a(ClipsNative.Api var0, int var1, long var2, int var4, long var5);

   static native boolean a(ClipsNative.Api var0, int var1);

   static native String a(char[] var0);

   public static native String d();

   private static native ClipsNative.Api e();

   static {
      NativeMethodLookup.lookup(ClipsNative.class, 198);
   }

   public interface Api extends Library {
      int pc_version();

      long pc_now();

      void pc_set_log(WString var1);

      int pc_last_error(char[] var1, int var2);

      int pc_start(int var1, int var2, int var3, int var4, int var5, int var6, float var7, float var8, long var9, WString var11);

      void pc_stop();

      int pc_frame(Pointer var1, int var2, long var3);

      int pc_frame_post(int var1, Pointer var2, int var3, long var4);

      int pc_frame_pending(int var1);

      void pc_frame_wait();

      void pc_set_buffer(long var1);

      void pc_set_volumes(float var1, float var2);

      int pc_status(long[] var1, char[] var2, int var3);

      int pc_mic_devices(char[] var1, int var2);

      void pc_set_mic_device(WString var1);

      float pc_mic_level(WString var1);

      int pc_save_last(WString var1, long var2);

      int pc_record_begin();

      int pc_record_end(WString var1);

      int pc_job(int var1, long[] var2, char[] var3, int var4);

      int pc_probe(WString var1, long[] var2);

      int pc_thumbnail(WString var1, long var2, int var4, int var5, byte[] var6);

      int pc_remux(WString var1, WString var2, long var3, long var5);

      int pc_clipboard_file(WString var1);

      int pc_player_open(WString var1);

      void pc_player_close(int var1);

      void pc_player_play(int var1, int var2);

      void pc_player_seek(int var1, long var2, int var4);

      void pc_player_speed(int var1, float var2);

      void pc_player_volume(int var1, float var2);

      int pc_player_state(int var1, long[] var2);

      int pc_player_frame(int var1, Pointer var2, int var3, long[] var4);
   }

   private static final class Direct {
      static native int pc_frame_post(int var0, long var1, int var3, long var4);

      static native int pc_frame_pending(int var0);
   }
}

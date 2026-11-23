package me.mioclient;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.Vec3d;

public enum MioEnum1317 implements MioContract1193, MioContract1416 {
   KEEP("Keep"),
   INVERT("Invert"),
   POS("Pos");

   private final String m$$j1oDxSBbvko4gMlD6MrIhYyGJgUjAWpt6xpxMXTzEWSDevInkib1NoikuzvnByT5GW4V9ZM3TBpUBDzUZOKO6caiu2Kbrfstd;

   MioEnum1317(String var3) {
      this.m$$j1oDxSBbvko4gMlD6MrIhYyGJgUjAWpt6xpxMXTzEWSDevInkib1NoikuzvnByT5GW4V9ZM3TBpUBDzUZOKO6caiu2Kbrfstd = var3;
   }

   @Override
   public String getName() {
      return this.m$$j1oDxSBbvko4gMlD6MrIhYyGJgUjAWpt6xpxMXTzEWSDevInkib1NoikuzvnByT5GW4V9ZM3TBpUBDzUZOKO6caiu2Kbrfstd;
   }

   public float m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(Vec3d var1, Vec3d var2) {
      if (this == KEEP) {
         ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         return ((Entity)var4).getYaw();
      }

      Vec3d var6 = var2;
      Vec3d var5 = var1;
      float var3 = MioType0626.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var5, var6)[0];
      if (this == INVERT) {
         var3 += 180.0F;
      }

      return var3;
   }

   // $VF: synthetic method
   private static MioEnum1317[] m$$NyosXzmUPkq0fDs5IijkrQBLArHYmjPl5D0vktVg1wKw9t7q4fbarr3OGLdoNLtQliy7yVecPJrZPMAzyENvUAk1SCyNsr6EB() {
      return new MioEnum1317[]{KEEP, INVERT, POS};
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}

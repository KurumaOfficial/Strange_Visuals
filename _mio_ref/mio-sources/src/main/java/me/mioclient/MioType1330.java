package me.mioclient;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;

public final class MioType1330 extends MioType1362 {
   private static int protectionSeed;

   public MioType1330(Vec3d var1) {
      super(var1, null);
   }

   public static boolean m$$mKQipGVbNY9l5MVidAlDYbkqeZ9b0rOzB9QhAhmInAGLzu45r8kLfOjfjzjTftASYtFu9nfij13KL4FFRcQwi5HiS9pVdXi3y(Object var0) {
      return MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player == null
         ? false
         : var0 instanceof Entity
            && MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.getVehicle() == var0;
   }
}

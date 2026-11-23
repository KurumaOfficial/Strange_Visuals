package me.mioclient;

import java.util.Comparator;
import java.util.function.Function;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public enum MioEnum0512 implements MioContract1193 {
   DISTANCE("Distance", java.util.Comparator.comparing((java.util.function.Function<net.minecraft.entity.Entity, java.lang.Float>) (var0 -> {
         ClientPlayerEntity var2 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         Entity var1 = var0;
         float var3 = var1.distanceTo((Entity)var2);
         return var3;
      }))),
   CROSSHAIR("Crosshair", java.util.Comparator.comparing((java.util.function.Function<net.minecraft.entity.Entity, java.lang.Float>) (var0 -> {
         GameRenderer var1 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
         Camera var2 = var1.getCamera();
         float var10000 = var2.getCameraYaw();
         int var4 = (int)recoveredEnumSeedRead();
         Entity var3 = var0;
         float var6 = MioType0626.m$$duGEGW4aAuF8ELv8D0Xkg2BHz0JW1ntY3F8yNprMUJz95OYYWr8sLAwYhKt5cfS9taEwTcIJjQQWOHBjLfNKjptMaIMSn791o(var3, var4)[0];
         float var5 = var10000;
         float var7 = MathHelper.angleBetween(var5, var6);
         return var7;
      }))),
   HEALTH("Health", java.util.Comparator.comparing((java.util.function.Function<net.minecraft.entity.Entity, java.lang.Float>) (MioType0869::m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs)));

   private final String m$$pxFxgnAYmefN38FGDiI7JyXOXFHcmZyMTAhrQ62IifAyWMFVnt7xlZUyhpeRLtfplwrFsyfFWv1okdrrXWbFH2jss2GBhM1wN;
   private final Comparator m$$AJsqMmsHUdIPgTZDP69ob1dtbi0TgRPM3oCZVISHefHIKhMRVIhv8K41EQ5pcdFVaZRe0mEJJg5vaFTP7zEEpZ8pOI0CUtCnn;
   private static final long a = recoveredEnumSeedValue();

   MioEnum0512(String var3, Comparator var4) {
      this.m$$pxFxgnAYmefN38FGDiI7JyXOXFHcmZyMTAhrQ62IifAyWMFVnt7xlZUyhpeRLtfplwrFsyfFWv1okdrrXWbFH2jss2GBhM1wN = var3;
      this.m$$AJsqMmsHUdIPgTZDP69ob1dtbi0TgRPM3oCZVISHefHIKhMRVIhv8K41EQ5pcdFVaZRe0mEJJg5vaFTP7zEEpZ8pOI0CUtCnn = var4;
   }

   @Override
   public String getName() {
      return this.m$$pxFxgnAYmefN38FGDiI7JyXOXFHcmZyMTAhrQ62IifAyWMFVnt7xlZUyhpeRLtfplwrFsyfFWv1okdrrXWbFH2jss2GBhM1wN;
   }

   public Comparator m$$E3FJPmntuPH4HAbmtV3N98zrR7PpaE5WTaT8nNuSNUve7TccQ2ASeNfpBSy2DXakSnE441eV45VtHQxqJ4zBJE4IzxWaUcPxS() {
      return this.m$$AJsqMmsHUdIPgTZDP69ob1dtbi0TgRPM3oCZVISHefHIKhMRVIhv8K41EQ5pcdFVaZRe0mEJJg5vaFTP7zEEpZ8pOI0CUtCnn;
   }

   // $VF: synthetic method
   private static MioEnum0512[] m$$Rkacne1f0t67szKNAWcLPMay9kiQiTMJQ2QXGXikmmBmxgulOrYgBGMmZy5MoODRMf0rpje20eFO3ccZJ3qzoCM0IbBxLfcOU() {
      return new MioEnum0512[]{DISTANCE, CROSSHAIR, HEALTH};
   }

   

   private static long recoveredEnumSeedRead() { return a; }

   private static long recoveredEnumSeedValue() { return -6283339394115526062L; }
}

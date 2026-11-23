package me.mioclient;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import org.joml.Vector3f;

public class HitboxDesyncModule extends Module {
   private static final double m$$uMLTDL57TmllRGy7ob4qCmsGFi2PM9ukzcPuLrHGT4bUOgoM993YnyP0eIzOWJbBHrDrhflPrFVLiasr39DBwrOLqH683G3Gn = 0.20000996883537;

   public HitboxDesyncModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.EXPLOIT);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world != null) {
         ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         Direction var2 = ((Entity)var7).getHorizontalFacing();
         ClientPlayerEntity var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         Box var3 = ((Entity)var8).getBoundingBox();
         Box var9 = var3;
         Vec3d var4 = var9.getCenter();
         Direction var10 = var2;
         Vec3d var5 = new Vec3d(var10.getUnitVector());
         Vec3d var11 = var4;
         BlockPos var12 = BlockPos.ofFloored((Position)var11);
         Vec3d var10001 = Vec3d.of((Vec3i)var12);
         long var13 = 4602678819172646912L;
         long var15 = 4602678819172646912L;
         double var22 = 0.5;
         double var20 = 0.0;
         double var18 = 0.5;
         Vec3d var17 = var10001;
         var10001 = var17.add(var18, var20, var22);
         long var24 = 4596374138859474279L;
         double var27 = 0.20000996883537;
         Vec3d var26 = var5;
         Vec3d var30 = var26.multiply(var27);
         Vec3d var29 = var10001;
         var10001 = var29.add(var30);
         Direction var33 = var2;
         Vec3d var32 = var10001;
         HitboxDesyncModule var31 = this;
         Vec3d var6 = var31.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var32, var33);
         ClientPlayerEntity var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         double var47;
         if (var6.x == 0.0) {
            ClientPlayerEntity var34 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            var47 = ((Entity)var34).getX();
         } else {
            var47 = var6.x;
         }

         ClientPlayerEntity var35 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         double var10002 = ((Entity)var35).getY();
         double var10003;
         if (var6.z == 0.0) {
            ClientPlayerEntity var36 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            var10003 = ((Entity)var36).getZ();
         } else {
            var10003 = var6.z;
         }

         double var42 = var10003;
         double var40 = var10002;
         double var38 = var47;
         ClientPlayerEntity var37 = var10000;
         ((Entity)var37).setPosition(var38, var40, var42);
         HitboxDesyncModule var44 = this;
         var44.disable();
      }
   }

   private Vec3d m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Vec3d var1, Direction var2) {
      double var10002 = var1.x;
      Direction var3 = var2;
      Vector3f var4 = var3.getUnitVector();
      float var5 = var4.x();
      var10002 *= Math.abs(var5);
      double var10003 = var1.y;
      Direction var6 = var2;
      Vector3f var7 = var6.getUnitVector();
      float var8 = var7.y();
      var10003 *= Math.abs(var8);
      double var10004 = var1.z;
      Direction var9 = var2;
      Vector3f var10 = var9.getUnitVector();
      float var11 = var10.z();
      return new Vec3d(var10002, var10003, var10004 * Math.abs(var11));
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "HitboxDesync";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Crashes chinese crystal auras.";
   }
}

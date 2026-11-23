package me.mioclient;

import java.util.function.Function;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;

public enum MioEnum0113 implements MioContract1193 {
   CLOSEST("Closest", var0 -> {
      ClientPlayerEntity var1 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var10000 = ((Entity)var1).getEyePos();
      BlockPos var2 = var0;
      Vec3d var4 = var2.toCenterPos();
      Vec3d var3 = var10000;
      double var5 = var3.squaredDistanceTo(var4);
      return var5;
   }),
   FURTHEST("Furthest", var0 -> {
      ClientPlayerEntity var1 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var10000 = ((Entity)var1).getEyePos();
      BlockPos var2 = var0;
      Vec3d var4 = var2.toCenterPos();
      Vec3d var3 = var10000;
      double var5 = -var3.squaredDistanceTo(var4);
      return var5;
   }),
   TOP("Top", var0 -> {
      BlockPos var1 = var0;
      double var2 = -((Vec3i)var1).getY();
      return var2;
   }),
   BOTTOM("Bottom", var0 -> {
      BlockPos var1 = var0;
      double var2 = ((Vec3i)var1).getY();
      return var2;
   });

   private final String m$$02egoh8qzlsJahBKORdB8eGIimGIB63pflvDhlj91Ukg2i6BiGvU4lT1Sum2JqQ59cotxYAD0avWVXqTPddUAm4EVoaGTGinS;
   private final Function<BlockPos, Double> m$$op0aXeP7N40om9p4vO2F2vHhxdrtXqwIdGpnPKoX47PHLlJPinvw4sZbtRObisdyNsz7lCa4FBJusg2idHBP9OW62SBMDFN23;

   MioEnum0113(String var3, Function<BlockPos, Double> var4) {
      this.m$$02egoh8qzlsJahBKORdB8eGIimGIB63pflvDhlj91Ukg2i6BiGvU4lT1Sum2JqQ59cotxYAD0avWVXqTPddUAm4EVoaGTGinS = var3;
      this.m$$op0aXeP7N40om9p4vO2F2vHhxdrtXqwIdGpnPKoX47PHLlJPinvw4sZbtRObisdyNsz7lCa4FBJusg2idHBP9OW62SBMDFN23 = var4;
   }

   @Override
   public String getName() {
      return this.m$$02egoh8qzlsJahBKORdB8eGIimGIB63pflvDhlj91Ukg2i6BiGvU4lT1Sum2JqQ59cotxYAD0avWVXqTPddUAm4EVoaGTGinS;
   }

   public double m$$p9GWRGChVaVpm5P6yRGtdlNKDcGtrJpifQ555svBWmWdYTSq8Mp9BqWhGQCZpy0fCBIoXgWD5yPDm3kjJ500p5IZDkwbRrCV2(BlockPos var1) {
      BlockPos var3 = var1;
      Function var2 = this.m$$op0aXeP7N40om9p4vO2F2vHhxdrtXqwIdGpnPKoX47PHLlJPinvw4sZbtRObisdyNsz7lCa4FBJusg2idHBP9OW62SBMDFN23;
      Double var4 = (Double)var2.apply(var3);
      return var4;
   }

   // $VF: synthetic method
   private static MioEnum0113[] m$$W331frcOHwh7mDzVRoGaEVOXxqWgz8rjDHvAphN3px7Te1iixl0OGlXIpT8qkY3mx0Y4JdC9cBzGn27p1UqRngYQ3M4psf1W3() {
      return new MioEnum0113[]{CLOSEST, FURTHEST, TOP, BOTTOM};
   }
}

package me.mioclient;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public record MioType0426(BlockPos a, Direction b, Box c) {
   public Vec3d m$$yUgc7GiJJggoQlsoU5pqhJ5QSa7Vdk6bMRzMZ3p2xEOEU2G87iXKm8QS3HgOBffPprJzucFhu4g5Za2hN4XooAtHNSvFzfmwm(int var1) {
      BlockPos var2 = this.a;
      Vec3d var10000 = var2.toCenterPos();
      double var5 = MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2;
      Direction var4 = this.b;
      Vec3d var3 = var10000;
      return var3.offset(var4, var5);
   }

   public BlockPos m$$Wtgcd8UMKPut6eOC1L8X0f20rWdYbV1hn8iUT6SwgojROcAvsmGRl1GorL7Jiki94C0qf7vkp9LFqY7TZ74ALYkdEX3eO1TLO(int var1) {
      return this.a;
   }

   public Direction m$$3Qk2NqccWCwh5Uu92ID0bLSknybZ8JN9ubDh5dnLTqFLZgXN06Q7L2e4S3YocLjAXsZ2MNGKxtKdjkAlMcH0BsRsUm1FA7DaB(int var1) {
      return this.b;
   }

   public Box m$$g48CdjJPw8qi1rlybIiibhPzN44VAR9wFlXk1AoS0x9o4dQC54Ovzxa3PX8Nxg85rkV14GeBsEg7w7vakDwowrTnpgYMyhwHC(int var1) {
      return this.c;
   }
}

package me.mioclient;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Direction;
import org.jetbrains.annotations.Nullable;

public record MioType0214(PlayerEntity a, MioEnum0813 b, @Nullable Direction c) {
   public PlayerEntity m$$mc7Uh6kVbafhUNN9XcuN2xgHdtbtQoot5IXzgQscNhla84rtq5fqGEWGWcTKVmEBF5QdhQAg0ebKpjJ4XV2il7qd7fBofIg9v(int var1) {
      return this.a;
   }

   public MioEnum0813 m$$J9Anh0XNkdx60fqhbtxzLASsGHAxuPpAbneMGtAtOd2cDpsUV4JDnZsfAWCWeVPRipSwmN6WrSGgsa2T8Xh7T3ddLk473FyYa(int var1) {
      return this.b;
   }

   @Nullable
   public Direction m$$3Qk2NqccWCwh5Uu92ID0bLSknybZ8JN9ubDh5dnLTqFLZgXN06Q7L2e4S3YocLjAXsZ2MNGKxtKdjkAlMcH0BsRsUm1FA7DaB(int var1) {
      return this.c;
   }
}

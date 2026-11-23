package me.mioclient;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public record MioType1551(BlockPos a, Direction b, boolean c) {
   public static MioType1551 m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(
      BlockPos var0, Direction var1, int var2
   ) {
      return new MioType1551(var0, var1, false);
   }

   public static MioType1551 m$$5FS3sZeuZj06XUyLAkQl4IDXl3QmIgpNrTBwsa7ryjgUuGMY0v2edK8MKZeD0JJwB1vLuSAWmLPZglJ2HC09LWFAkAzQVB2S2(BlockPos var0, int var1) {
      return new MioType1551(var0, null, true);
   }

   public BlockPos m$$Wtgcd8UMKPut6eOC1L8X0f20rWdYbV1hn8iUT6SwgojROcAvsmGRl1GorL7Jiki94C0qf7vkp9LFqY7TZ74ALYkdEX3eO1TLO(int var1) {
      return this.a;
   }

   public Direction m$$N7KnZY2fWg238w03wd7WNbXaa4s9OO9qPTnU6cfPi23QMLdWjrLArWvxlQRvVTihfRpdh8UZPWnioWN70af4zkQ29YsG8vw2I(int var1) {
      return this.b;
   }

   public boolean m$$4Mx6hDZLXZwaUJPu1IVHu1IRKplgTcYhNpH201ejyRzkOugpYrBDCqtBvrKhz3xblpRmUClfqXxdqm8gyPCrMWXY69j6Ej76o(int var1) {
      return this.c;
   }
}

package me.mioclient;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;

public record MioType0045(MioType0045.MioEnum0046 a, BlockPos b, Box c, boolean d) {
   public MioType0045.MioEnum0046 m$$6a4b3lnLWY0u40cHZFHl5NELVM1EWHSOUnhhpbzOExpkTrcO5fI5bplnrz8t0hJm9KxiWdBjM9g9HkB3U3B88hLbkJDGk4jEy(int var1) {
      return this.a;
   }

   public BlockPos m$$Wtgcd8UMKPut6eOC1L8X0f20rWdYbV1hn8iUT6SwgojROcAvsmGRl1GorL7Jiki94C0qf7vkp9LFqY7TZ74ALYkdEX3eO1TLO(int var1) {
      return this.b;
   }

   public Box m$$g48CdjJPw8qi1rlybIiibhPzN44VAR9wFlXk1AoS0x9o4dQC54Ovzxa3PX8Nxg85rkV14GeBsEg7w7vakDwowrTnpgYMyhwHC(int var1) {
      return this.c;
   }

   public boolean m$$PRabLOm2MAfZREQnpbM7JhBJGmJAdHEJq5R3bxaH6xDlrbP5ARPVJ1x4C5uTM37rmA2Yc7drzCdegnknl7N4dEpoMiSXsoati(int var1) {
      return this.d;
   }

   public enum MioEnum0046 {
      SAFE,
      UNSAFE;

      // $VF: synthetic method
      private static MioType0045.MioEnum0046[] m$$sYw03VivHKnCKvWQTy2LkKPf5QR0JWxz0DLseqW5U5SW1TlONgSBaItHLYYvMTn8sKF9huZDaS6FOmQnklSTH90XayaysEWQV() {
         return new MioType0045.MioEnum0046[]{SAFE, UNSAFE};
      }
   }
}

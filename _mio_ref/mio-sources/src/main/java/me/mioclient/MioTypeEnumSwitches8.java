package me.mioclient;

import net.minecraft.util.math.Direction.Axis;

class MioTypeEnumSwitches8 {
   static final int[] m$$aXBfwLUjWAUB5wI5tXCXZTjcFWTz77TfNUn5aNgWSlg7mbeEu4b55KYYmntrpHUJHkwJi5TidrLNa3XXOBMLvtZjk1DAzCWDR = new int[Axis.values().length];
   private static int protectionSeed;

   static {
      try {
         m$$aXBfwLUjWAUB5wI5tXCXZTjcFWTz77TfNUn5aNgWSlg7mbeEu4b55KYYmntrpHUJHkwJi5TidrLNa3XXOBMLvtZjk1DAzCWDR[Axis.X.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         m$$aXBfwLUjWAUB5wI5tXCXZTjcFWTz77TfNUn5aNgWSlg7mbeEu4b55KYYmntrpHUJHkwJi5TidrLNa3XXOBMLvtZjk1DAzCWDR[Axis.Y.ordinal()] = (
               (-1370196043 ^ protectionSeed << 7) - (protectionSeed & 65535) >>> 11 | (-1370196043 ^ protectionSeed << 7) - (protectionSeed & 65535) << 21
            )
            ^ protectionSeed >>> 16;
      } catch (NoSuchFieldError var2) {
      }

      try {
         m$$aXBfwLUjWAUB5wI5tXCXZTjcFWTz77TfNUn5aNgWSlg7mbeEu4b55KYYmntrpHUJHkwJi5TidrLNa3XXOBMLvtZjk1DAzCWDR[Axis.Z.ordinal()] = (
               (-200451527 ^ protectionSeed ^ protectionSeed << 1) >>> 3 | (-200451527 ^ protectionSeed ^ protectionSeed << 1) << 29
            )
            ^ protectionSeed
            ^ protectionSeed >>> 1;
      } catch (NoSuchFieldError var1) {
      }
   }
}

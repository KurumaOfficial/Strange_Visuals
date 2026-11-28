package com.wmedia;

import aethereal.NativeMethodLookup;

public final class PlayerVolume {
   private final float volume;
   private final boolean muted;

   PlayerVolume(float var1, boolean var2) {
      this.compiled$init$5eff8cef$1956(var1, var2);
   }

   public native float getVolume();

   public native boolean isMuted();

   @Override
   public native String toString();

   static {
      NativeMethodLookup.lookup(PlayerVolume.class, 1826);
   }
}

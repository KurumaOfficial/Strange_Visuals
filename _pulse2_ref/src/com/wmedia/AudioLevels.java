package com.wmedia;

import aethereal.NativeMethodLookup;

public final class AudioLevels {
   private final float masterPeak;
   private final float leftPeak;
   private final float rightPeak;
   private final float[] channelPeaks;
   private final int channelCount;

   AudioLevels(float var1, float var2, float var3, float[] var4, int var5) {
      this.compiled$init$cdd56d1$1951(var1, var2, var3, var4, var5);
   }

   public native float getMasterPeak();

   public native float getLeftPeak();

   public native float getRightPeak();

   public native float[] getChannelPeaks();

   public native int getChannelCount();

   public native float getChannelPeak(int var1);

   @Override
   public native String toString();

   @Override
   public native boolean equals(Object var1);

   @Override
   public native int hashCode();

   static {
      NativeMethodLookup.lookup(AudioLevels.class, 1821);
   }
}

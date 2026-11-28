package com.wmedia.example;

import aethereal.NativeMethodLookup;
import com.wmedia.AudioLevels;

public class Example {
   public static native void main(String[] var0) throws InterruptedException;

   private static native void printAudioLevels(AudioLevels var0);

   private static native String repeat(char var0, int var1);

   static {
      NativeMethodLookup.lookup(Example.class, 1827);
   }
}

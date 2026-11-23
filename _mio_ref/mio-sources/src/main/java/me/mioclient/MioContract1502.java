package me.mioclient;

import net.minecraft.util.crash.CrashException;

public interface MioContract1502 {
   boolean isToggled();

   default void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(boolean var1) {
      MioContract1502 var2 = this;
      if (var2.isToggled() != var1) {
         MioContract1502 var3 = this;
         var3.m$$4o9Fu4gBowLJhKKWTeJo2GJ4uke6u8omIBSJKgnESYuxNywydEbI5mjFuhiFCVcszRcqOX9ViHQG9mG9ULgtePBPj6LfwAPAq();
      }
   }

   default void m$$4o9Fu4gBowLJhKKWTeJo2GJ4uke6u8omIBSJKgnESYuxNywydEbI5mjFuhiFCVcszRcqOX9ViHQG9mG9ULgtePBPj6LfwAPAq() {
      MioContract1502 var1 = this;
      if (var1.isToggled()) {
         MioContract1502 var2 = this;
         var2.disable();
      } else {
         MioContract1502 var3 = this;
         var3.enable();
      }
   }

   void enable();

   void disable();

   private static CrashException e(CrashException var0) {
      return var0;
   }
}

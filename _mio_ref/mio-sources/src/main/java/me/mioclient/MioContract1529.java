package me.mioclient;

import java.util.Iterator;
import java.util.List;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.WorldChunk;

public interface MioContract1529 {
   long c = -4613566991739221490L;

   void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(WorldChunk var1, ChunkPos var2);

   void m$$zhbSYawxR1cVffGGEYoRQxb9zNs7JfdWkwO5skQ5liXcmWNTCBt20HZjNF00FMKNvygrMnSf1uc1ajiMLrFDMBqu5UQF3J9l1();

   void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1208 var1);

   void m$$n7eJQzT9Tjiv97G8HEqp7XcBFgWcHLhkVRcp5Dvj2LXon24cDvUO1qXi9ynfbfUXb2REr2VGi321Phg88SYx9FgMK2qR5DTdI();

   boolean m$$HyVGf3nMYUvwiuXeuPamad4XDka6e4IOyhm0ptAeNs4nsVbuTRu8JQqfDAIS0IxdzgFaxO9JGL80KqY2poYLQ1zMkex3fUCVB();

   default void onEnable() {
      MioContract1529 var3 = this;
      if (var3.m$$HyVGf3nMYUvwiuXeuPamad4XDka6e4IOyhm0ptAeNs4nsVbuTRu8JQqfDAIS0IxdzgFaxO9JGL80KqY2poYLQ1zMkex3fUCVB()) {
         MioContract1529 var4 = this;
         var4.m$$n7eJQzT9Tjiv97G8HEqp7XcBFgWcHLhkVRcp5Dvj2LXon24cDvUO1qXi9ynfbfUXb2REr2VGi321Phg88SYx9FgMK2qR5DTdI();
         MioContract1529 var5 = this;
         var5.m$$zhbSYawxR1cVffGGEYoRQxb9zNs7JfdWkwO5skQ5liXcmWNTCBt20HZjNF00FMKNvygrMnSf1uc1ajiMLrFDMBqu5UQF3J9l1();
         int var6 = (int)c;
         List var7 = MioType1312.m$$HGkk6kG5ondwUBP6U6mzlW8HZB3qgkSVr2hfAEZzBfebsXqkYBrZ3P9jE1hFfO0sKdzAq81uoHDgD2t3jFyjcbLtbsJfYyiio(var6);
         Iterator var1 = var7.iterator();

         while (true) {
            Iterator var8 = var1;
            if (!var8.hasNext()) {
               return;
            }

            Iterator var9 = var1;
            WorldChunk var2 = (WorldChunk)var9.next();
            WorldChunk var10 = var2;
            ChunkPos var13 = ((Chunk)var10).getPos();
            WorldChunk var12 = var2;
            MioContract1529 var11 = this;
            var11.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var12, var13);
         }
      }
   }

   private static CrashException b(CrashException var0) {
      return var0;
   }
}

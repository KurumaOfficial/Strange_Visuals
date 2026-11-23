package me.mioclient;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.WorldChunk;

public abstract class MioType1662 extends MioType0351 {
   private final Queue m$$yoYSeA8Yob4zpyq0GnQIeWNKQadDZdMPOcGdOFtOZc0qaJDmVAPAa1UKwrad40NrwQpzAc2lSg3FKYFIIq74NeaygLz9URxsl = new ConcurrentLinkedQueue();

   public MioType1662(NewChunksModule var1) {
      super(var1);
   }

   @Override
   public void m$$zhbSYawxR1cVffGGEYoRQxb9zNs7JfdWkwO5skQ5liXcmWNTCBt20HZjNF00FMKNvygrMnSf1uc1ajiMLrFDMBqu5UQF3J9l1() {
      if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world != null) {
         ClientWorld var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         if (var3.getChunkManager() != null) {
            for (int var1 = 0; var1 < 8; var1++) {
               Queue var5 = this.m$$yoYSeA8Yob4zpyq0GnQIeWNKQadDZdMPOcGdOFtOZc0qaJDmVAPAa1UKwrad40NrwQpzAc2lSg3FKYFIIq74NeaygLz9URxsl;
               WorldChunk var2 = (WorldChunk)var5.poll();
               if (var2 == null) {
                  break;
               }

               WorldChunk var6 = var2;
               ChunkPos var9 = ((Chunk)var6).getPos();
               WorldChunk var8 = var2;
               MioType1662 var7 = this;
               var7.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var8, var9);
            }

            return;
         }
      }

      Queue var4 = this.m$$yoYSeA8Yob4zpyq0GnQIeWNKQadDZdMPOcGdOFtOZc0qaJDmVAPAa1UKwrad40NrwQpzAc2lSg3FKYFIIq74NeaygLz9URxsl;
      var4.clear();
   }

   @Override
   public final void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(WorldChunk var1, ChunkPos var2) {
      WorldChunk var4 = var1;
      Queue var3 = this.m$$yoYSeA8Yob4zpyq0GnQIeWNKQadDZdMPOcGdOFtOZc0qaJDmVAPAa1UKwrad40NrwQpzAc2lSg3FKYFIIq74NeaygLz9URxsl;
      var3.add(var4);
   }

   @Override
   public void m$$n7eJQzT9Tjiv97G8HEqp7XcBFgWcHLhkVRcp5Dvj2LXon24cDvUO1qXi9ynfbfUXb2REr2VGi321Phg88SYx9FgMK2qR5DTdI() {
      Queue var1 = this.m$$yoYSeA8Yob4zpyq0GnQIeWNKQadDZdMPOcGdOFtOZc0qaJDmVAPAa1UKwrad40NrwQpzAc2lSg3FKYFIIq74NeaygLz9URxsl;
      var1.clear();
   }

   protected abstract void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(WorldChunk var1, ChunkPos var2);

   private static CrashException c(CrashException var0) {
      return var0;
   }
}

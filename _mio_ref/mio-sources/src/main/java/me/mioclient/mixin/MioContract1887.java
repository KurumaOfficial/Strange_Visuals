package me.mioclient.mixin;

import com.mojang.jtracy.MemoryPool;
import net.minecraft.client.texture.NativeImage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(NativeImage.class)
public interface MioContract1887 {
   @Accessor("sizeBytes")
   long mio$getSize();

   @Accessor("MEMORY_POOL")
   static MemoryPool mio$getPool() {
      return null;
   }

   @Accessor("pointer")
   long mio$getPointer();
}

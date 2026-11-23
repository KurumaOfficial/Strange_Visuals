package me.mioclient.mixin;

import java.util.Map;
import net.minecraft.client.texture.TextureManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(TextureManager.class)
public interface MioContract1938 {
   @Accessor("textures")
   Map getAllTextures();
}

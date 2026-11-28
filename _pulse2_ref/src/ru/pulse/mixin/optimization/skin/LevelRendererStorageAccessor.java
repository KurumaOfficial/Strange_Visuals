package ru.pulse.mixin.optimization.skin;

import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.SubmitNodeStorage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({LevelRenderer.class})
public interface LevelRendererStorageAccessor {
   @Accessor("submitNodeStorage")
   SubmitNodeStorage pulse$submitNodeStorage();
}

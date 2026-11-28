package ru.pulse.mixin.render.access;

import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher.PreparedFrame;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({FeatureRenderDispatcher.class})
public interface FeatureRenderDispatcherAccessor {
   @Accessor("preparedFrame")
   PreparedFrame pulse$preparedFrame();
}

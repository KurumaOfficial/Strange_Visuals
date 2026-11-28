package ru.pulse.mixin.optimization.models;

import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer.Submit;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({ModelFeatureRenderer.class})
public interface ModelCommandRendererInvoker {
   @Invoker("prepareModel")
   <S> void pulse$prepare(Submit<S> var1);
}

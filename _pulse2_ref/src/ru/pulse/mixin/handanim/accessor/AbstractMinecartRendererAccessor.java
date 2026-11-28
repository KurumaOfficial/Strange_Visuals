package ru.pulse.mixin.handanim.accessor;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.block.BlockModelRenderState;
import net.minecraft.client.renderer.entity.AbstractMinecartRenderer;
import net.minecraft.client.renderer.entity.state.MinecartRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({AbstractMinecartRenderer.class})
public interface AbstractMinecartRendererAccessor {
   @Invoker("submitMinecartContents")
   void handanim$submitMinecartContents(MinecartRenderState var1, BlockModelRenderState var2, PoseStack var3, SubmitNodeCollector var4, int var5);
}

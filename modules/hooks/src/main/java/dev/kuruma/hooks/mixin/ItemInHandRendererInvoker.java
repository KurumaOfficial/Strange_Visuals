package dev.kuruma.hooks.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

/** Vanilla's drawing of a map's canvas in the pose it is given (ADR-0388). */
@Mixin(ItemInHandRenderer.class)
public interface ItemInHandRendererInvoker {

    @Invoker("renderMap")
    void kuruma$renderMap(PoseStack pose, SubmitNodeCollector collector, int light, ItemStack stack);
}

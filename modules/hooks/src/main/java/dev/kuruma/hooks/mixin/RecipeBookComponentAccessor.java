package dev.kuruma.hooks.mixin;

import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

/** Where the open recipe book is drawn, for the inventory overlays' solid parts. */
@Mixin(RecipeBookComponent.class)
public interface RecipeBookComponentAccessor {

    @Invoker("getXOrigin")
    int kuruma$xOrigin();

    @Invoker("getYOrigin")
    int kuruma$yOrigin();
}

package dev.kuruma.api.client;

import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;

/**
 * Another picture for a living entity's model, set through {@link OverrideSlots#ENTITY_TEXTURE} (ADR-0474): asked
 * whenever a living entity's render type is chosen; the model, its pose and animation stay the game's.
 */
@FunctionalInterface
public interface EntityTexture {

    /** The picture to draw {@code state} with, or {@code null} to keep the game's. */
    Identifier texture(LivingEntityRenderState state);
}

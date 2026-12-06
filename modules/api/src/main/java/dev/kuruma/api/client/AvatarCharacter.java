package dev.kuruma.api.client;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;

/**
 * A character drawn in place of a player's own model, set through {@link OverrideSlots#AVATAR_CHARACTER} (ADR-0482).
 * For a player it replaces, the game draws neither the body nor the worn armour and cape; the character draws itself
 * (as a worn cosmetic) on the model's parts, which it first moves to its own joints so that the items in the hands
 * follow. Render thread.
 */
public interface AvatarCharacter {

    /**
     * Whether the player of {@code state} is drawn as the character; {@code doll} is set while the cosmetics doll is
     * drawn, where an item only tried on counts as worn. Asked for every player drawn: keep it cheap.
     */
    boolean replaces(AvatarRenderState state, boolean doll);

    /**
     * Moves the parts of the player's model (and its armour and cape models) to the character's joints, after vanilla,
     * the arm pose and the body pose posed it. Only called for a player it replaces.
     */
    void pose(HumanoidRenderState state, HumanoidModel<?> model);
}

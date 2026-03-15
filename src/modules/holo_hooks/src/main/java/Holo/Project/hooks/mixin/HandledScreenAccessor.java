/**
 * Accessor for {@code HandledScreen} protected fields {@code x} and {@code y}.
 *
 * <p>Needed by {@link MixinInventoryScreen} to read the GUI background position.
 * Direct {@code @Shadow} on fields inherited from a parent class fails when Loom
 * cannot generate a refmap entry at build time — the intermediary field name ends up
 * unresolvable in the exact target class at runtime.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.hooks.mixin;

import net.minecraft.client.gui.screen.ingame.HandledScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(HandledScreen.class)
public interface HandledScreenAccessor {

    /** @return {@code HandledScreen.x} — left edge of the GUI background. */
    @Accessor("x")
    int holo$getHandledX();

    /** @return {@code HandledScreen.y} — top edge of the GUI background. */
    @Accessor("y")
    int holo$getHandledY();
}

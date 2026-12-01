package dev.kuruma.hooks.mixin;

import net.minecraft.client.gui.screens.DisconnectedScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.DisconnectionDetails;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/** Where vanilla's lost-connection screen goes back to, and what the server said. */
@Mixin(DisconnectedScreen.class)
public interface DisconnectedScreenAccessor {

    @Accessor("parent")
    Screen kuruma$parent();

    @Accessor("details")
    DisconnectionDetails kuruma$details();
}

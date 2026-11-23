package dev.kuruma.render.menu;

import dev.kuruma.api.client.ClientBranding;
import dev.kuruma.api.gui.GuiThemeContext;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/** A menu whose visible name and screen narration follow the client's current display name. */
public abstract class BrandedMenuScreen extends Screen {

    private final ClientBranding branding;
    private String narratedName;
    private Component narratedTitle;

    protected BrandedMenuScreen(GuiThemeContext context) {
        super(Component.empty());
        branding = context.services().require(ClientBranding.class);
    }

    protected final String clientName() {
        return branding.name();
    }

    @Override
    public final Component getTitle() {
        String name = clientName();
        if (!name.equals(narratedName)) {
            narratedName = name;
            narratedTitle = Component.literal(name);
        }
        return narratedTitle;
    }

    @Override
    public final Component getNarrationMessage() {
        return getTitle();
    }
}

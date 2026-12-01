package dev.kuruma.menu.screens.style5;

import dev.kuruma.api.client.ClientBranding;
import dev.kuruma.api.start.StartScreenContext;
import java.util.List;
import net.minecraft.client.gui.screens.Screen;

/**
 * Style 5's credits list (ADR-0274), in place of vanilla's credits and attribution screen: the
 * client's name first, then the game's own credits, attribution and licence tiles. The reference lists
 * its own authors here; this list names the client through {@link ClientBranding} and leaves the
 * authors of the game to vanilla's own credits.
 */
final class Style5CreditsScreen extends Style5ButtonsScreen {

    private final String client;

    Style5CreditsScreen(StartScreenContext context, Screen vanilla) {
        super(context, vanilla, "startscreen.style5.credits", 1);
        this.client = context.services().require(ClientBranding.class).name();
    }

    @Override
    protected void leading(List<Row> out) {
        out.add(Row.heading(lang.get("startscreen.style5.credits.client")));
        out.add(new Row(client, lang.get("startscreen.style5.credits.version"), true, false, 0, null, List.of()));
        out.add(Row.heading(lang.get("startscreen.style5.credits.game")));
    }
}

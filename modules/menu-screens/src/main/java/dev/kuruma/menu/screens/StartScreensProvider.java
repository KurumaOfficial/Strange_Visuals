package dev.kuruma.menu.screens;

import dev.kuruma.api.start.StartScreenStyle;
import dev.kuruma.api.start.StartScreenStyleProvider;
import dev.kuruma.menu.screens.style2.Style2StartScreens;
import dev.kuruma.menu.screens.style5.Style5StartScreens;
import dev.kuruma.menu.screens.style6.Style6StartScreens;
import dev.kuruma.menu.screens.style7.Style7StartScreens;
import dev.kuruma.menu.screens.style8.Style8StartScreens;
import dev.kuruma.menu.screens.style8.Style8VanillaStartScreens;
import java.util.List;

/** Registers the start screen styles of this module (ADR-0170). */
public final class StartScreensProvider implements StartScreenStyleProvider {

    @Override
    public List<StartScreenStyle> provideStyles() {
        return List.of(new Style2StartScreens(), new Style5StartScreens(), new Style6StartScreens(), new Style7StartScreens(),
            new Style8StartScreens(), new Style8VanillaStartScreens());
    }
}

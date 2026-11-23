package dev.kuruma.hud.soup;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.DesignPreset;
import dev.kuruma.api.client.Palette;
import dev.kuruma.api.hud.HudStyle;
import dev.kuruma.api.hud.HudStyleProvider;
import dev.kuruma.api.service.ServiceRegistry;
import java.util.List;

/** Contributes the SOUP and Linken card HUD layouts. */
public final class SoupHudProvider implements HudStyleProvider {

    @Override
    public List<HudStyle> provideStyles(ServiceRegistry services) {
        ClientTheme theme = services.require(ClientTheme.class);
        return List.of(new SoupHudStyle(theme, SoupHudStyle.Layout.SOUP),
            new SoupHudStyle(new LinkenTheme(theme), SoupHudStyle.Layout.LINKEN));
    }

    private record LinkenTheme(ClientTheme source) implements ClientTheme {
        @Override
        public int accent(int offset) {
            return source.accent(offset);
        }

        @Override
        public Palette palette() {
            return source.palette();
        }

        @Override
        public LinkenHudVariant linkenHudVariant() {
            return source.linkenHudVariant();
        }

        @Override
        public LinkenHudShape linkenHudShape() {
            return source.linkenHudShape();
        }

        @Override
        public DesignPreset hudDesign() {
            DesignPreset selected = source.hudDesign();
            return selected == DesignPreset.NATIVE ? DesignPreset.LINKEN : selected;
        }
    }
}

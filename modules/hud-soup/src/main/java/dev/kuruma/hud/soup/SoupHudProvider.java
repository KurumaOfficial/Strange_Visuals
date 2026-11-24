package dev.kuruma.hud.soup;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.DesignPreset;
import dev.kuruma.api.client.Palette;
import dev.kuruma.api.client.PanelTheme;
import dev.kuruma.api.hud.HudStyle;
import dev.kuruma.api.hud.HudStyleProvider;
import dev.kuruma.api.service.ServiceRegistry;
import java.util.List;

/** Contributes the SOUP, Linken, Pulse and Rain card HUD layouts. */
public final class SoupHudProvider implements HudStyleProvider {

    @Override
    public List<HudStyle> provideStyles(ServiceRegistry services) {
        ClientTheme theme = services.require(ClientTheme.class);
        return List.of(new SoupHudStyle(theme, SoupHudStyle.Layout.SOUP),
            new SoupHudStyle(new LinkenTheme(theme), SoupHudStyle.Layout.LINKEN),
            new SoupHudStyle(new NativeDesign(theme, DesignPreset.PULSE), SoupHudStyle.Layout.PULSE),
            new SoupHudStyle(new NativeDesign(theme, DesignPreset.RAIN), SoupHudStyle.Layout.RAIN));
    }

    /** The theme with {@code native} as the design when the user keeps the layout's own. */
    private record NativeDesign(ClientTheme source, DesignPreset nativeDesign) implements ClientTheme {
        @Override
        public int accent(int offset) {
            return source.accent(offset);
        }

        @Override
        public Palette palette() {
            return source.palette();
        }

        @Override
        public DesignPreset hudDesign() {
            DesignPreset selected = source.hudDesign();
            return selected == DesignPreset.NATIVE ? nativeDesign : selected;
        }

        @Override
        public DesignPreset guiDesign() {
            return source.guiDesign();
        }

        @Override
        public MenuBlur menuBlur() {
            return source.menuBlur();
        }

        @Override
        public boolean inventoryBlur() {
            return source.inventoryBlur();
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
        public PanelTheme panel() {
            return source.panel();
        }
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

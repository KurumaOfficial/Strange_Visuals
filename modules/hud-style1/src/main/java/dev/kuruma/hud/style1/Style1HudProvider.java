package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.DesignPreset;
import dev.kuruma.api.client.Palette;
import dev.kuruma.api.client.PanelTheme;
import dev.kuruma.api.hud.HudStyle;
import dev.kuruma.api.hud.HudStyleProvider;
import dev.kuruma.api.service.ServiceRegistry;
import java.util.List;

/** Contributes the style 1, style 5, style 6, style 7 and style 9 card HUD layouts. */
public final class Style1HudProvider implements HudStyleProvider {

    @Override
    public List<HudStyle> provideStyles(ServiceRegistry services) {
        ClientTheme theme = services.require(ClientTheme.class);
        return List.of(new Style1HudStyle(theme, Style1HudStyle.Layout.STYLE1),
            new Style1HudStyle(new Style5Theme(theme), Style1HudStyle.Layout.STYLE5),
            new Style1HudStyle(new NativeDesign(theme, DesignPreset.STYLE6), Style1HudStyle.Layout.STYLE6),
            new Style1HudStyle(new NativeDesign(theme, DesignPreset.STYLE7), Style1HudStyle.Layout.STYLE7),
            new Style1HudStyle(new NativeDesign(theme, DesignPreset.STYLE9), Style1HudStyle.Layout.STYLE9));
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
        public int style7Color() {
            return source.style7Color();
        }

        @Override
        public int style7GlowLevel() {
            return source.style7GlowLevel();
        }

        @Override
        public dev.kuruma.api.client.Style9Colors style9Colors() {
            return source.style9Colors();
        }

        @Override
        public dev.kuruma.api.client.Style9HudColor style9HudColor() {
            return source.style9HudColor();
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
        public UnitScale unitScale() {
            return source.unitScale();
        }

        @Override
        public Style5HudVariant style5HudVariant() {
            return source.style5HudVariant();
        }

        @Override
        public Style5HudShape style5HudShape() {
            return source.style5HudShape();
        }

        @Override
        public float style5MenuScale() {
            return source.style5MenuScale();
        }

        @Override
        public float style5HudScale() {
            return source.style5HudScale();
        }

        @Override
        public float style5MenuOpacity() {
            return source.style5MenuOpacity();
        }

        @Override
        public boolean style5CustomScoreboard() {
            return source.style5CustomScoreboard();
        }

        @Override
        public float style5ScoreboardRadius() {
            return source.style5ScoreboardRadius();
        }

        @Override
        public int style5ScoreboardBackground() {
            return source.style5ScoreboardBackground();
        }

        @Override
        public boolean style5CustomTab() {
            return source.style5CustomTab();
        }

        @Override
        public int style5TabColor() {
            return source.style5TabColor();
        }

        @Override
        public PanelTheme panel() {
            return source.panel();
        }
    }

    private record Style5Theme(ClientTheme source) implements ClientTheme {
        @Override
        public int accent(int offset) {
            return source.accent(offset);
        }

        @Override
        public Palette palette() {
            return source.palette();
        }

        @Override
        public int style7Color() {
            return source.style7Color();
        }

        @Override
        public int style7GlowLevel() {
            return source.style7GlowLevel();
        }

        @Override
        public dev.kuruma.api.client.Style9Colors style9Colors() {
            return source.style9Colors();
        }

        @Override
        public dev.kuruma.api.client.Style9HudColor style9HudColor() {
            return source.style9HudColor();
        }

        @Override
        public Style5HudVariant style5HudVariant() {
            return source.style5HudVariant();
        }

        @Override
        public Style5HudShape style5HudShape() {
            return source.style5HudShape();
        }

        @Override
        public float style5MenuScale() {
            return source.style5MenuScale();
        }

        @Override
        public float style5HudScale() {
            return source.style5HudScale();
        }

        @Override
        public float style5MenuOpacity() {
            return source.style5MenuOpacity();
        }

        @Override
        public boolean style5CustomScoreboard() {
            return source.style5CustomScoreboard();
        }

        @Override
        public float style5ScoreboardRadius() {
            return source.style5ScoreboardRadius();
        }

        @Override
        public int style5ScoreboardBackground() {
            return source.style5ScoreboardBackground();
        }

        @Override
        public boolean style5CustomTab() {
            return source.style5CustomTab();
        }

        @Override
        public int style5TabColor() {
            return source.style5TabColor();
        }

        @Override
        public DesignPreset hudDesign() {
            DesignPreset selected = source.hudDesign();
            return selected == DesignPreset.NATIVE ? DesignPreset.STYLE5 : selected;
        }
    }
}

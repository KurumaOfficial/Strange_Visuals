package dev.kuruma.core.client;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.DesignPreset;
import dev.kuruma.api.client.Palette;
import dev.kuruma.api.client.Themes;
import java.util.Objects;

/** The client's theme: whatever a theme feature put into effect, otherwise {@link DefaultTheme}. */
public final class ThemeHost implements ClientTheme, Themes {

    private final ClientTheme fallback = new DefaultTheme();
    private volatile ClientTheme current = fallback;

    @Override
    public void use(ClientTheme theme) {
        current = Objects.requireNonNull(theme, "theme");
    }

    @Override
    public void release(ClientTheme theme) {
        if (current == theme) {
            current = fallback;
        }
    }

    @Override
    public MenuBlur menuBlur() {
        return current.menuBlur();
    }

    @Override
    public MenuClose menuClose() {
        return current.menuClose();
    }

    @Override
    public MenuGhost menuGhost() {
        return current.menuGhost();
    }

    @Override
    public int cornerLevel() {
        return current.cornerLevel();
    }

    @Override
    public boolean tintsPanel(TintedPanel panel) {
        return current.tintsPanel(panel);
    }

    @Override
    public boolean inventoryBlur() {
        return current.inventoryBlur();
    }

    @Override
    public UnitScale unitScale() {
        return current.unitScale();
    }

    @Override
    public int accent(int offset) {
        return current.accent(offset);
    }

    @Override
    public Palette palette() {
        return current.palette();
    }

    @Override
    public DesignPreset guiDesign() {
        return current.guiDesign();
    }

    @Override
    public DesignPreset hudDesign() {
        return current.hudDesign();
    }

    @Override
    public int style7Color() {
        return current.style7Color();
    }

    @Override
    public int style7GlowLevel() {
        return current.style7GlowLevel();
    }

    @Override
    public dev.kuruma.api.client.Style9Colors style9Colors() {
        return current.style9Colors();
    }

    @Override
    public dev.kuruma.api.client.Style9HudColor style9HudColor() {
        return current.style9HudColor();
    }

    @Override
    public dev.kuruma.api.client.Style9Sounds style9Sounds() {
        return current.style9Sounds();
    }

    @Override
    public Style5HudVariant style5HudVariant() {
        return current.style5HudVariant();
    }

    @Override
    public Style5HudShape style5HudShape() {
        return current.style5HudShape();
    }

    @Override
    public dev.kuruma.api.client.PanelTheme panel() {
        return current.panel();
    }

    @Override
    public java.util.List<Choice> choices() {
        return current.choices();
    }

    @Override
    public String chosen() {
        return current.chosen();
    }

    @Override
    public void choose(String id) {
        current.choose(id);
    }
}

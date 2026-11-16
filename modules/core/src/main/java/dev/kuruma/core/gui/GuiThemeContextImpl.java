package dev.kuruma.core.gui;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.gui.GuiThemeContext;
import dev.kuruma.api.gui.GuiThemeRegistry;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.style.StyleService;
import java.util.Objects;
import net.minecraft.client.Minecraft;

/** The context handed to a GUI theme when it builds a screen; window values are read lazily. */
public final class GuiThemeContextImpl implements GuiThemeContext {

    private final FeatureCatalog features;
    private final LocalizationService localization;
    private final StyleService styles;
    private final GuiThemeRegistry themes;
    private final ClientTheme theme;
    private final dev.kuruma.api.client.Sounds sounds;
    private final dev.kuruma.api.service.ServiceRegistry services;

    public GuiThemeContextImpl(
        FeatureCatalog features,
        LocalizationService localization,
        StyleService styles,
        GuiThemeRegistry themes,
        ClientTheme theme,
        dev.kuruma.api.client.Sounds sounds,
        dev.kuruma.api.service.ServiceRegistry services
    ) {
        this.services = Objects.requireNonNull(services, "services");
        this.sounds = Objects.requireNonNull(sounds, "sounds");
        this.theme = Objects.requireNonNull(theme, "theme");
        this.features = Objects.requireNonNull(features, "features");
        this.localization = Objects.requireNonNull(localization, "localization");
        this.styles = Objects.requireNonNull(styles, "styles");
        this.themes = Objects.requireNonNull(themes, "themes");
    }

    @Override
    public dev.kuruma.api.service.ServiceRegistry services() {
        return services;
    }

    @Override
    public dev.kuruma.api.client.Sounds sounds() {
        return sounds;
    }

    @Override
    public Minecraft client() {
        return Minecraft.getInstance();
    }

    @Override
    public FeatureCatalog features() {
        return features;
    }

    @Override
    public LocalizationService localization() {
        return localization;
    }

    @Override
    public StyleService styles() {
        return styles;
    }

    @Override
    public ClientTheme theme() {
        return theme;
    }

    @Override
    public GuiThemeRegistry themes() {
        return themes;
    }

    @Override
    public int screenWidth() {
        return client().getWindow().getGuiScaledWidth();
    }

    @Override
    public int screenHeight() {
        return client().getWindow().getGuiScaledHeight();
    }

    @Override
    public double guiScale() {
        return client().getWindow().getGuiScale();
    }
}

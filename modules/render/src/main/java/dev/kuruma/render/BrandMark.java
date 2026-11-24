package dev.kuruma.render;

/** The client mark (ADR-0073). Each surface supplies its placement, tint and effects. */
public final class BrandMark {

    private static final String RESOURCE = "/assets/kuruma/textures/branding/client_mark.png";
    public static final GuiTexture GUI = GuiTexture.classpath(RESOURCE).mipmapped();
    public static final WorldTexture WORLD = WorldTexture.classpath(RESOURCE);

    private BrandMark() {
    }
}

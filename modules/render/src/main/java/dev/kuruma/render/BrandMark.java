package dev.kuruma.render;

/** The Strange face. Each surface supplies its placement, tint and effects. */
public final class BrandMark {

    private static final String RESOURCE = "/assets/kuruma/textures/branding/strange.png";
    public static final GuiTexture GUI = GuiTexture.classpath(RESOURCE).mipmapped();
    public static final WorldTexture WORLD = WorldTexture.classpath(RESOURCE);

    private BrandMark() {
    }
}

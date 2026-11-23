package kotakbaz.rain.render;

import kotakbaz.rain.render.pipeline.RenderBatchQueue;
import kotakbaz.rain.render.pipeline.RenderPipelineRegistry;
import kotakbaz.rain.render.shape.AdvancedRectRenderer;
import kotakbaz.rain.render.shape.BasicRectRenderer;
import kotakbaz.rain.render.shape.BlurredRectRenderer;
import kotakbaz.rain.render.shape.BlurredSectorRenderer;
import kotakbaz.rain.render.shape.KawaseRenderer;
import kotakbaz.rain.render.shape.TextureRectRenderer;
import kotakbaz.rain.render.shape.TexturedSectorRenderer;

import org.jetbrains.annotations.NotNull;

public final class Renderers {
    @NotNull private static final BlurredRectRenderer BLURRED_RECT;
    @NotNull private static final BasicRectRenderer BASIC_RECT;
    @NotNull private static final TextureRectRenderer TEXTURE_RECT;
    @NotNull private static final KawaseRenderer KAWASE;
    @NotNull private static final RenderBatchQueue DISPATCHER;
    @NotNull public static final Renderers INSTANCE;
    @NotNull private static final TexturedSectorRenderer TEXTURED_SECTOR;
    @NotNull private static final BlurredSectorRenderer BLURRED_POLYGON;
    @NotNull private static final AdvancedRectRenderer ADVANCED_RECT;

    @NotNull
    public final TexturedSectorRenderer getTEXTURED_SECTOR() {
        return TEXTURED_SECTOR;
    }

    @NotNull
    public final AdvancedRectRenderer getADVANCED_RECT() {
        return ADVANCED_RECT;
    }

    @NotNull
    public final BasicRectRenderer getBASIC_RECT() {
        return BASIC_RECT;
    }

    @NotNull
    public final RenderBatchQueue getDISPATCHER() {
        return DISPATCHER;
    }

    @NotNull
    public final TextureRectRenderer getTEXTURE_RECT() {
        return TEXTURE_RECT;
    }

    @NotNull
    public final BlurredRectRenderer getBLURRED_RECT() {
        return BLURRED_RECT;
    }

    private Renderers() {}

    @NotNull
    public final KawaseRenderer getKAWASE() {
        return KAWASE;
    }

    @NotNull
    public final BlurredSectorRenderer getBLURRED_POLYGON() {
        return BLURRED_POLYGON;
    }

    static {
        INSTANCE = new Renderers();
        DISPATCHER = RenderPipelineRegistry.INSTANCE.getDispatcher();
        ADVANCED_RECT = new AdvancedRectRenderer();
        KAWASE = new KawaseRenderer();
        BASIC_RECT = new BasicRectRenderer(Renderers.ADVANCED_RECT);
        TEXTURE_RECT = new TextureRectRenderer(Renderers.ADVANCED_RECT);
        BLURRED_RECT = new BlurredRectRenderer(Renderers.TEXTURE_RECT, Renderers.KAWASE);
        BLURRED_POLYGON = new BlurredSectorRenderer(KAWASE);
        TEXTURED_SECTOR = new TexturedSectorRenderer();
    }
}

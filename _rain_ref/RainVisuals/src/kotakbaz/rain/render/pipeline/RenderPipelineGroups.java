package kotakbaz.rain.render.pipeline;

import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;

import java.util.List;

public final class RenderPipelineGroups {
    @NotNull public static final RenderPipelineGroups INSTANCE;
    @NotNull private static final ClientRenderPipeline[] HUD_PIPELINES;
    @NotNull private static final ClientRenderPipeline[] GUI_PIPELINES;
    @NotNull private static final ClientRenderPipeline[] WINDOW_PIPELINES;

    @NotNull
    public final List<ClientRenderPipeline> getPipelines(@NotNull RenderEnvironment var1) {
        Intrinsics.checkNotNullParameter(var1, "renderIn");

        return switch (var1) {
            case HUD -> ArraysKt.asList(HUD_PIPELINES);
            case GUI -> ArraysKt.asList(GUI_PIPELINES);
            case WINDOW -> ArraysKt.asList(WINDOW_PIPELINES);
            default -> throw new NoWhenBranchMatchedException();
        };
    }

    private RenderPipelineGroups() {}

    static {
        ClientRenderPipeline[] var0 =
                new ClientRenderPipeline[] {
                    ClientRenderPipeline.HUD_RECT,
                    ClientRenderPipeline.HUD_SPECIAL,
                    ClientRenderPipeline.HUD_TEXT
                };
        INSTANCE = new RenderPipelineGroups();
        HUD_PIPELINES = var0;
        var0 =
                new ClientRenderPipeline[] {
                    ClientRenderPipeline.GUI_RECT,
                    ClientRenderPipeline.GUI_SPECIAL,
                    ClientRenderPipeline.GUI_TEXT
                };
        GUI_PIPELINES = var0;
        var0 =
                new ClientRenderPipeline[] {
                    ClientRenderPipeline.WINDOW_RECT,
                    ClientRenderPipeline.WINDOW_SPECIAL,
                    ClientRenderPipeline.WINDOW_TEXT
                };
        WINDOW_PIPELINES = var0;
    }
}

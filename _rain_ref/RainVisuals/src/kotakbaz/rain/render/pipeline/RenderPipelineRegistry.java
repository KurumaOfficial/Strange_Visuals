package kotakbaz.rain.render.pipeline;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public final class RenderPipelineRegistry {
    @NotNull private static final List<Renderable> renderers;
    @NotNull private static final RenderBatchQueue dispatcher;
    @NotNull public static final RenderPipelineRegistry INSTANCE;

    @JvmStatic
    public static final boolean hasQueuedGuiOrWindow() {
        return dispatcher.hasQueued(ClientRenderPipeline.GUI_RECT)
                || dispatcher.hasQueued(ClientRenderPipeline.GUI_SPECIAL)
                || dispatcher.hasQueued(ClientRenderPipeline.GUI_TEXT)
                || dispatcher.hasQueued(ClientRenderPipeline.WINDOW_RECT)
                || dispatcher.hasQueued(ClientRenderPipeline.WINDOW_SPECIAL)
                || dispatcher.hasQueued(ClientRenderPipeline.WINDOW_TEXT);
    }

    private RenderPipelineRegistry() {}

    public final void loadShaders(@NotNull Renderable... var1) {
        Intrinsics.checkNotNullParameter(var1, "renderable");
        CollectionsKt.addAll((Collection) renderers, var1);
    }

    public final void flushPipelines(@NotNull ClientRenderPipeline... var1) {
        Intrinsics.checkNotNullParameter(var1, "pipelines");
        dispatcher.flushPipelineArray(var1);
    }

    public final void flushPipelineArray(@NotNull ClientRenderPipeline[] var1) {
        Intrinsics.checkNotNullParameter(var1, "pipelines");
        dispatcher.flushPipelineArray(var1);
    }

    @NotNull
    public final RenderBatchQueue getDispatcher() {
        return dispatcher;
    }

    public final void flushAll() {
        dispatcher.flushAll();
    }

    public final void loadRender() {
        Iterable var1 = (Iterable) renderers;
        boolean var2 = false;

        for (Object var4 : var1) {
            Renderable var5 = (Renderable) var4;
            boolean var6 = false;
            var5.load();
        }
    }

    static {
        INSTANCE = new RenderPipelineRegistry();
        renderers = (List<Renderable>) (new ArrayList());
        dispatcher = new RenderBatchQueue();
    }
}

package kotakbaz.rain.ui.api;

import kotakbaz.rain.render.pipeline.ClientRenderPipeline;

import org.jetbrains.annotations.NotNull;

public interface PipelinedRender {
    public @NotNull ClientRenderPipeline textPipeline();

    public @NotNull ClientRenderPipeline rectPipeline();

    public @NotNull ClientRenderPipeline iconsPipeline();
}

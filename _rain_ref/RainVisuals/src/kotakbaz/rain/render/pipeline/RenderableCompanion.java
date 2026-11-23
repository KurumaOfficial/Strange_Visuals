package kotakbaz.rain.render.pipeline;

import kotlin.jvm.internal.DefaultConstructorMarker;

import org.jetbrains.annotations.NotNull;

public final class RenderableCompanion {
    private RenderableCompanion() {
        super();
    }

    @NotNull
    public final String getSHADER_CORE_PATH() {
        return Renderable.access$getSHADER_CORE_PATH$cp();
    }

    public /* synthetic */ RenderableCompanion(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public final String getSHADER_INCLUDE_PATH() {
        return Renderable.access$getSHADER_INCLUDE_PATH$cp();
    }

    @NotNull
    public final String getSHADER_PATH() {
        return Renderable.access$getSHADER_PATH$cp();
    }
}

package kotakbaz.rain.render.pipeline;

import kotakbaz.rain.render.ChromaRenderer;
import kotakbaz.rain.render.mesh.GpuMesh;
import kotakbaz.rain.render.mesh.IMesh;
import kotakbaz.rain.render.mesh.MeshBuilder;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class QueuedRenderBatch {
    @Nullable private MeshBuilder builder;
    @Nullable private Object state;
    @Nullable private Renderable owner;

    public final void reset() {
        this.owner = null;
        this.builder = null;
        this.state = null;
    }

    @NotNull
    public final QueuedRenderBatch set(
            @NotNull Renderable var1, @NotNull MeshBuilder var2, @Nullable Object var3) {
        Intrinsics.checkNotNullParameter(var1, "owner");
        Intrinsics.checkNotNullParameter(var2, "builder");
        this.owner = var1;
        this.builder = var2;
        this.state = var3;
        return this;
    }

    @Nullable
    public final MeshBuilder getBuilder() {
        return this.builder;
    }

    @Nullable
    public final Object getState() {
        return this.state;
    }

    @Nullable
    public final Renderable getOwner() {
        return this.owner;
    }

    public final void flush() {
        if (this.builder != null) {
            MeshBuilder var1 = this.builder;
            if (this.owner != null) {
                Renderable var2 = this.owner;

                try {
                    GpuMesh var3 = var1.buildNullable();
                    if (var3 != null) {
                        boolean var6 = false;
                        var2.renderBatch((IMesh) var3, this.state);
                    }
                } finally {
                    ChromaRenderer.recycleMeshBuilder(var1);
                }
            }
        }
    }
}

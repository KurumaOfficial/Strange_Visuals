package kotakbaz.rain.render.pipeline;

import kotakbaz.rain.render.ChromaRenderer;
import kotakbaz.rain.render.mesh.MeshBuilder;
import kotakbaz.rain.render.mesh.MeshVertexFormat;
import kotakbaz.rain.render.mesh.PrimitiveDrawMode;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public final class RenderBatchQueue {
    @Deprecated public static final int MAX_POOLED_BATCHES = 64;
    @NotNull private final ArrayDeque<QueuedRenderBatch> batchPool;

    @NotNull
    private final Map<ClientRenderPipeline, List<QueuedRenderBatch>> queues =
            new EnumMap(ClientRenderPipeline.class);

    @NotNull private static final RenderBatchQueueCompanion Companion;

    public final boolean hasQueued(@NotNull ClientRenderPipeline clientRenderPipeline) {
        Intrinsics.checkNotNullParameter((Object) clientRenderPipeline, "pipeline");
        List<QueuedRenderBatch> list = this.queues.get((Object) clientRenderPipeline);
        return list != null ? !((Collection) list).isEmpty() : false;
    }

    public RenderBatchQueue() {
        super();
        this.batchPool = new ArrayDeque();
        for (ClientRenderPipeline clientRenderPipeline : ClientRenderPipeline.getEntries()) {
            this.queues.put(clientRenderPipeline, new ArrayList());
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void flushPipelineArray(
            @NotNull ClientRenderPipeline[] clientRenderPipelineArray) {
        Intrinsics.checkNotNullParameter(clientRenderPipelineArray, "pipelines");
        ChromaRenderer.beginDrawScope();
        try {
            for (ClientRenderPipeline clientRenderPipeline : clientRenderPipelineArray) {
                this.flushPipeline(clientRenderPipeline);
            }
        } finally {
            ChromaRenderer.endDrawScope();
        }
    }

    public final void flushPipelines(ClientRenderPipeline... clientRenderPipelineArray) {
        Intrinsics.checkNotNullParameter(clientRenderPipelineArray, "pipelines");
        this.flushPipelineArray(clientRenderPipelineArray);
    }

    @Nullable
    public final MeshBuilder getBuilder(
            @NotNull ClientRenderPipeline clientRenderPipeline,
            @NotNull Renderable renderable,
            @Nullable Object object) {
        Object object2;
        Object object3;
        Intrinsics.checkNotNullParameter((Object) clientRenderPipeline, "pipeline");
        Intrinsics.checkNotNullParameter(renderable, "renderer");
        List<QueuedRenderBatch> list = this.queues.get((Object) clientRenderPipeline);
        Intrinsics.checkNotNull(list);
        List<QueuedRenderBatch> list2 = list;
        if (!list2.isEmpty()) {
            boolean bl;
            object3 = CollectionsKt.last(list2);
            object2 = ((QueuedRenderBatch) object3).getOwner();
            boolean bl2 =
                    bl =
                            object2 == renderable
                                    || object2 != null
                                            && ((Renderable) object2).canBatchWith(renderable)
                                            && renderable.canBatchWith((Renderable) object2);
            if (bl
                    && renderable.isBatchCompatible(
                            ((QueuedRenderBatch) object3).getState(), object)) {
                return ((QueuedRenderBatch) object3).getBuilder();
            }
        }
        PrimitiveDrawMode primitiveDrawMode = renderable.drawMode();
        if (primitiveDrawMode == null) {
            return null;
        }
        object3 = primitiveDrawMode;
        MeshVertexFormat meshVertexFormat = renderable.vertexFormat();
        if (meshVertexFormat == null) {
            return null;
        }
        object2 = meshVertexFormat;
        MeshBuilder meshBuilder =
                ChromaRenderer.borrowMeshBuilder(
                        (PrimitiveDrawMode) object3, (MeshVertexFormat) object2);
        QueuedRenderBatch queuedRenderBatch =
                this.batchPool.isEmpty() ? new QueuedRenderBatch() : this.batchPool.removeLast();
        Intrinsics.checkNotNull(meshBuilder);
        QueuedRenderBatch queuedRenderBatch2 =
                queuedRenderBatch.set(renderable, meshBuilder, object);
        list2.add(queuedRenderBatch2);
        return meshBuilder;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void flushAll() {
        ChromaRenderer.beginDrawScope();
        try {
            for (ClientRenderPipeline clientRenderPipeline : ClientRenderPipeline.getEntries()) {
                this.flushPipeline(clientRenderPipeline);
            }
        } finally {
            ChromaRenderer.endDrawScope();
        }
    }

    private final void flushPipeline(ClientRenderPipeline clientRenderPipeline) {
        List<QueuedRenderBatch> list = this.queues.get((Object) clientRenderPipeline);
        Intrinsics.checkNotNull(list);
        List<QueuedRenderBatch> list2 = list;
        for (QueuedRenderBatch queuedRenderBatch : list2) {
            queuedRenderBatch.flush();
            queuedRenderBatch.reset();
            if (this.batchPool.size() >= 64) continue;
            this.batchPool.addLast(queuedRenderBatch);
        }
        list2.clear();
    }

    static {
        Companion = new RenderBatchQueueCompanion(null);
    }
}

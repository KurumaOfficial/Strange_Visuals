package dev.kuruma.core.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.WorldRender;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.world.phys.Vec3;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Runs the world drawing listeners in the order they were added. The buffers they get record which
 * render types were used, and only those are flushed afterwards, so vanilla's own pending batches
 * keep their order. A listener that fails is reported once and skipped from then on.
 */
public final class WorldRenderDispatcher implements WorldRender {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/world-render");

    private final List<Listener> listeners = new CopyOnWriteArrayList<>();
    private final Set<RenderType> used = new LinkedHashSet<>();
    private final Frame frame = new Frame();
    private final java.util.Map<Listener, String> keys = new java.util.IdentityHashMap<>();

    @Override
    public void addListener(Listener listener) {
        listeners.add(Objects.requireNonNull(listener, "listener"));
    }

    @Override
    public void removeListener(Listener listener) {
        listeners.remove(listener);
    }

    @Override
    public void render(PoseStack pose, MultiBufferSource.BufferSource buffers, Vec3 camera,
                       net.minecraft.client.renderer.culling.Frustum frustum, float partialTick) {
        // The world is drawn once every frame in game, HUD hidden or not: the frame clock lives here.
        dev.kuruma.core.perf.Timings.frame();
        if (listeners.isEmpty()) {
            return;
        }
        frame.pose = pose;
        frame.target = buffers;
        frame.camera = camera;
        frame.partialTick = partialTick;
        frame.frustum = frustum;
        for (Listener listener : listeners) {
            long started = dev.kuruma.core.perf.Timings.start();
            try {
                listener.render(frame);
                if (dev.kuruma.core.perf.Timings.ENABLED) {
                    dev.kuruma.core.perf.Timings.end(keys.computeIfAbsent(listener,
                        l -> "world/" + l.getClass().getSimpleName()), started);
                }
            } catch (RuntimeException e) {
                LOGGER.error("A world drawing listener failed and is removed", e);
                listeners.remove(listener);
            }
        }
        long flush = dev.kuruma.core.perf.Timings.start();
        for (RenderType type : used) {
            buffers.endBatch(type);
        }
        dev.kuruma.core.perf.Timings.end("world/flush", flush);
        used.clear();
    }

    private final class Frame implements Context, MultiBufferSource {
        PoseStack pose;
        MultiBufferSource.BufferSource target;
        Vec3 camera;
        float partialTick;
        net.minecraft.client.renderer.culling.Frustum frustum;

        @Override
        public net.minecraft.client.renderer.culling.Frustum frustum() {
            return frustum;
        }

        @Override
        public PoseStack pose() {
            return pose;
        }

        @Override
        public MultiBufferSource buffers() {
            return this;
        }

        @Override
        public Vec3 camera() {
            return camera;
        }

        @Override
        public float partialTick() {
            return partialTick;
        }

        @Override
        public void flush(RenderType type) {
            target.endBatch(type);
            used.remove(type);
        }

        @Override
        public VertexConsumer getBuffer(RenderType type) {
            used.add(type);
            return target.getBuffer(type);
        }
    }
}

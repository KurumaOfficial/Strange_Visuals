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

    @Override
    public void addListener(Listener listener) {
        listeners.add(Objects.requireNonNull(listener, "listener"));
    }

    @Override
    public void removeListener(Listener listener) {
        listeners.remove(listener);
    }

    @Override
    public void render(PoseStack pose, MultiBufferSource.BufferSource buffers, Vec3 camera, float partialTick) {
        if (listeners.isEmpty()) {
            return;
        }
        frame.pose = pose;
        frame.target = buffers;
        frame.camera = camera;
        frame.partialTick = partialTick;
        for (Listener listener : listeners) {
            try {
                listener.render(frame);
            } catch (RuntimeException e) {
                LOGGER.error("A world drawing listener failed and is removed", e);
                listeners.remove(listener);
            }
        }
        for (RenderType type : used) {
            buffers.endBatch(type);
        }
        used.clear();
    }

    private final class Frame implements Context, MultiBufferSource {
        PoseStack pose;
        MultiBufferSource.BufferSource target;
        Vec3 camera;
        float partialTick;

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
        public VertexConsumer getBuffer(RenderType type) {
            used.add(type);
            return target.getBuffer(type);
        }
    }
}

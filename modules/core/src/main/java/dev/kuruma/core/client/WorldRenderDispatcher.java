package dev.kuruma.core.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.core.feature.FeatureFailures;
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
 * keep their order.
 *
 * <p>With {@link #deferToLate} asked for, the main pass only notes the frame ({@link #hold}) and the late stage draws it
 * ({@link #renderHeld}); with nothing asked for the path is the one it always was: one flag read per frame.
 *
 * <p>A listener that fails is no longer called; its feature (the one whose code added it) is turned
 * off on the next tick through {@link FeatureFailures} (ADR-0146). The pose stack is put back to
 * where it was before the listener, and the batches it was writing are ended on their own, so a
 * half-written vertex fails there and not in vanilla's pass. Flushing is contained the same way.
 */
public final class WorldRenderDispatcher implements WorldRender {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/world-render");

    private final List<Listener> listeners = new CopyOnWriteArrayList<>();
    private final Set<RenderType> used = new LinkedHashSet<>();
    private final Frame frame = new Frame();
    private final PoseGuard listenerPose = new PoseGuard();
    private final java.util.Map<Listener, String> keys = new java.util.IdentityHashMap<>();
    private final java.util.Map<Listener, dev.kuruma.api.feature.Feature> owners = new java.util.IdentityHashMap<>();
    /** The render types the listener being called has asked for this frame. */
    private final Set<RenderType> current = new LinkedHashSet<>();
    private final FeatureFailures failures;
    /** The features that hold the drawing back to the late stage (ADR-0379); usually none. */
    private final Set<Object> deferrers = java.util.Collections.newSetFromMap(new java.util.IdentityHashMap<>());
    private boolean deferred;
    private boolean held;
    private Vec3 heldCamera;
    private net.minecraft.client.renderer.culling.Frustum heldFrustum;
    private float heldPartialTick;

    public WorldRenderDispatcher(FeatureFailures failures) {
        this.failures = Objects.requireNonNull(failures, "failures");
    }

    @Override
    public void addListener(Listener listener) {
        listeners.add(Objects.requireNonNull(listener, "listener"));
        dev.kuruma.api.feature.Feature owner = failures.running();
        if (owner != null) {
            owners.put(listener, owner);
        }
    }

    @Override
    public void removeListener(Listener listener) {
        listeners.remove(listener);
        owners.remove(listener);
        keys.remove(listener);
    }

    @Override
    public void render(PoseStack pose, MultiBufferSource.BufferSource buffers, Vec3 camera,
                       net.minecraft.client.renderer.culling.Frustum frustum, float partialTick) {
        // The world is drawn once every frame in game, HUD hidden or not: the frame clock lives here.
        dev.kuruma.core.perf.Timings.frame();
        draw(pose, buffers, camera, frustum, partialTick);
    }

    @Override
    public void deferToLate(Object owner, boolean wanted) {
        Objects.requireNonNull(owner, "owner");
        if (wanted) {
            deferrers.add(owner);
        } else {
            deferrers.remove(owner);
            if (deferrers.isEmpty()) {
                held = false;
            }
        }
        deferred = !deferrers.isEmpty();
    }

    @Override
    public boolean deferred() {
        return deferred;
    }

    @Override
    public void hold(Vec3 camera, net.minecraft.client.renderer.culling.Frustum frustum, float partialTick) {
        dev.kuruma.core.perf.Timings.frame();
        heldCamera = camera;
        heldFrustum = frustum;
        heldPartialTick = partialTick;
        held = true;
    }

    @Override
    public boolean renderHeld(PoseStack pose, MultiBufferSource.BufferSource buffers) {
        if (!held) {
            return false;
        }
        held = false;
        draw(pose, buffers, heldCamera, heldFrustum, heldPartialTick);
        heldFrustum = null;
        return true;
    }

    @Override
    public void dropHeld() {
        held = false;
        heldFrustum = null;
    }

    private void draw(PoseStack pose, MultiBufferSource.BufferSource buffers, Vec3 camera,
                      net.minecraft.client.renderer.culling.Frustum frustum, float partialTick) {
        if (listeners.isEmpty()) {
            return;
        }
        frame.id++;
        frame.target = buffers;
        frame.camera = camera;
        frame.partialTick = partialTick;
        frame.frustum = frustum;
        for (Listener listener : listeners) {
            long started = dev.kuruma.core.perf.Timings.start();
            current.clear();
            frame.pose = listenerPose.begin(pose);
            try {
                listener.render(frame);
                if (dev.kuruma.core.perf.Timings.ENABLED) {
                    dev.kuruma.core.perf.Timings.end(keys.computeIfAbsent(listener,
                        l -> "world/" + l.getClass().getSimpleName()), started);
                }
            } catch (RuntimeException e) {
                fail(listener, buffers, e);
            }
        }
        long flush = dev.kuruma.core.perf.Timings.start();
        for (RenderType type : used) {
            try {
                buffers.endBatch(type);
            } catch (RuntimeException e) {
                LOGGER.error("Flushing world drawing of {} failed; this frame's batch is dropped", type, e);
            }
        }
        dev.kuruma.core.perf.Timings.end("world/flush", flush);
        used.clear();
    }

    /** Stops calling a failed listener, ends what it was writing and has its feature turned off. */
    private void fail(Listener listener, MultiBufferSource.BufferSource buffers, RuntimeException failure) {
        listeners.remove(listener);
        keys.remove(listener);
        dev.kuruma.api.feature.Feature owner = owners.remove(listener);
        LOGGER.error("A world drawing listener of {} failed and is no longer called",
            owner == null ? "no feature" : "'" + owner.id() + "'", failure);
        for (RenderType type : current) {
            used.remove(type);
            try {
                buffers.endBatch(type);
            } catch (RuntimeException e) {
                LOGGER.error("The failed listener left {} half written; the batch is dropped", type, e);
            }
        }
        current.clear();
        failures.failed(owner, "world drawing", failure);
    }

    private final class Frame implements Context, MultiBufferSource {
        PoseStack pose;
        MultiBufferSource.BufferSource target;
        Vec3 camera;
        float partialTick;
        long id;
        net.minecraft.client.renderer.culling.Frustum frustum;

        @Override
        public long frameId() {
            return id;
        }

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
            current.remove(type);
        }

        @Override
        public VertexConsumer getBuffer(RenderType type) {
            used.add(type);
            current.add(type);
            return target.getBuffer(type);
        }
    }
}

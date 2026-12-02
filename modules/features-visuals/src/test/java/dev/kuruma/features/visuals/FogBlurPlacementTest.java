package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.LatePasses;
import dev.kuruma.api.client.OverrideSlot;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.junit.jupiter.api.Test;

/** Where Fog Blur puts the blur and the mod's own world drawing (ADR-0360, ADR-0379). */
class FogBlurPlacementTest {

    private static final class FakeLate implements LatePasses {
        final Map<Stage, List<WorldRender.DepthEffect>> passes = new HashMap<>();

        @Override
        public void add(Stage stage, WorldRender.DepthEffect pass) {
            passes.computeIfAbsent(stage, key -> new ArrayList<>()).add(pass);
        }

        @Override
        public void remove(WorldRender.DepthEffect pass) {
            passes.values().forEach(list -> list.remove(pass));
        }

        @Override
        public boolean wanted(Stage stage) {
            return !passes.getOrDefault(stage, List.of()).isEmpty();
        }

        @Override
        public void run(com.mojang.blaze3d.pipeline.RenderTarget target, float far, float yaw, float pitch) {
        }
    }

    private static final class FakeWorld implements WorldRender {
        final List<Object> deferrers = new ArrayList<>();

        @Override
        public void addListener(Listener listener) {
        }

        @Override
        public void removeListener(Listener listener) {
        }

        @Override
        public void render(com.mojang.blaze3d.vertex.PoseStack pose, net.minecraft.client.renderer.MultiBufferSource.BufferSource buffers,
                           net.minecraft.world.phys.Vec3 camera, net.minecraft.client.renderer.culling.Frustum frustum, float partialTick) {
        }

        @Override
        public void deferToLate(Object owner, boolean wanted) {
            deferrers.remove(owner);
            if (wanted) {
                deferrers.add(owner);
            }
        }

        @Override
        public boolean deferred() {
            return !deferrers.isEmpty();
        }
    }

    private static final class FakeOverrides implements Overrides {
        final Map<OverrideSlot<?>, Object> values = new HashMap<>();

        @Override
        public <T> void set(OverrideSlot<T> slot, T value) {
            values.put(slot, value);
        }

        @Override
        public void clear(OverrideSlot<?> slot) {
            values.remove(slot);
        }

        @Override
        @SuppressWarnings("unchecked")
        public <T> T get(OverrideSlot<T> slot) {
            return (T) values.get(slot);
        }
    }

    private static final class Services implements ServiceRegistry {
        final Map<Class<?>, Object> all = new HashMap<>();

        @Override
        public <T> void register(Class<T> type, T implementation) {
            all.put(type, implementation);
        }

        @Override
        @SuppressWarnings("unchecked")
        public <T> Optional<T> get(Class<T> type) {
            return Optional.ofNullable((T) all.get(type));
        }

        @Override
        public <T> T require(Class<T> type) {
            return get(type).orElseThrow();
        }

        @Override
        public boolean isRegistered(Class<?> type) {
            return all.containsKey(type);
        }

        @Override
        public boolean isFrozen() {
            return false;
        }

        @Override
        public void freeze() {
        }
    }

    private final FakeLate late = new FakeLate();
    private final FakeWorld world = new FakeWorld();
    private final FakeOverrides overrides = new FakeOverrides();
    private final FogBlurFeature feature = new FogBlurFeature();

    private void enable() {
        Services services = new Services();
        services.register(LatePasses.class, late);
        services.register(WorldRender.class, world);
        services.register(Overrides.class, overrides);
        feature.onEnable(services);
    }

    private BooleanSetting setting(String id) {
        return (BooleanSetting) feature.setting(id).orElseThrow();
    }

    @Test
    void byDefaultTheBlurIsLateAndTheModsDrawingWaitsForItAndStaysSharp() {
        enable();
        assertTrue(late.wanted(LatePasses.Stage.BLUR));
        assertTrue(late.wanted(LatePasses.Stage.AFTER_BLUR));
        assertTrue(world.deferred(), "the main pass holds the drawing back");
        assertEquals(null, overrides.get(OverrideSlots.FOG_BLUR));
        assertFalse(setting("blurgeometry").get(), "the mod's drawing is not blurred unless asked");
    }

    @Test
    void askingForTheDrawingToBeBlurredLeavesItInTheMainPassAsItWas() {
        enable();
        setting("blurgeometry").set(true);
        assertTrue(late.wanted(LatePasses.Stage.BLUR));
        assertFalse(late.wanted(LatePasses.Stage.AFTER_BLUR));
        assertFalse(world.deferred());
        setting("blurgeometry").set(false);
        assertTrue(world.deferred());
        assertTrue(late.wanted(LatePasses.Stage.AFTER_BLUR));
    }

    @Test
    void theEarlyBlurRunsBeforeTheModsDrawingAndNothingNeedsHoldingBack() {
        enable();
        setting("latelayers").set(false);
        assertFalse(late.wanted(LatePasses.Stage.BLUR));
        assertFalse(late.wanted(LatePasses.Stage.AFTER_BLUR));
        assertFalse(world.deferred());
        assertTrue(overrides.get(OverrideSlots.FOG_BLUR) != null);
        setting("latelayers").set(true);
        assertTrue(world.deferred());
        assertEquals(null, overrides.get(OverrideSlots.FOG_BLUR));
    }

    @Test
    void theSettingIsOfferedOnlyForTheLateBlur() {
        var geometry = feature.setting("blurgeometry").orElseThrow();
        assertTrue(geometry.isVisible());
        setting("latelayers").set(false);
        assertFalse(geometry.isVisible());
    }
}

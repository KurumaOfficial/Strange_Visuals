package dev.kuruma.core;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.core.input.KeyInputServiceImpl;
import org.junit.jupiter.api.Test;
import org.lwjgl.glfw.GLFW;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FeatureBindDispatcherTest {
    @Test
    void togglesEveryFeatureSharingThePressedCode() {
        Fixture fixture = fixture();

        assertTrue(fixture.dispatcher.handle(GLFW.GLFW_KEY_G, GLFW.GLFW_PRESS, false));
        assertTrue(fixture.catalog.isEnabled("alpha"));
        assertTrue(fixture.catalog.isEnabled("beta"));

        assertTrue(fixture.dispatcher.handle(GLFW.GLFW_KEY_G, GLFW.GLFW_PRESS, false));
        assertFalse(fixture.catalog.isEnabled("alpha"));
        assertFalse(fixture.catalog.isEnabled("beta"));
    }

    @Test
    void ignoresOpenScreensReleasesAndOtherCodes() {
        Fixture fixture = fixture();

        assertFalse(fixture.dispatcher.handle(GLFW.GLFW_KEY_G, GLFW.GLFW_PRESS, true));
        assertFalse(fixture.catalog.isEnabled("alpha"));

        assertFalse(fixture.dispatcher.handle(GLFW.GLFW_KEY_G, GLFW.GLFW_RELEASE, false));
        assertFalse(fixture.catalog.isEnabled("alpha"));

        assertFalse(fixture.dispatcher.handle(GLFW.GLFW_KEY_H, GLFW.GLFW_PRESS, false));
        assertFalse(fixture.catalog.isEnabled("alpha"));
    }

    @Test
    void ignoresUnboundAndNonBindableFeatures() {
        FeatureManager manager = new FeatureManager();
        manager.register(new TestFeature("alpha", true, true));
        manager.register(new TestFeature("render", true, false));
        manager.freeze();
        FeatureCatalog catalog = new FeatureCatalogImpl(manager);
        FeatureBindingsImpl bindings = new FeatureBindingsImpl(manager);
        bindings.setBind("alpha", GLFW.GLFW_KEY_G);
        FeatureBindDispatcher dispatcher = new FeatureBindDispatcher(
            catalog,
            bindings,
            new KeyInputServiceImpl()
        );

        assertFalse(dispatcher.handle(GLFW.GLFW_KEY_H, GLFW.GLFW_PRESS, false));
        assertFalse(catalog.isEnabled("render"));
        assertTrue(dispatcher.handle(GLFW.GLFW_KEY_G, GLFW.GLFW_PRESS, false));
        assertTrue(catalog.isEnabled("alpha"));
    }

    private static Fixture fixture() {
        FeatureManager manager = new FeatureManager();
        manager.register(new TestFeature("alpha", true, true));
        manager.register(new TestFeature("beta", true, true));
        manager.freeze();
        FeatureCatalog catalog = new FeatureCatalogImpl(manager);
        FeatureBindingsImpl bindings = new FeatureBindingsImpl(manager);
        bindings.setBind("alpha", GLFW.GLFW_KEY_G);
        bindings.setBind("beta", GLFW.GLFW_KEY_G);
        FeatureBindDispatcher dispatcher = new FeatureBindDispatcher(
            catalog,
            bindings,
            new KeyInputServiceImpl()
        );
        return new Fixture(catalog, dispatcher);
    }

    private record Fixture(FeatureCatalog catalog, FeatureBindDispatcher dispatcher) {
    }

    private record TestFeature(String id, boolean showEnable, boolean bindable) implements Feature {
        @Override
        public boolean showEnable() {
            return showEnable;
        }

        @Override
        public boolean bindable() {
            return bindable;
        }
    }
}

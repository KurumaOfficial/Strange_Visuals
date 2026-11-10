package dev.kuruma.core;

import dev.kuruma.api.feature.Feature;
import org.junit.jupiter.api.Test;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FeatureBindingsImplTest {
    @Test
    void defaultsToUnboundAndTracksChanges() {
        FeatureManager manager = new FeatureManager();
        manager.register(new TestFeature("alpha", true, true));
        FeatureBindingsImpl bindings = new FeatureBindingsImpl(manager);
        List<String> changes = new ArrayList<>();

        assertEquals(FeatureBindingsImpl.UNBOUND, bindings.bind("alpha"));
        assertTrue(bindings.bindable("alpha"));
        bindings.setChangeListener((featureId, key) -> changes.add(featureId + "=" + key));

        bindings.setBind("alpha", GLFW.GLFW_KEY_G);
        assertEquals(GLFW.GLFW_KEY_G, bindings.bind("alpha"));
        assertEquals(List.of("alpha=" + GLFW.GLFW_KEY_G), changes);

        bindings.setBind("alpha", GLFW.GLFW_KEY_G);
        assertEquals(1, changes.size());

        bindings.clearBind("alpha");
        assertEquals(FeatureBindingsImpl.UNBOUND, bindings.bind("alpha"));
        assertEquals(2, changes.size());
    }

    @Test
    void rejectsUnknownNonBindableAndOutOfRangeCodes() {
        FeatureManager manager = new FeatureManager();
        manager.register(new TestFeature("alpha", true, false));
        manager.register(new TestFeature("always", false, true));
        FeatureBindingsImpl bindings = new FeatureBindingsImpl(manager);

        assertFalse(bindings.bindable("alpha"));
        assertFalse(bindings.bindable("always"));
        assertThrows(IllegalArgumentException.class, () -> bindings.setBind("alpha", 10));
        assertThrows(IllegalArgumentException.class, () -> bindings.setBind("always", 10));
        assertThrows(IllegalArgumentException.class, () -> bindings.setBind("missing", 10));
        assertThrows(IllegalArgumentException.class, () -> bindings.setBind("alpha", -2));
        assertThrows(
            IllegalArgumentException.class,
            () -> bindings.setBind("alpha", GLFW.GLFW_KEY_LAST + 1)
        );
        assertThrows(IllegalArgumentException.class, () -> bindings.bind("missing"));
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

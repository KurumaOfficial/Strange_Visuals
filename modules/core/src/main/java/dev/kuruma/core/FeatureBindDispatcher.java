package dev.kuruma.core;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureBindings;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.input.KeyInputListener;
import dev.kuruma.api.input.KeyInputService;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;

import java.util.List;
import java.util.Objects;

/**
 * Toggles feature modules when their module-level bind is pressed.
 *
 * <p>Mirrors Soup's {@code ModuleSwitcher}: only presses with no screen open are handled, and every
 * feature sharing the pressed code is toggled. Mouse buttons arrive through the same dispatcher so
 * a bind such as left click behaves like Soup's {@code key < 8} convention.</p>
 */
final class FeatureBindDispatcher implements KeyInputListener {
    private final FeatureCatalog catalog;
    private final FeatureBindings bindings;

    FeatureBindDispatcher(
        FeatureCatalog catalog,
        FeatureBindings bindings,
        KeyInputService input
    ) {
        this.catalog = Objects.requireNonNull(catalog, "catalog");
        this.bindings = Objects.requireNonNull(bindings, "bindings");
        Objects.requireNonNull(input, "input").addListener(this);
    }

    @Override
    public boolean onKey(int key, int action) {
        return handle(key, action, Minecraft.getInstance().screen != null);
    }

    boolean handle(int key, int action, boolean screenOpen) {
        if (action != GLFW.GLFW_PRESS || screenOpen || key < 0) {
            return false;
        }
        boolean handled = false;
        List<Feature> features = catalog.features();
        for (int index = 0; index < features.size(); index++) {
            Feature feature = features.get(index);
            if (!bindings.bindable(feature.id()) || bindings.bind(feature.id()) != key) {
                continue;
            }
            catalog.setEnabled(feature.id(), !catalog.isEnabled(feature.id()));
            handled = true;
        }
        return handled;
    }
}

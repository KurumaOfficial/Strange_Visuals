package dev.kuruma.features.client.handsshader;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.render.HandShaderService;
import dev.kuruma.api.setting.Setting;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;

import java.util.List;

/**
 * Soup-compatible HandsShader feature.
 *
 * <p>The feature owns the 43 Soup settings and the render-thread post-effect resources. The
 * item-in-hand hook only brackets the first-person hand pass; all GPU work stays in
 * {@link HandShaderRenderer}.</p>
 */
public final class HandShaderFeature implements Feature, HandShaderService {
    /** Stable feature identifier. */
    public static final String ID = "handsshader";

    private final HandShaderSettings settings;
    private final HandShaderRenderer renderer;
    private boolean active;

    /**
     * Creates the HandsShader feature.
     */
    public HandShaderFeature() {
        this.settings = new HandShaderSettings();
        this.renderer = new HandShaderRenderer(settings);
    }

    @Override
    public String id() {
        return ID;
    }

    @Override
    public FeatureCategory category() {
        return FeatureCategory.VISUALS;
    }

    @Override
    public List<Setting<?>> settings() {
        return settings.all();
    }

    @Override
    public void onRegister() {
        ClientLifecycleEvents.CLIENT_STOPPING.register(client -> close());
    }

    @Override
    public void onEnable() {
        active = true;
    }

    @Override
    public void onDisable() {
        active = false;
        renderer.restoreHands();
    }

    @Override
    public boolean active() {
        return active;
    }

    @Override
    public void beforeHands() {
        if (!active) {
            return;
        }
        if (renderer.hidesHand()) {
            renderer.beforeHands();
        }
    }

    @Override
    public void afterHands() {
        if (!active) {
            return;
        }
        renderer.afterHands();
    }

    @Override
    public void close() {
        renderer.close();
    }
}

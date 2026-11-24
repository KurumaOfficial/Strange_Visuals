package dev.kuruma.features.visuals;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.render.WorldTint;
import net.minecraft.client.Minecraft;

/** The style 4 tint of the level, before first-person overlays and the GUI. */
public final class WorldTintFeature extends Feature {

    private final ColorSetting color = settings().color("color", 0xFFFFFFFF);
    private Overrides overrides;

    public WorldTintFeature() {
        super("worldtint", FeatureCategory.VISUALS);
        color.addListener(ignored -> publishTint());
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        publishTint();
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        overrides.clear(OverrideSlots.WORLD_TINT);
        overrides = null;
        Minecraft.getInstance().execute(WorldTint::release);
    }

    private void publishTint() {
        if (overrides != null) {
            overrides.set(OverrideSlots.WORLD_TINT, WorldTint.fromRgb(color.get()));
        }
    }
}

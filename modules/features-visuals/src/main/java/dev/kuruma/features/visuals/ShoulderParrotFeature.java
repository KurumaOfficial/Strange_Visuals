package dev.kuruma.features.visuals;

import dev.kuruma.api.client.Cosmetics;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.EnumSetting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.world.entity.animal.parrot.Parrot;

/** A cosmetic shoulder parrot rendered by Minecraft, with no backing entity. */
public final class ShoulderParrotFeature extends Feature {

    enum Shoulder { RIGHT, LEFT }

    enum Feathers {
        BLUE(Parrot.Variant.BLUE),
        GREEN(Parrot.Variant.GREEN),
        RED_BLUE(Parrot.Variant.RED_BLUE),
        YELLOW_BLUE(Parrot.Variant.YELLOW_BLUE);

        private final Parrot.Variant variant;

        Feathers(Parrot.Variant variant) {
            this.variant = variant;
        }
    }

    private final EnumSetting<Shoulder> shoulder = settings().enumValue("shoulder", Shoulder.class, Shoulder.RIGHT);
    private final EnumSetting<Feathers> color = settings().enumValue("feathers", Feathers.class, Feathers.YELLOW_BLUE);

    public ShoulderParrotFeature() {
        super("parrot", FeatureCategory.VISUALS);
    }

    @Override
    public boolean visibleInMenu() {
        return false;
    }

    @Override
    public boolean bindable() {
        return false;
    }

    @Override
    public void onInstalled(ServiceRegistry services) {
        var catalog = services.require(FeatureCatalog.class);
        services.require(Cosmetics.class).register(new Cosmetics.Category("pets", "cosmetics.category.pets"),
            new Cosmetics.Item(id(), nameKey(), descriptionKey(), settingList(), () -> catalog.isEnabled(id()),
                enabled -> catalog.setEnabled(id(), enabled), (Cosmetics.AvatarAppearance) this::apply));
    }

    private void apply(AvatarRenderState state) {
        var player = Minecraft.getInstance().player;
        if (player != null && state.id == player.getId()) {
            placeOnFreeShoulder(state, shoulder.value(), color.value());
        }
    }

    static void placeOnFreeShoulder(AvatarRenderState state, Shoulder shoulder, Feathers feathers) {
        if (shoulder == Shoulder.LEFT) {
            if (state.parrotOnLeftShoulder == null) {
                state.parrotOnLeftShoulder = feathers.variant;
            }
        } else if (state.parrotOnRightShoulder == null) {
            state.parrotOnRightShoulder = feathers.variant;
        }
    }
}

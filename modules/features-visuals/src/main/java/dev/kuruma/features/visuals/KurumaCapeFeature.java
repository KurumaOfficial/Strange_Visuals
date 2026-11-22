package dev.kuruma.features.visuals;

import dev.kuruma.api.client.Cosmetics;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.render.WorldTexture;
import java.util.Optional;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.core.ClientAsset;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.PlayerSkin;
import net.minecraft.world.item.Items;

/** The local player's original Kuruma cape, drawn by Minecraft's cape layer. */
public final class KurumaCapeFeature extends Feature {

    private static final WorldTexture TEXTURE = WorldTexture.classpath("/assets/kuruma/textures/cosmetics/kuruma_cape.png");
    private static PlayerSkin.Patch cape;

    public KurumaCapeFeature() {
        super("kurumacape", FeatureCategory.VISUALS);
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
        services.require(Cosmetics.class).register(new Cosmetics.Category("capes", "cosmetics.category.capes"),
            new Cosmetics.Item(id(), nameKey(), descriptionKey(), settingList(), () -> catalog.isEnabled(id()),
                enabled -> catalog.setEnabled(id(), enabled), (Cosmetics.AvatarAppearance) KurumaCapeFeature::apply));
    }

    private static void apply(AvatarRenderState state) {
        var player = Minecraft.getInstance().player;
        if (player == null || state.id != player.getId() || state.skin == null) {
            return;
        }
        var chest = player.getItemBySlot(EquipmentSlot.CHEST);
        if (chest.is(Items.ELYTRA) || chest.has(DataComponents.GLIDER)) {
            return;
        }
        if (cape == null) {
            var id = TEXTURE.id();
            if (id == null) {
                return;
            }
            cape = new PlayerSkin.Patch(Optional.empty(), Optional.of(new ClientAsset.ResourceTexture(id, id)),
                Optional.empty(), Optional.empty());
        }
        state.skin = state.skin.with(cape);
        state.showCape = true;
    }
}

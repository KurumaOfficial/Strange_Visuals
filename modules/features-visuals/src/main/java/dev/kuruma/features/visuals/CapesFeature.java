package dev.kuruma.features.visuals;

import dev.kuruma.api.client.Cosmetics;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.StringSetting;
import dev.kuruma.features.visuals.cape.CapeCatalog;
import dev.kuruma.features.visuals.cape.CapeSkin;
import java.io.IOException;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.core.component.DataComponents;
import net.minecraft.util.Util;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Items;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Picture capes - still and animated - worn from the cosmetics menu on one's own player only,
 * drawn by Minecraft's cape layer (ADR-0236). Every cape of the catalog is an item of the "Capes"
 * category; one cape is worn at a time, and the setting keeps which. Wearing one takes the Kuruma
 * cape off, and putting the Kuruma cape on takes this one off.
 *
 * <p>A cape's texture is made when it is worn and freed when it is taken off, so a worn cape is the
 * only one in video memory.
 */
public final class CapesFeature extends Feature {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/cosmetics");
    private static final String KURUMA_CAPE = "kurumacape";

    private final StringSetting slot = settings().string("cape", "", 64);
    private List<CapeCatalog.Entry> catalog = List.of();
    private FeatureCatalog features;
    private CapeSkin worn;
    private String failed;
    private boolean kurumaWorn;

    public CapesFeature() {
        super("cosmeticcapes", FeatureCategory.VISUALS);
    }

    @Override
    public boolean alwaysEnabled() {
        return true;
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
        try {
            catalog = CapeCatalog.read();
        } catch (IOException | RuntimeException e) {
            LOGGER.error("The cape catalog cannot be read; no capes are offered", e);
            return;
        }
        features = services.require(FeatureCatalog.class);
        var cosmetics = services.require(Cosmetics.class);
        for (CapeCatalog.Entry entry : catalog) {
            cosmetics.register(new Cosmetics.Category("capes", "cosmetics.category.capes"),
                new Cosmetics.Item(entry.id(), "cosmetics.cape." + entry.id(), "cosmetics.cape.desc", List.of(),
                    () -> entry.id().equals(slot.value()), on -> wear(entry, on),
                    (Cosmetics.AvatarAppearance) this::apply));
        }
    }

    @Override
    public void onTick(ServiceRegistry services) {
        sync();
    }

    private void wear(CapeCatalog.Entry entry, boolean on) {
        if (on) {
            slot.set(entry.id());
            if (features != null) {
                features.setEnabled(KURUMA_CAPE, false);
                kurumaWorn = false;
            }
        } else if (entry.id().equals(slot.value())) {
            slot.set("");
        }
        sync();
    }

    /** Follows the setting: frees the worn cape when the setting names another and makes the new one. */
    private void sync() {
        if (features != null) {
            boolean kuruma = features.isEnabled(KURUMA_CAPE);
            if (kuruma && !kurumaWorn && !slot.value().isEmpty()) {
                slot.set("");
            }
            kurumaWorn = kuruma;
        }
        String id = slot.value();
        if (worn != null && worn.entry().id().equals(id) || id.equals(failed)) {
            return;
        }
        release();
        failed = null;
        if (id.isEmpty()) {
            return;
        }
        for (CapeCatalog.Entry entry : catalog) {
            if (entry.id().equals(id)) {
                try {
                    worn = CapeSkin.open(entry);
                } catch (IOException | RuntimeException e) {
                    failed = id;
                    LOGGER.error("Cape '{}' cannot be read; it is not drawn", id, e);
                }
                return;
            }
        }
        failed = id;
        LOGGER.warn("Cape '{}' is not in the catalog; it is not drawn", id);
    }

    private void release() {
        if (worn != null) {
            worn.close();
            worn = null;
        }
    }

    private void apply(AvatarRenderState state) {
        var player = Minecraft.getInstance().player;
        CapeSkin cape = worn;
        if (cape == null || player == null || state.id != player.getId() || state.skin == null) {
            return;
        }
        var chest = player.getItemBySlot(EquipmentSlot.CHEST);
        if (chest.is(Items.ELYTRA) || chest.has(DataComponents.GLIDER)) {
            return;
        }
        cape.update(Util.getMillis());
        state.skin = state.skin.with(cape.patch());
        state.showCape = true;
    }
}

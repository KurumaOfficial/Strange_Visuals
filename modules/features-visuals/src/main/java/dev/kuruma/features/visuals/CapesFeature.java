package dev.kuruma.features.visuals;

import dev.kuruma.api.client.Cosmetics;
import dev.kuruma.api.client.Cosmetics.Category;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.StringSetting;
import dev.kuruma.features.visuals.cape.CapeCatalog;
import dev.kuruma.features.visuals.cape.CapeSkin;
import dev.kuruma.features.visuals.cape.FolderCapes;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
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
 * <p>The player's own PNG and GIF pictures in the capes folder join the list as items named after
 * their files (ADR-0233); the folder is looked at again every two seconds, and an item opens the
 * folder. A cape's texture is made when it is worn and freed when it is taken off, so a worn cape is
 * the only one in video memory.
 */
public final class CapesFeature extends Feature {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/cosmetics");
    private static final String KURUMA_CAPE = "kurumacape";
    private static final String FOLDER_ITEM = "capefolder";
    private static final int RESCAN_TICKS = 40;
    private static final Category CAPES = new Category("capes", "cosmetics.category.capes");

    private final StringSetting slot = settings().string("cape", "", 64);
    private List<CapeCatalog.Entry> catalog = List.of();
    private FeatureCatalog features;
    private Cosmetics cosmetics;
    private Path folder = Path.of("config", "kuruma", "capes");
    private final Map<String, FolderCapes.Cape> folderCapes = new LinkedHashMap<>();
    private long folderPrint = Long.MIN_VALUE;
    private int folderTicks;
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
        cosmetics = services.require(Cosmetics.class);
        folder = Minecraft.getInstance().gameDirectory.toPath().resolve("config").resolve("kuruma").resolve("capes")
            .toAbsolutePath().normalize();
        for (CapeCatalog.Entry entry : catalog) {
            cosmetics.register(CAPES,
                new Cosmetics.Item(entry.id(), "cosmetics.cape." + entry.id(), "cosmetics.cape.desc", List.of(),
                    () -> entry.id().equals(slot.value()), on -> wear(entry.id(), on),
                    (Cosmetics.AvatarAppearance) this::apply));
        }
        cosmetics.register(CAPES, new Cosmetics.Item(FOLDER_ITEM, "cosmetics.cape.folder", "cosmetics.cape.folder.desc",
            List.of(), () -> false, on -> openFolder(), (Cosmetics.AvatarAppearance) state -> { }));
        rescan();
    }

    @Override
    public void onTick(ServiceRegistry services) {
        if (++folderTicks >= RESCAN_TICKS) {
            folderTicks = 0;
            rescan();
        }
        sync();
    }

    /** Opens the capes folder, made first if it is not there. */
    private void openFolder() {
        try {
            Files.createDirectories(folder);
            Util.getPlatform().openPath(folder);
        } catch (IOException | RuntimeException e) {
            LOGGER.warn("The capes folder {} cannot be opened", folder, e);
        }
    }

    /** Makes the list of the player's own capes follow the folder: new files appear, removed ones go. */
    private void rescan() {
        long print = FolderCapes.fingerprint(folder);
        if (print == folderPrint || cosmetics == null) {
            return;
        }
        folderPrint = print;
        List<FolderCapes.Cape> found = FolderCapes.scan(folder);
        for (String id : new ArrayList<>(folderCapes.keySet())) {
            cosmetics.remove(id);
        }
        folderCapes.clear();
        for (FolderCapes.Cape cape : found) {
            if (folderCapes.putIfAbsent(cape.id(), cape) != null) {
                continue;
            }
            cosmetics.register(CAPES, new Cosmetics.Item(cape.id(), "=" + cape.name(), "cosmetics.cape.file.desc",
                List.of(), () -> cape.id().equals(slot.value()), on -> wear(cape.id(), on),
                (Cosmetics.AvatarAppearance) this::apply));
        }
        if (failed != null) {
            failed = null;
        }
        if (worn != null && !catalogHas(worn.entry().id()) && !folderCapes.containsKey(worn.entry().id())) {
            release();
        }
    }

    private boolean catalogHas(String id) {
        for (CapeCatalog.Entry entry : catalog) {
            if (entry.id().equals(id)) {
                return true;
            }
        }
        return false;
    }

    private void wear(String id, boolean on) {
        if (on) {
            slot.set(id);
            if (features != null) {
                features.setEnabled(KURUMA_CAPE, false);
                kurumaWorn = false;
            }
        } else if (id.equals(slot.value())) {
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
        FolderCapes.Cape own = folderCapes.get(id);
        if (own != null) {
            try {
                worn = FolderCapes.open(own);
            } catch (IOException | RuntimeException e) {
                failed = id;
                LOGGER.error("Cape file '{}' cannot be read; it is not drawn", own.file(), e);
            }
            return;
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

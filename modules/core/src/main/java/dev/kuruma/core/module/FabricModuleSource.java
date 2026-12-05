package dev.kuruma.core.module;

import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.fabricmc.loader.api.metadata.CustomValue;
import net.fabricmc.loader.api.entrypoint.EntrypointContainer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Reads the modules of a surface from Fabric entrypoints.
 *
 * <p>A module that cannot be instantiated is reported and skipped: an optional module must never
 * stop the client from starting, and the rest of the modules stay available.
 */
public final class FabricModuleSource implements ModuleSource {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/modules");
    private static final String ROOT_ID = "kuruma";
    private static final String STYLES_KEY = "kuruma:styles";
    private static final String CORE_ID = "kuruma_core";
    private static final String PRODUCT_KEY = "kuruma:product";

    @Override
    public <T> List<Entry<T>> find(Class<T> type, String entrypointKey) {
        List<EntrypointContainer<T>> containers;
        try {
            containers = FabricLoader.getInstance().getEntrypointContainers(entrypointKey, type);
        } catch (RuntimeException e) {
            LOGGER.error("Could not read the entrypoints '{}'; no module contributes to it", entrypointKey, e);
            return List.of();
        }
        List<Entry<T>> entries = new ArrayList<>(containers.size());
        for (EntrypointContainer<T> container : containers) {
            String modId = container.getProvider().getMetadata().getId();
            try {
                entries.add(new Entry<>(modId, container.getEntrypoint()));
            } catch (RuntimeException e) {
                LOGGER.error("Module '{}' failed to provide '{}' and was skipped", modId, entrypointKey, e);
            }
        }
        return entries;
    }

    @Override
    public RootStyles rootStyles() {
        return FabricLoader.getInstance().getModContainer(ROOT_ID).map(root -> {
            CustomValue record = root.getMetadata().getCustomValue(STYLES_KEY);
            String hash = null;
            if (record != null && record.getType() == CustomValue.CvType.OBJECT) {
                CustomValue value = record.getAsObject().get("hash");
                if (value != null && value.getType() == CustomValue.CvType.STRING) {
                    hash = value.getAsString();
                }
            }
            return new RootStyles(true, hash);
        }).orElse(RootStyles.NOT_BUNDLED);
    }

    @Override
    public String productName() {
        return FabricLoader.getInstance().getModContainer(CORE_ID).map(core -> {
            CustomValue value = core.getMetadata().getCustomValue(PRODUCT_KEY);
            return value != null && value.getType() == CustomValue.CvType.STRING && !value.getAsString().isBlank()
                ? value.getAsString().strip() : null;
        }).orElse(ModuleSource.super.productName());
    }

    @Override
    public List<String> moduleIds() {
        List<String> ids = new ArrayList<>();
        for (ModContainer mod : FabricLoader.getInstance().getAllMods()) {
            String id = mod.getMetadata().getId();
            if (id.startsWith("kuruma_")) {
                ids.add(id);
            }
        }
        ids.sort(Comparator.comparing((String id) -> !id.equals(CORE_ID)).thenComparing(Comparator.naturalOrder()));
        return ids;
    }
}

package dev.kuruma.hooks;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackLocationInfo;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.PackSelectionConfig;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.PathPackResources;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackCompatibility;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraft.server.packs.repository.RepositorySource;
import net.minecraft.server.packs.resources.IoSupplier;
import net.minecraft.world.flag.FeatureFlagSet;

/**
 * Gives vanilla's sound engine the client's sounds: built-in resource packs, always on, one for each
 * module that ships {@code assets/kuruma/sounds.json} or {@code assets/kuruma/sounds/}, that show
 * vanilla those of the module and nothing else. Only one module may ship {@code sounds.json} (the
 * bundle forbids duplicate resources); a sound of another module is played by its file. Textures, languages and shaders keep their own loaders, so the
 * pack cannot change how anything else is found. Without Fabric API, mod resources are not in the
 * resource manager otherwise.
 */
public final class SoundPack implements RepositorySource {

    private static final String NAMESPACE = "kuruma";
    private static final String SOUNDS_JSON = "assets/" + NAMESPACE + "/sounds.json";
    private static final String SOUNDS_DIR = "assets/" + NAMESPACE + "/sounds";

    @Override
    public void loadPacks(Consumer<Pack> output) {
        for (ModContainer mod : FabricLoader.getInstance().getAllMods()) {
            if (!mod.getMetadata().getId().startsWith(NAMESPACE)) {
                continue;
            }
            for (Path root : mod.getRootPaths()) {
                if (Files.isRegularFile(root.resolve(SOUNDS_JSON)) || Files.isDirectory(root.resolve(SOUNDS_DIR))) {
                    output.accept(pack(root, mod.getMetadata().getId()));
                    break;
                }
            }
        }
    }

    /** One pack per module that ships sounds. */
    private static Pack pack(Path root, String module) {
        PackLocationInfo location = new PackLocationInfo(module + "_sounds", Component.literal("Kuruma"),
            PackSource.BUILT_IN, Optional.empty());
        Pack.ResourcesSupplier resources = new Pack.ResourcesSupplier() {
            @Override
            public PackResources openPrimary(PackLocationInfo info) {
                return new Sounds(info, root);
            }

            @Override
            public PackResources openFull(PackLocationInfo info, Pack.Metadata metadata) {
                return new Sounds(info, root);
            }
        };
        Pack.Metadata metadata = new Pack.Metadata(Component.literal("Kuruma client sounds"),
            PackCompatibility.COMPATIBLE, FeatureFlagSet.of(), java.util.List.of());
        return new Pack(location, resources, metadata, new PackSelectionConfig(true, Pack.Position.TOP, true));
    }

    private static boolean sound(String path) {
        return path.equals("sounds.json") || path.startsWith("sounds/") || path.equals("sounds");
    }

    /** The module's files limited to its sounds. */
    private static final class Sounds extends PathPackResources {

        Sounds(PackLocationInfo location, Path root) {
            super(location, root);
        }

        @Override
        public IoSupplier<java.io.InputStream> getRootResource(String... path) {
            return null;
        }

        @Override
        public IoSupplier<java.io.InputStream> getResource(PackType type, Identifier id) {
            if (type != PackType.CLIENT_RESOURCES || !NAMESPACE.equals(id.getNamespace()) || !sound(id.getPath())) {
                return null;
            }
            return super.getResource(type, id);
        }

        @Override
        public void listResources(PackType type, String namespace, String path, ResourceOutput output) {
            if (type == PackType.CLIENT_RESOURCES && NAMESPACE.equals(namespace) && sound(path)) {
                super.listResources(type, namespace, path, output);
            }
        }

        @Override
        public Set<String> getNamespaces(PackType type) {
            return type == PackType.CLIENT_RESOURCES ? Set.of(NAMESPACE) : Set.of();
        }
    }
}

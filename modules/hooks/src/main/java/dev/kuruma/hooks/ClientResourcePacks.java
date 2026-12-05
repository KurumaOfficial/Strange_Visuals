package dev.kuruma.hooks;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Predicate;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.fabricmc.loader.api.metadata.CustomValue;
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
 * The client's built-in resource packs, always on: one sound pack for each module that ships
 * {@code assets/kuruma/sounds.json} or {@code assets/kuruma/sounds/}, which shows vanilla's sound engine those of
 * the module and nothing else, and one font pack for each module that ships {@code assets/kuruma/font/}, which shows
 * vanilla only its fonts ({@code font/emoji_*.json}) and the pictures they name ({@code textures/emoji/}): the chat's
 * emoji are glyphs of those fonts, so wrapping, fading and clipping are the game's own.
 *
 * <p>Only one module may ship {@code sounds.json} (the bundle forbids duplicate resources); a sound of another module
 * is played by its file. Textures, languages and shaders keep their own loaders, so a pack cannot change how
 * anything else is found. Without Fabric API, mod resources are not in the resource manager otherwise.
 */
public final class ClientResourcePacks implements RepositorySource {

    private static final String NAMESPACE = "kuruma";
    private static final String SOUNDS_JSON = "assets/" + NAMESPACE + "/sounds.json";
    private static final String SOUNDS_DIR = "assets/" + NAMESPACE + "/sounds";
    private static final String FONT_DIR = "assets/" + NAMESPACE + "/font";
    /** The pack title: the build's product name from the core metadata (ADR-0460), the code name without it. */
    private static final String PRODUCT = FabricLoader.getInstance().getModContainer(NAMESPACE + "_core")
        .map(core -> core.getMetadata().getCustomValue(NAMESPACE + ":product"))
        .filter(value -> value.getType() == CustomValue.CvType.STRING && !value.getAsString().isBlank())
        .map(value -> value.getAsString().strip())
        .orElse("Kuruma");

    @Override
    public void loadPacks(Consumer<Pack> output) {
        for (ModContainer mod : FabricLoader.getInstance().getAllMods()) {
            if (!mod.getMetadata().getId().startsWith(NAMESPACE)) {
                continue;
            }
            for (Path root : mod.getRootPaths()) {
                boolean sounds = Files.isRegularFile(root.resolve(SOUNDS_JSON)) || Files.isDirectory(root.resolve(SOUNDS_DIR));
                boolean fonts = Files.isDirectory(root.resolve(FONT_DIR));
                String id = mod.getMetadata().getId();
                if (sounds) {
                    output.accept(pack(root, id, "_sounds", description("client sounds", id), ClientResourcePacks::sound));
                }
                if (fonts) {
                    output.accept(pack(root, id, "_fonts", description("client fonts", id), ClientResourcePacks::font));
                }
                if (sounds || fonts) {
                    break;
                }
            }
        }
    }

    /** One pack per module and kind of resource it ships. */
    private static Pack pack(Path root, String module, String suffix, String description, Predicate<String> shown) {
        PackLocationInfo location = new PackLocationInfo(module + suffix, Component.literal(PRODUCT),
            PackSource.BUILT_IN, Optional.empty());
        Pack.ResourcesSupplier resources = new Pack.ResourcesSupplier() {
            @Override
            public PackResources openPrimary(PackLocationInfo info) {
                return new Filtered(info, root, shown);
            }

            @Override
            public PackResources openFull(PackLocationInfo info, Pack.Metadata metadata) {
                return new Filtered(info, root, shown);
            }
        };
        Pack.Metadata metadata = new Pack.Metadata(Component.literal(description),
            PackCompatibility.COMPATIBLE, FeatureFlagSet.of(), java.util.List.of());
        return new Pack(location, resources, metadata, new PackSelectionConfig(true, Pack.Position.TOP, true));
    }

    /**
     * The pack's second line: what it holds and the module it comes from, so two modules' packs of
     * one kind do not read the same in the list (ADR-0465), e.g. "Product client sounds · hooks".
     */
    static String description(String kind, String module) {
        return PRODUCT + " " + kind + " · " + moduleLabel(module);
    }

    /** The module id without the namespace prefix, words split by spaces: {@code kuruma_features_visuals} - "features visuals". */
    static String moduleLabel(String module) {
        String bare = module.startsWith(NAMESPACE + "_") ? module.substring(NAMESPACE.length() + 1) : module;
        return bare.replace('_', ' ');
    }

    static boolean sound(String path) {
        return path.equals("sounds.json") || path.startsWith("sounds/") || path.equals("sounds");
    }

    static boolean font(String path) {
        return path.equals("font") || path.startsWith("font/emoji_") || path.equals("textures/emoji")
            || path.startsWith("textures/emoji/");
    }

    /** The module's files limited to those of one kind. */
    private static final class Filtered extends PathPackResources {

        private final Predicate<String> shown;

        Filtered(PackLocationInfo location, Path root, Predicate<String> shown) {
            super(location, root);
            this.shown = shown;
        }

        @Override
        public IoSupplier<java.io.InputStream> getRootResource(String... path) {
            return null;
        }

        @Override
        public IoSupplier<java.io.InputStream> getResource(PackType type, Identifier id) {
            if (type != PackType.CLIENT_RESOURCES || !NAMESPACE.equals(id.getNamespace()) || !shown.test(id.getPath())) {
                return null;
            }
            return super.getResource(type, id);
        }

        @Override
        public void listResources(PackType type, String namespace, String path, ResourceOutput output) {
            if (type == PackType.CLIENT_RESOURCES && NAMESPACE.equals(namespace) && shown.test(path)) {
                super.listResources(type, namespace, path, output);
            }
        }

        @Override
        public Set<String> getNamespaces(PackType type) {
            return type == PackType.CLIENT_RESOURCES ? Set.of(NAMESPACE) : Set.of();
        }
    }
}

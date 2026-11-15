package dev.kuruma.render;

import com.mojang.blaze3d.shaders.ShaderSource;
import com.mojang.blaze3d.shaders.ShaderType;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.resources.Identifier;

/**
 * Supplies the GLSL source of the client's shaders from the module's own class path.
 *
 * <p>Without Fabric API a mod's assets are not part of the resource manager, so vanilla cannot find
 * {@code kuruma:} shaders on its own. The hooks module asks this source whenever vanilla compiles a
 * pipeline - on first use and again after every resource reload - and vanilla keeps doing the
 * compiling and caching itself. Sources are read once and kept for the session.
 */
public final class GuiShaders implements ShaderSource {

    /** The source of every shader in the {@value GuiPipelines#NAMESPACE} namespace. */
    public static final GuiShaders SOURCE = new GuiShaders();

    private final Map<String, String> loaded = new HashMap<>();

    private GuiShaders() {
    }

    /**
     * The source of a {@value GuiPipelines#NAMESPACE} shader, or {@code null} for any other
     * namespace or a shader the module does not ship.
     */
    @Override
    public synchronized String get(Identifier id, ShaderType type) {
        if (!GuiPipelines.NAMESPACE.equals(id.getNamespace())) {
            return null;
        }
        Identifier file = type.idConverter().idToFile(id);
        String path = "/assets/" + file.getNamespace() + '/' + file.getPath();
        return loaded.computeIfAbsent(path, GuiShaders::read);
    }

    private static String read(String path) {
        try (InputStream in = GuiShaders.class.getResourceAsStream(path)) {
            if (in == null) {
                return null;
            }
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new UncheckedIOException("Cannot read shader " + path, e);
        }
    }
}

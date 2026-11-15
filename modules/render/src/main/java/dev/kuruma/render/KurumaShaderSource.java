package dev.kuruma.render;

import com.mojang.blaze3d.shaders.ShaderSource;
import com.mojang.blaze3d.shaders.ShaderType;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Loads the shader sources of the Kuruma pipelines.
 *
 * <p>Blaze3D only preloads shaders of the pipelines that are in the static registry. A pipeline that
 * a mod builds itself has no source in {@code ShaderManager}, so the device must be handed one. This
 * source reads the file from the resource pack directly, exactly where the vanilla loader would look:
 * {@code assets/<namespace>/shaders/<path>.vsh} or {@code .fsh}.
 *
 * <p>Kuruma shaders are deliberately self-contained: no {@code #moj_import}, no preprocessor
 * includes, so the raw text is a complete shader. Sources are cached for the lifetime of the client;
 * a resource reload does not happen without a restart in a normal session.
 */
public final class KurumaShaderSource implements ShaderSource {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/render");
    private static final String SHADER_DIRECTORY = "shaders/";

    private final Map<String, String> cache = new HashMap<>();

    @Override
    public String get(Identifier id, ShaderType type) {
        String key = id + "/" + type.name();
        String cached = cache.get(key);
        if (cached != null) {
            return cached;
        }
        String source = read(id, type);
        if (source == null) {
            LOGGER.error("Missing {} shader source {}", type.name().toLowerCase(), fileOf(id, type));
            return null;
        }
        cache.put(key, source);
        return source;
    }

    private static String read(Identifier id, ShaderType type) {
        Identifier file = fileOf(id, type);
        String path = "/assets/" + file.getNamespace() + "/" + file.getPath();
        try (InputStream stream = KurumaShaderSource.class.getResourceAsStream(path)) {
            if (stream == null) {
                return null;
            }
            return new String(stream.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            LOGGER.error("Could not read shader source {}", file, e);
            return null;
        }
    }

    private static Identifier fileOf(Identifier id, ShaderType type) {
        String extension = type == ShaderType.VERTEX ? ".vsh" : ".fsh";
        return Identifier.fromNamespaceAndPath(id.getNamespace(), SHADER_DIRECTORY + id.getPath() + extension);
    }
}

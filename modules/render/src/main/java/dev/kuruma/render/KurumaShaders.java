package dev.kuruma.render;

import com.mojang.blaze3d.shaders.ShaderSource;
import com.mojang.blaze3d.shaders.ShaderType;
import net.minecraft.resources.Identifier;

/**
 * The client's shader sources, reachable from outside the render module.
 *
 * <p>Blaze3D resolves a pipeline's shaders through {@code ShaderManager}, which only knows the
 * pipelines of the static registry and reads resources through the resource manager. A mod pipeline
 * is therefore unknown to it: the compile at draw time fails with "couldn't find source". Hooks
 * forwards {@code kuruma:} lookups here, and the sources are read from the mod's own class path,
 * exactly like the warm-up does.
 */
public final class KurumaShaders {

    private static final ShaderSource SOURCE = new KurumaShaderSource();

    private KurumaShaders() {
    }

    /** @return the shader text, or {@code null} when the id is not a Kuruma shader */
    public static String source(Identifier id, ShaderType type) {
        return SOURCE.get(id, type);
    }
}

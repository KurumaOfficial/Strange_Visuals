package dev.kuruma.features.client.handsshader;

import com.mojang.blaze3d.framegraph.FrameGraphBuilder;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.resource.CrossFrameResourcePool;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.CachedOrthoProjectionMatrixBuffer;
import net.minecraft.client.renderer.PostChain;
import net.minecraft.client.renderer.PostChainConfig;
import net.minecraft.client.renderer.ShaderManager;
import net.minecraft.client.renderer.UniformValue;
import net.minecraft.resources.Identifier;
import org.joml.Vector4f;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

/**
 * Renders the HandsShader effects through the vanilla 1.21.11 post-chain pipeline.
 *
 * <p>Each frame copies the main colour target into a persistent post-chain target, then runs the
 * selected effect shader with that copy plus the main depth buffer. The depth mask restricts the
 * result to the first-person hand silhouette. Dual mode renders two effects into persistent targets
 * and combines them in a final blend pass. A composite pass applies the effect alpha over the
 * copied base colour, matching Soup's alpha blending without relying on fixed-function blend.</p>
 */
final class HandShaderRenderer {
    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/handsshader");

    private static final Identifier COPY_TARGET = id("hand_copy");
    private static final Identifier SHADER1_TARGET = id("hand_shader1");
    private static final Identifier SHADER2_TARGET = id("hand_shader2");
    private static final Identifier RESULT_TARGET = id("hand_result");
    private static final Identifier SCREENQUAD = Identifier.withDefaultNamespace(
        "core/screenquad"
    );
    private static final Identifier BLIT = Identifier.withDefaultNamespace("post/blit");

    private final HandShaderSettings settings;
    private final Map<HandShaderMode, Identifier> shaderIds = new HashMap<>();
    private final CrossFrameResourcePool resources = new CrossFrameResourcePool(2);
    private PostChain chain;
    private CachedOrthoProjectionMatrixBuffer projectionBuffer;
    private TextureTarget hiddenTarget;
    private GpuTextureView previousColorOverride;
    private GpuTextureView previousDepthOverride;
    private boolean handOverrideActive;
    private boolean dirty = true;
    private boolean broken;

    HandShaderRenderer(HandShaderSettings settings) {
        this.settings = settings;
        for (HandShaderMode mode : HandShaderMode.values()) {
            if (mode != HandShaderMode.NONE) {
                shaderIds.put(
                    mode,
                    Identifier.fromNamespaceAndPath(
                        "kuruma_features_client",
                        "hand/" + mode.name().toLowerCase(Locale.ROOT)
                    )
                );
            }
        }
        settings.all().forEach(setting -> setting.addChangeListener(this::markDirty));
    }

    private static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath("kuruma_features_client", path);
    }

    /**
     * Returns whether the selected configuration hides the hand colour while keeping its depth.
     *
     * <p>Soup keys this behaviour off the main shader selection even when dual mode is active.</p>
     *
     * @return {@code true} when hand colour output must be redirected
     */
    boolean hidesHand() {
        return settings.mainShader() == HandShaderMode.GLASS && settings.glassHideHand();
    }

    /**
     * Redirects hand colour output and clears the hidden target for the current frame.
     */
    void beforeHands() {
        RenderTarget main = mainTarget();
        if (main == null) {
            return;
        }
        ensureHiddenTarget(main);
        previousColorOverride = RenderSystem.outputColorTextureOverride;
        previousDepthOverride = RenderSystem.outputDepthTextureOverride;
        RenderSystem.getDevice()
            .createCommandEncoder()
            .clearColorTexture(hiddenTarget.getColorTexture(), 0);
        RenderSystem.outputColorTextureOverride = hiddenTarget.getColorTextureView();
        handOverrideActive = true;
    }

    /**
     * Restores the previous output overrides without submitting a pass.
     */
    void restoreHands() {
        if (handOverrideActive) {
            RenderSystem.outputColorTextureOverride = previousColorOverride;
            RenderSystem.outputDepthTextureOverride = previousDepthOverride;
            previousColorOverride = null;
            previousDepthOverride = null;
            handOverrideActive = false;
        }
    }

    /**
     * Restores the previous output overrides and submits the post chain.
     */
    void afterHands() {
        restoreHands();
        if (broken) {
            return;
        }
        if (!settings.dualShaderMode() && settings.mainShader() == HandShaderMode.NONE) {
            return;
        }
        RenderTarget main = mainTarget();
        if (main == null) {
            return;
        }
        ensureChain();
        if (chain == null || broken) {
            return;
        }
        try {
            FrameGraphBuilder graph = new FrameGraphBuilder();
            PostChain.TargetBundle targets = PostChain.TargetBundle.of(
                PostChain.MAIN_TARGET_ID,
                graph.importExternal("main", main)
            );
            chain.addToFrame(graph, main.width, main.height, targets);
            graph.execute(resources);
            resources.endFrame();
        } catch (RuntimeException exception) {
            broken = true;
            LOGGER.error("HandsShader post chain failed; disabling the effect", exception);
        }
    }

    private void markDirty() {
        dirty = true;
    }

    private void ensureChain() {
        if (broken || (chain != null && !dirty)) {
            return;
        }
        closeChain();
        if (projectionBuffer == null) {
            projectionBuffer = new CachedOrthoProjectionMatrixBuffer(
                "Kuruma hand shader",
                0.1f,
                1000.0f,
                false
            );
        }
        Minecraft minecraft = Minecraft.getInstance();
        try {
            chain = PostChain.load(
                buildConfig(),
                minecraft.getTextureManager(),
                Set.of(PostChain.MAIN_TARGET_ID),
                PostChain.MAIN_TARGET_ID,
                projectionBuffer
            );
            dirty = false;
        } catch (ShaderManager.CompilationException | RuntimeException exception) {
            broken = true;
            LOGGER.error("Cannot build HandsShader post chain", exception);
        }
    }

    private PostChainConfig buildConfig() {
        boolean dual = settings.dualShaderMode();
        Map<Identifier, PostChainConfig.InternalTarget> targets = new HashMap<>();
        targets.put(COPY_TARGET, persistentTarget());
        List<PostChainConfig.Pass> passes = new ArrayList<>();
        passes.add(copyPass());

        if (dual) {
            HandShaderMode first = settings.shader1();
            HandShaderMode second = settings.shader2();
            targets.put(SHADER1_TARGET, persistentTarget());
            targets.put(SHADER2_TARGET, persistentTarget());
            targets.put(RESULT_TARGET, persistentTarget());
            if (first != HandShaderMode.NONE) {
                passes.add(effectPass(first, SHADER1_TARGET));
            }
            if (second != HandShaderMode.NONE) {
                passes.add(effectPass(second, SHADER2_TARGET));
            }
            Identifier firstInput = first == HandShaderMode.NONE ? COPY_TARGET : SHADER1_TARGET;
            Identifier secondInput = second == HandShaderMode.NONE ? COPY_TARGET : SHADER2_TARGET;
            passes.add(blendPass(firstInput, secondInput));
            passes.add(compositePass(RESULT_TARGET));
        } else {
            targets.put(SHADER1_TARGET, persistentTarget());
            passes.add(effectPass(settings.mainShader(), SHADER1_TARGET));
            passes.add(compositePass(SHADER1_TARGET));
        }
        return new PostChainConfig(targets, passes);
    }

    private static PostChainConfig.InternalTarget persistentTarget() {
        return new PostChainConfig.InternalTarget(
            Optional.empty(),
            Optional.empty(),
            true,
            0
        );
    }

    private PostChainConfig.Pass copyPass() {
        return new PostChainConfig.Pass(
            SCREENQUAD,
            BLIT,
            List.of(new PostChainConfig.TargetInput("In", PostChain.MAIN_TARGET_ID, false, false)),
            COPY_TARGET,
            Map.of(
                "BlitConfig",
                List.of(uniform(1.0f, 1.0f, 1.0f, 1.0f))
            )
        );
    }

    private PostChainConfig.Pass effectPass(HandShaderMode mode, Identifier output) {
        return new PostChainConfig.Pass(
            SCREENQUAD,
            shaderIds.get(mode),
            List.of(
                new PostChainConfig.TargetInput("ColorTexture", COPY_TARGET, false, true),
                new PostChainConfig.TargetInput(
                    "DepthTexture",
                    PostChain.MAIN_TARGET_ID,
                    true,
                    false
                )
            ),
            output,
            Map.of("HandUniforms", handUniforms())
        );
    }

    private PostChainConfig.Pass blendPass(Identifier first, Identifier second) {
        return new PostChainConfig.Pass(
            SCREENQUAD,
            id("hand/blend"),
            List.of(
                new PostChainConfig.TargetInput("Shader1Texture", first, false, true),
                new PostChainConfig.TargetInput("Shader2Texture", second, false, true),
                new PostChainConfig.TargetInput(
                    "DepthTexture",
                    PostChain.MAIN_TARGET_ID,
                    true,
                    false
                )
            ),
            RESULT_TARGET,
            Map.of("HandUniforms", handUniforms())
        );
    }

    private PostChainConfig.Pass compositePass(Identifier effect) {
        return new PostChainConfig.Pass(
            SCREENQUAD,
            id("hand/composite"),
            List.of(
                new PostChainConfig.TargetInput("EffectTexture", effect, false, true),
                new PostChainConfig.TargetInput("BaseTexture", COPY_TARGET, false, true)
            ),
            PostChain.MAIN_TARGET_ID,
            Map.of()
        );
    }

    private List<UniformValue> handUniforms() {
        return List.of(
            rgba(settings.solidColor1()),
            rgba(settings.solidColor2()),
            rgba(settings.smokeColor(), settings.smokeIntensity()),
            rgb(settings.stripesColor1()),
            rgb(settings.stripesColor2()),
            rgb(settings.balatroMainColor()),
            rgb(settings.balatroColor2()),
            rgb(settings.balatroColor3()),
            rgb(settings.balatroColor4()),
            rgba(settings.snowColor()),
            rgba(settings.glowColor(), settings.glowDispersion()),
            uniform(
                settings.gradientSpeed(),
                settings.chromaSpeed(),
                settings.chromaSaturation(),
                settings.chromaBrightness()
            ),
            uniform(
                settings.balatroSpeed(),
                settings.smokeIntensity(),
                settings.smokeSpeed(),
                settings.stripesWidth()
            ),
            uniform(
                settings.stripesSpeed(),
                settings.snowIntensity(),
                settings.snowSpeed(),
                settings.glowRadius()
            ),
            uniform(
                settings.glowPower(),
                settings.glassBlurSize(),
                settings.glassQuality(),
                settings.glassDirection()
            ),
            uniform(
                settings.glassRefraction(),
                settings.glassBrightness(),
                settings.glassBackgroundBlur(),
                settings.blendIntensity()
            ),
            uniform(settings.shader1Strength(), settings.shader2Strength(), 0.0f, 0.0f),
            uniform(
                settings.fillGlow() ? 1.0f : 0.0f,
                settings.glassChromatic() ? 1.0f : 0.0f,
                settings.glassDistortion() ? 1.0f : 0.0f,
                settings.glassHideHand() ? 1.0f : 0.0f
            ),
            uniform(settings.blendMode().ordinal(), 0.0f, 0.0f, 0.0f)
        );
    }

    private static UniformValue rgba(int color) {
        return uniform(
            ((color >> 16) & 0xFF) / 255.0f,
            ((color >> 8) & 0xFF) / 255.0f,
            (color & 0xFF) / 255.0f,
            ((color >>> 24) & 0xFF) / 255.0f
        );
    }

    private static UniformValue rgba(int color, float extra) {
        return uniform(
            ((color >> 16) & 0xFF) / 255.0f,
            ((color >> 8) & 0xFF) / 255.0f,
            (color & 0xFF) / 255.0f,
            extra
        );
    }

    private static UniformValue rgb(int color) {
        return rgba(color, 0.0f);
    }

    private static UniformValue uniform(float x, float y, float z, float w) {
        return new UniformValue.Vec4Uniform(new Vector4f(x, y, z, w));
    }

    private void ensureHiddenTarget(RenderTarget main) {
        if (hiddenTarget == null) {
            hiddenTarget = new TextureTarget(
                "Kuruma hidden hand",
                main.width,
                main.height,
                false
            );
        } else if (hiddenTarget.width != main.width || hiddenTarget.height != main.height) {
            hiddenTarget.resize(main.width, main.height);
        }
    }

    private static RenderTarget mainTarget() {
        Minecraft minecraft = Minecraft.getInstance();
        RenderTarget main = minecraft == null ? null : minecraft.getMainRenderTarget();
        if (main == null || main.width <= 0 || main.height <= 0) {
            return null;
        }
        return main;
    }

    private void closeChain() {
        if (chain != null) {
            chain.close();
            chain = null;
        }
    }

    /**
     * Releases every GPU resource owned by the renderer.
     */
    void close() {
        restoreHands();
        closeChain();
        if (projectionBuffer != null) {
            projectionBuffer.close();
            projectionBuffer = null;
        }
        if (hiddenTarget != null) {
            hiddenTarget.destroyBuffers();
            hiddenTarget = null;
        }
        resources.close();
        dirty = true;
        broken = false;
    }
}

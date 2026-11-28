package dev.kuruma.render;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.OptionalInt;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryStack;

/**
 * The sixth style's first-person item layers (ADR-0178): the item's own quads sent again through
 * a pattern shader masked by the sprite's alpha, a fading trail of the last 14 poses, and an
 * outline painted from a silhouette mask once the world is on the screen. Quads are grouped by
 * the atlas their sprite lives on, so each group samples the right texture. Render thread.
 */
public final class HandSilhouettes {

    /** The pattern painted over the item, in the reference's order. */
    public enum Pattern { NEBULA, STARS, WEB, PLASMA }

    /** Poses kept for each hand's trail. */
    public static final int TRAIL_LENGTH = 14;
    /** Ghosts fainter than this are not drawn. */
    static final float TRAIL_CUTOFF = 0.02f;
    private static final int MAX_BATCHES = 512;
    private static final int OUTLINE_UNIFORM_SIZE = 32;
    private static final VertexFormat FORMAT = DefaultVertexFormat.NEW_ENTITY;
    /** The block and item atlases a sprite can live on, as vanilla names their textures. */
    private static final Identifier BLOCK_ATLAS = Identifier.withDefaultNamespace("textures/atlas/blocks.png");
    private static final Identifier ITEM_ATLAS = Identifier.withDefaultNamespace("textures/atlas/items.png");

    private static final RenderType[] PATTERN_BLOCKS = new RenderType[Pattern.values().length];
    private static final RenderType[] PATTERN_ITEMS = new RenderType[Pattern.values().length];
    private static final RenderType SOLID_BLOCKS;
    private static final RenderType SOLID_ITEMS;
    private static final RenderType MASK_BLOCKS;
    private static final RenderType MASK_ITEMS;
    private static final RenderPipeline OUTLINE = RenderPipeline.builder()
        .withLocation(GuiPipelines.id("pipeline/style6_hand_outline"))
        .withVertexShader("core/screenquad")
        .withFragmentShader(GuiPipelines.id("core/style6_hand_outline"))
        .withSampler("InSampler")
        .withUniform("OutlineParams", UniformType.UNIFORM_BUFFER)
        .withBlend(BlendFunction.TRANSLUCENT)
        .withDepthWrite(false)
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withColorWrite(true, true)
        .withCull(false)
        .withVertexFormat(DefaultVertexFormat.EMPTY, VertexFormat.Mode.TRIANGLES)
        .build();

    static {
        String[] fragments = {"style6_hand_nebula", "style6_hand_stars", "style6_hand_web", "style6_hand_plasma"};
        for (Pattern pattern : Pattern.values()) {
            RenderPipeline pipeline = silhouette(fragments[pattern.ordinal()], true, true);
            PATTERN_BLOCKS[pattern.ordinal()] = type(fragments[pattern.ordinal()] + "_blocks", pipeline, BLOCK_ATLAS);
            PATTERN_ITEMS[pattern.ordinal()] = type(fragments[pattern.ordinal()] + "_items", pipeline, ITEM_ATLAS);
        }
        RenderPipeline solid = silhouette("style6_hand_solid", true, true);
        SOLID_BLOCKS = type("style6_hand_solid_blocks", solid, BLOCK_ATLAS);
        SOLID_ITEMS = type("style6_hand_solid_items", solid, ITEM_ATLAS);
        RenderPipeline mask = silhouette("style6_hand_mask", false, false);
        MASK_BLOCKS = type("style6_hand_mask_blocks", mask, BLOCK_ATLAS);
        MASK_ITEMS = type("style6_hand_mask_items", mask, ITEM_ATLAS);
    }

    private static final ItemStackRenderState[] STATES = {new ItemStackRenderState(), new ItemStackRenderState()};
    private static final Matrix4f[][] TRAIL = new Matrix4f[2][TRAIL_LENGTH];
    private static final int[] TRAIL_HEAD = new int[2];
    private static final int[] TRAIL_SIZE = new int[2];
    private static final boolean[] DRAWN = new boolean[2];
    private static final boolean[] DRAWN_BEFORE = new boolean[2];
    private static final PoseStack GHOST = new PoseStack();
    private static final List<Batch> BATCHES = new ArrayList<>();
    private static final Capture CAPTURE = new Capture();
    private static int usedBatches;
    private static TextureTarget mask;
    private static ByteBufferBuilder maskGeometry;
    private static MultiBufferSource.BufferSource maskBuffers;
    private static boolean maskCleared;
    private static boolean maskDrawn;
    private static GpuBuffer outlineUniform;

    static {
        for (Matrix4f[] hand : TRAIL) {
            for (int i = 0; i < hand.length; i++) {
                hand[i] = new Matrix4f();
            }
        }
    }

    private HandSilhouettes() {
    }

    /**
     * The pattern types, in the order vanilla's buffers must end with them: they are drawn after
     * the item sheets, so the pattern lies over the item and not under it. The trail and the mask
     * stay in the shared buffer: the trail goes under the item, the mask is drawn at once.
     */
    public static List<RenderType> lateFixedTypes() {
        List<RenderType> types = new ArrayList<>();
        for (int i = 0; i < PATTERN_BLOCKS.length; i++) {
            types.add(PATTERN_BLOCKS[i]);
            types.add(PATTERN_ITEMS[i]);
        }
        return types;
    }

    private static RenderPipeline silhouette(String fragment, boolean blend, boolean depthTest) {
        RenderPipeline.Builder builder = RenderPipeline.builder()
            .withLocation(GuiPipelines.id("pipeline/" + fragment))
            .withVertexShader(GuiPipelines.id("core/style6_hand_silhouette"))
            .withFragmentShader(GuiPipelines.id("core/" + fragment))
            .withVertexFormat(FORMAT, VertexFormat.Mode.QUADS)
            .withCull(false)
            .withDepthWrite(false)
            .withDepthTestFunction(depthTest ? DepthTestFunction.LEQUAL_DEPTH_TEST : DepthTestFunction.NO_DEPTH_TEST)
            .withSampler("Sampler0")
            .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
            .withUniform("Projection", UniformType.UNIFORM_BUFFER);
        if (blend) {
            builder.withBlend(BlendFunction.TRANSLUCENT);
        } else {
            builder.withoutBlend();
        }
        return builder.build();
    }

    private static RenderType type(String name, RenderPipeline pipeline, Identifier atlas) {
        return RenderType.create("kuruma_" + name, RenderSetup.builder(pipeline).withTexture("Sampler0", atlas)
            .sortOnUpload().bufferSize(1536).createRenderSetup());
    }

    /** Starts a frame: the layers of the last one have been drawn; a hand not drawn last frame loses its trail. */
    public static void beginFrame() {
        usedBatches = 0;
        maskCleared = false;
        for (int hand = 0; hand < 2; hand++) {
            if (!DRAWN[hand] && DRAWN_BEFORE[hand]) {
                TRAIL_SIZE[hand] = 0;
            }
            DRAWN_BEFORE[hand] = DRAWN[hand];
            DRAWN[hand] = false;
        }
    }

    /**
     * Resolves the item's model for {@code hand} (0 main, 1 off) as vanilla does for the first-person
     * item, into a state kept for that hand. {@code false} when the item has no model to draw.
     */
    public static boolean prepare(int hand, net.minecraft.world.entity.LivingEntity holder, net.minecraft.world.item.ItemStack stack,
                                  net.minecraft.world.item.ItemDisplayContext context) {
        ItemStackRenderState state = STATES[hand];
        Minecraft.getInstance().getItemModelResolver().updateForTopItem(state, stack, context, holder.level(), holder,
            holder.getId() + context.ordinal());
        return !state.isEmpty();
    }

    /**
     * The 16-bit time the pattern shaders read from the light coordinates: milliseconds × 0.2 ×
     * {@code speed}, wrapped, its low byte as block light and its high byte as sky light.
     */
    public static int packedTime(long millis, float speed) {
        long time = (long) (millis * 0.2 * speed) & 65535L;
        int low = (int) (time & 255L);
        int high = (int) (time >> 8 & 255L);
        return low & 65535 | (high & 65535) << 16;
    }

    /** Submits the prepared item of {@code hand} again with {@code pattern}, tinted {@code rgb}, at {@code alpha}. */
    public static void pattern(int hand, PoseStack pose, SubmitNodeCollector collector, Pattern pattern, int rgb, float alpha,
                               int packedTime) {
        CAPTURE.toCollector(collector, PATTERN_BLOCKS[pattern.ordinal()], PATTERN_ITEMS[pattern.ordinal()], rgb, alpha, packedTime);
        STATES[hand].submit(pose, CAPTURE, 0, OverlayTexture.NO_OVERLAY, 0);
    }

    /**
     * Draws the trail of {@code hand} from its oldest kept pose to the newest, each ghost at
     * {@code density × length^(i+1)} alpha (at most 1), then keeps the current pose.
     */
    public static void trail(int hand, PoseStack pose, SubmitNodeCollector collector, int rgb, float length, float density) {
        DRAWN[hand] = true;
        Matrix4f[] ring = TRAIL[hand];
        for (int i = TRAIL_SIZE[hand] - 1; i >= 0; i--) {
            float alpha = ghostAlpha(density, length, i);
            if (alpha < 0) {
                continue;
            }
            GHOST.last().pose().set(ring[(TRAIL_HEAD[hand] + i) % TRAIL_LENGTH]);
            CAPTURE.toCollector(collector, SOLID_BLOCKS, SOLID_ITEMS, rgb, alpha, 0);
            STATES[hand].submit(GHOST, CAPTURE, 0, OverlayTexture.NO_OVERLAY, 0);
        }
        TRAIL_HEAD[hand] = (TRAIL_HEAD[hand] + TRAIL_LENGTH - 1) % TRAIL_LENGTH;
        ring[TRAIL_HEAD[hand]].set(pose.last().pose());
        TRAIL_SIZE[hand] = Math.min(TRAIL_SIZE[hand] + 1, TRAIL_LENGTH);
    }

    /** The alpha of the ghost {@code index} poses back, or -1 when it is too faint to draw. */
    static float ghostAlpha(float density, float length, int index) {
        float alpha = density * (float) Math.pow(length, index + 1);
        if (alpha < TRAIL_CUTOFF) {
            return -1;
        }
        return Math.min(alpha, 1.0f);
    }

    /** Forgets the trail of {@code hand}: the trail is off or the hand holds nothing. */
    public static void clearTrail(int hand) {
        TRAIL_SIZE[hand] = 0;
    }

    /** Draws the prepared item of {@code hand} into the silhouette mask now, for the outline. */
    public static void mask(int hand, PoseStack pose) {
        RenderTarget main = Minecraft.getInstance().getMainRenderTarget();
        if (main.getColorTexture() == null) {
            return;
        }
        int width = Math.max(main.width, 1);
        int height = Math.max(main.height, 1);
        if (mask == null) {
            mask = new TextureTarget("kuruma hand silhouette", width, height, false);
            maskGeometry = new ByteBufferBuilder(2048);
            maskBuffers = MultiBufferSource.immediate(maskGeometry);
        } else if (mask.width != width || mask.height != height) {
            mask.resize(width, height);
        }
        if (!maskCleared) {
            RenderSystem.getDevice().createCommandEncoder().clearColorTexture(mask.getColorTexture(), 0);
            maskCleared = true;
        }
        RenderSystem.outputColorTextureOverride = mask.getColorTextureView();
        RenderSystem.outputDepthTextureOverride = null;
        try {
            CAPTURE.toBuffers(maskBuffers, MASK_BLOCKS, MASK_ITEMS);
            STATES[hand].submit(pose, CAPTURE, 0, OverlayTexture.NO_OVERLAY, 0);
            maskBuffers.endBatch();
        } finally {
            RenderSystem.outputColorTextureOverride = null;
            RenderSystem.outputDepthTextureOverride = null;
        }
        maskDrawn = true;
    }

    /** Paints the outline of this frame's mask over the screen in {@code rgb}, if a mask was drawn. */
    public static void compositeOutline(int rgb) {
        if (!maskDrawn) {
            return;
        }
        maskDrawn = false;
        RenderTarget main = Minecraft.getInstance().getMainRenderTarget();
        if (main.getColorTextureView() == null || mask == null || mask.getColorTextureView() == null) {
            return;
        }
        CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
        if (outlineUniform == null) {
            outlineUniform = RenderSystem.getDevice().createBuffer(() -> "kuruma hand outline uniforms",
                GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST, OUTLINE_UNIFORM_SIZE);
        }
        try (MemoryStack stack = MemoryStack.stackPush()) {
            Std140Builder builder = Std140Builder.onStack(stack, OUTLINE_UNIFORM_SIZE);
            builder.putVec4((rgb >> 16 & 0xFF) / 255.0f, (rgb >> 8 & 0xFF) / 255.0f, (rgb & 0xFF) / 255.0f, 1.0f);
            builder.putVec4(main.width, main.height, 0.0f, 0.0f);
            encoder.writeToBuffer(outlineUniform.slice(), builder.get());
        }
        try (RenderPass pass = encoder.createRenderPass(() -> "kuruma hand outline", main.getColorTextureView(),
            OptionalInt.empty())) {
            pass.setPipeline(OUTLINE);
            pass.setUniform("OutlineParams", outlineUniform);
            pass.bindTexture("InSampler", mask.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
            pass.draw(0, 3);
        }
    }

    private static Batch batch() {
        if (usedBatches == BATCHES.size()) {
            if (usedBatches == MAX_BATCHES) {
                return null;
            }
            BATCHES.add(new Batch());
        }
        return BATCHES.get(usedBatches++);
    }

    /** Quads of one atlas with one colour and light, drawn when the collector draws its custom geometry. */
    private static final class Batch implements SubmitNodeCollector.CustomGeometryRenderer {

        final List<BakedQuad> quads = new ArrayList<>();
        float red;
        float green;
        float blue;
        float alpha;
        int light;

        @Override
        public void render(PoseStack.Pose pose, com.mojang.blaze3d.vertex.VertexConsumer vertices) {
            for (int i = 0; i < quads.size(); i++) {
                vertices.putBulkData(pose, quads.get(i), red, green, blue, alpha, light, OverlayTexture.NO_OVERLAY);
            }
        }
    }

    /**
     * Stands in for the collector while an item state submits itself: takes the quads of each
     * layer, with the layer's transform already on the pose, and sends them on as silhouette
     * geometry. Special models (shields, chests, heads) have no quads and draw nothing here.
     */
    private static final class Capture implements SubmitNodeCollector {

        private SubmitNodeCollector collector;
        private MultiBufferSource buffers;
        private RenderType blocks;
        private RenderType items;
        private float red;
        private float green;
        private float blue;
        private float alpha;
        private int light;

        void toCollector(SubmitNodeCollector target, RenderType blocksType, RenderType itemsType, int rgb, float alpha,
                         int light) {
            collector = target;
            buffers = null;
            blocks = blocksType;
            items = itemsType;
            red = (rgb >> 16 & 0xFF) / 255.0f;
            green = (rgb >> 8 & 0xFF) / 255.0f;
            blue = (rgb & 0xFF) / 255.0f;
            this.alpha = alpha;
            this.light = light;
        }

        void toBuffers(MultiBufferSource target, RenderType blocksType, RenderType itemsType) {
            collector = null;
            buffers = target;
            blocks = blocksType;
            items = itemsType;
            red = 1.0f;
            green = 1.0f;
            blue = 1.0f;
            alpha = 1.0f;
            light = 0;
        }

        @Override
        public void submitItem(PoseStack pose, net.minecraft.world.item.ItemDisplayContext context, int vanillaLight, int overlay,
                               int outline, int[] tints, List<BakedQuad> quads, RenderType renderType,
                               ItemStackRenderState.FoilType foil) {
            if (quads.isEmpty()) {
                return;
            }
            send(pose, quads, true);
            send(pose, quads, false);
        }

        private void send(PoseStack pose, List<BakedQuad> quads, boolean blockAtlas) {
            if (buffers != null) {
                com.mojang.blaze3d.vertex.VertexConsumer vertices = null;
                for (int i = 0; i < quads.size(); i++) {
                    BakedQuad quad = quads.get(i);
                    if (onBlockAtlas(quad) == blockAtlas) {
                        if (vertices == null) {
                            vertices = buffers.getBuffer(blockAtlas ? blocks : items);
                        }
                        vertices.putBulkData(pose.last(), quad, red, green, blue, alpha, light, OverlayTexture.NO_OVERLAY);
                    }
                }
                return;
            }
            Batch batch = null;
            for (int i = 0; i < quads.size(); i++) {
                BakedQuad quad = quads.get(i);
                if (onBlockAtlas(quad) == blockAtlas) {
                    if (batch == null) {
                        batch = batch();
                        if (batch == null) {
                            return;
                        }
                        batch.quads.clear();
                        batch.red = red;
                        batch.green = green;
                        batch.blue = blue;
                        batch.alpha = alpha;
                        batch.light = light;
                    }
                    batch.quads.add(quad);
                }
            }
            if (batch != null) {
                collector.submitCustomGeometry(pose, blockAtlas ? blocks : items, batch);
            }
        }

        private static boolean onBlockAtlas(BakedQuad quad) {
            return BLOCK_ATLAS.equals(quad.sprite().atlasLocation());
        }

        @Override
        public net.minecraft.client.renderer.OrderedSubmitNodeCollector order(int order) {
            return this;
        }

        @Override
        public void submitShadow(PoseStack pose, float radius,
                                 List<net.minecraft.client.renderer.entity.state.EntityRenderState.ShadowPiece> pieces) {
        }

        @Override
        public void submitNameTag(PoseStack pose, net.minecraft.world.phys.Vec3 position, int offset,
                                  net.minecraft.network.chat.Component text, boolean seeThrough, int light, double distance,
                                  net.minecraft.client.renderer.state.CameraRenderState camera) {
        }

        @Override
        public void submitText(PoseStack pose, float x, float y, net.minecraft.util.FormattedCharSequence text, boolean shadow,
                               net.minecraft.client.gui.Font.DisplayMode mode, int light, int color, int background, int outline) {
        }

        @Override
        public void submitFlame(PoseStack pose, net.minecraft.client.renderer.entity.state.EntityRenderState state,
                                org.joml.Quaternionf rotation) {
        }

        @Override
        public void submitLeash(PoseStack pose, net.minecraft.client.renderer.entity.state.EntityRenderState.LeashState leash) {
        }

        @Override
        public <S> void submitModel(net.minecraft.client.model.Model<? super S> model, S state, PoseStack pose, RenderType type,
                                    int light, int overlay, int color, net.minecraft.client.renderer.texture.TextureAtlasSprite sprite,
                                    int outline, net.minecraft.client.renderer.feature.ModelFeatureRenderer.CrumblingOverlay crumbling) {
        }

        @Override
        public void submitModelPart(net.minecraft.client.model.geom.ModelPart part, PoseStack pose, RenderType type, int light,
                                    int overlay, net.minecraft.client.renderer.texture.TextureAtlasSprite sprite, boolean sheeted,
                                    boolean foil, int color,
                                    net.minecraft.client.renderer.feature.ModelFeatureRenderer.CrumblingOverlay crumbling, int outline) {
        }

        @Override
        public void submitBlock(PoseStack pose, net.minecraft.world.level.block.state.BlockState state, int light, int overlay,
                                int outline) {
        }

        @Override
        public void submitMovingBlock(PoseStack pose, net.minecraft.client.renderer.block.MovingBlockRenderState state) {
        }

        @Override
        public void submitBlockModel(PoseStack pose, RenderType type, net.minecraft.client.renderer.block.model.BlockStateModel model,
                                     float red, float green, float blue, int light, int overlay, int outline) {
        }

        @Override
        public void submitCustomGeometry(PoseStack pose, RenderType type, CustomGeometryRenderer renderer) {
        }

        @Override
        public void submitParticleGroup(ParticleGroupRenderer renderer) {
        }
    }
}

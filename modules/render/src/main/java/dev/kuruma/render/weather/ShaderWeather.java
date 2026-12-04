package dev.kuruma.render.weather;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.SourceFactor;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuSampler;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.VertexFormat;
import dev.kuruma.api.client.OverrideSlots.SeasonLook;
import dev.kuruma.api.client.OverrideSlots.ShaderWeatherLook;
import dev.kuruma.api.client.OverrideSlots.WeatherDetail;
import dev.kuruma.api.client.OverrideSlots.WeatherLevels;
import dev.kuruma.api.client.OverrideSlots.WeatherSpecial;
import dev.kuruma.render.frame.FrameDepth;
import dev.kuruma.render.frame.FrameScratch;
import dev.kuruma.render.frame.NoiseAtlas;
import dev.kuruma.render.frame.Surface;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.level.biome.Biome;
import org.joml.Matrix4f;
import org.joml.Vector3d;
import org.joml.Vector4f;

/**
 * The shader weather (ADR-0369): the reference's five weather shaders, fed by the client's own weather state. In the late
 * world stage ({@link dev.kuruma.api.client.LatePasses.Stage#LAYERS}) it runs, over the world image and its depth:
 * <ol>
 *   <li>{@code weather_scene} (full size): wet ground, puddles with ripples and reflections, snow cover, the clouds that
 *       stand in for the sky, the haze; it reads the main target's colour and writes a scratch texture;</li>
 *   <li>{@code weather_volume} (a fraction of the size): downpour and snow as particles in a lattice that rides the wind, found by
 *       a ray march in each pixel, and, in a quarter of that size, the blizzard's ground drift;</li>
 *   <li>{@code weather_merge}: the scene, the particles and the haze together into the main target, particles only where the
 *       world's depth agrees, so that they do not spill over the edge of a wall; and the strike's bolt on top.</li>
 * </ol>
 * After the hand, {@link #post} runs {@code weather_post} over the finished image: the weather's grading, the vignette of a
 * storm and the drops on the camera. Nothing is made until there is weather to show: no weather, no passes and no
 * textures (the column map and the noise atlas are given back a few seconds after it has gone). Textures of the passes come
 * from {@link FrameScratch} and are given back as soon as the pass has used them. Render thread only.
 */
public final class ShaderWeather {

    private static final String SHADERS = "/assets/kuruma/shaders/core/";
    private static final String SCENE_BLOCK = "WeatherScene";
    private static final String VOLUME_BLOCK = "WeatherVolume";
    private static final String MERGE_BLOCK = "WeatherMerge";
    private static final String POST_BLOCK = "WeatherPost";
    private static final String BOLT_BLOCK = "WeatherBolt";
    /** A world with nothing to show for this many frames lets go of its textures. */
    private static final int IDLE_FRAMES = 240;
    private static final float THRESHOLD = 0.003f;
    private static final int SPLASHES = 16;
    private static final float SPLASH_LIFE = 1.4f;
    private static final double STEP_LENGTH = 0.9;

    private static net.minecraft.resources.Identifier id(String path) {
        return net.minecraft.resources.Identifier.fromNamespaceAndPath("kuruma", path);
    }

    private static RenderPipeline.Builder screen(String name) {
        return RenderPipeline.builder().withLocation(id("pipeline/" + name))
            .withVertexShader("core/screenquad").withFragmentShader(id("core/" + name))
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false).withoutBlend()
            .withVertexFormat(DefaultVertexFormat.EMPTY, VertexFormat.Mode.TRIANGLES);
    }

    private static final RenderPipeline SCENE = screen("weather_scene").withUniform(SCENE_BLOCK, UniformType.UNIFORM_BUFFER)
        .withSampler("SceneColor").withSampler("SceneDepth").withSampler("TerrainDepth").withSampler("Heights")
        .withSampler("Tracks").withSampler("TrackCoarse").withSampler("NoiseAtlas").build();
    private static final RenderPipeline VOLUME = screen("weather_volume").withUniform(VOLUME_BLOCK, UniformType.UNIFORM_BUFFER)
        .withSampler("SceneDepth").withSampler("Heights").withSampler("Lightmap").withSampler("NoiseAtlas").build();
    private static final RenderPipeline MERGE = screen("weather_merge").withUniform(MERGE_BLOCK, UniformType.UNIFORM_BUFFER)
        .withSampler("SceneColor").withSampler("SceneDepth").withSampler("Volume").withSampler("Fog").build();
    private static final RenderPipeline POST = screen("weather_post").withUniform(POST_BLOCK, UniformType.UNIFORM_BUFFER)
        .withSampler("SceneColor").build();
    private static final RenderPipeline BOLT = RenderPipeline.builder().withLocation(id("pipeline/weather_bolt"))
        .withVertexShader(id("core/weather_bolt")).withFragmentShader(id("core/weather_bolt"))
        .withUniform(BOLT_BLOCK, UniformType.UNIFORM_BUFFER)
        .withBlend(new BlendFunction(SourceFactor.ONE, DestFactor.ONE))
        .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST).withDepthWrite(false).withCull(false)
        .withVertexFormat(DefaultVertexFormat.POSITION_TEX, VertexFormat.Mode.QUADS).build();

    private static final WeatherState STATE = new WeatherState(0x77EA7E5L);
    private static final WeatherState.Wanted WANTED = new WeatherState.Wanted();
    private static final ColumnMap COLUMNS = new ColumnMap();
    private static final Matrix4f INVERSE = new Matrix4f();
    private static final Vector4f TEMP_A = new Vector4f();
    private static final Vector4f TEMP_B = new Vector4f();
    private static final BlockPos.MutableBlockPos PROBE = new BlockPos.MutableBlockPos();
    private static final double[] SPLASH_X = new double[SPLASHES];
    private static final double[] SPLASH_Y = new double[SPLASHES];
    private static final double[] SPLASH_Z = new double[SPLASHES];
    private static final double[] SPLASH_AT = new double[SPLASHES];

    private static Std140Block scene;
    private static Std140Block volumeParticles;
    private static Std140Block volumeFog;
    private static Std140Block merge;
    private static Std140Block post;
    private static Std140Block bolt;
    private static GpuBuffer sceneBuffer;
    private static GpuBuffer particlesBuffer;
    private static GpuBuffer fogBuffer;
    private static GpuBuffer mergeBuffer;
    private static GpuBuffer postBuffer;
    private static GpuBuffer boltBuffer;
    private static GpuTexture dummy;
    private static GpuTextureView dummyView;
    private static ByteBufferBuilder boltBytes;
    private static NoiseAtlas.Lease noise;
    private static FrameDepth.Lease terrain;
    private static SnowTracks tracks;
    private static final TrackTextures TRACK_TEXTURES = new TrackTextures();
    private static float trackSampleIn;
    private static float mobSampleIn;
    private static int trackIdle;
    private static boolean footprints;
    private static final WeatherState.Ground GROUND = (x, z) -> COLUMNS.topAt(x, z);
    private static long lastNanos = System.nanoTime();
    private static int idle;
    private static int splashNext;
    private static int splashCount;
    private static double stepX;
    private static double stepZ;
    private static float lens;
    private static boolean postWanted;
    private static boolean ownClouds;

    private ShaderWeather() {
    }

    /**
     * Whether the weather's own cloud deck covers the sky now, so vanilla's clouds stay out: they would show through the deck's
     * gaps as blocks (ADR-0369). Read by the cloud draw, which comes before this pass in the frame: it follows the last frame.
     */
    public static boolean ownsClouds() {
        return ownClouds;
    }

    /** Whether the weather shows something now (the pass would draw); the hook asks before it spends anything else. */
    static boolean showing() {
        return STATE.downpour > THRESHOLD || STATE.storm > THRESHOLD || STATE.snow > THRESHOLD || STATE.blizzard > THRESHOLD
            || STATE.wet > THRESHOLD || STATE.cover > THRESHOLD || STATE.flash > THRESHOLD || STATE.spooky > THRESHOLD
            || STATE.autumn > THRESHOLD;
    }

    /**
     * The late stage's pass: draws the weather over the main target's world image.
     *
     * @param shown the weather the client shows, or null for the level's own
     * @param viewProjection this frame's camera-relative projection times view
     * @param camera this frame's camera position
     */
    public static void layers(RenderTarget target, ShaderWeatherLook look, WeatherLevels shown, Matrix4f viewProjection,
                              Vector3d camera) {
        Minecraft minecraft = Minecraft.getInstance();
        ClientLevel level = minecraft.level;
        GpuTextureView color = target.getColorTextureView();
        GpuTextureView depth = target.getDepthTextureView();
        if (level == null || color == null || depth == null || target.width <= 0 || target.height <= 0) {
            return;
        }
        long now = System.nanoTime();
        float seconds = (float) Math.min((now - lastNanos) / 1.0e9, 1.0);
        lastNanos = now;
        wanted(level, look, shown, camera);
        STATE.step(seconds, WANTED, camera.x, camera.z);
        ownClouds = look.clouds()
            && Math.max(STATE.downpour * 0.8f + STATE.storm * 0.2f, STATE.snow * 0.86f + STATE.blizzard * 0.14f) > 0.05f
            || STATE.spooky > 0.05f || STATE.autumnSky() > 0.05f && autumnCover(look.season()) > 0.05f;
        postWanted = false;
        if (!showing()) {
            footprints = false;
            if (++idle == IDLE_FRAMES) {
                idleRelease();
            }
            return;
        }
        idle = 0;
        PROBE.set(camera.x, camera.y, camera.z);
        boolean indoor = !level.canSeeSky(PROBE);
        float partial = minecraft.getDeltaTracker().getGameTimeDeltaPartialTick(false);
        COLUMNS.update(level, camera.x, camera.z, seconds);
        if (noise == null) {
            noise = NoiseAtlas.request();
        }
        GpuTextureView noiseView = NoiseAtlas.view();
        GpuTextureView heights = COLUMNS.view();
        if (noiseView == null || heights == null) {
            return;
        }
        SeasonLook season = look.season();
        footprints(minecraft, level, season, camera, seconds);
        STATE.wisps(seconds, camera.x, camera.y, camera.z, season.wisps(), GROUND);
        boolean surface = STATE.wet > THRESHOLD || STATE.cover > THRESHOLD || STATE.flash > THRESHOLD
            || STATE.autumn > THRESHOLD && season.touchesSurface() || STATE.wispCount > 0;
        if (surface && terrain == null) {
            terrain = FrameDepth.request(FrameDepth.Point.TERRAIN);
        } else if (!surface && terrain != null) {
            terrain.close();
            terrain = null;
        }
        GpuTextureView terrainView = surface ? FrameDepth.view(FrameDepth.Point.TERRAIN) : null;
        GpuDevice device = RenderSystem.getDevice();
        make(device);
        splashes(minecraft, camera);
        thunder(level);
        lens += ((look.lens() && STATE.downpour > 0.25f && !indoor ? STATE.downpour : 0.0f) - lens)
            * Math.min(1.0f, seconds * (STATE.downpour > 0.25f ? 0.6f : 0.12f));
        postWanted = true;

        viewProjection.invert(INVERSE);
        float pixelAngle = pixelAngle(target.height);
        int scale = switch (look.detail()) {
            case FULL -> 1;
            case HALF -> 2;
            case QUARTER -> 4;
        };
        int fogDown = scale * 2;
        boolean particles = STATE.downpour > THRESHOLD || STATE.snow > THRESHOLD || STATE.spooky > THRESHOLD
            || STATE.autumn > THRESHOLD;
        boolean haze = STATE.blizzard > THRESHOLD || STATE.spooky > THRESHOLD || STATE.autumnSky() > THRESHOLD;
        float sunAngle = minecraft.gameRenderer.getMainCamera().attributeProbe().getValue(EnvironmentAttributes.SUN_ANGLE, partial)
            * Mth.DEG_TO_RAD;
        Sky sky = sky(minecraft, level, partial, sunAngle);

        postSeason(season, sky);
        writeScene(look, viewProjection, camera, sky, indoor, surface, terrainView != null, target.width, target.height);
        writeVolume(volumeParticles, 0, look, camera, sky, scale, fogDown, pixelAngle, indoor);
        writeVolume(volumeFog, 1, look, camera, sky, scale, fogDown, pixelAngle, indoor);
        merge.bytes();
        merge.putMat4(merge.offset("InvViewProj"), INVERSE);
        merge.f("Scale", scale);
        merge.f("FogDown", fogDown);
        merge.f("FogPass", haze ? 1.0f : 0.0f);
        merge.f("Downpour", STATE.downpour);

        CommandEncoder encoder = device.createCommandEncoder();
        encoder.writeToBuffer(sceneBuffer.slice(), scene.bytes());
        encoder.writeToBuffer(particlesBuffer.slice(), volumeParticles.bytes());
        encoder.writeToBuffer(fogBuffer.slice(), volumeFog.bytes());
        encoder.writeToBuffer(mergeBuffer.slice(), merge.bytes());

        GpuSampler nearest = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
        GpuTextureView lightmap = minecraft.gameRenderer.lightTexture().getTextureView();
        int width = target.width;
        int height = target.height;
        Surface image = FrameScratch.take(width, height, TextureFormat.RGBA8);
        Surface volume = null;
        Surface fog = null;
        try {
            try (RenderPass pass = encoder.createRenderPass(() -> "kuruma weather scene", image.view(), OptionalInt.empty())) {
                pass.setPipeline(SCENE);
                pass.bindTexture("SceneColor", color, nearest);
                pass.bindTexture("SceneDepth", depth, nearest);
                pass.bindTexture("TerrainDepth", terrainView != null ? terrainView : depth, nearest);
                pass.bindTexture("Heights", heights, nearest);
                pass.bindTexture("Tracks", footprints ? TRACK_TEXTURES.fine() : dummyView, nearest);
                pass.bindTexture("TrackCoarse", footprints ? TRACK_TEXTURES.coarse() : dummyView, nearest);
                pass.bindTexture("NoiseAtlas", noiseView, NoiseAtlas.sampler());
                pass.setUniform(SCENE_BLOCK, sceneBuffer);
                pass.draw(0, 3);
            }
            if (particles || haze) {
                volume = FrameScratch.take(ceil(width, scale), ceil(height, scale), TextureFormat.RGBA8);
                try (RenderPass pass = encoder.createRenderPass(() -> "kuruma weather particles", volume.view(),
                    OptionalInt.empty())) {
                    pass.setPipeline(VOLUME);
                    bindVolume(pass, depth, heights, lightmap, noiseView, nearest);
                    pass.setUniform(VOLUME_BLOCK, particlesBuffer);
                    pass.draw(0, 3);
                }
            }
            if (haze) {
                fog = FrameScratch.take(ceil(width, fogDown), ceil(height, fogDown), TextureFormat.RGBA8);
                try (RenderPass pass = encoder.createRenderPass(() -> "kuruma weather haze", fog.view(), OptionalInt.empty())) {
                    pass.setPipeline(VOLUME);
                    bindVolume(pass, depth, heights, lightmap, noiseView, nearest);
                    pass.setUniform(VOLUME_BLOCK, fogBuffer);
                    pass.draw(0, 3);
                }
            }
            if (volume == null) {
                // Nothing falls: the scene is the picture; a copy is all it takes.
                encoder.copyTextureToTexture(image.texture(), target.getColorTexture(), 0, 0, 0, 0, 0, width, height);
            } else {
                try (RenderPass pass = encoder.createRenderPass(() -> "kuruma weather merge", color, OptionalInt.empty())) {
                    pass.setPipeline(MERGE);
                    pass.bindTexture("SceneColor", image.view(), nearest);
                    pass.bindTexture("SceneDepth", depth, nearest);
                    pass.bindTexture("Volume", volume.view(), nearest);
                    pass.bindTexture("Fog", (fog != null ? fog : volume).view(), nearest);
                    pass.setUniform(MERGE_BLOCK, mergeBuffer);
                    pass.draw(0, 3);
                }
            }
        } finally {
            FrameScratch.give(image);
            if (volume != null) {
                FrameScratch.give(volume);
            }
            if (fog != null) {
                FrameScratch.give(fog);
            }
        }
        drawBolt(encoder, color, depth, viewProjection, camera);
    }

    private static int ceil(int size, int scale) {
        return Math.max(1, (size + scale - 1) / scale);
    }

    private static void bindVolume(RenderPass pass, GpuTextureView depth, GpuTextureView heights, GpuTextureView lightmap,
                                   GpuTextureView noiseView, GpuSampler nearest) {
        pass.bindTexture("SceneDepth", depth, nearest);
        pass.bindTexture("Heights", heights, nearest);
        pass.bindTexture("Lightmap", lightmap, nearest);
        pass.bindTexture("NoiseAtlas", noiseView, NoiseAtlas.sampler());
    }

    /**
     * The last pass of the frame, after the hand: the weather's grading, the vignette and the drops on the camera, over the
     * finished image. Does nothing when the late pass did not run this frame.
     */
    public static void post(RenderTarget target) {
        GpuTextureView color = target.getColorTextureView();
        if (!postWanted || color == null || post == null || target.width <= 0 || target.height <= 0) {
            return;
        }
        post.bytes();
        post.f("Time", (float) STATE.clock);
        post.f("Downpour", STATE.downpour);
        post.f("Storm", STATE.storm);
        post.f("Snow", STATE.snow);
        post.f("Blizzard", STATE.blizzard);
        post.f("Flash", STATE.flash);
        post.v3("FlashColor", WeatherState.FLASH_COLOR[0], WeatherState.FLASH_COLOR[1], WeatherState.FLASH_COLOR[2]);
        post.f("Lens", lens);
        post.f("Spooky", STATE.spooky);
        post.f("AutumnSky", STATE.autumnSky());
        post.f("AutumnGlow", postGlow);
        post.f("AutumnLite", postLite);
        post.f("AutumnLight", postLight);
        GpuDevice device = RenderSystem.getDevice();
        CommandEncoder encoder = device.createCommandEncoder();
        encoder.writeToBuffer(postBuffer.slice(), post.bytes());
        Surface copy = FrameScratch.take(target.width, target.height, TextureFormat.RGBA8);
        try {
            encoder.copyTextureToTexture(target.getColorTexture(), copy.texture(), 0, 0, 0, 0, 0, target.width, target.height);
            try (RenderPass pass = encoder.createRenderPass(() -> "kuruma weather post", color, OptionalInt.empty())) {
                pass.setPipeline(POST);
                pass.bindTexture("SceneColor", copy.view(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
                pass.setUniform(POST_BLOCK, postBuffer);
                pass.draw(0, 3);
            }
        } finally {
            FrameScratch.give(copy);
        }
    }

    /** What the game says the weather is: the preset's levels, else the level's own, and the biome's downpour or snow. */
    private static void wanted(ClientLevel level, ShaderWeatherLook look, WeatherLevels shown, Vector3d camera) {
        WeatherState.Wanted w = WANTED;
        w.strength = look.strength();
        w.wind = look.wind();
        w.blizzard = look.special() == WeatherSpecial.BLIZZARD;
        w.spooky = look.special() == WeatherSpecial.HALLOWEEN;
        w.autumn = look.special() == WeatherSpecial.AUTUMN;
        if (w.spooky) {
            // Halloween is dry whatever the level says.
            w.precipitation = 0.0f;
            w.thunder = 0.0f;
            w.snowing = false;
        } else if (w.autumn) {
            // Autumn showers by the schedule of the time feature (the shown weather), never by the level's.
            w.precipitation = shown == null ? 0.0f : shown.precipitation();
            w.thunder = 0.0f;
            w.snowing = false;
        } else if (w.blizzard) {
            w.precipitation = 1.0f;
            w.thunder = 0.0f;
            w.snowing = true;
        } else if (shown != null) {
            w.precipitation = shown.precipitation();
            w.thunder = shown.thunder();
            w.snowing = shown.snow();
        } else {
            w.precipitation = level.getRainLevel(1.0f);
            w.thunder = level.getThunderLevel(1.0f);
            PROBE.set(camera.x, camera.y, camera.z);
            w.snowing = w.precipitation > 0.0f
                && level.getBiome(PROBE).value().getPrecipitationAt(PROBE, level.getSeaLevel()) == Biome.Precipitation.SNOW;
        }
    }

    /** The values of the sky this frame. */
    private static final class Sky {
        float skyR;
        float skyG;
        float skyB;
        float fogR;
        float fogG;
        float fogB;
        float sunX;
        float sunY;
        float daylight;
        float skyLight;
        /** Halloween's moon: the real one at night, held above the horizon by day. */
        float moonX;
        float moonY;
        float moonZ;
        /** The warm sun of autumn with the hour in it. */
        float sunR;
        float sunG;
        float sunB;
        /** How much the sun is up, 0 to 1 (autumn's light by day only). */
        float sunUp;
    }

    private static final Sky SKY = new Sky();

    private static Sky sky(Minecraft minecraft, ClientLevel level, float partial, float sunAngle) {
        var probe = minecraft.gameRenderer.getMainCamera().attributeProbe();
        int sky = probe.getValue(EnvironmentAttributes.SKY_COLOR, partial);
        int fog = probe.getValue(EnvironmentAttributes.FOG_COLOR, partial);
        SKY.skyR = (sky >> 16 & 0xFF) / 255.0f;
        SKY.skyG = (sky >> 8 & 0xFF) / 255.0f;
        SKY.skyB = (sky & 0xFF) / 255.0f;
        SKY.fogR = (fog >> 16 & 0xFF) / 255.0f;
        SKY.fogG = (fog >> 8 & 0xFF) / 255.0f;
        SKY.fogB = (fog & 0xFF) / 255.0f;
        SKY.sunX = (float) -Math.sin(sunAngle);
        SKY.sunY = (float) Math.cos(sunAngle);
        SKY.daylight = Mth.clamp((SKY.sunY + 0.08f) / 0.28f, 0.0f, 1.0f);
        SKY.skyLight = 0.2f + 0.8f * SKY.daylight;
        float night = Mth.clamp((-SKY.sunY - 0.3f) / 0.15f, 0.0f, 1.0f);
        float moonY = Math.max(-SKY.sunY, 0.3f);
        float moonZ = 0.45f * (1.0f - night);
        float moonLength = (float) Math.sqrt(SKY.sunX * SKY.sunX + moonY * moonY + moonZ * moonZ);
        SKY.moonX = -SKY.sunX / moonLength;
        SKY.moonY = moonY / moonLength;
        SKY.moonZ = moonZ / moonLength;
        float low = Mth.clamp((SKY.sunY - 0.05f) / 0.45f, 0.0f, 1.0f);
        SKY.sunUp = Mth.clamp((SKY.sunY + 0.05f) / 0.3f, 0.0f, 1.0f);
        SKY.sunR = SKY.sunUp;
        SKY.sunG = SKY.sunUp * (0.62f + 0.26f * low);
        SKY.sunB = SKY.sunUp * (0.30f + 0.32f * low);
        return SKY;
    }

    private static void writeScene(ShaderWeatherLook look, Matrix4f viewProjection, Vector3d camera, Sky sky, boolean indoor,
                                   boolean surface, boolean masked, int width, int height) {
        Std140Block b = scene;
        b.bytes();
        b.putMat4(b.offset("ViewProj"), viewProjection);
        b.putMat4(b.offset("InvViewProj"), INVERSE);
        camera(b, camera);
        b.putIVec2(b.offset("HeightMin"), COLUMNS.minX(), COLUMNS.minZ());
        b.f("Time", (float) STATE.clock);
        b.v2("DeckScroll", STATE.deckX, STATE.deckZ);
        b.f("Downpour", STATE.downpour);
        b.f("Wet", STATE.wet);
        b.f("Snow", STATE.snow);
        b.f("Cover", STATE.cover);
        b.f("Storm", STATE.storm);
        b.f("Blizzard", STATE.blizzard);
        b.f("Surface", surface ? 1.0f : 0.0f);
        b.f("FogScale", look.fog());
        b.f("Puddles", look.puddles() ? 1.0f : 0.0f);
        b.f("Reflections", look.reflections() ? 1.0f : 0.0f);
        b.f("Clouds", look.clouds() ? 1.0f : 0.0f);
        b.f("Indoor", indoor ? 1.0f : 0.0f);
        b.v3("SkyColor", sky.skyR, sky.skyG, sky.skyB);
        b.v3("FogColor", sky.fogR, sky.fogG, sky.fogB);
        b.v3("SunDir", sky.sunX, sky.sunY, 0.0f);
        if (STATE.spooky > THRESHOLD) {
            b.v3("MoonDir", sky.moonX, sky.moonY, sky.moonZ);
        } else {
            b.v3("MoonDir", -sky.sunX, -sky.sunY, 0.0f);
        }
        SeasonLook season = look.season();
        b.f("Spooky", STATE.spooky);
        b.f("Autumn", STATE.autumn);
        b.f("AutumnSky", STATE.autumnSky());
        b.f("Foliage", season.foliage() ? 1.0f : 0.0f);
        b.f("Litter", season.litter() ? 1.0f : 0.0f);
        b.f("AutumnGlow", season.tone() && !season.lite() ? 1.0f : 0.0f);
        b.v2("AutumnDeck", autumnDeck(camera.x, 0), autumnDeck(camera.z, 1));
        b.f("AutumnCover", autumnCover(season));
        b.f("CloudHeight", cloudHeight(camera));
        b.v3("SunLight", sky.sunR, sky.sunG, sky.sunB);
        b.i("WispCount", STATE.wispCount);
        for (int i = 0; i < STATE.wispCount; i++) {
            b.v4(i, "Wisps", (float) (STATE.wispX[i] - camera.x), (float) (STATE.wispY[i] - camera.y),
                (float) (STATE.wispZ[i] - camera.z), STATE.wispLight[i]);
            float[] tint = WeatherState.WISP_TINTS[STATE.wispTint[i]];
            b.v4(i, "WispTints", tint[0], tint[1], tint[2], 0.0f);
        }
        b.f("Daylight", sky.daylight);
        b.f("SkyLight", sky.skyLight);
        b.f("Flash", STATE.flash);
        flashPosition(b, camera);
        b.v3("FlashColor", WeatherState.FLASH_COLOR[0], WeatherState.FLASH_COLOR[1], WeatherState.FLASH_COLOR[2]);
        b.i("SplashCount", surface ? splashCount : 0);
        for (int i = 0; i < splashCount && surface; i++) {
            float age = (float) (STATE.clock - SPLASH_AT[i]);
            if (age < 0.0f) {
                age += (float) WeatherState.CLOCK_WRAP;
            }
            b.v4(i, "Splashes", (float) (SPLASH_X[i] - camera.x), (float) (SPLASH_Y[i] - camera.y),
                (float) (SPLASH_Z[i] - camera.z), age);
        }
        b.v2("Wind", STATE.windX, STATE.windZ);
        b.f("TrackDepth", trackDepth());
        b.f("Footprints", footprints ? 1.0f : 0.0f);
        b.f("TrackFill", SnowTracks.FILL);
        if (tracks != null) {
            b.putIVec2(b.offset("TrackMin"), tracks.minTexelX(), tracks.minTexelZ());
            b.f("TrackClock", tracks.clock());
        }
        b.f("Masked", masked ? 1.0f : 0.0f);
    }

    /** The camera in the coordinates of autumn's clouds: blocks over 256 minus what the wind has carried the clouds, modulo 2. */
    private static float autumnDeck(double position, int axis) {
        double carried = axis == 0 ? STATE.cloudX : STATE.cloudZ;
        return (float) mod((position - carried) / 256.0, 2.0);
    }

    /** How much of the sky autumn's clouds cover: the setting between the showers, all of it in shower. */
    private static float autumnCover(SeasonLook season) {
        float set = season.autumnCover();
        return set + (1.0f - set) * Math.max(STATE.downpour, STATE.storm);
    }

    /** The plane autumn's clouds lie in, in blocks above the camera: the level of the game's own clouds (192). */
    private static float cloudHeight(Vector3d camera) {
        return (float) Math.max(40.0, 192.0 - camera.y);
    }

    /** How deep a foot presses in: the thickness of the lying snow, more of it as more has fallen. */
    private static float trackDepth() {
        float t = Mth.clamp((STATE.cover - 0.15f) / 0.85f, 0.0f, 1.0f);
        return 0.04f + 0.10f * t * t * (3.0f - 2.0f * t);
    }

    // ---------------------------------------------------------------- footprints

    /**
     * Keeps the footprints (ADR-0407): while snow lies and the setting is on, the snowfall clock runs, the window follows the
     * camera, and every 0.05 s the players, and every 0.25 s the mobs near by, leave prints where their feet press the snow.
     * No snow, or the setting off: nothing is made, and what was made is given back after a few seconds.
     */
    private static void footprints(Minecraft minecraft, ClientLevel level, SeasonLook season, Vector3d camera, float seconds) {
        boolean wanted = season.tracks() && STATE.cover > 0.1f;
        if (!wanted) {
            footprints = false;
            if (tracks != null && ++trackIdle >= IDLE_FRAMES) {
                releaseTracks();
            }
            return;
        }
        trackIdle = 0;
        if (tracks == null) {
            tracks = new SnowTracks();
            trackSampleIn = 0.0f;
            mobSampleIn = 0.0f;
        }
        tracks.advance(seconds, STATE.snow);
        tracks.moveTo((int) Math.floor(camera.x), (int) Math.floor(camera.z));
        trackSampleIn -= seconds;
        if (trackSampleIn <= 0.0f) {
            trackSampleIn = 0.05f;
            mobSampleIn -= 0.05f;
            boolean mobs = mobSampleIn <= 0.0f;
            if (mobs) {
                mobSampleIn = 0.25f;
            }
            tracks.beginPass();
            for (int i = 0, n = level.players().size(); i < n; i++) {
                walk(level.players().get(i), camera);
            }
            if (mobs) {
                for (Entity entity : level.entitiesForRendering()) {
                    if (entity instanceof LivingEntity && !(entity instanceof Player)) {
                        walk(entity, camera);
                    }
                }
            }
            tracks.endPass();
        }
        if (tracks.live()) {
            TRACK_TEXTURES.upload(tracks);
            footprints = TRACK_TEXTURES.made();
        } else {
            footprints = false;
        }
    }

    /** One look at an entity: does it stand on lying snow, on the top of a column the map knows. */
    private static void walk(Entity entity, Vector3d camera) {
        double dx = entity.getX() - camera.x;
        double dz = entity.getZ() - camera.z;
        if (dx * dx + dz * dz > 34.0 * 34.0) {
            return;
        }
        boolean pressing = entity.onGround() && !entity.isPassenger() && !entity.isInWater() && !entity.isSpectator();
        if (pressing) {
            int bx = (int) Math.floor(entity.getX());
            int bz = (int) Math.floor(entity.getZ());
            double top = COLUMNS.topAt(bx, bz);
            int flags = COLUMNS.flagsAt(bx, bz);
            pressing = !Double.isNaN(top) && Math.abs(entity.getY() - top) < 0.6
                && (flags & (ColumnMap.FLAG_WATER | ColumnMap.FLAG_LAVA | ColumnMap.FLAG_LEAVES)) == 0;
        }
        tracks.walker(entity.getId(), entity.getX(), entity.getZ(), entity.getBbWidth(), pressing);
    }

    private static void releaseTracks() {
        footprints = false;
        TRACK_TEXTURES.close();
        tracks = null;
    }

    /** The sky of this frame's autumn and tone for the post pass. */
    private static float postGlow;
    private static float postLite;
    private static float postLight;

    private static void postSeason(SeasonLook season, Sky sky) {
        postGlow = season.tone() && !season.lite() ? 1.0f : 0.0f;
        postLite = season.tone() && season.lite() ? 1.0f : 0.0f;
        postLight = sky.sunUp * sky.daylight;
    }

    private static void camera(Std140Block b, Vector3d camera) {
        int bx = (int) Math.floor(camera.x);
        int by = (int) Math.floor(camera.y);
        int bz = (int) Math.floor(camera.z);
        b.putIVec3(b.offset("CamBlock"), bx, by, bz);
        b.v3("CamFrac", (float) (camera.x - bx), (float) (camera.y - by), (float) (camera.z - bz));
        b.v3("CamWrap", (float) mod(camera.x, 2048.0), (float) mod(camera.y, 2048.0), (float) mod(camera.z, 2048.0));
    }

    private static double mod(double value, double period) {
        double r = value % period;
        return r < 0.0 ? r + period : r;
    }

    private static void flashPosition(Std140Block b, Vector3d camera) {
        WeatherState.Bolt strike = STATE.bolt;
        if (strike == null) {
            b.v3("FlashPos", 0.0f, 200.0f, 0.0f);
            b.v2("FlashDeck", 0.0f, 0.0f);
            return;
        }
        float dx = (float) (strike.footX - camera.x);
        float dz = (float) (strike.footZ - camera.z);
        // The light sits in the cloud above the strike.
        b.v3("FlashPos", dx, 90.0f, dz);
        float len = (float) Math.sqrt(dx * dx + 90.0f * 90.0f + dz * dz);
        float y = 90.0f / len;
        b.v2("FlashDeck", dx / len / (y + 0.08f) * 0.32f + STATE.deckX, dz / len / (y + 0.08f) * 0.32f + STATE.deckZ);
    }

    private static void writeVolume(Std140Block b, int passNumber, ShaderWeatherLook look, Vector3d camera, Sky sky,
                                    int scale, int fogDown, float pixelAngle, boolean indoor) {
        b.bytes();
        b.putMat4(b.offset("InvViewProj"), INVERSE);
        camera(b, camera);
        b.putIVec2(b.offset("HeightMin"), COLUMNS.minX(), COLUMNS.minZ());
        b.f("Scale", passNumber == 0 ? scale : fogDown);
        b.i("Pass", passNumber);
        b.f("Time", (float) STATE.clock);
        b.f("PixelAngle", pixelAngle);
        // Layer 0 downpour, 1 snow; 2 and 3 are the embers and leaves of weathers this build does not have.
        layer(b, 0, 1.5f, 2.6f, 1.5f, 0.42f * look.strength(), STATE.windX * 0.45f, -WeatherState.fallSpeed(0, STATE.storm),
            STATE.windZ * 0.45f, 0.014f, 0.05f, 0.0f, 0.55f, 26.0f, STATE.downpour, camera);
        layer(b, 1, 1.2f, 1.2f, 1.2f, 0.30f * look.strength(), STATE.windX * 0.8f, -WeatherState.fallSpeed(1, 0.0f),
            STATE.windZ * 0.8f, 0.028f, 0.07f, 0.3f, 0.9f, 22.0f, STATE.snow, camera);
        SeasonLook season = look.season();
        float embers = STATE.spooky * (season.embers() > 0.0f ? 1.0f : 0.0f);
        layer(b, 2, 2.6f, 2.2f, 2.6f, 0.07f * season.embers(), STATE.windX * 0.8f, -WeatherState.fallSpeed(2, 0.0f),
            STATE.windZ * 0.8f, 0.035f, 0.12f, 0.5f, 1.0f, 30.0f, embers, camera);
        float showery = Math.max(STATE.downpour, STATE.storm);
        float leaves = STATE.autumn * (1.0f - 0.7f * showery) * (season.leaves() > 0.0f ? 1.0f : 0.0f);
        layer(b, 3, 2.4f, 2.0f, 2.4f, 0.2f * season.leaves(), STATE.windX * 0.8f, -WeatherState.fallSpeed(3, 0.0f),
            STATE.windZ * 0.8f, 0.11f, 0.0f, 0.9f, 1.0f, 34.0f, leaves, camera);
        float night = 1.0f - sky.daylight;
        float ambientR = (sky.fogR + sky.skyR) * 0.5f * 1.15f + 0.012f;
        float ambientG = (sky.fogG + sky.skyG) * 0.5f * 1.15f + 0.012f;
        float ambientB = (sky.fogB + sky.skyB) * 0.5f * 1.15f + 0.012f;
        b.v3("DownpourLight", ambientR * 1.1f + 0.05f * night, ambientG * 1.1f + 0.06f * night, ambientB * 1.1f + 0.09f * night);
        b.v3("SnowLight", 0.82f * sky.skyLight + 0.10f * night, 0.88f * sky.skyLight + 0.12f * night,
            0.98f * sky.skyLight + 0.18f * night);
        b.v3("EmberColor", 1.0f, 0.45f, 0.12f);
        b.f("Flash", STATE.flash);
        b.v3("FlashColor", WeatherState.FLASH_COLOR[0], WeatherState.FLASH_COLOR[1], WeatherState.FLASH_COLOR[2]);
        b.f("Blizzard", STATE.blizzard);
        b.f("Cover", STATE.cover);
        b.f("FogScale", look.fog());
        b.f("Daylight", sky.daylight);
        b.v2("Wind", STATE.windX, STATE.windZ);
        b.v2("Sweep", STATE.sweepX, STATE.sweepZ);
        b.v3("SunDir", sky.sunX, sky.sunY, 0.0f);
        b.v3("SunLight", sky.sunR, sky.sunG, sky.sunB);
        b.f("Spooky", STATE.spooky);
        b.f("AutumnSky", STATE.autumnSky());
        b.f("Shafts", season.shafts() ? 1.0f : 0.0f);
        b.v2("AutumnDeck", autumnDeck(camera.x, 0), autumnDeck(camera.z, 1));
        b.f("AutumnCover", autumnCover(season));
        b.f("CloudHeight", cloudHeight(camera));
        b.i("WispCount", STATE.wispCount);
        for (int i = 0; i < STATE.wispCount; i++) {
            b.v4(i, "Wisps", (float) (STATE.wispX[i] - camera.x), (float) (STATE.wispY[i] - camera.y),
                (float) (STATE.wispZ[i] - camera.z), STATE.wispLight[i]);
            float[] tint = WeatherState.WISP_TINTS[STATE.wispTint[i]];
            b.v4(i, "WispTints", tint[0], tint[1], tint[2], 0.0f);
        }
        b.v3("AirLight", ambientR, ambientG, ambientB);
    }

    /**
     * One particle layer: the lattice of cells {@code cx, cy, cz} (one cell in {@code share} holds a particle), its
     * velocity and the particle's radius, the exposure of its streak, the sway, the opacity, the range, and how strong the
     * layer is now. The camera's place in the lattice is the camera's minus what the lattice has drifted, taken modulo
     * 1024 cells, which is where the shader's hash repeats.
     */
    private static void layer(Std140Block b, int k, float cx, float cy, float cz, float share, float vx, float vy, float vz,
                              float radius, float exposure, float sway, float opacity, float range, float strength,
                              Vector3d camera) {
        b.v4(k, "LayerCell", cx, cy, cz, share);
        b.v4(k, "LayerOrigin", (float) mod(camera.x - STATE.latticeX[k], 1024.0 * cx),
            (float) mod(camera.y - STATE.latticeY[k], 1024.0 * cy), (float) mod(camera.z - STATE.latticeZ[k], 1024.0 * cz), range);
        b.v4(k, "LayerVel", vx, vy, vz, radius);
        b.v4(k, "LayerShape", exposure, sway, opacity, strength);
    }

    /** The angle one pixel of the screen spans, vertically, at the middle of the view. */
    private static float pixelAngle(int height) {
        TEMP_A.set(0.0f, 0.0f, 1.0f, 1.0f).mul(INVERSE);
        TEMP_B.set(0.0f, 2.0f / height, 1.0f, 1.0f).mul(INVERSE);
        float ax = TEMP_A.x / TEMP_A.w;
        float ay = TEMP_A.y / TEMP_A.w;
        float az = TEMP_A.z / TEMP_A.w;
        float bx = TEMP_B.x / TEMP_B.w;
        float by = TEMP_B.y / TEMP_B.w;
        float bz = TEMP_B.z / TEMP_B.w;
        float la = (float) Math.sqrt(ax * ax + ay * ay + az * az);
        float lb = (float) Math.sqrt(bx * bx + by * by + bz * bz);
        float dot = (ax * bx + ay * by + az * bz) / (la * lb);
        return (float) Math.acos(Math.min(1.0f, dot));
    }

    /** Rings from the player's steps in a puddle: one more every 0.9 block walked on the ground, while the ground is wet. */
    private static void splashes(Minecraft minecraft, Vector3d camera) {
        var player = minecraft.player;
        if (player == null || STATE.wet < 0.3f || !player.onGround()) {
            return;
        }
        if (Math.hypot(player.getX() - stepX, player.getZ() - stepZ) > STEP_LENGTH) {
            stepX = player.getX();
            stepZ = player.getZ();
            SPLASH_X[splashNext] = stepX;
            SPLASH_Y[splashNext] = player.getY();
            SPLASH_Z[splashNext] = stepZ;
            SPLASH_AT[splashNext] = STATE.clock;
            splashNext = (splashNext + 1) % SPLASHES;
            splashCount = Math.min(SPLASHES, splashCount + 1);
        }
        for (int i = 0; i < splashCount; i++) {
            float age = (float) (STATE.clock - SPLASH_AT[i]);
            if (age > SPLASH_LIFE || age < 0.0f) {
                SPLASH_AT[i] = STATE.clock - 100.0;
            }
        }
    }

    private static void thunder(ClientLevel level) {
        if (STATE.thunderDue) {
            STATE.thunderDue = false;
            WeatherState.Bolt strike = STATE.bolt;
            if (strike != null) {
                level.playLocalSound(strike.footX, level.getSeaLevel(), strike.footZ, SoundEvents.LIGHTNING_BOLT_THUNDER,
                    SoundSource.WEATHER, 100.0f * STATE.thunderVolume, 0.8f + 0.2f * STATE.thunderVolume, false);
            }
        }
    }

    /** The strike's bolt over the picture, camera-relative, blended on, hidden by the world's depth. */
    private static void drawBolt(CommandEncoder encoder, GpuTextureView color, GpuTextureView depth, Matrix4f viewProjection,
                                 Vector3d camera) {
        WeatherState.Bolt strike = STATE.bolt;
        if (strike == null || STATE.flash < 0.02f || strike.count == 0) {
            return;
        }
        if (boltBytes == null) {
            boltBytes = new ByteBufferBuilder(4 * 100 * DefaultVertexFormat.POSITION_TEX.getVertexSize());
        }
        float ox = (float) (strike.footX - camera.x);
        float oy = 0.0f;
        float oz = (float) (strike.footZ - camera.z);
        float brightness = Math.min(1.0f, STATE.flash * 1.25f);
        BufferBuilder builder = new BufferBuilder(boltBytes, VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX);
        for (int i = 0; i < strike.count; i++) {
            float[] s = strike.segments;
            int at = i * 6;
            float x0 = s[at] + ox;
            float y0 = s[at + 1] + oy;
            float z0 = s[at + 2] + oz;
            float x1 = s[at + 3] + ox;
            float y1 = s[at + 4] + oy;
            float z1 = s[at + 5] + oz;
            float b = i < 32 ? brightness : brightness * 0.55f;
            ribbon(builder, x0, y0, z0, x1, y1, z1, 0.5f, b, 0.0f);
            ribbon(builder, x0, y0, z0, x1, y1, z1, 2.6f, b, 2.0f);
        }
        try (MeshData mesh = builder.buildOrThrow()) {
            bolt.bytes();
            bolt.putMat4(bolt.offset("ViewProj"), viewProjection);
            bolt.v3("BoltColor", WeatherState.FLASH_COLOR[0], WeatherState.FLASH_COLOR[1], WeatherState.FLASH_COLOR[2]);
            encoder.writeToBuffer(boltBuffer.slice(), bolt.bytes());
            GpuBuffer vertices = DefaultVertexFormat.POSITION_TEX.uploadImmediateVertexBuffer(mesh.vertexBuffer());
            RenderSystem.AutoStorageIndexBuffer indices = RenderSystem.getSequentialBuffer(VertexFormat.Mode.QUADS);
            int count = mesh.drawState().indexCount();
            GpuBuffer indexBuffer = indices.getBuffer(count);
            try (RenderPass pass = encoder.createRenderPass(() -> "kuruma weather bolt", color, OptionalInt.empty(), depth,
                OptionalDouble.empty())) {
                pass.setPipeline(BOLT);
                pass.setUniform(BOLT_BLOCK, boltBuffer);
                pass.setVertexBuffer(0, vertices);
                pass.setIndexBuffer(indexBuffer, indices.type());
                pass.drawIndexed(0, 0, count, 1);
            }
        }
    }

    /** A ribbon along a segment that faces the camera, {@code half} blocks to each side; {@code base} is 0 for the core, 2 for the halo. */
    private static void ribbon(BufferBuilder out, float x0, float y0, float z0, float x1, float y1, float z1, float half,
                               float brightness, float base) {
        float dx = x1 - x0;
        float dy = y1 - y0;
        float dz = z1 - z0;
        float cx = -(x0 + x1) * 0.5f;
        float cy = -(y0 + y1) * 0.5f;
        float cz = -(z0 + z1) * 0.5f;
        float sx = dy * cz - dz * cy;
        float sy = dz * cx - dx * cz;
        float sz = dx * cy - dy * cx;
        float length = (float) Math.sqrt(sx * sx + sy * sy + sz * sz);
        if (length < 1.0e-6f) {
            return;
        }
        float k = half / length;
        sx *= k;
        sy *= k;
        sz *= k;
        float u = base + brightness;
        out.addVertex(x0 - sx, y0 - sy, z0 - sz).setUv(u, -1.0f);
        out.addVertex(x0 + sx, y0 + sy, z0 + sz).setUv(u, 1.0f);
        out.addVertex(x1 + sx, y1 + sy, z1 + sz).setUv(u, 1.0f);
        out.addVertex(x1 - sx, y1 - sy, z1 - sz).setUv(u, -1.0f);
    }

    /** The buffers, blocks and the stand-in texture, made on first use. */
    private static void make(GpuDevice device) {
        if (scene != null) {
            return;
        }
        scene = Std140Block.parse(source("weather_scene.fsh"), SCENE_BLOCK);
        volumeParticles = Std140Block.parse(source("weather_volume.fsh"), VOLUME_BLOCK);
        volumeFog = Std140Block.parse(source("weather_volume.fsh"), VOLUME_BLOCK);
        merge = Std140Block.parse(source("weather_merge.fsh"), MERGE_BLOCK);
        post = Std140Block.parse(source("weather_post.fsh"), POST_BLOCK);
        bolt = Std140Block.parse(source("weather_bolt.vsh"), BOLT_BLOCK);
        sceneBuffer = buffer(device, "scene", scene.size());
        particlesBuffer = buffer(device, "particles", volumeParticles.size());
        fogBuffer = buffer(device, "haze", volumeFog.size());
        mergeBuffer = buffer(device, "merge", merge.size());
        postBuffer = buffer(device, "post", post.size());
        boltBuffer = buffer(device, "bolt", bolt.size());
        dummy = device.createTexture(() -> "kuruma weather stand-in", GpuTexture.USAGE_COPY_DST | GpuTexture.USAGE_TEXTURE_BINDING,
            TextureFormat.RGBA8, 1, 1, 1, 1);
        dummyView = device.createTextureView(dummy);
    }

    private static GpuBuffer buffer(GpuDevice device, String name, int bytes) {
        return device.createBuffer(() -> "kuruma weather " + name, GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST, bytes);
    }

    static String source(String file) {
        try (InputStream in = ShaderWeather.class.getResourceAsStream(SHADERS + file)) {
            if (in == null) {
                throw new IllegalStateException("missing shader " + file);
            }
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException failure) {
            throw new IllegalStateException(failure);
        }
    }

    /** A while with nothing to show: the column map, the atlas and the snapshot are given back. */
    private static void idleRelease() {
        COLUMNS.close();
        releaseTracks();
        if (noise != null) {
            noise.close();
            noise = null;
        }
        if (terrain != null) {
            terrain.close();
            terrain = null;
        }
    }

    /** The shader weather is not wanted any more (or the world was left): frees everything. */
    public static void release() {
        idleRelease();
        postWanted = false;
        ownClouds = false;
        if (scene == null) {
            return;
        }
        for (GpuBuffer buffer : new GpuBuffer[] {sceneBuffer, particlesBuffer, fogBuffer, mergeBuffer, postBuffer, boltBuffer}) {
            buffer.close();
        }
        sceneBuffer = particlesBuffer = fogBuffer = mergeBuffer = postBuffer = boltBuffer = null;
        scene.close();
        volumeParticles.close();
        volumeFog.close();
        merge.close();
        post.close();
        bolt.close();
        scene = volumeParticles = volumeFog = merge = post = bolt = null;
        dummyView.close();
        dummy.close();
        dummyView = null;
        dummy = null;
        if (boltBytes != null) {
            boltBytes.close();
            boltBytes = null;
        }
        lastNanos = System.nanoTime();
    }
}

package dev.kuruma.features.client.intro;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuSampler;
import dev.kuruma.api.client.LoadingIntro;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.FloatSetting;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.ARGB;
import net.minecraft.util.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The start-up intro (ADR-0475): the client's own animation - white blocks flying together into a creeper's face -
 * plays with its sound over the game's first loading screen in place of the Mojang logo, and the loading screen
 * stays until it has played to its end. On by default, so a fresh install opens with it; reloads in a running game
 * keep their own loading screen.
 *
 * <p>Frames are read ahead on a thread of their own ({@link IntroFrames}); the render thread hands the newest one to
 * a single texture. Everything is let go of when the loading screen is gone, and nothing is made while the feature
 * is off.
 */
public final class StartIntroFeature extends Feature implements LoadingIntro {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/intro");
    private static final String FOLDER = "/assets/kuruma/intro/";
    private static final Identifier TEXTURE = Identifier.fromNamespaceAndPath("kuruma", "intro/frame");
    /** How long the first frame may keep the intro from starting before it starts without it. */
    private static final long FIRST_FRAME_WAIT = 1500L;

    private final BooleanSetting sound = settings().bool("sound", true);
    private final FloatSetting volume = settings().steppedFloat("volume", 0.8f, 0.0f, 1.0f, 0.05f);

    private Overrides overrides;
    private boolean claimed;
    private IntroClock clock;
    private IntroFrames frames;
    private IntroSound track;
    private DynamicTexture texture;
    private long firstRender;
    private long started;
    private int shown = -1;

    public StartIntroFeature() {
        super("startintro", FeatureCategory.CLIENT);
    }

    @Override
    public boolean enabledByDefault() {
        return true;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        overrides.set(OverrideSlots.LOADING_INTRO, this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Overrides.class).clear(OverrideSlots.LOADING_INTRO);
        release();
    }

    @Override
    public boolean claim() {
        if (claimed) {
            return false;
        }
        claimed = true;
        try (InputStream in = StartIntroFeature.class.getResourceAsStream(FOLDER + "intro.json")) {
            if (in == null) {
                LOGGER.error("The intro's timeline is missing; the game's loading screen is shown");
                return false;
            }
            clock = IntroClock.parse(new String(in.readAllBytes(), StandardCharsets.UTF_8));
        } catch (IOException | RuntimeException e) {
            LOGGER.error("The intro's timeline cannot be read; the game's loading screen is shown", e);
            return false;
        }
        frames = new IntroFrames(FOLDER + "frames/", clock.frames());
        float loudness = Minecraft.getInstance().options.getSoundSourceVolume(SoundSource.MASTER) * volume.get();
        if (sound.get() && loudness > 0.0f) {
            track = new IntroSound(FOLDER + "intro.ogg", loudness);
        }
        return true;
    }

    @Override
    public void render(GuiGraphics graphics, int width, int height, float progress, float alpha) {
        if (clock == null) {
            return;
        }
        long now = Util.getMillis();
        if (texture == null) {
            texture = new DynamicTexture(() -> "kuruma intro", clock.width(), clock.height(), false) {
                @Override
                public GpuSampler getSampler() {
                    return RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
                }
            };
            Minecraft.getInstance().getTextureManager().register(TEXTURE, texture);
            firstRender = now;
        }
        advance(now);
        int opacity = Math.round(Math.clamp(alpha, 0.0f, 1.0f) * 255.0f);
        graphics.fill(0, 0, width, height, ARGB.color(opacity, 0, 0, 0));
        if (shown >= 0) {
            float fit = Math.min(width / (float) clock.width(), height / (float) clock.height());
            int drawnWidth = Math.round(clock.width() * fit);
            int drawnHeight = Math.round(clock.height() * fit);
            graphics.blit(RenderPipelines.GUI_TEXTURED, TEXTURE, (width - drawnWidth) / 2, (height - drawnHeight) / 2,
                0.0f, 0.0f, drawnWidth, drawnHeight, clock.width(), clock.height(), clock.width(), clock.height(),
                ARGB.color(opacity, 255, 255, 255));
        }
        if (progress >= 0.0f) {
            drawProgress(graphics, width, height, progress, opacity);
        }
    }

    /** Starts the clock once the first frame is ready (or has kept it waiting too long) and shows the frame it is at. */
    private void advance(long now) {
        if (started == 0L) {
            IntroFrames.Frame first = frames.take(0);
            if (first != null) {
                show(first);
            }
            if (first != null || now - firstRender > FIRST_FRAME_WAIT) {
                started = now;
                if (track != null) {
                    track.start();
                }
            }
            return;
        }
        int index = clock.frameAt(now - started);
        if (index != shown) {
            IntroFrames.Frame frame = frames.take(index);
            if (frame != null) {
                show(frame);
            }
        }
    }

    private void show(IntroFrames.Frame frame) {
        texture.setPixels(frame.image());
        texture.upload();
        shown = frame.index();
    }

    /** A thin bar below the picture while the game still loads, as the game's own loading screen has. */
    private static void drawProgress(GuiGraphics graphics, int width, int height, float progress, int opacity) {
        int barWidth = Math.max(40, width / 4);
        int left = (width - barWidth) / 2;
        int top = height - Math.max(12, height / 9);
        graphics.fill(left, top, left + barWidth, top + 1, ARGB.color(opacity * 40 / 255, 255, 255, 255));
        graphics.fill(left, top, left + Math.round(barWidth * Math.clamp(progress, 0.0f, 1.0f)), top + 1,
            ARGB.color(opacity * 200 / 255, 255, 255, 255));
    }

    @Override
    public boolean finished() {
        return clock == null || started != 0L && clock.finished(Util.getMillis() - started);
    }

    @Override
    public void release() {
        if (frames != null) {
            frames.close();
            frames = null;
        }
        if (track != null) {
            track.close();
            track = null;
        }
        if (texture != null) {
            Minecraft.getInstance().getTextureManager().release(TEXTURE);
            texture = null;
        }
        clock = null;
        shown = -1;
    }
}

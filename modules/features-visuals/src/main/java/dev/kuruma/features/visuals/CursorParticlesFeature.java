package dev.kuruma.features.visuals;

import dev.kuruma.api.anim.Style2ShaderTheme;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.client.ScreenOverlay;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.IntSetting;
import dev.kuruma.render.Draw;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.LongSupplier;
import java.util.function.Supplier;
import java.util.random.RandomGenerator;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

/**
 * Style 2's Cursor Particles: in every screen, moving the mouse leaves round dots along its
 * path that drift, fade in quickly and out slowly, and shrink. Their colour is the chosen one, a
 * rainbow, or - by default - a shader theme's two colours waving over time and place.
 */
public final class CursorParticlesFeature extends Feature implements ScreenOverlay {

    private static final class Particle {
        float x;
        float y;
        float vx;
        float vy;
        final float seed;
        final long born;
        final long life;

        Particle(float x, float y, long now, long life, RandomGenerator random) {
            this.x = x;
            this.y = y;
            this.seed = random.nextFloat();
            this.vx = (random.nextFloat() - 0.5f) * 0.46f;
            this.vy = (random.nextFloat() - 0.5f) * 0.46f;
            this.born = now;
            this.life = Math.max(1L, life + random.nextLong(-90L, 90L));
        }

        float progress(long now) {
            return Math.max(0, Math.min(1, (now - born) / (float) life));
        }
    }

    private final IntSetting limit = settings().integer("limit", 140, 30, 360);
    private final FloatSetting spawnRate = settings().floating("spawn", 2.2f, 0.2f, 6.0f);
    private final IntSetting lifetime = settings().integer("lifetime", 620, 180, 2200);
    private final FloatSetting size = settings().floating("size", 3.0f, 1.2f, 8.0f);
    private final FloatSetting speed = settings().floating("speed", 1.0f, 0.3f, 3.0f);
    private final BooleanSetting rainbow = settings().bool("rainbow", false);
    private final BooleanSetting shaderColors = settings().bool("shadercolors", true);
    private final EnumSetting<Style2ShaderTheme> shaderTheme =
        settings().when(() -> shaderColors.get()).enumValue("shadertheme", Style2ShaderTheme.class, Style2ShaderTheme.COSMOS);
    private final ColorSetting color = settings().color("color", 0xFF8CD2FF);

    /** Test seams (ADR-0133): the clock, the randomness and the dot drawing. */
    interface Dots {
        void dot(GuiGraphics graphics, float x, float y, float width, float height, float radius, float smoothness, int color);
    }

    LongSupplier clock = System::currentTimeMillis;
    Supplier<RandomGenerator> randomness = ThreadLocalRandom::current;
    Dots dots = Draw::insetRect;

    private final ArrayDeque<Particle> particles = new ArrayDeque<>();
    private Overrides overrides;
    private float lastX = Float.NaN;
    private float lastY = Float.NaN;
    private long lastFrame;

    public CursorParticlesFeature() {
        super("cursorparticles", FeatureCategory.HUD);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        overrides.set(OverrideSlots.SCREEN_OVERLAY, this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (overrides != null) {
            overrides.clear(OverrideSlots.SCREEN_OVERLAY);
        }
        overrides = null;
        reset();
    }

    @Override
    public void onTick(ServiceRegistry services) {
        if (Minecraft.getInstance().screen == null) {
            reset();
        }
    }

    private void reset() {
        particles.clear();
        lastX = Float.NaN;
        lastY = Float.NaN;
        lastFrame = 0;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY) {
        Minecraft minecraft = Minecraft.getInstance();
        var window = minecraft.getWindow();
        if (window.getScreenWidth() <= 0 || window.getScreenHeight() <= 0) {
            return;
        }
        // The exact cursor in GUI units, not rounded to whole units.
        float x = (float) (minecraft.mouseHandler.xpos() * window.getGuiScaledWidth() / window.getScreenWidth());
        float y = (float) (minecraft.mouseHandler.ypos() * window.getGuiScaledHeight() / window.getScreenHeight());
        frame(graphics, x, y);
    }

    /** One frame with the cursor at {@code x, y} in GUI units. */
    void frame(GuiGraphics graphics, float x, float y) {
        long now = clock.getAsLong();
        float dt = lastFrame <= 0 ? 1 / 60f : Math.max(0.001f, Math.min(0.08f, (now - lastFrame) / 1000f));
        lastFrame = now;
        spawn(x, y, now);
        float scale = speed.get();
        for (Iterator<Particle> it = particles.iterator(); it.hasNext(); ) {
            Particle particle = it.next();
            particle.vx *= 0.985f;
            particle.vy *= 0.985f;
            particle.x += particle.vx * dt * 60 * scale;
            particle.y += particle.vy * dt * 60 * scale;
            if (particle.progress(now) >= 1) {
                it.remove();
            }
        }
        for (Particle particle : particles) {
            float progress = particle.progress(now);
            float fadeIn = Math.min(1, progress / 0.2f);
            float fadeOut = 1 - progress;
            int alpha = Math.max(0, Math.min(255, (int) (255 * fadeIn * fadeOut * fadeOut)));
            float drawSize = size.get() * (0.8f + 0.35f * (1 - progress));
            int rgb = colorOf(now, particle);
            dots.dot(graphics, particle.x - drawSize / 2, particle.y - drawSize / 2, drawSize, drawSize, drawSize / 2, 1,
                alpha << 24 | rgb & 0xFFFFFF);
        }
        lastX = x;
        lastY = y;
    }

    private void spawn(float x, float y, long now) {
        if (Float.isNaN(lastX)) {
            return;
        }
        float dx = x - lastX;
        float dy = y - lastY;
        float distance = (float) Math.sqrt(dx * dx + dy * dy);
        if (distance < 0.15f) {
            return;
        }
        int count = Math.max(1, Math.min(14, (int) Math.floor(distance * spawnRate.get() * 0.18f)));
        for (int i = 0; i < count; i++) {
            float t = (i + 1f) / (count + 1f);
            particles.addLast(new Particle(lastX + dx * t, lastY + dy * t, now, lifetime.get(), randomness.get()));
        }
        while (particles.size() > limit.get()) {
            particles.removeFirst();
        }
    }

    private int colorOf(long now, Particle particle) {
        if (shaderColors.get()) {
            return shaderTheme.value().color(now, now * 0.0022 + particle.seed * 6.3 + particle.x * 0.02 + particle.y * 0.01);
        }
        if (rainbow.get()) {
            float hue = (float) ((now * 0.00025 + particle.seed * 0.35) % 1.0);
            return java.awt.Color.HSBtoRGB(hue, 0.86f, 1.0f);
        }
        return color.get();
    }
}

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
import java.awt.Color;
import java.util.ArrayList;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.LongSupplier;
import java.util.function.Supplier;
import java.util.random.RandomGenerator;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

/** Samples the path between cursor positions and draws dots that drift along it. */
public final class CursorParticlesFeature extends Feature implements ScreenOverlay {
    private static final class Dot {
        final long start;
        final long duration;
        final float tintPhase;
        float x;
        float y;
        float dx;
        float dy;

        Dot(RandomGenerator random, long now, long life, float x, float y) {
            tintPhase = random.nextFloat();
            dx = 0.46f * (random.nextFloat() - 0.5f);
            dy = 0.46f * (random.nextFloat() - 0.5f);
            start = now;
            duration = Math.max(1L, life + random.nextLong(-90L, 90L));
            this.x = x;
            this.y = y;
        }

        void drift(float seconds, float speed) {
            dx *= 0.985f;
            dy *= 0.985f;
            x += dx * seconds * 60 * speed;
            y += dy * seconds * 60 * speed;
        }

        float age(long now) {
            return Math.clamp((now - start) / (float) duration, 0f, 1f);
        }
    }

    private final IntSetting limit = settings().integer("limit", 140, 30, 360);
    private final FloatSetting spawnRate = settings().floating("spawn", 2.2f, 0.2f, 6.0f);
    private final IntSetting lifetime = settings().integer("lifetime", 620, 180, 2200);
    private final FloatSetting size = settings().floating("size", 3.0f, 1.2f, 8.0f);
    private final FloatSetting speed = settings().floating("speed", 1.0f, 0.3f, 3.0f);
    // Shown only while they decide the colour: the shader theme comes first, then the rainbow (ADR-0501).
    private final BooleanSetting rainbow = settings().when(() -> !this.shaderColors.get()).bool("rainbow", false);
    private final BooleanSetting shaderColors = settings().bool("shadercolors", true);
    private final EnumSetting<Style2ShaderTheme> shaderTheme = settings().when(shaderColors::get)
        .enumValue("shadertheme", Style2ShaderTheme.class, Style2ShaderTheme.COSMOS);
    private final ColorSetting color = settings().when(() -> !shaderColors.get() && !rainbow.get()).color("color", 0xFF8CD2FF);

    interface Dots {
        void dot(GuiGraphics graphics, float x, float y, float width, float height, float radius, float smoothness, int color);
    }

    LongSupplier clock = System::currentTimeMillis;
    Supplier<RandomGenerator> randomness = ThreadLocalRandom::current;
    Dots dots = Draw::insetRect;

    private final ArrayList<Dot> trail = new ArrayList<>();
    private Overrides overrides;
    private float previousX = Float.NaN;
    private float previousY = Float.NaN;
    private long previousFrame;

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
            overrides = null;
        }
        reset();
    }

    @Override
    public void onTick(ServiceRegistry services) {
        if (Minecraft.getInstance().screen == null) {
            reset();
        }
    }

    private void reset() {
        trail.clear();
        previousX = Float.NaN;
        previousY = Float.NaN;
        previousFrame = 0;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY) {
        Minecraft game = Minecraft.getInstance();
        var window = game.getWindow();
        int screenWidth = window.getScreenWidth();
        int screenHeight = window.getScreenHeight();
        if (screenWidth > 0 && screenHeight > 0) {
            frame(graphics,
                (float) (game.mouseHandler.xpos() * window.getGuiScaledWidth() / screenWidth),
                (float) (game.mouseHandler.ypos() * window.getGuiScaledHeight() / screenHeight));
        }
    }

    void frame(GuiGraphics graphics, float x, float y) {
        long now = clock.getAsLong();
        float seconds = previousFrame > 0 ? Math.clamp((now - previousFrame) / 1000f, 0.001f, 0.08f) : 1 / 60f;
        previousFrame = now;
        addAlongPath(now, x, y);
        advance(now, seconds);
        for (Dot dot : trail) {
            draw(graphics, dot, now);
        }
        previousX = x;
        previousY = y;
    }

    private void addAlongPath(long now, float x, float y) {
        if (!Float.isNaN(previousX)) {
            float width = x - previousX;
            float height = y - previousY;
            float length = (float) Math.sqrt(width * width + height * height);
            if (length < 0.15f) {
                return;
            }
            int samples = Math.clamp((int) Math.floor(length * spawnRate.get() * 0.18f), 1, 14);
            for (int n = 1; n <= samples; n++) {
                float fraction = n / (samples + 1f);
                trail.add(new Dot(randomness.get(), now, lifetime.get(),
                    previousX + width * fraction, previousY + height * fraction));
            }
            discard(0, trail.size() - limit.get());
        }
    }

    private void advance(long now, float seconds) {
        int alive = 0;
        float driftSpeed = speed.get();
        for (int index = 0; index < trail.size(); index++) {
            Dot dot = trail.get(index);
            dot.drift(seconds, driftSpeed);
            if (dot.age(now) < 1f) {
                trail.set(alive++, dot);
            }
        }
        discard(alive, trail.size());
    }

    private void discard(int from, int to) {
        if (from < to) {
            trail.subList(from, to).clear();
        }
    }

    private void draw(GuiGraphics graphics, Dot dot, long now) {
        float age = dot.age(now);
        float remaining = 1f - age;
        float diameter = size.get() * (0.8f + 0.35f * remaining);
        float radius = diameter / 2f;
        int opacity = Math.clamp((int) (255 * Math.min(1f, age / 0.2f) * remaining * remaining), 0, 255);
        dots.dot(graphics, dot.x - radius, dot.y - radius, diameter, diameter, radius, 1, opacity << 24 | tint(dot, now) & 0xFFFFFF);
    }

    private int tint(Dot dot, long now) {
        if (shaderColors.get()) {
            double phase = now * 0.0022 + dot.tintPhase * 6.3 + dot.x * 0.02 + dot.y * 0.01;
            return shaderTheme.value().color(now, phase);
        }
        if (rainbow.get()) {
            float hue = (float) ((now * 0.00025 + dot.tintPhase * 0.35) % 1.0);
            return Color.HSBtoRGB(hue, 0.86f, 1f);
        }
        return color.get();
    }
}

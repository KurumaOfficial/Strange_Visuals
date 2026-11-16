package dev.kuruma.features.visuals;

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
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

/**
 * Strange Visuals' Cursor Particles: in every screen, moving the mouse leaves round dots along its
 * path that drift, fade in quickly and out slowly, and shrink. Their colour is the chosen one, a
 * rainbow, or - by default - a shader theme's two colours waving over time and place.
 */
public final class CursorParticlesFeature extends Feature implements ScreenOverlay {

    /** The reference's selectable shader themes: primary and accent colour, speed, and whether they pulse to white. */
    public enum ShaderTheme {
        NEBULA(0xFF6C3BFF, 0xFFFF87E8, 0.92f, true),
        STARFIELD(0xFF2E68FF, 0xFFBFE6FF, 1.16f, true),
        COBWEB(0xFFEEE9FF, 0xFFA27BFF, 0.62f, true),
        PLASMA(0xFFFF7A42, 0xFFFFF17A, 1.22f, true),
        COSMOS(0xFF6A0DAD, 0xFFB45CFF, 1.00f, false),
        AURORA(0xFF2DE1C2, 0xFFB2FFF2, 0.82f, false),
        OCEAN(0xFF0E6BFF, 0xFF68F3FF, 0.68f, false),
        TOXIN(0xFF73FF2F, 0xFFE2FF74, 0.92f, false),
        THUNDER(0xFF436CFF, 0xFFE6F2FF, 1.28f, false),
        SUNSET(0xFFFF6B6B, 0xFFFFD36E, 0.76f, false),
        VOID(0xFF140A2A, 0xFF6A3DFF, 0.58f, false),
        SOLARIS(0xFFFFA100, 0xFFFFF0A6, 1.08f, false),
        FRACTAL(0xFF6D4CFF, 0xFFFF7CE8, 0.88f, false),
        MONSOON(0xFF2F68C7, 0xFFBCE8FF, 1.04f, false),
        BLOOM(0xFFFF74C6, 0xFFFFF4A8, 0.82f, false);

        private final int primary;
        private final int accent;
        private final float speed;
        private final boolean pulse;

        ShaderTheme(int primary, int accent, float speed, boolean pulse) {
            this.primary = primary;
            this.accent = accent;
            this.speed = speed;
            this.pulse = pulse;
        }

        /** The theme's colour at {@code phase}, as the reference's animated primary colour. */
        int color(long nowMillis, double phase) {
            float time = nowMillis / 1000.0f;
            float wave = 0.5f + 0.5f * (float) Math.sin(time * (0.9f + speed * 0.35f) + phase);
            int mixed = mix(primary, accent, wave);
            if (pulse) {
                float beat = 0.5f + 0.5f * (float) Math.sin(time * 2.4f + phase * 1.37f);
                mixed = mix(mixed, 0xFFFFFFFF, 0.12f + 0.18f * beat);
            }
            return mixed;
        }

        private static int mix(int first, int second, float amount) {
            float t = Math.max(0, Math.min(1, amount));
            int a = (int) ((first >>> 24) + ((second >>> 24) - (first >>> 24)) * t);
            int r = (int) ((first >> 16 & 0xFF) + ((second >> 16 & 0xFF) - (first >> 16 & 0xFF)) * t);
            int g = (int) ((first >> 8 & 0xFF) + ((second >> 8 & 0xFF) - (first >> 8 & 0xFF)) * t);
            int b = (int) ((first & 0xFF) + ((second & 0xFF) - (first & 0xFF)) * t);
            return a << 24 | r << 16 | g << 8 | b;
        }
    }

    private static final class Particle {
        float x;
        float y;
        float vx;
        float vy;
        final float seed;
        final long born;
        final long life;

        Particle(float x, float y, long now, long life) {
            ThreadLocalRandom random = ThreadLocalRandom.current();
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
    private final EnumSetting<ShaderTheme> shaderTheme =
        settings().when(() -> shaderColors.get()).enumValue("shadertheme", ShaderTheme.class, ShaderTheme.COSMOS);
    private final ColorSetting color = settings().color("color", 0xFF8CD2FF);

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
        long now = System.currentTimeMillis();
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
            Draw.insetRect(graphics, particle.x - drawSize / 2, particle.y - drawSize / 2, drawSize, drawSize, drawSize / 2, 1,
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
            particles.addLast(new Particle(lastX + dx * t, lastY + dy * t, now, lifetime.get()));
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

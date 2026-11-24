package dev.kuruma.render;

import dev.kuruma.api.anim.ParticleKind;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.TargetHudView;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The burst of particles a hit on the target sets off, in the target HUD's own coordinates, on the
 * shared flat particles ({@link GuiParticles}) stepping every 50 ms, as style 1's ticks. Every HUD
 * style's target HUD uses it, each spawning where its own face or health bar is (ADR-0026).
 */
public final class TargetHudParticles {

    private static final long STEP_NANOS = 50_000_000L;

    private final GuiParticles particles = new GuiParticles(STEP_NANOS);

    public boolean isEmpty() {
        return particles.isEmpty();
    }

    /** Sets off a burst at ({@code x}, {@code y}) with the view's particle settings. */
    public void burst(TargetHudView view, ClientTheme theme, float x, float y) {
        ThreadLocalRandom random = ThreadLocalRandom.current();
        List<ParticleKind> kinds = view.particleKinds();
        int[] custom = view.customColors();
        long now = System.currentTimeMillis();
        for (int i = 0; i < view.particleCount(); i++) {
            ParticleKind kind = kinds.isEmpty() ? ParticleKind.STARS : kinds.get(random.nextInt(kinds.size()));
            float motionX = (float) ((random.nextDouble() * 2 - 1) * view.particleSpeed());
            float motionY = (float) ((random.nextDouble() * 2 - 1) * view.particleSpeed());
            int color;
            if (view.particleColors() == TargetHudView.ParticleColors.CUSTOM && custom.length > 0) {
                if (view.colorCycle() == TargetHudView.ColorCycle.VERTEX) {
                    color = custom[i % custom.length];
                } else {
                    float phase = (now / 1000f + i * 0.1f) % 1.0f;
                    color = custom[(int) (phase * custom.length)];
                }
            } else {
                float mix = (float) ((Math.sin(now * 0.001 + i) + 1) * 0.5);
                color = mix(theme.accent(200), theme.accent(), mix) | 0xFF000000;
            }
            particles.spawn(kind, x, y, motionX, motionY, view.particleSize(), color,
                view.particleLifetime(), view.particleSpeed(), view.particleMaxRadius());
        }
    }

    public void draw(GuiGraphics graphics, TargetHudView view, ClientTheme theme) {
        particles.draw(graphics, view.linkDistance(), view.maxLinks(), theme.accent());
    }

    /** Each channel moved {@code progress} of the way, rounded down, as style 1's colour mix. */
    private static int mix(int from, int to, float progress) {
        float t = Math.clamp(progress, 0.0f, 1.0f);
        int result = 0;
        for (int shift = 0; shift < 32; shift += 8) {
            int a = from >>> shift & 0xFF;
            int b = to >>> shift & 0xFF;
            result |= (a + (int) Math.floor(t * (b - a))) << shift;
        }
        return result;
    }
}

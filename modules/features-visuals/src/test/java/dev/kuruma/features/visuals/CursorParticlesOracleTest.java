package dev.kuruma.features.visuals;

import dev.kuruma.api.anim.Style2ShaderTheme;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.IntSetting;
import java.util.SplittableRandom;
import org.junit.jupiter.api.Test;

/**
 * The oracle of the cursor particles (ADR-0133): every dot drawn - place, size, corner, colour and
 * alpha - over some thousand frames of a scripted cursor path with irregular frame times, at
 * several settings and in all three colourings, the clock and the randomness fixed; recorded from
 * the earlier code and compared bit for bit.
 */
final class CursorParticlesOracleTest {

    @Test
    @SuppressWarnings("unchecked")
    void drawsTheDotsTheEarlierCodeDrew() {
        OracleTrace trace = new OracleTrace();
        CursorParticlesFeature feature = new CursorParticlesFeature();
        trace.settings(feature.settingList());
        long[] now = {1_764_000_000_000L};
        SplittableRandom random = new SplittableRandom(42);
        feature.clock = () -> now[0];
        feature.randomness = () -> random;
        feature.dots = (graphics, x, y, width, height, radius, smoothness, color) ->
            trace.line("dot", x, y, width, height, radius, smoothness, Integer.toHexString(color));

        IntSetting limit = (IntSetting) feature.setting("limit").orElseThrow();
        FloatSetting spawn = (FloatSetting) feature.setting("spawn").orElseThrow();
        IntSetting lifetime = (IntSetting) feature.setting("lifetime").orElseThrow();
        FloatSetting size = (FloatSetting) feature.setting("size").orElseThrow();
        FloatSetting speed = (FloatSetting) feature.setting("speed").orElseThrow();
        BooleanSetting rainbow = (BooleanSetting) feature.setting("rainbow").orElseThrow();
        BooleanSetting shader = (BooleanSetting) feature.setting("shadercolors").orElseThrow();
        var theme = (EnumSetting<Style2ShaderTheme>) feature.setting("shadertheme").orElseThrow();
        ColorSetting color = (ColorSetting) feature.setting("color").orElseThrow();

        SplittableRandom path = new SplittableRandom(5);
        float x = 200;
        float y = 120;
        Style2ShaderTheme[] themes = Style2ShaderTheme.values();
        for (int frame = 0; frame < 1500; frame++) {
            if (frame % 250 == 0) {
                int phase = frame / 250;
                limit.set(new int[] {140, 30, 360, 77, 200, 140}[phase]);
                spawn.set(new float[] {2.2f, 6f, 0.2f, 3.7f, 1.1f, 4.4f}[phase]);
                lifetime.set(new int[] {620, 180, 2200, 940, 410, 1500}[phase]);
                size.set(new float[] {3f, 8f, 1.2f, 4.6f, 2.5f, 6.1f}[phase]);
                speed.set(new float[] {1f, 3f, 0.3f, 1.7f, 0.65f, 2.2f}[phase]);
                shader.set(phase % 3 == 0);
                rainbow.set(phase % 3 == 1);
                color.set(new int[] {0xFF8CD2FF, 0x80FF2040, 0xFFFFFFFF, 0x10203040, 0xFF000000, 0xC0123456}[phase]);
                trace.shown(feature.settingList());
            }
            if (shader.get()) {
                theme.set(themes[frame / 37 % themes.length]);
            }
            int step = path.nextInt(10);
            if (step < 6) {
                x += (float) path.nextDouble(-9, 9);
                y += (float) path.nextDouble(-7, 7);
            } else if (step < 7) {
                x += (float) path.nextDouble(-80, 80);
                y += (float) path.nextDouble(-60, 60);
            } else if (step < 8) {
                x += (float) path.nextDouble(-0.1, 0.1);
            }
            int gap = path.nextInt(12);
            now[0] += gap < 9 ? 16 : gap < 10 ? 1 : gap < 11 ? 0 : 140;
            trace.line("frame", frame, now[0], x, y);
            boolean detail = frame % 25 == 0;
            if (!detail) {
                trace.beginDigest();
            }
            feature.frame(null, x, y);
            if (!detail) {
                trace.endDigest();
            }
        }
        trace.verify("cursor-particles");
    }
}

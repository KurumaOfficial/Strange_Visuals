package ru.method.linkenvisuals.utils.render;

import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.SimpleFramebuffer;

/**
 * Размытый снимок отрендеренного мира для фона Link GUI. Пока GUI открыт, камера не двигается,
 * поэтому живой мир можно не перерисовывать каждый кадр: захватываем его один раз при открытии
 * и затем просто копируем сохранённую текстуру (дёшево) вместо полного прохода рендера мира.
 *
 * Размытие делается БЕСПЛАТНО за счёт пошагового уменьшения вдвое с линейной фильтрацией
 * (main → 1/2 → 1/4 → ... → 1/{@link #BLUR_DOWNSAMPLE}). Каждый шаг усредняет 2×2 → гладкое
 * «frosted glass» без алиасинга даже при сильном размытии. Каждый кадр маленькая текстура
 * растягивается на экран (линейно) → размытый фон почти бесплатно.
 */
public final class WorldSnapshotCache {
    /** Сила размытия: во сколько раз уменьшается снимок. Больше = сильнее размытие (+~30% к прежним 8). */
    private static final int BLUR_DOWNSAMPLE = 10;

    // Цепочка буферов уменьшения (1/2, 1/4, 1/8, 1/16) — хватает на множитель до 16.
    private static final SimpleFramebuffer[] chain = new SimpleFramebuffer[4];
    private static SimpleFramebuffer blurFbo;
    private static boolean valid;

    private WorldSnapshotCache() {
    }

    public static boolean isValid() {
        return valid && blurFbo != null;
    }

    /** Сбросить снимок — при следующем открытии GUI он будет захвачен заново (актуальный вид мира). */
    public static void invalidate() {
        valid = false;
    }

    /** Захватить текущий main-фреймбуфер (с миром) в размытый снимок (одноразово при открытии GUI). */
    public static void capture(Framebuffer main) {
        if (main == null) return;
        int w = main.textureWidth;
        int h = main.textureHeight;
        if (w <= 0 || h <= 0) return;

        int targetW = Math.max(1, w / BLUR_DOWNSAMPLE);
        int targetH = Math.max(1, h / BLUR_DOWNSAMPLE);

        // Первый шаг отдельно (main -> chain[0]), дальше блитим только между SimpleFramebuffer'ами.
        // Важно: НЕ переиспользуем одну локаль и для main (Framebuffer), и для chain[i] (SimpleFramebuffer) —
        // иначе при обфускации (MC нет в libraryjars) ProGuard пишет неверный stack-map (Object) → VerifyError.
        int cw = Math.max(targetW, w / 2);
        int ch = Math.max(targetH, h / 2);
        chain[0] = ensure(chain[0], cw, ch);
        LiquidGlassReflectionCache.blitColor(main, chain[0]);
        int last = 0;
        while (last + 1 < chain.length && cw > targetW && ch > targetH) {
            cw = Math.max(targetW, cw / 2);
            ch = Math.max(targetH, ch / 2);
            chain[last + 1] = ensure(chain[last + 1], cw, ch);
            LiquidGlassReflectionCache.blitColor(chain[last], chain[last + 1]);
            last++;
        }
        blurFbo = chain[last];
        // blitColor в конце привязывает source на запись — возвращаем main как цель рендера.
        main.beginWrite(true);
        valid = blurFbo != null;
    }

    /** Растянуть размытый снимок на main-фреймбуфер (вместо живого рендера мира). */
    public static void blitTo(Framebuffer main) {
        if (!isValid() || main == null) return;
        LiquidGlassReflectionCache.blitColor(blurFbo, main);
        main.beginWrite(true);
    }

    private static SimpleFramebuffer ensure(SimpleFramebuffer fbo, int w, int h) {
        if (fbo == null || fbo.textureWidth != w || fbo.textureHeight != h) {
            if (fbo != null) fbo.delete();
            fbo = new SimpleFramebuffer(w, h, false);
        }
        return fbo;
    }

    public static void release() {
        for (int i = 0; i < chain.length; i++) {
            if (chain[i] != null) {
                chain[i].delete();
                chain[i] = null;
            }
        }
        blurFbo = null;
        valid = false;
    }
}

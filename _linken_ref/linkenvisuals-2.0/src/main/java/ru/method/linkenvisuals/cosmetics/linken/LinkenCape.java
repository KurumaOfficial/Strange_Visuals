package ru.method.linkenvisuals.cosmetics.linken;

import java.awt.Color;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.ProjectionType;
import com.mojang.blaze3d.systems.RenderSystem;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;
import ru.method.linkenvisuals.LinkenVisuals;
import ru.method.linkenvisuals.screen.mainmenu.CustomMainMenuScreen;
import ru.method.linkenvisuals.utils.render.ClickGuiRenderContext;
import ru.method.linkenvisuals.utils.render.ColorRGBA;
import ru.method.linkenvisuals.utils.render.LinkGuiRenderContext;
import ru.method.linkenvisuals.utils.render.Render2D;
import ru.method.linkenvisuals.utils.render.fonts.Fonts;
import ru.method.linkenvisuals.utils.render.fonts.Instance;

/**
 * Фирменный анимированный плащ Linken. Дизайн по хендоффу (тёмная ткань, неон-рамка, зелёный дождь,
 * «linken.», проявляющийся «Best Visual», внизу «@LinkenVisuals»), цвет-текстура FBO отдаётся как
 * текстура плаща через свой {@link AbstractTexture}.
 *
 * <p><b>Стоимость кадра.</b> Раньше весь дизайн перерисовывался каждый кадр: ~200 draw call'ов по
 * холсту 1536×768, причём дождь шёл через кэш прямоугольников, а его альфа меняется непрерывно —
 * то есть каждый кадр это были ~112 промахов кэша с пересборкой мешей. Теперь всё статичное
 * запекается ОДИН раз в три вспомогательных FBO (низ / рамка+подписи / «Best Visual»), а в кадре
 * остаются: блит запечённого низа, дождь и пульс ОДНИМ батчем на грань и два текстурных квада.
 * Итого ~7 draw call'ов и ноль аллокаций, плюс потолок в {@link #FRAME_INTERVAL_NS}.</p>
 */
public final class LinkenCape {

    public static final String ID = "linken_signature";
    public static final Identifier CAPE_TEXTURE = Identifier.of("linkenvisuals", "linken_signature_cape");
    private static final Identifier OVERLAY_TEXTURE = Identifier.of("linkenvisuals", "linken_signature_cape_overlay");
    private static final Identifier BEST_VISUAL_TEXTURE = Identifier.of("linkenvisuals", "linken_signature_cape_bv");
    // Статичный снимок дизайна для иконки в косметике (обычная текстура, снята один раз из готового кадра).
    private static final Identifier ICON_TEXTURE = Identifier.of("linkenvisuals", "linken_signature_cape_icon");

    // Текстура плаща 64×32 ×SHEET → грань 10×16 ×SHEET.
    // SHEET=16 → 1024×512, грань 160×256: столько же, сколько у HD-плащей с laby.net, и в 16 раз больше
    // ванильной. На экране плащ занимает от силы ~100 px, так что запас всё ещё кратный, а вот стоимость
    // композита кадра падает в 2.25 раза против прежних 24 (1536×768).
    private static final int SHEET = 16;
    private static final int TEX_W = 64 * SHEET;
    private static final int TEX_H = 32 * SHEET;
    private static final int FACE_X = 1 * SHEET, FACE_Y = 1 * SHEET, FACE_W = 10 * SHEET, FACE_H = 16 * SHEET;
    private static final int FACE2_X = 12 * SHEET;       // внутренняя грань — рисуем тот же дизайн

    private static final float CANVAS_W = 400f, CANVAS_H = 640f;

    /**
     * Потолок перерисовки анимации плаща. 30 Гц: дождь и пульс на ткани размером с ладонь от «каждый
     * кадр» неотличимы, а на 100+ FPS это кратная экономия — композит перестаёт зависеть от FPS вообще.
     */
    private static final long FRAME_INTERVAL_NS = 1_000_000_000L / 30L;

    // Выход двойной буферизован: плащ сэмплит ГОТОВЫЙ кадр (front), а рисуем мы в back. Иначе запись
    // идёт в ту же текстуру, которую GPU прямо сейчас читает при отрисовке плаща, и драйвер вставляет
    // ожидание — именно на этом висела почти вся стоимость анимации.
    private static SimpleFramebuffer front;
    private static SimpleFramebuffer back;
    private static SimpleFramebuffer baseFbo;            // запечено: ткань, штриховка, блобы
    private static SimpleFramebuffer overlayFbo;         // запечено: неон-рамка, «linken.», «@LinkenVisuals»
    private static SimpleFramebuffer bestVisualFbo;      // запечено: «Best Visual» (альфа и сдвиг — в кадре)
    private static boolean registered;
    private static boolean baked;
    private static boolean drawnOnce;
    private static boolean iconCaptured;
    private static long lastDrawNs;
    private static final long START = System.nanoTime();

    // Кадровый гейт: рендерим FBO только если плащ реально надет (флаг ставит resolveCapeTexture).
    private static volatile boolean usedThisFrame;
    private static boolean usedLastFrame;

    private LinkenCape() {
    }

    /** Идентификатор текстуры плаща (для resolveCapeTexture). Помечает плащ как используемый в этом кадре. */
    public static Identifier texture() {
        usedThisFrame = true;
        return CAPE_TEXTURE;
    }

    /** Пометить FBO как используемый, не запрашивая текстуру — для иконки в сетке косметики,
     *  чтобы дизайн анимировался в ячейке даже если плащ не выбран/не надет. */
    public static void markUsed() {
        usedThisFrame = true;
    }

    /** Статичная «картинка» дизайна для иконки в косметике; пока снимок не снят — живой кадр (1-2 кадра). */
    public static Identifier iconTexture() {
        usedThisFrame = true;   // разбудить renderFrame: он соберёт кадр и снимет снимок
        return iconCaptured ? ICON_TEXTURE : CAPE_TEXTURE;
    }

    /** Снят ли уже статичный снимок (тогда iconTexture — готовая грань, сэмплить целиком). */
    public static boolean iconReady() {
        return iconCaptured;
    }

    /** Раз в кадр (GameRenderer.render HEAD). Обновляет анимированный кадр, если плащ где-то нужен. */
    public static void renderFrame() {
        boolean render = usedLastFrame;
        usedLastFrame = usedThisFrame;
        usedThisFrame = false;
        try {
            // Регистрируем текстуру FBO ВСЕГДА (уже с 1-го кадра, ДО первого сэмпла плаща). Раньше это
            // стояло за гейтом render — и в первые кадры MC не находил текстуру, кэшировал битую
            // ResourceTexture («Missing resource»), после чего плащ оставался невидимым.
            ensureFbo();
            if (!render) {
                return;
            }
            long now = System.nanoTime();
            if (baked && now - lastDrawNs < FRAME_INTERVAL_NS) {
                return;
            }
            lastDrawNs = now;
            if (!baked) {
                if (guiFading()) {
                    return; // Render2D домножает альфу на фейд GUI — запеклись бы притушенные слои
                }
                bake();
            }
            composeFrame();
        } catch (Throwable t) {
            LinkenVisuals.LOGGER.warn("[LinkenCape] render failed: {}", t.toString());
        }
    }

    /** Идёт ли сейчас анимация затухания GUI (Render2D в этот момент тушит все цвета). */
    private static boolean guiFading() {
        if (ClickGuiRenderContext.isActive() && ClickGuiRenderContext.isClosing()) {
            return true;
        }
        return LinkGuiRenderContext.getFadeMultiplier() < 1f;
    }

    private static void ensureFbo() {
        if (front == null) {
            // Конструктор SimpleFramebuffer биндит буфер и сдвигает вьюпорт — вернём главный буфер сами.
            front = createFbo();
            back = createFbo();
            baseFbo = createFbo();
            overlayFbo = createFbo();
            bestVisualFbo = createFbo();
            // Трилинейная фильтрация с мип-мапами на выходных буферах: иконка в косметике уменьшает грань
            // 160→~31px, и без мип-мапов тонкий зелёный дождь сыпал алиасинг-искры. С мип-цепочкой GPU
            // сам берёт нужный уровень детализации — дизайн полный, искр нет (и плащ в мире без шиммера).
            enableTrilinear(front);
            enableTrilinear(back);
            Framebuffer main = MinecraftClient.getInstance().getFramebuffer();
            main.beginWrite(false);
            GL11.glViewport(0, 0, main.viewportWidth, main.viewportHeight);
        }
        if (!registered) {
            var textures = MinecraftClient.getInstance().getTextureManager();
            textures.registerTexture(CAPE_TEXTURE, new FboTexture(() -> front));
            textures.registerTexture(OVERLAY_TEXTURE, new FboTexture(() -> overlayFbo));
            textures.registerTexture(BEST_VISUAL_TEXTURE, new FboTexture(() -> bestVisualFbo));
            registered = true;
            LinkenVisuals.LOGGER.info("[LinkenCape] FBO-текстура зарегистрирована ({}x{})", TEX_W, TEX_H);
        }
    }

    /** Включить трилинейную фильтрацию (LINEAR_MIPMAP_LINEAR) на цвет-текстуре FBO и построить мип-цепочку. */
    private static void enableTrilinear(SimpleFramebuffer fbo) {
        GlStateManager._bindTexture(fbo.getColorAttachment());
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_LINEAR_MIPMAP_LINEAR);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_LINEAR);
        GL30.glGenerateMipmap(GL11.GL_TEXTURE_2D);
    }

    /** Новый прозрачный FBO нужного размера, очищенный сырым GL (иначе плащ сэмплит мусор). */
    private static SimpleFramebuffer createFbo() {
        SimpleFramebuffer created = new SimpleFramebuffer(TEX_W, TEX_H, false);
        created.setClearColor(0f, 0f, 0f, 0f);
        created.beginWrite(false);
        GL11.glViewport(0, 0, TEX_W, TEX_H);
        GL11.glClearColor(0f, 0f, 0f, 0f);
        GL11.glClear(GL11.GL_COLOR_BUFFER_BIT);
        return created;
    }

    // ---------- запекание статики ----------

    private static void bake() {
        withTarget(baseFbo, true, () -> {
            MatrixStack ms = new MatrixStack();
            // Тёмная подложка на всю область граней плаща (края не просвечивают).
            Render2D.drawRoundedRect(ms, 0, 0, 22 * SHEET, 17 * SHEET, 0f, new Color(7, 11, 9, 255));
            drawFabric(ms, FACE_X, FACE_Y, FACE_W, FACE_H);
            drawFabric(ms, FACE2_X, FACE_Y, FACE_W, FACE_H);
        });
        withTarget(overlayFbo, true, () -> {
            MatrixStack ms = new MatrixStack();
            drawFrameAndTitles(ms, FACE_X, FACE_Y, FACE_W, FACE_H);
            drawFrameAndTitles(ms, FACE2_X, FACE_Y, FACE_W, FACE_H);
        });
        withTarget(bestVisualFbo, true, () -> {
            MatrixStack ms = new MatrixStack();
            drawBestVisual(ms, FACE_X, FACE_Y, FACE_W, FACE_H);
            drawBestVisual(ms, FACE2_X, FACE_Y, FACE_W, FACE_H);
        });
        baked = true;
        LinkenVisuals.LOGGER.info("[LinkenCape] статичные слои запечены ({}x{})", TEX_W, TEX_H);
    }

    // ---------- кадр ----------

    private static void composeFrame() {
        SimpleFramebuffer target = back;
        composeInto(target, (System.nanoTime() - START) / 1_000_000_000f);
        // Обновляем мип-цепочку свежего кадра (ПОСЛЕ отрисовки, когда текстура уже не draw-таргет) — иначе
        // иконка косметики при уменьшении грани сэмплит только 0-й уровень и ловит алиасинг-искры дождя.
        GlStateManager._bindTexture(target.getColorAttachment());
        GL30.glGenerateMipmap(GL11.GL_TEXTURE_2D);
        // Свежий кадр становится тем, что сэмплит плащ; в прошлый будем рисовать следующим заходом.
        back = front;
        front = target;
        if (!drawnOnce) {
            drawnOnce = true;
            LinkenVisuals.LOGGER.info("[LinkenCape] анимированный плащ активен ({}x{})", TEX_W, TEX_H);
        }
        if (!iconCaptured) {
            try {
                captureIcon();
            } catch (Throwable t) {
                iconCaptured = true; // не долбим захват каждый кадр при ошибке — иконка живёт на live-FBO
                LinkenVisuals.LOGGER.warn("[LinkenCape] снимок иконки не удался: {}", t.toString());
            }
        }
    }

    /** Полный композит дизайна в target на момент времени t (сек). Общий код живого кадра и снимка иконки. */
    private static void composeInto(SimpleFramebuffer target, float t) {
        withTarget(target, false, () -> {
            // Низ дизайна — сырым копированием пикселей: ни шейдера, ни проекции, ни UV-развороток.
            GL30.glBindFramebuffer(GL30.GL_READ_FRAMEBUFFER, baseFbo.fbo);
            GL30.glBlitFramebuffer(0, 0, TEX_W, TEX_H, 0, 0, TEX_W, TEX_H,
                    GL11.GL_COLOR_BUFFER_BIT, GL11.GL_NEAREST);
            GL30.glBindFramebuffer(GL30.GL_READ_FRAMEBUFFER, target.fbo);

            MatrixStack ms = new MatrixStack();
            float s = FACE_W / CANVAS_W;
            float pulse = 0.55f + 0.45f * (0.5f - 0.5f * (float) Math.cos(t / 4.5f * 2f * Math.PI));

            drawRain(ms, FACE_X, FACE_Y, FACE_W, FACE_H, s, t);
            drawRain(ms, FACE2_X, FACE_Y, FACE_W, FACE_H, s, t);
            drawBlob(ms, FACE_X + 0.50f * FACE_W, FACE_Y + 0.46f * FACE_H, 200f * s, acc(0.18f * pulse));
            drawBlob(ms, FACE2_X + 0.50f * FACE_W, FACE_Y + 0.46f * FACE_H, 200f * s, acc(0.18f * pulse));

            // Поля под неон-рамкой закрываем цветом ткани: капли, вылетевшие за рамку, иначе торчат
            // зелёными диагональными штрихами в углах — и на иконке в косметике, и на плаще в мире.
            maskMargins(ms, FACE_X, s);
            maskMargins(ms, FACE2_X, s);

            // Рамка и подписи идут поверх дождя — как в оригинальном порядке слоёв.
            drawSheet(ms, OVERLAY_TEXTURE, 1f, 0f);
            float cycle = frac(t / 7f);
            float bvAlpha;
            if (cycle < 0.10f) bvAlpha = 0f;
            else if (cycle < 0.32f) bvAlpha = (cycle - 0.10f) / 0.22f;
            else if (cycle < 0.70f) bvAlpha = 1f;
            else bvAlpha = Math.max(0f, 1f - (cycle - 0.70f) / 0.30f);
            if (bvAlpha > 0.004f) {
                drawSheet(ms, BEST_VISUAL_TEXTURE, bvAlpha, (1f - bvAlpha) * 5f * s);
            }
        });
    }

    /**
     * Одноразовый статичный снимок дизайна для иконки в косметике: собираем детерминированный кадр
     * (t=3.5с — дождь в середине падения, «Best Visual» полностью проявлен), читаем пиксели грани и
     * уменьшаем 2×2 box-фильтром в обычную текстуру 80×128. Иконка сэмплит ЕЁ — «просто картинка»:
     * не обновляется (не живой FBO) и не искрит (усреднение убивает алиасинг тонкого дождя).
     */
    private static void captureIcon() {
        composeInto(back, 3.5f);                      // рисуем во «вчерашний» буфер, свап не нужен
        java.nio.ByteBuffer buf = org.lwjgl.BufferUtils.createByteBuffer(FACE_W * FACE_H * 4);
        GL30.glBindFramebuffer(GL30.GL_READ_FRAMEBUFFER, back.fbo);
        GL11.glReadPixels(FACE_X, FACE_Y, FACE_W, FACE_H, GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE, buf);
        GL30.glBindFramebuffer(GL30.GL_READ_FRAMEBUFFER, 0);
        int dw = FACE_W / 2, dh = FACE_H / 2;         // 160×256 → 80×128
        NativeImage img = new NativeImage(NativeImage.Format.RGBA, dw, dh, false);
        for (int y = 0; y < dh; y++) {
            for (int x = 0; x < dw; x++) {
                int r = 0, g = 0, b = 0;
                for (int sy = 0; sy < 2; sy++) {
                    for (int sx = 0; sx < 2; sx++) {
                        int i = (((y * 2 + sy) * FACE_W) + (x * 2 + sx)) * 4;
                        r += buf.get(i) & 0xFF;
                        g += buf.get(i + 1) & 0xFF;
                        b += buf.get(i + 2) & 0xFF;
                    }
                }
                // Альфа из FBO «дырявая»: дефолтный бленд MC пишет в альфа-канал src*1+dst*0, и каждый
                // полупрозрачный мазок (блоб, капля) затирает её своей. Грань дизайна непрозрачна по
                // построению (опак-подложка) — форсируем 255, иначе иконка выходит призрачной.
                img.setColorArgb(x, y, 0xFF000000 | ((r / 4) << 16) | ((g / 4) << 8) | (b / 4));
            }
        }
        NativeImageBackedTexture tex = new NativeImageBackedTexture(img);
        tex.setFilter(true, false);                   // LINEAR: мягкое масштабирование в ячейке
        tex.upload();
        MinecraftClient.getInstance().getTextureManager().registerTexture(ICON_TEXTURE, tex);
        iconCaptured = true;
        LinkenVisuals.LOGGER.info("[LinkenCape] статичная иконка снята ({}x{})", dw, dh);
    }

    /**
     * Выполнить отрисовку в указанный FBO с полным сохранением GL-стейта.
     *
     * <p>КРИТИЧНО про вьюпорт: FBO 1536×768 ≠ размер окна, поэтому под него нужен свой вьюпорт. Но
     * RenderSystem.viewport кэшируется GlStateManager и рассинхронивается → штатный восстанавливающий
     * main.beginWrite(true) пропускает реальный glViewport, и остаток кадра (мир+GUI) ужимается в
     * вьюпорт 1536×768 в ЛЕВОМ-НИЖНЕМ углу окна («гуи уезжает»). Решение: НЕ трогаем кэш RenderSystem
     * вообще — bind через beginWrite(false), а вьюпорт/очистку делаем СЫРЫМ GL11.</p>
     *
     * <p>Про флип: цвет-аттачмент FBO хранится «снизу вверх» (GL row 0 = низ вьюпорта). Плащ сэмплит
     * текстуру фиксированными UV (v=0 = верх арта), как обычный PNG. Чтобы FBO совпал с PNG, рисуем с
     * bottom-left ortho — это запекает верт. флип, и плащ выходит «как надо».</p>
     */
    private static void withTarget(SimpleFramebuffer target, boolean clear, Runnable draw) {
        MinecraftClient mc = MinecraftClient.getInstance();
        Framebuffer main = mc.getFramebuffer();

        // НИКАКИХ glGetIntegerv/glIsEnabled/glGetBoolean: это синхронные запросы к драйверу, каждый
        // останавливает конвейер до опустошения очереди команд. Именно на них уходила почти вся
        // стоимость плаща — на 200+ FPS три стойла за кадр съедали ~4 мс. Восстанавливаем по известным
        // значениям: renderFrame зовётся в HEAD renderWorld, там вьюпорт = весь главный буфер, а глубина
        // включена и пишется (дальше мир всё равно выставляет их сам).
        Matrix4f prevProj = new Matrix4f(RenderSystem.getProjectionMatrix());
        ProjectionType prevProjType = RenderSystem.getProjectionType();
        Matrix4fStack mv = RenderSystem.getModelViewStack();
        boolean pushed = false;

        try {
            RenderSystem.colorMask(true, true, true, true);
            target.beginWrite(false);
            GL11.glViewport(0, 0, TEX_W, TEX_H);
            if (clear) {
                GL11.glClearColor(0f, 0f, 0f, 0f);
                GL11.glClear(GL11.GL_COLOR_BUFFER_BIT);
            }
            RenderSystem.setProjectionMatrix(new Matrix4f().setOrtho(0f, TEX_W, 0f, TEX_H, -1000f, 1000f), ProjectionType.ORTHOGRAPHIC);
            mv.pushMatrix();
            pushed = true;
            mv.identity();
            RenderSystem.disableDepthTest(); // 2D-слои, глубина не нужна
            RenderSystem.depthMask(false);
            draw.run();
        } finally {
            if (pushed) mv.popMatrix();
            main.beginWrite(false);
            GL11.glViewport(0, 0, main.viewportWidth, main.viewportHeight);
            RenderSystem.setProjectionMatrix(prevProj, prevProjType);
            RenderSystem.enableDepthTest();
            RenderSystem.depthMask(true);
        }
    }

    // ---------- Дизайн ----------

    private static Color acc(float a) {
        Color c = CustomMainMenuScreen.ACCENT;
        return new Color(c.getRed(), c.getGreen(), c.getBlue(), clampA(a));
    }

    private static int clampA(float a) {
        return Math.max(0, Math.min(255, Math.round(a * 255f)));
    }

    /** Статичный низ грани: база ткани, штриховка, пятнистая подсветка. */
    private static void drawFabric(MatrixStack ms, float fx, float fy, float fw, float fh) {
        float s = fw / CANVAS_W;               // масштаб холста → грань
        // 1) База ткани: почти вертикальный градиент #0c1410 → #050807.
        Render2D.drawRoundedVerticalGradient(ms, fx, fy, fw, fh, 5f * s, new Color(0x0c, 0x14, 0x10), new Color(0x05, 0x08, 0x07));
        // 2) Штриховка -45°.
        Render2D.drawHatch(ms, fx, fy, fw, fh, 9f * s, 1f * s, new Color(255, 255, 255, 4));
        // 3) Пятнистая подсветка (мягкие блобы accent).
        drawBlob(ms, fx + 0.50f * fw, fy + 0.42f * fh, 150f * s, acc(0.12f));
        drawBlob(ms, fx + 0.28f * fw, fy + 0.24f * fh, 95f * s, acc(0.08f));
        drawBlob(ms, fx + 0.72f * fw, fy + 0.66f * fh, 105f * s, acc(0.07f));
        drawBlob(ms, fx + 0.40f * fw, fy + 0.84f * fh, 85f * s, acc(0.05f));
    }

    /** Поля грани (8px до неон-рамки) — заливка базовым цветом ткани поверх дождя. */
    private static void maskMargins(MatrixStack ms, float fx, float s) {
        Color cloth = new Color(0x09, 0x0e, 0x0b, 255);
        float mg = 8f * s;
        Render2D.drawRoundedRect(ms, fx, (float) FACE_Y, (float) FACE_W, mg, 0f, cloth);
        Render2D.drawRoundedRect(ms, fx, FACE_Y + FACE_H - mg, (float) FACE_W, mg, 0f, cloth);
        Render2D.drawRoundedRect(ms, fx, (float) FACE_Y, mg, (float) FACE_H, 0f, cloth);
        Render2D.drawRoundedRect(ms, fx + FACE_W - mg, (float) FACE_Y, mg, (float) FACE_H, 0f, cloth);
    }

    /** Статичный верх грани: неон-рамка + «linken.» + «@LinkenVisuals». */
    private static void drawFrameAndTitles(MatrixStack ms, float fx, float fy, float fw, float fh) {
        float s = fw / CANVAS_W;
        // Неон-рамка (inset 8px, 2px #b7f4d8) с двойным свечением: SDF-бордер с размытой внешней
        // кромкой, БЕЗ заливки интерьера, затем поверх — чёткая рамка.
        float bx = fx + 8f * s, by = fy + 8f * s, bw = fw - 16f * s, bh = fh - 16f * s;
        Render2D.drawBorder(ms, bx, by, bw, bh, 4f * s, 1.5f, 6f * s, acc(0.42f));
        Render2D.drawBorder(ms, bx, by, bw, bh, 4f * s, 1.2f, 2.6f * s, acc(0.22f));
        Render2D.drawBorder(ms, bx, by, bw, bh, 4f * s, 2f * s, new ColorRGBA(new Color(0xb7, 0xf4, 0xd8, 230)));

        // «linken» + акцентная точка, по вертикали 46%.
        Instance golos = Fonts.GOLOS_SEMI.getFont(40f * s);
        float lw = golos.getWidth("linken");
        float dw = golos.getWidth(".");
        float lx = fx + (fw - (lw + dw)) / 2f;
        float ly = fy + 0.46f * fh - golos.getHeight() / 2f;
        Render2D.drawFontGlow(ms, golos, "linken", lx, ly, new Color(0xee, 0xf2, 0xef), acc(0.4f), 26f * s);
        Render2D.drawFont(ms, golos, ".", lx + lw, ly, acc(1f)); // точка — статичная ярко-зелёная

        // «@LinkenVisuals» — низ, 28px от края.
        Instance mono = Fonts.PLEXMONO.getFont(21f * s);
        float aw = mono.getWidth("@LinkenVisuals");
        float ay = fy + fh - 28f * s - mono.getHeight();
        Render2D.drawFontGlow(ms, mono, "@LinkenVisuals", fx + (fw - aw) / 2f, ay, acc(0.85f), acc(0.5f), 14f * s);
    }

    /** «Best Visual» на прозрачном — в кадре гасится альфой квада и слегка едет по Y. */
    private static void drawBestVisual(MatrixStack ms, float fx, float fy, float fw, float fh) {
        float s = fw / CANVAS_W;
        Instance golos = Fonts.GOLOS_SEMI.getFont(40f * s);
        float ly = fy + 0.46f * fh - golos.getHeight() / 2f;
        Instance unb = Fonts.UNBOUNDED.getFont(11f * s);
        float bvY = ly + golos.getHeight() + 10f * s;
        drawSpaced(ms, unb, "Best Visual", fx, fw, bvY, acc(1f), 0.3f * 11f * s, acc(0.7f), 14f * s);
    }

    /**
     * Мягкое радиальное свечение БЕЗ backdrop-blur, ОДНИМ батчем: концентрические круги от большого
     * тусклого к малому яркому. (drawBlurredRect сэмплит фреймбуфер многопроходно и внутри нашего
     * FBO-рендера ломал GL-стейт → панель косметики уезжала в угол.)
     */
    private static void drawBlob(MatrixStack ms, float cx, float cy, float r, Color color) {
        int rings = 7;
        int segments = 32;
        float t = color.getAlpha() / 255f;                        // целевая альфа в центре
        // Альфа на кольцо так, чтобы rings наложений дали В ЦЕНТРЕ ~t (а не копились к непрозрачному).
        int perA = Math.max(1, Math.round((1f - (float) Math.pow(1f - t, 1.0 / rings)) * 255f));
        int argb = new Color(color.getRed(), color.getGreen(), color.getBlue(), perA).getRGB();

        Matrix4f matrix = ms.peek().getPositionMatrix();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        BufferBuilder builder = RenderSystem.renderThreadTesselator()
                .begin(VertexFormat.DrawMode.TRIANGLES, VertexFormats.POSITION_COLOR);
        for (int ring = rings; ring >= 1; ring--) {
            float rr = r * ring / rings;
            for (int i = 0; i < segments; i++) {
                double a0 = (Math.PI * 2.0) * i / segments;
                double a1 = (Math.PI * 2.0) * (i + 1) / segments;
                builder.vertex(matrix, cx, cy, 0f).color(argb);
                builder.vertex(matrix, cx + (float) (Math.cos(a0) * rr), cy + (float) (Math.sin(a0) * rr), 0f).color(argb);
                builder.vertex(matrix, cx + (float) (Math.cos(a1) * rr), cy + (float) (Math.sin(a1) * rr), 0f).color(argb);
            }
        }
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        BufferRenderer.drawWithGlobalProgram(builder.end());
        RenderSystem.enableCull();
    }

    // Точные 28 капель дождя из спеки (14a): {left%, w(px), h(px), dur(s), delay(s), op}.
    private static final float[][] DROPS = {
        {6, 2, 64, 1.6f, 0f, 0.55f}, {12, 1.5f, 42, 2.1f, 0.7f, 0.35f}, {19, 2, 78, 1.3f, 0.3f, 0.8f},
        {26, 1.5f, 38, 2.4f, 1.4f, 0.3f}, {33, 2, 58, 1.7f, 0.9f, 0.6f}, {41, 2, 86, 1.15f, 0.2f, 0.9f},
        {48, 1.5f, 44, 2.2f, 1.8f, 0.4f}, {55, 2, 70, 1.45f, 0.5f, 0.75f}, {62, 1.5f, 36, 2.5f, 1.1f, 0.3f},
        {69, 2, 80, 1.25f, 0.8f, 0.85f}, {76, 2, 54, 1.8f, 0.1f, 0.55f}, {83, 1.5f, 46, 2.3f, 1.6f, 0.4f},
        {90, 2, 72, 1.5f, 0.6f, 0.7f}, {96, 1.5f, 40, 2f, 1.2f, 0.35f}, {3, 1.5f, 48, 1.9f, 1f, 0.45f},
        {9, 2, 68, 1.35f, 1.5f, 0.7f}, {16, 1.5f, 40, 2.2f, 0.2f, 0.35f}, {23, 2, 74, 1.4f, 1.9f, 0.75f},
        {29, 1.5f, 44, 2f, 0.5f, 0.4f}, {37, 2, 62, 1.55f, 1.3f, 0.65f}, {45, 2, 82, 1.2f, 0.9f, 0.85f},
        {52, 1.5f, 38, 2.35f, 0.1f, 0.3f}, {59, 2, 66, 1.5f, 1.7f, 0.7f}, {66, 1.5f, 46, 2.1f, 0.4f, 0.4f},
        {73, 2, 76, 1.3f, 1.05f, 0.8f}, {80, 1.5f, 42, 2.25f, 1.85f, 0.35f}, {87, 2, 60, 1.6f, 0.75f, 0.6f},
        {93, 2, 70, 1.4f, 1.45f, 0.7f},
    };

    /**
     * Дождь: точные капли, слой повёрнут на 10° (как в спеке). Капля: градиент прозрачный→accent→белый,
     * падение сверху (−130px) вниз на 940px за dur, envelope opacity 0→1(6%)→hold→0(100%).
     * Все 56 квадов уходят ОДНИМ батчем — раньше это были 56 вызовов кэшированного прямоугольника,
     * и каждый промахивался мимо кэша, потому что альфа капли меняется непрерывно.
     */
    private static void drawRain(MatrixStack ms, float fx, float fy, float fw, float fh, float s, float t) {
        // Дождь держим СТРОГО внутри неон-рамки (inset 8px): капля не может вылезти в поля/углы. Раньше слой
        // был повёрнут на 10° и падал на 940px далеко за грань — диагональные «хвосты» торчали в углах (артефакт).
        float bx = fx + 8f * s, by = fy + 8f * s, bw = fw - 16f * s, bh = fh - 16f * s;
        Matrix4f matrix = ms.peek().getPositionMatrix();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        BufferBuilder builder = RenderSystem.renderThreadTesselator()
                .begin(VertexFormat.DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        // Цвета капли считаем битами (base RGB | alpha<<24), без new Color на каплю: раньше ~250 Color/композит.
        Color accCol = CustomMainMenuScreen.ACCENT;
        int accentRGB = (accCol.getRed() << 16) | (accCol.getGreen() << 8) | accCol.getBlue(); // 0x00RRGGBB
        int transparent = accentRGB;                    // getRGB() при alpha=0 = 0x00RRGGBB — инвариант цикла
        for (float[] d : DROPS) {
            float w = d[1] * s, h = d[2] * s, dur = d[3], delay = d[4], baseOp = d[5];
            float left = Math.max(bx, Math.min(bx + d[0] / 100f * bw, bx + bw - w)); // колонка внутри рамки
            float prog = frac((t - delay) / dur);
            float fade;
            if (prog < 0.06f) fade = prog / 0.06f;
            else if (prog < 0.88f) fade = 1f;
            else fade = (1f - prog) / 0.12f;
            float op = Math.max(0f, Math.min(1f, baseOp * fade));
            if (op <= 0.01f) continue;
            float y = by - h + prog * (bh + h);         // падение ВНУТРИ рамки: вход сверху, выход снизу
            float mid = y + h * 0.62f;
            float top = Math.max(y, by), bot = Math.min(y + h, by + bh); // клип по кромкам рамки
            if (bot <= top) continue;
            float m = Math.max(top, Math.min(mid, bot));
            int accent = accentRGB | (clampA(0.75f * op) << 24);
            int tip = 0x00eafff3 | (clampA(op) << 24);
            if (m > top) quad(builder, matrix, left, top, left + w, m, transparent, accent);
            if (bot > m) quad(builder, matrix, left, m, left + w, bot, accent, tip);
        }
        // endNullable: если в этот момент ни одна капля не видна, буфер пустой — end() бы бросил.
        BuiltBuffer built = builder.endNullable();
        if (built != null) {
            RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
            BufferRenderer.drawWithGlobalProgram(built);
        }
        RenderSystem.enableCull();
    }

    /** Вертикальный градиентный квад в батч. */
    private static void quad(BufferBuilder builder, Matrix4f matrix, float x, float y, float x2, float y2,
                             int topArgb, int bottomArgb) {
        builder.vertex(matrix, x, y, 0f).color(topArgb);
        builder.vertex(matrix, x, y2, 0f).color(bottomArgb);
        builder.vertex(matrix, x2, y2, 0f).color(bottomArgb);
        builder.vertex(matrix, x2, y, 0f).color(topArgb);
    }

    /**
     * Наложить запечённый слой на весь лист. UV 1:1 к геометрии: ortho здесь bottom-left, а слой
     * рисовался в такой же — значит пиксель (x,y) лежит в текстуре ровно в (x/W, y/H).
     */
    private static void drawSheet(MatrixStack ms, Identifier texture, float alpha, float offsetY) {
        Matrix4f matrix = ms.peek().getPositionMatrix();
        int argb = new Color(255, 255, 255, clampA(alpha)).getRGB();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
        RenderSystem.setShaderTexture(0, texture);
        BufferBuilder builder = RenderSystem.renderThreadTesselator()
                .begin(VertexFormat.DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        builder.vertex(matrix, 0f, offsetY, 0f).texture(0f, 0f).color(argb);
        builder.vertex(matrix, 0f, TEX_H + offsetY, 0f).texture(0f, 1f).color(argb);
        builder.vertex(matrix, TEX_W, TEX_H + offsetY, 0f).texture(1f, 1f).color(argb);
        builder.vertex(matrix, TEX_W, offsetY, 0f).texture(1f, 0f).color(argb);
        BufferRenderer.drawWithGlobalProgram(builder.end());
        RenderSystem.enableCull();
    }

    /** Текст с трекингом (letter-spacing) по центру грани + свечение. */
    private static void drawSpaced(MatrixStack ms, Instance font, String text, float fx, float fw, float y,
                                   Color color, float spacing, Color glow, float glowR) {
        float total = 0f;
        for (int i = 0; i < text.length(); i++) total += font.getWidth(String.valueOf(text.charAt(i))) + spacing;
        total -= spacing;
        float x = fx + (fw - total) / 2f;
        for (int i = 0; i < text.length(); i++) {
            String ch = String.valueOf(text.charAt(i));
            Render2D.drawFontGlow(ms, font, ch, x, y, color, glow, glowR);
            x += font.getWidth(ch) + spacing;
        }
    }

    private static float frac(float v) {
        return v - (float) Math.floor(v);
    }

    /**
     * Текстура, отдающая цвет-аттачмент FBO как glId. Буфер берётся через поставщика: выход двойной
     * буферизован и меняется местами каждый композит. close()/clearGlId не трогают FBO.
     */
    private static final class FboTexture extends AbstractTexture {
        private final java.util.function.Supplier<Framebuffer> source;

        private FboTexture(java.util.function.Supplier<Framebuffer> source) {
            this.source = source;
        }

        @Override
        public int getGlId() {
            return source.get().getColorAttachment();
        }
    }
}

package ru.method.linkenvisuals.utils.render;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.gui.screen.Screen;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;

import com.mojang.blaze3d.systems.RenderSystem;

import ru.method.linkenvisuals.screen.mainmenu.CustomMainMenuScreen;
import ru.method.linkenvisuals.screen.clickgui.ClickGui;


public final class LiquidGlassReflectionCache {
    private static final int MAIN_MENU_CAPTURE_DOWNSAMPLE = 1;
    private static final int GAMEPLAY_CAPTURE_DOWNSAMPLE = 2;
    private static final int GAMEPLAY_CAPTURE_DOWNSAMPLE_CLICKGUI = 4;

    public enum ReflectionSource {
        MAIN_MENU,
        GAMEPLAY,
        CLICK_GUI
    }

    private static SimpleFramebuffer mainMenuFramebuffer;
    private static SimpleFramebuffer gameplayFramebuffer;
    private static SimpleFramebuffer clickGuiFramebuffer;
    private static boolean mainMenuCaptured;
    private static boolean gameplayCaptured;
    private static boolean clickGuiCaptured;
    private static volatile boolean mainMenuRequested;
    private static volatile boolean gameplayRequested;
    private static volatile long mainMenuCapturedFrameId = -1L;
    private static volatile long gameplayCapturedFrameId = -1L;
    private static volatile long clickGuiCapturedFrameId = -1L;
    // Кадр, в котором liquid-glass реально брал GAMEPLAY-текстуру. Если стеклянные элементы давно
    // не рисовались, eager-захват в начале HUD-кадра — пустой полноэкранный блит, его пропускаем;
    // первый после простоя кадр захватит ленивый путь из BuiltLiquidGlassNew.
    private static volatile long gameplayUsedFrameId = -1L;

    private LiquidGlassReflectionCache() {
    }

    public static void captureMainMenu() {
        captureMainMenu(false);
    }

    public static void captureMainMenu(boolean force) {
        RenderSystem.assertOnRenderThread();
        if (!force && !needsCapture(ReflectionSource.MAIN_MENU)) {
            return;
        }
        if (alreadyCapturedThisFrame(ReflectionSource.MAIN_MENU)) {
            clearRequest(ReflectionSource.MAIN_MENU);
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        Screen currentScreen = client.currentScreen;
        if (!(currentScreen instanceof CustomMainMenuScreen)) {
            mainMenuCaptured = false;
            mainMenuCapturedFrameId = -1L;
            if (mainMenuFramebuffer != null) {
                mainMenuFramebuffer.delete();
                mainMenuFramebuffer = null;
            }
            clearRequest(ReflectionSource.MAIN_MENU);
            return;
        }

        capture(client.getFramebuffer(), ReflectionSource.MAIN_MENU);
    }

    public static void captureGameplay() {
        captureGameplay(false);
    }

    public static void ensureGameplayCapturedForFrame() {
        if (isCapturedThisFrame(ReflectionSource.GAMEPLAY)) {
            return;
        }
        if (ColorUtils.blocksGameplayReflectionRecapture()) {
            return;
        }
        requestCapture(ReflectionSource.GAMEPLAY);
        captureGameplay(true);
    }

    /**
     * Called at {@code InGameHud.render} HEAD — overlay GUI is not composited yet, capture is safe
     * even when Link/Window GUI screen is open.
     */
    public static void captureGameplayForHudFrame() {
        if (isCapturedThisFrame(ReflectionSource.GAMEPLAY)) {
            return;
        }
        // Никто не использовал отражение в последние кадры — не тратим полноэкранный блит впустую.
        if (RenderFrameTracker.getFrameId() - gameplayUsedFrameId > 3L) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.world == null) {
            return;
        }
        captureGameplay(true);
    }

    /** Отмечает, что в этом кадре liquid-glass реально запросил GAMEPLAY-отражение. */
    public static void markGameplayReflectionUsed() {
        gameplayUsedFrameId = RenderFrameTracker.getFrameId();
    }

    public static void ensureMainMenuCapturedForFrame() {
        requestCapture(ReflectionSource.MAIN_MENU);
        captureMainMenu(true);
    }

    /**
     * Captures gameplay/main-menu reflection only when a liquid draw requested it this frame.
     */
    public static void captureIfRequested(ReflectionSource source) {
        if (source == ReflectionSource.MAIN_MENU) {
            captureMainMenu(false);
        } else if (source == ReflectionSource.CLICK_GUI) {
            captureClickGuiBackdrop();
        } else {
            captureGameplay(false);
        }
    }

    public static void captureClickGuiBackdrop() {
        captureClickGuiBackdrop(false);
    }

    /**
     * Captures the world backdrop before HUD is drawn — used by ClickGUI liquid glass (no HUD in texture).
     * When {@code force} is true, recaptures even if already captured this frame (preferred right before panel draw).
     */
    public static void captureClickGuiBackdrop(boolean force) {
        RenderSystem.assertOnRenderThread();
        if (!force && alreadyCapturedThisFrame(ReflectionSource.CLICK_GUI)) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || !(client.currentScreen instanceof ClickGui)) {
            clickGuiCaptured = false;
            clickGuiCapturedFrameId = -1L;
            return;
        }
        capture(client.getFramebuffer(), ReflectionSource.CLICK_GUI);
    }

    public static void captureGameplay(boolean force) {
        RenderSystem.assertOnRenderThread();
        MinecraftClient client = MinecraftClient.getInstance();
        if (!force && !needsCapture(ReflectionSource.GAMEPLAY)) {
            return;
        }
        if (alreadyCapturedThisFrame(ReflectionSource.GAMEPLAY)) {
            clearRequest(ReflectionSource.GAMEPLAY);
            return;
        }
        if (client.world == null) {
            gameplayCaptured = false;
            gameplayCapturedFrameId = -1L;
            if (gameplayFramebuffer != null) {
                gameplayFramebuffer.delete();
                gameplayFramebuffer = null;
            }
            clearRequest(ReflectionSource.GAMEPLAY);
            return;
        }

        capture(client.getFramebuffer(), ReflectionSource.GAMEPLAY);
    }

    public static void invalidate(ReflectionSource source) {
        setCaptured(source, false);
        setCapturedFrameId(source, -1L);
    }

    public static Framebuffer getFramebuffer(ReflectionSource source, Framebuffer fallback) {
        if (source == ReflectionSource.MAIN_MENU) {
            if (mainMenuCaptured && mainMenuFramebuffer != null) {
                return mainMenuFramebuffer;
            }
            return fallback;
        }

        if (source == ReflectionSource.CLICK_GUI) {
            if (!clickGuiCaptured || clickGuiFramebuffer == null) {
                captureClickGuiBackdrop(true);
            }
            if (clickGuiCaptured && clickGuiFramebuffer != null) {
                return clickGuiFramebuffer;
            }
            if (gameplayCaptured && gameplayFramebuffer != null) {
                return gameplayFramebuffer;
            }
            return fallback;
        }

        if (gameplayCaptured && gameplayFramebuffer != null) {
            return gameplayFramebuffer;
        }
        if (ColorUtils.blocksGameplayReflectionRecapture()) {
            if (gameplayFramebuffer != null) {
                return gameplayFramebuffer;
            }
            return fallback;
        }
        return fallback;
    }

    public static void requestCapture(ReflectionSource source) {
        if (source == ReflectionSource.MAIN_MENU) {
            mainMenuRequested = true;
        } else {
            gameplayRequested = true;
        }
    }

    public static boolean needsCapture(ReflectionSource source) {
        if (source == ReflectionSource.MAIN_MENU) {
            return mainMenuRequested;
        }
        return gameplayRequested;
    }

    public static boolean isCapturedThisFrame(ReflectionSource source) {
        long frameId = RenderFrameTracker.getFrameId();
        return switch (source) {
            case MAIN_MENU -> mainMenuCapturedFrameId == frameId;
            case CLICK_GUI -> clickGuiCapturedFrameId == frameId;
            case GAMEPLAY -> gameplayCapturedFrameId == frameId;
        };
    }

    public static void clear() {
        if (mainMenuFramebuffer != null) {
            mainMenuFramebuffer.delete();
            mainMenuFramebuffer = null;
        }
        if (gameplayFramebuffer != null) {
            gameplayFramebuffer.delete();
            gameplayFramebuffer = null;
        }
        if (clickGuiFramebuffer != null) {
            clickGuiFramebuffer.delete();
            clickGuiFramebuffer = null;
        }
        mainMenuCaptured = false;
        gameplayCaptured = false;
        clickGuiCaptured = false;
        mainMenuRequested = false;
        gameplayRequested = false;
        mainMenuCapturedFrameId = -1L;
        gameplayCapturedFrameId = -1L;
        clickGuiCapturedFrameId = -1L;
    }

    public static Framebuffer getMainMenuFramebuffer(Framebuffer fallback) {
        return getFramebuffer(ReflectionSource.MAIN_MENU, fallback);
    }

    public static Framebuffer getGameplayFramebuffer(Framebuffer fallback) {
        return getFramebuffer(ReflectionSource.GAMEPLAY, fallback);
    }

    private static void capture(Framebuffer source, ReflectionSource target) {
        setCaptured(target, false);

        int textureWidth = source.textureWidth;
        int textureHeight = source.textureHeight;

        if (textureWidth <= 0 || textureHeight <= 0) {
            clearRequest(target);
            return;
        }

        int downsample = resolveDownsample(target);
        int captureWidth = Math.max(1, (textureWidth + downsample - 1) / downsample);
        int captureHeight = Math.max(1, (textureHeight + downsample - 1) / downsample);

        SimpleFramebuffer framebuffer = getOrCreateFramebuffer(target, captureWidth, captureHeight);
        blitColor(source, framebuffer);

        setCaptured(target, true);
        setCapturedFrameId(target, RenderFrameTracker.getFrameId());
        clearRequest(target);
    }

    public static void blitColor(Framebuffer source, Framebuffer target) {
        if (source == null || target == null) {
            return;
        }

        int sourceWidth = source.textureWidth;
        int sourceHeight = source.textureHeight;
        int targetWidth = target.textureWidth;
        int targetHeight = target.textureHeight;
        if (sourceWidth <= 0 || sourceHeight <= 0 || targetWidth <= 0 || targetHeight <= 0) {
            return;
        }

        if (source.fbo <= 0 || target.fbo <= 0) {
            target.beginWrite(false);
            source.draw(targetWidth, targetHeight);
            source.beginWrite(false);
            return;
        }

        int previousRead = GL11.glGetInteger(GL30.GL_READ_FRAMEBUFFER_BINDING);
        int previousDraw = GL11.glGetInteger(GL30.GL_DRAW_FRAMEBUFFER_BINDING);
        GL30.glBindFramebuffer(GL30.GL_READ_FRAMEBUFFER, source.fbo);
        GL30.glBindFramebuffer(GL30.GL_DRAW_FRAMEBUFFER, target.fbo);
        GL30.glBlitFramebuffer(
                0,
                0,
                sourceWidth,
                sourceHeight,
                0,
                0,
                targetWidth,
                targetHeight,
                GL11.GL_COLOR_BUFFER_BIT,
                GL11.GL_LINEAR
        );
        GL30.glBindFramebuffer(GL30.GL_READ_FRAMEBUFFER, previousRead);
        GL30.glBindFramebuffer(GL30.GL_DRAW_FRAMEBUFFER, previousDraw);
        source.beginWrite(false);
    }

    private static int resolveDownsample(ReflectionSource source) {
        if (source == ReflectionSource.MAIN_MENU) {
            return MAIN_MENU_CAPTURE_DOWNSAMPLE;
        }
        if (source == ReflectionSource.CLICK_GUI) {
            return GAMEPLAY_CAPTURE_DOWNSAMPLE_CLICKGUI;
        }
        return GAMEPLAY_CAPTURE_DOWNSAMPLE;
    }

    private static SimpleFramebuffer getOrCreateFramebuffer(ReflectionSource source, int width, int height) {
        SimpleFramebuffer framebuffer = switch (source) {
            case MAIN_MENU -> mainMenuFramebuffer;
            case CLICK_GUI -> clickGuiFramebuffer;
            case GAMEPLAY -> gameplayFramebuffer;
        };

        if (framebuffer == null || framebuffer.textureWidth != width || framebuffer.textureHeight != height) {
            if (framebuffer != null) {
                framebuffer.delete();
            }
            framebuffer = new SimpleFramebuffer(width, height, false);
            configureTextureFilter(framebuffer);
            assignFramebuffer(source, framebuffer);
        }

        return framebuffer;
    }

    private static void assignFramebuffer(ReflectionSource source, SimpleFramebuffer framebuffer) {
        switch (source) {
            case MAIN_MENU -> mainMenuFramebuffer = framebuffer;
            case CLICK_GUI -> clickGuiFramebuffer = framebuffer;
            case GAMEPLAY -> gameplayFramebuffer = framebuffer;
        }
    }

    private static void clearRequest(ReflectionSource source) {
        if (source == ReflectionSource.MAIN_MENU) {
            mainMenuRequested = false;
        } else {
            gameplayRequested = false;
        }
    }

    private static void setCaptured(ReflectionSource source, boolean captured) {
        switch (source) {
            case MAIN_MENU -> mainMenuCaptured = captured;
            case CLICK_GUI -> clickGuiCaptured = captured;
            case GAMEPLAY -> gameplayCaptured = captured;
        }
    }

    private static boolean alreadyCapturedThisFrame(ReflectionSource source) {
        long frameId = RenderFrameTracker.getFrameId();
        return getCapturedFrameId(source) == frameId;
    }

    private static long getCapturedFrameId(ReflectionSource source) {
        return switch (source) {
            case MAIN_MENU -> mainMenuCapturedFrameId;
            case CLICK_GUI -> clickGuiCapturedFrameId;
            case GAMEPLAY -> gameplayCapturedFrameId;
        };
    }

    private static void setCapturedFrameId(ReflectionSource source, long frameId) {
        switch (source) {
            case MAIN_MENU -> mainMenuCapturedFrameId = frameId;
            case CLICK_GUI -> clickGuiCapturedFrameId = frameId;
            case GAMEPLAY -> gameplayCapturedFrameId = frameId;
        }
    }

    private static void configureTextureFilter(SimpleFramebuffer framebuffer) {
        framebuffer.setTexFilter(GL11.GL_LINEAR);
        RenderSystem.bindTexture(framebuffer.getColorAttachment());
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_LINEAR);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_LINEAR);
        RenderSystem.bindTexture(0);
    }
}

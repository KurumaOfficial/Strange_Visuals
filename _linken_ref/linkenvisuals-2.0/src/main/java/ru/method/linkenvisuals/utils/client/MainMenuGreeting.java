package ru.method.linkenvisuals.utils.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.MathHelper;

public final class MainMenuGreeting {
    private static boolean played;
    private static boolean reloadInProgress;
    private static boolean lottiePending;
    private static boolean lottiePlaying;
    private static long lottieStartTimeNs;
    private static MainMenuLottiePlayer lottiePlayer;

    private MainMenuGreeting() {
    }

    public static void onReloadBegin() {
        if (played) {
            reloadInProgress = false;
        } else {
            reloadInProgress = true;
        }
        lottiePending = false;
        lottiePlaying = false;
        lottieStartTimeNs = 0L;
        releaseLottie();
    }

    public static void onReloadComplete() {
        if (!reloadInProgress) return;
        reloadInProgress = false;
        if (!played) {
            lottiePending = true;
        }
    }

    public static boolean isLottieActive() {
        return lottiePending || lottiePlaying;
    }

    public static void renderLottie(DrawContext context, int screenWidth, int screenHeight) {
        if (played || context == null) return;
        if (!lottiePending && !lottiePlaying) return;

        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null) return;

        if (lottiePlayer == null) {
            lottiePlayer = new MainMenuLottiePlayer();
        }

        if (lottiePending) {
            if (!lottiePlayer.ensureLoaded(client)) {
                lottiePending = false;
                finishGreeting();
                return;
            }
            lottiePending = false;
            lottiePlaying = true;
            lottieStartTimeNs = System.nanoTime();
        }

        if (!lottiePlaying) return;
        float duration = lottiePlayer.getDurationSeconds();
        if (duration <= 0f) {
            finishGreeting();
            return;
        }
        float elapsed = (System.nanoTime() - lottieStartTimeNs) / 1_000_000_000f;
        float progress = MathHelper.clamp(elapsed / duration, 0f, 1f);
        if (progress >= 1f) {
            finishGreeting();
            return;
        }
        lottiePlayer.render(context, screenWidth, screenHeight, progress);
    }

    private static void play() {
        if (played) return;
        played = true;
    }

    private static void finishGreeting() {
        lottiePlaying = false;
        lottiePending = false;
        releaseLottie();
        play();
    }

    private static void releaseLottie() {
        if (lottiePlayer != null) {
            lottiePlayer.close();
            lottiePlayer = null;
        }
    }
}

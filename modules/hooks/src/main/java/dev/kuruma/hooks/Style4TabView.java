package dev.kuruma.hooks;

import net.minecraft.util.Mth;

/** Display calculations for the style 4 variant of the vanilla player list. */
final class Style4TabView {

    private long lastFrame;
    private boolean visible;
    private float progress;

    void update(boolean show, float speed, long now) {
        if (speed <= 0) {
            visible = show;
            progress = show ? 1f : 0f;
            lastFrame = 0;
            return;
        }
        float elapsed = lastFrame == 0 ? 0f : Math.min(0.25f, (now - lastFrame) * 1e-9f);
        progress = Mth.clamp(progress + (visible ? elapsed : -elapsed) * speed, 0f, 1f);
        visible = show;
        lastFrame = now;
    }

    boolean closing() {
        return !visible && progress > 0.001f;
    }

    float offset() {
        float edge = Math.min(progress, 1f - progress);
        float cube = 4f * edge * edge * edge;
        return -300f * (progress < 0.5f ? 1f - cube : cube);
    }

    static int columnCount(int requested, int entries, int availableWidth, int cellWidth) {
        int availableColumns = Math.max(1, (availableWidth + 5) / (cellWidth + 5));
        return Math.max(1, Math.min(Math.min(requested, entries), availableColumns));
    }

    static String ping(int latency) {
        return latency == 0 ? "?" : Integer.toString(latency);
    }

    static int pingColor(int latency) {
        if (latency <= 0) {
            return 0xFFAAAAAA;
        }
        if (latency < 75) {
            return 0xFF00FF00;
        }
        if (latency < 150) {
            return 0xFF55FF55;
        }
        if (latency < 300) {
            return 0xFFFFFF00;
        }
        return latency < 600 ? 0xFFFF5555 : 0xFFFF0000;
    }
}

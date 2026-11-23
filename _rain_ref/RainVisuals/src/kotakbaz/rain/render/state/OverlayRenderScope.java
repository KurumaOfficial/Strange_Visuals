package kotakbaz.rain.render.state;

public final class OverlayRenderScope {
    private static int depth;

    public static void pop() {
        depth = Math.max(0, depth - 1);
    }

    public static boolean isActive() {
        return depth > 0;
    }

    private OverlayRenderScope() {}

    public static void push() {
        depth++;
    }
}

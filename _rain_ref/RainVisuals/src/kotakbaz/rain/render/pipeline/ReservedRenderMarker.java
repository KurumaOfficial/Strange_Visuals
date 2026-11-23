package kotakbaz.rain.render.pipeline;

public final class ReservedRenderMarker {
    static {
        int[] var0 = new int[RenderEnvironment.values().length];

        try {
            var0[RenderEnvironment.HUD.ordinal()] = 1;
        } catch (NoSuchFieldError var4) {
        }

        try {
            var0[RenderEnvironment.GUI.ordinal()] = 2;
        } catch (NoSuchFieldError var3) {
        }

        try {
            var0[RenderEnvironment.WINDOW.ordinal()] = 3;
        } catch (NoSuchFieldError var2) {
        }

        $EnumSwitchMapping$0 = var0;
    }

    public static final int[] $EnumSwitchMapping$0;
}

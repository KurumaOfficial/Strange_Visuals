package kotakbaz.rain.render.state;

import net.minecraft.client.render.OverlayTexture;

public final class ArmorOverlayState {
    private static final ThreadLocal<Integer> ARMOR_OVERLAY;
    private static final ThreadLocal<Boolean> ARMOR_OVERLAY_ACTIVE;

    public static void setArmorOverlay(int var0) {
        ARMOR_OVERLAY_ACTIVE.set(true);
        ARMOR_OVERLAY.set(var0);
    }

    public static int resolveArmorOverlay(int var0) {
        return isArmorOverlayActive() ? getArmorOverlay() : var0;
    }

    private ArmorOverlayState() {}

    public static void restoreArmorOverlay(boolean var0, int var1) {
        ARMOR_OVERLAY_ACTIVE.set(var0);
        ARMOR_OVERLAY.set(var1);
    }

    public static int getArmorOverlay() {
        return (Integer) ARMOR_OVERLAY.get();
    }

    public static boolean isArmorOverlayActive() {
        return (Boolean) ARMOR_OVERLAY_ACTIVE.get();
    }

    static {
        ARMOR_OVERLAY_ACTIVE = ThreadLocal.withInitial(() -> false);
        ARMOR_OVERLAY = ThreadLocal.withInitial(() -> OverlayTexture.DEFAULT_UV);
    }
}

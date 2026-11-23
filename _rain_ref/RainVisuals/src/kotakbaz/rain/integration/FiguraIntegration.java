package kotakbaz.rain.integration;

import kotakbaz.rain.compat.ReflectionNames;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;

import java.lang.reflect.Field;

public final class FiguraIntegration {
    private static boolean configApplied;
    private static final String FIGURA_PACKAGE = "other.figura.";

    private static Object getField(Object var0, String var1) throws ReflectiveOperationException {
        for (Class var2 = var0.getClass(); var2 != null; var2 = var2.getSuperclass()) {
            try {
                Field var3 = ReflectionNames.getDeclaredField(var2, var1);
                var3.setAccessible(true);
                return var3.get(var0);
            } catch (NoSuchFieldException var4) {
            }
        }

        throw new NoSuchFieldException(var1);
    }

    private static void setField(Object var0, String var1, Object var2)
            throws ReflectiveOperationException {
        for (Class var3 = var0.getClass(); var3 != null; var3 = var3.getSuperclass()) {
            try {
                Field var4 = ReflectionNames.getDeclaredField(var3, var1);
                var4.setAccessible(true);
                var4.set(var0, var2);
                return;
            } catch (NoSuchFieldException var5) {
            }
        }
    }

    public static boolean isFiguraScreen(Screen var0) {
        return var0 != null
                && isFiguraClassName(var0.getClass().getName())
                && var0.getClass().getName().startsWith("other.figura.gui.");
    }

    private static void setConfigValue(String var0, Object var1) {
        try {
            Object var2 = Class.forName("other.figura.config.Configs").getField(var0).get(null);
            setField(var2, "value", var1);
            setField(var2, "tempValue", var1);
        } catch (Throwable var3) {
        }
    }

    public static void applyRuntimeConfig() {
        if (!configApplied) {
            configApplied = true;
            setConfigValue("SOUND_BADGE", false);
            setConfigValue("ACTION_WHEEL_DECORATIONS", false);
            setConfigValue("FIGURA_INVENTORY", false);
            setConfigValue("AVATAR_PORTRAIT", false);
            setConfigValue("HAS_PAPERDOLL", false);
            setConfigValue("PAPERDOLL_ALWAYS_ON", false);
            setConfigValue("FIRST_PERSON_PAPERDOLL", false);
            setConfigValue("FIRST_PERSON_MATRICES", false);
            setConfigValue("RENDER_DEBUG_PARTS_PIVOT", 0);
            setConfigValue("CONNECTION_TOASTS", false);
            setConfigValue("CHAT_MESSAGES", false);
            setConfigValue("SYNC_PINGS", false);
            setConfigValue("LOCAL_ASSETS", true);
            setConfigValue("ALLOW_NETWORKING", false);
            disableKeybindConfig("ACTION_WHEEL_BUTTON");
            disableKeybindConfig("POPUP_BUTTON");
            disableKeybindConfig("RELOAD_BUTTON");
            disableKeybindConfig("PANIC_BUTTON");
            disableKeybindConfig("WARDROBE_BUTTON");
            KeyBinding.updateKeysByCode();
        }
    }

    public static boolean isFiguraPauseWidget(Object var0) {
        if (var0 == null) {
            return false;
        }

        String var1 = var0.getClass().getName();
        return var1.startsWith("other.figura.mixin.gui.PauseScreenMixin$");
    }

    private FiguraIntegration() {}

    private static boolean isFiguraClassName(String var0) {
        return var0 != null && var0.startsWith("other.figura.");
    }

    private static void disableKeybindConfig(String var0) {
        try {
            Object var1 = Class.forName("other.figura.config.Configs").getField(var0).get(null);
            setField(var1, "disabled", true);
            if (getField(var1, "keyBind") instanceof KeyBinding var3) {
                var3.setBoundKey(InputUtil.UNKNOWN_KEY);
            }
        } catch (Throwable var4) {
        }
    }
}

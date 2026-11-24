package dev.kuruma.gui.style1;

import com.mojang.blaze3d.platform.InputConstants;
import dev.kuruma.api.setting.KeyBindSetting;
import java.util.Locale;

/** Key and mouse button names as the reference prints them: {@code N/A}, {@code F}, {@code LEFT SHIFT}. */
final class BindNames {

    private static final int MOUSE_BUTTONS = 8;

    private BindNames() {
    }

    static String name(int code) {
        if (code == KeyBindSetting.UNBOUND || code < 0) {
            return "N/A";
        }
        InputConstants.Type type = code < MOUSE_BUTTONS ? InputConstants.Type.MOUSE : InputConstants.Type.KEYSYM;
        String key = type.getOrCreate(code).getName();
        return key.replace("key.keyboard.", "").replace("key.mouse.", "mouse ").replace('.', ' ')
            .toUpperCase(Locale.ROOT);
    }
}

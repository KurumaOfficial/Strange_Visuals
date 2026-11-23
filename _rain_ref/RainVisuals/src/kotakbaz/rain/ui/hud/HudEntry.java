package kotakbaz.rain.ui.hud;

import org.jetbrains.annotations.NotNull;

public final class HudEntry {
    @NotNull public static final HudEntry INSTANCE;

    private HudEntry() {}

    static {
        INSTANCE = new HudEntry();
    }
}

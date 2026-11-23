package kotakbaz.rain.event.impl;

import kotakbaz.rain.event.ClientEvent;
import kotakbaz.rain.event.EventKey;

import org.jetbrains.annotations.NotNull;

public final class KeyEvent extends ClientEvent {
    @NotNull private static final EventKey<Boolean> RELEASE;
    @NotNull private static final EventKey<Integer> BUTTON;
    @NotNull public static final KeyEventCompanion Companion;
    @NotNull private static final EventKey<Boolean> MOUSE;

    public static final /* synthetic */ EventKey access$getBUTTON$cp() {
        return BUTTON;
    }

    static {
        Companion = new KeyEventCompanion(null);
        BUTTON = new EventKey();
        RELEASE = new EventKey();
        MOUSE = new EventKey();
    }

    public static final /* synthetic */ EventKey access$getMOUSE$cp() {
        return MOUSE;
    }

    public KeyEvent() {
        super();
    }

    public static final /* synthetic */ EventKey access$getRELEASE$cp() {
        return RELEASE;
    }
}

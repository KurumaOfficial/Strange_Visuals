package kotakbaz.rain.event.impl;

import kotakbaz.rain.event.ClientEvent;
import kotakbaz.rain.event.EventKey;

import org.jetbrains.annotations.NotNull;

public final class OverlayRenderEvent extends ClientEvent {
    @NotNull private static final EventKey<Integer> MOUSE_X;
    @NotNull private static final EventKey<Float> PARTIAL_TICKS;
    @NotNull private static final EventKey<Integer> MOUSE_Y;
    @NotNull public static final OverlayRenderEventCompanion Companion;

    public static final /* synthetic */ EventKey access$getMOUSE_X$cp() {
        return MOUSE_X;
    }

    public static final /* synthetic */ EventKey access$getPARTIAL_TICKS$cp() {
        return PARTIAL_TICKS;
    }

    public OverlayRenderEvent() {
        super();
    }

    static {
        Companion = new OverlayRenderEventCompanion(null);
        PARTIAL_TICKS = new EventKey();
        MOUSE_X = new EventKey();
        MOUSE_Y = new EventKey();
    }

    public static final /* synthetic */ EventKey access$getMOUSE_Y$cp() {
        return MOUSE_Y;
    }
}

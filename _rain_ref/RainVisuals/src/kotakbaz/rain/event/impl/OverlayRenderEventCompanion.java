package kotakbaz.rain.event.impl;

import kotakbaz.rain.event.EventKey;

import kotlin.jvm.internal.DefaultConstructorMarker;

import org.jetbrains.annotations.NotNull;

public final class OverlayRenderEventCompanion {
    public /* synthetic */ OverlayRenderEventCompanion(
            DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public final EventKey<Integer> getMOUSE_X() {
        return OverlayRenderEvent.access$getMOUSE_X$cp();
    }

    @NotNull
    public final EventKey<Integer> getMOUSE_Y() {
        return OverlayRenderEvent.access$getMOUSE_Y$cp();
    }

    private OverlayRenderEventCompanion() {
        super();
    }

    @NotNull
    public final EventKey<Float> getPARTIAL_TICKS() {
        return OverlayRenderEvent.access$getPARTIAL_TICKS$cp();
    }
}

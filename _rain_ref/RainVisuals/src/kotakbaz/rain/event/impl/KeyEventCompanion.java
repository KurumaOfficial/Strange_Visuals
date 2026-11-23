package kotakbaz.rain.event.impl;

import kotakbaz.rain.event.EventKey;

import kotlin.jvm.internal.DefaultConstructorMarker;

import org.jetbrains.annotations.NotNull;

public final class KeyEventCompanion {
    public /* synthetic */ KeyEventCompanion(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public final EventKey<Boolean> getMOUSE() {
        return KeyEvent.access$getMOUSE$cp();
    }

    @NotNull
    public final EventKey<Integer> getBUTTON() {
        return KeyEvent.access$getBUTTON$cp();
    }

    @NotNull
    public final EventKey<Boolean> getRELEASE() {
        return KeyEvent.access$getRELEASE$cp();
    }

    private KeyEventCompanion() {
        super();
    }
}

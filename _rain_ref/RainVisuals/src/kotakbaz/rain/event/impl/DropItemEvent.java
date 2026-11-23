package kotakbaz.rain.event.impl;

import kotakbaz.rain.event.CancellableEvent;

public final class DropItemEvent extends CancellableEvent {
    private final boolean entireStack;
    private final int selectedSlot;

    public final int getSelectedSlot() {
        return this.selectedSlot;
    }

    public final boolean getEntireStack() {
        return this.entireStack;
    }

    public DropItemEvent(int var1, boolean var2) {
        this.selectedSlot = var1;
        this.entireStack = var2;
    }
}

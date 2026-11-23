package kotakbaz.rain.event;

public class CancellableEvent extends ClientEvent {
    private boolean cancel;

    public final boolean getCancel() {
        return this.cancel;
    }

    public final void setCancel(boolean var1) {
        this.cancel = var1;
    }
}

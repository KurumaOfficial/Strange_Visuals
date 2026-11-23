package kotakbaz.rain.ui.api;

public interface InputHandler {
    public default void render(int var1, int var2, float var3) {}

    public default void onMouseClick(int var1, int var2, int var3) {}

    public default void onMouseRelease(int var1, int var2, int var3) {}

    public default void onKeyPress(int var1, int var2, int var3) {}

    public default void onMouseScroll(int var1, int var2, float var3) {}

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ void access$onMouseRelease$jd(
            InputHandler inputHandler, int n, int n2, int n3) {
        inputHandler.onMouseRelease(n, n2, n3);
    }

    public static /* synthetic */ void access$render$jd(
            InputHandler inputHandler, int n, int n2, float f) {
        inputHandler.render(n, n2, f);
    }

    public static /* synthetic */ void access$onMouseScroll$jd(
            InputHandler inputHandler, int n, int n2, float f) {
        inputHandler.onMouseScroll(n, n2, f);
    }

    public static /* synthetic */ void access$onKeyPress$jd(
            InputHandler inputHandler, int n, int n2, int n3) {
        inputHandler.onKeyPress(n, n2, n3);
    }

    public static /* synthetic */ void access$onMouseClick$jd(
            InputHandler inputHandler, int n, int n2, int n3) {
        inputHandler.onMouseClick(n, n2, n3);
    }
}

package kotakbaz.rain.ui.chat;

public final class ChatLineOffset {
    private static final ThreadLocal<Integer> LINE_OFFSET;

    public static int offsetX(int var0) {
        return var0 + getLineOffset();
    }

    private ChatLineOffset() {}

    public static void setLineOffset(int var0) {
        LINE_OFFSET.set(var0);
    }

    public static int getLineOffset() {
        return (Integer) LINE_OFFSET.get();
    }

    static {
        LINE_OFFSET = ThreadLocal.withInitial(() -> 0);
    }
}

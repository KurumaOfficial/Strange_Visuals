package kotakbaz.rain.avatar;

public final class AvatarManagerPreview {
    volatile int generation;
    volatile Object userData;
    volatile boolean failed;
    volatile String avatarId = "";
    volatile int attempts;
    volatile long readyAtMillis;
    volatile Object avatar;
    volatile long failedAtMillis;
    volatile long requestedAtMillis;
    volatile boolean animationsFrozen;
    volatile long lastTick;
    volatile boolean loading;
    volatile boolean ready;

    public AvatarManagerPreview() {}
}

package kotakbaz.rain.account;

public final class LocalProfile {
    private LocalProfile() {}

    public static void initialize() {
        LocalUserProfile.getInstance().load();
    }
}

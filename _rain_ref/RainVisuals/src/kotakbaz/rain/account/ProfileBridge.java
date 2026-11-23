package kotakbaz.rain.account;

public final class ProfileBridge {
    public static final boolean buildMode = true;
    public static final boolean debugMode = false;

    private ProfileBridge() {}

    public static String getDisplayName() {
        return LocalUserProfile.getInstance().getDisplayName();
    }

    public static String getSubscriptionTill() {
        return LocalUserProfile.getInstance().getSubscriptionTill();
    }

    public static String getAvatar() {
        return LocalUserProfile.getInstance().getAvatar();
    }

    public static String getRole() {
        return LocalUserProfile.getInstance().getRole();
    }

    public static void initializeUserProfile() {
        LocalUserProfile.getInstance().load();
    }

    public static boolean isValid() {
        return LocalUserProfile.getInstance().isValid();
    }

    public static String getUsername() {
        return LocalUserProfile.getInstance().getUsername();
    }

    public static void refreshUserProfile() {
        LocalUserProfile.getInstance().refresh();
    }

    public static int getUid() {
        return LocalUserProfile.getInstance().getUid();
    }

    public static boolean isAdmin() {
        return false;
    }
}

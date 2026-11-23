package kotakbaz.rain.account;

import net.minecraft.client.MinecraftClient;

/** Display information comes from the Minecraft session in this standalone Java build. */
public final class LocalUserProfile {
    private static final LocalUserProfile INSTANCE = new LocalUserProfile();
    private volatile String username = "";

    public static LocalUserProfile getInstance() {
        return INSTANCE;
    }

    public void load() {
        refresh();
    }

    public void refresh() {
        username = MinecraftClient.getInstance().getSession().getUsername();
    }

    public String getUsername() {
        return username.isEmpty()
                ? MinecraftClient.getInstance().getSession().getUsername()
                : username;
    }

    public String getDisplayName() {
        return getUsername();
    }

    public int getUid() {
        return 0;
    }

    public String getRole() {
        return "Local";
    }

    public String getAvatar() {
        return "";
    }

    public String getSubscriptionTill() {
        return "";
    }

    public boolean isValid() {
        return !getUsername().isBlank();
    }

    public boolean isAdmin() {
        return false;
    }
}

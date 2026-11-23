package kotakbaz.rain.social.auth;

import org.jetbrains.annotations.NotNull;

public final class SocialApiConstants {
    @NotNull
    public static final String API_KEY =
            "/vgNOx5p0Ujq/7gsCYmXBgmSkxNUmoLq4UZ+ThDHfo6APaPAYmyLPWzcS7j0AEng";

    @NotNull public static final SocialApiConstants INSTANCE;
    @NotNull public static final String BASE_URL = "https://social.rainvisuals.pro";

    private SocialApiConstants() {}

    static {
        INSTANCE = new SocialApiConstants();
    }
}

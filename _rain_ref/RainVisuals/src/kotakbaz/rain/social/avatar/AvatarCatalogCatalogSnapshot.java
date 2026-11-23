package kotakbaz.rain.social.avatar;

import java.util.List;
import java.util.Map;

public record AvatarCatalogCatalogSnapshot(
        List<AvatarCatalogRemoteAvatar> avatars, Map<String, AvatarCatalogRemoteAvatar> byId) {}

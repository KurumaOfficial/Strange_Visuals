package kotakbaz.rain.social.avatar;

public record AvatarCatalogRemoteAvatar(
        String id,
        String name,
        String description,
        String archivePath,
        String archiveSha256,
        long archiveSize,
        long unpackedSize,
        String previewPath,
        String previewSha256,
        long previewSize,
        int previewWidth,
        int previewHeight) {}

package kotakbaz.rain.avatar;

public record AvatarInstallerAvatarEntry(
        String id,
        String name,
        String description,
        String previewResourcePath,
        boolean installed,
        String previewSha256,
        long previewSize,
        int previewWidth,
        int previewHeight) {}

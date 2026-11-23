package kotakbaz.rain.integration.media;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URLConnection;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Iterator;

import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.stream.ImageInputStream;

final class MediaArtwork {
    static final int MAX_BYTES = 8 * 1024 * 1024;

    private MediaArtwork() {}

    static BufferedImage decode(byte[] bytes) throws IOException {
        if (bytes.length == 0 || bytes.length > MAX_BYTES) return null;
        try (ImageInputStream input =
                ImageIO.createImageInputStream(new ByteArrayInputStream(bytes))) {
            if (input == null) return null;
            Iterator<ImageReader> readers = ImageIO.getImageReaders(input);
            if (!readers.hasNext()) return null;
            ImageReader reader = readers.next();
            try {
                reader.setInput(input);
                if (reader.getWidth(0) > 4096 || reader.getHeight(0) > 4096) return null;
                return reader.read(0);
            } finally {
                reader.dispose();
            }
        }
    }

    static BufferedImage load(String address) throws IOException {
        URI uri = URI.create(address);
        if ("file".equalsIgnoreCase(uri.getScheme())) {
            try (InputStream input = Files.newInputStream(Path.of(uri))) {
                return decode(input.readNBytes(MAX_BYTES + 1));
            }
        }
        if (!"http".equalsIgnoreCase(uri.getScheme()) && !"https".equalsIgnoreCase(uri.getScheme()))
            return null;
        URLConnection connection = uri.toURL().openConnection();
        connection.setConnectTimeout(2000);
        connection.setReadTimeout(2000);
        try (InputStream input = connection.getInputStream()) {
            return decode(input.readNBytes(MAX_BYTES + 1));
        }
    }
}

package dev.kuruma.features.client.mcp;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Arrays;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Stages a byte-preserving patch of a single key in the vanilla options file. */
final class OptionsFilePatch implements AutoCloseable {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/mcp");
    private static final int MAX_FILE_BYTES = 8 * 1024 * 1024;
    private static final byte[] VERSION = "version:".getBytes(StandardCharsets.US_ASCII);
    private static final byte[] DEFAULT_EOL = System.lineSeparator().getBytes(StandardCharsets.US_ASCII);

    private final Path target;
    private final byte[] original;
    private Path temporary;

    private OptionsFilePatch(Path target, byte[] original) {
        this.target = target;
        this.original = original;
    }

    static OptionsFilePatch prepare(Path path, String key, String json, int currentVersion, int minimumVersion)
        throws IOException {
        Path target = path.toAbsolutePath();
        byte[] original = read(target);
        byte[] prefix = (key + ':').getBytes(StandardCharsets.US_ASCII);
        byte[] value = json.getBytes(StandardCharsets.UTF_8);
        byte[] updated = patch(original, prefix, value, currentVersion, minimumVersion);
        if (updated.length > MAX_FILE_BYTES) {
            throw new IOException("The Minecraft options file would exceed 8 MiB");
        }
        OptionsFilePatch transaction = new OptionsFilePatch(target, original);
        if (Arrays.equals(original, updated)) {
            return transaction;
        }
        try {
            transaction.temporary = Files.createTempFile(target.getParent(), "kuruma-options-", ".tmp");
            try (FileChannel output = FileChannel.open(transaction.temporary, StandardOpenOption.WRITE)) {
                ByteBuffer bytes = ByteBuffer.wrap(updated);
                while (bytes.hasRemaining()) {
                    output.write(bytes);
                }
                output.force(true);
            }
            return transaction;
        } catch (IOException | RuntimeException failure) {
            transaction.close();
            throw failure;
        }
    }

    void commit(Runnable applyLive, Runnable restoreLive) throws IOException {
        try {
            applyLive.run();
            if (!Arrays.equals(original, read(target))) {
                throw new IOException("The Minecraft options file changed while the update was prepared");
            }
            if (temporary != null) {
                Files.move(temporary, target, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
                temporary = null;
            }
        } catch (IOException | RuntimeException failure) {
            try {
                restoreLive.run();
            } catch (RuntimeException restorationFailure) {
                failure.addSuppressed(restorationFailure);
            }
            throw failure;
        }
    }

    @Override
    public void close() {
        if (temporary != null) {
            try {
                Files.deleteIfExists(temporary);
            } catch (IOException | RuntimeException failure) {
                LOGGER.warn("Could not remove staged Minecraft options", failure);
            }
        }
    }

    private static byte[] read(Path target) throws IOException {
        try {
            BasicFileAttributes attributes = Files.readAttributes(target, BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS);
            if (!attributes.isRegularFile()) {
                throw new IOException("The Minecraft options path is not a regular file");
            }
            try (InputStream input = Files.newInputStream(target, LinkOption.NOFOLLOW_LINKS)) {
                byte[] bytes = input.readNBytes(MAX_FILE_BYTES + 1);
                if (bytes.length > MAX_FILE_BYTES) {
                    throw new IOException("The Minecraft options file exceeds 8 MiB");
                }
                return bytes;
            }
        } catch (NoSuchFileException absent) {
            return null;
        }
    }

    private static byte[] patch(byte[] source, byte[] prefix, byte[] value, int currentVersion, int minimumVersion)
        throws OldOptionsFormat {
        ByteArrayOutputStream updated = new ByteArrayOutputStream();
        if (source == null || source.length == 0) {
            updated.writeBytes(VERSION);
            updated.writeBytes(Integer.toString(currentVersion).getBytes(StandardCharsets.US_ASCII));
            updated.writeBytes(DEFAULT_EOL);
            updated.writeBytes(prefix);
            updated.writeBytes(value);
            updated.writeBytes(DEFAULT_EOL);
            return updated.toByteArray();
        }
        Location fields = scan(source, prefix);
        if (minimumVersion > 0 && fields.version() < minimumVersion) {
            throw new OldOptionsFormat();
        }
        if (fields.valueStart() >= 0) {
            updated.write(source, 0, fields.valueStart());
            updated.writeBytes(value);
            updated.write(source, fields.valueEnd(), source.length - fields.valueEnd());
        } else {
            byte[] separator = fields.eolStart() < 0 ? DEFAULT_EOL
                : Arrays.copyOfRange(source, fields.eolStart(), fields.eolEnd());
            updated.writeBytes(source);
            if (fields.eolEnd() != source.length) {
                updated.writeBytes(separator);
            }
            updated.writeBytes(prefix);
            updated.writeBytes(value);
            if (fields.eolEnd() == source.length) {
                updated.writeBytes(separator);
            }
        }
        return updated.toByteArray();
    }

    private static Location scan(byte[] source, byte[] prefix) {
        int valueStart = -1;
        int valueEnd = -1;
        int eolStart = -1;
        int eolEnd = -1;
        int version = 0;
        for (int start = 0; start < source.length; ) {
            int end = start;
            while (end < source.length && source[end] != '\n' && source[end] != '\r') {
                end++;
            }
            if (hasPrefix(source, start, end, prefix)) {
                valueStart = start + prefix.length;
                valueEnd = end;
            }
            if (hasPrefix(source, start, end, VERSION)) {
                version = parseVersion(source, start + VERSION.length, end);
            }
            if (end == source.length) {
                break;
            }
            eolStart = end;
            eolEnd = end + 1;
            if (source[end] == '\r' && eolEnd < source.length && source[eolEnd] == '\n') {
                eolEnd++;
            }
            start = eolEnd;
        }
        return new Location(valueStart, valueEnd, eolStart, eolEnd, version);
    }

    private static boolean hasPrefix(byte[] bytes, int start, int end, byte[] prefix) {
        return end - start >= prefix.length && Arrays.equals(bytes, start, start + prefix.length, prefix, 0, prefix.length);
    }

    private static int parseVersion(byte[] bytes, int start, int end) {
        try {
            return Integer.parseInt(new String(bytes, start, end - start, StandardCharsets.UTF_8));
        } catch (NumberFormatException invalid) {
            return 0;
        }
    }

    private record Location(int valueStart, int valueEnd, int eolStart, int eolEnd, int version) {
    }

    static final class OldOptionsFormat extends IOException {
        private static final long serialVersionUID = 1L;

        private OldOptionsFormat() {
            super("The Minecraft options file requires a vanilla migration");
        }
    }
}

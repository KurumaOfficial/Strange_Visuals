package kotakbaz.rain.render.texture;

import kotakbaz.rain.social.avatar.AvatarCatalog;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.InflaterInputStream;

public final class TextureDiskCache {
    private static final int HEADER_BYTES = 16;
    private static final int MAGIC = 1380992561;
    private static final int FORMAT_VERSION = 1;
    private static final String RENDERER_VERSION = "v1";

    public static boolean hasVisiblePixels(byte[] var0) {
        if (var0 != null && var0.length % 4 == 0) {
            for (byte var1 = 3; var1 < var0.length; var1 += 4) {
                if (var0[var1] != 0) {
                    return true;
                }
            }

            return false;
        } else {
            return false;
        }
    }

    private static boolean isSha256(String var0) {
        if (var0 != null && var0.length() == 64) {
            for (int var1 = 0; var1 < var0.length(); var1++) {
                char var2 = var0.charAt(var1);
                if ((var2 < '0' || var2 > '9') && (var2 < 'a' || var2 > 'f')) {
                    return false;
                }
            }

            return true;
        } else {
            return false;
        }
    }

    private static Path path(String var0) {
        return !isSha256(var0)
                ? null
                : AvatarCatalog.cacheDirectory()
                        .resolve("rendered-previews")
                        .resolve("v1")
                        .resolve(var0 + "")
                        .normalize();
    }

    private static int expectedLength(int var0, int var1) throws IOException {
        long var2 = (long) var0 * var1 * 4L;
        if (var0 >= 1 && var1 >= 1 && var2 <= 2147483647L) {
            return (int) var2;
        } else {
            throw new IOException("Rendered preview dimensions are invalid");
        }
    }

    public static byte[] load(String var0, int var1, int var2) throws IOException {
        Path var3 = path(var0);
        if (var3 != null && Files.isRegularFile(var3, new LinkOption[0])) {
            int var4 = expectedLength(var1, var2);
            long var5 = var4 + 16 + 4096L;
            if (Files.size(var3) >= 16L && Files.size(var3) <= var5) {
                try {
                    BufferedInputStream var7 = new BufferedInputStream(Files.newInputStream(var3));

                    byte[] var11;
                    try {
                        DataInputStream var19 = new DataInputStream(var7);

                        try {
                            if (var19.readInt() != 1380992561
                                    || var19.readInt() != 1
                                    || var19.readInt() != var1
                                    || var19.readInt() != var2) {
                                throw new IOException("Rendered preview cache header is invalid");
                            }

                            InflaterInputStream var9 = new InflaterInputStream(var19);

                            try {
                                byte[] var10 = var9.readNBytes(var4);
                                if (var10.length != var4 || var9.read() != -1) {
                                    throw new IOException("Rendered preview cache size is invalid");
                                }

                                if (!hasVisiblePixels(var10)) {
                                    throw new IOException(
                                            "Rendered preview contains no visible pixels");
                                }

                                var11 = var10;
                            } catch (Throwable var15) {
                                try {
                                    var9.close();
                                } catch (Throwable var14) {
                                    var15.addSuppressed(var14);
                                }

                                throw var15;
                            }

                            var9.close();
                        } catch (Throwable var16) {
                            try {
                                var19.close();
                            } catch (Throwable var13) {
                                var16.addSuppressed(var13);
                            }

                            throw var16;
                        }

                        var19.close();
                    } catch (Throwable var17) {
                        try {
                            var7.close();
                        } catch (Throwable var12) {
                            var17.addSuppressed(var12);
                        }

                        throw var17;
                    }

                    var7.close();
                    return var11;
                } catch (Throwable var18) {
                    Files.deleteIfExists(var3);
                    if (var18 instanceof IOException var8) {
                        throw var8;
                    } else {
                        throw new IOException("Rendered preview cache could not be read", var18);
                    }
                }
            } else {
                Files.deleteIfExists(var3);
                return null;
            }
        } else {
            return null;
        }
    }

    private TextureDiskCache() {}

    public static void save(String var0, int var1, int var2, byte[] var3) throws IOException {
        int var4 = expectedLength(var1, var2);
        if (var3 == null || var3.length != var4) {
            throw new IOException("Rendered preview pixel data has an invalid size");
        }

        if (!hasVisiblePixels(var3)) {
            throw new IOException("Rendered preview contains no visible pixels");
        }

        Path var5 = path(var0);
        if (var5 != null) {
            ByteArrayOutputStream var6 = new ByteArrayOutputStream(var4 / 2);
            DataOutputStream var7 = new DataOutputStream(var6);
            var7.writeInt(1380992561);
            var7.writeInt(1);
            var7.writeInt(var1);
            var7.writeInt(var2);
            var7.flush();
            Deflater var8 = new Deflater(1);

            try {
                DeflaterOutputStream var9 = new DeflaterOutputStream(var6, var8, 16384);

                try {
                    var9.write(var3);
                } catch (Throwable var34) {
                    try {
                        var9.close();
                    } catch (Throwable var30) {
                        var34.addSuppressed(var30);
                    }

                    throw var34;
                }

                var9.close();
            } finally {
                var8.end();
            }

            Path var36 = var5.getParent();
            Files.createDirectories(var36);
            Path var10 = Files.createTempFile(var36, var5.getFileName().toString(), ".tmp");

            try {
                BufferedOutputStream var11 = new BufferedOutputStream(Files.newOutputStream(var10));

                try {
                    var6.writeTo(var11);
                } catch (Throwable var32) {
                    try {
                        var11.close();
                    } catch (Throwable var29) {
                        var32.addSuppressed(var29);
                    }

                    throw var32;
                }

                var11.close();

                try {
                    Files.move(
                            var10,
                            var5,
                            StandardCopyOption.REPLACE_EXISTING,
                            StandardCopyOption.ATOMIC_MOVE);
                } catch (AtomicMoveNotSupportedException var31) {
                    Files.move(var10, var5, StandardCopyOption.REPLACE_EXISTING);
                }
            } finally {
                Files.deleteIfExists(var10);
            }
        }
    }
}

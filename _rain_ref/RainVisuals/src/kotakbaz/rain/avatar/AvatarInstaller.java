package kotakbaz.rain.avatar;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import kotakbaz.rain.social.avatar.AvatarCatalog;
import kotakbaz.rain.social.avatar.AvatarCatalogRemoteAvatar;

import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.minecraft.client.MinecraftClient;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.JarURLConnection;
import java.net.URI;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.CopyOption;
import java.nio.file.FileVisitOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.FileAttribute;
import java.security.CodeSource;
import java.security.ProtectionDomain;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.stream.Stream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public final class AvatarInstaller {
    private static final String RESOURCE_ROOT = "figura_avatars";
    private static final String MOD_ID = "rain-visuals";
    private static final int MAX_REMOTE_ARCHIVE_ENTRIES = 512;
    private static final AtomicInteger INSTALLED_FILES;
    private static volatile Throwable lastError;
    private static volatile boolean finished;
    private static final Map<String, String> COSMETIC_SOURCE_CATEGORIES;
    private static final AtomicInteger SKIPPED_FILES;
    private static final String REMOTE_MARKER_FILE = ".rain-archive.sha256";
    private static final Logger LOGGER;
    private static final AtomicInteger REPLACED_FILES;
    private static final AtomicBoolean RUNNING;

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static void installRemoteAvatar(
            Path path, AvatarCatalogRemoteAvatar avatarCatalogRemoteAvatar) throws Exception {
        if (AvatarInstaller.isRemoteAvatarCurrent(avatarCatalogRemoteAvatar)) {
            SKIPPED_FILES.incrementAndGet();
            return;
        }
        byte[] byArray = AvatarCatalog.downloadArchive(avatarCatalogRemoteAvatar);
        Path path2 = Files.createTempDirectory(path, ".rain-figura-install-", new FileAttribute[0]);
        boolean bl = false;
        try {
            AvatarInstaller.extractRemoteArchive(
                    byArray, path2, avatarCatalogRemoteAvatar.unpackedSize());
            if (!Files.isRegularFile(path2.resolve("avatar.json"), new LinkOption[0])) {
                throw new IOException("Remote Figura archive does not contain avatar.json");
            }
            Files.writeString(
                    path2.resolve(REMOTE_MARKER_FILE),
                    (CharSequence) avatarCatalogRemoteAvatar.archiveSha256(),
                    StandardCharsets.UTF_8,
                    new OpenOption[0]);
            Path path3 = path.resolve(avatarCatalogRemoteAvatar.id()).normalize();
            if (!path3.startsWith(path)
                    || !AvatarInstaller.isSafeAvatarId(avatarCatalogRemoteAvatar.id())) {
                throw new IOException("Remote Figura avatar has an unsafe destination");
            }
            AvatarInstaller.replaceDirectory(path2, path3, path);
            bl = true;
        } finally {
            if (!bl) {
                AvatarInstaller.deleteDirectory(path2);
            }
        }
    }

    private static void collectCosmeticIdsFromJar(
            JarFile jarFile, String string, String string2, Set<String> set) {
        String string3 =
                (String) (string.endsWith("/") ? string : string + "/")
                        + "cosmetics/"
                        + string2
                        + "/";
        Enumeration<JarEntry> enumeration = jarFile.entries();
        while (enumeration.hasMoreElements()) {
            String string4;
            JarEntry jarEntry = enumeration.nextElement();
            if (jarEntry == null
                    || jarEntry.isDirectory()
                    || !jarEntry.getName().startsWith(string3)
                    || !jarEntry.getName().endsWith("/avatar.json")
                    || (string4 =
                                    jarEntry.getName()
                                            .substring(
                                                    string3.length(),
                                                    jarEntry.getName().length()
                                                            - "/avatar.json".length()))
                            .contains("/")
                    || !AvatarInstaller.isSafeAvatarId(string4)) continue;
            set.add(string4);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static AvatarInstallerAvatarMetadata readMetadata(String string, String string2) {
        try (InputStream inputStream = AvatarInstaller.openBundledResource(string); ) {
            if (inputStream == null) {
                AvatarInstallerAvatarMetadata avatarInstallerAvatarMetadata2 =
                        new AvatarInstallerAvatarMetadata(string2, "");
                return avatarInstallerAvatarMetadata2;
            }
            String string3 = new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
            JsonObject jsonObject = JsonParser.parseString(string3).getAsJsonObject();
            String string4 =
                    jsonObject.has("name") ? jsonObject.get("name").getAsString() : string2;
            String string5 =
                    jsonObject.has("description")
                            ? jsonObject.get("description").getAsString()
                            : "";
            AvatarInstallerAvatarMetadata avatarInstallerAvatarMetadata =
                    new AvatarInstallerAvatarMetadata(string4, string5);
            return avatarInstallerAvatarMetadata;
        } catch (Throwable throwable3) {
            return new AvatarInstallerAvatarMetadata(string2, "");
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void installBlocking(String string) throws Exception {
        if (AvatarInstaller.normalizeAvatarId(string) == null) {
            AvatarCatalog.refreshBlocking();
            return;
        }
        long l = System.currentTimeMillis();
        boolean bl = false;
        while (!RUNNING.compareAndSet(false, true)) {
            if (!bl) {
                bl = true;
                LOGGER.info(
                        "Waiting for active model installation: target={}",
                        (Object) AvatarInstaller.installTarget(string));
            }
            AvatarInstaller.waitForRunningInstall();
            AvatarInstaller.rethrowLastErrorIfPresent();
            if (string != null && !AvatarInstaller.isInstalled(string)) continue;
            LOGGER.info(
                    "Model became available after waiting: target={}, wait={}ms",
                    (Object) AvatarInstaller.installTarget(string),
                    (Object) (System.currentTimeMillis() - l));
            return;
        }
        long l2 = System.currentTimeMillis();
        LOGGER.info(
                "Starting blocking model installation: target={}, waited={}ms",
                (Object) AvatarInstaller.installTarget(string),
                (Object) (bl ? l2 - l : 0L));
        try {
            AvatarInstaller.prepareCounters();
            AvatarInstaller.installNow(string);
            finished = true;
            lastError = null;
            LOGGER.info(
                    "Blocking model installation completed: target={}, installed={}, replaced={}, skipped={}, duration={}ms",
                    AvatarInstaller.installTarget(string),
                    INSTALLED_FILES.get(),
                    REPLACED_FILES.get(),
                    SKIPPED_FILES.get(),
                    System.currentTimeMillis() - l2);
        } catch (Throwable throwable) {
            finished = false;
            lastError = throwable;
            LOGGER.error(
                    "Blocking model installation failed: target={}, duration={}ms",
                    AvatarInstaller.installTarget(string),
                    System.currentTimeMillis() - l2,
                    throwable);
            AvatarInstaller.throwAsException(throwable);
        } finally {
            RUNNING.set(false);
        }
    }

    private static String combinedCosmeticsAvatarId(List<AvatarInstallerCosmeticAddress> list) {
        StringBuilder stringBuilder = new StringBuilder("rain-cosmetics");
        for (AvatarInstallerCosmeticAddress avatarInstallerCosmeticAddress : list) {
            stringBuilder
                    .append('-')
                    .append(avatarInstallerCosmeticAddress.category())
                    .append('-')
                    .append(avatarInstallerCosmeticAddress.itemId());
        }
        return stringBuilder.toString();
    }

    private static AvatarInstallerAvatarMetadata readMetadata(String string) {
        String string2 = AvatarInstaller.titleName(string);
        String string3 = "figura_avatars/" + string + "/avatar.json";
        return AvatarInstaller.readMetadata(string3, string2);
    }

    private static String installTarget(String string) {
        String string2 = AvatarInstaller.normalizeAvatarId(string);
        return string2 == null ? "all bundled models" : string2;
    }

    public static void installAsync() {
        AvatarInstaller.installAsync(null);
    }

    private static void collectCosmeticIdsFromDevelopmentDirectories(String string, Set<String> set)
            throws IOException {
        String string2 = System.getProperty("user.dir");
        if (string2 == null || string2.isBlank()) {
            return;
        }
        Path path = Path.of(string2, new String[0]).normalize();
        AvatarInstaller.collectCosmeticIdsFromDirectory(
                path.resolve("src")
                        .resolve("main")
                        .resolve("resources")
                        .resolve(RESOURCE_ROOT)
                        .resolve("cosmetics")
                        .resolve(string),
                set);
        AvatarInstaller.collectCosmeticIdsFromDirectory(
                path.resolve("build")
                        .resolve("resources")
                        .resolve("main")
                        .resolve(RESOURCE_ROOT)
                        .resolve("cosmetics")
                        .resolve(string),
                set);
    }

    private static boolean copyResourceDirectory(Path path, Path path2, String string)
            throws IOException {
        Path path3;
        Path path4 = path3 = string == null ? path : path.resolve(string).normalize();
        if (!AvatarInstaller.containsRegularFile(path3)) {
            return false;
        }
        Path path5 = string == null ? path2 : path2.resolve(string).normalize();
        AvatarInstaller.copyDirectory(path3, path5);
        return true;
    }

    private static void recreateDirectory(Path path) throws IOException {
        if (Files.exists(path, new LinkOption[0])) {
            try (Stream<Path> stream = Files.walk(path, new FileVisitOption[0]); ) {
                for (Path path2 : stream.sorted(Comparator.reverseOrder()).toList()) {
                    Files.deleteIfExists(path2);
                }
            }
        }
        Files.createDirectories(path, new FileAttribute[0]);
    }

    private static List<String> findInstalledCosmeticIds(String string) {
        String string2 = COSMETIC_SOURCE_CATEGORIES.get(string);
        Path path = AvatarInstaller.avatarsDirectory();
        if (string2 == null || path == null) {
            return Collections.emptyList();
        }
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<String>();
        try {
            AvatarInstaller.collectCosmeticIdsFromDirectory(
                    path.resolve("cosmetics").resolve(string2), linkedHashSet);
        } catch (Throwable throwable) {
            // empty catch block
        }
        return new ArrayList<String>(linkedHashSet);
    }

    public static boolean isRunning() {
        return RUNNING.get();
    }

    private static void extractRemoteArchive(byte[] byArray, Path path, long l) throws IOException {
        long l2 = 0L;
        int n = 0;
        HashSet<String> hashSet = new HashSet<String>();
        byte[] byArray2 = new byte[16384];
        try (ZipInputStream zipInputStream =
                new ZipInputStream(
                        (InputStream) new ByteArrayInputStream(byArray),
                        StandardCharsets.UTF_8); ) {
            ZipEntry zipEntry;
            while ((zipEntry = zipInputStream.getNextEntry()) != null) {
                String string = zipEntry.getName();
                if (string == null || string.isBlank() || string.contains("\\")) {
                    throw new IOException("Remote Figura archive contains an invalid path");
                }
                Path path2 = Path.of(string, new String[0]).normalize();
                if (path2.isAbsolute() || AvatarInstaller.startsWithParentTraversal(path2)) {
                    throw new IOException("Remote Figura archive escapes its destination");
                }
                Path path3 = path.resolve(path2).normalize();
                if (!path3.startsWith(path)) {
                    throw new IOException("Remote Figura archive escapes its destination");
                }
                if (zipEntry.isDirectory()) {
                    Files.createDirectories(path3, new FileAttribute[0]);
                    zipInputStream.closeEntry();
                    continue;
                }
                if (REMOTE_MARKER_FILE.equals(path2.toString()) || !hashSet.add(path2.toString())) {
                    throw new IOException("Remote Figura archive contains a duplicate path");
                }
                if (++n > 512) {
                    throw new IOException("Remote Figura archive contains too many files");
                }
                Files.createDirectories(path3.getParent(), new FileAttribute[0]);
                try (OutputStream outputStream =
                        Files.newOutputStream(
                                path3, StandardOpenOption.CREATE_NEW, StandardOpenOption.WRITE); ) {
                    int n2;
                    while ((n2 = zipInputStream.read(byArray2)) >= 0) {
                        if (n2 == 0) continue;
                        if ((l2 += (long) n2) > l) {
                            throw new IOException(
                                    "Remote Figura archive exceeds its declared size");
                        }
                        outputStream.write(byArray2, 0, n2);
                    }
                }
                zipInputStream.closeEntry();
                INSTALLED_FILES.incrementAndGet();
            }
        }
        if (n == 0 || l2 != l) {
            throw new IOException("Remote Figura archive size does not match the catalog");
        }
    }

    private static boolean copyResourceRoot(URL uRL, Path path, String string) throws Exception {
        String string2 = uRL.getProtocol();
        if ("file".equalsIgnoreCase(string2)) {
            Path path2 = Path.of(uRL.toURI()).normalize();
            return AvatarInstaller.copyResourceDirectory(path2, path, string);
        }
        if ("jar".equalsIgnoreCase(string2)) {
            JarURLConnection jarURLConnection = (JarURLConnection) uRL.openConnection();
            String string3 = jarURLConnection.getEntryName();
            if (string3 == null || string3.isEmpty()) {
                string3 = RESOURCE_ROOT;
            }
            try (JarFile jarFile = jarURLConnection.getJarFile(); ) {
                boolean bl = AvatarInstaller.copyFromJar(jarFile, string3, path, string) > 0;
                return bl;
            }
        }
        LOGGER.warn(
                "Unsupported bundled Figura resource protocol: protocol={}, source={}",
                (Object) string2,
                (Object) uRL);
        return false;
    }

    private static void rethrowLastErrorIfPresent() throws Exception {
        Throwable throwable = lastError;
        if (throwable != null) {
            AvatarInstaller.throwAsException(throwable);
        }
    }

    private static Path findModResourceRoot() {
        try {
            ModContainer modContainer =
                    FabricLoader.getInstance().getModContainer(MOD_ID).orElse(null);
            if (modContainer == null) {
                return null;
            }
            Path path = modContainer.findPath(RESOURCE_ROOT).orElse(null);
            return path != null && Files.isDirectory(path, new LinkOption[0])
                    ? path.normalize()
                    : null;
        } catch (Throwable throwable) {
            LOGGER.debug(
                    "Fabric mod resource lookup failed: path={}",
                    (Object) RESOURCE_ROOT,
                    (Object) throwable);
            return null;
        }
    }

    public static void installBlocking() throws Exception {
        AvatarInstaller.installBlocking(null);
    }

    private static Path codeSourcePath() {
        try {
            URL uRL;
            ProtectionDomain protectionDomain = AvatarInstaller.class.getProtectionDomain();
            CodeSource codeSource =
                    protectionDomain == null ? null : protectionDomain.getCodeSource();
            URL uRL2 = uRL = codeSource == null ? null : codeSource.getLocation();
            if (uRL == null) {
                return null;
            }
            URI uRI = uRL.toURI();
            return Path.of(uRI).normalize();
        } catch (Throwable throwable) {
            LOGGER.debug("Code source lookup failed", throwable);
            return null;
        }
    }

    private static void collectAvatarIds(URL uRL, Set<String> set) throws Exception {
        String string = uRL.getProtocol();
        if ("file".equalsIgnoreCase(string)) {
            Path path = Path.of(uRL.toURI()).normalize();
            AvatarInstaller.collectAvatarIdsFromDirectory(path, set);
            return;
        }
        if ("jar".equalsIgnoreCase(string)) {
            JarURLConnection jarURLConnection = (JarURLConnection) uRL.openConnection();
            String string2 = jarURLConnection.getEntryName();
            if (string2 == null || string2.isEmpty()) {
                string2 = RESOURCE_ROOT;
            }
            try (JarFile jarFile = jarURLConnection.getJarFile(); ) {
                AvatarInstaller.collectAvatarIdsFromJar(jarFile, string2, set);
            }
        }
    }

    public static boolean isFinished() {
        return finished;
    }

    public static boolean isInstalled(String string) {
        String string2 = AvatarInstaller.normalizeAvatarId(string);
        if (!AvatarInstaller.isSafeAvatarId(string2)) {
            return false;
        }
        Path path = AvatarInstaller.avatarsDirectory();
        if (path == null) {
            return false;
        }
        Path path2 = path.resolve(string2).resolve("avatar.json").normalize();
        return path2.startsWith(path) && Files.isRegularFile(path2, new LinkOption[0]);
    }

    public static void installAsync(String string) {
        if (AvatarInstaller.normalizeAvatarId(string) == null) {
            AvatarCatalog.refreshAsync();
            return;
        }
        if (!RUNNING.compareAndSet(false, true)) {
            LOGGER.debug(
                    "Async install request joined an active install: target={}",
                    (Object) AvatarInstaller.installTarget(string));
            return;
        }
        Thread thread =
                new Thread(
                        () -> {
                            long l = System.currentTimeMillis();
                            LOGGER.info(
                                    "Starting async model installation: target={}",
                                    (Object) AvatarInstaller.installTarget(string));
                            try {
                                AvatarInstaller.prepareCounters();
                                AvatarInstaller.installNow(string);
                                finished = true;
                                lastError = null;
                                LOGGER.info(
                                        "Async model installation completed: target={}, installed={}, replaced={}, skipped={}, duration={}ms",
                                        AvatarInstaller.installTarget(string),
                                        INSTALLED_FILES.get(),
                                        REPLACED_FILES.get(),
                                        SKIPPED_FILES.get(),
                                        System.currentTimeMillis() - l);
                            } catch (Throwable throwable) {
                                finished = false;
                                lastError = throwable;
                                LOGGER.error(
                                        "Async model installation failed: target={}, duration={}ms",
                                        AvatarInstaller.installTarget(string),
                                        System.currentTimeMillis() - l,
                                        throwable);
                            } finally {
                                RUNNING.set(false);
                            }
                        },
                        "Rain-Figura-Avatar-Installer");
        thread.setDaemon(true);
        thread.start();
    }

    private static void collectAvatarIdsFromCodeSource(Set<String> set) throws Exception {
        Path path = AvatarInstaller.codeSourcePath();
        if (path == null) {
            return;
        }
        if (Files.isDirectory(path, new LinkOption[0])) {
            AvatarInstaller.collectAvatarIdsFromDirectory(
                    path.resolve(RESOURCE_ROOT).normalize(), set);
            return;
        }
        if (Files.isRegularFile(path, new LinkOption[0])) {
            try (JarFile jarFile = new JarFile(path.toFile()); ) {
                AvatarInstaller.collectAvatarIdsFromJar(jarFile, RESOURCE_ROOT, set);
            }
        }
    }

    public static Throwable getLastError() {
        return lastError;
    }

    private static void collectCosmeticIdsFromDirectory(Path path2, Set<String> set)
            throws IOException {
        if (!Files.isDirectory(path2, new LinkOption[0])) {
            return;
        }
        try (Stream<Path> stream = Files.list(path2); ) {
            stream.filter(path -> Files.isDirectory(path, new LinkOption[0]))
                    .filter(
                            path ->
                                    Files.isRegularFile(
                                            path.resolve("avatar.json"), new LinkOption[0]))
                    .map(path -> path.getFileName().toString())
                    .filter(AvatarInstaller::isSafeAvatarId)
                    .forEach(set::add);
        }
    }

    private static void moveDirectory(Path path, Path path2) throws IOException {
        try {
            Files.move(path, path2, StandardCopyOption.ATOMIC_MOVE);
        } catch (AtomicMoveNotSupportedException atomicMoveNotSupportedException) {
            Files.move(path, path2, new CopyOption[0]);
        }
    }

    private static void collectCosmeticIdsFromCodeSource(String string, Set<String> set)
            throws Exception {
        Path path = AvatarInstaller.codeSourcePath();
        if (path == null) {
            return;
        }
        if (Files.isDirectory(path, new LinkOption[0])) {
            AvatarInstaller.collectCosmeticIdsFromDirectory(
                    path.resolve(RESOURCE_ROOT).resolve("cosmetics").resolve(string), set);
        } else if (Files.isRegularFile(path, new LinkOption[0])) {
            try (JarFile jarFile = new JarFile(path.toFile()); ) {
                AvatarInstaller.collectCosmeticIdsFromJar(jarFile, RESOURCE_ROOT, string, set);
            }
        }
    }

    private static boolean isRemoteAvatarCurrent(
            AvatarCatalogRemoteAvatar avatarCatalogRemoteAvatar) {
        Path path = AvatarInstaller.avatarsDirectory();
        if (path == null
                || avatarCatalogRemoteAvatar == null
                || !AvatarInstaller.isSafeAvatarId(avatarCatalogRemoteAvatar.id())) {
            return false;
        }
        Path path2 = path.resolve(avatarCatalogRemoteAvatar.id()).normalize();
        Path path3 = path2.resolve(REMOTE_MARKER_FILE).normalize();
        if (!(path2.startsWith(path)
                && Files.isRegularFile(path2.resolve("avatar.json"), new LinkOption[0])
                && Files.isRegularFile(path3, new LinkOption[0]))) {
            return false;
        }
        try {
            return Files.readString(path3, StandardCharsets.UTF_8)
                    .trim()
                    .equals(avatarCatalogRemoteAvatar.archiveSha256());
        } catch (IOException iOException) {
            return false;
        }
    }

    private static void copyStream(InputStream inputStream, Path path, Path path2, long l)
            throws IOException {
        Path path3;
        Path path4 = path.normalize();
        if (!path4.startsWith(path3 = path2.normalize())) {
            return;
        }
        Files.createDirectories(path4.getParent(), new FileAttribute[0]);
        if (Files.exists(path4, new LinkOption[0]) && l >= 0L && Files.size(path4) == l) {
            SKIPPED_FILES.incrementAndGet();
            LOGGER.debug("Model file unchanged: {}", (Object) path4);
            return;
        }
        if (Files.exists(path4, new LinkOption[0])) {
            REPLACED_FILES.incrementAndGet();
            LOGGER.debug("Replacing model file: {}", (Object) path4);
        } else {
            INSTALLED_FILES.incrementAndGet();
            LOGGER.debug("Installing model file: {}", (Object) path4);
        }
        Files.copy(inputStream, path4, StandardCopyOption.REPLACE_EXISTING);
    }

    public static int getInstalledFiles() {
        return INSTALLED_FILES.get();
    }

    public static boolean isCatalogRefreshing() {
        return AvatarCatalog.isRefreshing();
    }

    private static boolean containsRegularFile(Path path2) throws IOException {
        if (!Files.isDirectory(path2, new LinkOption[0])) {
            return false;
        }
        try (Stream<Path> stream = Files.walk(path2, new FileVisitOption[0]); ) {
            boolean bl = stream.anyMatch(path -> Files.isRegularFile(path, new LinkOption[0]));
            return bl;
        }
    }

    public static void refreshCatalog() {
        AvatarCatalog.retryAsync();
    }

    private static String normalizeAvatarId(String string) {
        if (string == null) {
            return null;
        }
        String string2 = string.trim();
        return string2.isEmpty() ? null : string2;
    }

    private AvatarInstaller() {
        super();
    }

    private static void prepareCounters() {
        finished = false;
        INSTALLED_FILES.set(0);
        SKIPPED_FILES.set(0);
        REPLACED_FILES.set(0);
        lastError = null;
    }

    private static void copyDirectory(Path path2, Path path3) throws IOException {
        if (!Files.isDirectory(path2, new LinkOption[0])) {
            return;
        }
        Path path4 = path2.normalize();
        Path path5 = path3.normalize();
        try (Stream<Path> stream = Files.walk(path4, new FileVisitOption[0]); ) {
            for (Path path6 :
                    stream.filter(path -> Files.isRegularFile(path, new LinkOption[0])).toList()) {
                Path path7 = path6.normalize();
                Path path8 = path4.relativize(path7).normalize();
                if (path8.isAbsolute() || AvatarInstaller.startsWithParentTraversal(path8)) {
                    throw new IOException("Invalid bundled model path: " + String.valueOf(path8));
                }
                Path path9 = AvatarInstaller.resolveAcrossProviders(path5, path8);
                AvatarInstaller.copyFile(path7, path9, path5);
            }
        }
    }

    private static void waitForRunningInstall() throws InterruptedException {
        while (RUNNING.get()) {
            Thread.sleep(10L);
        }
    }

    private static boolean copyFromCodeSourceJar(Path path, String string) throws Exception {
        Path path2 = AvatarInstaller.codeSourcePath();
        if (path2 == null) {
            LOGGER.warn("Code source is unavailable while locating bundled Figura models");
            return false;
        }
        if (Files.isDirectory(path2, new LinkOption[0])) {
            Path path3 = path2.resolve(RESOURCE_ROOT).normalize();
            return AvatarInstaller.copyResourceDirectory(path3, path, string);
        }
        if (Files.isRegularFile(path2, new LinkOption[0])) {
            try (JarFile jarFile = new JarFile(path2.toFile()); ) {
                boolean bl = AvatarInstaller.copyFromJar(jarFile, RESOURCE_ROOT, path, string) > 0;
                return bl;
            }
        }
        return false;
    }

    private static void throwAsException(Throwable throwable) throws Exception {
        if (throwable instanceof Exception) {
            Exception exception = (Exception) throwable;
            throw exception;
        }
        if (throwable instanceof Error) {
            Error error = (Error) throwable;
            throw error;
        }
        throw new Exception(throwable);
    }

    private static void collectAvatarIdsFromDirectory(Path path2, Set<String> set)
            throws IOException {
        if (!Files.isDirectory(path2, new LinkOption[0])) {
            return;
        }
        try (Stream<Path> stream = Files.list(path2); ) {
            stream.filter(path -> Files.isDirectory(path, new LinkOption[0]))
                    .filter(
                            path ->
                                    Files.isRegularFile(
                                            path.resolve("avatar.json"), new LinkOption[0]))
                    .map(path -> path.getFileName().toString())
                    .filter(AvatarInstaller::isSafeAvatarId)
                    .forEach(set::add);
        }
    }

    private static File gameDirectory() {
        Object object;
        try {
            Path rain$gameDirectory = FabricLoader.getInstance().getGameDir();
            if (rain$gameDirectory != null) {
                return rain$gameDirectory.toAbsolutePath().normalize().toFile();
            }
        } catch (Throwable throwable) {
            // empty catch block
        }
        try {
            object = MinecraftClient.getInstance();
            if (object != null && ((MinecraftClient) object).runDirectory != null) {
                return ((MinecraftClient) object)
                        .runDirectory
                        .toPath()
                        .toAbsolutePath()
                        .normalize()
                        .toFile();
            }
        } catch (Throwable throwable) {
            // empty catch block
        }
        object = System.getProperty("user.dir");
        return object == null
                ? null
                : Path.of((String) object, new String[0]).toAbsolutePath().normalize().toFile();
    }

    public static int getSkippedFiles() {
        return SKIPPED_FILES.get();
    }

    private static void deleteDirectory(Path path) throws IOException {
        if (!Files.exists(path, new LinkOption[0])) {
            return;
        }
        try (Stream<Path> stream = Files.walk(path, new FileVisitOption[0]); ) {
            for (Path path2 : stream.sorted(Comparator.reverseOrder()).toList()) {
                Files.deleteIfExists(path2);
            }
        }
    }

    private static String titleName(String string) {
        if (string == null || string.isBlank()) {
            return "Avatar";
        }
        String[] stringArray = string.replace('-', ' ').replace('_', ' ').split(" ");
        StringBuilder stringBuilder = new StringBuilder();
        for (String string2 : stringArray) {
            if (string2.isBlank()) continue;
            if (!stringBuilder.isEmpty()) {
                stringBuilder.append(' ');
            }
            stringBuilder.append(Character.toUpperCase(string2.charAt(0)));
            if (string2.length() <= 1) continue;
            stringBuilder.append(string2.substring(1));
        }
        return stringBuilder.isEmpty() ? string : stringBuilder.toString();
    }

    private static int cosmeticCategoryOrder(
            AvatarInstallerCosmeticAddress avatarInstallerCosmeticAddress) {
        return switch (avatarInstallerCosmeticAddress.category()) {
            case "wings" -> 0;
            case "hats" -> 1;
            case "tails" -> 2;
            default -> 3;
        };
    }

    public static Throwable getCatalogError() {
        return AvatarCatalog.lastError();
    }

    private static void copyCosmeticFiles(
            Path path2,
            Path path3,
            AvatarInstallerCosmeticAddress avatarInstallerCosmeticAddress,
            Set<String> set,
            List<String> list)
            throws IOException {
        try (Stream<Path> stream = Files.walk(path2, new FileVisitOption[0]); ) {
            for (Path path4 :
                    stream.filter(path -> Files.isRegularFile(path, new LinkOption[0])).toList()) {
                Path path5 = path2.relativize(path4);
                String string = path5.getFileName().toString();
                if ("avatar.json".equals(string)) continue;
                if ("script.lua".equals(string)) {
                    list.add(Files.readString(path4, StandardCharsets.UTF_8));
                    continue;
                }
                Path path6 = path3.resolve(path5).normalize();
                if (set.contains(path5.toString())) {
                    path6 =
                            path3.resolve(
                                            avatarInstallerCosmeticAddress.category()
                                                    + "-"
                                                    + avatarInstallerCosmeticAddress.itemId()
                                                    + "-"
                                                    + string)
                                    .normalize();
                }
                if (!path6.startsWith(path3)) continue;
                Files.createDirectories(path6.getParent(), new FileAttribute[0]);
                Files.copy(path4, path6, StandardCopyOption.REPLACE_EXISTING);
                set.add(path3.relativize(path6).toString());
            }
        }
    }

    private static InputStream openBundledResource(String string) throws IOException {
        InputStream inputStream =
                AvatarInstaller.class.getClassLoader().getResourceAsStream(string);
        if (inputStream != null) {
            return inputStream;
        }
        Path path = AvatarInstaller.findModResourceRoot();
        if (path == null) {
            return null;
        }
        String string2 = "figura_avatars/";
        if (!string.startsWith(string2)) {
            return null;
        }
        Path path2 = path.resolve(string.substring(string2.length())).normalize();
        if (!path2.startsWith(path) || !Files.isRegularFile(path2, new LinkOption[0])) {
            return null;
        }
        return Files.newInputStream(path2, new OpenOption[0]);
    }

    private static void copyFile(Path path, Path path2, Path path3) throws IOException {
        Path path4;
        Path path5 = path2.normalize();
        if (!path5.startsWith(path4 = path3.normalize())) {
            return;
        }
        Files.createDirectories(path5.getParent(), new FileAttribute[0]);
        long l = Files.size(path);
        if (Files.exists(path5, new LinkOption[0]) && Files.size(path5) == l) {
            SKIPPED_FILES.incrementAndGet();
            LOGGER.debug("Model file unchanged: {}", (Object) path5);
            return;
        }
        if (Files.exists(path5, new LinkOption[0])) {
            REPLACED_FILES.incrementAndGet();
            LOGGER.debug("Replacing model file: {}", (Object) path5);
        } else {
            INSTALLED_FILES.incrementAndGet();
            LOGGER.debug("Installing model file: {}", (Object) path5);
        }
        Files.copy(
                path,
                path5,
                StandardCopyOption.REPLACE_EXISTING,
                StandardCopyOption.COPY_ATTRIBUTES);
    }

    private static List<String> findBundledCosmeticIds(String string) {
        String string2 = COSMETIC_SOURCE_CATEGORIES.get(string);
        if (string2 == null) {
            return Collections.emptyList();
        }
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<String>();
        try {
            Path path = AvatarInstaller.findModResourceRoot();
            if (path != null) {
                AvatarInstaller.collectCosmeticIdsFromDirectory(
                        path.resolve("cosmetics").resolve(string2), linkedHashSet);
            }
            if (linkedHashSet.isEmpty()) {
                ClassLoader classLoader = AvatarInstaller.class.getClassLoader();
                Enumeration<URL> enumeration = classLoader.getResources(RESOURCE_ROOT);
                while (enumeration.hasMoreElements()) {
                    AvatarInstaller.collectCosmeticIds(
                            enumeration.nextElement(), string2, linkedHashSet);
                }
            }
            if (linkedHashSet.isEmpty()) {
                AvatarInstaller.collectCosmeticIdsFromCodeSource(string2, linkedHashSet);
            }
            if (linkedHashSet.isEmpty()) {
                AvatarInstaller.collectCosmeticIdsFromDevelopmentDirectories(
                        string2, linkedHashSet);
            }
        } catch (Throwable throwable) {
            LOGGER.warn(
                    "Failed to discover bundled Figura cosmetics: category={}",
                    (Object) string,
                    (Object) throwable);
        }
        return new ArrayList<String>(linkedHashSet);
    }

    public static List<AvatarInstallerAvatarEntry> getBundledAvatars() {
        List<AvatarCatalogRemoteAvatar> list = AvatarCatalog.avatars();
        if (list.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList<AvatarInstallerAvatarEntry> arrayList =
                new ArrayList<AvatarInstallerAvatarEntry>(list.size());
        for (AvatarCatalogRemoteAvatar avatarCatalogRemoteAvatar : list) {
            arrayList.add(
                    new AvatarInstallerAvatarEntry(
                            avatarCatalogRemoteAvatar.id(),
                            avatarCatalogRemoteAvatar.name(),
                            avatarCatalogRemoteAvatar.description(),
                            avatarCatalogRemoteAvatar.previewPath(),
                            AvatarInstaller.isRemoteAvatarCurrent(avatarCatalogRemoteAvatar),
                            avatarCatalogRemoteAvatar.previewSha256(),
                            avatarCatalogRemoteAvatar.previewSize(),
                            avatarCatalogRemoteAvatar.previewWidth(),
                            avatarCatalogRemoteAvatar.previewHeight()));
        }
        return arrayList;
    }

    private static int copyFromJar(JarFile jarFile, String string, Path path, String string2)
            throws IOException {
        Path path2 = path.normalize();
        Object object = string.endsWith("/") ? string : string + "/";
        Enumeration<JarEntry> enumeration = jarFile.entries();
        int n = 0;
        while (enumeration.hasMoreElements()) {
            Path path3;
            Path path4;
            String string3;
            String string4;
            JarEntry jarEntry = enumeration.nextElement();
            if (jarEntry == null
                    || jarEntry.isDirectory()
                    || !(string4 = jarEntry.getName()).startsWith((String) object)
                    || (string3 = string4.substring(((String) object).length())).isEmpty()
                    || string3.contains("\\")
                    || (path4 = Path.of(string3, new String[0]).normalize()).isAbsolute()
                    || AvatarInstaller.startsWithParentTraversal(path4)
                    || string2 != null
                            && (path4.getNameCount() == 0
                                    || !string2.equals(path4.getName(0).toString()))
                    || !(path3 = path2.resolve(path4).normalize()).startsWith(path2)) continue;
            Files.createDirectories(path3.getParent(), new FileAttribute[0]);
            InputStream inputStream = jarFile.getInputStream(jarEntry);
            try {
                AvatarInstaller.copyStream(inputStream, path3, path2, jarEntry.getSize());
                ++n;
            } finally {
                if (inputStream == null) continue;
                inputStream.close();
            }
        }
        return n;
    }

    public static int getCatalogRevision() {
        return AvatarCatalog.revision();
    }

    static {
        LOGGER = LoggerFactory.getLogger("Rain Figura Installer");
        COSMETIC_SOURCE_CATEGORIES = Map.of("hats", "hats", "wings", "wings", "tails", "tail");
        RUNNING = new AtomicBoolean(false);
        INSTALLED_FILES = new AtomicInteger();
        SKIPPED_FILES = new AtomicInteger();
        REPLACED_FILES = new AtomicInteger();
    }

    private static void installNow(String string) throws Exception {
        String string2 = AvatarInstaller.normalizeAvatarId(string);
        AvatarInstallerCosmeticAddress avatarInstallerCosmeticAddress =
                AvatarInstaller.parseCosmeticAvatarId(string2);
        if (string2 == null) {
            AvatarCatalog.refreshBlocking();
            return;
        }
        if (avatarInstallerCosmeticAddress == null) {
            Path path = AvatarInstaller.avatarsDirectory();
            if (path == null) {
                throw new IOException("Figura avatars directory is unavailable");
            }
            Files.createDirectories(path, new FileAttribute[0]);
            AvatarCatalogRemoteAvatar avatarCatalogRemoteAvatar =
                    AvatarCatalog.requireAvatar(string2);
            AvatarInstaller.installRemoteAvatar(path, avatarCatalogRemoteAvatar);
            return;
        }
        Path path = AvatarInstaller.avatarsDirectory();
        if (path == null) {
            LOGGER.warn(
                    "Figura avatars directory is unavailable: target={}",
                    (Object) AvatarInstaller.installTarget(string));
            return;
        }
        LOGGER.info(
                "Figura model installation directory: target={}, path={}",
                (Object) AvatarInstaller.installTarget(string),
                (Object) path);
        Files.createDirectories(path, new FileAttribute[0]);
        boolean bl = false;
        Path path2 = AvatarInstaller.findModResourceRoot();
        if (path2 != null) {
            LOGGER.info(
                    "Installing model resources from Fabric mod root: target={}, source={}",
                    (Object) AvatarInstaller.installTarget(string),
                    (Object) path2);
            bl =
                    AvatarInstaller.copyResourceDirectory(
                            path2, path, avatarInstallerCosmeticAddress == null ? string2 : null);
        }
        if (!bl) {
            ClassLoader classLoader = AvatarInstaller.class.getClassLoader();
            Enumeration<URL> enumeration = classLoader.getResources(RESOURCE_ROOT);
            while (enumeration.hasMoreElements()) {
                URL uRL = enumeration.nextElement();
                LOGGER.debug(
                        "Installing model resources from classpath root: target={}, protocol={}, source={}",
                        AvatarInstaller.installTarget(string),
                        uRL.getProtocol(),
                        uRL);
                bl |=
                        AvatarInstaller.copyResourceRoot(
                                uRL, path, avatarInstallerCosmeticAddress == null ? string2 : null);
            }
        }
        if (!bl) {
            LOGGER.debug(
                    "Classpath model root was not found, using code source: target={}",
                    (Object) AvatarInstaller.installTarget(string));
            bl =
                    AvatarInstaller.copyFromCodeSourceJar(
                            path, avatarInstallerCosmeticAddress == null ? string2 : null);
        }
        if (!bl) {
            throw new IOException("Bundled Figura model resources were not found");
        }
        if (avatarInstallerCosmeticAddress != null) {
            AvatarInstaller.materializeCosmeticAvatar(path, avatarInstallerCosmeticAddress);
        }
    }

    private static void materializeCosmeticAvatar(
            Path path, AvatarInstallerCosmeticAddress avatarInstallerCosmeticAddress)
            throws IOException {
        String string = COSMETIC_SOURCE_CATEGORIES.get(avatarInstallerCosmeticAddress.category());
        if (string == null) {
            return;
        }
        Path path2 =
                path.resolve("cosmetics")
                        .resolve(string)
                        .resolve(avatarInstallerCosmeticAddress.itemId())
                        .normalize();
        Path path3 =
                path.resolve(
                                AvatarInstaller.cosmeticAvatarId(
                                        avatarInstallerCosmeticAddress.category(),
                                        avatarInstallerCosmeticAddress.itemId()))
                        .normalize();
        if (path2.startsWith(path) && path3.startsWith(path)) {
            AvatarInstaller.copyDirectory(path2, path3);
        }
    }

    private static boolean startsWithParentTraversal(Path path) {
        return path.getNameCount() > 0 && "..".equals(path.getName(0).toString());
    }

    private static String normalizeCosmeticCategory(String string) {
        if (string == null) {
            return null;
        }
        String string2 = string.trim().toLowerCase(Locale.ROOT);
        return COSMETIC_SOURCE_CATEGORIES.containsKey(string2) ? string2 : null;
    }

    public static List<AvatarInstallerAvatarEntry> getBundledCosmetics(String string) {
        String string2 = AvatarInstaller.normalizeCosmeticCategory(string);
        if (string2 == null) {
            return Collections.emptyList();
        }
        List<String> list = AvatarInstaller.findBundledCosmeticIds(string2);
        list.addAll(AvatarInstaller.findInstalledCosmeticIds(string2));
        list = new ArrayList<String>(new LinkedHashSet<String>(list));
        if (list.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList<AvatarInstallerAvatarEntry> arrayList =
                new ArrayList<AvatarInstallerAvatarEntry>(list.size());
        for (String string3 : list) {
            AvatarInstallerAvatarMetadata avatarInstallerAvatarMetadata =
                    AvatarInstaller.readCosmeticMetadata(string2, string3);
            arrayList.add(
                    new AvatarInstallerAvatarEntry(
                            AvatarInstaller.cosmeticAvatarId(string2, string3),
                            avatarInstallerAvatarMetadata.name(),
                            avatarInstallerAvatarMetadata.description(),
                            "textures/cosmetics/" + string2 + "/" + string3 + "/avatar.png",
                            AvatarInstaller.isInstalled(
                                    AvatarInstaller.cosmeticAvatarId(string2, string3)),
                            null,
                            0L,
                            0,
                            0));
        }
        return arrayList;
    }

    private static void collectAvatarIdsFromJar(JarFile jarFile, String string, Set<String> set) {
        Object object = string.endsWith("/") ? string : string + "/";
        Enumeration<JarEntry> enumeration = jarFile.entries();
        while (enumeration.hasMoreElements()) {
            String string2;
            String string3;
            int n;
            String string4;
            JarEntry jarEntry = enumeration.nextElement();
            if (jarEntry == null
                    || jarEntry.isDirectory()
                    || !(string4 = jarEntry.getName()).startsWith((String) object)
                    || !string4.endsWith("/avatar.json")
                    || (n = (string3 = string4.substring(((String) object).length())).indexOf(47))
                            <= 0
                    || !AvatarInstaller.isSafeAvatarId(string2 = string3.substring(0, n))) continue;
            set.add(string2);
        }
    }

    private static String cosmeticAvatarId(String string, String string2) {
        return "cosmetic-" + string + "-" + string2;
    }

    private static void collectCosmeticIds(URL uRL, String string, Set<String> set)
            throws Exception {
        if ("file".equalsIgnoreCase(uRL.getProtocol())) {
            AvatarInstaller.collectCosmeticIdsFromDirectory(
                    Path.of(uRL.toURI()).resolve("cosmetics").resolve(string), set);
            return;
        }
        if ("jar".equalsIgnoreCase(uRL.getProtocol())) {
            JarURLConnection jarURLConnection = (JarURLConnection) uRL.openConnection();
            String string2 = jarURLConnection.getEntryName();
            try (JarFile jarFile = jarURLConnection.getJarFile(); ) {
                AvatarInstaller.collectCosmeticIdsFromJar(
                        jarFile,
                        string2 == null || string2.isEmpty() ? RESOURCE_ROOT : string2,
                        string,
                        set);
            }
        }
    }

    private static Path resolveAcrossProviders(Path path, Path path2) throws IOException {
        Path path3 = path;
        for (Path path4 : path2) {
            String string = path4.toString();
            if (string.isBlank() || ".".equals(string) || "..".equals(string)) {
                throw new IOException("Invalid bundled model path segment: " + string);
            }
            path3 = path3.resolve(string);
        }
        Path path5 = path3.normalize();
        if (!path5.startsWith(path)) {
            throw new IOException(
                    "Bundled model path escapes destination: " + String.valueOf(path2));
        }
        return path5;
    }

    private static List<String> findBundledAvatarIds() {
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<String>();
        try {
            Path path = AvatarInstaller.findModResourceRoot();
            if (path != null) {
                AvatarInstaller.collectAvatarIdsFromDirectory(path, linkedHashSet);
            }
            if (linkedHashSet.isEmpty()) {
                ClassLoader classLoader = AvatarInstaller.class.getClassLoader();
                Enumeration<URL> enumeration = classLoader.getResources(RESOURCE_ROOT);
                while (enumeration.hasMoreElements()) {
                    AvatarInstaller.collectAvatarIds(enumeration.nextElement(), linkedHashSet);
                }
            }
            if (linkedHashSet.isEmpty()) {
                AvatarInstaller.collectAvatarIdsFromCodeSource(linkedHashSet);
            }
        } catch (Throwable throwable) {
            LOGGER.warn("Failed to discover bundled Figura models", throwable);
        }
        return new ArrayList<String>(linkedHashSet);
    }

    public static Path avatarsDirectory() {
        File file = AvatarInstaller.gameDirectory();
        if (file == null) {
            return null;
        }
        return file.toPath().resolve("figura").resolve("avatars").normalize();
    }

    private static void replaceDirectory(Path path, Path path2, Path path3) throws IOException {
        Path path4 =
                path3.resolve(".rain-figura-backup-" + String.valueOf(UUID.randomUUID()))
                        .normalize();
        boolean bl = Files.exists(path2, new LinkOption[0]);
        if (bl) {
            AvatarInstaller.moveDirectory(path2, path4);
        }
        try {
            AvatarInstaller.moveDirectory(path, path2);
            if (bl) {
                REPLACED_FILES.incrementAndGet();
            }
        } catch (Throwable throwable) {
            if (Files.exists(path4, new LinkOption[0]) && !Files.exists(path2, new LinkOption[0])) {
                AvatarInstaller.moveDirectory(path4, path2);
            }
            if (throwable instanceof IOException) {
                IOException iOException = (IOException) throwable;
                throw iOException;
            }
            throw new IOException("Failed to replace Figura avatar directory", throwable);
        } finally {
            try {
                AvatarInstaller.deleteDirectory(path4);
            } catch (IOException iOException) {
                LOGGER.warn("Failed to remove old Figura avatar backup: {}", (Object) path4);
            }
        }
    }

    public static void initializeRemoteCatalog() {
        AvatarCatalog.initialize();
    }

    public static int getReplacedFiles() {
        return REPLACED_FILES.get();
    }

    private static AvatarInstallerAvatarMetadata readCosmeticMetadata(
            String string, String string2) {
        String string3 = COSMETIC_SOURCE_CATEGORIES.get(string);
        String string4 = AvatarInstaller.titleName(string2);
        if (string3 == null) {
            return new AvatarInstallerAvatarMetadata(string4, "");
        }
        AvatarInstallerAvatarMetadata avatarInstallerAvatarMetadata =
                AvatarInstaller.readMetadata(
                        "figura_avatars/cosmetics/" + string3 + "/" + string2 + "/avatar.json",
                        string4);
        if (!avatarInstallerAvatarMetadata.name().equals(string4)
                || !avatarInstallerAvatarMetadata.description().isBlank()) {
            return avatarInstallerAvatarMetadata;
        }
        Path path = AvatarInstaller.avatarsDirectory();
        if (path == null) {
            return avatarInstallerAvatarMetadata;
        }
        Path path2 =
                path.resolve("cosmetics")
                        .resolve(string3)
                        .resolve(string2)
                        .resolve("avatar.json")
                        .normalize();
        if (!path2.startsWith(path) || !Files.isRegularFile(path2, new LinkOption[0])) {
            return avatarInstallerAvatarMetadata;
        }
        try {
            JsonObject jsonObject =
                    JsonParser.parseString(Files.readString(path2, StandardCharsets.UTF_8))
                            .getAsJsonObject();
            String string5 =
                    jsonObject.has("name") ? jsonObject.get("name").getAsString() : string4;
            String string6 =
                    jsonObject.has("description")
                            ? jsonObject.get("description").getAsString()
                            : "";
            return new AvatarInstallerAvatarMetadata(string5, string6);
        } catch (Throwable throwable) {
            return avatarInstallerAvatarMetadata;
        }
    }

    private static AvatarInstallerCosmeticAddress parseCosmeticAvatarId(String string) {
        if (string == null || !string.startsWith("cosmetic-")) {
            return null;
        }
        for (String string2 : COSMETIC_SOURCE_CATEGORIES.keySet()) {
            String string3 = "cosmetic-" + string2 + "-";
            if (!string.startsWith(string3)) continue;
            String string4 = string.substring(string3.length());
            return AvatarInstaller.isSafeAvatarId(string4)
                    ? new AvatarInstallerCosmeticAddress(string2, string4)
                    : null;
        }
        return null;
    }

    private static boolean isSafeAvatarId(String string) {
        return string != null
                && !string.isBlank()
                && !string.contains("/")
                && !string.contains("\\")
                && !".".equals(string)
                && !"..".equals(string);
    }

    public static String installCombinedCosmetics(List<String> list) throws Exception {
        Object object;
        LinkedHashMap<String, AvatarInstallerCosmeticAddress> linkedHashMap =
                new LinkedHashMap<String, AvatarInstallerCosmeticAddress>();
        for (String object22 : list) {
            object =
                    AvatarInstaller.parseCosmeticAvatarId(
                            AvatarInstaller.normalizeAvatarId(object22));
            if (object == null) continue;
            linkedHashMap.put(
                    ((AvatarInstallerCosmeticAddress) object).category(),
                    (AvatarInstallerCosmeticAddress) object);
        }
        if (linkedHashMap.isEmpty()) {
            throw new IOException("No cosmetics selected");
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.values());
        arrayList.sort(Comparator.comparingInt(AvatarInstaller::cosmeticCategoryOrder));
        Iterator iterator2 = arrayList.iterator();
        while (iterator2.hasNext()) {
            object = (AvatarInstallerCosmeticAddress) iterator2.next();
            AvatarInstaller.installBlocking(
                    AvatarInstaller.cosmeticAvatarId(
                            ((AvatarInstallerCosmeticAddress) object).category(),
                            ((AvatarInstallerCosmeticAddress) object).itemId()));
        }
        Path path = AvatarInstaller.avatarsDirectory();
        if (path == null) {
            throw new IOException("Figura avatars directory is unavailable");
        }
        String rain$combinedAvatarId = AvatarInstaller.combinedCosmeticsAvatarId(arrayList);
        Path path2 = path.resolve(rain$combinedAvatarId).normalize();
        if (!path2.startsWith(path)) {
            throw new IOException("Invalid combined cosmetics path");
        }
        AvatarInstaller.recreateDirectory(path2);
        ArrayList<String> arrayList2 = new ArrayList<String>();
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<String>();
        Iterator iterator3 = arrayList.iterator();
        while (iterator3.hasNext()) {
            AvatarInstallerCosmeticAddress avatarInstallerCosmeticAddress =
                    (AvatarInstallerCosmeticAddress) iterator3.next();
            Path path3 =
                    path.resolve(
                                    AvatarInstaller.cosmeticAvatarId(
                                            avatarInstallerCosmeticAddress.category(),
                                            avatarInstallerCosmeticAddress.itemId()))
                            .normalize();
            if (!path3.startsWith(path) || !Files.isDirectory(path3, new LinkOption[0])) {
                throw new IOException(
                        "Cosmetic files not found: " + avatarInstallerCosmeticAddress.itemId());
            }
            AvatarInstaller.copyCosmeticFiles(
                    path3, path2, avatarInstallerCosmeticAddress, linkedHashSet, arrayList2);
        }
        Files.writeString(
                path2.resolve("avatar.json"),
                (CharSequence) "{\n  \"name\": \"Rain Cosmetics\",\n  \"authors\": [\"Rain\"]\n}\n",
                StandardCharsets.UTF_8,
                new OpenOption[0]);
        if (!arrayList2.isEmpty()) {
            Files.writeString(
                    path2.resolve("script.lua"),
                    (CharSequence) (String.join((CharSequence) "\n\n", arrayList2) + "\n"),
                    StandardCharsets.UTF_8,
                    new OpenOption[0]);
        }
        return rain$combinedAvatarId;
    }
}

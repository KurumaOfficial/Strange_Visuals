package kotakbaz.rain.integration;

import kotakbaz.rain.integration.media.MediaSession;
import kotakbaz.rain.integration.media.MediaSessions;
import kotakbaz.rain.integration.media.MediaTrack;
import kotakbaz.rain.util.MinecraftAccess;

import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Identifier;

import java.awt.image.BufferedImage;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

public final class MediaPlayerTracker {
    private static final ExecutorService MEDIA_EXECUTOR;
    private static final boolean MEDIA_INFO_ENABLED;
    private static volatile String durationTime;
    private static volatile long nextRefresh;
    private static volatile boolean closed;
    private static volatile String trackTitle;
    private static final AtomicBoolean REFRESH_IN_FLIGHT;
    private static volatile NativeImageBackedTexture texture;
    private static final String MEDIA_INFO_ENABLED_PROPERTY = "rain.media.enabled";
    private static volatile long position;
    private static volatile long duration;
    private static final Identifier TRACK_TEXTURE_ID;
    private static volatile Identifier textureId;
    private static volatile String lastTrackTitle;
    private static volatile boolean plaing;
    private static volatile int textureHeight;
    private static volatile String trackTime;
    private static volatile String artist;
    private static volatile boolean active;
    private static volatile int textureWidth;

    public static boolean isActive() {
        return active;
    }

    public static void nextTrack() {
        if (MEDIA_INFO_ENABLED && !closed) {
            MEDIA_EXECUTOR.execute(
                    () -> {
                        try {
                            List var0 = MediaSessions.getMediaSessions();
                            MediaSession var1 = selectSession(var0);
                            if (var1 != null) {
                                var1.next();
                            }
                        } catch (Exception var2) {
                        }
                    });
        }
    }

    public static String getArtist() {
        return artist;
    }

    public static long getDuration() {
        return duration;
    }

    public static String getLastTrackTitle() {
        return lastTrackTitle;
    }

    public static void updateTrackInfo() {
        if (closed || (nextRefresh != 0 && System.nanoTime() - nextRefresh < 0)) return;
        nextRefresh = System.nanoTime() + 500_000_000L;
        if (!MEDIA_INFO_ENABLED) {
            resetMediaState();
        } else if (REFRESH_IN_FLIGHT.compareAndSet(false, true)) {
            MEDIA_EXECUTOR.execute(
                    () -> {
                        try {
                            List var0 = MediaSessions.getMediaSessions();
                            MediaSession var1 = selectSession(var0);
                            active = var1 != null;
                            if (var1 != null) {
                                MediaTrack var2 = var1.getMedia();
                                String var3 = normalizeMetadata(var2.getTitle());
                                boolean var4 = var2.getPlaying();
                                String var5 = normalizeMetadata(var2.getArtist());
                                BufferedImage var6 = var2.getArtwork();
                                position = Math.max(0L, var2.getPosition());
                                duration = Math.max(0L, var2.getDuration());
                                plaing = var4;
                                trackTitle = var3 != null ? var3 : "null";
                                artist = var5 != null ? var5 : "null";
                                boolean var7 = !Objects.equals(var3, lastTrackTitle);
                                lastTrackTitle = var3;
                                if (var6 != null) {
                                    if (var7 || texture == null) {
                                        uploadArtwork(var6);
                                    }
                                } else if (var7) {
                                    clearTexture();
                                }

                                long var8 = position / 60L;
                                long var10 = position % 60L;
                                long var12 = duration / 60L;
                                long var14 = duration % 60L;
                                trackTime = var8 + ":" + (var10 < 10L ? "0" : "") + var10;
                                durationTime = var12 + ":" + (var14 < 10L ? "0" : "") + var14;
                            } else {
                                resetMediaState();
                            }
                        } catch (Exception var19) {
                            resetMediaState();
                        } finally {
                            REFRESH_IN_FLIGHT.set(false);
                        }
                    });
        }
    }

    public static String getTrackTitle() {
        return trackTitle;
    }

    public static NativeImageBackedTexture getTexture() {
        return texture;
    }

    public static int getTextureHeight() {
        return textureHeight;
    }

    private static boolean resolveMediaInfoEnabled() {
        String var0 = System.getProperty("rain.media.enabled");
        if (var0 != null) {
            return Boolean.parseBoolean(var0);
        }

        String var1 = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
        return var1.startsWith("windows");
    }

    private static MediaSession selectSession(List<MediaSession> var0) {
        MediaSession var1 = null;
        int var2 = Integer.MIN_VALUE;

        for (MediaSession var4 : var0) {
            if (var4 != null) {
                try {
                    MediaTrack var5 = var4.getMedia();
                    if (var5 != null) {
                        int var6 = 0;
                        if (var5.getPlaying()) {
                            var6 += 4;
                        }

                        if (normalizeMetadata(var5.getTitle()) != null) {
                            var6 += 2;
                        }

                        if (normalizeMetadata(var5.getArtist()) != null) {
                            var6++;
                        }

                        if (var6 > var2) {
                            var2 = var6;
                            var1 = var4;
                        }
                    }
                } catch (Exception var7) {
                }
            }
        }

        return var1;
    }

    public static void playpauseTrack() {
        if (MEDIA_INFO_ENABLED && !closed) {
            MEDIA_EXECUTOR.execute(
                    () -> {
                        try {
                            List var0 = MediaSessions.getMediaSessions();
                            MediaSession var1 = selectSession(var0);
                            if (var1 != null) {
                                var1.playPause();
                            }
                        } catch (Exception var2) {
                        }
                    });
        }
    }

    public static int getTextureWidth() {
        return textureWidth;
    }

    public static Identifier getTextureId() {
        return textureId;
    }

    public static String getTrackTime() {
        return trackTime;
    }

    private static void uploadArtwork(BufferedImage var0) {
        if (MinecraftAccess.getMc() != null
                && MinecraftAccess.getMc().getTextureManager() != null) {
            try {
                NativeImage var1 = toNativeImage(var0);
                int var2 = var0.getWidth();
                int var3 = var0.getHeight();
                MinecraftAccess.getMc()
                        .execute(
                                () -> {
                                    try {
                                        NativeImageBackedTexture var3x =
                                                new NativeImageBackedTexture(
                                                        () -> "media_artwork", var1);
                                        MinecraftAccess.getMc()
                                                .getTextureManager()
                                                .registerTexture(TRACK_TEXTURE_ID, var3x);
                                        texture = var3x;
                                        textureId = TRACK_TEXTURE_ID;
                                        textureWidth = var2;
                                        textureHeight = var3;
                                    } catch (Exception var4x) {
                                        var1.close();
                                    }
                                });
            } catch (Exception var4) {
            }
        }
    }

    private static void clearTexture() {
        if (MinecraftAccess.getMc() != null
                && MinecraftAccess.getMc().getTextureManager() != null) {
            MinecraftAccess.getMc()
                    .execute(
                            () -> {
                                MinecraftAccess.getMc()
                                        .getTextureManager()
                                        .destroyTexture(TRACK_TEXTURE_ID);
                                texture = null;
                                textureId = null;
                                textureWidth = 0;
                                textureHeight = 0;
                            });
        } else {
            texture = null;
            textureId = null;
            textureWidth = 0;
            textureHeight = 0;
        }
    }

    private static void resetMediaState() {
        trackTitle = "null";
        lastTrackTitle = null;
        artist = "null";
        trackTime = "00:00";
        durationTime = "00:00";
        plaing = false;
        active = false;
        position = 0L;
        duration = 0L;
        if (texture != null || textureId != null || textureWidth != 0 || textureHeight != 0) {
            textureId = null;
            textureWidth = 0;
            textureHeight = 0;
            clearTexture();
        }
    }

    public static void previousTrack() {
        if (MEDIA_INFO_ENABLED && !closed) {
            MEDIA_EXECUTOR.execute(
                    () -> {
                        try {
                            List var0 = MediaSessions.getMediaSessions();
                            MediaSession var1 = selectSession(var0);
                            if (var1 != null) {
                                var1.previous();
                            }
                        } catch (Exception var2) {
                        }
                    });
        }
    }

    public static boolean getPlaing() {
        return plaing;
    }

    public static String getDurationTime() {
        return durationTime;
    }

    private static String normalizeMetadata(String var0) {
        if (var0 == null) {
            return null;
        } else {
            String var1 = var0.trim();
            if (var1.isEmpty()) {
                return null;
            } else {
                return "null".equalsIgnoreCase(var1) ? null : var1;
            }
        }
    }

    private static NativeImage toNativeImage(BufferedImage var0) {
        NativeImage var1 = new NativeImage(var0.getWidth(), var0.getHeight(), false);

        for (int var2 = 0; var2 < var0.getWidth(); var2++) {
            for (int var3 = 0; var3 < var0.getHeight(); var3++) {
                int var4 = var0.getRGB(var2, var3);
                int var5 = var4 >>> 24 & 0xFF;
                int var6 = var4 >>> 16 & 0xFF;
                int var7 = var4 >>> 8 & 0xFF;
                int var8 = var4 & 0xFF;
                int var9 = var5 << 24 | var8 << 16 | var7 << 8 | var6;
                var1.setColor(var2, var3, var9);
            }
        }

        return var1;
    }

    public static float getProgress() {
        return active && duration != 0L ? (float) position / (float) duration : 0.0F;
    }

    public static long getPosition() {
        return position;
    }

    public static void shutdown() {
        if (closed) return;
        closed = true;
        MEDIA_EXECUTOR.execute(MediaSessions::close);
        MEDIA_EXECUTOR.shutdown();
        clearTexture();
    }

    private MediaPlayerTracker() {}

    static {
        MEDIA_INFO_ENABLED = resolveMediaInfoEnabled();
        TRACK_TEXTURE_ID = Identifier.of("rain", "media/current_track_art");
        MEDIA_EXECUTOR =
                Executors.newSingleThreadExecutor(
                        var0 -> {
                            Thread var1 = new Thread(var0, "Rain-MediaUtil");
                            var1.setDaemon(true);
                            return var1;
                        });
        REFRESH_IN_FLIGHT = new AtomicBoolean(false);
        texture = null;
        textureId = null;
        textureWidth = 0;
        textureHeight = 0;
        trackTitle = "null";
        lastTrackTitle = "null";
        artist = "null";
        trackTime = "00:00";
        durationTime = "00:00";
        position = 0L;
        duration = 0L;
        active = false;
        plaing = false;
    }
}

package kotakbaz.rain.emote;

import kotakbaz.rain.social.emote.EmoteSyncService;

import net.minecraft.client.MinecraftClient;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

public final class EmotePlayer {
    private static long startedAtNanos;
    private static Object activeAvatar;
    private static final Map<Path, EmotePlayerCachedAnimation> CACHE;
    private static final Logger LOGGER;
    private static final String RENDERER_CLASS = "dev.rain.emotes.api.RainEmoteRenderer";
    private static boolean emoteActive;
    private static final long MAX_PLAYBACK_NANOS = 15000000000L;

    public static void stop() {
        if (emoteActive) {
            try {
                stopAvatar(activeAvatar, true);
            } finally {
                emoteActive = false;
                activeAvatar = null;
                startedAtNanos = 0L;
            }
        }
    }

    private static boolean playOnAvatar(Object var0, Path var1, float var2, boolean var3) {
        try {
            Object var4 = animationFor(var1);
            if (var4 == null) {
                return false;
            }

            Class var5 = Class.forName("dev.rain.emotes.api.RainEmoteRenderer");
            if (var3 && var2 > 0.0F) {
                for (Method var9 : var5.getMethods()) {
                    if (var9.getName().equals("play")
                            && Modifier.isStatic(var9.getModifiers())
                            && var9.getParameterCount() == 4
                            && var9.getParameterTypes()[0].isInstance(var0)
                            && var9.getParameterTypes()[1].isInstance(var4)
                            && (var9.getParameterTypes()[3] == float.class
                                    || var9.getParameterTypes()[3] == Float.class)) {
                        Object var10 = var9.getParameterTypes()[2].getField("DEFAULT").get(null);
                        var9.invoke(null, var0, var4, var10, var2);
                        LOGGER.debug(
                                "Started {} emote with offset {} ticks from {}",
                                new Object[] {var3 ? "remote" : "local", var2, var1.getFileName()});
                        return true;
                    }
                }
            }

            for (Method var15 : var5.getMethods()) {
                if (var15.getName().equals("play")
                        && Modifier.isStatic(var15.getModifiers())
                        && var15.getParameterCount() == 2
                        && var15.getParameterTypes()[0].isInstance(var0)
                        && var15.getParameterTypes()[1].isInstance(var4)) {
                    var15.invoke(null, var0, var4);
                    LOGGER.debug(
                            "Started {} emote from {}",
                            var3 ? "remote" : "local",
                            var1.getFileName());
                    return true;
                }
            }

            LOGGER.warn("Rain Emote Renderer has no compatible play method");
        } catch (Throwable var11) {
            LOGGER.warn(
                    "Could not start {} emote {}",
                    new Object[] {var3 ? "remote" : "local", var1.getFileName(), var11});
        }

        return false;
    }

    public static boolean play(Path var0) {
        MinecraftClient var1 = MinecraftClient.getInstance();
        if (var0 != null && var1.player != null && Files.isRegularFile(var0, new LinkOption[0])) {
            boolean var2 = playOnAvatar(var1.player, var0, 0.0F, false);
            if (var2) {
                emoteActive = true;
                activeAvatar = var1.player;
                startedAtNanos = System.nanoTime();
            }

            return var2;
        } else {
            return false;
        }
    }

    public static boolean isRendererAvailable() {
        try {
            Class.forName(
                    "dev.rain.emotes.api.RainEmoteRenderer",
                    false,
                    EmotePlayer.class.getClassLoader());
            return true;
        } catch (Throwable var1) {
            return false;
        }
    }

    private EmotePlayer() {}

    public static boolean playRemote(Object var0, Path var1, float var2) {
        return var0 != null && var1 != null && Files.isRegularFile(var1, new LinkOption[0])
                ? playOnAvatar(var0, var1, Math.max(0.0F, var2), true)
                : false;
    }

    private static void stopAvatar(Object var0, boolean var1) {
        if (var0 != null) {
            try {
                Class var2 = Class.forName("dev.rain.emotes.api.RainEmoteRenderer");

                for (Method var6 : var2.getMethods()) {
                    if (var6.getName().equals("stop")
                            && Modifier.isStatic(var6.getModifiers())
                            && var6.getParameterCount() == 1
                            && var6.getParameterTypes()[0].isInstance(var0)) {
                        var6.invoke(null, var0);
                        LOGGER.debug("Stopped {} emote", var1 ? "local" : "remote");
                        break;
                    }
                }
            } catch (Throwable var7) {
                LOGGER.warn("Could not stop {} emote", var1 ? "local" : "remote", var7);
            }
        }
    }

    public static void tick(MinecraftClient var0) {
        if (emoteActive
                && (var0.player != activeAvatar
                        || var0.world == null
                        || System.nanoTime() - startedAtNanos >= 15000000000L)) {
            stop();
            EmoteSyncService.onLocalEmoteStopped();
        }
    }

    private static Object animationFor(Path var0) throws Exception {
        Path var1 = var0.toAbsolutePath().normalize();
        EmotePlayerFileStamp var2 = EmotePlayerFileStamp.read(var1);
        EmotePlayerCachedAnimation var3 = (EmotePlayerCachedAnimation) CACHE.get(var1);
        if (var3 != null && var3.stamp().equals(var2)) {
            return var3.animation();
        } else {
            Class var4 = Class.forName("dev.rain.emotes.api.RainEmoteRenderer");
            Method var5 = var4.getMethod("load", Path.class);
            if (var5.invoke(null, var1) instanceof Map var7 && !var7.isEmpty()) {
                Object var8 = var7.values().iterator().next();
                CACHE.put(var1, new EmotePlayerCachedAnimation(var2, var8));
                return var8;
            } else {
                LOGGER.warn("No playable animation found in {}", var0.getFileName());
                return null;
            }
        }
    }

    public static void stopRemote(Object var0) {
        stopAvatar(var0, false);
    }

    static {
        LOGGER = LoggerFactory.getLogger("Rain Emote Playback");
        CACHE = new LinkedHashMap();
    }
}

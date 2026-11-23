package kotakbaz.rain.social.translation;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;

public final class ChatTranslationService {
    private static final Map<String, String> TRANSLATION_CACHE;
    private static final Map<String, CompletableFuture<String>> PENDING_TRANSLATIONS;
    private static final int MAX_CACHE_SIZE = 256;
    private static final int MAX_TEXT_LENGTH = 2000;
    private static final ExecutorService TRANSLATION_EXECUTOR;
    private static final String FAILED_TRANSLATION = "";
    private static final HttpClient HTTP_CLIENT;
    private static final Duration REQUEST_TIMEOUT;

    private static void cache(String var0, String var1) {
        if (TRANSLATION_CACHE.size() >= 256) {
            TRANSLATION_CACHE.clear();
        }

        TRANSLATION_CACHE.put(var0, var1);
    }

    private static CompletableFuture<String> requestTranslationAsync(
            String var0, String var1, String var2, String var3) {
        CompletableFuture var4 = (CompletableFuture) PENDING_TRANSLATIONS.get(var0);
        if (var4 != null) {
            return var4;
        }

        CompletableFuture var5 = new CompletableFuture();
        CompletableFuture var6 = (CompletableFuture) PENDING_TRANSLATIONS.putIfAbsent(var0, var5);
        if (var6 != null) {
            return var6;
        }

        TRANSLATION_EXECUTOR.execute(
                () -> {
                    try {
                        String var5x = requestTranslation(var1, var2, var3);
                        String var6x = var5x == null ? "" : var5x;
                        cache(var0, var6x);
                        var5.complete(var6x);
                    } catch (Exception var10) {
                        var5.complete("");
                    } finally {
                        PENDING_TRANSLATIONS.remove(var0, var5);
                    }
                });
        return var5;
    }

    private static String normalize(String var0) {
        if (var0 == null) {
            return "";
        }

        String var1 = var0.trim();
        return var1.length() > 2000 ? var1.substring(0, 2000) : var1;
    }

    public static String getCachedOrRequest(String var0, String var1, String var2) {
        String var3 = normalize(var0);
        if (var3.isEmpty()) {
            return "";
        }

        String var4 = cacheKey(var3, var1, var2);
        String var5 = (String) TRANSLATION_CACHE.get(var4);
        if (var5 != null) {
            return var5;
        }

        requestTranslationAsync(var4, var3, var1, var2);
        return null;
    }

    private static String requestTranslation(String var0, String var1, String var2) {
        try {
            String var3 =
                    URLEncoder.encode(var1, StandardCharsets.UTF_8)
                            + URLEncoder.encode(var2, StandardCharsets.UTF_8)
                            + URLEncoder.encode(var0, StandardCharsets.UTF_8);
            HttpRequest var4 =
                    HttpRequest.newBuilder(URI.create(var3))
                            .timeout(REQUEST_TIMEOUT)
                            .header("User-Agent", "RainVisuals ChatTranslator")
                            .GET()
                            .build();
            HttpResponse var5 =
                    HTTP_CLIENT.send(var4, BodyHandlers.ofString(StandardCharsets.UTF_8));
            if (var5.statusCode() != 200) {
                return null;
            }

            JsonArray var6 = JsonParser.parseString((String) var5.body()).getAsJsonArray();
            JsonArray var7 = var6.get(0).getAsJsonArray();
            StringBuilder var8 = new StringBuilder();

            for (JsonElement var10 : var7) {
                JsonArray var11 = var10.getAsJsonArray();
                if (!var11.isEmpty() && !var11.get(0).isJsonNull()) {
                    var8.append(var11.get(0).getAsString());
                }
            }

            String var13 = var8.toString().trim();
            return var13.isEmpty() ? null : var13;
        } catch (Exception var12) {
            return null;
        }
    }

    private ChatTranslationService() {}

    private static String cacheKey(String var0, String var1, String var2) {
        return var1 + var2 + var0;
    }

    public static void translateAsync(
            String var0, String var1, String var2, Consumer<String> var3) {
        String var4 = normalize(var0);
        if (var4.isEmpty()) {
            var3.accept(var0);
        } else {
            String var5 = cacheKey(var4, var1, var2);
            String var6 = (String) TRANSLATION_CACHE.get(var5);
            if (var6 != null) {
                var3.accept(var6.isEmpty() ? var0 : var6);
            } else {
                requestTranslationAsync(var5, var4, var1, var2)
                        .thenAccept(var2x -> var3.accept(var2x.isBlank() ? var0 : var2x));
            }
        }
    }

    static {
        REQUEST_TIMEOUT = Duration.ofSeconds(8L);
        HTTP_CLIENT =
                HttpClient.newBuilder()
                        .connectTimeout(ChatTranslationService.REQUEST_TIMEOUT)
                        .build();
        TRANSLATION_EXECUTOR =
                Executors.newSingleThreadExecutor(
                        var0 -> {
                            Thread var1 = new Thread(var0, "Rain-ChatTranslator");
                            var1.setDaemon(true);
                            return var1;
                        });
        TRANSLATION_CACHE = new ConcurrentHashMap();
        PENDING_TRANSLATIONS = new ConcurrentHashMap();
    }
}

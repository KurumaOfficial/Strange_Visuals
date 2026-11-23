package kotakbaz.rain.account;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.yggdrasil.ProfileResult;

import kotakbaz.rain.compat.InlineResult;
import kotakbaz.rain.friend.FriendManager;
import kotakbaz.rain.friend.FriendManagerFriendEntry;
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

import net.minecraft.client.util.DefaultSkinHelper;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.util.AssetInfo.TextureAsset;
import net.minecraft.util.Identifier;

import org.jetbrains.annotations.NotNull;

import java.io.Closeable;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentHashMap.KeySetView;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

public final class PlayerSkinCache {
    private static final ExecutorService skinExecutor;
    private static final KeySetView<String, Boolean> loadingSkins;
    private static final KeySetView<String, Boolean> failedSkins;
    @NotNull public static final PlayerSkinCache INSTANCE;
    @NotNull private static final Identifier fallbackTexture;
    @NotNull private static final AtomicInteger skinThreadCounter;
    @NotNull private static final ConcurrentHashMap<String, UUID> uuidCache;

    @NotNull
    public final Identifier resolveTexture(@NotNull String var1) {
        Intrinsics.checkNotNullParameter(var1, "name");
        FriendManagerFriendEntry var10000 = FriendManager.INSTANCE.getFriend(var1);
        if (var10000 != null) {
            FriendManagerFriendEntry var2 = var10000;
            boolean var3 = false;
            Identifier var4 = this.resolveTexture(var2);
            if (var4 != null) {
                return var4;
            }
        }

        return fallbackTexture;
    }

    private final UUID offlineUUID(String var1) {
        String var3 = var1 + "";
        Charset var10000 = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(StandardCharsets.UTF_8, "UTF_8");
        byte[] var4 = var3.getBytes(var10000);
        Intrinsics.checkNotNullExpressionValue(var4, "getBytes(...)");
        UUID var2 = UUID.nameUUIDFromBytes(var4);
        Intrinsics.checkNotNullExpressionValue(var2, "nameUUIDFromBytes(...)");
        return var2;
    }

    private static final Unit loadSkin$lambda$0(
            SkinTextures var0,
            Identifier var1,
            FriendManagerFriendEntry var2,
            String var3,
            Optional var4,
            Throwable var5) {
        if (var5 != null) {
            var5.printStackTrace();
        }

        MinecraftAccess.getMc()
                .execute(
                        (Runnable)
                                () ->
                                        PlayerSkinCache.loadSkin$lambda$0$0(
                                                var4, var0, var5, var1, var2, var3));
        return Unit.INSTANCE;
    }

    @NotNull
    public final Identifier resolveTexture(@NotNull FriendManagerFriendEntry var1) {
        Intrinsics.checkNotNullParameter(var1, "friend");
        Identifier var10000 = var1.getSkinTexture();
        if (var10000 != null) {
            Identifier var2 = var10000;
            boolean var3 = false;
            return var2;
        } else {
            this.requestSkin(var1);
            return fallbackTexture;
        }
    }

    private static final Thread skinExecutor$lambda$0(Runnable var0) {
        Thread var1 = new Thread(var0, skinThreadCounter.incrementAndGet() + "");
        Thread var2 = var1;
        boolean var3 = false;
        var2.setDaemon(true);
        return var1;
    }

    @NotNull
    public final UUID resolveUUID(@NotNull String var1) {
        Intrinsics.checkNotNullParameter(var1, "name");
        String var2 = this.normalize(var1);
        ConcurrentMap var3 = (ConcurrentMap) uuidCache;
        String var4 = var2;
        boolean var5 = false;
        Object var10000 = var3.get(var4);
        if (var10000 == null) {
            boolean var6 = false;
            PlayerSkinCache var7 = INSTANCE;

            Object var8;
            try {
                var8 = var7;
                boolean var9 = false;
                var8 =
                        InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                var7.fetchOnlineUUID(var1));
            } catch (Throwable var13) {
                var8 =
                        InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                ResultKt.createFailure(var13));
            }

            Object var14 = var8;
            Throwable var19 =
                    InlineResult.exceptionOrNull_impl /* $VF was: exceptionOrNull-impl */(var14);
            if (var19 != null) {
                Throwable var17 = var19;
                Throwable var18 = var17;
                boolean var10 = false;
                var18.printStackTrace();
            }

            var14 = var14;
            UUID var20 =
                    (UUID)
                            (InlineResult.isFailure_impl /* $VF was: isFailure-impl */(var14)
                                    ? null
                                    : var14);
            if (var20 == null) {
                var20 = INSTANCE.offlineUUID(var1);
            }

            UUID var11 = var20;
            boolean var12 = false;
            var10000 = var3.putIfAbsent(var4, var11);
            if (var10000 == null) {
                var10000 = var11;
            }
        }

        Intrinsics.checkNotNullExpressionValue(var10000, "getOrPut(...)");
        return (UUID) var10000;
    }

    private static final void requestSkin$lambda$0(FriendManagerFriendEntry var0, String var1) {
        INSTANCE.loadSkin(var0, var1);
    }

    private static final void loadSkin$lambda$0$0(
            Optional var0,
            SkinTextures var1,
            Throwable var2,
            Identifier var3,
            FriendManagerFriendEntry var4,
            String var5) {
        try {
            Identifier var11;
            label46:
            {
                if (var0 != null) {
                    SkinTextures var10000 = (SkinTextures) var0.orElse(var1);
                    if (var10000 != null) {
                        TextureAsset var10 = var10000.body();
                        if (var10 != null) {
                            var11 = ((net.minecraft.util.AssetInfo) var10).id();
                            break label46;
                        }
                    }
                }

                var11 = null;
            }

            Identifier var6 = var11;
            if (var2 == null && var6 != null && !Intrinsics.areEqual(var6, var3)) {
                var4.setSkinTexture(var6);
            } else {
                failedSkins.add(var5);
            }
        } finally {
            loadingSkins.remove(var5);
        }
    }

    public final void clearAll() {
        loadingSkins.clear();
        failedSkins.clear();
        Iterable var1 = (Iterable) FriendManager.INSTANCE.getFriends();
        boolean var2 = false;

        for (Object var4 : var1) {
            String var5 = (String) var4;
            boolean var6 = false;
            FriendManagerFriendEntry var10000 = FriendManager.INSTANCE.getFriend(var5);
            if (var10000 != null) {
                var10000.setSkinTexture(null);
            }
        }
    }

    private final UUID fetchOnlineUUID(String var1)
            throws java.io.IOException, java.net.URISyntaxException {
        java.util.UUID var25;

        String var2 = URLEncoder.encode(var1, StandardCharsets.UTF_8);
        URLConnection var4 =
                new URI("https://api.mojang.com/users/profiles/minecraft/" + var2)
                        .toURL()
                        .openConnection();
        Intrinsics.checkNotNull(
                var4, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection var3 = (HttpURLConnection) var4;

        try {
            var3.setConnectTimeout(5000);
            var3.setReadTimeout(5000);
            var3.setRequestProperty("Accept", "application/json");
            int var23 = var3.getResponseCode();
            if (200 <= var23 ? var23 >= 300 : true) {
                return null;
            }

            var var24 =
                    (InputStreamReader & Closeable)
                            (new InputStreamReader(var3.getInputStream(), StandardCharsets.UTF_8));
            Throwable var5 = null;

            UUID var26;
            try {
                label110:
                {
                    InputStreamReader var6 = (InputStreamReader) var24;
                    boolean var7 = false;
                    JsonObject var8 =
                            (JsonObject) new Gson().fromJson((Reader) var6, JsonObject.class);
                    if (var8 != null) {
                        JsonElement var9 = var8.get("id");
                        if (var9 != null) {
                            String var10 = var9.getAsString();
                            if (var10 != null) {
                                String var11 = var10;
                                CharSequence var27 = (CharSequence) var11;
                                Regex var28 =
                                        new Regex("(\\w{8})(\\w{4})(\\w{4})(\\w{4})(\\w{12})");
                                var10 = "$1-$2-$3-$4-$5";
                                var26 = UUID.fromString(var28.replaceFirst(var27, var10));
                                break label110;
                            }
                        }
                    }

                    return null;
                }
            } catch (Throwable var20) {
                var5 = var20;
                throw var20;
            } finally {
                CloseableKt.closeFinally(var24, var5);
            }

            var25 = var26;
        } finally {
            var3.disconnect();
        }

        return var25;
    }

    // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control
    // flow.

    private final void loadSkin(FriendManagerFriendEntry var1, String var2) {
        String var3 = var1.getName();
        boolean var4 = false;
        boolean var12 = false /* VF: Semaphore variable */;

        try {
            SkinTextures var6;
            Identifier var7;
            GameProfile var20;
            label54:
            {
                var12 = true;
                UUID var5 = this.resolveUUID(var3);
                SkinTextures var10000 = DefaultSkinHelper.getSkinTextures(var5);
                Intrinsics.checkNotNullExpressionValue(var10000, "get(...)");
                var6 = var10000;
                Identifier var18 = ((net.minecraft.util.AssetInfo) var6.body()).id();
                Intrinsics.checkNotNullExpressionValue(var18, "id(...)");
                var7 = var18;
                ProfileResult var19 =
                        MinecraftAccess.getMc()
                                .getApiServices()
                                .sessionService()
                                .fetchProfile(var5, true);
                if (var19 != null) {
                    var20 = var19.profile();
                    if (var20 != null) {
                        break label54;
                    }
                }

                var20 = new GameProfile(var5, var3);
            }

            GameProfile var8 = var20;
            CompletableFuture var21 =
                    MinecraftAccess.getMc().getSkinProvider().fetchSkinTextures(var8);
            Intrinsics.checkNotNullExpressionValue(var21, "get(...)");
            CompletableFuture var9 = var21;
            var4 = true;
            Function2<Optional, Throwable, Unit> rain$onSkinComplete =
                    (Optional rain$skin, Throwable rain$failure) ->
                            PlayerSkinCache.loadSkin$lambda$0(
                                    var6, var7, var1, var2, rain$skin, rain$failure);
            var9.whenComplete(
                    (java.util.function.BiConsumer<Object, Object>)
                            (Object rain$result, Object rain$error) ->
                                    PlayerSkinCache.loadSkin$lambda$1(
                                            rain$onSkinComplete, rain$result, rain$error));
            var12 = false;
            return;
        } catch (Exception var13) {
            var13.printStackTrace();
            failedSkins.add(var2);
            var12 = false;
        } finally {
            if (var12) {
                if (!var4) {
                    loadingSkins.remove(var2);
                }
            }
        }

        if (!var4) {
            loadingSkins.remove(var2);
        }
    }

    public final void clear(@NotNull FriendManagerFriendEntry var1) {
        Intrinsics.checkNotNullParameter(var1, "friend");
        String var2 = this.normalize(var1.getName());
        loadingSkins.remove(var2);
        failedSkins.remove(var2);
        var1.setSkinTexture(null);
    }

    private static final void loadSkin$lambda$1(Function2 var0, Object var1, Object var2) {
        var0.invoke(var1, var2);
    }

    private PlayerSkinCache() {}

    public final void requestSkin(@NotNull FriendManagerFriendEntry var1) {
        Intrinsics.checkNotNullParameter(var1, "friend");
        String var2 = this.normalize(var1.getName());
        if (var1.getSkinTexture() == null) {
            if (!failedSkins.contains(var2)) {
                if (loadingSkins.add(var2)) {
                    skinExecutor.execute(
                            (Runnable) () -> PlayerSkinCache.requestSkin$lambda$0(var1, var2));
                }
            }
        }
    }

    private final String normalize(String var1) {
        String var2 = var1;
        Locale var10000 = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
        String var3 = var2.toLowerCase(var10000);
        Intrinsics.checkNotNullExpressionValue(var3, "toLowerCase(...)");
        return var3;
    }

    static {
        Identifier var10000 = DefaultSkinHelper.getTexture();
        Intrinsics.checkNotNullExpressionValue(var10000, "getDefaultTexture(...)");
        INSTANCE = new PlayerSkinCache();
        fallbackTexture = var10000;
        skinThreadCounter = new AtomicInteger();
        skinExecutor = Executors.newFixedThreadPool(2, PlayerSkinCache::skinExecutor$lambda$0);
        loadingSkins = ConcurrentHashMap.newKeySet();
        failedSkins = ConcurrentHashMap.newKeySet();
        uuidCache = new ConcurrentHashMap();
    }
}

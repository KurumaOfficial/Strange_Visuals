package kotakbaz.rain.social.cloud;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import kotakbaz.rain.account.ProfileBridge;
import kotakbaz.rain.compat.InlineResult;
import kotakbaz.rain.compat.KotlinDefaults;
import kotakbaz.rain.config.ConfigManager;
import kotakbaz.rain.social.auth.SignedRequests;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.Closeable;
import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpHeaders;
import java.net.http.HttpRequest;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.OptionalLong;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicLong;

public final class CloudConfigService {
    private static final int MAX_SINGLE_RESPONSE_BYTES = 524288;
    private static final Logger logger;
    @NotNull public static final CloudConfigService INSTANCE;
    private static final int MAX_LIBRARY_RESPONSE_BYTES = 29360128;
    private static final int MAX_OWNED_CONFIGS = 10;
    private static final int MAX_SHARE_REQUEST_BYTES = 262144;
    @NotNull private static final Regex usernameRegex;
    private static final int MAX_RECEIVED_CONFIGS = 100;
    private static final int MAX_CLOUD_PAYLOAD_BYTES = 196608;
    @NotNull private static final AtomicLong operationSequence;
    private static final HttpClient httpClient;
    @NotNull private static final Regex cloudIdRegex;
    @NotNull private static final Regex cloudKeyRegex;

    @NotNull
    public final CompletableFuture<OwnedCloudConfig> saveOwned(@NotNull String var1) {
        Intrinsics.checkNotNullParameter(var1, "configName");
        return this.saveOrShare(var1, 0, 1);
    }

    private static final Unit removeReceived$lambda$2(Function1 var0, Object var1) {
        return (Unit) var0.invoke(var1);
    }

    private final OwnedCloudConfig parseCloudConfig(JsonObject var1) {
        boolean var81;

        CloudConfigService var2 = this;

        Object var3;
        try {
            var3 = var2;
            boolean var4 = false;
            String var5 = var1.get("id").getAsString();
            String var6 = var1.get("ownerName").getAsString();
            String var7 = var1.get("name").getAsString();
            String var8 = var1.get("author").getAsString();
            String var9 = var1.get("contentHash").getAsString();
            JsonObject var10 = var1.getAsJsonObject("payload");
            int var11 = var1.get("revision").getAsInt();
            boolean var12 = var1.get("revoked").getAsBoolean();
            JsonArray var13 = var1.getAsJsonArray("keys");
            Regex var10000 = cloudIdRegex;
            Intrinsics.checkNotNull(var5);
            if (!var10000.matches((CharSequence) var5)) {
                String var63 = "Failed requirement.";
                throw new IllegalArgumentException(var63.toString());
            }

            Intrinsics.checkNotNull(var6);
            if (!usernameRegex.matches((CharSequence) var6)) {
                String var62 = "Failed requirement.";
                throw new IllegalArgumentException(var62.toString());
            }

            Intrinsics.checkNotNull(var7);
            if (StringsKt.isBlank((CharSequence) var7) || var7.length() > 64) {
                String var61 = "Failed requirement.";
                throw new IllegalArgumentException(var61.toString());
            }

            Intrinsics.checkNotNull(var8);
            if (StringsKt.isBlank((CharSequence) var8) || var8.length() > 64) {
                String var60 = "Failed requirement.";
                throw new IllegalArgumentException(var60.toString());
            }

            if (var11 < 1) {
                String var59 = "Failed requirement.";
                throw new IllegalArgumentException(var59.toString());
            }

            if (var13.size() > 100) {
                String var58 = "Failed requirement.";
                throw new IllegalArgumentException(var58.toString());
            }

            ConfigManager var76 = ConfigManager.INSTANCE;
            Intrinsics.checkNotNull(var10);
            Intrinsics.checkNotNull(var9);
            if (!var76.verifyCloudPayloadHash(var10, var9)) {
                String var57 = "Failed requirement.";
                throw new IllegalArgumentException(var57.toString());
            }

            Intrinsics.checkNotNull(var13);
            Iterable var15 = (Iterable) var13;
            boolean var16 = var12;
            int var17 = var11;
            JsonObject var18 = var10;
            String var19 = var9;
            String var20 = var8;
            String var21 = var7;
            String var22 = var6;
            String var23 = var5;
            boolean var14 = false;
            Iterable var24 = var15;
            Collection var25 =
                    (Collection) (new ArrayList(CollectionsKt.collectionSizeOrDefault(var15, 10)));
            boolean var26 = false;

            for (Object var28 : var24) {
                Collection var30;
                JsonObject var32;
                String var33;
                String var34;
                Integer var77;
                Integer var78;
                label150:
                {
                    JsonElement var29 = (JsonElement) var28;
                    var30 = var25;
                    boolean var31 = false;
                    var32 = var29.getAsJsonObject();
                    var33 = var32.get("id").getAsString();
                    var34 = var32.get("key").getAsString();
                    JsonElement var35 = var32.get("maxActivations");
                    if (var35 != null) {
                        JsonElement var36 = var35;
                        JsonElement var37 = var36;
                        boolean var38 = false;
                        JsonElement var39 = !var37.isJsonNull() ? var36 : null;
                        if (var39 != null) {
                            var77 = var39.getAsInt();
                            break label150;
                        }
                    }

                    var77 = null;
                }

                Integer var40;
                int var65;
                label143:
                {
                    var40 = var77;
                    var65 = var32.get("usedActivations").getAsInt();
                    JsonElement var66 = var32.get("remainingActivations");
                    if (var66 != null) {
                        JsonElement var74 = var66;
                        JsonElement var41 = var74;
                        boolean var42 = false;
                        JsonElement var68 = !var41.isJsonNull() ? var74 : null;
                        if (var68 != null) {
                            var78 = var68.getAsInt();
                            break label143;
                        }
                    }

                    var78 = null;
                }

                Integer var75 = var78;
                var10000 = cloudIdRegex;
                Intrinsics.checkNotNull(var33);
                if (!var10000.matches((CharSequence) var33)) {
                    String var73 = "Failed requirement.";
                    throw new IllegalArgumentException(var73.toString());
                }

                var10000 = cloudKeyRegex;
                Intrinsics.checkNotNull(var34);
                if (!var10000.matches((CharSequence) var34)) {
                    String var72 = "Failed requirement.";
                    throw new IllegalArgumentException(var72.toString());
                }

                label133:
                {
                    if (var40 != null) {
                        int var67 = var40;
                        if (1 <= var67 ? var67 >= 1001 : true) {
                            var81 = false;
                            break label133;
                        }
                    }

                    var81 = true;
                }

                if (!var81) {
                    String var71 = "Failed requirement.";
                    throw new IllegalArgumentException(var71.toString());
                }

                if (var65 < 0) {
                    String var70 = "Failed requirement.";
                    throw new IllegalArgumentException(var70.toString());
                }

                if (var75 != null && var75 < 0) {
                    String var69 = "Failed requirement.";
                    throw new IllegalArgumentException(var69.toString());
                }

                var30.add(
                        new CloudShareKey(
                                var33,
                                var34,
                                var40,
                                var65,
                                var75,
                                var32.get("revoked").getAsBoolean()));
            }

            List var64 = (List) var25;
            List var43 = var64;
            boolean var44 = var16;
            int var45 = var17;
            JsonObject var46 = var18;
            String var47 = var19;
            String var48 = var20;
            String var49 = var21;
            String var50 = var22;
            String var51 = var23;
            var3 =
                    InlineResult.constructor_impl /* $VF was: constructor-impl */(
                            new OwnedCloudConfig(
                                    var51, var50, var49, var48, var47, var46, var45, var44, var43));
        } catch (Throwable var52) {
            var3 =
                    InlineResult.constructor_impl /* $VF was: constructor-impl */(
                            ResultKt.createFailure(var52));
        }

        Object var53 = var3;
        Throwable var82 =
                InlineResult.exceptionOrNull_impl /* $VF was: exceptionOrNull-impl */(var53);
        if (var82 == null) {
            return (OwnedCloudConfig) var53;
        }

        Throwable cloudFailure = var82;
        boolean var56 = false;
        throw new CloudConfigException(
                "invalid_server_response", cloudFailure, null, null, 12, null);
    }

    private static final Unit removeReceived$lambda$1(JsonObject var0) {
        return Unit.INSTANCE;
    }

    private static final ReceivedCloudConfig redeem$lambda$1(JsonObject var0) {
        CloudConfigService var10000 = INSTANCE;
        JsonObject var10001 = var0.getAsJsonObject("config");
        Intrinsics.checkNotNullExpressionValue(var10001, "getAsJsonObject(...)");
        return var10000.parseRedeemedCloudConfig(var10001);
    }

    private final CompletableFuture<OwnedCloudConfig> saveOrShare(
            String var1, int var2, Integer var3) {
        long var4 = operationSequence.incrementAndGet();
        String var6 = var2 == 0 ? "save" : "share";
        JsonObject var7 = ConfigManager.INSTANCE.exportCloudPayload(var1);
        if (var7 == null) {
            String var18 =
                    ConfigManager.INSTANCE.isImportedCloudConfig(var1)
                            ? "imported_cloud_config"
                            : "invalid_local_config";
            Logger var35 = logger;
            String var36 =
                    "Cloud config operation #{} rejected before HTTP: action={}, config='{}', reason={}";
            Object[] var19 = new Object[] {var4, var6, var1, var18};
            var35.error(var36, var19);
            return this.failedFuture(
                    (Throwable) (new CloudConfigException(var18, null, null, null, 14, null)));
        }

        String cloudPayloadText = var7.toString();
        Intrinsics.checkNotNullExpressionValue(cloudPayloadText, "toString(...)");
        String var8 = cloudPayloadText;
        Charset var27 = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(StandardCharsets.UTF_8, "UTF_8");
        byte[] var28 = var8.getBytes(var27);
        Intrinsics.checkNotNullExpressionValue(var28, "getBytes(...)");
        if (var28.length > 196608) {
            return this.failedFuture(
                    (Throwable)
                            (new CloudConfigException(
                                    "config_too_large", null, null, null, 14, null)));
        }

        CloudConfigOrigin var10000;
        label54:
        {
            var8 = ConfigManager.INSTANCE.getCloudDisplayName(var1);
            CloudConfigOrigin var11 = ConfigManager.INSTANCE.getCloudOrigin(var1);
            if (var11 != null) {
                CloudConfigOrigin var13 = var11;
                CloudConfigOrigin var14 = var13;
                boolean var15 = false;
                CloudConfigOrigin var12 = var14.getOwned() ? var13 : null;
                if (var12 != null) {
                    var10000 = var12;
                    break label54;
                }
            }

            var10000 = ConfigManager.INSTANCE.findOwnedCloudOriginByName(var8);
        }

        CloudConfigOrigin var10 = var10000;
        String var9 = var10 != null ? var10.getConfigId() : null;
        Logger var30 = logger;
        String var10001 =
                "Cloud config operation #{} started: action={}, config='{}', owner='{}', uid={}, existingConfigId={}";
        Object[] var20 =
                new Object[] {
                    var4, var6, var1, ProfileBridge.getUsername(), ProfileBridge.getUid(), null
                };
        String var10004 = var9;
        if (var9 == null) {
            var10004 = "new";
        }

        var20[5] = var10004;
        var30.info(var10001, var20);
        JsonObject var23 = new JsonObject();
        JsonObject var24 = var23;
        boolean var25 = false;
        var24.addProperty("ownerUid", (Number) ProfileBridge.getUid());
        var24.addProperty("ownerName", ProfileBridge.getUsername());
        if (var9 != null) {
            String var26 = var9;
            boolean var16 = false;
            var24.addProperty("configId", var26);
        }

        var24.addProperty("name", var8);
        var24.addProperty("author", ConfigManager.INSTANCE.getAuthor(var1));
        var24.add("payload", (JsonElement) var7);
        var24.addProperty("payloadHash", ConfigManager.INSTANCE.hashCloudPayload(var7));
        var24.addProperty("keyCount", (Number) var2);
        if (var3 == null) {
            var24.add("maxActivations", null);
        } else {
            var24.addProperty("maxActivations", (Number) var3);
        }

        String var31 = var23.toString();
        Intrinsics.checkNotNullExpressionValue(var31, "toString(...)");
        String var21 = var31;
        String var22 = var21;
        Charset var32 = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(StandardCharsets.UTF_8, "UTF_8");
        byte[] var33 = var22.getBytes(var32);
        Intrinsics.checkNotNullExpressionValue(var33, "getBytes(...)");
        if (var33.length > 262144) {
            return this.failedFuture(
                    (Throwable)
                            (new CloudConfigException(
                                    "config_too_large", null, null, null, 14, null)));
        }

        CompletableFuture var34 =
                this.post("/v1/cloud/configs/share", var21, 524288)
                        .thenApply(
                                rain$cloud$saveApply(
                                        (Function1<JsonObject, OwnedCloudConfig>)
                                                (rain$cloudValue) ->
                                                        CloudConfigService.saveOrShare$lambda$2(
                                                                rain$cloudValue)))
                        .whenComplete(
                                rain$cloud$saveComplete(
                                        (Function2<OwnedCloudConfig, Throwable, Unit>)
                                                (rain$cloudValue, rain$cloudError) ->
                                                        CloudConfigService.saveOrShare$lambda$4(
                                                                var4,
                                                                var6,
                                                                var1,
                                                                rain$cloudValue,
                                                                rain$cloudError)));
        Intrinsics.checkNotNullExpressionValue(var34, "whenComplete(...)");
        return var34;
    }

    private static final CloudConfigLibrary listLibrary$lambda$0(JsonObject var0) {
        JsonArray var10000 = var0.getAsJsonArray("configs");
        if (var10000 == null) {
            throw new CloudConfigException("invalid_server_response", null, null, null, 14, null);
        }

        JsonArray var1 = var10000;
        JsonArray var2 = var0.getAsJsonArray("receivedConfigs");
        if (var1.size() <= 10 && (var2 != null ? var2.size() : 0) <= 100) {
            Iterable var3 = (Iterable) var1;
            boolean var4 = false;
            Iterable var5 = var3;
            Collection var6 =
                    (Collection) (new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10)));
            boolean var7 = false;

            for (Object var9 : var5) {
                JsonElement var10 = (JsonElement) var9;
                Collection var12 = var6;
                boolean var11 = false;
                CloudConfigService var29 = INSTANCE;
                JsonObject var10001 = var10.getAsJsonObject();
                Intrinsics.checkNotNullExpressionValue(var10001, "getAsJsonObject(...)");
                var12.add(var29.parseCloudConfig(var10001));
            }

            List var30 = (List) var6;
            boolean var32 = var0.has("receivedConfigs");
            List var10002;
            if (var2 != null) {
                var3 = (Iterable) var2;
                boolean var13 = var32;
                List var27 = var30;
                var4 = false;
                var5 = var3;
                var6 =
                        (Collection)
                                (new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10)));
                var7 = false;

                for (Object var24 : var5) {
                    JsonElement var25 = (JsonElement) var24;
                    Collection var14 = var6;
                    boolean var26 = false;
                    CloudConfigService var31 = INSTANCE;
                    JsonObject var33 = var25.getAsJsonObject();
                    Intrinsics.checkNotNullExpressionValue(var33, "getAsJsonObject(...)");
                    var14.add(var31.parseRedeemedCloudConfig(var33));
                }

                List var28 = (List) var6;
                var30 = var27;
                var32 = var13;
                var10002 = var28;
            } else {
                var10002 = null;
            }

            if (var10002 == null) {
                var10002 = CollectionsKt.emptyList();
            }

            List var15 = var10002;
            boolean var16 = var32;
            List var17 = var30;
            return new CloudConfigLibrary(var17, var16, var15);
        } else {
            throw new CloudConfigException("invalid_server_response", null, null, null, 14, null);
        }
    }

    private static final CloudConfigLibrary listLibrary$lambda$1(Function1 var0, Object var1) {
        return (CloudConfigLibrary) var0.invoke(var1);
    }

    private static final Unit saveOrShare$lambda$4(
            long var0, String var2, String var3, OwnedCloudConfig var4, Throwable var5) {
        if (var5 == null) {
            Logger var10000 = logger;
            String var10001 =
                    "Cloud config operation #{} completed: action={}, config='{}', cloudConfigId={}, revision={}";
            Object[] var6 = new Object[] {var0, var2, var3, var4.getId(), var4.getRevision()};
            var10000.info(var10001, var6);
        } else {
            CloudConfigException var7;
            Object[] var8;
            Throwable var9;
            Logger var10;
            String var11;
            String var10004;
            label40:
            {
                var9 = INSTANCE.unwrapCompletionError(var5);
                var7 = var9 instanceof CloudConfigException ? (CloudConfigException) var9 : null;
                var10 = logger;
                var11 =
                        "Cloud config operation #{} failed: action={}, config='{}', reason={}, details={}, httpStatus={}, exception={}: {}";
                var8 = new Object[9];
                var8[0] = var0;
                var8[1] = var2;
                var8[2] = var3;
                if (var7 != null) {
                    var10004 = var7.getCode();
                    if (var10004 != null) {
                        break label40;
                    }
                }

                var10004 = "transport_or_client_error";
            }

            label35:
            {
                var8[3] = var10004;
                if (var7 != null) {
                    var10004 = var7.getDetails();
                    if (var10004 != null) {
                        break label35;
                    }
                }

                var10004 = "none";
            }

            label30:
            {
                var8[4] = var10004;
                if (var7 != null) {
                    Integer var13 = var7.getHttpStatus();
                    if (var13 != null) {
                        var10004 = String.valueOf(var13);
                        if (var10004 != null) {
                            break label30;
                        }
                    }
                }

                var10004 = "none";
            }

            var8[5] = var10004;
            var8[6] = var9.getClass().getName();
            var10004 = var9.getMessage();
            if (var10004 == null) {
                var10004 = "no message";
            }

            var8[7] = var10004;
            var8[8] = var9;
            var10.error(var11, var8);
        }

        return Unit.INSTANCE;
    }

    @NotNull
    public final CompletableFuture<List<OwnedCloudConfig>> listOwned() {
        CompletableFuture var10000 =
                this.listLibrary()
                        .thenApply(
                                rain$cloud$listOwned(
                                        (Function1)
                                                (Object) CloudConfigServiceOwnedAdapter.INSTANCE));
        Intrinsics.checkNotNullExpressionValue(var10000, "thenApply(...)");
        return var10000;
    }

    private static final OwnedCloudConfig saveOrShare$lambda$2(JsonObject var0) {
        CloudConfigService var10000 = INSTANCE;
        JsonObject var10001 = var0.getAsJsonObject("config");
        Intrinsics.checkNotNullExpressionValue(var10001, "getAsJsonObject(...)");
        return var10000.parseCloudConfig(var10001);
    }

    @NotNull
    public final CompletableFuture<Unit> revokeKey(@NotNull String var1) {
        Intrinsics.checkNotNullParameter(var1, "keyId");
        JsonObject var3 = new JsonObject();
        JsonObject var4 = var3;
        boolean var5 = false;
        var4.addProperty("keyId", var1);
        String var10000 = var3.toString();
        Intrinsics.checkNotNullExpressionValue(var10000, "toString(...)");
        String var2 = var10000;
        CompletableFuture var6 =
                this.post("/v1/cloud/keys/revoke", var2, 524288)
                        .thenApply(
                                rain$cloud$revokeKey(
                                        (Function1<JsonObject, Unit>)
                                                (rain$cloudValue) ->
                                                        CloudConfigService.revokeKey$lambda$1(
                                                                rain$cloudValue)));
        Intrinsics.checkNotNullExpressionValue(var6, "thenApply(...)");
        return var6;
    }

    private CloudConfigService() {}

    private final CompletableFuture<JsonObject> post(String var1, String var2, int var3) {
        URI var4 = URI.create(var1 + "");
        SignedRequests var10000 = SignedRequests.INSTANCE;
        Intrinsics.checkNotNull(var4);
        HttpRequest var5 =
                var10000.cloudSignedBuilder(var4, "POST", var2)
                        .timeout(Duration.ofSeconds(12L))
                        .header("Accept", "application/json")
                        .header("Content-Type", "application/json")
                        .POST(BodyPublishers.ofString(var2))
                        .build();
        Intrinsics.checkNotNull(var5);
        return this.send(var5, var3);
    }

    private static final List listOwned$lambda$0(Function1 var0, Object var1) {
        return (List) var0.invoke(var1);
    }

    @NotNull
    public final CompletableFuture<OwnedCloudConfig> createShare(
            @NotNull String var1, @Nullable Integer var2) {
        Intrinsics.checkNotNullParameter(var1, "configName");
        return this.saveOrShare(var1, 1, var2);
    }

    private static final JsonObject send$lambda$1(Function1 var0, Object var1) {
        return (JsonObject) var0.invoke(var1);
    }

    private final <T> CompletableFuture<T> failedFuture(Throwable var1) {
        CompletableFuture var2 = new CompletableFuture();
        CompletableFuture var3 = var2;
        boolean var4 = false;
        var3.completeExceptionally(var1);
        return var2;
    }

    private final ReceivedCloudConfig parseRedeemedCloudConfig(JsonObject var1) {
        CloudConfigService var2 = this;

        Object var3;
        try {
            var3 = var2;
            boolean var4 = false;
            String var5 = var1.get("configId").getAsString();
            String var6 = var1.get("name").getAsString();
            String var7 = var1.get("author").getAsString();
            String var8 = var1.get("ownerName").getAsString();
            String var9 = var1.get("contentHash").getAsString();
            JsonObject var10 = var1.getAsJsonObject("payload");
            Regex var10000 = cloudIdRegex;
            Intrinsics.checkNotNull(var5);
            if (!var10000.matches((CharSequence) var5)) {
                String var20 = "Failed requirement.";
                throw new IllegalArgumentException(var20.toString());
            }

            Intrinsics.checkNotNull(var6);
            if (StringsKt.isBlank((CharSequence) var6) || var6.length() > 64) {
                String var19 = "Failed requirement.";
                throw new IllegalArgumentException(var19.toString());
            }

            Intrinsics.checkNotNull(var7);
            if (StringsKt.isBlank((CharSequence) var7) || var7.length() > 64) {
                String var18 = "Failed requirement.";
                throw new IllegalArgumentException(var18.toString());
            }

            Intrinsics.checkNotNull(var8);
            if (!usernameRegex.matches((CharSequence) var8)) {
                String var17 = "Failed requirement.";
                throw new IllegalArgumentException(var17.toString());
            }

            ConfigManager var21 = ConfigManager.INSTANCE;
            Intrinsics.checkNotNull(var10);
            Intrinsics.checkNotNull(var9);
            if (!var21.verifyCloudPayloadHash(var10, var9)) {
                String var11 = "Failed requirement.";
                throw new IllegalArgumentException(var11.toString());
            }

            var3 =
                    InlineResult.constructor_impl /* $VF was: constructor-impl */(
                            new ReceivedCloudConfig(
                                    var5,
                                    var6,
                                    var7,
                                    var8,
                                    var9,
                                    var10,
                                    var1.get("alreadyActivated").getAsBoolean()));
        } catch (Throwable var12) {
            var3 =
                    InlineResult.constructor_impl /* $VF was: constructor-impl */(
                            ResultKt.createFailure(var12));
        }

        Object var13 = var3;
        Throwable var22 =
                InlineResult.exceptionOrNull_impl /* $VF was: exceptionOrNull-impl */(var13);
        if (var22 == null) {
            return (ReceivedCloudConfig) var13;
        }

        Throwable cloudFailure = var22;
        boolean var16 = false;
        throw new CloudConfigException(
                "invalid_server_response", cloudFailure, null, null, 12, null);
    }

    private static final Unit revokeConfig$lambda$1(JsonObject var0) {
        return Unit.INSTANCE;
    }

    private static final Unit revokeKey$lambda$1(JsonObject var0) {
        return Unit.INSTANCE;
    }

    private final Throwable unwrapCompletionError(Throwable var1) {
        Throwable var2 = var1;

        while ((var2 instanceof CompletionException || var2 instanceof ExecutionException)
                && var2.getCause() != null) {
            Throwable var10000 = var2.getCause();
            Intrinsics.checkNotNull(var10000);
            var2 = var10000;
        }

        return var2;
    }

    @NotNull
    public final CompletableFuture<CloudConfigLibrary> listLibrary() {
        URI var1 = URI.create("https://social.rainvisuals.pro/v1/cloud/configs");
        SignedRequests var10000 = SignedRequests.INSTANCE;
        Intrinsics.checkNotNull(var1);
        HttpRequest var2 =
                SignedRequests.cloudSignedBuilder$default(var10000, var1, "GET", null, 4, null)
                        .timeout(Duration.ofSeconds(10L))
                        .header("Accept", "application/json")
                        .GET()
                        .build();
        Intrinsics.checkNotNull(var2);
        CompletableFuture var3 =
                this.send(var2, 29360128)
                        .thenApply(
                                rain$cloud$listLibrary(
                                        (Function1<JsonObject, CloudConfigLibrary>)
                                                (rain$cloudValue) ->
                                                        CloudConfigService.listLibrary$lambda$0(
                                                                rain$cloudValue)));
        Intrinsics.checkNotNullExpressionValue(var3, "thenApply(...)");
        return var3;
    }

    private final CompletableFuture<JsonObject> send(HttpRequest var1, int var2) {
        CompletableFuture var10000 =
                httpClient
                        .sendAsync(var1, BodyHandlers.ofInputStream())
                        .thenApply(
                                rain$cloud$send(
                                        (Function1<HttpResponse, JsonObject>)
                                                (rain$cloudValue) ->
                                                        CloudConfigService.send$lambda$0(
                                                                var2, var1, rain$cloudValue)));
        Intrinsics.checkNotNullExpressionValue(var10000, "thenApply(...)");
        return var10000;
    }

    private final String readBoundedUtf8(InputStream var1, int var2) {
        byte[] var3 = rain$ioReadNBytes(var1, var2 + 1);
        if (var3.length > var2) {
            throw new CloudConfigException("server_response_too_large", null, null, null, 14, null);
        }

        Intrinsics.checkNotNull(var3);
        byte[] var4 = var3;
        Charset var10000 = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(StandardCharsets.UTF_8, "UTF_8");
        Charset var5 = var10000;
        return new String(var4, var5);
    }

    private static final JsonObject send$lambda$0(int var0, HttpRequest var1, HttpResponse var2) {
        OptionalLong var3 = var2.headers().firstValueAsLong("Content-Length");
        if (var3.isPresent() && var3.getAsLong() > var0) {
            rain$ioClose((InputStream) var2.body());
            throw new CloudConfigException(
                    "server_response_too_large", null, var2.statusCode(), null, 10, null);
        }

        Closeable var5 = (Closeable) var2.body();
        Throwable var6 = null;

        String var13;
        try {
            InputStream var7 = (InputStream) var5;
            boolean var8 = false;
            CloudConfigService var10000 = INSTANCE;
            Intrinsics.checkNotNull(var7);
            var13 = var10000.readBoundedUtf8(var7, var0);
        } catch (Throwable var11) {
            var6 = var11;
            throw var11;
        } finally {
            CloseableKt.closeFinally(var5, var6);
        }

        String var4 = var13;
        CloudConfigService var14 = INSTANCE;
        int var10002 = var2.statusCode();
        HttpHeaders var10003 = var2.headers();
        Intrinsics.checkNotNullExpressionValue(var10003, "headers(...)");
        return var14.parseResponse(var1, var10002, var10003, var4);
    }

    @NotNull
    public final CompletableFuture<Unit> revokeConfig(@NotNull String var1) {
        Intrinsics.checkNotNullParameter(var1, "configId");
        JsonObject var3 = new JsonObject();
        JsonObject var4 = var3;
        boolean var5 = false;
        var4.addProperty("configId", var1);
        String var10000 = var3.toString();
        Intrinsics.checkNotNullExpressionValue(var10000, "toString(...)");
        String var2 = var10000;
        CompletableFuture var6 =
                this.post("/v1/cloud/configs/revoke", var2, 524288)
                        .thenApply(
                                rain$cloud$revokeConfig(
                                        (Function1<JsonObject, Unit>)
                                                (rain$cloudValue) ->
                                                        CloudConfigService.revokeConfig$lambda$1(
                                                                rain$cloudValue)));
        Intrinsics.checkNotNullExpressionValue(var6, "thenApply(...)");
        return var6;
    }

    @NotNull
    public final CompletableFuture<ReceivedCloudConfig> redeem(@NotNull String var1) {
        Intrinsics.checkNotNullParameter(var1, "key");
        JsonObject var3 = new JsonObject();
        JsonObject var4 = var3;
        boolean var5 = false;
        var4.addProperty("ownerUid", (Number) ProfileBridge.getUid());
        var4.addProperty("ownerName", ProfileBridge.getUsername());
        String var10001 = "key";
        String var10002 = StringsKt.trim((CharSequence) var1).toString().toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(var10002, "toUpperCase(...)");
        var4.addProperty(var10001, var10002);
        String var10000 = var3.toString();
        Intrinsics.checkNotNullExpressionValue(var10000, "toString(...)");
        String var2 = var10000;
        CompletableFuture var6 =
                this.post("/v1/cloud/configs/redeem", var2, 524288)
                        .thenApply(
                                rain$cloud$redeem(
                                        (Function1<JsonObject, ReceivedCloudConfig>)
                                                (rain$cloudValue) ->
                                                        CloudConfigService.redeem$lambda$1(
                                                                rain$cloudValue)));
        Intrinsics.checkNotNullExpressionValue(var6, "thenApply(...)");
        return var6;
    }

    private final JsonObject parseResponse(
            HttpRequest var1, int var2, HttpHeaders var3, String var4) {
        com.google.gson.JsonObject var39;

        java.lang.String var71;
        java.lang.String var74;
        String cloudFailureCode;

        CloudConfigService var5 = this;

        Object var6;
        try {
            var6 = var5;
            boolean var7 = false;
            SignedRequests.INSTANCE.requireValidResponse(var1, var2, var3, var4);
            var6 = InlineResult.constructor_impl /* $VF was: constructor-impl */(Unit.INSTANCE);
        } catch (Throwable var32) {
            var6 =
                    InlineResult.constructor_impl /* $VF was: constructor-impl */(
                            ResultKt.createFailure(var32));
        }

        Object var33 = var6;
        Throwable var10000 =
                InlineResult.exceptionOrNull_impl /* $VF was: exceptionOrNull-impl */(var33);
        if (var10000 != null) {
            var6 = var10000;
            Throwable var40 = (Throwable) var6;
            boolean var8 = false;
            Logger var68 = logger;
            String var10001 =
                    "Cloud API response signature validation failed: method={}, path={}, status={}, exception={}: {}";
            Object[] var9 =
                    new Object[] {
                        var1.method(),
                        var1.uri().getPath(),
                        var2,
                        var40.getClass().getName(),
                        null,
                        null
                    };
            String var10004 = var40.getMessage();
            if (var10004 == null) {
                var10004 = "no message";
            }

            var9[4] = var10004;
            var9[5] = var40;
            var68.error(var10001, var9);
        }

        var33 = var33;
        ResultKt.throwOnFailure(var33);
        var6 = this;

        Object var41;
        try {
            var41 = var6;
            boolean var45 = false;
            var41 =
                    InlineResult.constructor_impl /* $VF was: constructor-impl */(
                            JsonParser.parseString(var4).getAsJsonObject());
        } catch (Throwable var31) {
            var41 =
                    InlineResult.constructor_impl /* $VF was: constructor-impl */(
                            ResultKt.createFailure(var31));
        }

        var33 = var41;
        if (200 <= var2 ? var2 >= 300 : true) {
            label121:
            {
                var39 =
                        (JsonObject)
                                (InlineResult.isFailure_impl /* $VF was: isFailure-impl */(var33)
                                        ? null
                                        : var33);
                if (var39 != null) {
                    JsonElement var47 = var39.get("error");
                    if (var47 != null) {
                        JsonElement var53 = var47;
                        JsonElement var11 = var53;
                        boolean var12 = false;
                        JsonElement var50 = var11.isJsonPrimitive() ? var53 : null;
                        if (var50 != null) {
                            String var54 = var50.getAsString();
                            if (var54 != null) {
                                var71 = var54;
                                break label121;
                            }
                        }
                    }
                }

                var71 = "http_" + var2;
            }

            label113:
            {
                cloudFailureCode = var71;
                if (var39 != null) {
                    JsonElement var51 = var39.get("details");
                    if (var51 != null) {
                        JsonElement var58 = var51;
                        JsonElement var61 = var58;
                        boolean var13 = false;
                        JsonElement var55 = var61.isJsonArray() ? var58 : null;
                        if (var55 != null) {
                            JsonArray var59 = var55.getAsJsonArray();
                            if (var59 != null) {
                                Iterable var63 = (Iterable) var59;
                                boolean var14 = false;
                                Iterable var15 = var63;
                                Collection var16 = (Collection) (new ArrayList());
                                boolean var17 = false;
                                Iterable var18 = var15;
                                boolean var19 = false;

                                for (Object var21 : var18) {
                                    Object var22 = var21;
                                    boolean var23 = false;
                                    JsonElement var24 = (JsonElement) var22;
                                    boolean var25 = false;
                                    JsonElement var26 = var24;
                                    JsonElement var27 = var26;
                                    boolean var28 = false;
                                    JsonElement var72 = var27.isJsonPrimitive() ? var26 : null;
                                    String var73 = var72 != null ? var72.getAsString() : null;
                                    if (var73 != null) {
                                        String var29 = var73;
                                        boolean var30 = false;
                                        var16.add(var29);
                                    }
                                }

                                String var64 =
                                        KotlinDefaults.joinToString$default(
                                                (Iterable & List) var16,
                                                (CharSequence) ",",
                                                null,
                                                null,
                                                0,
                                                null,
                                                null,
                                                62,
                                                null);
                                if (var64 != null) {
                                    String var65 = var64;
                                    String var66 = var65;
                                    boolean var67 = false;
                                    var74 = !StringsKt.isBlank((CharSequence) var66) ? var65 : null;
                                    break label113;
                                }
                            }
                        }
                    }
                }

                var74 = null;
            }

            String var48 = var74;
            CharSequence var56 = (CharSequence) var4;
            Regex var60 = new Regex("\\s+");
            String var62 = " ";
            String var52 = StringsKt.take(var60.replace(var56, var62), 300);
            Logger var75 = logger;
            String var77 =
                    "Cloud API rejected request: method={}, path={}, status={}, reason={}, response='{}'";
            Object[] var57 =
                    new Object[] {
                        var1.method(), var1.uri().getPath(), var2, cloudFailureCode, var52
                    };
            var75.error(var77, var57);
            throw new CloudConfigException(cloudFailureCode, null, var2, var48, 2, null);
        } else {
            Object var43 = var33;
            var10000 = InlineResult.exceptionOrNull_impl /* $VF was: exceptionOrNull-impl */(var43);
            if (var10000 == null) {
                Intrinsics.checkNotNullExpressionValue(var43, "getOrElse(...)");
                return (JsonObject) var43;
            }

            Throwable var46 = var10000;
            boolean var49 = false;
            Logger var70 = logger;
            String var76 =
                    "Cloud API returned invalid JSON: method={}, path={}, status={}, bodyLength={}, exception={}: {}";
            Object[] var10 =
                    new Object[] {
                        var1.method(),
                        var1.uri().getPath(),
                        var2,
                        var4.length(),
                        var46.getClass().getName(),
                        null,
                        null
                    };
            String var78 = var46.getMessage();
            if (var78 == null) {
                var78 = "no message";
            }

            var10[5] = var78;
            var10[6] = var46;
            var70.error(var76, var10);
            throw new CloudConfigException("invalid_server_response", var46, var2, null, 8, null);
        }
    }

    private static final Unit revokeConfig$lambda$2(Function1 var0, Object var1) {
        return (Unit) var0.invoke(var1);
    }

    private static final Unit revokeKey$lambda$2(Function1 var0, Object var1) {
        return (Unit) var0.invoke(var1);
    }

    private static final OwnedCloudConfig saveOrShare$lambda$3(Function1 var0, Object var1) {
        return (OwnedCloudConfig) var0.invoke(var1);
    }

    private static final void saveOrShare$lambda$5(Function2 var0, Object var1, Object var2) {
        var0.invoke(var1, var2);
    }

    private static final ReceivedCloudConfig redeem$lambda$2(Function1 var0, Object var1) {
        return (ReceivedCloudConfig) var0.invoke(var1);
    }

    @NotNull
    public final CompletableFuture<Unit> removeReceived(@NotNull String var1) {
        Intrinsics.checkNotNullParameter(var1, "configId");
        JsonObject var3 = new JsonObject();
        JsonObject var4 = var3;
        boolean var5 = false;
        var4.addProperty("configId", var1);
        String var10000 = var3.toString();
        Intrinsics.checkNotNullExpressionValue(var10000, "toString(...)");
        String var2 = var10000;
        CompletableFuture var6 =
                this.post("/v1/cloud/configs/received/remove", var2, 524288)
                        .thenApply(
                                rain$cloud$removeReceived(
                                        (Function1<JsonObject, Unit>)
                                                (rain$cloudValue) ->
                                                        CloudConfigService.removeReceived$lambda$1(
                                                                rain$cloudValue)));
        Intrinsics.checkNotNullExpressionValue(var6, "thenApply(...)");
        return var6;
    }

    private static final java.util.function.Function<Object, OwnedCloudConfig> rain$cloud$saveApply(
            Function1 rain$cloudFunction) {
        return (rain$cloudValue) ->
                CloudConfigService.saveOrShare$lambda$3(rain$cloudFunction, rain$cloudValue);
    }

    private static final java.util.function.BiConsumer<Object, Object> rain$cloud$saveComplete(
            Function2 rain$cloudFunction) {
        return (rain$cloudValue, rain$cloudError) ->
                CloudConfigService.saveOrShare$lambda$5(
                        rain$cloudFunction, rain$cloudValue, rain$cloudError);
    }

    private static final java.util.function.Function<Object, java.util.List> rain$cloud$listOwned(
            Function1 rain$cloudFunction) {
        return (rain$cloudValue) ->
                CloudConfigService.listOwned$lambda$0(rain$cloudFunction, rain$cloudValue);
    }

    private static final java.util.function.Function<Object, Unit> rain$cloud$revokeKey(
            Function1 rain$cloudFunction) {
        return (rain$cloudValue) ->
                CloudConfigService.revokeKey$lambda$2(rain$cloudFunction, rain$cloudValue);
    }

    private static final java.util.function.Function<Object, CloudConfigLibrary>
            rain$cloud$listLibrary(Function1 rain$cloudFunction) {
        return (rain$cloudValue) ->
                CloudConfigService.listLibrary$lambda$1(rain$cloudFunction, rain$cloudValue);
    }

    private static final java.util.function.Function<Object, JsonObject> rain$cloud$send(
            Function1 rain$cloudFunction) {
        return (rain$cloudValue) ->
                CloudConfigService.send$lambda$1(rain$cloudFunction, rain$cloudValue);
    }

    private static final java.util.function.Function<Object, Unit> rain$cloud$revokeConfig(
            Function1 rain$cloudFunction) {
        return (rain$cloudValue) ->
                CloudConfigService.revokeConfig$lambda$2(rain$cloudFunction, rain$cloudValue);
    }

    private static final java.util.function.Function<Object, ReceivedCloudConfig> rain$cloud$redeem(
            Function1 rain$cloudFunction) {
        return (rain$cloudValue) ->
                CloudConfigService.redeem$lambda$2(rain$cloudFunction, rain$cloudValue);
    }

    private static final java.util.function.Function<Object, Unit> rain$cloud$removeReceived(
            Function1 rain$cloudFunction) {
        return (rain$cloudValue) ->
                CloudConfigService.removeReceived$lambda$2(rain$cloudFunction, rain$cloudValue);
    }

    @SuppressWarnings("unchecked")
    private static <E extends Throwable> byte[] rain$ioReadNBytes(InputStream input, int count)
            throws E {
        try {
            return input.readNBytes(count);
        } catch (java.io.IOException error) {
            throw (E) error;
        }
    }

    @SuppressWarnings("unchecked")
    private static <E extends Throwable> void rain$ioClose(InputStream input) throws E {
        try {
            input.close();
        } catch (java.io.IOException error) {
            throw (E) error;
        }
    }

    static {
        INSTANCE = new CloudConfigService();
        cloudIdRegex =
                new Regex(
                        "^[0-9a-f]{8}-[0-9a-f]{4}-[1-5][0-9a-f]{3}-[89ab][0-9a-f]{3}-[0-9a-f]{12}$",
                        RegexOption.IGNORE_CASE);
        cloudKeyRegex =
                new Regex("^RAIN-CONFIG-[A-HJ-NP-Z2-9]{4}-[A-HJ-NP-Z2-9]{4}-[A-HJ-NP-Z2-9]{4}$");
        usernameRegex = new Regex("^[A-Za-z0-9_]{3,16}$");
        logger = LoggerFactory.getLogger("Rain Cloud Config API");
        operationSequence = new AtomicLong();
        httpClient = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(6L)).build();
    }
}

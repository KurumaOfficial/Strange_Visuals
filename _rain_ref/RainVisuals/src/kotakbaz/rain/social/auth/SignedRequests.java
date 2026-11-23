package kotakbaz.rain.social.auth;

import kotakbaz.rain.account.ProfileBridge;
import kotakbaz.rain.compat.InlineResult;
import kotakbaz.rain.compat.KotlinDefaults;

import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

import org.jetbrains.annotations.NotNull;

import java.net.URI;
import java.net.http.HttpHeaders;
import java.net.http.HttpRequest;
import java.net.http.HttpRequest.Builder;
import java.net.http.HttpResponse;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.HexFormat;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public final class SignedRequests {
    @NotNull public static final SignedRequests INSTANCE;
    @NotNull private static final SecureRandom secureRandom;
    private static final HexFormat hexFormat;
    @NotNull private static final String HMAC_ALGORITHM = "HmacSHA256";

    public final void requireValidResponse(
            @NotNull HttpRequest var1, @NotNull HttpResponse<String> var2) {
        Intrinsics.checkNotNullParameter(var1, "request");
        Intrinsics.checkNotNullParameter(var2, "response");
        int var10002 = var2.statusCode();
        HttpHeaders var10003 = var2.headers();
        Intrinsics.checkNotNullExpressionValue(var10003, "headers(...)");
        Object var10004 = var2.body();
        Intrinsics.checkNotNullExpressionValue(var10004, "body(...)");
        this.requireValidResponse(var1, var10002, var10003, (String) var10004);
    }

    private static final SecurityException requireValidResponse$lambda$1() {
        return new SecurityException("Social API response is not signed");
    }

    @NotNull
    public final Builder signedBuilder(
            @NotNull URI var1, @NotNull String var2, @NotNull String var3) {
        Intrinsics.checkNotNullParameter(var1, "uri");
        Intrinsics.checkNotNullParameter(var2, "method");
        Intrinsics.checkNotNullParameter(var3, "body");
        return this.signedBuilder(var1, var2, var3, false);
    }

    public final void requireValidPresenceResponse(
            @NotNull HttpRequest var1, @NotNull HttpResponse<String> var2) {
        Intrinsics.checkNotNullParameter(var1, "request");
        Intrinsics.checkNotNullParameter(var2, "response");
        int var10002 = var2.statusCode();
        HttpHeaders var10003 = var2.headers();
        Intrinsics.checkNotNullExpressionValue(var10003, "headers(...)");
        Object var10004 = var2.body();
        Intrinsics.checkNotNullExpressionValue(var10004, "body(...)");
        this.requireValidPresenceResponse(var1, var10002, var10003, (String) var10004);
    }

    private static final SecurityException requireValidResponse$lambda$4() {
        return new SecurityException("Signed request does not contain a nonce");
    }

    public final void requireValidPresenceResponse(
            @NotNull HttpRequest var1, int var2, @NotNull HttpHeaders var3, @NotNull String var4) {
        Intrinsics.checkNotNullParameter(var1, "request");
        Intrinsics.checkNotNullParameter(var3, "headers");
        Intrinsics.checkNotNullParameter(var4, "body");
        if (var3.firstValue("X-Rain-Response-Signature").isPresent()) {
            this.requireValidResponse(var1, var2, var3, var4);
        } else {
            boolean var10;
            label39:
            {
                URI var5 = URI.create("https://social.rainvisuals.pro");
                URI var6 = var1.uri();
                if (StringsKt.equals(var6.getScheme(), "https", true)) {
                    String var10000 = var6.getHost();
                    if ((var10000 != null
                                    ? StringsKt.equals(var10000, var5.getHost(), true)
                                    : false)
                            && var6.getPort() == var5.getPort()) {
                        String var9 = var6.getRawPath();
                        if (var9 != null
                                ? KotlinDefaults.startsWith$default(
                                        var9, "/v1/presence/", false, 2, null)
                                : false) {
                            var10 = true;
                            break label39;
                        }
                    }
                }

                var10 = false;
            }

            if (!var10) {
                boolean var7 = false;
                String var8 = "Unsigned presence response came from an untrusted endpoint";
                throw new IllegalArgumentException(var8.toString());
            }
        }
    }

    private static final SecurityException requireValidResponse$lambda$0() {
        return new SecurityException("Signed request does not contain a nonce");
    }

    private final String requestTarget(URI var1) {
        String var10000;
        label31:
        {
            String var3 = var1.getRawPath();
            if (var3 != null) {
                String var5 = var3;
                String var6 = var5;
                boolean var7 = false;
                String var4 = ((CharSequence) var6).length() > 0 ? var5 : null;
                if (var4 != null) {
                    var10000 = var4;
                    break label31;
                }
            }

            var10000 = "/";
        }

        String var2 = var10000;
        String var8 = var1.getRawQuery();
        if (var8 != null) {
            String var10 = var8;
            boolean var11 = false;
            String var9 = var2 + "?" + var10;
            if (var9 != null) {
                return var9;
            }
        }

        return var2;
    }

    private final String hmac(String var1) {
        try {

            Mac var2 = Mac.getInstance("HmacSHA256");
            String var3 = "/vgNOx5p0Ujq/7gsCYmXBgmSkxNUmoLq4UZ+ThDHfo6APaPAYmyLPWzcS7j0AEng";
            Charset var10003 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(StandardCharsets.UTF_8, "UTF_8");
            byte[] var7 = var3.getBytes(var10003);
            Intrinsics.checkNotNullExpressionValue(var7, "getBytes(...)");
            var2.init((Key) (new SecretKeySpec(var7, "HmacSHA256")));
            HexFormat var10000 = hexFormat;
            String var4 = var1;
            Charset var10002 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(StandardCharsets.UTF_8, "UTF_8");
            byte[] var6 = var4.getBytes(var10002);
            Intrinsics.checkNotNullExpressionValue(var6, "getBytes(...)");
            var3 = var10000.formatHex(var2.doFinal(var6));
            Intrinsics.checkNotNullExpressionValue(var3, "formatHex(...)");
            return var3;

        } catch (Throwable rainUncheckedException) {
            throw kotakbaz.rain.compat.Unchecked.rethrow(rainUncheckedException);
        }
    }

    private final Builder signedBuilder(URI var1, String var2, String var3, boolean var4) {
        try {
            String method = var2.toUpperCase(java.util.Locale.ROOT);
            String body = var3 == null ? "" : var3;
            String digest =
                    hexFormat.formatHex(
                            MessageDigest.getInstance("SHA-256")
                                    .digest(body.getBytes(StandardCharsets.UTF_8)));
            byte[] random = new byte[16];
            secureRandom.nextBytes(random);
            String nonce = hexFormat.formatHex(random);
            String timestamp = Long.toString(java.time.Instant.now().getEpochSecond());
            String canonical =
                    String.join("\n", method, this.requestTarget(var1), timestamp, nonce, digest);
            Builder builder =
                    HttpRequest.newBuilder(var1)
                            .timeout(java.time.Duration.ofSeconds(15))
                            .method(
                                    method,
                                    body.isEmpty()
                                            ? HttpRequest.BodyPublishers.noBody()
                                            : HttpRequest.BodyPublishers.ofString(
                                                    body, StandardCharsets.UTF_8))
                            .header("X-Rain-Timestamp", timestamp)
                            .header("X-Rain-Nonce", nonce)
                            .header("X-Rain-Signature", this.hmac(canonical))
                            .header("X-Rain-User-Uid", Integer.toString(ProfileBridge.getUid()))
                            .header(
                                    "X-Rain-User-Name",
                                    java.net.URLEncoder.encode(
                                            ProfileBridge.getUsername(), StandardCharsets.UTF_8));
            if (var4) {
                builder.header("X-Rain-Cloud-Public-Key", CloudIdentity.INSTANCE.publicKeyBase64());
                builder.header(
                        "X-Rain-Cloud-Signature", CloudIdentity.INSTANCE.signBase64(canonical));
            }
            return builder;
        } catch (java.security.GeneralSecurityException error) {
            throw new IllegalStateException("Cannot sign a request", error);
        }
    }

    @NotNull
    public final Builder cloudSignedBuilder(
            @NotNull URI var1, @NotNull String var2, @NotNull String var3) {
        Intrinsics.checkNotNullParameter(var1, "uri");
        Intrinsics.checkNotNullParameter(var2, "method");
        Intrinsics.checkNotNullParameter(var3, "body");
        return this.signedBuilder(var1, var2, var3, true);
    }

    public final void requireValidBinaryResponse(
            @NotNull HttpRequest var1, @NotNull HttpResponse<byte[]> var2) {
        Intrinsics.checkNotNullParameter(var1, "request");
        Intrinsics.checkNotNullParameter(var2, "response");
        int var10002 = var2.statusCode();
        HttpHeaders var10003 = var2.headers();
        Intrinsics.checkNotNullExpressionValue(var10003, "headers(...)");
        Object var10004 = var2.body();
        Intrinsics.checkNotNullExpressionValue(var10004, "body(...)");
        this.requireValidResponse(var1, var10002, var10003, (byte[]) var10004);
    }

    public final void requireValidResponse(
            @NotNull HttpRequest var1, int var2, @NotNull HttpHeaders var3, @NotNull byte[] var4) {
        try {

            Intrinsics.checkNotNullParameter(var1, "request");
            Intrinsics.checkNotNullParameter(var3, "headers");
            Intrinsics.checkNotNullParameter(var4, "body");
            String var5 =
                    (String)
                            var1.headers()
                                    .firstValue("X-Rain-Nonce")
                                    .orElseThrow(SignedRequests::requireValidResponse$lambda$4);
            String var6 =
                    (String)
                            var3.firstValue("X-Rain-Response-Signature")
                                    .orElseThrow(SignedRequests::requireValidResponse$lambda$5);
            URI var10001 = var1.uri();
            Intrinsics.checkNotNullExpressionValue(var10001, "uri(...)");
            String var7 = this.requestTarget(var10001);
            String var8 = hexFormat.formatHex(MessageDigest.getInstance("SHA-256").digest(var4));
            String[] var10 = new String[] {String.valueOf(var2), var7, var5, var8};
            String var9 =
                    KotlinDefaults.joinToString$default(
                            (Iterable) CollectionsKt.listOf(var10),
                            (CharSequence) "\n",
                            null,
                            null,
                            0,
                            null,
                            null,
                            62,
                            null);
            String var16 = this.hmac(var9);
            SignedRequests var12 = this;

            Object var13;
            try {
                var13 = var12;
                boolean var14 = false;
                var13 =
                        InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                hexFormat.parseHex((CharSequence) var6));
            } catch (Throwable var15) {
                var13 =
                        InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                ResultKt.createFailure(var15));
            }

            byte[] var17 = (byte[]) var13;
            byte[] var11 =
                    InlineResult.isFailure_impl /* $VF was: isFailure-impl */(var17) ? null : var17;
            var17 = hexFormat.parseHex((CharSequence) var16);
            if (var11 == null
                    || var11.length != var17.length
                    || !MessageDigest.isEqual(var11, var17)) {
                boolean var20 = false;
                String var21 = "Social API response signature is invalid";
                throw new IllegalArgumentException(var21.toString());
            }

        } catch (Throwable rainUncheckedException) {
            throw kotakbaz.rain.compat.Unchecked.rethrow(rainUncheckedException);
        }
    }

    private SignedRequests() {}

    public final void requireValidResponse(
            @NotNull HttpRequest var1, int var2, @NotNull HttpHeaders var3, @NotNull String var4) {
        try {

            Intrinsics.checkNotNullParameter(var1, "request");
            Intrinsics.checkNotNullParameter(var3, "headers");
            Intrinsics.checkNotNullParameter(var4, "body");
            String var5 =
                    (String)
                            var1.headers()
                                    .firstValue("X-Rain-Nonce")
                                    .orElseThrow(SignedRequests::requireValidResponse$lambda$0);
            String var6 =
                    (String)
                            var3.firstValue("X-Rain-Response-Signature")
                                    .orElseThrow(SignedRequests::requireValidResponse$lambda$1);
            URI var10001 = var1.uri();
            Intrinsics.checkNotNullExpressionValue(var10001, "uri(...)");
            String var7 = this.requestTarget(var10001);
            HexFormat var10000 = hexFormat;
            MessageDigest var23 = MessageDigest.getInstance("SHA-256");
            String var9 = var4;
            Charset var10002 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(StandardCharsets.UTF_8, "UTF_8");
            byte[] var24 = var9.getBytes(var10002);
            Intrinsics.checkNotNullExpressionValue(var24, "getBytes(...)");
            String var8 = var10000.formatHex(var23.digest(var24));
            String[] var10 = new String[] {String.valueOf(var2), var7, var5, var8};
            var9 =
                    KotlinDefaults.joinToString$default(
                            (Iterable) CollectionsKt.listOf(var10),
                            (CharSequence) "\n",
                            null,
                            null,
                            0,
                            null,
                            null,
                            62,
                            null);
            String var17 = this.hmac(var9);
            SignedRequests var12 = this;

            Object var13;
            try {
                var13 = var12;
                boolean var14 = false;
                var13 =
                        InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                hexFormat.parseHex((CharSequence) var6));
            } catch (Throwable var15) {
                var13 =
                        InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                ResultKt.createFailure(var15));
            }

            byte[] var18 = (byte[]) var13;
            byte[] var11 =
                    InlineResult.isFailure_impl /* $VF was: isFailure-impl */(var18) ? null : var18;
            var18 = hexFormat.parseHex((CharSequence) var17);
            if (var11 == null
                    || var11.length != var18.length
                    || !MessageDigest.isEqual(var11, var18)) {
                boolean var21 = false;
                String var22 = "Social API response signature is invalid";
                throw new IllegalArgumentException(var22.toString());
            }

        } catch (Throwable rainUncheckedException) {
            throw kotakbaz.rain.compat.Unchecked.rethrow(rainUncheckedException);
        }
    }

    private static final SecurityException requireValidResponse$lambda$5() {
        return new SecurityException("Social API response is not signed");
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ HttpRequest.Builder cloudSignedBuilder$default(
            SignedRequests signedRequests,
            URI uRI,
            String string,
            String string2,
            int n,
            Object object) {
        if ((n & 4) != 0) {
            string2 = "";
        }
        return signedRequests.cloudSignedBuilder(uRI, string, string2);
    }

    public static /* synthetic */ HttpRequest.Builder signedBuilder$default(
            SignedRequests signedRequests,
            URI uRI,
            String string,
            String string2,
            int n,
            Object object) {
        if ((n & 4) != 0) {
            string2 = "";
        }
        return signedRequests.signedBuilder(uRI, string, string2);
    }

    public static /* synthetic */ String lamda$signedBuilder$1_43a65f56() {
        return "SHA-256";
    }

    public static /* synthetic */ String lamda$signedBuilder$2_6782feb8() {
        return "UTF_8";
    }

    public static /* synthetic */ String lamda$signedBuilder$3_5b933786() {
        return "getBytes(...)";
    }

    public static /* synthetic */ String lamda$signedBuilder$4_48158b86() {
        return "ROOT";
    }

    public static /* synthetic */ String lamda$signedBuilder$5_39b8313d() {
        return "toUpperCase(...)";
    }

    public static /* synthetic */ String lamda$signedBuilder$6_49bf6f8c() {
        return "\n";
    }

    public static /* synthetic */ String lamda$signedBuilder$7_b525e3a() {
        return "X-Rain-Timestamp";
    }

    public static /* synthetic */ String lamda$signedBuilder$8_6fffad6d() {
        return "X-Rain-Nonce";
    }

    public static /* synthetic */ String lamda$signedBuilder$9_17b65876() {
        return "X-Rain-Signature";
    }

    public static /* synthetic */ String lamda$signedBuilder$10_25478603() {
        return "X-Rain-User-Uid";
    }

    public static /* synthetic */ String lamda$signedBuilder$11_3c7dbf1f() {
        return "X-Rain-User-Name";
    }

    public static /* synthetic */ String lamda$signedBuilder$12_2efbe938() {
        return "X-Rain-Cloud-Public-Key";
    }

    public static /* synthetic */ String lamda$signedBuilder$13_bab7179() {
        return "X-Rain-Cloud-Signature";
    }

    public static /* synthetic */ String lamda$signedBuilder$14_12459991(
            String string, String string2, String string3) {
        return string + "\n" + string2 + "\n" + string3;
    }

    public static /* synthetic */ String lamda$signedBuilder$15_43114981() {
        return "also(...)";
    }

    static {
        INSTANCE = new SignedRequests();
        secureRandom = new SecureRandom();
        hexFormat = HexFormat.of();
    }
}

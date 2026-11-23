package kotakbaz.rain.social.auth;

import com.google.gson.JsonObject;

import kotakbaz.rain.compat.InlineResult;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.PosixFilePermission;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.Signature;
import java.util.Base64;
import java.util.Base64.Decoder;
import java.util.Base64.Encoder;

public final class CloudIdentity {
    private static final int MAX_IDENTITY_FILE_BYTES = 4096;
    private static final int MAX_ENCODED_KEY_BYTES = 256;
    @NotNull private static final Lazy keyPair$delegate;
    private static final Logger logger;
    private static final Encoder encoder;
    private static final Decoder decoder;
    @NotNull public static final CloudIdentity INSTANCE;
    @NotNull private static final Path identityPath;

    private final KeyPair getKeyPair() {
        Lazy var1 = keyPair$delegate;
        return (KeyPair) var1.getValue();
    }

    static {
        INSTANCE = new CloudIdentity();
        logger = LoggerFactory.getLogger("Rain Cloud Identity");
        {
            String var10000 = System.getProperty("user.dir");
            String[] var0 = new String[] {"Rain", "other", "cloud_identity.json"};
            Path var1 = Paths.get(var10000, var0);
            Intrinsics.checkNotNullExpressionValue(var1, "get(...)");
            identityPath = var1;
        }
        encoder = Base64.getEncoder();
        decoder = Base64.getDecoder();
        keyPair$delegate =
                LazyKt.lazy(
                        (Function0) new CloudIdentityLoadOrCreateAdapter(CloudIdentity.INSTANCE));
    }

    private final void persist(KeyPair var1) {
        try {

            JsonObject var3 = new JsonObject();
            JsonObject var4 = var3;
            boolean var5 = false;
            var4.addProperty("Version", (Number) 1);
            var4.addProperty("PublicKey", encoder.encodeToString(var1.getPublic().getEncoded()));
            var4.addProperty("PrivateKey", encoder.encodeToString(var1.getPrivate().getEncoded()));
            JsonObject var2 = var3;
            Files.createDirectories(identityPath.getParent());
            Path var14 = Files.createTempFile(identityPath.getParent(), "cloud-identity-", ".tmp");

            try {
                CharSequence var10001 = (CharSequence) var2.toString();
                OpenOption[] var15 =
                        new OpenOption[] {
                            StandardOpenOption.TRUNCATE_EXISTING, StandardOpenOption.WRITE
                        };
                Files.writeString(var14, var10001, var15);
                CloudIdentity var16 = this;
                Object rain$posixResult;

                try {
                    CloudIdentity var21 = var16;
                    boolean var6 = false;
                    PosixFilePermission[] var7 =
                            new PosixFilePermission[] {
                                PosixFilePermission.OWNER_READ, PosixFilePermission.OWNER_WRITE
                            };
                    rain$posixResult =
                            InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                    Files.setPosixFilePermissions(var14, SetsKt.setOf(var7)));
                } catch (Throwable var12) {
                    rain$posixResult =
                            InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                    ResultKt.createFailure(var12));
                }

                try {
                    Path var25 = identityPath;
                    CopyOption[] var18 =
                            new CopyOption[] {
                                StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING
                            };
                    Path var19 = Files.move(var14, var25, var18);
                } catch (AtomicMoveNotSupportedException var11) {
                    Path var24 = identityPath;
                    CopyOption[] var23 = new CopyOption[] {StandardCopyOption.REPLACE_EXISTING};
                    Path var17 = Files.move(var14, var24, var23);
                }
            } finally {
                Files.deleteIfExists(var14);
            }

        } catch (Throwable rainUncheckedException) {
            throw kotakbaz.rain.compat.Unchecked.rethrow(rainUncheckedException);
        }
    }

    private final KeyPair loadOrCreate() {
        try {

            KeyPair var10000 = this.load();
            if (var10000 != null) {
                KeyPair var11 = var10000;
                boolean var13 = false;
                return var11;
            }

            KeyPair var1 = KeyPairGenerator.getInstance("Ed25519").generateKeyPair();
            CloudIdentity var2 = this;

            CloudIdentity var3;
            Object rain$persistResult;
            try {
                var3 = var2;
                boolean var4 = false;
                Intrinsics.checkNotNull(var1);
                var3.persist(var1);
                rain$persistResult =
                        InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                Unit.INSTANCE);
            } catch (Throwable var6) {
                rain$persistResult =
                        InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                ResultKt.createFailure(var6));
            }

            Object var7 = rain$persistResult;
            Throwable var14 =
                    InlineResult.exceptionOrNull_impl /* $VF was: exceptionOrNull-impl */(var7);
            if (var14 != null) {
                Throwable var10 = var14;
                Throwable var12 = var10;
                boolean var5 = false;
                logger.error("Failed to persist cloud identity", var12);
            }

            var7 = var7;
            ResultKt.throwOnFailure(var7);
            Intrinsics.checkNotNull(var1);
            return var1;

        } catch (Throwable rainUncheckedException) {
            throw kotakbaz.rain.compat.Unchecked.rethrow(rainUncheckedException);
        }
    }

    @NotNull
    public final String publicKeyBase64() {
        String var10000 = encoder.encodeToString(this.getKeyPair().getPublic().getEncoded());
        Intrinsics.checkNotNullExpressionValue(var10000, "encodeToString(...)");
        return var10000;
    }

    private final boolean validKeyPair(KeyPair var1) {
        try {

            byte[] var2 = new byte[32];
            new SecureRandom().nextBytes(var2);
            Signature var3 = Signature.getInstance("Ed25519");
            var3.initSign(var1.getPrivate());
            var3.update(var2);
            byte[] var4 = var3.sign();
            Signature var5 = Signature.getInstance("Ed25519");
            var5.initVerify(var1.getPublic());
            var5.update(var2);
            return var5.verify(var4);

        } catch (Throwable rainUncheckedException) {
            throw kotakbaz.rain.compat.Unchecked.rethrow(rainUncheckedException);
        }
    }

    private CloudIdentity() {}

    @NotNull
    public final String signBase64(@NotNull String var1) {
        try {

            Intrinsics.checkNotNullParameter(var1, "payload");
            Signature var2 = Signature.getInstance("Ed25519");
            var2.initSign(this.getKeyPair().getPrivate());
            byte[] var10001 = var1.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(var10001, "getBytes(...)");
            var2.update(var10001);
            String var10000 = encoder.encodeToString(var2.sign());
            Intrinsics.checkNotNullExpressionValue(var10000, "encodeToString(...)");
            return var10000;

        } catch (Throwable rainUncheckedException) {
            throw kotakbaz.rain.compat.Unchecked.rethrow(rainUncheckedException);
        }
    }

    private final KeyPair load() {
        try {
            if (!Files.isRegularFile(identityPath)) return null;
            if (Files.size(identityPath) > MAX_IDENTITY_FILE_BYTES)
                throw new java.io.IOException("Identity file is too large");
            JsonObject root =
                    com.google.gson.JsonParser.parseString(Files.readString(identityPath))
                            .getAsJsonObject();
            if (!root.has("Version") || root.get("Version").getAsInt() != 1) return null;
            String publicKey = root.get("PublicKey").getAsString();
            String privateKey = root.get("PrivateKey").getAsString();
            if (publicKey.length() > MAX_ENCODED_KEY_BYTES
                    || privateKey.length() > MAX_ENCODED_KEY_BYTES) return null;
            java.security.KeyFactory factory = java.security.KeyFactory.getInstance("Ed25519");
            KeyPair pair =
                    new KeyPair(
                            factory.generatePublic(
                                    new java.security.spec.X509EncodedKeySpec(
                                            decoder.decode(publicKey))),
                            factory.generatePrivate(
                                    new java.security.spec.PKCS8EncodedKeySpec(
                                            decoder.decode(privateKey))));
            return this.validKeyPair(pair) ? pair : null;
        } catch (Exception error) {
            logger.warn("Cannot load local cloud identity", error);
            return null;
        }
    }

    // Restored omitted declarations from the independently decompiled class.
    public static final /* synthetic */ KeyPair access$loadOrCreate(CloudIdentity cloudIdentity) {
        return cloudIdentity.loadOrCreate();
    }

    public static /* synthetic */ String lamda$load$1_238bec83() {
        return "Cloud identity file is too large";
    }

    public static /* synthetic */ String lamda$load$2_79860b25() {
        return "Cloud identity file is too large";
    }

    public static /* synthetic */ String lamda$load$3_237a41ff() {
        return "Version";
    }

    public static /* synthetic */ String lamda$load$4_3ac09fe2() {
        return "Unsupported cloud identity version";
    }

    public static /* synthetic */ String lamda$load$5_46d393cd() {
        return "PublicKey";
    }

    public static /* synthetic */ String lamda$load$6_f456711() {
        return "PrivateKey";
    }

    public static /* synthetic */ String lamda$load$7_7e41aabf() {
        return "Failed requirement.";
    }

    public static /* synthetic */ String lamda$load$8_40c0151a() {
        return "Failed requirement.";
    }

    public static /* synthetic */ String lamda$load$9_1a57bb34() {
        return "Ed25519";
    }

    public static /* synthetic */ String lamda$load$10_3e0e2a80() {
        return "Cloud identity key pair does not match";
    }

    public static /* synthetic */ String lamda$load$11_4d696bac() {
        return "Cloud identity file is invalid";
    }
}

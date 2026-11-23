package kotakbaz.rain.account;

import com.google.gson.JsonParser;

import kotakbaz.rain.compat.InlineResult;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

import net.lenni0451.commons.httpclient.HttpClient;
import net.raphimc.minecraftauth.MinecraftAuth;
import net.raphimc.minecraftauth.java.JavaAuthManager;
import net.raphimc.minecraftauth.java.model.MinecraftProfile;
import net.raphimc.minecraftauth.java.model.MinecraftToken;
import net.raphimc.minecraftauth.msa.model.MsaApplicationConfig;
import net.raphimc.minecraftauth.msa.model.MsaDeviceCode;
import net.raphimc.minecraftauth.msa.service.impl.DeviceCodeMsaAuthService;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.FileAttribute;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public final class MicrosoftAccountService {
    @NotNull private static final Object fileLock;
    private static final HttpClient httpClient;
    @NotNull private static final ConcurrentHashMap<UUID, JavaAuthManager> authManagers;
    @NotNull private static final String USER_AGENT = "Rain-Visuals/1.0.0";
    @NotNull public static final MicrosoftAccountService INSTANCE;
    @NotNull private static final Path tokenDirectory;

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private final JavaAuthManager load(UUID uUID) {
        JavaAuthManager javaAuthManager;
        Object object = fileLock;
        synchronized (object) {
            JavaAuthManager javaAuthManager2;
            boolean bl = false;
            Path path = INSTANCE.tokenPath(uUID);
            if (!Files.isRegularFile(path, new LinkOption[0])) {
                javaAuthManager2 = null;
            } else {
                Object object2;
                Object object3 = INSTANCE;
                try {
                    object2 = object3;
                    boolean bl2 = false;
                    object2 =
                            InlineResult.constructor_impl(
                                    JavaAuthManager.fromJson(
                                            httpClient,
                                            JsonParser.parseString(Files.readString(path))
                                                    .getAsJsonObject()));
                } catch (Throwable throwable) {
                    object2 = InlineResult.constructor_impl(ResultKt.createFailure(throwable));
                }
                object3 = object2;
                javaAuthManager2 =
                        (JavaAuthManager) (InlineResult.isFailure_impl(object3) ? null : object3);
            }
            javaAuthManager = javaAuthManager2;
        }
        return javaAuthManager;
    }

    private static final void login$lambda$0(Function1 function1, MsaDeviceCode msaDeviceCode) {
        String string = msaDeviceCode.getUserCode();
        Intrinsics.checkNotNullExpressionValue(string, "getUserCode(...)");
        String string2 = msaDeviceCode.getVerificationUri();
        Intrinsics.checkNotNullExpressionValue(string2, "getVerificationUri(...)");
        String string3 = msaDeviceCode.getDirectVerificationUri();
        Intrinsics.checkNotNullExpressionValue(string3, "getDirectVerificationUri(...)");
        function1.invoke(new MicrosoftAccountServiceDeviceCode(string, string2, string3));
    }

    private final Path tokenPath(UUID uUID) {
        Path path = tokenDirectory.resolve(uUID + ".json");
        Intrinsics.checkNotNullExpressionValue(path, "resolve(...)");
        return path;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private final Path save(UUID uUID, JavaAuthManager javaAuthManager) {
        try {

            Path object;
            Object object2 = fileLock;
            synchronized (object2) {
                boolean bl = false;
                Files.createDirectories(tokenDirectory, new FileAttribute[0]);
                Path path = INSTANCE.tokenPath(uUID);
                Path path2 = path.resolveSibling(path.getFileName() + ".tmp");
                Object object3 =
                        new OpenOption[] {
                            StandardOpenOption.CREATE,
                            StandardOpenOption.TRUNCATE_EXISTING,
                            StandardOpenOption.WRITE
                        };
                Files.writeString(
                        path2,
                        (CharSequence) JavaAuthManager.toJson(javaAuthManager).toString(),
                        (OpenOption[]) object3);
                Path rain$movedPath;
                try {
                    object3 =
                            new CopyOption[] {
                                StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE
                            };
                    rain$movedPath = Files.move(path2, path, (CopyOption[]) object3);
                } catch (AtomicMoveNotSupportedException atomicMoveNotSupportedException) {
                    CopyOption[] copyOptionArray =
                            new CopyOption[] {StandardCopyOption.REPLACE_EXISTING};
                    rain$movedPath = Files.move(path2, path, copyOptionArray);
                }
                object = rain$movedPath;
            }
            return object;

        } catch (Throwable rainUncheckedException) {
            throw kotakbaz.rain.compat.Unchecked.rethrow(rainUncheckedException);
        }
    }

    private final void remember(UUID uUID, JavaAuthManager javaAuthManager) {
        ((Map) authManagers).put(uUID, javaAuthManager);
        javaAuthManager
                .getChangeListeners()
                .add(() -> MicrosoftAccountService.remember$lambda$0(uUID, javaAuthManager));
        this.save(uUID, javaAuthManager);
    }

    private static final void remember$lambda$0(UUID uUID, JavaAuthManager javaAuthManager) {
        INSTANCE.save(uUID, javaAuthManager);
    }

    static {
        INSTANCE = new MicrosoftAccountService();
        String[] stringArray = new String[2];
        stringArray[0] = "Rain";
        stringArray[1] = "microsoft-accounts";
        Path path = Paths.get(System.getProperty("user.dir"), stringArray);
        Intrinsics.checkNotNullExpressionValue(path, "get(...)");
        tokenDirectory = path;
        httpClient = MinecraftAuth.createHttpClient(USER_AGENT);
        authManagers = new ConcurrentHashMap();
        fileLock = new Object();
    }

    @NotNull
    public final MicrosoftAccountServiceLoginResult login(
            @NotNull Function1<? super MicrosoftAccountServiceDeviceCode, Unit> function1) {
        try {

            Intrinsics.checkNotNullParameter(function1, "onDeviceCode");
            MsaApplicationConfig msaApplicationConfig =
                    new MsaApplicationConfig(
                            "00000000402b5328", "service::user.auth.xboxlive.com::MBI_SSL");
            DeviceCodeMsaAuthService deviceCodeMsaAuthService =
                    new DeviceCodeMsaAuthService(
                            httpClient,
                            msaApplicationConfig,
                            arg_0 -> MicrosoftAccountService.login$lambda$0(function1, arg_0));
            JavaAuthManager javaAuthManager =
                    JavaAuthManager.create(httpClient)
                            .login(deviceCodeMsaAuthService.acquireToken());
            MinecraftToken minecraftToken = javaAuthManager.getMinecraftToken().getUpToDate();
            MinecraftProfile minecraftProfile = javaAuthManager.getMinecraftProfile().getUpToDate();
            UUID uUID = minecraftProfile.getId();
            Intrinsics.checkNotNullExpressionValue(uUID, "getId(...)");
            Intrinsics.checkNotNull(javaAuthManager);
            this.remember(uUID, javaAuthManager);
            String string = minecraftProfile.getName();
            Intrinsics.checkNotNullExpressionValue(string, "getName(...)");
            UUID uUID2 = minecraftProfile.getId();
            Intrinsics.checkNotNullExpressionValue(uUID2, "getId(...)");
            String string2 = minecraftToken.getToken();
            Intrinsics.checkNotNullExpressionValue(string2, "getToken(...)");
            return new MicrosoftAccountServiceLoginResult(string, uUID2, string2);

        } catch (Throwable rainUncheckedException) {
            throw kotakbaz.rain.compat.Unchecked.rethrow(rainUncheckedException);
        }
    }

    @Nullable
    public final MicrosoftAccountServiceLoginResult restore(@NotNull UUID uUID) {
        try {

            Intrinsics.checkNotNullParameter(uUID, "uuid");
            JavaAuthManager javaAuthManager = authManagers.get(uUID);
            if (javaAuthManager == null && (javaAuthManager = this.load(uUID)) == null) {
                return null;
            }
            JavaAuthManager javaAuthManager2 = javaAuthManager;
            MinecraftToken minecraftToken = javaAuthManager2.getMinecraftToken().getUpToDate();
            MinecraftProfile minecraftProfile =
                    javaAuthManager2.getMinecraftProfile().getUpToDate();
            UUID uUID2 = minecraftProfile.getId();
            Intrinsics.checkNotNullExpressionValue(uUID2, "getId(...)");
            this.remember(uUID2, javaAuthManager2);
            String string = minecraftProfile.getName();
            Intrinsics.checkNotNullExpressionValue(string, "getName(...)");
            UUID uUID3 = minecraftProfile.getId();
            Intrinsics.checkNotNullExpressionValue(uUID3, "getId(...)");
            String string2 = minecraftToken.getToken();
            Intrinsics.checkNotNullExpressionValue(string2, "getToken(...)");
            return new MicrosoftAccountServiceLoginResult(string, uUID3, string2);

        } catch (Throwable rainUncheckedException) {
            throw kotakbaz.rain.compat.Unchecked.rethrow(rainUncheckedException);
        }
    }

    private MicrosoftAccountService() {
        super();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void remove(@NotNull UUID uUID) {
        Intrinsics.checkNotNullParameter(uUID, "uuid");
        authManagers.remove(uUID);
        Object object = fileLock;
        synchronized (object) {
            Object object2;
            boolean bl = false;
            MicrosoftAccountService microsoftAccountService = INSTANCE;
            try {
                object2 = microsoftAccountService;
                boolean bl2 = false;
                object2 =
                        InlineResult.constructor_impl(
                                Files.deleteIfExists(
                                        ((MicrosoftAccountService) object2).tokenPath(uUID)));
            } catch (Throwable throwable) {
                object2 = InlineResult.constructor_impl(ResultKt.createFailure(throwable));
            }
            Object object3 = object2;
        }
    }
}

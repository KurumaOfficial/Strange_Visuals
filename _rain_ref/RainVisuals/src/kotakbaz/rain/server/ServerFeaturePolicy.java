package kotakbaz.rain.server;

import kotakbaz.rain.account.ProfileBridge;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.setting.Setting;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;

public final class ServerFeaturePolicy {
    @NotNull private static final String DEBUG_SERVER = "176.100.37.54";
    @NotNull public static final ServerFeaturePolicy INSTANCE;
    private static final boolean MODULE_RESTRICTIONS_ENABLED = true;

    @NotNull
    public final <T extends Setting<?>> T settingOnFuntime(
            @NotNull T t, @NotNull Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(t, "setting");
        Intrinsics.checkNotNullParameter(function0, "extra");
        t.addVisibleCondition(this.onlyOnFuntime(function0));
        return t;
    }

    @NotNull
    public final <T extends ClientModule> T moduleOnServer(
            @NotNull T t, @NotNull String string, @NotNull Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(t, "module");
        Intrinsics.checkNotNullParameter(string, "token");
        Intrinsics.checkNotNullParameter(function0, "extra");
        Function0<Boolean> function02 = this.onlyOnServer(string, function0);
        t.addVisibleInGuiCondition(function02);
        t.addAvailabilityCondition(function02);
        return t;
    }

    @NotNull
    public final Function0<Boolean> onlyOnFuntime(@NotNull Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(function0, "extra");
        return () -> ServerFeaturePolicy.onlyOnFuntime$lambda$1(function0);
    }

    private static final boolean onlyOnServer$lambda$1(String string, Function0 function0) {
        return ServerContext.INSTANCE.isCurrentServerMatching(string)
                && (Boolean) function0.invoke() != false;
    }

    private static final boolean moduleOnServer$lambda$0() {
        return true;
    }

    private ServerFeaturePolicy() {
        super();
    }

    private static final boolean moduleOnFuntime$lambda$0() {
        return true;
    }

    public static /* synthetic */ Setting settingOnServer$default(
            ServerFeaturePolicy serverFeaturePolicy,
            Setting settingValue2,
            String string,
            Function0 function0,
            int n,
            Object object) {
        if ((n & 4) != 0) {
            function0 = ServerFeaturePolicy::settingOnServer$lambda$0;
        }
        return serverFeaturePolicy.settingOnServer(settingValue2, string, function0);
    }

    public static /* synthetic */ Function0 onlyOnFuntime$default(
            ServerFeaturePolicy serverFeaturePolicy, Function0 function0, int n, Object object) {
        if ((n & 1) != 0) {
            function0 = ServerFeaturePolicy::onlyOnFuntime$lambda$0;
        }
        return serverFeaturePolicy.onlyOnFuntime(function0);
    }

    @NotNull
    public final <T extends Setting<?>> T settingOnServer(
            @NotNull T t, @NotNull String string, @NotNull Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(t, "setting");
        Intrinsics.checkNotNullParameter(string, "token");
        Intrinsics.checkNotNullParameter(function0, "extra");
        t.addVisibleCondition(this.onlyOnServer(string, function0));
        return t;
    }

    private static final boolean onlyOnFuntime$lambda$0() {
        return true;
    }

    private static final boolean onlyOnFuntime$lambda$1(Function0 function0) {
        return INSTANCE.isActive() && (Boolean) function0.invoke() != false;
    }

    @NotNull
    public final Function0<Boolean> onlyOnServer(
            @NotNull String string, @NotNull Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(string, "token");
        Intrinsics.checkNotNullParameter(function0, "extra");
        return () -> ServerFeaturePolicy.onlyOnServer$lambda$1(string, function0);
    }

    public static /* synthetic */ ClientModule moduleOnFuntime$default(
            ServerFeaturePolicy serverFeaturePolicy,
            ClientModule clientModule,
            Function0 function0,
            int n,
            Object object) {
        if ((n & 2) != 0) {
            function0 = ServerFeaturePolicy::moduleOnFuntime$lambda$0;
        }
        return serverFeaturePolicy.moduleOnFuntime(clientModule, function0);
    }

    public static /* synthetic */ Setting settingOnFuntime$default(
            ServerFeaturePolicy serverFeaturePolicy,
            Setting settingValue2,
            Function0 function0,
            int n,
            Object object) {
        if ((n & 2) != 0) {
            function0 = ServerFeaturePolicy::settingOnFuntime$lambda$0;
        }
        return serverFeaturePolicy.settingOnFuntime(settingValue2, function0);
    }

    @NotNull
    public final <T extends ClientModule> T moduleOnFuntime(
            @NotNull T t, @NotNull Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(t, "module");
        Intrinsics.checkNotNullParameter(function0, "extra");
        Function0<Boolean> function02 = this.onlyOnFuntime(function0);
        t.addVisibleInGuiCondition(function02);
        t.addAvailabilityCondition(function02);
        return t;
    }

    private static final boolean settingOnFuntime$lambda$0() {
        return true;
    }

    public final boolean isActive() {
        return ServerContext.INSTANCE.isFunTimeContext()
                || ProfileBridge.debugMode
                        && ServerContext.INSTANCE.isCurrentServerMatching(DEBUG_SERVER);
    }

    public static /* synthetic */ Function0 onlyOnServer$default(
            ServerFeaturePolicy serverFeaturePolicy,
            String string,
            Function0 function0,
            int n,
            Object object) {
        if ((n & 2) != 0) {
            function0 = ServerFeaturePolicy::onlyOnServer$lambda$0;
        }
        return serverFeaturePolicy.onlyOnServer(string, function0);
    }

    public static /* synthetic */ ClientModule moduleOnServer$default(
            ServerFeaturePolicy serverFeaturePolicy,
            ClientModule clientModule,
            String string,
            Function0 function0,
            int n,
            Object object) {
        if ((n & 4) != 0) {
            function0 = ServerFeaturePolicy::moduleOnServer$lambda$0;
        }
        return serverFeaturePolicy.moduleOnServer(clientModule, string, function0);
    }

    private static final boolean settingOnServer$lambda$0() {
        return true;
    }

    private static final boolean onlyOnServer$lambda$0() {
        return true;
    }

    static {
        INSTANCE = new ServerFeaturePolicy();
    }
}

package kotakbaz.rain.account;

import com.mojang.authlib.minecraft.UserApiService;
import com.mojang.authlib.minecraft.UserApiService.UserProperties;
import com.mojang.authlib.yggdrasil.ProfileResult;
import com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService;

import kotakbaz.rain.mixin.MinecraftClientAccessor;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.SocialInteractionsManager;
import net.minecraft.client.session.ProfileKeysImpl;
import net.minecraft.client.session.Session;
import net.minecraft.client.session.report.AbuseReportContext;
import net.minecraft.client.session.report.ReporterEnvironment;
import net.minecraft.client.session.telemetry.TelemetryManager;
import net.minecraft.util.ApiServices;

import java.nio.charset.StandardCharsets;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

public final class SessionSwitcher {
    private static ClientSessionSnapshot createSession(
            MinecraftClient var0, String var1, UUID var2, String var3) {
        Session var4 = new Session(var1, var2, var3, Optional.empty(), Optional.empty());
        YggdrasilAuthenticationService var5 =
                new YggdrasilAuthenticationService(var0.getNetworkProxy());
        ApiServices var6 = ApiServices.create(var5, var0.runDirectory);
        ProfileResult var7 = var6.sessionService().fetchProfile(var2, true);
        CompletableFuture var8 = CompletableFuture.completedFuture(var7);
        UserApiService var9 = var5.createUserApiService(var3);

        UserProperties var10;
        try {
            var10 = var9.fetchProperties();
        } catch (Throwable var15) {
            var10 = UserApiService.OFFLINE_PROPERTIES;
        }

        SocialInteractionsManager var11 = new SocialInteractionsManager(var0, var9);
        TelemetryManager var12 = new TelemetryManager(var0, var9, var4);
        ProfileKeysImpl var13 = new ProfileKeysImpl(var9, var2, var0.runDirectory.toPath());
        AbuseReportContext var14 =
                AbuseReportContext.create(ReporterEnvironment.ofIntegratedServer(), var9);
        return new ClientSessionSnapshot(
                var6,
                var4,
                var8,
                var9,
                CompletableFuture.completedFuture(var10),
                var11,
                var12,
                var13,
                var14);
    }

    public static CompletableFuture<Void> switchMicrosoft(String var0, UUID var1, String var2) {
        MinecraftClient var3 = MinecraftClient.getInstance();
        return var3.player == null
                        && var3.world == null
                        && var3.getNetworkHandler() == null
                        && var3.getCameraEntity() == null
                        && var3.interactionManager == null
                        && var3.getServer() == null
                ? CompletableFuture.supplyAsync(() -> createSession(var3, var0, var1, var2))
                        .thenAcceptAsync(var1x -> applySession(var3, var1x), var3)
                : CompletableFuture.failedFuture(
                        new IllegalStateException("Accounts can only be switched outside a world"));
    }

    private static void applySession(MinecraftClient var0, ClientSessionSnapshot var1) {
        MinecraftClientAccessor var2 = (MinecraftClientAccessor) var0;
        var2.rain$setServices(var1.services());
        var2.rain$setUser(var1.user());
        var2.rain$setProfileFuture(var1.profileFuture());
        var2.rain$setUserApiService(var1.userApiService());
        var2.rain$setUserPropertiesFuture(var1.userPropertiesFuture());
        var2.rain$setPlayerSocialManager(var1.socialManager());
        var2.rain$setTelemetryManager(var1.telemetryManager());
        var2.rain$setProfileKeyPairManager(var1.keyPairManager());
        var2.rain$setReportingContext(var1.reportingContext());
        var0.updateWindowTitle();
    }

    private SessionSwitcher() {}

    public static void switchOffline(String var0) {
        MinecraftClient var1 = MinecraftClient.getInstance();
        if (var1.player == null
                && var1.world == null
                && var1.getNetworkHandler() == null
                && var1.getCameraEntity() == null
                && var1.interactionManager == null
                && var1.getServer() == null) {
            UUID var2 = UUID.nameUUIDFromBytes((var0 + "").getBytes(StandardCharsets.UTF_8));
            Session var3 = new Session(var0, var2, "", Optional.empty(), Optional.empty());
            MinecraftClientAccessor var4 = (MinecraftClientAccessor) var1;
            var4.rain$setUser(var3);
            var1.updateWindowTitle();
        } else {
            throw new IllegalStateException("Accounts can only be switched outside a world");
        }
    }
}

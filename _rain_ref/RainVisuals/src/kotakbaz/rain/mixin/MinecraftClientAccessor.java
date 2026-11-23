package kotakbaz.rain.mixin;

import com.mojang.authlib.minecraft.UserApiService;
import com.mojang.authlib.minecraft.UserApiService.UserProperties;
import com.mojang.authlib.yggdrasil.ProfileResult;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.SocialInteractionsManager;
import net.minecraft.client.session.ProfileKeys;
import net.minecraft.client.session.Session;
import net.minecraft.client.session.report.AbuseReportContext;
import net.minecraft.client.session.telemetry.TelemetryManager;
import net.minecraft.util.ApiServices;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.concurrent.CompletableFuture;

@Mixin(MinecraftClient.class)
public interface MinecraftClientAccessor {
    public @Mutable @Accessor("telemetryManager") void rain$setTelemetryManager(
            TelemetryManager telemetrymanager);

    public @Accessor("itemUseCooldown") void rain$setItemUseCooldown(int i);

    public @Mutable @Accessor("gameProfileFuture") void rain$setProfileFuture(
            CompletableFuture<ProfileResult> completablefuture);

    public @Accessor("itemUseCooldown") int rain$getItemUseCooldown();

    public @Accessor("userApiService") @Mutable void rain$setUserApiService(
            UserApiService userapiservice);

    public @Accessor("socialInteractionsManager") @Mutable void rain$setPlayerSocialManager(
            SocialInteractionsManager socialinteractionsmanager);

    public @Mutable @Accessor("profileKeys") void rain$setProfileKeyPairManager(
            ProfileKeys profilekeys);

    public @Mutable @Accessor("apiServices") void rain$setServices(ApiServices apiservices);

    public @Mutable @Accessor("userPropertiesFuture") void rain$setUserPropertiesFuture(
            CompletableFuture<UserProperties> completablefuture);

    public @Accessor("abuseReportContext") @Mutable void rain$setReportingContext(
            AbuseReportContext abusereportcontext);

    public @Accessor("session") @Mutable void rain$setUser(Session session);
}

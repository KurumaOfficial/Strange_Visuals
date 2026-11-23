package kotakbaz.rain.account;

import com.mojang.authlib.minecraft.UserApiService;
import com.mojang.authlib.minecraft.UserApiService.UserProperties;
import com.mojang.authlib.yggdrasil.ProfileResult;

import net.minecraft.client.network.SocialInteractionsManager;
import net.minecraft.client.session.ProfileKeys;
import net.minecraft.client.session.Session;
import net.minecraft.client.session.report.AbuseReportContext;
import net.minecraft.client.session.telemetry.TelemetryManager;
import net.minecraft.util.ApiServices;

import java.util.concurrent.CompletableFuture;

public record ClientSessionSnapshot(
        ApiServices services,
        Session user,
        CompletableFuture<ProfileResult> profileFuture,
        UserApiService userApiService,
        CompletableFuture<UserProperties> userPropertiesFuture,
        SocialInteractionsManager socialManager,
        TelemetryManager telemetryManager,
        ProfileKeys keyPairManager,
        AbuseReportContext reportingContext) {}

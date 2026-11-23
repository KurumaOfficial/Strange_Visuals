package kotakbaz.rain.util;

import kotlin.jvm.internal.Intrinsics;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.world.ClientWorld;

import org.jetbrains.annotations.NotNull;

public final class MinecraftAccess {
    @NotNull
    public static final ClientWorld getWorld() {
        ClientWorld var10000 = getMc().world;
        Intrinsics.checkNotNull(var10000);
        return var10000;
    }

    @NotNull
    public static final ClientPlayerInteractionManager getInteractionManager() {
        ClientPlayerInteractionManager var10000 = getMc().interactionManager;
        Intrinsics.checkNotNull(var10000);
        return var10000;
    }

    @NotNull
    public static final MinecraftClient getMc() {
        MinecraftClient var10000 = MinecraftClient.getInstance();
        Intrinsics.checkNotNullExpressionValue(var10000, "getInstance(...)");
        return var10000;
    }

    @NotNull
    public static final ClientPlayerEntity getPlayer() {
        ClientPlayerEntity var10000 = getMc().player;
        Intrinsics.checkNotNull(var10000);
        return var10000;
    }
}

package kotakbaz.rain.module.modules.player;

import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.PlayerUpdateEvent;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.jvm.internal.Intrinsics;

import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;

import org.jetbrains.annotations.NotNull;

public final class AutoSprintModule extends ClientModule {
    @NotNull public static final AutoSprintModule INSTANCE;

    @Subscribe
    public final void onUpdate(@NotNull PlayerUpdateEvent var1) {
        Intrinsics.checkNotNullParameter(var1, "event");
        ClientPlayerEntity var10000 = MinecraftAccess.getMc().player;
        if (var10000 != null) {
            ClientPlayerEntity var2 = var10000;
            if (this.shouldSprint(var2)) {
                var2.setSprinting(true);
            }
        }
    }

    private final boolean shouldSprint(ClientPlayerEntity var1) {
        if (var1.isSneaking() || var1.isUsingItem()) {
            return false;
        } else if (var1.isTouchingWater() || var1.isInLava()) {
            return false;
        } else if (!var1.hasVehicle() && !var1.isGliding()) {
            Input var10000 = var1.input;
            Intrinsics.checkNotNullExpressionValue(var1.input, "input");
            Input var2 = var10000;
            boolean var3 = false;
            return var2.hasForwardMovement() && var1.getHungerManager().getFoodLevel() > 6;
        } else {
            return false;
        }
    }

    private AutoSprintModule() {
        super(
                "AutoSprint",
                ModuleCategories.getPLAYER(),
                "Автоматический спринт при ходьбе",
                "AutoSprintModule");
    }

    static {
        INSTANCE = new AutoSprintModule();
    }
}

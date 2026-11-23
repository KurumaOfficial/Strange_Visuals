package kotakbaz.rain.module.modules.player;

import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.AttackEvent;
import kotakbaz.rain.event.impl.PlayerUpdateEvent;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.server.ServerFeaturePolicy;
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.jvm.internal.Intrinsics;

import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.network.packet.c2s.play.PlayerInputC2SPacket;
import net.minecraft.util.PlayerInput;

import org.jetbrains.annotations.NotNull;

public final class ShiftTapModule extends ClientModule {
    private static boolean restorePending;
    private static int sneakTicksLeft;
    @NotNull public static final ShiftTapModule INSTANCE;
    private static final int SNEAK_TICKS = 2;

    @Override
    public void onEnable() {
        this.resetState();
    }

    static {
        INSTANCE = new ShiftTapModule();
        ServerFeaturePolicy.moduleOnFuntime$default(
                ServerFeaturePolicy.INSTANCE, INSTANCE, null, 2, null);
    }

    private final void resetState() {
        sneakTicksLeft = 0;
        restorePending = false;
    }

    @Override
    public void onDisable() {
        sneakTicksLeft = 0;
        restorePending = false;
        this.applySneakState(this.isSneakKeyPressed());
    }

    @Subscribe
    public final void onAttack(@NotNull AttackEvent attackEvent) {
        Intrinsics.checkNotNullParameter(attackEvent, "event");
        this.startSneakBurst();
    }

    private final void applySneakState(boolean bl) {
        block1:
        {
            PlayerInput playerInput;
            ClientPlayerEntity clientPlayerEntity = MinecraftAccess.getMc().player;
            if (clientPlayerEntity == null) {
                return;
            }
            ClientPlayerEntity clientPlayerEntity2 = clientPlayerEntity;
            PlayerInput playerInput2 = clientPlayerEntity2.input.playerInput;
            Intrinsics.checkNotNullExpressionValue(playerInput2, "keyPresses");
            PlayerInput playerInput3 = playerInput2;
            clientPlayerEntity2.input.playerInput =
                    playerInput =
                            new PlayerInput(
                                    playerInput3.forward(),
                                    playerInput3.backward(),
                                    playerInput3.left(),
                                    playerInput3.right(),
                                    playerInput3.jump(),
                                    bl,
                                    playerInput3.sprint());
            clientPlayerEntity2.setSneaking(bl);
            ClientPlayNetworkHandler clientPlayNetworkHandler =
                    MinecraftAccess.getMc().getNetworkHandler();
            if (clientPlayNetworkHandler == null) break block1;
            clientPlayNetworkHandler.sendPacket(new PlayerInputC2SPacket(playerInput));
        }
    }

    private final void startSneakBurst() {
        if (MinecraftAccess.getMc().player == null) {
            return;
        }
        sneakTicksLeft = 2;
        restorePending = true;
        this.applySneakState(true);
    }

    @Subscribe
    public final void onUpdate(@NotNull PlayerUpdateEvent var1) {
        if (MinecraftAccess.getMc().player == null) {
            this.resetState();
            return;
        }
        if (sneakTicksLeft > 0) {
            this.applySneakState(true);
            sneakTicksLeft--;
        } else if (restorePending) {
            this.applySneakState(this.isSneakKeyPressed());
            restorePending = false;
        }
    }

    private ShiftTapModule() {
        super(
                "ShiftTap",
                ModuleCategories.getPLAYER(),
                "Авто-шифт при ударах по цели",
                "ShiftTapModule");
    }

    private final boolean isSneakKeyPressed() {
        return MinecraftAccess.getMc().options.sneakKey.isPressed();
    }

    public static /* synthetic */ String lamda$onUpdate$1_2033fd39() {
        return "event";
    }
}

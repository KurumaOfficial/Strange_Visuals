package kotakbaz.rain.module.modules.player;

import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.PlayerUpdateEvent;
import kotakbaz.rain.mixin.ClientPlayerInteractionManagerInvoker;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.server.ServerFeaturePolicy;
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.jvm.internal.Intrinsics;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;

import org.jetbrains.annotations.NotNull;

public final class AutoEatModule extends ClientModule {
    @NotNull public static final AutoEatModule INSTANCE;
    private static boolean isEating;
    private static int previousSlot;
    private static int eatingSlot;
    private static boolean previousUsePressed;

    private AutoEatModule() {
        super(
                "AutoEat",
                ModuleCategories.getPLAYER(),
                "Автоматически ест при голоде",
                "AutoEatModule");
    }

    private final void resetState() {
        isEating = false;
        previousSlot = -1;
        eatingSlot = -1;
        previousUsePressed = false;
    }

    private final boolean shouldEat(ClientPlayerEntity clientPlayerEntity) {
        return clientPlayerEntity.getHungerManager().getFoodLevel() < 20;
    }

    @Override
    public void onEnable() {
        this.resetState();
    }

    private final void startEating(ClientPlayerEntity var1, int var2) {
        if (var2 < 0 || var2 > 8 || !this.canEat(var1, var1.getInventory().getStack(var2))) return;
        previousSlot = var1.getInventory().getSelectedSlot();
        previousUsePressed = MinecraftAccess.getMc().options.useKey.isPressed();
        eatingSlot = var2;
        isEating = true;
        this.selectSlot(var1, var2);
        this.maintainEating(var1);
    }

    public final boolean isActiveEating() {
        return this.isEnabled() && isEating;
    }

    private final void stopEating() {
        ClientPlayerEntity clientPlayerEntity = MinecraftAccess.getMc().player;
        if (isEating) {
            MinecraftAccess.getMc().options.useKey.setPressed(previousUsePressed);
            if (clientPlayerEntity != null) {
                int n = previousSlot;
                boolean bl = 0 <= n ? n < 9 : false;
                if (bl) {
                    this.selectSlot(clientPlayerEntity, previousSlot);
                }
            }
        }
        this.resetState();
    }

    private final boolean shouldAbort(ClientPlayerEntity clientPlayerEntity) {
        if (MinecraftAccess.getMc().currentScreen != null) {
            return true;
        }
        if (!clientPlayerEntity.isAlive()) {
            return true;
        }
        return clientPlayerEntity.isSpectator();
    }

    @Subscribe
    public final void onUpdate(@NotNull PlayerUpdateEvent var1) {
        ClientPlayerEntity player = MinecraftAccess.getMc().player;
        if (player == null || MinecraftAccess.getMc().interactionManager == null) {
            this.stopEating();
            return;
        }
        if (isEating) {
            this.maintainEating(player);
            return;
        }
        if (this.shouldAbort(player) || !this.shouldEat(player) || player.isUsingItem()) return;
        Integer slot = this.findFoodSlot(player);
        if (slot != null) this.startEating(player, slot);
    }

    private final void selectSlot(ClientPlayerEntity clientPlayerEntity, int n) {
        block2:
        {
            if (!(0 <= n ? n < 9 : false)) {
                return;
            }
            if (clientPlayerEntity.getInventory().getSelectedSlot() == n) {
                return;
            }
            clientPlayerEntity.getInventory().setSelectedSlot(n);
            ClientPlayerInteractionManager clientPlayerInteractionManager =
                    MinecraftAccess.getMc().interactionManager;
            ClientPlayerInteractionManagerInvoker clientPlayerInteractionManagerInvoker =
                    clientPlayerInteractionManager instanceof ClientPlayerInteractionManagerInvoker
                            ? (ClientPlayerInteractionManagerInvoker)
                                    ((Object) clientPlayerInteractionManager)
                            : null;
            if (clientPlayerInteractionManagerInvoker == null) break block2;
            clientPlayerInteractionManagerInvoker.rain$syncSelectedSlot();
        }
    }

    private final Integer findFoodSlot(ClientPlayerEntity clientPlayerEntity) {
        int n = clientPlayerEntity.getInventory().getSelectedSlot();
        ItemStack itemStack = clientPlayerEntity.getInventory().getStack(n);
        Intrinsics.checkNotNullExpressionValue(itemStack, "getItem(...)");
        if (this.canEat(clientPlayerEntity, itemStack)) {
            return n;
        }
        for (int i = 0; i < 9; ++i) {
            ItemStack itemStack2 = clientPlayerEntity.getInventory().getStack(i);
            Intrinsics.checkNotNullExpressionValue(itemStack2, "getItem(...)");
            if (!this.canEat(clientPlayerEntity, itemStack2)) continue;
            return i;
        }
        return null;
    }

    private final boolean canEat(ClientPlayerEntity clientPlayerEntity, ItemStack itemStack) {
        if (itemStack.isEmpty()) {
            return false;
        }
        FoodComponent foodComponent = itemStack.get(DataComponentTypes.FOOD);
        if (foodComponent == null) {
            return false;
        }
        FoodComponent foodComponent2 = foodComponent;
        PlayerEntity playerEntity = clientPlayerEntity;
        boolean bl = foodComponent2.canAlwaysEat();
        boolean bl2 = false;
        return playerEntity.canConsume(bl);
    }

    private final void maintainEating(ClientPlayerEntity var1) {
        if (!isEating) return;
        if (this.shouldAbort(var1)
                || !this.shouldEat(var1)
                || eatingSlot < 0
                || eatingSlot > 8
                || !this.canEat(var1, var1.getInventory().getStack(eatingSlot))) {
            this.stopEating();
            return;
        }
        this.selectSlot(var1, eatingSlot);
        MinecraftAccess.getMc().options.useKey.setPressed(true);
        if (!var1.isUsingItem())
            ((kotakbaz.rain.mixin.MinecraftClientInvoker) (Object) MinecraftAccess.getMc())
                    .rain$doItemUse();
    }

    @Override
    public void onDisable() {
        this.stopEating();
    }

    public static /* synthetic */ String lamda$onUpdate$1_775429c8() {
        return "event";
    }

    public static /* synthetic */ String lamda$maintainEating$1_3fe8c952() {
        return "getItem(...)";
    }

    static {
        INSTANCE = new AutoEatModule();
        previousSlot = -1;
        eatingSlot = -1;
        ServerFeaturePolicy.moduleOnFuntime$default(
                ServerFeaturePolicy.INSTANCE, INSTANCE, null, 2, null);
    }
}

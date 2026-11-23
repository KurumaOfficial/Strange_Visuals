package kotakbaz.rain.module.modules.player;

import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.ClickSlotEvent;
import kotakbaz.rain.event.impl.DropItemEvent;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.setting.impl.BooleanSetting;
import kotakbaz.rain.util.MinecraftAccess;

import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public final class LockSlotModule extends ClientModule {
    private static final int OUTSIDE_SLOT = -999;
    @NotNull private static final List<BooleanSetting> slotSettings;
    @NotNull public static final LockSlotModule INSTANCE;
    @NotNull private static final BooleanSetting lockAll;
    @NotNull private static final BooleanSetting lockTalismansAndSpheres;

    private final boolean isTalismanOrSphere(ItemStack var1) {
        return var1.isOf(Items.PLAYER_HEAD) || var1.isOf(Items.TOTEM_OF_UNDYING) && var1.hasGlint();
    }

    @Subscribe
    public final void onDrop(@NotNull DropItemEvent var1) {
        var player = MinecraftAccess.getMc().player;
        if (player == null) return;
        int index = var1.getSelectedSlot();
        boolean locked =
                Boolean.TRUE.equals(lockAll.getValue())
                        || (index >= 0
                                && index < slotSettings.size()
                                && Boolean.TRUE.equals(slotSettings.get(index).getValue()));
        if (!locked
                && Boolean.TRUE.equals(lockTalismansAndSpheres.getValue())
                && index >= 0
                && index < player.getInventory().size())
            locked = this.isTalismanOrSphere(player.getInventory().getStack(index));
        if (locked) var1.setCancel(true);
    }

    private static final boolean slotSettings$lambda$0$0() {
        return !(Boolean) lockAll.getValue();
    }

    private LockSlotModule() {
        super(
                "LockSlot",
                ModuleCategories.getPLAYER(),
                "Блокировка слотов от выброса",
                "LockSlotModule");
    }

    @Subscribe
    public final void onClickSlot(@NotNull ClickSlotEvent var1) {
        var player = MinecraftAccess.getMc().player;
        if (player == null) return;
        var handler = player.currentScreenHandler;
        if (handler.syncId != var1.getSyncId()) return;
        int index = var1.getSlot();
        if (var1.getSlotActionType() == net.minecraft.screen.slot.SlotActionType.SWAP) {
            int target = var1.getButton();
            if (Boolean.TRUE.equals(lockAll.getValue())
                    || (target >= 0
                            && target < slotSettings.size()
                            && Boolean.TRUE.equals(slotSettings.get(target).getValue()))) {
                var1.setCancel(true);
                return;
            }
        }
        if (index == OUTSIDE_SLOT) {
            if (Boolean.TRUE.equals(lockAll.getValue())
                    || (Boolean.TRUE.equals(lockTalismansAndSpheres.getValue())
                            && this.isTalismanOrSphere(handler.getCursorStack())))
                var1.setCancel(true);
            return;
        }
        if (index < 0 || index >= handler.slots.size()) return;
        var slot = handler.slots.get(index);
        if (slot.inventory != player.getInventory()) return;
        int inventoryIndex = slot.getIndex();
        boolean locked =
                Boolean.TRUE.equals(lockAll.getValue())
                        || (inventoryIndex >= 0
                                && inventoryIndex < slotSettings.size()
                                && Boolean.TRUE.equals(
                                        slotSettings.get(inventoryIndex).getValue()));
        if (!locked && Boolean.TRUE.equals(lockTalismansAndSpheres.getValue()))
            locked = this.isTalismanOrSphere(slot.getStack());
        if (locked) var1.setCancel(true);
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ String lamda$onDrop$1_5f83fdf6() {
        return "event";
    }

    public static /* synthetic */ String lamda$onDrop$2_7dc155b3() {
        return "getMainHandItem(...)";
    }

    public static /* synthetic */ String lamda$onClickSlot$1_592aad4c() {
        return "event";
    }

    public static /* synthetic */ String lamda$onClickSlot$2_735beda7() {
        return "containerMenu";
    }

    static {
        byte var0 = 9;
        ArrayList var1 = new ArrayList(var0);
        INSTANCE = new LockSlotModule();
        for (int var2 = 0; var2 < var0; var2++) {
            int var3 = var2;
            int var4 = var3;
            ArrayList var6 = var1;
            boolean var5 = false;
            var6.add(
                    INSTANCE.booleanSetting(String.valueOf(var4 + 1), false, var4 + 1 + "")
                            .setVisible(LockSlotModule::slotSettings$lambda$0$0));
        }
        lockAll = INSTANCE.booleanSetting("Заблокировать все", false, "lockAll");
        lockTalismansAndSpheres =
                INSTANCE.booleanSetting(
                        "Блокировать талисманы и сферы", false, "lockTalismansAndSpheres");
        slotSettings = (List<BooleanSetting>) var1;
    }
}

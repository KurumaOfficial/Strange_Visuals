package kotakbaz.rain.module.modules.player;

import kotakbaz.rain.command.CommandManager;
import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.PlayerUpdateEvent;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.setting.impl.BooleanSetting;
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.RegexOption;

import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ContainerComponent;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.s2c.play.ItemPickupAnimationS2CPacket;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public final class PickUpLoggerModule extends ClientModule {
    @NotNull private static final List<PickUpLoggerModuleRecentPickup> recentPacketPickups;
    @NotNull public static final PickUpLoggerModule INSTANCE;
    @NotNull private static final BooleanSetting onlyDonateItems;
    private static final long PACKET_DEDUPLICATION_WINDOW_MS = 1000L;
    @NotNull private static List<PickUpLoggerModuleShulkerGroup> shulkerSnapshot;
    @Nullable private static ClientPlayerEntity snapshotPlayer;
    @NotNull private static final Regex donateMarkerRegex;

    private static final boolean discardExpiredPacketPickups$lambda$0(
            long l, PickUpLoggerModuleRecentPickup pickUpLoggerModuleRecentPickup) {
        Intrinsics.checkNotNullParameter(pickUpLoggerModuleRecentPickup, "it");
        return pickUpLoggerModuleRecentPickup.getCreatedAt() < l;
    }

    static {
        INSTANCE = new PickUpLoggerModule();
        onlyDonateItems =
                INSTANCE.booleanSetting("Только донат предметы", false, "onlyDonateItems");
        recentPacketPickups = new ArrayList();
        shulkerSnapshot = CollectionsKt.emptyList();
        donateMarkerRegex =
                new Regex(
                        "[\u2605\u2606\u2b50\u2728\u2764\u2665\u2765\u2726\u2727\u272a\u272f\u2730\u2756\u26a1\u2620\u265b\u265a\u2654\u2655\u2735\u2739\u273a\u26cf\u2694\u262f\u273f\u2742\u2743]|\\[\\s*<3\\s*]",
                        RegexOption.IGNORE_CASE);
    }

    public final void handlePickup(
            @NotNull ItemPickupAnimationS2CPacket itemPickupAnimationS2CPacket) {
        Intrinsics.checkNotNullParameter(itemPickupAnimationS2CPacket, "packet");
        if (!this.isEnabled()) {
            return;
        }
        if (!MinecraftAccess.getMc().isOnThread()) {
            return;
        }
        ClientPlayerEntity clientPlayerEntity = MinecraftAccess.getMc().player;
        if (clientPlayerEntity == null) {
            return;
        }
        ClientPlayerEntity clientPlayerEntity2 = clientPlayerEntity;
        ClientWorld clientWorld = MinecraftAccess.getMc().world;
        if (clientWorld == null) {
            return;
        }
        ClientWorld clientWorld2 = clientWorld;
        if (itemPickupAnimationS2CPacket.getCollectorEntityId() != clientPlayerEntity2.getId()) {
            return;
        }
        Entity entity = clientWorld2.getEntityById(itemPickupAnimationS2CPacket.getEntityId());
        ItemEntity itemEntity = entity instanceof ItemEntity ? (ItemEntity) entity : null;
        if (itemEntity == null) {
            return;
        }
        ItemEntity itemEntity2 = itemEntity;
        ItemStack itemStack = itemEntity2.getStack();
        Intrinsics.checkNotNullExpressionValue(itemStack, "getItem(...)");
        ItemStack itemStack2 = itemStack;
        if (itemStack2.isEmpty()) {
            return;
        }
        if (((Boolean) onlyDonateItems.getValue()).booleanValue()
                && !this.isDonateItem(itemStack2)) {
            return;
        }
        int n = RangesKt.coerceAtLeast(itemPickupAnimationS2CPacket.getStackAmount(), 1);
        this.rememberPacketPickup(itemStack2, n);
        this.sendPickupMessage(itemStack2, n);
    }

    private final void discardExpiredPacketPickups() {
        long l = System.currentTimeMillis() - 1000L;
        CollectionsKt.removeAll(
                recentPacketPickups,
                arg_0 -> PickUpLoggerModule.discardExpiredPacketPickups$lambda$0(l, arg_0));
    }

    private final List<PickUpLoggerModuleShulkerGroup> captureShulkers(
            ClientPlayerEntity clientPlayerEntity) {
        List list = new ArrayList();
        int n = clientPlayerEntity.getInventory().size();
        for (int i = 0; i < n; ++i) {
            Object object;
            Object v0;
            Iterable iterable;
            ItemStack itemStack;
            ItemStack itemStack2;
            block4:
            {
                itemStack2 = clientPlayerEntity.getInventory().getStack(i);
                Intrinsics.checkNotNullExpressionValue(itemStack2, "getItem(...)");
                if (!this.isShulker(itemStack2)) continue;
                itemStack = itemStack2.copyWithCount(1);
                Intrinsics.checkNotNullExpressionValue(itemStack, "copyWithCount(...)");
                itemStack.remove(DataComponentTypes.CONTAINER);
                iterable = list;
                boolean bl = false;
                for (Object t : iterable) {
                    Object object2 = (PickUpLoggerModuleShulkerGroup) t;
                    boolean bl2 = false;
                    if (!ItemStack.areItemsAndComponentsEqual(
                            ((PickUpLoggerModuleShulkerGroup) object2).getShell(), itemStack))
                        continue;
                    v0 = t;
                    break block4;
                }
                v0 = null;
            }
            if ((object = (PickUpLoggerModuleShulkerGroup) v0) == null) {
                PickUpLoggerModuleShulkerGroup recoveredShulker =
                        new PickUpLoggerModuleShulkerGroup(itemStack, 0, null, 6, null);
                boolean bl = false;
                list.add(recoveredShulker);
                object = recoveredShulker;
            }
            PickUpLoggerModuleShulkerGroup pickUpLoggerModuleShulkerGroup2 =
                    (PickUpLoggerModuleShulkerGroup) object;
            pickUpLoggerModuleShulkerGroup2.setContainerCount(
                    pickUpLoggerModuleShulkerGroup2.getContainerCount() + itemStack2.getCount());
            ContainerComponent containerComponent = itemStack2.get(DataComponentTypes.CONTAINER);
            if (containerComponent == null
                    || (iterable = containerComponent.iterateNonEmptyCopy()) == null) continue;
            Iterable<ItemStack> iterable3 = iterable;
            boolean bl = false;
            for (Object object2 : iterable3) {
                ItemStack itemStack3 = (ItemStack) object2;
                boolean bl3 = false;
                pickUpLoggerModuleShulkerGroup2.addContent(itemStack3);
            }
        }
        return list;
    }

    @Override
    public void onEnable() {
        List<PickUpLoggerModuleShulkerGroup> list;
        List<PickUpLoggerModuleShulkerGroup> list2;
        ClientPlayerEntity clientPlayerEntity;
        snapshotPlayer = clientPlayerEntity = MinecraftAccess.getMc().player;
        ClientPlayerEntity clientPlayerEntity2 = clientPlayerEntity;
        if (clientPlayerEntity2 != null) {
            ClientPlayerEntity clientPlayerEntity3 = clientPlayerEntity2;
            boolean bl = false;
            list2 = this.captureShulkers(clientPlayerEntity3);
        } else {
            list2 = list = null;
        }
        if (list2 == null) {
            list = CollectionsKt.emptyList();
        } else {
            list = list2;
        }
        shulkerSnapshot = list;
        recentPacketPickups.clear();
    }

    private final void sendPickupMessage(ItemStack itemStack, int n) {
        MutableText mutableText =
                Text.literal("Вы подобрали предмет ")
                        .append(itemStack.getName().copy())
                        .append(Text.literal(" x" + n));
        Intrinsics.checkNotNullExpressionValue(mutableText, "append(...)");
        MutableText mutableText2 = mutableText;
        CommandManager.INSTANCE.sendClientMessage(mutableText2);
    }

    private final void logShulkerContentGrowth(
            List<PickUpLoggerModuleShulkerGroup> list, List<PickUpLoggerModuleShulkerGroup> list2) {
        for (PickUpLoggerModuleShulkerGroup pickUpLoggerModuleShulkerGroup : list2) {
            PickUpLoggerModuleShulkerGroup pickUpLoggerModuleShulkerGroup2;
            Object v0;
            int n;
            block4:
            {
                Iterable iterable = list;
                n = 0;
                for (Object object : iterable) {
                    PickUpLoggerModuleShulkerGroup pickUpLoggerModuleShulkerGroup3 =
                            (PickUpLoggerModuleShulkerGroup) object;
                    boolean bl = false;
                    if (!ItemStack.areItemsAndComponentsEqual(
                            pickUpLoggerModuleShulkerGroup3.getShell(),
                            pickUpLoggerModuleShulkerGroup.getShell())) continue;
                    v0 = object;
                    break block4;
                }
                v0 = null;
            }
            if ((pickUpLoggerModuleShulkerGroup2 = (PickUpLoggerModuleShulkerGroup) v0) == null
                    || pickUpLoggerModuleShulkerGroup2.getContainerCount()
                            != pickUpLoggerModuleShulkerGroup.getContainerCount()) continue;
            for (ItemStack itemStack : pickUpLoggerModuleShulkerGroup.getContents()) {
                int n2;
                Object v1;
                block5:
                {
                    Object object;
                    object = pickUpLoggerModuleShulkerGroup2.getContents();
                    boolean bl = false;
                    Iterator iterator2 = ((Iterable) object).iterator();
                    while (iterator2.hasNext()) {
                        Object t = iterator2.next();
                        ItemStack itemStack2 = (ItemStack) t;
                        boolean bl2 = false;
                        if (!ItemStack.areItemsAndComponentsEqual(itemStack2, itemStack)) continue;
                        v1 = t;
                        break block5;
                    }
                    v1 = null;
                }
                ItemStack itemStack3 = (ItemStack) v1;
                int n3 = n = itemStack3 != null ? itemStack3.getCount() : 0;
                int n4 = itemStack.getCount() - n;
                if (n4 <= 0
                        || ((Boolean) onlyDonateItems.getValue()).booleanValue()
                                && !this.isDonateItem(itemStack)
                        || (n2 = this.consumeRecentPacketPickup(itemStack, n4)) <= 0) continue;
                this.sendPickupMessage(itemStack, n2);
            }
        }
    }

    private PickUpLoggerModule() {
        super(
                "PickUpLogger",
                ModuleCategories.getPLAYER(),
                "Показывает подобранные предметы в чате",
                "PickUpLoggerModule");
    }

    @Subscribe
    public final void onUpdate(@NotNull PlayerUpdateEvent playerUpdateEvent) {
        Intrinsics.checkNotNullParameter(playerUpdateEvent, "event");
        ClientPlayerEntity clientPlayerEntity = MinecraftAccess.getMc().player;
        if (clientPlayerEntity == null) {
            PickUpLoggerModule pickUpLoggerModule = this;
            boolean bl = false;
            pickUpLoggerModule.resetTracking();
            return;
        }
        ClientPlayerEntity clientPlayerEntity2 = clientPlayerEntity;
        List<PickUpLoggerModuleShulkerGroup> list = this.captureShulkers(clientPlayerEntity2);
        if (snapshotPlayer != clientPlayerEntity2) {
            snapshotPlayer = clientPlayerEntity2;
            shulkerSnapshot = list;
            recentPacketPickups.clear();
            return;
        }
        this.logShulkerContentGrowth(shulkerSnapshot, list);
        shulkerSnapshot = list;
        this.discardExpiredPacketPickups();
    }

    private static final boolean isDonateItem$lambda$1(int n) {
        return switch (Character.getType(n)) {
            case 18, 25, 26, 27, 28 -> true;
            default -> false;
        };
    }

    private final void resetTracking() {
        snapshotPlayer = null;
        shulkerSnapshot = CollectionsKt.emptyList();
        recentPacketPickups.clear();
    }

    private final int consumeRecentPacketPickup(ItemStack itemStack, int n) {
        this.discardExpiredPacketPickups();
        int n2 = n;
        Iterator<PickUpLoggerModuleRecentPickup> iterator2 = recentPacketPickups.iterator();
        while (iterator2.hasNext() && n2 > 0) {
            PickUpLoggerModuleRecentPickup pickUpLoggerModuleRecentPickup = iterator2.next();
            if (!ItemStack.areItemsAndComponentsEqual(
                    pickUpLoggerModuleRecentPickup.getStack(), itemStack)) continue;
            int n3 = Math.min(n2, pickUpLoggerModuleRecentPickup.getRemainingAmount());
            n2 -= n3;
            pickUpLoggerModuleRecentPickup.setRemainingAmount(
                    pickUpLoggerModuleRecentPickup.getRemainingAmount() - n3);
            if (pickUpLoggerModuleRecentPickup.getRemainingAmount() > 0) continue;
            iterator2.remove();
        }
        return n2;
    }

    private final boolean isShulker(ItemStack itemStack) {
        Item item = itemStack.getItem();
        BlockItem blockItem = item instanceof BlockItem ? (BlockItem) item : null;
        if (blockItem == null) {
            return false;
        }
        BlockItem blockItem2 = blockItem;
        return blockItem2.getBlock() instanceof ShulkerBoxBlock;
    }

    private final boolean isDonateItem(ItemStack itemStack) {
        String string;
        StringBuilder stringBuilder;
        StringBuilder stringBuilder2 = stringBuilder = new StringBuilder();
        boolean bl = false;
        stringBuilder2.append(itemStack.getName().getString());
        Object object = itemStack.get(DataComponentTypes.LORE);
        if (object != null && (object = ((LoreComponent) object).lines()) != null) {
            Iterable iterable = (Iterable) object;
            boolean bl2 = false;
            for (Object t : iterable) {
                Text text = (Text) t;
                boolean bl3 = false;
                stringBuilder2.append(' ');
                stringBuilder2.append(text.getString());
            }
        }
        if (donateMarkerRegex.containsMatchIn(string = stringBuilder.toString())) {
            return true;
        }
        return string.codePoints().anyMatch(PickUpLoggerModule::isDonateItem$lambda$1);
    }

    @Override
    public void onDisable() {
        this.resetTracking();
    }

    private final void rememberPacketPickup(ItemStack itemStack, int n) {
        this.discardExpiredPacketPickups();
        Collection collection = recentPacketPickups;
        ItemStack itemStack2 = itemStack.copyWithCount(1);
        Intrinsics.checkNotNullExpressionValue(itemStack2, "copyWithCount(...)");
        collection.add(
                new PickUpLoggerModuleRecentPickup(itemStack2, n, System.currentTimeMillis()));
    }
}

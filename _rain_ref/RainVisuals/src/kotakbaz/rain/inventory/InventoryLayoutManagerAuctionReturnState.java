package kotakbaz.rain.inventory;

import kotlin.enums.EnumEntries;

import org.jetbrains.annotations.NotNull;

public enum InventoryLayoutManagerAuctionReturnState {
    IDLE,
    WAITING_FOR_AUCTION,
    AUCTION_OPEN;

    private static final EnumEntries<InventoryLayoutManagerAuctionReturnState> $ENTRIES =
            kotlin.enums.EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<InventoryLayoutManagerAuctionReturnState> getEntries() {
        return $ENTRIES;
    }
}

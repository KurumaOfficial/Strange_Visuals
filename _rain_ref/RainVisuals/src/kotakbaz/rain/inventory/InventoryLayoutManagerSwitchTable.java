package kotakbaz.rain.inventory;

public final class InventoryLayoutManagerSwitchTable {
    static {
        int[] var0 = new int[InventoryLayoutManagerAuctionReturnState.values().length];

        try {
            var0[InventoryLayoutManagerAuctionReturnState.IDLE.ordinal()] = 1;
        } catch (NoSuchFieldError var4) {
        }

        try {
            var0[InventoryLayoutManagerAuctionReturnState.WAITING_FOR_AUCTION.ordinal()] = 2;
        } catch (NoSuchFieldError var3) {
        }

        try {
            var0[InventoryLayoutManagerAuctionReturnState.AUCTION_OPEN.ordinal()] = 3;
        } catch (NoSuchFieldError var2) {
        }

        $EnumSwitchMapping$0 = var0;
    }

    public static final int[] $EnumSwitchMapping$0;
}

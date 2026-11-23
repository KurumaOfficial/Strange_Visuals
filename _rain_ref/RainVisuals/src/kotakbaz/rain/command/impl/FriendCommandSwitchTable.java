package kotakbaz.rain.command.impl;

import kotakbaz.rain.friend.FriendManagerAddResult;
import kotakbaz.rain.friend.FriendManagerRemoveResult;

public final class FriendCommandSwitchTable {
    static {
        int[] var0 = new int[FriendManagerAddResult.values().length];

        try {
            var0[FriendManagerAddResult.ADDED.ordinal()] = 1;
        } catch (NoSuchFieldError var9) {
        }

        try {
            var0[FriendManagerAddResult.ALREADY_ADDED.ordinal()] = 2;
        } catch (NoSuchFieldError var8) {
        }

        try {
            var0[FriendManagerAddResult.INVALID_NAME.ordinal()] = 3;
        } catch (NoSuchFieldError var7) {
        }

        try {
            var0[FriendManagerAddResult.SAVE_FAILED.ordinal()] = 4;
        } catch (NoSuchFieldError var6) {
        }

        $EnumSwitchMapping$0 = var0;
        var0 = new int[FriendManagerRemoveResult.values().length];

        try {
            var0[FriendManagerRemoveResult.REMOVED.ordinal()] = 1;
        } catch (NoSuchFieldError var5) {
        }

        try {
            var0[FriendManagerRemoveResult.NOT_FOUND.ordinal()] = 2;
        } catch (NoSuchFieldError var4) {
        }

        try {
            var0[FriendManagerRemoveResult.INVALID_NAME.ordinal()] = 3;
        } catch (NoSuchFieldError var3) {
        }

        try {
            var0[FriendManagerRemoveResult.SAVE_FAILED.ordinal()] = 4;
        } catch (NoSuchFieldError var2) {
        }

        $EnumSwitchMapping$1 = var0;
    }

    public static final int[] $EnumSwitchMapping$0;

    public static final int[] $EnumSwitchMapping$1;
}

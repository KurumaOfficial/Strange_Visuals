package kotakbaz.rain.server;

public final class TeamSelectorSwitchTable {
    static {
        int[] var0 = new int[TeamSelectorState.values().length];

        try {
            var0[TeamSelectorState.IDLE.ordinal()] = 1;
        } catch (NoSuchFieldError var8) {
        }

        try {
            var0[TeamSelectorState.SELECT_ANARCHY.ordinal()] = 2;
        } catch (NoSuchFieldError var7) {
        }

        try {
            var0[TeamSelectorState.SELECT_TEAM.ordinal()] = 3;
        } catch (NoSuchFieldError var6) {
        }

        try {
            var0[TeamSelectorState.WAIT_SERVERS.ordinal()] = 4;
        } catch (NoSuchFieldError var5) {
        }

        try {
            var0[TeamSelectorState.SELECT_BEST_TEAM.ordinal()] = 5;
        } catch (NoSuchFieldError var4) {
        }

        try {
            var0[TeamSelectorState.WAIT_BEST_SERVER.ordinal()] = 6;
        } catch (NoSuchFieldError var3) {
        }

        try {
            var0[TeamSelectorState.JOIN_BEST.ordinal()] = 7;
        } catch (NoSuchFieldError var2) {
        }

        $EnumSwitchMapping$0 = var0;
    }

    public static final int[] $EnumSwitchMapping$0;
}

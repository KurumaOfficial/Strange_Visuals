package kotakbaz.rain.server;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class TeamSelectorServerCandidate {
    private final int capacity;
    private final int slot;
    private final int teamSize;
    private final int anarchy;
    private final int online;

    public final int component2() {
        return this.online;
    }

    public final int getAnarchy() {
        return this.anarchy;
    }

    public final int getOnline() {
        return this.online;
    }

    @NotNull
    public String toString() {
        return "" + this.anarchy + this.online + this.capacity + this.teamSize + this.slot;
    }

    public final int component5() {
        return this.slot;
    }

    public final int component1() {
        return this.anarchy;
    }

    @NotNull
    public final TeamSelectorServerCandidate copy(
            int var1, int var2, int var3, int var4, int var5) {
        return new TeamSelectorServerCandidate(var1, var2, var3, var4, var5);
    }

    public final int getCapacity() {
        return this.capacity;
    }

    public int hashCode() {
        int var1 = Integer.hashCode(this.anarchy);
        var1 = var1 * 31 + Integer.hashCode(this.online);
        var1 = var1 * 31 + Integer.hashCode(this.capacity);
        var1 = var1 * 31 + Integer.hashCode(this.teamSize);
        return var1 * 31 + Integer.hashCode(this.slot);
    }

    public TeamSelectorServerCandidate(int var1, int var2, int var3, int var4, int var5) {
        this.anarchy = var1;
        this.online = var2;
        this.capacity = var3;
        this.teamSize = var4;
        this.slot = var5;
    }

    public final int component4() {
        return this.teamSize;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof TeamSelectorServerCandidate var2)) {
            return false;
        } else if (this.anarchy != var2.anarchy) {
            return false;
        } else if (this.online != var2.online) {
            return false;
        } else if (this.capacity != var2.capacity) {
            return false;
        } else {
            return this.teamSize != var2.teamSize ? false : this.slot == var2.slot;
        }
    }

    public final int getTeamSize() {
        return this.teamSize;
    }

    public final int component3() {
        return this.capacity;
    }

    public final int getSlot() {
        return this.slot;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ TeamSelectorServerCandidate copy$default(
            TeamSelectorServerCandidate teamSelectorServerCandidate,
            int n,
            int n2,
            int n3,
            int n4,
            int n5,
            int n6,
            Object object) {
        if ((n6 & 1) != 0) {
            n = teamSelectorServerCandidate.anarchy;
        }
        if ((n6 & 2) != 0) {
            n2 = teamSelectorServerCandidate.online;
        }
        if ((n6 & 4) != 0) {
            n3 = teamSelectorServerCandidate.capacity;
        }
        if ((n6 & 8) != 0) {
            n4 = teamSelectorServerCandidate.teamSize;
        }
        if ((n6 & 0x10) != 0) {
            n5 = teamSelectorServerCandidate.slot;
        }
        return teamSelectorServerCandidate.copy(n, n2, n3, n4, n5);
    }
}

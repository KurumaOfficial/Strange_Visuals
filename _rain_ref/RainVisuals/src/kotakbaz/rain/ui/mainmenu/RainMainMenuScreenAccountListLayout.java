package kotakbaz.rain.ui.mainmenu;

import kotakbaz.rain.account.AccountManagerAccountEntry;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public final class RainMainMenuScreenAccountListLayout {
    private final float allCardsY;
    @NotNull private final List<AccountManagerAccountEntry> favourites;
    private final float maxScroll;
    @NotNull private final List<AccountManagerAccountEntry> regular;
    private final float allLineY;
    private final float allLabelY;

    @NotNull
    public String toString() {
        return ""
                + this.favourites
                + this.regular
                + this.allLabelY
                + this.allLineY
                + this.allCardsY
                + this.maxScroll;
    }

    public int hashCode() {
        int var1 = this.favourites.hashCode();
        var1 = var1 * 31 + this.regular.hashCode();
        var1 = var1 * 31 + Float.hashCode(this.allLabelY);
        var1 = var1 * 31 + Float.hashCode(this.allLineY);
        var1 = var1 * 31 + Float.hashCode(this.allCardsY);
        return var1 * 31 + Float.hashCode(this.maxScroll);
    }

    @NotNull
    public final RainMainMenuScreenAccountListLayout copy(
            @NotNull List<AccountManagerAccountEntry> var1,
            @NotNull List<AccountManagerAccountEntry> var2,
            float var3,
            float var4,
            float var5,
            float var6) {
        Intrinsics.checkNotNullParameter(var1, "favourites");
        Intrinsics.checkNotNullParameter(var2, "regular");
        return new RainMainMenuScreenAccountListLayout(var1, var2, var3, var4, var5, var6);
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof RainMainMenuScreenAccountListLayout var2)) {
            return false;
        } else if (!Intrinsics.areEqual(this.favourites, var2.favourites)) {
            return false;
        } else if (!Intrinsics.areEqual(this.regular, var2.regular)) {
            return false;
        } else if (Float.compare(this.allLabelY, var2.allLabelY) != 0) {
            return false;
        } else if (Float.compare(this.allLineY, var2.allLineY) != 0) {
            return false;
        } else {
            return Float.compare(this.allCardsY, var2.allCardsY) != 0
                    ? false
                    : Float.compare(this.maxScroll, var2.maxScroll) == 0;
        }
    }

    public final float component4() {
        return this.allLineY;
    }

    public final float getMaxScroll() {
        return this.maxScroll;
    }

    public final float component3() {
        return this.allLabelY;
    }

    public final float getAllLabelY() {
        return this.allLabelY;
    }

    @NotNull
    public final List<AccountManagerAccountEntry> getRegular() {
        return this.regular;
    }

    @NotNull
    public final List<AccountManagerAccountEntry> getFavourites() {
        return this.favourites;
    }

    public final float component6() {
        return this.maxScroll;
    }

    public final float getAllCardsY() {
        return this.allCardsY;
    }

    @NotNull
    public final List<AccountManagerAccountEntry> component1() {
        return this.favourites;
    }

    public RainMainMenuScreenAccountListLayout(
            @NotNull List<AccountManagerAccountEntry> var1,
            @NotNull List<AccountManagerAccountEntry> var2,
            float var3,
            float var4,
            float var5,
            float var6) {
        this(
                prepareConstructor1(var1, var2, var3, var4, var5, var6),
                var1,
                var2,
                var3,
                var4,
                var5,
                var6);
    }

    public final float component5() {
        return this.allCardsY;
    }

    @NotNull
    public final List<AccountManagerAccountEntry> component2() {
        return this.regular;
    }

    public final float getAllLineY() {
        return this.allLineY;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull List<AccountManagerAccountEntry> var1,
            @NotNull List<AccountManagerAccountEntry> var2,
            float var3,
            float var4,
            float var5,
            float var6) {

        Intrinsics.checkNotNullParameter(var1, "favourites");
        Intrinsics.checkNotNullParameter(var2, "regular");

        return null;
    }

    private RainMainMenuScreenAccountListLayout(
            ConstructorPrelude1 constructorPrelude,
            @NotNull List<AccountManagerAccountEntry> var1,
            @NotNull List<AccountManagerAccountEntry> var2,
            float var3,
            float var4,
            float var5,
            float var6) {
        super();
        this.favourites = var1;
        this.regular = var2;
        this.allLabelY = var3;
        this.allLineY = var4;
        this.allCardsY = var5;
        this.maxScroll = var6;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ RainMainMenuScreenAccountListLayout copy$default(
            RainMainMenuScreenAccountListLayout rainMainMenuScreenAccountListLayout,
            List list,
            List list2,
            float f,
            float f2,
            float f3,
            float f4,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            list = rainMainMenuScreenAccountListLayout.favourites;
        }
        if ((n & 2) != 0) {
            list2 = rainMainMenuScreenAccountListLayout.regular;
        }
        if ((n & 4) != 0) {
            f = rainMainMenuScreenAccountListLayout.allLabelY;
        }
        if ((n & 8) != 0) {
            f2 = rainMainMenuScreenAccountListLayout.allLineY;
        }
        if ((n & 0x10) != 0) {
            f3 = rainMainMenuScreenAccountListLayout.allCardsY;
        }
        if ((n & 0x20) != 0) {
            f4 = rainMainMenuScreenAccountListLayout.maxScroll;
        }
        return rainMainMenuScreenAccountListLayout.copy(list, list2, f, f2, f3, f4);
    }
}

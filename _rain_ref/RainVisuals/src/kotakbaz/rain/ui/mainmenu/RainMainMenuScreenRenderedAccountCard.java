package kotakbaz.rain.ui.mainmenu;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class RainMainMenuScreenRenderedAccountCard {
    private final float designX;
    private final float designY;
    @NotNull private final String accountName;

    public final float component3() {
        return this.designY;
    }

    public final float getDesignY() {
        return this.designY;
    }

    @NotNull
    public String toString() {
        return this.accountName + this.designX + this.designY;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof RainMainMenuScreenRenderedAccountCard var2)) {
            return false;
        } else if (!Intrinsics.areEqual(this.accountName, var2.accountName)) {
            return false;
        } else {
            return Float.compare(this.designX, var2.designX) != 0
                    ? false
                    : Float.compare(this.designY, var2.designY) == 0;
        }
    }

    @NotNull
    public final RainMainMenuScreenRenderedAccountCard copy(
            @NotNull String var1, float var2, float var3) {
        Intrinsics.checkNotNullParameter(var1, "accountName");
        return new RainMainMenuScreenRenderedAccountCard(var1, var2, var3);
    }

    public RainMainMenuScreenRenderedAccountCard(@NotNull String var1, float var2, float var3) {
        this(prepareConstructor1(var1, var2, var3), var1, var2, var3);
    }

    @NotNull
    public final String getAccountName() {
        return this.accountName;
    }

    @NotNull
    public final String component1() {
        return this.accountName;
    }

    public int hashCode() {
        int var1 = this.accountName.hashCode();
        var1 = var1 * 31 + Float.hashCode(this.designX);
        return var1 * 31 + Float.hashCode(this.designY);
    }

    public final float component2() {
        return this.designX;
    }

    public final float getDesignX() {
        return this.designX;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull String var1, float var2, float var3) {

        Intrinsics.checkNotNullParameter(var1, "accountName");

        return null;
    }

    private RainMainMenuScreenRenderedAccountCard(
            ConstructorPrelude1 constructorPrelude, @NotNull String var1, float var2, float var3) {
        super();
        this.accountName = var1;
        this.designX = var2;
        this.designY = var3;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ RainMainMenuScreenRenderedAccountCard copy$default(
            RainMainMenuScreenRenderedAccountCard rainMainMenuScreenRenderedAccountCard,
            String string,
            float f,
            float f2,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            string = rainMainMenuScreenRenderedAccountCard.accountName;
        }
        if ((n & 2) != 0) {
            f = rainMainMenuScreenRenderedAccountCard.designX;
        }
        if ((n & 4) != 0) {
            f2 = rainMainMenuScreenRenderedAccountCard.designY;
        }
        return rainMainMenuScreenRenderedAccountCard.copy(string, f, f2);
    }
}

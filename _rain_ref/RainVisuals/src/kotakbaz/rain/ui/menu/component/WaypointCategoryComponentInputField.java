package kotakbaz.rain.ui.menu.component;

import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;

import org.jetbrains.annotations.NotNull;

public enum WaypointCategoryComponentInputField {
    NAME,
    X,
    Y,
    Z;

    private static final EnumEntries<WaypointCategoryComponentInputField> $ENTRIES =
            kotlin.enums.EnumEntriesKt.enumEntries(values());

    // $VF: Unable to simplify switch on enum

    @NotNull
    public final WaypointCategoryComponentInputField next() {
        return switch (WaypointCategoryComponentInputFieldSwitchTable.$EnumSwitchMapping$0[
                this.ordinal()]) {
            case 1 -> X;
            case 2 -> Y;
            case 3 -> Z;
            case 4 -> NAME;
            default -> throw new NoWhenBranchMatchedException();
        };
    }

    @NotNull
    public static EnumEntries<WaypointCategoryComponentInputField> getEntries() {
        return $ENTRIES;
    }
}

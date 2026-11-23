package kotakbaz.rain.waypoint;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FunTimeEventDelayParserLineHeader implements FunTimeEventDelayParserLine {
    @NotNull public static final FunTimeEventDelayParserLineHeader INSTANCE;

    private FunTimeEventDelayParserLineHeader() {}

    @NotNull
    public String toString() {
        return "Header";
    }

    public int hashCode() {
        return 673523702;
    }

    public boolean equals(@Nullable Object var1) {
        return this == var1 ? true : var1 instanceof FunTimeEventDelayParserLineHeader;
    }

    static {
        INSTANCE = new FunTimeEventDelayParserLineHeader();
    }
}

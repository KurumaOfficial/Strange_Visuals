package kotakbaz.rain.ui.animation;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

import org.jetbrains.annotations.NotNull;

public enum LegacyEasing {
    LINEAR {
        @Override
        public double apply(double d) {
            return d;
        }
    },
    SINE_OUT {
        @Override
        public double apply(double d) {
            return Math.sin(d * Math.PI / 2.0);
        }
    };

    private static final EnumEntries<LegacyEasing> $ENTRIES = EnumEntriesKt.enumEntries(values());

    public final float apply(float f) {
        return (float) this.apply((double) f);
    }

    @NotNull
    public static EnumEntries<LegacyEasing> getEntries() {
        return $ENTRIES;
    }

    public abstract double apply(double x);
}

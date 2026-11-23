package kotakbaz.rain.client;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ClickGuiSettingsProtectedKeys {
    private final int openKey;
    private final int emoteWheelKey;

    public final int component1() {
        return this.openKey;
    }

    public ClickGuiSettingsProtectedKeys(int var1, int var2) {
        this.openKey = var1;
        this.emoteWheelKey = var2;
    }

    @NotNull
    public final ClickGuiSettingsProtectedKeys copy(int var1, int var2) {
        return new ClickGuiSettingsProtectedKeys(var1, var2);
    }

    @NotNull
    public String toString() {
        return "" + this.openKey + this.emoteWheelKey;
    }

    public final int component2() {
        return this.emoteWheelKey;
    }

    public final int getEmoteWheelKey() {
        return this.emoteWheelKey;
    }

    public int hashCode() {
        int var1 = Integer.hashCode(this.openKey);
        return var1 * 31 + Integer.hashCode(this.emoteWheelKey);
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof ClickGuiSettingsProtectedKeys var2)) {
            return false;
        } else {
            return this.openKey != var2.openKey ? false : this.emoteWheelKey == var2.emoteWheelKey;
        }
    }

    public final int getOpenKey() {
        return this.openKey;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ ClickGuiSettingsProtectedKeys copy$default(
            ClickGuiSettingsProtectedKeys clickGuiSettingsProtectedKeys,
            int n,
            int n2,
            int n3,
            Object object) {
        if ((n3 & 1) != 0) {
            n = clickGuiSettingsProtectedKeys.openKey;
        }
        if ((n3 & 2) != 0) {
            n2 = clickGuiSettingsProtectedKeys.emoteWheelKey;
        }
        return clickGuiSettingsProtectedKeys.copy(n, n2);
    }
}

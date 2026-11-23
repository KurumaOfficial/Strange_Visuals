package kotakbaz.rain.ui.menu;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ClickGuiScreenGeneratedConfigKey {
    @NotNull private final String key;
    @NotNull private final String id;
    @Nullable private final Integer remainingActivations;
    @Nullable private final Integer activations;

    public ClickGuiScreenGeneratedConfigKey(
            @NotNull String var1,
            @Nullable Integer var2,
            @Nullable Integer var3,
            @NotNull String var4) {
        this(prepareConstructor1(var1, var2, var3, var4), var1, var2, var3, var4);
    }

    @Nullable
    public final Integer component2() {
        return this.activations;
    }

    @NotNull
    public final String component4() {
        return this.id;
    }

    @Nullable
    public final Integer getRemainingActivations() {
        return this.remainingActivations;
    }

    @NotNull
    public final ClickGuiScreenGeneratedConfigKey copy(
            @NotNull String var1,
            @Nullable Integer var2,
            @Nullable Integer var3,
            @NotNull String var4) {
        Intrinsics.checkNotNullParameter(var1, "key");
        Intrinsics.checkNotNullParameter(var4, "id");
        return new ClickGuiScreenGeneratedConfigKey(var1, var2, var3, var4);
    }

    @Nullable
    public final Integer getActivations() {
        return this.activations;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof ClickGuiScreenGeneratedConfigKey var2)) {
            return false;
        } else if (!Intrinsics.areEqual(this.key, var2.key)) {
            return false;
        } else if (!Intrinsics.areEqual(this.activations, var2.activations)) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.remainingActivations, var2.remainingActivations)
                    ? false
                    : Intrinsics.areEqual(this.id, var2.id);
        }
    }

    public int hashCode() {
        int var1 = this.key.hashCode();
        var1 = var1 * 31 + (this.activations == null ? 0 : this.activations.hashCode());
        var1 =
                var1 * 31
                        + (this.remainingActivations == null
                                ? 0
                                : this.remainingActivations.hashCode());
        return var1 * 31 + this.id.hashCode();
    }

    @Nullable
    public final Integer component3() {
        return this.remainingActivations;
    }

    @NotNull
    public String toString() {
        return "GeneratedConfigKey(key="
                + this.key
                + ", activations="
                + this.activations
                + ", remainingActivations="
                + this.remainingActivations
                + ", id="
                + this.id
                + ")";
    }

    @NotNull
    public final String component1() {
        return this.key;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull String var1,
            @Nullable Integer var2,
            @Nullable Integer var3,
            @NotNull String var4) {

        Intrinsics.checkNotNullParameter(var1, "key");
        Intrinsics.checkNotNullParameter(var4, "id");

        return null;
    }

    private ClickGuiScreenGeneratedConfigKey(
            ConstructorPrelude1 constructorPrelude,
            @NotNull String var1,
            @Nullable Integer var2,
            @Nullable Integer var3,
            @NotNull String var4) {
        super();
        this.key = var1;
        this.activations = var2;
        this.remainingActivations = var3;
        this.id = var4;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ ClickGuiScreenGeneratedConfigKey copy$default(
            ClickGuiScreenGeneratedConfigKey clickGuiScreenGeneratedConfigKey,
            String string,
            Integer n,
            Integer n2,
            String string2,
            int n3,
            Object object) {
        if ((n3 & 1) != 0) {
            string = clickGuiScreenGeneratedConfigKey.key;
        }
        if ((n3 & 2) != 0) {
            n = clickGuiScreenGeneratedConfigKey.activations;
        }
        if ((n3 & 4) != 0) {
            n2 = clickGuiScreenGeneratedConfigKey.remainingActivations;
        }
        if ((n3 & 8) != 0) {
            string2 = clickGuiScreenGeneratedConfigKey.id;
        }
        return clickGuiScreenGeneratedConfigKey.copy(string, n, n2, string2);
    }

    public /* synthetic */ ClickGuiScreenGeneratedConfigKey(
            String string,
            Integer n,
            Integer n2,
            String string2,
            int n3,
            DefaultConstructorMarker defaultConstructorMarker) {
        this(
                string,
                n,
                (((n3 & 4) != 0) ? (n2 = n) : n2),
                (((n3 & 8) != 0) ? (string2 = "") : string2));
    }
}

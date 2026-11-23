package kotakbaz.rain.setting;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

public class ModeSetting extends Setting<String> {
    @NotNull public static final ModeSettingCompanion Companion;
    @NotNull private final List<String> modes;
    @NotNull private final List<String> modeKeys;
    @NotNull private final LinkedHashMap<String, String> legacyModes;
    @NotNull private Function1<? super String, String> displayNameProvider;

    @Nullable
    public final String resolveModeKey(@NotNull String var1) {
        Intrinsics.checkNotNullParameter(var1, "modeKey");
        List var3 = this.modeKeys;
        boolean var4 = false;
        int var5 = 0;
        Iterator var6 = var3.iterator();

        int var10000;
        while (true) {
            if (!var6.hasNext()) {
                var10000 = -1;
                break;
            }

            Object var7 = var6.next();
            String var8 = (String) var7;
            boolean var9 = false;
            if (StringsKt.equals(var8, var1, true)) {
                var10000 = var5;
                break;
            }

            var5++;
        }

        int var2 = var10000;
        return (String) CollectionsKt.getOrNull(this.modes, var2);
    }

    @NotNull
    public ModeSetting setVisible(@NotNull Function0<Boolean> var1) {
        Intrinsics.checkNotNullParameter(var1, "condition");
        super.setVisible(var1);
        return this;
    }

    @NotNull
    public final ModeSetting withModeAliases(@NotNull String var1, @NotNull String... var2) {
        Intrinsics.checkNotNullParameter(var1, "mode");
        Intrinsics.checkNotNullParameter(var2, "aliases");
        if (!this.modes.contains(var1)) {
            boolean var17 = false;
            String var18 = var1 + "";
            throw new IllegalArgumentException(var18.toString());
        }

        String[] var3 = var2;
        boolean var4 = false;
        int var5 = 0;

        for (int var6 = var3.length; var5 < var6; var5++) {
            String var7 = var3[var5];
            String var8 = var7;
            boolean var9 = false;
            if (StringsKt.isBlank((CharSequence) var8)) {
                boolean var20 = false;
                String var21 = "mode alias cannot be blank";
                throw new IllegalArgumentException(var21.toString());
            }

            Iterable var10 = (Iterable) this.modes;
            boolean var11 = false;
            Iterator var12 = var10.iterator();

            Object var10000;
            while (true) {
                if (!var12.hasNext()) {
                    var10000 = null;
                    break;
                }

                Object var13 = var12.next();
                String var14 = (String) var13;
                boolean var15 = false;
                if (StringsKt.equals(var14, var8, true)) {
                    var10000 = var13;
                    break;
                }
            }

            String var16 = (String) var10000;
            if (var16 != null && !Intrinsics.areEqual(var16, var1)) {
                var11 = false;
                String var24 = var8 + var16;
                throw new IllegalArgumentException(var24.toString());
            }

            String var27 = var8.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(var27, "toLowerCase(...)");
            String var19 = var27;
            String var22 = (String) this.legacyModes.putIfAbsent(var19, var1);
            if (var22 != null && !Intrinsics.areEqual(var22, var1)) {
                boolean var25 = false;
                String var26 = var8 + var22;
                throw new IllegalArgumentException(var26.toString());
            }
        }

        return this;
    }

    public final void setIndex(int var1) {
        this.set(
                this.modes.get(RangesKt.coerceIn(var1, 0, CollectionsKt.getLastIndex(this.modes))));
    }

    @NotNull
    public final ModeSetting withDisplayNameProvider(
            @NotNull Function1<? super String, String> var1) {
        Intrinsics.checkNotNullParameter(var1, "provider");
        this.displayNameProvider = var1;
        return this;
    }

    public ModeSetting(
            @NotNull String var1,
            @NotNull List<String> var2,
            int var3,
            @NotNull String var4,
            @NotNull List<String> var5) {
        this(prepareConstructor1(var1, var2, var3, var4, var5), var1, var2, var3, var4, var5);
    }

    @NotNull
    public final String getDisplayValue() {
        return this.displayNameFor((String) this.getValue());
    }

    @Nullable
    public final String resolveMode(@NotNull String var1) {
        Intrinsics.checkNotNullParameter(var1, "mode");
        Iterable var2 = (Iterable) this.modes;
        boolean var3 = false;
        Iterator var4 = var2.iterator();

        String var10000;
        while (true) {
            if (var4.hasNext()) {
                Object var5 = var4.next();
                String var6 = (String) var5;
                boolean var7 = false;
                if (!StringsKt.equals(var6, var1, true)) {
                    continue;
                }

                var10000 = (String) var5;
                break;
            }

            var10000 = null;
            break;
        }

        var10000 = var10000;
        if (var10000 == null) {
            LinkedHashMap var9 = this.legacyModes;
            String var10001 = var1.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(var10001, "toLowerCase(...)");
            var10000 = (String) var9.get(var10001);
        }

        return var10000;
    }

    @NotNull
    public final String displayNameFor(@NotNull String var1) {
        Intrinsics.checkNotNullParameter(var1, "mode");
        CharSequence var2 = (CharSequence) this.displayNameProvider.invoke(var1);
        Object var10000;
        if (StringsKt.isBlank(var2)) {
            boolean var3 = false;
            var10000 = var1;
        } else {
            var10000 = var2;
        }

        return (String) var10000;
    }

    public final void setMode(@NotNull String var1) {
        Intrinsics.checkNotNullParameter(var1, "mode");
        String var10000 = this.resolveMode(var1);
        if (var10000 != null) {
            String var2 = var10000;
            boolean var3 = false;
            this.set(var2);
        }
    }

    @NotNull
    public final String getSelectedModeKey() {
        return (String) this.modeKeys.get(this.getSelectedIndex());
    }

    public final void cycleNext() {
        int var1 = (this.getSelectedIndex() + 1) % this.modes.size();
        this.set(this.modes.get(var1));
    }

    public final boolean isSelected(int var1) {
        return this.getSelectedIndex() == var1;
    }

    public final int getSelectedIndex() {
        Integer var1 = this.modes.indexOf(this.getValue());
        int var2 = ((Number) var1).intValue();
        boolean var3 = false;
        return (var2 >= 0 ? var1 : null) != null ? var2 >= 0 ? var1 : null : 0;
    }

    @NotNull
    public final List<String> getModeKeys() {
        return this.modeKeys;
    }

    private static final String displayNameProvider$lambda$0(String var0) {
        Intrinsics.checkNotNullParameter(var0, "it");
        return var0;
    }

    @NotNull
    public final List<String> getModes() {
        return this.modes;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull String var1,
            @NotNull List<String> var2,
            int var3,
            @NotNull String var4,
            @NotNull List<String> var5) {

        Intrinsics.checkNotNullParameter(var1, "name");
        Intrinsics.checkNotNullParameter(var2, "modes");
        Intrinsics.checkNotNullParameter(var4, "configKey");
        Intrinsics.checkNotNullParameter(var5, "modeKeys");

        return null;
    }

    private ModeSetting(
            ConstructorPrelude1 constructorPrelude,
            @NotNull String var1,
            @NotNull List<String> var2,
            int var3,
            @NotNull String var4,
            @NotNull List<String> var5) {
        super(var1, ModeSettingCompanion.access$initialMode(Companion, var2, var3), var4);
        this.modes = var2;
        this.modeKeys = var5;
        this.displayNameProvider = ModeSetting::displayNameProvider$lambda$0;
        this.legacyModes = new LinkedHashMap();
        if (((Collection) this.modes).isEmpty()) {
            boolean var22 = false;
            String var23 = "modes cannot be empty";
            throw new IllegalArgumentException(var23.toString());
        }

        if (this.modeKeys.size() != this.modes.size()) {
            boolean var20 = false;
            String var21 = "modeKeys must have the same size as modes";
            throw new IllegalArgumentException(var21.toString());
        }

        Iterable var6 = (Iterable) this.modeKeys;
        boolean var7 = false;
        boolean var10000;
        if (var6 instanceof Collection && ((Collection) var6).isEmpty()) {
            var10000 = true;
        } else {
            label82:
            {
                for (Object var9 : var6) {
                    String var10 = (String) var9;
                    boolean var11 = false;
                    if (StringsKt.isBlank((CharSequence) var10)) {
                        var10000 = false;
                        break label82;
                    }
                }

                var10000 = true;
            }
        }

        if (!var10000) {
            var7 = false;
            String var19 = "modeKeys cannot contain blank values";
            throw new IllegalArgumentException(var19.toString());
        }

        var6 = (Iterable) this.modeKeys;
        var7 = false;
        HashSet var24 = new HashSet();
        ArrayList var25 = new ArrayList();

        for (Object var27 : var6) {
            String var12 = (String) var27;
            boolean var13 = false;
            String var29 = var12.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(var29, "toLowerCase(...)");
            var12 = var29;
            if (var24.add(var12)) {
                var25.add(var27);
            }
        }

        if (((List) var25).size() != this.modeKeys.size()) {
            var7 = false;
            String var17 = "modeKeys must be unique";
            throw new IllegalArgumentException(var17.toString());
        }
    }

    // Restored omitted declarations from the independently decompiled class.
    public /* synthetic */ ModeSetting(
            String string,
            List list,
            int n,
            String string2,
            List list2,
            int n2,
            DefaultConstructorMarker defaultConstructorMarker) {
        this(string, list, (((n2 & 4) != 0) ? (n = 0) : n), string2, list2);
    }

    static {
        Companion = new ModeSettingCompanion(null);
    }
}

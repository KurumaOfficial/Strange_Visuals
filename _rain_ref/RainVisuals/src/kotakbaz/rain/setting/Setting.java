package kotakbaz.rain.setting;

import kotakbaz.rain.config.ConfigAutoSave;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;

public abstract class Setting<T> {
    @NotNull private final String configKey;
    @NotNull private final LinkedHashSet<String> legacyConfigKeys;
    private T value;
    @NotNull private Function0<Boolean> visibility;
    @NotNull private final String name;

    public final void set(T var1) {
        if (!Intrinsics.areEqual(this.value, var1)) {
            this.value = (T) var1;
            this.onChange((T) var1);
            ConfigAutoSave.INSTANCE.requestSave();
        }
    }

    public Setting(@NotNull String var1, T var2, @NotNull String var3) {
        this(prepareConstructor1(var1, var2, var3), var1, var2, var3);
    }

    private static final boolean addVisibleCondition$lambda$0(Function0 var0, Function0 var1) {
        return (Boolean) var0.invoke() && (Boolean) var1.invoke();
    }

    protected void onChange(T var1) {}

    @NotNull
    public Setting<T> setVisible(@NotNull Function0<Boolean> var1) {
        Intrinsics.checkNotNullParameter(var1, "condition");
        this.visibility = var1;
        return this;
    }

    @NotNull
    public final String getConfigKey() {
        return this.configKey;
    }

    @NotNull
    public Setting<T> addVisibleCondition(@NotNull Function0<Boolean> var1) {
        Intrinsics.checkNotNullParameter(var1, "condition");
        Function0 var2 = this.visibility;
        this.visibility = () -> Setting.addVisibleCondition$lambda$0(var2, var1);
        return this;
    }

    public final boolean isVisible() {
        return (Boolean) this.visibility.invoke();
    }

    public final T getValue() {
        return this.value;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    private static final boolean visibility$lambda$0() {
        return true;
    }

    @NotNull
    public final Setting<T> withConfigAliases(@NotNull String... var1) {
        Intrinsics.checkNotNullParameter(var1, "aliases");
        String[] var2 = var1;
        boolean var3 = false;
        int var4 = 0;

        for (int var5 = var2.length; var4 < var5; var4++) {
            String var6 = var2[var4];
            String var7 = var6;
            boolean var8 = false;
            if (StringsKt.isBlank((CharSequence) var7)) {
                boolean var9 = false;
                String var10 = "config alias cannot be blank";
                throw new IllegalArgumentException(var10.toString());
            }

            ((Collection) this.legacyConfigKeys).add(var7);
        }

        return this;
    }

    @NotNull
    public final List<String> acceptedConfigKeys() {
        List var1 = CollectionsKt.createListBuilder();
        List var2 = var1;
        boolean var3 = false;
        var2.add(this.configKey);
        var2.addAll((Collection) this.legacyConfigKeys);
        Iterable var9 = (Iterable) CollectionsKt.build(var1);
        boolean var10 = false;
        HashSet var11 = new HashSet();
        ArrayList var4 = new ArrayList();

        for (Object var6 : var9) {
            String var7 = (String) var6;
            boolean var8 = false;
            String var10000 = var7.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
            var7 = var10000;
            if (var11.add(var7)) {
                var4.add(var6);
            }
        }

        return (List<String>) var4;
    }

    private static final class ConstructorPrelude1 {}

    private static <T> ConstructorPrelude1 prepareConstructor1(
            @NotNull String var1, T var2, @NotNull String var3) {

        Intrinsics.checkNotNullParameter(var1, "name");
        Intrinsics.checkNotNullParameter(var3, "configKey");

        return null;
    }

    private Setting(
            ConstructorPrelude1 constructorPrelude,
            @NotNull String var1,
            T var2,
            @NotNull String var3) {
        super();
        this.name = var1;
        this.configKey = var3;
        this.legacyConfigKeys = new LinkedHashSet();
        if (StringsKt.isBlank((CharSequence) this.configKey)) {
            boolean var4 = false;
            String var5 = "configKey cannot be blank";
            throw new IllegalArgumentException(var5.toString());
        }

        ((Collection) this.legacyConfigKeys).add(this.name);
        this.visibility = Setting::visibility$lambda$0;
        this.value = (T) var2;
    }
}

package kotakbaz.rain.input;

import kotakbaz.rain.compat.InlineResult;
import kotakbaz.rain.compat.KotlinDefaults;
import kotakbaz.rain.compat.ReflectionNames;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

import org.jetbrains.annotations.NotNull;
import org.lwjgl.glfw.GLFW;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public final class KeyNames {
    @NotNull private static final String NONE = "None";
    @NotNull private static final Lazy keyLabels$delegate;
    @NotNull public static final KeyNames INSTANCE;
    @NotNull private static final Map<Integer, String> mouseLabels;

    private final String formatWord(String var1) {
        if (((CharSequence) var1).length() == 0) {
            return "";
        }

        String var10000 = var1.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
        String var2 = var10000;
        var2 = KotlinDefaults.replace$default(var2, "accent", "", false, 4, null);
        var2 = KotlinDefaults.replace$default(var2, "control", "ctrl", false, 4, null);
        var2 = KotlinDefaults.replace$default(var2, "super", "Super", false, 4, null);
        var2 = KotlinDefaults.replace$default(var2, "minus", "Minus", false, 4, null);
        var2 = KotlinDefaults.replace$default(var2, "equals", "Equals", false, 4, null);
        String var3 = var2;
        if (((CharSequence) var3).length() > 0) {
            StringBuilder var14 = new StringBuilder();
            char var4 = var3.charAt(0);
            StringBuilder var6 = var14;
            byte var5 = 0;
            StringBuilder var15 =
                    var6.append(
                            (CharSequence)
                                    (Character.isLowerCase(var4)
                                            ? CharsKt.titlecase(var4)
                                            : String.valueOf(var4)));
            String var12 = var3;
            var5 = 1;
            String var10001 = var12.substring(var5);
            Intrinsics.checkNotNullExpressionValue(var10001, "substring(...)");
            var10000 = var15.append(var10001).toString();
        } else {
            var10000 = var3;
        }

        return var10000;
    }

    private KeyNames() {}

    private static final HashMap keyLabels_delegate$lambda$0() {
        HashMap var0 = new HashMap();
        Field[] var10000 = GLFW.class.getDeclaredFields();
        Intrinsics.checkNotNullExpressionValue(var10000, "getDeclaredFields(...)");
        Field[] var1 = var10000;
        int var2 = 0;

        for (int var3 = var1.length; var2 < var3; var2++) {
            Field var4 = var1[var2];
            String var12 = ReflectionNames.getName(var4);
            Intrinsics.checkNotNullExpressionValue(var12, "getName(...)");
            if (KotlinDefaults.startsWith$default(var12, "GLFW_KEY_", false, 2, null)
                    && Intrinsics.areEqual(var4.getType(), int.class)) {
                KeyNames var7 = INSTANCE;

                Object var8;
                try {
                    boolean var9 = false;
                    var8 =
                            InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                    var4.getInt(null));
                } catch (Throwable var10) {
                    var8 =
                            InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                    ResultKt.createFailure(var10));
                }

                Object var11 = var8;
                Integer var13 =
                        (Integer)
                                (InlineResult.isFailure_impl /* $VF was: isFailure-impl */(var11)
                                        ? null
                                        : var11);
                if (var13 != null) {
                    int var5 = var13;
                    String var14 = ReflectionNames.getName(var4);
                    Intrinsics.checkNotNullExpressionValue(var14, "getName(...)");
                    String var6 = StringsKt.removePrefix(var14, (CharSequence) "GLFW_KEY_");
                    ((Map) var0).put(var5, INSTANCE.formatKeyLabel(var6));
                }
            }
        }

        return var0;
    }

    private final String formatKeyLabel(String var1) {
        if (((CharSequence) var1).length() == 0) {
            return var1;
        }

        if (KotlinDefaults.startsWith$default(var1, "LEFT_", false, 2, null)) {
            String var4 = var1.substring(5);
            Intrinsics.checkNotNullExpressionValue(var4, "substring(...)");
            return this.formatWord(var4) + "";
        }

        if (KotlinDefaults.startsWith$default(var1, "RIGHT_", false, 2, null)) {
            String var3 = var1.substring(6);
            Intrinsics.checkNotNullExpressionValue(var3, "substring(...)");
            return this.formatWord(var3) + "";
        }

        if (KotlinDefaults.startsWith$default(var1, "KP_", false, 2, null)) {
            String var10001 = var1.substring(3);
            Intrinsics.checkNotNullExpressionValue(var10001, "substring(...)");
            return this.formatWord(var10001) + "";
        }

        String var2 = var1;
        switch (var2.hashCode()) {
            case -1076824476:
                if (var2.equals("NUM_LOCK")) {
                    return "NumLock";
                }
                break;
            case -595411886:
                if (var2.equals("PAGE_DOWN")) {
                    return "PageDown";
                }
                break;
            case -85535157:
                if (var2.equals("PAGE_UP")) {
                    return "PageUp";
                }
                break;
            case 928738910:
                if (var2.equals("PRINT_SCREEN")) {
                    return "PrintScreen";
                }
                break;
            case 1225304009:
                if (var2.equals("CAPS_LOCK")) {
                    return "CapsLock";
                }
        }

        return this.formatWord(KotlinDefaults.replace$default(var1, "_", "", false, 4, null));
    }

    private final Map<Integer, String> getKeyLabels() {
        Lazy var1 = keyLabels$delegate;
        return (Map<Integer, String>) var1.getValue();
    }

    @NotNull
    public final String getKey(int var1) {
        if (var1 == -1) {
            return "None";
        }

        String var2 = (String) mouseLabels.get(var1);
        if (var2 != null) {
            String var3 = var2;
            boolean var4 = false;
            return var3;
        }

        String var10000 = (String) this.getKeyLabels().get(var1);
        if (var10000 == null) {
            var10000 = "None";
        }

        return var10000;
    }

    static {
        Pair[] var0 =
                new Pair[] {
                    TuplesKt.to(0, "MouseLeft"),
                    TuplesKt.to(1, "MouseRight"),
                    TuplesKt.to(2, "MouseMiddle"),
                    TuplesKt.to(3, "Mouse4"),
                    TuplesKt.to(4, "Mouse5"),
                    TuplesKt.to(5, "Mouse6"),
                    TuplesKt.to(6, "Mouse7"),
                    TuplesKt.to(7, "Mouse8")
                };
        INSTANCE = new KeyNames();
        mouseLabels = MapsKt.mapOf(var0);
        keyLabels$delegate = LazyKt.lazy(KeyNames::keyLabels_delegate$lambda$0);
    }
}

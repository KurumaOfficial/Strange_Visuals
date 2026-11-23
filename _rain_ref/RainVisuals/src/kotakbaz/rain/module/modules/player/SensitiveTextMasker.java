package kotakbaz.rain.module.modules.player;

import kotakbaz.rain.compat.KotlinDefaults;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;

import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public final class SensitiveTextMasker extends ClientModule {
    @NotNull private static final Set<String> registerCommands;
    @NotNull public static final SensitiveTextMasker INSTANCE;
    @NotNull private static final Set<String> supportedCommands;

    @Nullable
    public final String maskForHistory(@Nullable String var1) {
        return this.maskSensitive(var1, true);
    }

    private SensitiveTextMasker() {
        super(
                "PasHider",
                ModuleCategories.getPLAYER(),
                "Скрывает ввод пароля в чат",
                "PasHiderModule");
    }

    private final int getCommandLength(String var1, int var2) {
        int var3 = var2 + 1;

        while (var3 < var1.length() && Character.isLetter(var1.charAt(var3))) {
            var3++;
        }

        if (var3 <= var2 + 1) {
            return 0;
        }

        String var10000 = var1.substring(var2, var3);
        Intrinsics.checkNotNullExpressionValue(var10000, "substring(...)");
        String var5 = var10000;
        Locale var6 = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
        var10000 = var5.toLowerCase(var6);
        Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
        String var4 = var10000;
        return supportedCommands.contains(var4) ? var4.length() : 0;
    }

    public final boolean isSensitivePrefix(@Nullable String var1) {
        if (var1 == null) {
            return false;
        }

        Iterable var2 = (Iterable) supportedCommands;
        boolean var3 = false;
        boolean var10;
        if (var2 instanceof Collection && ((Collection) var2).isEmpty()) {
            var10 = false;
        } else {
            Iterator var4 = var2.iterator();

            while (true) {
                if (!var4.hasNext()) {
                    var10 = false;
                    break;
                }

                Object var5 = var4.next();
                String var6 = (String) var5;
                boolean var7 = false;
                String var8 = StringsKt.trim((CharSequence) var1).toString();
                Locale var10000 = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
                String var9 = var8.toLowerCase(var10000);
                Intrinsics.checkNotNullExpressionValue(var9, "toLowerCase(...)");
                if (KotlinDefaults.startsWith$default(var9, var6 + "", false, 2, null)) {
                    var10 = true;
                    break;
                }
            }
        }

        return var10;
    }

    public final boolean shouldMask() {
        return this.isEnabled();
    }

    @Nullable
    public final String maskIfSensitive(@Nullable String var1) {
        return this.maskSensitive(var1, false);
    }

    private final boolean isRegisterCommand(String var1, int var2, int var3) {
        Set var10000 = registerCommands;
        String var10001 = var1.substring(var2, var2 + var3);
        Intrinsics.checkNotNullExpressionValue(var10001, "substring(...)");
        String var4 = var10001;
        Locale var5 = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
        var10001 = var4.toLowerCase(var5);
        Intrinsics.checkNotNullExpressionValue(var10001, "toLowerCase(...)");
        return var10000.contains(var10001);
    }

    private final String maskSensitive(String var1, boolean var2) {
        if (var1 == null) {
            return null;
        }

        StringBuilder var3 = new StringBuilder(var1.length() + 16);
        boolean var4 = false;
        int var5 = 0;

        while (var5 < var1.length()) {
            int var6 = this.findNextCommandStart(var1, var5);
            if (var6 < 0) {
                var3.append((CharSequence) var1, var5, var1.length());
                break;
            }

            int var7 = this.getCommandLength(var1, var6);
            if (var7 == 0) {
                var3.append((CharSequence) var1, var5, var6 + 1);
                var5 = var6 + 1;
            } else {
                int var8 = this.isRegisterCommand(var1, var6, var7) ? 2 : 1;
                var3.append((CharSequence) var1, var5, var6 + var7);
                int var9 = 0;
                var9 = var6 + var7;

                for (int var10 = 0; var10 < var8; var10++) {
                    boolean var12 = false;
                    int var13 = var9;

                    while (var9 < var1.length() && CharsKt.isWhitespace(var1.charAt(var9))) {
                        var9++;
                    }

                    var3.append((CharSequence) var1, var13, var9);
                    int var14 = var9;

                    while (var9 < var1.length() && !CharsKt.isWhitespace(var1.charAt(var9))) {
                        var9++;
                    }

                    if (var14 != var9) {
                        if (var2) {
                            int var15 = var9 - var14;

                            for (int var16 = 0; var16 < var15; var16++) {
                                boolean var18 = false;
                                var3.append('*');
                            }
                        } else {
                            var3.append("\u00a70");
                            var3.append((CharSequence) var1, var14, var9);
                            var3.append("\u00a7r");
                        }

                        var4 = true;
                    }
                }

                var5 = var9;
            }
        }

        return var4 ? var3.toString() : var1;
    }

    @Nullable
    public final String restoreOriginalIfMasked(@Nullable String var1) {
        return var1;
    }

    private final int findNextCommandStart(String var1, int var2) {
        int var3 = var2;

        for (int var4 = var1.length(); var3 < var4; var3++) {
            if (var1.charAt(var3) == '/'
                    && (var3 == 0 || CharsKt.isWhitespace(var1.charAt(var3 + -1)))) {
                return var3;
            }
        }

        return -1;
    }

    @NotNull
    public final List<int[]> findSensitiveRanges(@Nullable String var1) {
        ArrayList var2 = new ArrayList();
        CharSequence var3 = (CharSequence) var1;
        if (var3 == null || var3.length() == 0) {
            return (List<int[]>) var2;
        }

        int var14 = 0;

        while (var14 < var1.length()) {
            int var4 = this.findNextCommandStart(var1, var14);
            if (var4 < 0) {
                break;
            }

            int var5 = this.getCommandLength(var1, var4);
            if (var5 == 0) {
                var14 = var4 + 1;
            } else {
                int var6 = this.isRegisterCommand(var1, var4, var5) ? 2 : 1;
                int var7 = 0;
                var7 = var4 + var5;

                for (int var8 = 0; var8 < var6; var8++) {
                    boolean var10 = false;

                    while (var7 < var1.length() && CharsKt.isWhitespace(var1.charAt(var7))) {
                        var7++;
                    }

                    int var11 = var7;

                    while (var7 < var1.length() && !CharsKt.isWhitespace(var1.charAt(var7))) {
                        var7++;
                    }

                    if (var11 != var7) {
                        Collection var12 = (Collection) var2;
                        int[] var13 = new int[] {var11, var7};
                        var12.add(var13);
                    }
                }

                var14 = var7;
            }
        }

        return (List<int[]>) var2;
    }

    static {
        String[] var0 = new String[] {"/reg", "/register"};
        INSTANCE = new SensitiveTextMasker();
        registerCommands = SetsKt.setOf(var0);
        var0 = new String[] {"/l", "/login"};
        supportedCommands = SetsKt.plus(SetsKt.setOf(var0), (Iterable) registerCommands);
    }
}

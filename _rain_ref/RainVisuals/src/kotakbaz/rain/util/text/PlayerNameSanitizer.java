package kotakbaz.rain.util.text;

import kotakbaz.rain.compat.KotlinDefaults;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;

import net.minecraft.text.Text;

import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.List;

public final class PlayerNameSanitizer {
    @NotNull private static final Regex whitespaceRegex;
    @NotNull public static final PlayerNameSanitizer INSTANCE;
    @NotNull private static final Regex heartMarkerRegex;
    private static final int MAX_BORDER_TOKEN_LENGTH = 8;
    @NotNull private static final String STAR_MARKER = "[★]";

    private static final boolean isPureDecoration$lambda$0(int var0) {
        return Character.isLetterOrDigit(var0);
    }

    private final int codePointCount(String var1) {
        return var1.codePointCount(0, var1.length());
    }

    private final void removeMirroredBorderTokens(List<String> var1) {
        while (var1.size() >= 3) {
            String var2 = (String) CollectionsKt.first(var1);
            String var3 = (String) CollectionsKt.last(var1);
            if (!StringsKt.equals(var2, var3, true)) {
                return;
            }

            if (this.codePointCount(var2) > 8) {
                return;
            }

            var1.remove(CollectionsKt.getLastIndex(var1));
            var1.remove(0);
        }
    }

    private PlayerNameSanitizer() {}

    private final boolean isPureDecoration(String var1) {
        return ((CharSequence) var1).length() != 0 && !heartMarkerRegex.matches((CharSequence) var1)
                ? var1.codePoints().noneMatch(PlayerNameSanitizer::isPureDecoration$lambda$0)
                : true;
    }

    @JvmStatic
    @NotNull
    public static final String sanitizeName(@NotNull Text var0) {
        Intrinsics.checkNotNullParameter(var0, "text");
        String var10000 = var0.getString();
        Intrinsics.checkNotNullExpressionValue(var10000, "getString(...)");
        String var3 =
                KotlinDefaults.replace$default(
                        KotlinDefaults.replace$default(
                                KotlinDefaults.replace$default(
                                        KotlinDefaults.replace$default(
                                                KotlinDefaults.replace$default(
                                                        var10000, "[\u2605]", " ", false, 4, null),
                                                '\u200b',
                                                ' ',
                                                false,
                                                4,
                                                null),
                                        '\u200c',
                                        ' ',
                                        false,
                                        4,
                                        null),
                                '\u200d',
                                ' ',
                                false,
                                4,
                                null),
                        '\ufeff',
                        ' ',
                        false,
                        4,
                        null);
        boolean var4 = false;
        String var1 =
                StringsKt.trim((CharSequence) whitespaceRegex.replace((CharSequence) var3, " "))
                        .toString();
        if (((CharSequence) var1).length() == 0) {
            return "";
        }

        CharSequence var6 = (CharSequence) var1;
        char[] var5 = new char[] {' '};
        List var2 =
                CollectionsKt.toMutableList(
                        (Collection) KotlinDefaults.split$default(var6, var5, false, 0, 6, null));
        INSTANCE.removeMirroredBorderTokens(var2);

        while (!((Collection) var2).isEmpty()
                && INSTANCE.isPureDecoration((String) CollectionsKt.first(var2))) {
            var2.remove(0);
        }

        while (!((Collection) var2).isEmpty()
                && INSTANCE.isPureDecoration((String) CollectionsKt.last(var2))) {
            var2.remove(CollectionsKt.getLastIndex(var2));
        }

        return StringsKt.trim(
                        (CharSequence)
                                KotlinDefaults.joinToString$default(
                                        (Iterable) var2,
                                        (CharSequence) " ",
                                        null,
                                        null,
                                        0,
                                        null,
                                        null,
                                        62,
                                        null))
                .toString();
    }

    static {
        INSTANCE = new PlayerNameSanitizer();
        whitespaceRegex = new Regex("[\\s\\u00A0]+");
        heartMarkerRegex = new Regex("^\\[\\s*<3\\s*]$", RegexOption.IGNORE_CASE);
    }
}

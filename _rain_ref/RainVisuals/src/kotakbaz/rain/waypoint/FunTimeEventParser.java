package kotakbaz.rain.waypoint;

import kotakbaz.rain.compat.KotlinDefaults;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FunTimeEventParser {
    @NotNull private static final Regex nextEventRegex;
    @NotNull private static final Regex headerRegex;
    @NotNull private static final Regex statusRegex;
    @NotNull public static final FunTimeEventParser INSTANCE;
    @NotNull private static final Regex coordinatesRegex;
    @NotNull private static final Regex eventNameRegex;

    static {
        INSTANCE = new FunTimeEventParser();
        headerRegex = new Regex("^\\s*\\[(?:ивенты|events)]\\s*$", RegexOption.IGNORE_CASE);
        nextEventRegex =
                new Regex(
                        "^\\s*\\[(\\d+)]\\s*(?:до\\s+следующего\\s+ивента|until\\s+next\\s+event)\\s*:",
                        RegexOption.IGNORE_CASE);
        eventNameRegex = new Regex("^\\s*\\[(\\d+)]\\s+(.+?)\\s*:\\s*$", RegexOption.IGNORE_CASE);
        statusRegex = new Regex("^\\s*\\|{2,3}\\s*(?:статус|status)\\s*:", RegexOption.IGNORE_CASE);
        coordinatesRegex =
                new Regex(
                        "^\\s*\\|{2,3}\\s*(?:координаты|coordinates)\\s*:\\s*\\[?\\s*(-?\\d+)\\s+(-?\\d+)\\s+(-?\\d+)\\s*]?\\s*$",
                        RegexOption.IGNORE_CASE);
    }

    @Nullable
    public final FunTimeEventDelayParserLine parse(@NotNull String string) {
        int n;
        boolean bl;
        MatchResult matchResult;
        Intrinsics.checkNotNullParameter(string, "rawMessage");
        String string2 = ((Object) StringsKt.trim((CharSequence) string)).toString();
        if (headerRegex.matches(string2)) {
            return FunTimeEventDelayParserLineHeader.INSTANCE;
        }
        MatchResult matchResult2 = KotlinDefaults.find$default(nextEventRegex, string2, 0, 2, null);
        if (matchResult2 != null) {
            MatchResult matchResult3 = matchResult2;
            boolean bl2 = false;
            return new FunTimeEventDelayParserLineNoActiveEvent(
                    StringsKt.toIntOrNull(matchResult3.getGroupValues().get(1)));
        }
        MatchResult matchResult4 = eventNameRegex.matchEntire(string2);
        if (matchResult4 != null) {
            matchResult = matchResult4;
            bl = false;
            Integer n2 = StringsKt.toIntOrNull(matchResult.getGroupValues().get(1));
            if (n2 == null) {
            } else {
                String string3;
                n = n2;
                String string4 =
                        string3 =
                                ((Object)
                                                StringsKt.trim(
                                                        (CharSequence)
                                                                matchResult
                                                                        .getGroupValues()
                                                                        .get(2)))
                                        .toString();
                boolean bl3 = false;
                String string5 = ((CharSequence) string4).length() > 0 ? string3 : null;
                if (string5 != null) {
                    String string6 = string5;
                    return new FunTimeEventDelayParserLineEventName(n, string6);
                }
            }
        }
        if (statusRegex.containsMatchIn(string2)) {
            return new FunTimeEventDelayParserLineStatus(string2);
        }
        MatchResult matchResult5 = coordinatesRegex.matchEntire(string2);
        if (matchResult5 != null) {
            matchResult = matchResult5;
            bl = false;
            Integer n3 = StringsKt.toIntOrNull(matchResult.getGroupValues().get(1));
            if (n3 == null) {
            } else {
                n = n3;
                Integer n4 = StringsKt.toIntOrNull(matchResult.getGroupValues().get(2));
                if (n4 == null) {
                } else {
                    int n5 = n4;
                    Integer n6 = StringsKt.toIntOrNull(matchResult.getGroupValues().get(3));
                    if (n6 == null) {
                    } else {
                        int n7 = n6;
                        return new FunTimeEventDelayParserLineCoordinates(n, n5, n7);
                    }
                }
            }
        }
        return null;
    }

    private FunTimeEventParser() {
        super();
    }
}

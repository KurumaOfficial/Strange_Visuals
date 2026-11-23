package kotakbaz.rain.util.text;

import kotakbaz.rain.compat.KotlinDefaults;
import kotakbaz.rain.module.modules.player.NameProtectModule;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

import net.minecraft.text.MutableText;
import net.minecraft.text.PlainTextContent.Literal;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextContent;
import net.minecraft.util.Formatting;

import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.regex.Pattern;

public final class SymbolReplacements {
    @NotNull private static final List<Pair<String, String>> symbolReplacements;
    @NotNull private static final String[] replacementValues;
    @NotNull public static final SymbolReplacements INSTANCE;
    @NotNull private static final String[] replacementTargets;

    private final boolean containsNonAscii(String var1) {
        int var2 = 0;

        for (int var3 = ((CharSequence) var1).length(); var2 < var3; var2++) {
            if (var1.charAt(var2) > 127) {
                return true;
            }
        }

        return false;
    }

    @NotNull
    public final Text replace(@NotNull Text var1, @NotNull String var2, @NotNull String var3) {
        Intrinsics.checkNotNullParameter(var1, "input");
        Intrinsics.checkNotNullParameter(var2, "target");
        Intrinsics.checkNotNullParameter(var3, "replacement");
        MutableText var10000 = Text.empty().setStyle(var1.getStyle());
        Intrinsics.checkNotNullExpressionValue(var10000, "setStyle(...)");
        MutableText var4 = var10000;
        this.appendReplaced(var4, var1, var2, var3);
        return (Text) var4;
    }

    private final void appendReplaced(MutableText var1, Text var2, String var3, String var4) {
        TextContent var10000 = var2.getContent();
        Intrinsics.checkNotNullExpressionValue(var10000, "getContents(...)");
        TextContent var5 = var10000;
        Style var10 = var2.getStyle();
        Intrinsics.checkNotNullExpressionValue(var10, "getStyle(...)");
        Style var6 = var10;
        if (var5 instanceof Literal) {
            String var7 =
                    Pattern.compile(Pattern.quote(var3), 2)
                            .matcher((CharSequence) ((Literal) var5).string())
                            .replaceAll(var4);
            var1.append((Text) Text.literal(var7).setStyle(var6));
        }

        for (Object var11 : var2.getSiblings()) {
            Intrinsics.checkNotNullExpressionValue(var11, "next(...)");
            Text var8 = (Text) var11;
            this.appendReplaced(var1, var8, var3, var4);
        }
    }

    private SymbolReplacements() {}

    @NotNull
    public final Text replaceSymbols(@NotNull Text var1) {
        Intrinsics.checkNotNullParameter(var1, "text");
        Text var2 = var1;
        String var10000 = var2.getString();
        Intrinsics.checkNotNullExpressionValue(var10000, "getString(...)");
        String var3 = var10000;
        if (!this.containsNonAscii(var3)) {
            return var2;
        }

        int var4 = 0;

        for (int var5 = replacementTargets.length; var4 < var5; var4++) {
            String var6 = replacementTargets[var4];
            if (KotlinDefaults.contains$default(
                    (CharSequence) var3, (CharSequence) var6, false, 2, null)) {
                var2 = this.replace(var2, var6, replacementValues[var4]);
            }
        }

        return var2;
    }

    @NotNull
    public final String replaceSymbols(@NotNull String var1) {
        Intrinsics.checkNotNullParameter(var1, "string");
        String var2 = NameProtectModule.INSTANCE.protectString(var1);
        if (!this.containsNonAscii(var2)) {
            return var2;
        }

        int var3 = 0;

        for (int var4 = replacementTargets.length; var3 < var4; var3++) {
            String var5 = replacementTargets[var3];
            if (KotlinDefaults.contains$default(
                    (CharSequence) var2, (CharSequence) var5, false, 2, null)) {
                var2 =
                        KotlinDefaults.replace$default(
                                var2, var5, replacementValues[var3], false, 4, null);
            }
        }

        return var2;
    }

    static {
        Pair[] var0 =
                new Pair[] {
                    TuplesKt.to("к\u201d\u2014", Formatting.BLUE + ""),
                    TuplesKt.to("к\u201dҐ", Formatting.BLUE + ""),
                    TuplesKt.to("к\u201dЎ", Formatting.LIGHT_PURPLE + ""),
                    TuplesKt.to("к\u201dЂ", Formatting.GRAY + ""),
                    TuplesKt.to("к\u201d\u2030", Formatting.YELLOW + ""),
                    TuplesKt.to("в\u2014\u2020", "@"),
                    TuplesKt.to("в\u201dѓ", "|"),
                    TuplesKt.to("к\u201dі", Formatting.AQUA + ""),
                    TuplesKt.to("к\u201d\u2026", "" + Formatting.RED + Formatting.WHITE),
                    TuplesKt.to("к\u201d\u201a", Formatting.BLUE + ""),
                    TuplesKt.to("к\u2022\u00a0", Formatting.YELLOW + ""),
                    TuplesKt.to("к\u2022\u201e", Formatting.RED + ""),
                    TuplesKt.to("к\u201d\u2013", Formatting.AQUA + ""),
                    TuplesKt.to("к\u2022\u20ac", Formatting.GREEN + ""),
                    TuplesKt.to("к\u201dЁ", Formatting.LIGHT_PURPLE + ""),
                    TuplesKt.to("к\u201d\u00a4", Formatting.RED + ""),
                    TuplesKt.to("к\u201d\u00a0", Formatting.GOLD + ""),
                    TuplesKt.to("к\u201d\u201e", Formatting.BLUE + ""),
                    TuplesKt.to("к\u201d\u2019", Formatting.GREEN + ""),
                    TuplesKt.to("к\u2022\u2019", Formatting.WHITE + ""),
                    TuplesKt.to("к\u201d\u20ac", Formatting.YELLOW + ""),
                    TuplesKt.to("к\u2022Ђ", Formatting.DARK_GREEN + ""),
                    TuplesKt.to("к\u201d\u00b6", Formatting.GOLD + ""),
                    TuplesKt.to("к\u201dІ", Formatting.DARK_PURPLE + ""),
                    TuplesKt.to("к\u2022\u2013", Formatting.BLACK + ""),
                    TuplesKt.to("к\u2022\u2014к\u2022\u0098", Formatting.YELLOW + ""),
                    TuplesKt.to("\ud83d\udd25", "@"),
                    TuplesKt.to("бґЂ", "A"),
                    TuplesKt.to("К\u2122", "B"),
                    TuplesKt.to("бґ\u201e", "C"),
                    TuplesKt.to("бґ\u2026", "D"),
                    TuplesKt.to("бґ\u2021", "E"),
                    TuplesKt.to("Т\u201c", "F"),
                    TuplesKt.to("Йў", "G"),
                    TuplesKt.to("Књ", "H"),
                    TuplesKt.to("ЙЄ", "I"),
                    TuplesKt.to("бґЉ", "J"),
                    TuplesKt.to("бґ\u2039", "K"),
                    TuplesKt.to("Кџ", "L"),
                    TuplesKt.to("бґЌ", "M"),
                    TuplesKt.to("Йґ", "N"),
                    TuplesKt.to("књ\u00b1", "S"),
                    TuplesKt.to("бґЏ", "O"),
                    TuplesKt.to("бґ\u0098", "P"),
                    TuplesKt.to("З\u00ab", "Q"),
                    TuplesKt.to("КЂ", "R"),
                    TuplesKt.to("бґ\u203a", "T"),
                    TuplesKt.to("бґњ", "U"),
                    TuplesKt.to("бґ\u00a0", "V"),
                    TuplesKt.to("бґЎ", "W"),
                    TuplesKt.to("књ\u00b0", "F"),
                    TuplesKt.to("КЏ", "Y"),
                    TuplesKt.to("бґў", "Z")
                };
        INSTANCE = new SymbolReplacements();
        symbolReplacements = CollectionsKt.listOf(var0);
        int var4 = 0;
        int var1 = symbolReplacements.size();
        String[] var2 = new String[var1];
        while (var4 < var1) {
            int var3 = var4;
            var2[var3] = (String) ((Pair) symbolReplacements.get(var3)).getFirst();
            var4++;
        }
        replacementTargets = var2;
        int var5 = 0;
        var1 = symbolReplacements.size();
        var2 = new String[var1];
        while (var5 < var1) {
            int var8 = var5;
            var2[var8] = (String) ((Pair) symbolReplacements.get(var8)).getSecond();
            var5++;
        }
        replacementValues = var2;
    }
}

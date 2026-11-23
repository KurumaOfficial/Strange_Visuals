package kotakbaz.rain.module.modules.player;

import kotakbaz.rain.command.ClientCommand;
import kotakbaz.rain.command.CommandManager;
import kotakbaz.rain.compat.KotlinDefaults;
import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.ChatMessageEvent;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;

public final class CommandFixModule extends ClientModule {
    @NotNull public static final CommandFixModule INSTANCE;
    @NotNull private static final String RU_LAYOUT = "йцукенгшщзхъфывапролджэячсмитьбю";
    @NotNull private static final String EN_LAYOUT = "qwertyuiop[]asdfghjkl;'zxcvbnm,.";

    private final String translateCommandToken(String var1) {
        boolean var2 = false;
        char[] var3 = new char[var1.length()];
        CharSequence var4 = (CharSequence) var1;
        boolean var5 = false;
        int var6 = 0;

        for (int var7 = 0; var7 < var4.length(); var7++) {
            char var8 = var4.charAt(var7);
            int var10000 = var6++;
            char var9 = var8;
            int var10 = var10000;
            boolean var11 = false;
            char var12 = INSTANCE.translateChar(var9);
            var3[var10] = var12;
            var2 = var2 || var12 != var9;
        }

        return var2 ? new String(var3) : var1;
    }

    private final boolean shouldConvertToSlash(String var1) {
        String var10000 = var1.substring(1);
        Intrinsics.checkNotNullExpressionValue(var10000, "substring(...)");
        String var3 = var10000;
        Locale var10 = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
        var10000 = var3.toLowerCase(var10);
        Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
        String var2 = var10000;
        if (((CharSequence) var2).length() > 0) {
            Iterable var9 = (Iterable) CommandManager.INSTANCE.getCommands();
            boolean var4 = false;
            boolean var12;
            if (var9 instanceof Collection && ((Collection) var9).isEmpty()) {
                var12 = true;
            } else {
                Iterator var5 = var9.iterator();

                while (true) {
                    if (!var5.hasNext()) {
                        var12 = true;
                        break;
                    }

                    Object var6 = var5.next();
                    ClientCommand var7 = (ClientCommand) var6;
                    boolean var8 = false;
                    if (StringsKt.equals(var7.getName(), var2, true)) {
                        var12 = false;
                        break;
                    }
                }
            }

            if (var12) {
                return true;
            }
        }

        return false;
    }

    private CommandFixModule() {
        super(
                "CommandFix",
                ModuleCategories.getPLAYER(),
                "Исправляет команды на русской раскладке",
                "CommandFixModule");
    }

    @Subscribe
    public final void onMessage(@NotNull ChatMessageEvent var1) {
        if (!var1.getSend()) return;
        String text = var1.getText();
        if (text.length() < 2 || (text.charAt(0) != '/' && text.charAt(0) != '.')) return;
        int end = text.indexOf(' ');
        if (end < 0) end = text.length();
        String token = text.substring(0, end);
        String translated = token.charAt(0) + this.translateCommandToken(token.substring(1));
        if (translated.charAt(0) == '.' && this.shouldConvertToSlash(translated))
            translated = "/" + translated.substring(1);
        var1.setText(translated + text.substring(end));
    }

    private final char translateChar(char var1) {
        return switch (var1) {
            case 'Ё' -> '~';
            case 'ё' -> '`';
            default -> {
                int var2 =
                        KotlinDefaults.indexOf$default(
                                (CharSequence) "йцукенгшщзхъфывапролджэячсмитьбю",
                                Character.toLowerCase(var1),
                                0,
                                false,
                                6,
                                null);
                if (var2 == -1) {
                    yield var1;
                } else {
                    char var3 = "qwertyuiop[]asdfghjkl;'zxcvbnm,.".charAt(var2);
                    yield Character.isUpperCase(var1) ? Character.toUpperCase(var3) : var3;
                }
            }
        };
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ String lamda$onMessage$1_14ef94ec() {
        return "event";
    }

    public static /* synthetic */ String lamda$onMessage$2_43c16e17() {
        return "substring(...)";
    }

    public static /* synthetic */ String lamda$onMessage$3_6e5091b0() {
        return "substring(...)";
    }

    public static /* synthetic */ String lamda$onMessage$4_6fec6b75() {
        return "substring(...)";
    }

    public static /* synthetic */ String lamda$onMessage$5_74cca90(String string) {
        return "/" + string;
    }

    public static /* synthetic */ String lamda$onMessage$6_4fb5adb8() {
        return "substring(...)";
    }

    public static /* synthetic */ String lamda$onMessage$7_250268ef(String string, String string2) {
        return string + string2;
    }

    static {
        INSTANCE = new CommandFixModule();
    }
}
